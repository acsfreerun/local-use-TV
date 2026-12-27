# -*- coding: utf-8 -*-
import base64
import html
import json
import math
import re
import sys
import time
import urllib.error
import urllib.parse
import urllib.request

try:
    sys.path.append('..')
    from base.spider import Spider as _BaseSpider
except Exception:
    _BaseSpider = object


DEFAULT_HOST = 'https://www.cycani.org'
DEFAULT_USERNAME = 'acsfreee'
DEFAULT_PASSWORD = 'zxc123qwe'
DEFAULT_PLAY_MODE = 'direct'
UA = 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36'
PAGE_SIZE = 24
SECTION_PAGE_SIZE = 100
MAX_SECTION_PAGES = 50
FALLBACK_PROXY_BASE = 'http://127.0.0.1:9978/proxy?do=py&'

CLASSES = [
    {'type_id': '1', 'type_name': 'TV番组'},
    {'type_id': '2', 'type_name': '剧场番组'},
]

TAG_PLACEHOLDERS = ('分类资源不代表全部资源',)

ORDER_OPTIONS = [
    {'n': '更新时间', 'v': 'update_time'},
    {'n': '热度', 'v': 'hits'},
    {'n': '评分', 'v': 'score'},
]

FILTER_KEYS = ('tag', 'area', 'language', 'year', 'order_by')


def _strip_bearer(value):
    text = str(value or '')
    if text.startswith('Bearer '):
        return text[7:]
    return text


def _clean(value):
    if value is None:
        return ''
    text = html.unescape(str(value))
    text = re.sub(r'<[^>]+>', '', text)
    text = re.sub(r'[\x00-\x1f\x7f]', '', text)
    text = re.sub(r'\s+', ' ', text)
    return text.strip()


def _normalize_pic(value, host):
    text = '' if value is None else str(value)
    if not text:
        return ''
    if text.startswith('//'):
        return 'https:' + text
    if text.startswith('http'):
        return text
    if text.startswith('/'):
        return host + text
    return text


def _format_score(value):
    if value is None or value == '':
        return ''
    try:
        score = float(value)
    except (TypeError, ValueError):
        return ''
    if not math.isfinite(score) or score <= 0:
        return ''
    rounded = math.floor(score * 10 + 0.5) / 10.0
    return '{:.1f}'.format(rounded)


def _parse_int(value, default=0):
    if value is None or isinstance(value, bool):
        return default
    if isinstance(value, int):
        return value
    if isinstance(value, float):
        if not math.isfinite(value):
            return default
        return int(value)
    match = re.match(r'^\s*[+-]?[0-9]+', str(value))
    if not match:
        return default
    try:
        return int(match.group(0))
    except ValueError:
        return default


def _url_value(value):
    if isinstance(value, bool):
        return 'true' if value else 'false'
    return str(value)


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


