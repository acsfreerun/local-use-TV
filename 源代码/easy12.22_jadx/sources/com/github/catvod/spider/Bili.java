            package com.github.catvod.spider;

            import android.content.Context;
            import android.net.Uri;
            import android.text.TextUtils;
            import android.util.Log;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.merge.p038m.I;
            import com.github.catvod.spider.merge.p038m.k;
            import com.google.gson.JsonElement;
            import com.google.gson.JsonObject;
            import com.google.gson.JsonParser;
            import java.io.ByteArrayInputStream;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Locale;
            import java.util.Map;
            import java.util.TreeMap;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Bili extends Spider {
                private static String h;
                private static String lastOffset;
                private static String mid;
                private static final int[] mixinKeyEncTab = {46, 47, 18, 2, 53, 8, 23, 32, 15, 50, 10, 31, 58, 3, 45, 35, 27, 43, 5, 49, 33, 9, 42, 19, 29, 28, 14, 39, 12, 38, 41, 13, 37, 48, 7, 16, 24, 55, 40, 61, 26, 17, 0, 1, 60, 51, 30, 4, 22, 25, 54, 21, 56, 59, 6, 63, 57, 62, 11, 36, 20, 34, 44, 52};
                private static String wbiImgUrl;
                private static String wbiSubUrl;
                private JsonObject a;
                private boolean b;
                private boolean c;

                class Loader {
                    static volatile Bili a = new Bili();

                    private Loader() {
                    }
                }

                public Bili() {
                    try {
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://api.bilibili.com/x/web-interface/nav", i())).getJSONObject("data");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("wbi_img");
                        wbiImgUrl = jSONObject2.optString("img_url");
                        wbiSubUrl = jSONObject2.optString("sub_url");
                        mid = jSONObject.optString("mid");
                    } catch (JSONException | Exception unused) {
                    }
                }

                private static String g(com.github.catvod.spider.merge.p031f.c cVar, String str) {
                    return String.format(Locale.getDefault(), "<AdaptationSet>\n<ContentComponent contentType=\"%s\"/>\n<Representation id=\"%s\" bandwidth=\"%s\" codecs=\"%s\" mimeType=\"%s\" %s startWithSAP=\"%s\">\n<BaseURL>%s</BaseURL>\n<SegmentBase indexRange=\"%s\">\n<Initialization range=\"%s\"/>\n</SegmentBase>\n</Representation>\n</AdaptationSet>", cVar.h().split("/")[0], cVar.g() + "_" + cVar.c(), cVar.a(), cVar.d(), cVar.h(), str, cVar.k(), cVar.b().replace("&", "&amp;"), cVar.j().a(), cVar.j().b());
                }

                public static LinkedHashMap g(int i, String str) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("mid", str);
                    linkedHashMap.put("pn", String.valueOf(i));
                    linkedHashMap.put("ps", String.valueOf(30));
                    linkedHashMap.put("order", "pubdate");
                    linkedHashMap.put("tid", "0");
                    linkedHashMap.put("keyword", "");
                    linkedHashMap.put("platform", "web");
                    linkedHashMap.put("web_location", "1550101");
                    linkedHashMap.put("order_avoided", "true");
                    linkedHashMap.put("dm_img_list", "[]");
                    linkedHashMap.put("dm_img_str", "V2ViR0wgMS");
                    linkedHashMap.put("dm_cover_img_str", "SW50ZWwoUikgSEQgR3JhcGhpY3NJbnRlbA");
                    return linkedHashMap;
                }

                public static Bili get() {
                    return Loader.a;
                }

                private static String getMixinKey(String str, String str2) {
                    String strA = com.github.catvod.spider.merge.A.b.a(str, str2);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < 32; i++) {
                        sb.append(strA.charAt(mixinKeyEncTab[i]));
                    }
                    return sb.toString();
                }

                public static String getQuery(LinkedHashMap<String, Object> linkedHashMap) {
                    String mixinKey = getMixinKey(Uri.parse(wbiImgUrl).getLastPathSegment().split("\\.")[0], Uri.parse(wbiSubUrl).getLastPathSegment().split("\\.")[0]);
                    linkedHashMap.put("wts", Long.valueOf(System.currentTimeMillis() / 1000));
                    TreeMap treeMap = new TreeMap();
                    for (Map.Entry<String, Object> entry : linkedHashMap.entrySet()) {
                        if (!"w_rid".equals(entry.getKey())) {
                            treeMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    for (Map.Entry entry2 : treeMap.entrySet()) {
                        sb.append((String) entry2.getKey());
                        sb.append("=");
                        sb.append(URLEncoder.encode(entry2.getValue().toString()));
                        sb.append("&");
                    }
                    String strA = I.a(substring(sb.toString()) + mixinKey);
                    StringBuilder sb2 = new StringBuilder();
                    for (String str : linkedHashMap.keySet()) {
                        sb2.append(str);
                        sb2.append("=");
                        sb2.append(URLEncoder.encode(linkedHashMap.get(str).toString()));
                        sb2.append("&");
                    }
                    return substring(sb2.toString()) + "&w_rid=" + strA;
                }

                private static HashMap<String, String> h() {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("30280", "192000");
                    map.put("30232", "132000");
                    map.put("30216", "64000");
                    return map;
                }

                private static Map<String, String> i() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    String asString = h;
                    if (TextUtils.isEmpty(asString)) {
                        String strA = k.a(k.b("/bili_cookie.txt"));
                        asString = !TextUtils.isEmpty(strA) ? JsonParser.parseString(strA).getAsJsonObject().get("cookie").getAsString() : "";
                    }
                    if (TextUtils.isEmpty(asString)) {
                        asString = "";
                    }
                    map.put("cookie", asString.replace(",", "%2C"));
                    map.put("Referer", "https://www.bilibili.com/");
                    return map;
                }

                private static String j(com.github.catvod.spider.merge.p031f.c cVar) {
                    String str;
                    if (cVar.h().startsWith("video")) {
                        str = String.format(Locale.getDefault(), "height='%s' width='%s' frameRate='%s' sar='%s'", cVar.f(), cVar.l(), cVar.e(), cVar.i());
                    } else {
                        if (!cVar.h().startsWith("audio")) {
                            return "";
                        }
                        str = String.format("numChannels='2' sampleRate='%s'", h().get(cVar.g()));
                    }
                    return g(cVar, str);
                }

                public static Object[] proxy(Map<String, String> map) {
                    String str = map.get("aid");
                    String str2 = map.get("cid");
                    Map<String, String> mapI = i();
                    List listAsList = Arrays.asList("referer", "icy-metadata", "range", "connection", "accept-encoding", "user-agent", "cookie", "range");
                    for (String str3 : map.keySet()) {
                        if (listAsList.contains(str3)) {
                            ((HashMap) mapI).put(str3, map.get(str3));
                        }
                    }
                    String str4 = map.get("qn");
                    com.github.catvod.spider.merge.p031f.a aVarE = com.github.catvod.spider.merge.p031f.e.b(com.github.catvod.spider.merge.p036k.b.l("https://api.bilibili.com/x/player/playurl?avid=" + str + "&cid=" + str2 + "&qn=" + str4 + "&fnval=4048&fourk=1", i())).a().e();
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = new StringBuilder();
                    for (com.github.catvod.spider.merge.p031f.c cVar : aVarE.a()) {
                        Iterator<String> it = h().keySet().iterator();
                        while (it.hasNext()) {
                            if (cVar.g().equals(it.next())) {
                                sb2.append(j(cVar));
                            }
                        }
                    }
                    for (com.github.catvod.spider.merge.p031f.c cVar2 : aVarE.d()) {
                        if (cVar2.g().equals(str4)) {
                            sb.append(j(cVar2));
                        }
                    }
                    return new Object[]{200, "application/dash+xml", new ByteArrayInputStream(String.format(Locale.getDefault(), "<MPD xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"urn:mpeg:dash:schema:mpd:2011\" xsi:schemaLocation=\"urn:mpeg:dash:schema:mpd:2011 DASH-MPD.xsd\" type=\"static\" mediaPresentationDuration=\"PT%sS\" minBufferTime=\"PT%sS\" profiles=\"urn:mpeg:dash:profile:isoff-on-demand:2011\">\n<Period duration=\"PT%sS\" start=\"PT0S\">\n%s\n%s\n</Period>\n</MPD>", aVarE.b(), aVarE.c(), aVarE.b(), sb.toString(), sb2.toString()).getBytes())};
                }

                public static String substring(String str) {
                    return substring(str, 1);
                }

                public static String substring(String str, int i) {
                    return (str == null || str.length() <= i) ? str : str.substring(0, str.length() - i);
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    if (str.equals("我的关注")) {
                        return mybili(str, str2);
                    }
                    if (str.startsWith("bili_up_")) {
                        return mybiliup(str, str2);
                    }
                    if (str.equals("历史记录")) {
                        return mybilihistory(str, str2);
                    }
                    if (str.equals("最新动态")) {
                        return mybililatest(str, str2);
                    }
                    if (str.equals("其他分区")) {
                        return partition(str, str2);
                    }
                    String str3 = map.containsKey("order") ? map.get("order") : "totalrank";
                    String str4 = map.containsKey("duration") ? map.get("duration") : "0";
                    if (map.containsKey("tid")) {
                        str = str + " " + map.get("tid");
                    }
                    com.github.catvod.spider.merge.p031f.e eVarB = com.github.catvod.spider.merge.p031f.e.b(com.github.catvod.spider.merge.p036k.b.l("https://api.bilibili.com/x/web-interface/wbi/search/type?qv_id=" + com.github.catvod.spider.merge.A.a.m9b(32) + "&search_type=video&&web_location=1430654&w_rid=" + com.github.catvod.spider.merge.A.a.m9b(32) + "&keyword=" + URLEncoder.encode(str) + "&order=" + str3 + "&duration=" + str4 + "&page=" + str2, i()));
                    ArrayList arrayList = new ArrayList();
                    Iterator<com.github.catvod.spider.merge.f.e.a> it = com.github.catvod.spider.merge.f.e.a.a(eVarB.a().m()).iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().e());
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                public String detailContent(List<String> list) {
                    if (!this.b) {
                        h = TextUtils.isEmpty(h) ? k.a(k.d("/bili_cookie.txt")) : h;
                        com.github.catvod.spider.merge.p031f.b bVarA = com.github.catvod.spider.merge.p031f.e.b(com.github.catvod.spider.merge.p036k.b.l("https://api.bilibili.com/x/web-interface/nav", i())).a();
                        this.b = bVarA.m24k();
                        this.c = bVarA.s();
                    }
                    SpiderDebug.log("Bili detailContent id: " + list.get(0));
                    String str = list.get(0);
                    com.github.catvod.spider.merge.p031f.b bVarA2 = com.github.catvod.spider.merge.p031f.e.b(com.github.catvod.spider.merge.p036k.b.l("https://api.bilibili.com/x/web-interface/view?aid=" + str, i())).a();
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    eVar.j(list.get(0));
                    eVar.l(bVarA2.k());
                    eVar.k(bVarA2.n());
                    eVar.e(bVarA2.o());
                    eVar.h(bVarA2.f());
                    eVar.i(bVarA2.t().a());
                    eVar.o((bVarA2.g().longValue() / 60) + "分鐘");
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    com.github.catvod.spider.merge.p031f.b bVarA3 = com.github.catvod.spider.merge.p031f.e.b(com.github.catvod.spider.merge.p036k.b.l("https://api.bilibili.com/x/player/playurl?avid=" + str + "&cid=" + bVarA2.d() + "&qn=127&fnval=4048&fourk=1", i())).a();
                    for (int i = 0; i < bVarA3.b().size(); i++) {
                        int iIntValue = bVarA3.b().get(i).intValue();
                        if ((this.b || iIntValue <= 32) && (this.c || iIntValue <= 80)) {
                            arrayList2.add(bVarA3.b().get(i));
                            arrayList.add(bVarA3.a().get(i));
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (com.github.catvod.spider.merge.p031f.d dVar : bVarA2.j()) {
                        arrayList3.add(dVar.b() + "$" + str + "+" + dVar.a() + "+" + TextUtils.join(":", arrayList2) + "+" + TextUtils.join(":", arrayList));
                    }
                    linkedHashMap.put("B站", TextUtils.join("#", arrayList3));
                    eVar.m(TextUtils.join("$$$", linkedHashMap.keySet()));
                    eVar.n(TextUtils.join("$$$", linkedHashMap.values()));
                    return com.github.catvod.spider.merge.p028c.c.m(eVar);
                }

                public String homeContent(boolean z) {
                    JsonObject jsonObject = this.a;
                    if (jsonObject.has("n")) {
                        String asString = jsonObject.get("n").getAsString();
                        if (asString.equals("哔哩合集")) {
                            return "{\"class\":[{\"type_name\":\"我的关注\",\"type_id\":\"我的关注\"},{\"type_name\":\"最新动态\",\"type_id\":\"最新动态\"},{\"type_name\":\"历史记录\",\"type_id\":\"历史记录\"},{\"type_name\":\"搞笑\",\"type_id\":\"搞笑\"},{\"type_name\":\"游戏\",\"type_id\":\"游戏\"},{\"type_name\":\"影视集锦\",\"type_id\":\"影视集锦\"},{\"type_name\":\"科技数码\",\"type_id\":\"科技数码\"},{\"type_name\":\"音乐\",\"type_id\":\"音乐\"},{\"type_name\":\"明星娱乐\",\"type_id\":\"明星娱乐\"},{\"type_name\":\"三农\",\"type_id\":\"三农\"},{\"type_name\":\"播客\",\"type_id\":\"播客\"},{\"type_name\":\"体育运动\",\"type_id\":\"体育运动\"},{\"type_name\":\"知识\",\"type_id\":\"知识\"},{\"type_name\":\"美妆穿搭\",\"type_id\":\"美妆穿搭\"},{\"type_name\":\"VLOG\",\"type_id\":\"VLOG\"},{\"type_name\":\"动物星球\",\"type_id\":\"动物星球\"},{\"type_name\":\"家庭生活\",\"type_id\":\"家庭生活\"},{\"type_name\":\"美食\",\"type_id\":\"美食\"},{\"type_name\":\"动画漫画\",\"type_id\":\"动画漫画\"},{\"type_name\":\"汽车\",\"type_id\":\"汽车\"},{\"type_name\":\"手工绘画\",\"type_id\":\"手工绘画\"},{\"type_name\":\"资讯\",\"type_id\":\"资讯\"},{\"type_name\":\"舞蹈\",\"type_id\":\"舞蹈\"}],\"filters\":{\"搞笑\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}],\"游戏\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}],\"影视集锦\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}],\"科技数码\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}],\"音乐\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}],\"明星娱乐\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}],\"三农\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}],\"播客\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}],\"体育运动\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}],\"知识\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}],\"美妆穿搭\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}],\"VLOG\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}],\"动物星球\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}],\"家庭生活\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}],\"美食\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}],\"动画漫画\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}],\"汽车\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}],\"手工绘画\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}],\"资讯\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}],\"舞蹈\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}]}}";
                        }
                        if (asString.equals("哔哩听书")) {
                            return "{\"class\":[{\"type_name\":\"有声小说\",\"type_id\":\"有声小说\"},{\"type_name\":\"玄幻有声小说\",\"type_id\":\"玄幻有声小说\"},{\"type_name\":\"奇幻有声小说\",\"type_id\":\"奇幻有声小说\"},{\"type_name\":\"都市有声小说\",\"type_id\":\"都市有声小说\"},{\"type_name\":\"言情有声小说\",\"type_id\":\"言情有声小说\"},{\"type_name\":\"武侠有声小说\",\"type_id\":\"武侠有声小说\"},{\"type_name\":\"仙侠有声小说\",\"type_id\":\"仙侠有声小说\"},{\"type_name\":\"科幻有声小说\",\"type_id\":\"科幻有声小说\"},{\"type_name\":\"重生有声小说\",\"type_id\":\"重生有声小说\"},{\"type_name\":\"穿越有声小说\",\"type_id\":\"穿越有声小说\"},{\"type_name\":\"恐怖惊悚有声小说\",\"type_id\":\"恐怖惊悚有声小说\"},{\"type_name\":\"网游竞技有声小说\",\"type_id\":\"网游竞技有声小说\"}]}";
                        }
                        if (asString.equals("哔哩戏曲")) {
                            return "{\"class\":[{\"type_name\":\"二人转\",\"type_id\":\"二人转\"},{\"type_name\":\"潮剧\",\"type_id\":\"潮剧\"},{\"type_name\":\"粤剧\",\"type_id\":\"粤剧\"},{\"type_name\":\"京剧\",\"type_id\":\"京剧\"},{\"type_name\":\"越剧\",\"type_id\":\"越剧\"},{\"type_name\":\"芗剧\",\"type_id\":\"芗剧\"},{\"type_name\":\"蒲剧\",\"type_id\":\"蒲剧\"},{\"type_name\":\"闽剧\",\"type_id\":\"闽剧\"},{\"type_name\":\"喊麦\",\"type_id\":\"喊麦\"},{\"type_name\":\"陕北说书\",\"type_id\":\"陕北说书\"},{\"type_name\":\"庐剧\",\"type_id\":\"庐剧\"},{\"type_name\":\"吕剧\",\"type_id\":\"吕剧\"},{\"type_name\":\"眉户\",\"type_id\":\"眉户\"},{\"type_name\":\"歌仔戏\",\"type_id\":\"歌仔戏\"},{\"type_name\":\"黄梅戏\",\"type_id\":\"黄梅戏\"},{\"type_name\":\"黄梅戏\",\"type_id\":\"黄梅戏\"},{\"type_name\":\"评剧\",\"type_id\":\"评剧\"},{\"type_name\":\"豫剧\",\"type_id\":\"豫剧\"},{\"type_name\":\"沪剧\",\"type_id\":\"沪剧\"},{\"type_name\":\"昆曲\",\"type_id\":\"昆曲\"},{\"type_name\":\"花鼓戏\",\"type_id\":\"花鼓戏\"},{\"type_name\":\"超清潮剧\",\"type_id\":\"超清潮剧\"},{\"type_name\":\"百花潮剧院\",\"type_id\":\"百花潮剧院\"},{\"type_name\":\"香港潮剧\",\"type_id\":\"香港潮剧\"},{\"type_name\":\"潮剧院\",\"type_id\":\"潮剧院\"},{\"type_name\":\"潮剧团\",\"type_id\":\"潮剧团\"},{\"type_name\":\"潮剧全剧\",\"type_id\":\"潮剧全剧\"},{\"type_name\":\"潮剧选段\",\"type_id\":\"潮剧选段\"},{\"type_name\":\"名家潮剧\",\"type_id\":\"名家潮剧\"},{\"type_name\":\"潮汕小品\",\"type_id\":\"潮汕小品\"},{\"type_name\":\"潮汕讲古\",\"type_id\":\"潮汕讲古\"},{\"type_name\":\"河北梆子\",\"type_id\":\"河北梆子\"},{\"type_name\":\"梆子腔\",\"type_id\":\"梆子腔\"},{\"type_name\":\"晋剧\",\"type_id\":\"晋剧\"},{\"type_name\":\"龙江剧\",\"type_id\":\"龙江剧\"},{\"type_name\":\"越调\",\"type_id\":\"越调\"},{\"type_name\":\"河南曲剧\",\"type_id\":\"河南曲剧\"},{\"type_name\":\"山东梆子\",\"type_id\":\"山东梆子\"},{\"type_name\":\"淮剧\",\"type_id\":\"淮剧\"},{\"type_name\":\"滑稽戏\",\"type_id\":\"滑稽戏\"},{\"type_name\":\"婺剧\",\"type_id\":\"婺剧\"},{\"type_name\":\"绍剧\",\"type_id\":\"绍剧\"},{\"type_name\":\"徽剧\",\"type_id\":\"徽剧\"},{\"type_name\":\"雁剧\",\"type_id\":\"雁剧\"},{\"type_name\":\"上党梆子\",\"type_id\":\"上党梆子\"},{\"type_name\":\"秦腔\",\"type_id\":\"秦腔\"},{\"type_name\":\"武安平调\",\"type_id\":\"武安平调\"},{\"type_name\":\"二人台\",\"type_id\":\"二人台\"},{\"type_name\":\"吉剧\",\"type_id\":\"吉剧\"},{\"type_name\":\"高腔\",\"type_id\":\"高腔\"}]}";
                        }
                        if (asString.equals("哔哩相声")) {
                            return "{\"class\":[{\"type_name\":\"单口相声\",\"type_id\":\"单口相声\"},{\"type_name\":\"群口相声\",\"type_id\":\"群口相声\"},{\"type_name\":\"德云社\",\"type_id\":\"德云社\"},{\"type_name\":\"青曲社\",\"type_id\":\"青曲社\"},{\"type_name\":\"郭德纲\",\"type_id\":\"郭德纲\"},{\"type_name\":\"岳云鹏\",\"type_id\":\"岳云鹏\"},{\"type_name\":\"曹云金\",\"type_id\":\"曹云金\"}]}";
                        }
                        if (asString.equals("哔哩小品")) {
                            return "{\"class\":[{\"type_name\":\"春晚小品\",\"type_id\":\"春晚小品\"},{\"type_name\":\"赵本山\",\"type_id\":\"赵本山\"},{\"type_name\":\"陈佩斯\",\"type_id\":\"陈佩斯\"},{\"type_name\":\"冯巩\",\"type_id\":\"冯巩\"},{\"type_name\":\"宋小宝\",\"type_id\":\"宋小宝\"},{\"type_name\":\"赵丽蓉\",\"type_id\":\"赵丽蓉\"},{\"type_name\":\"郭达\",\"type_id\":\"郭达\"},{\"type_name\":\"潘长江\",\"type_id\":\"潘长江\"},{\"type_name\":\"郭冬临\",\"type_id\":\"郭冬临\"},{\"type_name\":\"严顺开\",\"type_id\":\"严顺开\"},{\"type_name\":\"文松\",\"type_id\":\"文松\"},{\"type_name\":\"开心麻花\",\"type_id\":\"开心麻花\"}]}";
                        }
                        if (asString.equals("哔哩音乐")) {
                            return "{\"class\":[{\"type_name\":\"演唱会筛选\",\"type_id\":\"演唱会超清\"},{\"type_name\":\"粤语\",\"type_id\":\"粤语歌曲超清\"},{\"type_name\":\"热榜\",\"type_id\":\"2022年热们歌曲超清\"},{\"type_name\":\"抖音神曲\",\"type_id\":\"抖音神曲超清\"},{\"type_name\":\"经典老歌\",\"type_id\":\"经典老歌超清\"},{\"type_name\":\"DJ\",\"type_id\":\"DJ歌曲超清\"},{\"type_name\":\"网红翻唱\",\"type_id\":\"网红翻唱歌曲超清\"},{\"type_name\":\"韩国女团\",\"type_id\":\"韩国女团演唱会超清\"}],\"filters\":{\"演唱会超清\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"综合排序\",\"v\":\"0\"},{\"n\":\"最多点击\",\"v\":\"click\"},{\"n\":\"最新发布\",\"v\":\"pubdate\"},{\"n\":\"最多弹幕\",\"v\":\"dm\"},{\"n\":\"最多收藏\",\"v\":\"stow\"}]},{\"key\":\"tid\",\"name\":\"分类\",\"value\":[{\"n\":\"全部\",\"v\":\"演唱会超清\"},{\"n\":\"A阿杜\",\"v\":\"阿杜演唱会超清\"},{\"n\":\"A阿黛尔\",\"v\":\"阿黛尔演唱会超清\"},{\"n\":\"BBeyond\",\"v\":\"Beyond演唱会超清\"},{\"n\":\"BBy2\",\"v\":\"By2演唱会超清\"},{\"n\":\"BBIGBANG\",\"v\":\"BIGBANG演唱会超清\"},{\"n\":\"B布兰妮\",\"v\":\"布兰妮演唱会超清\"},{\"n\":\"B坂井泉水\",\"v\":\"坂井泉水演唱会超清\"},{\"n\":\"C陈奕迅\",\"v\":\"陈奕迅演唱会超清\"},{\"n\":\"C蔡依林\",\"v\":\"蔡依林演唱会超清\"},{\"n\":\"C初音未来\",\"v\":\"初音未来演唱会超清\"},{\"n\":\"C蔡健雅\",\"v\":\"蔡健雅演唱会超清\"},{\"n\":\"C陈小春\",\"v\":\"陈小春演唱会超清\"},{\"n\":\"C草蜢\",\"v\":\"草蜢演唱会超清\"},{\"n\":\"C陈慧娴\",\"v\":\"陈慧娴演唱会超清\"},{\"n\":\"C崔健\",\"v\":\"崔健演唱会超清\"},{\"n\":\"C仓木麻衣\",\"v\":\"仓木麻衣演唱会超清\"},{\"n\":\"D戴荃\",\"v\":\"戴荃演唱会超清\"},{\"n\":\"D动力火车\",\"v\":\"动力火车演唱会超清\"},{\"n\":\"D邓丽君\",\"v\":\"邓丽君演唱会超清\"},{\"n\":\"D丁当\",\"v\":\"丁当演唱会超清\"},{\"n\":\"D刀郎\",\"v\":\"刀郎演唱会超清\"},{\"n\":\"D邓紫棋\",\"v\":\"邓紫棋演唱会超清\"},{\"n\":\"D戴佩妮\",\"v\":\"戴佩妮演唱会超清\"},{\"n\":\"D邓丽君\",\"v\":\"邓丽君演唱会超清\"},{\"n\":\"F飞儿乐队\",\"v\":\"飞儿乐队演唱会超清\"},{\"n\":\"F费玉清\",\"v\":\"费玉清演唱会超清\"},{\"n\":\"F费翔\",\"v\":\"费翔演唱会超清\"},{\"n\":\"F方大同\",\"v\":\"方大同演唱会超清\"},{\"n\":\"F房东的猫\",\"v\":\"房东的猫演唱会超清\"},{\"n\":\"F凤飞飞\",\"v\":\"凤飞飞演唱会超清\"},{\"n\":\"F凤凰传奇\",\"v\":\"凤凰传奇演唱会超清\"},{\"n\":\"G郭采洁\",\"v\":\"郭采洁演唱会超清\"},{\"n\":\"G光良\",\"v\":\"光良演唱会超清\"},{\"n\":\"G郭静\",\"v\":\"郭静演唱会超清\"},{\"n\":\"G郭富城\",\"v\":\"郭富城演唱会超清\"},{\"n\":\"H胡彦斌\",\"v\":\"胡彦斌演唱会超清\"},{\"n\":\"H胡夏\",\"v\":\"胡夏演唱会超清\"},{\"n\":\"H韩红\",\"v\":\"韩红演唱会超清\"},{\"n\":\"H黄品源\",\"v\":\"黄品源演唱会超清\"},{\"n\":\"H黄小琥\",\"v\":\"黄小琥演唱会超清\"},{\"n\":\"H花儿乐队\",\"v\":\"花儿乐队演唱会超清\"},{\"n\":\"H黄家强\",\"v\":\"黄家强演唱会超清\"},{\"n\":\"H后街男孩\",\"v\":\"后街男孩演唱会超清\"},{\"n\":\"J经典老歌\",\"v\":\"经典老歌演唱会超清\"},{\"n\":\"J贾斯丁比伯\",\"v\":\"贾斯丁比伯演唱会超清\"},{\"n\":\"J金池\",\"v\":\"金池演唱会超清\"},{\"n\":\"J金志文\",\"v\":\"金志文演唱会超清\"},{\"n\":\"J焦迈奇\",\"v\":\"焦迈奇演唱会超清\"},{\"n\":\"K筷子兄弟\",\"v\":\"筷子兄弟演唱会超清\"},{\"n\":\"L李玟\",\"v\":\"李玟演唱会超清\"},{\"n\":\"L林忆莲\",\"v\":\"林忆莲演唱会超清\"},{\"n\":\"L李克勤\",\"v\":\"李克勤演唱会超清\"},{\"n\":\"L刘宪华\",\"v\":\"刘宪华演唱会超清\"},{\"n\":\"L李圣杰\",\"v\":\"李圣杰演唱会超清\"},{\"n\":\"L林宥嘉\",\"v\":\"林宥嘉演唱会超清\"},{\"n\":\"L梁静茹\",\"v\":\"梁静茹演唱会超清\"},{\"n\":\"L李健\",\"v\":\"李健演唱会超清\"},{\"n\":\"L林俊杰\",\"v\":\"林俊杰演唱会超清\"},{\"n\":\"L李玉刚\",\"v\":\"李玉刚演唱会超清\"},{\"n\":\"L林志炫\",\"v\":\"林志炫演唱会超清\"},{\"n\":\"L李荣浩\",\"v\":\"李荣浩演唱会超清\"},{\"n\":\"L李宇春\",\"v\":\"李宇春演唱会超清\"},{\"n\":\"L洛天依\",\"v\":\"洛天依演唱会超清\"},{\"n\":\"L林子祥\",\"v\":\"林子祥演唱会超清\"},{\"n\":\"L李宗盛\",\"v\":\"李宗盛演唱会超清\"},{\"n\":\"L黎明\",\"v\":\"黎明演唱会超清\"},{\"n\":\"L刘德华\",\"v\":\"刘德华演唱会超清\"},{\"n\":\"L罗大佑\",\"v\":\"罗大佑演唱会超清\"},{\"n\":\"L林肯公园\",\"v\":\"林肯公园演唱会超清\"},{\"n\":\"LLadyGaga\",\"v\":\"LadyGaga演唱会超清\"},{\"n\":\"L旅行团乐队\",\"v\":\"旅行团乐队演唱会超清\"},{\"n\":\"M莫文蔚\",\"v\":\"莫文蔚演唱会超清\"},{\"n\":\"M毛不易\",\"v\":\"毛不易演唱会超清\"},{\"n\":\"M梅艳芳\",\"v\":\"梅艳芳演唱会超清\"},{\"n\":\"M迈克尔杰克逊\",\"v\":\"迈克尔杰克逊演唱会超清\"},{\"n\":\"N南拳妈妈\",\"v\":\"南拳妈妈演唱会超清\"},{\"n\":\"P朴树\",\"v\":\"朴树演唱会超清\"},{\"n\":\"Q齐秦\",\"v\":\"齐秦演唱会超清\"},{\"n\":\"Q青鸟飞鱼\",\"v\":\"青鸟飞鱼演唱会超清\"},{\"n\":\"R容祖儿\",\"v\":\"容祖儿演唱会超清\"},{\"n\":\"R任贤齐\",\"v\":\"任贤齐演唱会超清\"},{\"n\":\"S水木年华\",\"v\":\"水木年华演唱会超清\"},{\"n\":\"S孙燕姿\",\"v\":\"孙燕姿演唱会超清\"},{\"n\":\"S苏打绿\",\"v\":\"苏打绿演唱会超清\"},{\"n\":\"SSHE\",\"v\":\"SHE演唱会超清\"},{\"n\":\"S孙楠\",\"v\":\"孙楠演唱会超清\"},{\"n\":\"T陶喆\",\"v\":\"陶喆演唱会超清\"},{\"n\":\"T谭咏麟\",\"v\":\"谭咏麟演唱会超清\"},{\"n\":\"T田馥甄\",\"v\":\"田馥甄演唱会超清\"},{\"n\":\"T谭维维\",\"v\":\"谭维维演唱会超清\"},{\"n\":\"T逃跑计划\",\"v\":\"逃跑计划演唱会超清\"},{\"n\":\"T田震\",\"v\":\"田震演唱会超清\"},{\"n\":\"T谭晶\",\"v\":\"谭晶演唱会超清\"},{\"n\":\"T屠洪刚\",\"v\":\"屠洪刚演唱会超清\"},{\"n\":\"T泰勒·斯威夫特\",\"v\":\"泰勒·斯威夫特演唱会超清\"},{\"n\":\"W王力宏\",\"v\":\"王力宏演唱会超清\"},{\"n\":\"W王杰\",\"v\":\"王杰演唱会超清\"},{\"n\":\"W吴克群\",\"v\":\"吴克群演唱会超清\"},{\"n\":\"W王心凌\",\"v\":\"王心凌演唱会超清\"},{\"n\":\"W王靖雯\",\"v\":\"好声音王靖雯演唱会超清\"},{\"n\":\"W汪峰\",\"v\":\"汪峰演唱会超清\"},{\"n\":\"W伍佰\",\"v\":\"伍佰演唱会超清\"},{\"n\":\"W王菲\",\"v\":\"王菲演唱会超清\"},{\"n\":\"W五月天\",\"v\":\"五月天演唱会超清\"},{\"n\":\"W汪苏泷\",\"v\":\"汪苏泷演唱会超清\"},{\"n\":\"X徐佳莹\",\"v\":\"徐佳莹演唱会超清\"},{\"n\":\"X弦子\",\"v\":\"弦子演唱会超清\"},{\"n\":\"X萧亚轩\",\"v\":\"萧亚轩演唱会超清\"},{\"n\":\"X许巍\",\"v\":\"许巍演唱会超清\"},{\"n\":\"X薛之谦\",\"v\":\"薛之谦演唱会超清\"},{\"n\":\"X许嵩\",\"v\":\"许嵩演唱会超清\"},{\"n\":\"X小虎队\",\"v\":\"小虎队演唱会超清\"},{\"n\":\"X萧敬腾\",\"v\":\"萧敬腾演唱会超清\"},{\"n\":\"X谢霆锋\",\"v\":\"谢霆锋演唱会超清\"},{\"n\":\"X徐小凤\",\"v\":\"徐小凤演唱会超清\"},{\"n\":\"X信乐队\",\"v\":\"信乐队演唱会超清\"},{\"n\":\"Y夜愿乐队\",\"v\":\"夜愿乐队演唱会超清\"},{\"n\":\"Y羽泉\",\"v\":\"羽泉演唱会超清\"},{\"n\":\"Y郁可唯\",\"v\":\"郁可唯演唱会超清\"},{\"n\":\"Y叶倩文\",\"v\":\"叶倩文演唱会超清\"},{\"n\":\"Y杨坤\",\"v\":\"杨坤演唱会超清\"},{\"n\":\"Y庾澄庆\",\"v\":\"庾澄庆演唱会超清\"},{\"n\":\"Y尤长靖\",\"v\":\"尤长靖演唱会超清\"},{\"n\":\"Y易烊千玺\",\"v\":\"易烊千玺演唱会超清\"},{\"n\":\"Y袁娅维\",\"v\":\"袁娅维演唱会超清\"},{\"n\":\"Y杨丞琳\",\"v\":\"杨丞琳演唱会超清\"},{\"n\":\"Y杨千嬅\",\"v\":\"杨千嬅演唱会超清\"},{\"n\":\"Y杨宗纬\",\"v\":\"杨宗纬演唱会超清\"},{\"n\":\"Z郑秀文\",\"v\":\"郑秀文演唱会超清\"},{\"n\":\"Z周杰伦\",\"v\":\"周杰伦演唱会超清\"},{\"n\":\"Z张学友\",\"v\":\"张学友演唱会超清\"},{\"n\":\"Z张信哲\",\"v\":\"张信哲演唱会超清\"},{\"n\":\"Z张宇\",\"v\":\"张宇演唱会超清\"},{\"n\":\"Z周华健\",\"v\":\"周华健演唱会超清\"},{\"n\":\"Z张韶涵\",\"v\":\"张韶涵演唱会超清\"},{\"n\":\"Z周深\",\"v\":\"周深演唱会超清\"},{\"n\":\"Z纵贯线\",\"v\":\"纵贯线演唱会超清\"},{\"n\":\"Z赵雷\",\"v\":\"赵雷演唱会超清\"},{\"n\":\"Z周传雄\",\"v\":\"周传雄演唱会超清\"},{\"n\":\"Z张国荣\",\"v\":\"张国荣演唱会超清\"},{\"n\":\"Z周慧敏\",\"v\":\"周慧敏演唱会超清\"},{\"n\":\"Z张惠妹\",\"v\":\"张惠妹演唱会超清\"},{\"n\":\"Z周笔畅\",\"v\":\"周笔畅演唱会超清\"},{\"n\":\"Z郑中基\",\"v\":\"郑中基演唱会超清\"},{\"n\":\"Z张艺兴\",\"v\":\"张艺兴演唱会超清\"},{\"n\":\"Z张震岳\",\"v\":\"张震岳演唱会超清\"},{\"n\":\"Z张雨生\",\"v\":\"张雨生演唱会超清\"},{\"n\":\"Z郑智化\",\"v\":\"郑智化演唱会超清\"},{\"n\":\"Z卓依婷\",\"v\":\"卓依婷演唱会超清\"},{\"n\":\"Z中岛美雪\",\"v\":\"中岛美雪演唱会超清\"}]},{\"key\":\"duration\",\"name\":\"时长\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"60分钟以上\",\"v\":\"4\"},{\"n\":\"30~60分钟\",\"v\":\"3\"},{\"n\":\"10~30分钟\",\"v\":\"2\"},{\"n\":\"10分钟以下\",\"v\":\"1\"}]}]}}";
                        }
                    }
                    return this.a.has("json") ? com.github.catvod.spider.merge.p036k.b.l(this.a.get("json").getAsString(), null) : "{\"class\":[],\"filters\":{}}";
                }

                public String homeVideoContent() {
                    com.github.catvod.spider.merge.p031f.e eVarB = com.github.catvod.spider.merge.p031f.e.b(com.github.catvod.spider.merge.p036k.b.l("https://api.bilibili.com/x/web-interface/popular?ps=20", i()));
                    ArrayList arrayList = new ArrayList();
                    Iterator<com.github.catvod.spider.merge.f.e.a> it = com.github.catvod.spider.merge.f.e.a.a(eVarB.a().h()).iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().e());
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                public void init(Context context, String str) {
                    JsonObject jsonObject;
                    JsonElement jsonElement;
                    String asString;
                    JsonElement jsonElement2;
                    try {
                        jsonObject = JsonParser.parseString(str).getAsJsonObject();
                    } catch (Exception unused) {
                        jsonObject = new JsonObject();
                    }
                    if (jsonObject == null) {
                        jsonObject = new JsonObject();
                    }
                    this.a = jsonObject;
                    String asString2 = "";
                    if (jsonObject.has("cookie") && (jsonElement2 = jsonObject.get("cookie")) != null && !jsonElement2.isJsonNull()) {
                        try {
                            asString2 = jsonElement2.getAsString();
                        } catch (Exception unused2) {
                        }
                    }
                    h = asString2;
                    if (asString2.startsWith("http")) {
                        try {
                            JsonObject asJsonObject = JsonParser.parseString(com.github.catvod.spider.merge.p036k.b.l(asString2, null)).getAsJsonObject();
                            if (!asJsonObject.has("cookie") || (jsonElement = asJsonObject.get("cookie")) == null || jsonElement.isJsonNull() || (asString = jsonElement.getAsString()) == null) {
                                h = "";
                            } else {
                                h = asString.trim();
                            }
                        } catch (Exception unused3) {
                            h = "";
                        }
                    }
                    if (TextUtils.isEmpty(h)) {
                        h = "";
                    }
                }

                public String mybili(String str, String str2) throws JSONException {
                    try {
                        JSONArray jSONArray = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://api.bilibili.com/x/relation/followings?vmid=" + new JSONObject(k.a(k.b("/bili_cookie.txt"))).getString("mid") + "&pn=" + Integer.parseInt(str2) + "&ps=50&order=desc&order_type=attention", i())).getJSONObject("data").getJSONArray("list");
                        ArrayList arrayList = new ArrayList();
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String string = jSONObject.getString("mid");
                            String string2 = jSONObject.getString("uname");
                            String string3 = jSONObject.getString("face");
                            String string4 = jSONObject.getString("sign");
                            com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                            eVar.j("bili_up_" + string);
                            eVar.k(string2);
                            eVar.l(string3);
                            eVar.o(string4);
                            eVar.p("folder");
                            arrayList.add(eVar);
                        }
                        return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                    } catch (Exception e) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("list", new JSONArray());
                        return jSONObject2.toString();
                    }
                }

                public String mybilihistory(String str, String str2) throws JSONException {
                    try {
                        JSONArray jSONArray = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://api.bilibili.com/x/v2/history?pn=" + str2 + "&ps=30", i())).getJSONArray("data");
                        ArrayList arrayList = new ArrayList();
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String string = Long.toString(jSONObject.getLong("aid"));
                            String string2 = jSONObject.getString("title");
                            String string3 = jSONObject.getString("pic");
                            int i2 = jSONObject.getInt("duration");
                            int i3 = i2 / 60;
                            int i4 = i2 % 60;
                            StringBuilder sbAppend = new StringBuilder().append(i3).append(":");
                            if (i4 < 10) {
                                sbAppend.append("0");
                            }
                            String string4 = sbAppend.append(i4).toString();
                            com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                            eVar.j(string);
                            eVar.k(string2);
                            eVar.l(string3);
                            eVar.o(string4);
                            arrayList.add(eVar);
                        }
                        return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                    } catch (Exception e) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("list", new JSONArray());
                        return jSONObject2.toString();
                    }
                }

                public String mybililatest(String str, String str2) throws JSONException {
                    try {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("type", "video");
                        linkedHashMap.put("platform", "web");
                        linkedHashMap.put("web_location", "333.1365");
                        linkedHashMap.put("features", "itemOpusStyle,listOnlyfans,opusBigCover,onlyfansVote,decorationCard,onlyfansAssetsV2,forwardListHidden,ugcDelete");
                        String str3 = lastOffset;
                        if (str3 == null) {
                            str3 = "";
                            lastOffset = "";
                        }
                        linkedHashMap.put("offset", str3);
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://api.bilibili.com/x/polymer/web-dynamic/v1/feed/all?" + getQuery(linkedHashMap), i())).getJSONObject("data");
                        lastOffset = jSONObject.optString("offset", "");
                        JSONArray jSONArray = jSONObject.getJSONArray("items");
                        ArrayList arrayList = new ArrayList();
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i).getJSONObject("modules").getJSONObject("module_dynamic").getJSONObject("major").getJSONObject("archive");
                            String string = jSONObject2.getString("aid");
                            String string2 = jSONObject2.getString("title");
                            String string3 = jSONObject2.getString("cover");
                            String string4 = jSONObject2.getString("duration_text");
                            com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                            eVar.j(string);
                            eVar.k(string2);
                            eVar.l(string3);
                            eVar.o(string4);
                            arrayList.add(eVar);
                        }
                        return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                    } catch (Exception e) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("list", new JSONArray());
                        return jSONObject3.toString();
                    }
                }

                public String mybiliup(String str, String str2) throws JSONException {
                    try {
                        JSONArray jSONArray = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://api.bilibili.com/x/space/wbi/arc/search?" + getQuery(g(Integer.parseInt(str2), str.substring("bili_up_".length()))), i())).getJSONObject("data").getJSONObject("list").getJSONArray("vlist");
                        JSONArray jSONArray2 = new JSONArray();
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String string = Long.toString(jSONObject.getLong("aid"));
                            String string2 = jSONObject.getString("title");
                            String string3 = jSONObject.getString("length");
                            String string4 = jSONObject.getString("pic");
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("vod_id", string);
                            jSONObject2.put("vod_name", string2);
                            jSONObject2.put("vod_pic", string4);
                            jSONObject2.put("vod_remarks", string3);
                            jSONArray2.put(jSONObject2);
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("list", jSONArray2);
                        return jSONObject3.toString();
                    } catch (Exception e) {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("list", new JSONArray());
                        return jSONObject4.toString();
                    }
                }

                public String partition(String str, String str2) {
                    return "{\"list\":[{\"vod_id\":\"搞笑\",\"vod_name\":\"搞笑\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"},{\"vod_id\":\"游戏\",\"vod_name\":\"游戏\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"},{\"vod_id\":\"影视集锦\",\"vod_name\":\"影视集锦\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"},{\"vod_id\":\"科技数码\",\"vod_name\":\"科技数码\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"},{\"vod_id\":\"音乐\",\"vod_name\":\"音乐\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"},{\"vod_id\":\"明星娱乐\",\"vod_name\":\"明星娱乐\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"},{\"vod_id\":\"三农\",\"vod_name\":\"三农\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"},{\"vod_id\":\"播客\",\"vod_name\":\"播客\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"},{\"vod_id\":\"体育运动\",\"vod_name\":\"体育运动\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"},{\"vod_id\":\"知识\",\"vod_name\":\"知识\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"},{\"vod_id\":\"美妆穿搭\",\"vod_name\":\"美妆穿搭\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"},{\"vod_id\":\"VLOG\",\"vod_name\":\"VLOG\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"},{\"vod_id\":\"动物星球\",\"vod_name\":\"动物星球\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"},{\"vod_id\":\"家庭生活\",\"vod_name\":\"家庭生活\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"},{\"vod_id\":\"美食\",\"vod_name\":\"美食\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"},{\"vod_id\":\"动画漫画\",\"vod_name\":\"动画漫画\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"},{\"vod_id\":\"汽车\",\"vod_name\":\"汽车\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"},{\"vod_id\":\"手工绘画\",\"vod_name\":\"手工绘画\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"},{\"vod_id\":\"资讯\",\"vod_name\":\"资讯\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"},{\"vod_id\":\"舞蹈\",\"vod_name\":\"舞蹈\",\"vod_pic\":\"https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260725/CfQz/1200X800/bilipartition.jpg/webp\",\"vod_tag\":\"folder\"}]}";
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    String[] strArrSplit = str2.split("\\+");
                    String str3 = strArrSplit[0];
                    String str4 = strArrSplit[1];
                    String str5 = strArrSplit[2];
                    String str6 = strArrSplit[3];
                    String str7 = mid;
                    Map<String, String> mapI = i();
                    HashMap map = new HashMap();
                    map.put("aid", str3);
                    map.put("cid", str4);
                    map.put("mid", str7);
                    map.put("played_time", "0");
                    map.put("realtime", "0");
                    map.put("type", "3");
                    map.put("refer_url", "https://www.bilibili.com/");
                    map.put("play_type", "3");
                    Log.d("HeartbeatResponse", com.github.catvod.spider.merge.p036k.b.g("https://api.bilibili.com/x/click-interface/web/heartbeat", map, mapI).a());
                    String[] strArrSplit2 = str5.split(":");
                    String[] strArrSplit3 = str6.split(":");
                    ArrayList arrayList = new ArrayList();
                    String strConcat = "https://api.bilibili.com/x/v1/dm/list.so?oid=".concat(str4);
                    for (int i = 0; i < strArrSplit2.length; i++) {
                        arrayList.add(strArrSplit3[i]);
                        arrayList.add(Proxy.getUrl() + "?do=bili&aid=" + str3 + "&cid=" + str4 + "&qn=" + strArrSplit2[i] + "&type=mpd");
                    }
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    cVar.v(arrayList);
                    cVar.a(strConcat);
                    cVar.b();
                    cVar.e(i());
                    return cVar.toString();
                }

                public String searchContent(String str, boolean z) {
                    return categoryContent(str, "1", true, new HashMap<>());
                }

                public String searchContent(String str, boolean z, String str2) {
                    return categoryContent(str, str2, true, new HashMap<>());
                }
            }
