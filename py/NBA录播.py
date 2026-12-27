# -*- coding: utf-8 -*-
import html
import json
import re
import sys
import urllib.error
import urllib.parse
import urllib.request
from concurrent.futures import ThreadPoolExecutor

try:
    sys.path.append('..')
    from base.spider import Spider as _BaseSpider
except Exception:
    _BaseSpider = object


DEFAULT_HOST = 'https://www.tiyuhu.com'
UA_PC = 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36'
UA_MOBILE = 'Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/16.6 Mobile/15E148 Safari/604.1'
CATEGORY_ID = 'nbalx'
CATEGORY_NAME = 'NBA录像'
CATEGORY_PATH = '/nbalx/'
PAGE_SIZE = 20
MAX_PAGE = 999
SEARCH_SCAN_PAGES = 6

DEFAULT_COOKIE = 'SUB=_2AkMdn5p2f8NxqwFRmvwVymPgbIR0yQjEieKrw2utJRMxHRl-yT9xqmAgtRB6Nh-0mXGIyUKm-3oqVpHpZBRDWV2mcSKz'

TEAM_TAGS = {
    '开拓者': 3, '公牛': 5, '火箭': 7, '勇士': 9, '国王': 11,
    '步行者': 13, '篮网': 15, '热火': 17, '太阳': 19, '掘金': 21,
    '鹈鹕': 25, '奇才': 27, '骑士': 28, '魔术': 30, '老鹰': 32,
    '湖人': 34, '活塞': 35, '马刺': 36, '爵士': 38, '猛龙': 40,
    '灰熊': 44, '76人': 45, '森林狼': 47, '雄鹿': 48, '黄蜂': 49,
    '凯尔特人': 51, '快船': 53, '雷霆': 57, '尼克斯': 59, '独行侠': 61,
}

LABEL_RE = re.compile(r'^[\[【][^\]】]{0,20}微博[^\]】]{0,20}[\]】]')


def _clean(value):
    if value is None:
        return ''
    text = html.unescape(str(value))
    text = re.sub(r'<[^>]+>', '', text)
    text = re.sub(r'[\x00-\x1f\x7f]', '', text)
    text = re.sub(r'\s+', ' ', text)
    return text.strip()


def _get_attr(tag, name):
    source = '' if tag is None else str(tag)
    attr = re.escape(str(name))
    match = re.search(r'\b' + attr + r'\s*=\s*"([^"]*)"', source, re.I)
    if not match:
        match = re.search(r"\b" + attr + r"\s*=\s*'([^']*)'", source, re.I)
    return match.group(1) if match else ''


def _pick_id(value):
    if value is None:
        return ''
    if isinstance(value, (list, tuple)):
        return str(value[0]) if value else ''
    if isinstance(value, str):
        return value
    return str(value)


def _fix_url(value):
    text = '' if value is None else str(value)
    text = text.replace('\\/', '/').replace('&amp;', '&').replace('\\u0026', '&')
    if text.startswith('//'):
        text = 'https:' + text
    return text


def _parse_int(value, default=0):
    if value is None or isinstance(value, bool):
        return default
    if isinstance(value, int):
        return value
    if isinstance(value, float):
        try:
            return int(value)
        except (OverflowError, ValueError):
            return default
    match = re.match(r'^\s*[+-]?[0-9]+', str(value))
    if not match:
        return default
    try:
        return int(match.group(0))
    except ValueError:
        return default


def _decode_response(raw, content_type=''):
    charset = 'utf-8'
    match = re.search(r'charset\s*=\s*["\']?([^;"\'\s]+)', content_type or '', re.I)
    if match:
        charset = match.group(1)
    candidates = [charset, 'utf-8-sig', 'utf-8', 'gb18030']
    for encoding in candidates:
        if not encoding:
            continue
        try:
            return raw.decode(encoding)
        except (LookupError, UnicodeDecodeError):
            continue
    return raw.decode('utf-8', 'replace')