class Spider(_BaseSpider):
    def __init__(self):
        super().__init__()
        self.host = DEFAULT_HOST
        self.token = ''
        self.username = DEFAULT_USERNAME
        self.password = DEFAULT_PASSWORD
        self.play_mode = DEFAULT_PLAY_MODE

    def init(self, extend=""):
        self.token = ''
        self.username = DEFAULT_USERNAME
        self.password = DEFAULT_PASSWORD
        self.play_mode = DEFAULT_PLAY_MODE

        config = None
        if isinstance(extend, dict):
            config = extend
        elif isinstance(extend, str):
            text = extend.strip()
            if text.startswith('{'):
                try:
                    parsed = json.loads(text)
                    if isinstance(parsed, dict):
                        config = parsed
                except (TypeError, ValueError):
                    config = None
            elif text:
                self.token = _strip_bearer(text)
        elif extend is not None:
            self.token = _strip_bearer(extend)

        if isinstance(config, dict):
            if config.get('token'):
                self.token = _strip_bearer(config.get('token'))
            if config.get('username'):
                self.username = str(config.get('username')).strip()
            if config.get('password'):
                self.password = str(config.get('password'))
            if config.get('host'):
                self.host = re.sub(r'/+$', '', str(config.get('host')))
            if config.get('mode'):
                mode = str(config.get('mode')).strip().lower()
                if mode in ('direct', 'redirect', 'proxy', 'stream'):
                    self.play_mode = 'redirect' if mode == 'proxy' else mode
        return ''

    def getName(self):
        return '次元城'

    def getDependence(self):
        return []

    def isVideoFormat(self, url):
        text = '' if url is None else str(url)
        if not text:
            return False
        markers = ('/proxy?do=js', '/proxy?do=py', 'cycstream.com', 'cycr2.top', 'cycani.org')
        if any(marker in text for marker in markers):
            return True
        return bool(re.search(r'\.(?:mp4|m3u8|flv|mkv|avi|mov|webm|ts|mp3|mpd)(?:\?|#|$)', text, re.I))

    def manualVideoCheck(self):
        return False

    def destroy(self):
        pass

    def sniffer(self):
        return False

    def _base_headers(self):
        return {
            'User-Agent': UA,
            'Accept': 'application/json',
            'X-App-Name': 'cyc_web',
            'X-Time-Zone': 'Asia/Shanghai',
            'X-App-Version': 'cycweb',
            'Referer': self.host + '/',
            'Origin': self.host,
        }

    def _play_headers(self):
        return {
            'User-Agent': UA,
            'Referer': self.host + '/',
            'Origin': self.host,
        }

    def _fetch(self, url, headers=None, data=None, timeout=15):
        request = urllib.request.Request(url, data=data, headers=dict(headers or {}))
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

    def _api_req(self, path, params=None, auth=False, token=None, post=False, body=None):
        url = self.host + '/api' + str(path)
        if params:
            pairs = []
            for key, value in params.items():
                if value is None:
                    continue
                pairs.append(
                    urllib.parse.quote(str(key), safe='') + '=' +
                    urllib.parse.quote(_url_value(value), safe='')
                )
            if pairs:
                url += '?' + '&'.join(pairs)

        headers = self._base_headers()
        if auth and token:
            headers['Authorization'] = 'Bearer ' + _strip_bearer(token)

        data = None
        if post:
            payload = {} if body is None else body
            data = json.dumps(payload, ensure_ascii=False, separators=(',', ':')).encode('utf-8')
            headers['Content-Type'] = 'application/json'

        status, raw, content_type = self._fetch(url, headers=headers, data=data)
        if status == 0 or not raw:
            return None
        content = _decode_response(raw, content_type)
        if not content:
            return None
        try:
            obj = json.loads(content)
        except (TypeError, ValueError):
            return None
        if isinstance(obj, (dict, list)):
            return obj
        return None

    def _api_data(self, path, params=None, auth=False, token=None, post=False, body=None):
        obj = self._api_req(
            path,
            params=params,
            auth=auth,
            token=token,
            post=post,
            body=body,
        )
        if isinstance(obj, dict) and obj.get('code') == 0:
            return obj.get('data')
        return None

    @staticmethod
    def _b64_url_decode(value):
        text = str(value or '').replace('-', '+').replace('_', '/')
        text += '=' * (-len(text) % 4)
        return base64.b64decode(text.encode('ascii')).decode('utf-8', 'replace')

    def _jwt_exp(self, token):
        try:
            token_text = _strip_bearer(token)
            parts = token_text.split('.')
            if len(parts) < 2:
                return None
            payload = json.loads(self._b64_url_decode(parts[1]))
            if not isinstance(payload, dict) or not payload.get('exp'):
                return None
            return float(payload.get('exp')) - int(time.time())
        except Exception:
            return None

    def _do_login(self):
        if not self.username or not self.password:
            return ''
        obj = self._api_req(
            '/auth/login',
            auth=False,
            post=True,
            body={'username': self.username, 'password': self.password},
        )
        if not isinstance(obj, dict) or obj.get('code') != 0:
            return ''
        data = obj.get('data') if isinstance(obj.get('data'), dict) else {}
        return _strip_bearer(data.get('token') or '')

    def _refresh_token(self, token):
        obj = self._api_req('/auth/refresh', auth=True, token=token, post=True, body={})
        if isinstance(obj, dict) and obj.get('code') == 0:
            data = obj.get('data') if isinstance(obj.get('data'), dict) else {}
            new_token = _strip_bearer(data.get('token') or '')
            if new_token:
                return new_token
        return self._do_login()

    def _ensure_token(self):
        if not self.token:
            login_token = self._do_login()
            if login_token:
                self.token = login_token
            return self.token
        remaining = self._jwt_exp(self.token)
        if remaining is not None and remaining > 86400:
            return self.token
        new_token = self._refresh_token(self.token)
        if new_token:
            self.token = new_token
        return self.token

    def _build_item(self, video):
        if not isinstance(video, dict):
            return None
        video_id = video.get('video_id')
        if video_id is None:
            video_id = video.get('id')
        if video_id is None:
            return None
        score_text = _format_score(video.get('score'))
        remark = score_text
        if not remark:
            remark = video.get('remarks') or ''
            if not remark and video.get('total'):
                remark = '更新至' + str(video.get('total')) + '集'
        return {
            'vod_id': str(video_id),
            'vod_name': _clean(video.get('title') or ''),
            'vod_pic': _normalize_pic(video.get('cover_url') or '', self.host),
            'vod_remarks': _clean(remark),
            'vod_score': score_text,
        }

    @staticmethod
    def _join_names(value):
        if not value:
            return ''
        if not isinstance(value, (list, tuple)):
            return _clean(value)
        names = [_clean(item) for item in value]
        return ', '.join(name for name in names if name)

    @staticmethod
    def _to_filter_options(values):
        options = [{'n': '全部', 'v': ''}]
        seen = set()
        if not values:
            return options
        for raw in values:
            text = '' if raw is None else str(raw).strip()
            if not text or text in seen or text in TAG_PLACEHOLDERS:
                continue
            seen.add(text)
            options.append({'n': text, 'v': text})
        return options

    def _build_filter_groups(self, zone):
        zone_filters = zone.get('filters') if isinstance(zone, dict) else {}
        if not isinstance(zone_filters, dict):
            zone_filters = {}

        groups = []
        categories = self._to_filter_options(zone_filters.get('categories'))
        if len(categories) > 1:
            groups.append({'key': 'tag', 'name': '题材', 'value': categories})

        areas = self._to_filter_options(zone_filters.get('areas'))
        if len(areas) > 1:
            groups.append({'key': 'area', 'name': '地区', 'value': areas})

        languages = self._to_filter_options(zone_filters.get('languages'))
        if len(languages) > 1:
            groups.append({'key': 'language', 'name': '语言', 'value': languages})

        years = self._to_filter_options(zone_filters.get('years'))
        if len(years) > 1:
            groups.append({'key': 'year', 'name': '年份', 'value': years})

        groups.append({
            'key': 'order_by',
            'name': '排序',
            'value': [dict(option) for option in ORDER_OPTIONS],
        })
        return groups

    def homeContent(self, filter=False):
        classes = [dict(item) for item in CLASSES]
        filters = {}
        try:
            data = self._api_data('/video-zones')
            zones = data.get('list') if isinstance(data, dict) else []
            if isinstance(zones, list) and zones:
                parsed_classes = []
                parsed_filters = {}
                for zone in zones:
                    if not isinstance(zone, dict):
                        continue
                    zone_id = zone.get('id')
                    if zone_id is None:
                        continue
                    type_id = str(zone_id)
                    type_name = _clean(zone.get('name') or '') or ('分区' + type_id)
                    parsed_classes.append({'type_id': type_id, 'type_name': type_name})
                    parsed_filters[type_id] = self._build_filter_groups(zone)
                if parsed_classes:
                    classes = parsed_classes
                    filters = parsed_filters
        except Exception:
            pass
        return {'class': classes, 'filters': filters}

    def _fetch_recommend(self):
        items = []
        try:
            data = self._api_data('/index/recommend')
            sections = data.get('list') if isinstance(data, dict) else []
            if isinstance(sections, list) and sections:
                for section in sections:
                    if not isinstance(section, dict):
                        continue
                    videos = section.get('videos') or []
                    if not isinstance(videos, list):
                        continue
                    for video in videos:
                        item = self._build_item(video)
                        if item:
                            items.append(item)
        except Exception:
            pass
        return items

    def homeVideoContent(self):
        return {'list': self._fetch_recommend()[:30]}

    def categoryContent(self, tid='', pg=1, filter=False, extend=None):
        page = _parse_int(pg, 1)
        if page < 1:
            page = 1

        extend_data = extend
        if isinstance(extend_data, str):
            try:
                extend_data = json.loads(extend_data)
            except (TypeError, ValueError):
                extend_data = None
        if not isinstance(extend_data, dict):
            extend_data = {}

        params = {
            'zone_id': str(tid),
            'page': page,
            'page_size': PAGE_SIZE,
        }
        for key in FILTER_KEYS:
            value = extend_data.get(key)
            if value is None:
                continue
            text = str(value).strip()
            if text:
                params[key] = text

        items = []
        total = 0
        try:
            data = self._api_data('/videos', params=params)
            if isinstance(data, dict):
                videos = data.get('list') or []
                if isinstance(videos, list):
                    for video in videos:
                        item = self._build_item(video)
                        if item:
                            items.append(item)
                pager = data.get('pager') if isinstance(data.get('pager'), dict) else {}
                total = _parse_int(pager.get('total'), 0)
        except Exception:
            pass

        pagecount = math.ceil(total / PAGE_SIZE) if total > 0 else 1
        return {
            'page': page,
            'pagecount': pagecount,
            'limit': PAGE_SIZE,
            'total': total,
            'list': items,
        }

    def searchContent(self, key='', quick=False, pg=None):
        page_input = pg
        if page_input is None:
            if isinstance(quick, (int, float)) or (isinstance(quick, str) and quick != ''):
                page_input = quick
                quick = False
            else:
                page_input = 1
        page = _parse_int(page_input, 1)
        if page < 1:
            page = 1

        items = []
        total = 0
        keyword = _clean(key)
        if keyword:
            try:
                data = self._api_data(
                    '/videos/search',
                    params={'q': keyword, 'page': page, 'page_size': PAGE_SIZE},
                )
                if isinstance(data, dict):
                    videos = data.get('list') or []
                    if isinstance(videos, list):
                        for video in videos:
                            item = self._build_item(video)
                            if item:
                                items.append(item)
                    pager = data.get('pager') if isinstance(data.get('pager'), dict) else {}
                    total = _parse_int(pager.get('total'), 0)
            except Exception:
                pass

        pagecount = math.ceil(total / PAGE_SIZE) if total > 0 else 1
        return {
            'page': page,
            'pagecount': pagecount,
            'limit': PAGE_SIZE,
            'total': total,
            'list': items,
        }

    def _fetch_sections(self, video_id, player_code):
        episodes = []
        page = 1
        while page <= MAX_SECTION_PAGES:
            data = self._api_data(
                '/videos/' + str(video_id) + '/sections',
                params={
                    'player_code': player_code,
                    'page': page,
                    'page_size': SECTION_PAGE_SIZE,
                },
            )
            if not isinstance(data, dict):
                break
            entries = data.get('list') or []
            if not isinstance(entries, list):
                break
            episodes.extend(entries)
            pager = data.get('pager') if isinstance(data.get('pager'), dict) else {}
            total = _parse_int(pager.get('total'), 0)
            if not entries or page * SECTION_PAGE_SIZE >= total:
                break
            page += 1
        return episodes

    @staticmethod
    def _pick_id(value):
        if value is None:
            return ''
        if isinstance(value, (list, tuple)):
            return str(value[0]) if value else ''
        if isinstance(value, str):
            return value
        return str(value)

    def detailContent(self, ids=''):
        video_id = self._pick_id(ids)
        if not video_id:
            return {'list': []}

        data = self._api_data('/videos/' + video_id)
        if not isinstance(data, dict):
            return {'list': []}

        year_value = data.get('year')
        year = '' if year_value is None or year_value == '' else str(year_value)
        vod = {
            'vod_id': video_id,
            'vod_name': _clean(data.get('title') or ''),
            'vod_pic': _normalize_pic(data.get('cover_url') or '', self.host),
            'vod_year': year,
            'vod_area': _clean(data.get('area') or ''),
            'vod_actor': self._join_names(data.get('actor')),
            'vod_director': self._join_names(data.get('director')),
            'vod_remarks': _clean(data.get('remarks') or ''),
            'vod_content': _clean(data.get('description') or ''),
            'vod_score': _format_score(data.get('score')),
            'vod_play_from': '',
            'vod_play_url': '',
        }

        play_from = []
        play_urls = []
        play_lines = data.get('play_from') or []
        if isinstance(play_lines, list):
            for line in play_lines:
                if not isinstance(line, dict):
                    continue
                code = line.get('code') or ''
                line_name = _clean(line.get('title') or '') or '默认线路'
                episodes = self._fetch_sections(video_id, code)
                parts = []
                for index, episode in enumerate(episodes):
                    if not isinstance(episode, dict):
                        continue
                    episode_id = episode.get('id')
                    if episode_id is None:
                        continue
                    episode_title = _clean(episode.get('title') or '') or ('第' + str(index + 1) + '集')
                    parts.append(episode_title + '$' + str(episode_id))
                if parts:
                    play_from.append(line_name)
                    play_urls.append('#'.join(parts))

        vod['vod_play_from'] = '$$$'.join(play_from)
        vod['vod_play_url'] = '$$$'.join(play_urls)
        return {'list': [vod]}

    @staticmethod
    def _token_from_flags(flags):
        if not flags:
            return ''
        if isinstance(flags, str) and flags.strip().startswith('['):
            try:
                parsed_flags = json.loads(flags)
            except (TypeError, ValueError):
                parsed_flags = None
            if isinstance(parsed_flags, list):
                return Spider._token_from_flags(parsed_flags)
        values = flags if isinstance(flags, (list, tuple)) else [flags]
        for value in values:
            if isinstance(value, dict):
                token = value.get('token')
                if token:
                    return _strip_bearer(token)
                continue
            if not isinstance(value, str):
                continue
            text = value.strip()
            if not text.startswith('{'):
                continue
            try:
                obj = json.loads(text)
            except (TypeError, ValueError):
                continue
            if isinstance(obj, dict) and obj.get('token'):
                return _strip_bearer(obj.get('token'))
        return ''

    def _build_proxy_url(self, video_url):
        base = ''
        getter = getattr(self, 'getProxyUrl', None)
        if callable(getter):
            try:
                base = str(getter() or '')
            except Exception:
                base = ''
        if not base:
            base = FALLBACK_PROXY_BASE
        if '?' in base:
            base = base.rstrip('&?') + '&'
        else:
            base += '?'
        return (
            base +
            'url=' + urllib.parse.quote(video_url, safe='') +
            '&ext=.mp4'
        )

    def playerContent(self, flag='', id='', vipFlags=None):
        fallback = {
            'parse': 1,
            'url': '',
            'header': self._play_headers(),
        }
        section_id = self._pick_id(id).strip()
        if not section_id:
            return fallback

        token = self._token_from_flags(vipFlags)
        if not token:
            token = self._ensure_token()

        path = '/v2/sections/' + section_id + '/play-url'
        obj = self._api_req(path, auth=True, token=token)
        data = obj.get('data') if isinstance(obj, dict) else None

        if isinstance(obj, dict) and obj.get('code') == 401:
            new_token = self._refresh_token(token)
            if new_token:
                self.token = new_token
                obj = self._api_req(path, auth=True, token=new_token)
                data = obj.get('data') if isinstance(obj, dict) else None

        if isinstance(data, dict) and data.get('url'):
            video_url = re.sub(r'\\/', '/', str(data.get('url')))
            if self.play_mode == 'direct':
                return {
                    'parse': 0,
                    'url': video_url,
                    'header': self._play_headers(),
                }
            return {
                'parse': 0,
                'url': self._build_proxy_url(video_url),
                'header': self._play_headers(),
            }
        return fallback

    def _extract_proxy_url(self, params):
        candidates = []
        if isinstance(params, dict):
            if params.get('url') is not None:
                candidates.append(params.get('url'))
            candidates.extend(params.values())
        elif isinstance(params, str):
            text = params.strip()
            if text.startswith('{'):
                try:
                    return self._extract_proxy_url(json.loads(text))
                except (TypeError, ValueError):
                    return ''
            decoded = urllib.parse.unquote(text)
            if decoded.startswith('http'):
                return decoded
            query = text[1:] if text.startswith('?') else text
            parsed = urllib.parse.parse_qs(query, keep_blank_values=True)
            if parsed.get('url'):
                candidates.extend(parsed.get('url'))
            for values in parsed.values():
                candidates.extend(values)
        else:
            return ''

        for candidate in candidates:
            value = '' if candidate is None else str(candidate)
            if value.startswith('http'):
                return value
            decoded = urllib.parse.unquote(value)
            if decoded.startswith('http'):
                return decoded
        return ''

    def localProxy(self, param=None):
        real_url = self._extract_proxy_url(param)
        if not real_url.startswith('http'):
            return [500, 'text/plain', 'bad proxy param']

        if self.play_mode == 'stream':
            status, raw, content_type = self._fetch(
                real_url,
                headers=self._play_headers(),
                timeout=20,
            )
            if status == 0 or status >= 400 or not raw:
                return [502, 'text/plain', 'fetch failed']
            return [200, 'video/mp4', raw]

        return [302, 'text/plain', '', {'Location': real_url}]

    def proxy(self, param=None):
        return self.localProxy(param)