def _short_name(title):
    text = _clean(title)
    if not text:
        return ''
    match = re.search(
        r'([^\s，,：:]{1,14})\s*(?:vs|Vs|VS|vS)\s*([^\s，,：:]{1,14})',
        text,
    )
    if not match:
        return text
    name = match.group(1) + 'vs' + match.group(2)
    game = re.search(
        r'(?<![A-Za-z0-9_])G\s?([0-9]{1,2})(?![A-Za-z0-9_])',
        text,
        re.I,
    )
    if game:
        name += ' G' + game.group(1)
    return name


def _parse_list(page_html, keep_title=False):
    items = []
    seen = set()
    if not page_html:
        return items

    article_re = re.compile(
        r'<article[^>]*\bclass="[^"]*\bblog\b[^"]*"[^>]*>([\s\S]*?)</article>',
        re.I,
    )
    for article_match in article_re.finditer(page_html):
        block = article_match.group(1)
        link_match = re.search(
            r'<h2[^>]*>[\s\S]*?<a\b([^>]*)>([\s\S]*?)</a>',
            block,
            re.I,
        )
        if not link_match:
            continue

        href = _get_attr(link_match.group(1), 'href')
        title = _clean(_get_attr(link_match.group(1), 'title') or link_match.group(2))
        if not href or not title:
            continue

        id_match = re.search(r'/post/([0-9]+)\.html', href, re.I)
        if not id_match:
            continue
        video_id = id_match.group(1)
        if video_id in seen:
            continue
        if '录像' not in title and '回放' not in title:
            continue

        intro_match = re.search(
            r'<div[^>]*\bclass="[^"]*\bintro\b[^"]*"[^>]*>([\s\S]*?)</div>',
            block,
            re.I,
        )
        intro = _clean(intro_match.group(1)) if intro_match else ''
        if intro and '微博' not in intro:
            continue

        seen.add(video_id)
        date_match = re.search(r'<time[^>]*\bpubdate="([^"]*)"', block, re.I)
        date = _clean(date_match.group(1))[:10] if date_match else ''
        item = {
            'vod_id': video_id,
            'vod_name': _short_name(title) or title,
            'vod_pic': '',
            'vod_remarks': date[5:] if date else '录像',
        }
        if keep_title:
            item['title'] = title
        items.append(item)
    return items


def _parse_page_count(page_html, page):
    maximum = page
    if not page_html:
        return maximum
    for match in re.finditer(r'href="[^"]*/nbalx/([0-9]+)/?"', page_html, re.I):
        number = _parse_int(match.group(1), 0)
        if number > maximum and number <= MAX_PAGE:
            maximum = number
    return maximum


def _tag_page_count(page_html, tag):
    maximum = 1
    if not page_html:
        return maximum
    pattern = r'tags-' + re.escape(str(tag)) + r'_([0-9]+)\.html'
    for match in re.finditer(pattern, page_html, re.I):
        number = _parse_int(match.group(1), 0)
        if number > maximum:
            maximum = number
    return maximum


def _search_teams(keyword):
    text = re.sub(r'\s+', '', _clean(keyword))
    text = re.sub(r'^NBA', '', text, flags=re.I)
    text = re.sub(r'录像|回放|完整版|全场|视频|集锦', '', text)
    hits = []
    for name, tag in TEAM_TAGS.items():
        index = text.find(name)
        if index < 0 and len(text) >= 2:
            index = name.find(text)
        if index >= 0:
            hits.append({'name': name, 'idx': index, 'tag': tag})
    hits.sort(key=lambda hit: hit['idx'])
    return hits


def _search_leftover(keyword, teams):
    text = re.sub(r'\s+', '', _clean(keyword))
    text = re.sub(r'^NBA', '', text, flags=re.I)
    text = re.sub(r'录像|回放|完整版|全场|视频|集锦', '', text)
    text = re.sub(r'vs|VS|Vs|vS|对阵', '', text)
    for team in teams:
        text = text.replace(team.get('name', ''), '')
    return text


def _strip_title(items):
    for item in items:
        item.pop('title', None)
    return items


def _extract_bid(value):
    text = ('' if value is None else str(value)).strip()
    if not text:
        return ''
    if re.fullmatch(r'[0-9]{6,}', text):
        return text
    if not re.match(r'^https?:', text, re.I) and re.fullmatch(r'[A-Za-z0-9]{6,12}', text):
        return text
    patterns = (
        r'^https?://(?:www\.|m\.)?weibo\.(?:com|cn)/[0-9]+/([A-Za-z0-9]+)/?(?:[?#].*)?$',
        r'^https?://(?:www\.|m\.)?weibo\.(?:com|cn)/(?:detail|status)/([A-Za-z0-9]+)/?(?:[?#].*)?$',
    )
    for pattern in patterns:
        match = re.match(pattern, text, re.I)
        if match:
            return match.group(1)
    return ''


def _episode_name(value):
    text = _clean(value)
    match = re.search(r'第[一二三四五六七八九十百零0-9]+节', text)
    if match:
        return match.group(0)
    if '全场精华' in text:
        return '全场精华'
    if '全场录像' in text:
        return '全场录像'
    if '原声回放' in text:
        return '原声回放'

    label = ''
    label_match = re.match(r'^\[([^\]]+)\]', text)
    if label_match:
        label = label_match.group(1)

    rest = re.sub(r'^\[[^\]]*\]\s*', '', text)
    rest = re.sub(r'^[0-9]{4}年[0-9]{1,2}月[0-9]{1,2}日\s*', '', rest)
    rest = re.sub(r'NBA[^ ]*?\s+', '', rest, flags=re.I)
    rest = re.sub(r'[^\s]{1,10}vs[^\s]{1,10}\s*', '', rest, flags=re.I)
    rest = re.sub(r'\s*(录像|回放|视频)\s*$', '', rest)
    rest = _clean(rest.strip())
    if rest and len(rest) <= 16:
        return rest
    if label:
        return label
    return '播放'


def _parse_episodes(page_html):
    episodes = []
    seen = set()
    if not page_html:
        return episodes

    for match in re.finditer(r'<a\b([^>]*)>([\s\S]*?)</a>', page_html, re.I):
        href = _get_attr(match.group(1), 'href')
        text = _clean(match.group(2))
        if not href or not text:
            continue
        if not LABEL_RE.match(text):
            continue
        bid = _extract_bid(href)
        if not bid or bid in seen:
            continue
        seen.add(bid)
        episodes.append({'bid': bid, 'name': _episode_name(text)})
    return episodes


def _best_mp4(urls):
    if not isinstance(urls, dict):
        return ''
    best = ''
    best_score = -1
    for key, value in urls.items():
        url = _fix_url(value)
        if not re.match(r'^https?:', url, re.I):
            continue
        score = 0
        match = re.search(r'template=([0-9]+)x([0-9]+)', url, re.I)
        if match:
            score = _parse_int(match.group(1), 0) * _parse_int(match.group(2), 0)
        if re.search(r'1080', str(key), re.I) or re.search(r'mp4_1080p', url, re.I):
            score += 100000000
        if score >= best_score:
            best_score = score
            best = url
    return best


def _best_playback(status):
    depth = 0
    while isinstance(status, dict) and depth < 5:
        page_info = status.get('page_info')
        media = page_info.get('media_info') if isinstance(page_info, dict) else {}
        playback_list = media.get('playback_list') if isinstance(media, dict) else []
        if isinstance(playback_list, list) and playback_list:
            best = ''
            best_height = -1
            for entry in playback_list:
                info = entry.get('play_info') if isinstance(entry, dict) else None
                if not isinstance(info, dict) or not info.get('url'):
                    continue
                height = _parse_int(info.get('height'), 0)
                if height >= best_height:
                    best_height = height
                    best = _fix_url(info.get('url'))
            if best:
                return best

        if isinstance(page_info, dict) and page_info.get('urls'):
            url = _best_mp4(page_info.get('urls'))
            if url:
                return url
        status = status.get('retweeted_status')
        depth += 1
    return ''


def _find_video(status):
    depth = 0
    while isinstance(status, dict) and depth < 5:
        page_info = status.get('page_info')
        if isinstance(page_info, dict):
            urls = page_info.get('urls') if isinstance(page_info.get('urls'), dict) else {}
            media = page_info.get('media_info') if isinstance(page_info.get('media_info'), dict) else {}
            url = (
                urls.get('mp4_720p_mp4') or
                urls.get('mp4_hd_mp4') or
                urls.get('mp4_ld_mp4') or
                media.get('stream_url_hd') or
                media.get('stream_url')
            )
            if url:
                return _fix_url(url)
        status = status.get('retweeted_status')
        depth += 1
    return ''


def _regex_video(content):
    if not content:
        return ''
    text = str(content)
    keys = ('mp4_720p_mp4', 'mp4_hd_mp4', 'mp4_ld_mp4', 'stream_url_hd', 'stream_url')
    for key in keys:
        pattern = r'"' + re.escape(key) + r'"\s*:\s*"([^"]+)"'
        match = re.search(pattern, text)
        if match and match.group(1):
            url = _fix_url(match.group(1))
            if url.startswith('http'):
                return url
    match = re.search(
        r'https?:\\?/\\?/f\.video\.weibocdn\.com[^"\'\s]+\.mp4[^"\'\s]*',
        text,
    )
    return _fix_url(match.group(0)) if match else ''


class Spider(_BaseSpider):
    def __init__(self):
        super().__init__()
        self.host = DEFAULT_HOST
        self.ua_pc = UA_PC
        self.ua_mobile = UA_MOBILE
        self.weibo_cookie = DEFAULT_COOKIE

    def init(self, extend=""):
        self.host = DEFAULT_HOST
        self.ua_pc = UA_PC
        self.ua_mobile = UA_MOBILE
        self.weibo_cookie = DEFAULT_COOKIE

        ext = extend
        if isinstance(ext, str):
            text = ext.strip()
            if text.startswith('{'):
                try:
                    ext = json.loads(text)
                except (TypeError, ValueError):
                    ext = None
            else:
                ext = None

        if isinstance(ext, dict) and ext.get('ext'):
            nested = ext.get('ext')
            if isinstance(nested, str) and nested.strip().startswith('{'):
                try:
                    nested = json.loads(nested)
                except (TypeError, ValueError):
                    nested = None
            ext = nested

        if isinstance(ext, dict):
            if ext.get('host'):
                self.host = re.sub(r'/+$', '', str(ext.get('host')))
            if ext.get('ua'):
                self.ua_pc = str(ext.get('ua'))
            if ext.get('uaMobile'):
                self.ua_mobile = str(ext.get('uaMobile'))
            if ext.get('cookie'):
                self.weibo_cookie = str(ext.get('cookie'))
        return ''

    def getName(self):
        return 'NBA录播'

    def getDependence(self):
        return []

    def isVideoFormat(self, url):
        text = '' if url is None else str(url)
        if not text:
            return False
        if 'weibocdn.com' in text:
            return True
        return bool(re.search(r'\.(?:mp4|m3u8|flv|mkv|avi|mov|webm)(?:\?|#|$)', text, re.I))

    def manualVideoCheck(self):
        return False

    def destroy(self):
        pass

    def sniffer(self):
        return False

    def _site_headers(self, referer=None):
        return {
            'User-Agent': self.ua_pc,
            'Accept': 'text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8',
            'Accept-Language': 'zh-CN,zh;q=0.9,en;q=0.8',
            'Referer': referer or (self.host + '/'),
            'Origin': self.host,
        }

    def _weibo_headers(self):
        return {
            'User-Agent': self.ua_mobile,
            'Accept': 'application/json, text/plain, */*',
            'Accept-Language': 'zh-CN,zh;q=0.9,en;q=0.8',
            'Referer': 'https://m.weibo.cn/',
            'X-Requested-With': 'XMLHttpRequest',
            'MWeibo-Pwa': '1',
        }

    def _play_headers(self):
        return {
            'User-Agent': self.ua_pc,
            'Referer': 'https://weibo.com/',
        }

    def _fetch(self, url, headers=None, timeout=20):
        request = urllib.request.Request(url, headers=dict(headers or {}))
        try:
            with urllib.request.urlopen(request, timeout=timeout) as response:
                raw = response.read()
                content_type = response.headers.get('Content-Type', '') if response.headers else ''
                return response.getcode(), raw, content_type
        except urllib.error.HTTPError as error:
            try:
                raw = error.read()
            except Exception:
                raw = b''
            content_type = error.headers.get('Content-Type', '') if error.headers else ''
            return error.code, raw, content_type
        except Exception:
            return 0, b'', ''

    def _http_get(self, url, headers=None, timeout=20):
        status, raw, content_type = self._fetch(url, headers=headers, timeout=timeout)
        if status == 0 or not raw:
            return ''
        return _decode_response(raw, content_type)

    def _fetch_list_page(self, page):
        url = self.host + CATEGORY_PATH + (str(page) + '/' if page > 1 else '')
        content = self._http_get(url, self._site_headers(self.host + CATEGORY_PATH))
        return {
            'list': _parse_list(content),
            'pagecount': _parse_page_count(content, page),
        }

    def homeContent(self, filter=False):
        return {
            'class': [{'type_id': CATEGORY_ID, 'type_name': CATEGORY_NAME}],
            'filters': {},
        }

    def homeVideoContent(self):
        page = self._fetch_list_page(1)
        return {'list': page.get('list') or []}

    def categoryContent(self, tid='', pg=1, filter=False, extend=None):
        page = _parse_int(pg, 1)
        if page < 1:
            page = 1
        if page > MAX_PAGE:
            page = MAX_PAGE
        data = self._fetch_list_page(page)
        pagecount = _parse_int(data.get('pagecount'), 1)
        return {
            'page': page,
            'pagecount': pagecount,
            'limit': PAGE_SIZE,
            'total': pagecount * PAGE_SIZE,
            'list': data.get('list') or [],
        }

    def detailContent(self, ids=''):
        page_id = _pick_id(ids)
        if not page_id:
            return {'list': []}

        match = re.search(r'/post/([0-9]+)\.html', page_id, re.I)
        if match:
            number = match.group(1)
        elif re.fullmatch(r'[0-9]+', page_id):
            number = page_id
        else:
            number = ''
        if not number:
            return {'list': []}

        url = self.host + '/post/' + number + '.html'
        content = self._http_get(url, self._site_headers(self.host + CATEGORY_PATH))
        if not content:
            return {'list': []}

        title = ''
        title_match = re.search(
            r'<h1[^>]*\bclass="[^"]*\btitle\b[^"]*"[^>]*>([\s\S]*?)</h1>',
            content,
            re.I,
        )
        if title_match:
            title = _clean(title_match.group(1))
        if not title:
            fallback_match = re.search(r'<title>([\s\S]*?)</title>', content, re.I)
            if fallback_match:
                title = re.sub(r'\s*[-_|].*$', '', _clean(fallback_match.group(1)))

        date = ''
        date_match = re.search(r'<time[^>]*\bpubdate="([^"]*)"', content, re.I)
        if date_match:
            date = _clean(date_match.group(1))[:10]

        episodes = _parse_episodes(content)
        used_names = set()
        parts = []
        episode_names = []
        for episode in episodes:
            name = episode.get('name') or ''
            if name in used_names:
                suffix = 2
                while (name + '(' + str(suffix) + ')') in used_names:
                    suffix += 1
                name = name + '(' + str(suffix) + ')'
            used_names.add(name)
            episode_names.append(name)
            parts.append(name + '$' + episode.get('bid', ''))

        description = ('微博线路：' + ' / '.join(episode_names)) if episode_names else ''
        vod = {
            'vod_id': number,
            'vod_name': title or ('NBA录像 ' + number),
            'vod_pic': '',
            'vod_year': date[:4] if date else '',
            'vod_area': '',
            'vod_actor': '',
            'vod_director': '',
            'vod_remarks': date,
            'vod_content': description,
            'vod_play_from': '微博' if parts else '',
            'vod_play_url': '#'.join(parts),
        }
        return {'list': [vod]}

    def searchContent(self, key='', quick=False, pg=None):
        page_input = pg
        if page_input is None or page_input == '':
            if not isinstance(quick, bool) and isinstance(quick, (int, float, str)):
                page_input = quick
                quick = False
            else:
                page_input = 1
        page = _parse_int(page_input, 1)
        if page < 1:
            page = 1

        keyword = _clean(key)
        empty = {
            'page': page,
            'pagecount': 1,
            'limit': PAGE_SIZE,
            'total': 0,
            'list': [],
        }
        if not keyword:
            return empty

        teams = _search_teams(keyword)
        items = []
        pagecount = 1

        if teams:
            team_tag = teams[0].get('tag')
            suffix = '_' + str(page) if page > 1 else ''
            url = self.host + '/tags-' + str(team_tag) + suffix + '.html'
            content = self._http_get(url, self._site_headers(self.host + CATEGORY_PATH))
            items = _parse_list(content, True)
            pagecount = _tag_page_count(content, team_tag)
            extra = _search_leftover(keyword, teams)
            filtered = []
            for item in items:
                title = item.get('title') or ''
                if any(team.get('name', '') not in title for team in teams):
                    continue
                if len(extra) >= 2 and extra not in title:
                    continue
                filtered.append(item)
            items = filtered
        else:
            headers = self._site_headers(self.host + CATEGORY_PATH)
            urls = [
                self.host + CATEGORY_PATH + (str(number) + '/' if number > 1 else '')
                for number in range(1, SEARCH_SCAN_PAGES + 1)
            ]
            try:
                with ThreadPoolExecutor(max_workers=min(SEARCH_SCAN_PAGES, len(urls))) as pool:
                    pages = list(pool.map(lambda target: self._http_get(target, headers), urls))
            except Exception:
                pages = [self._http_get(target, headers) for target in urls]

            seen_ids = set()
            for page_html in pages:
                for item in _parse_list(page_html, True):
                    video_id = item.get('vod_id')
                    if video_id in seen_ids:
                        continue
                    title = item.get('title') or ''
                    if keyword not in title:
                        continue
                    seen_ids.add(video_id)
                    items.append(item)
            pagecount = 1

        _strip_title(items)
        return {
            'page': page,
            'pagecount': pagecount,
            'limit': PAGE_SIZE,
            'total': pagecount * PAGE_SIZE,
            'list': items,
        }

    def _weibo_best(self, bid):
        if not self.weibo_cookie or not bid:
            return ''
        headers = {
            'User-Agent': self.ua_pc,
            'Accept': 'application/json, text/plain, */*',
            'Referer': 'https://weibo.com/',
            'X-Requested-With': 'XMLHttpRequest',
            'Cookie': self.weibo_cookie,
        }
        url = 'https://weibo.com/ajax/statuses/show?id=' + urllib.parse.quote(bid, safe='')
        content = self._http_get(url, headers=headers, timeout=15)
        if not content:
            return ''
        try:
            obj = json.loads(content)
        except (TypeError, ValueError):
            return ''
        if not isinstance(obj, dict) or obj.get('ok') == -100:
            return ''
        return _best_playback(obj)

    def playerContent(self, flag='', id='', vipFlags=None):
        fallback = {
            'parse': 1,
            'url': '',
            'header': self._play_headers(),
        }
        bid = _extract_bid(_pick_id(id))
        if not bid:
            return fallback

        if self.weibo_cookie:
            best = self._weibo_best(bid)
            if best:
                return {
                    'parse': 0,
                    'url': best,
                    'header': self._play_headers(),
                }

        api = 'https://m.weibo.cn/statuses/show?id=' + urllib.parse.quote(bid, safe='')
        content = self._http_get(api, self._weibo_headers())
        if not content:
            return fallback

        video_url = ''
        try:
            obj = json.loads(content)
        except (TypeError, ValueError):
            obj = None
        if isinstance(obj, dict) and isinstance(obj.get('data'), dict):
            video_url = _find_video(obj.get('data'))
        if not video_url:
            video_url = _regex_video(content)
        if not video_url:
            return fallback
        return {
            'parse': 0,
            'url': video_url,
            'header': self._play_headers(),
        }

    def localProxy(self, param=None):
        return None

