            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import android.util.Log;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.h;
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
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class BiliYS extends Spider {
                private static String a;
                private static HashMap b;
                private static String mid;

                /* JADX INFO: renamed from: a, reason: collision with other field name */
                private JsonObject f2a;
                private boolean c;
                private boolean d;

                public BiliYS() {
                    try {
                        mid = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://api.bilibili.com/x/web-interface/nav", e())).getJSONObject("data").optString("mid");
                    } catch (JSONException | Exception unused) {
                    }
                }

                private static Map<String, String> e() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    String asString = a;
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

                private static String g(com.github.catvod.spider.merge.p031f.c cVar) {
                    String str;
                    if (cVar.h().startsWith("video")) {
                        str = String.format(Locale.getDefault(), "height='%s' width='%s' frameRate='%s' sar='%s'", cVar.f(), cVar.l(), cVar.e(), cVar.i());
                    } else {
                        if (!cVar.h().startsWith("audio")) {
                            return "";
                        }
                        str = String.format("numChannels='2' sampleRate='%s'", h().get(cVar.g()));
                    }
                    return h(cVar, str);
                }

                private static String h(com.github.catvod.spider.merge.p031f.c cVar, String str) {
                    return String.format(Locale.getDefault(), "<AdaptationSet>\n<ContentComponent contentType=\"%s\"/>\n<Representation id=\"%s\" bandwidth=\"%s\" codecs=\"%s\" mimeType=\"%s\" %s startWithSAP=\"%s\">\n<BaseURL>%s</BaseURL>\n<SegmentBase indexRange=\"%s\">\n<Initialization range=\"%s\"/>\n</SegmentBase>\n</Representation>\n</AdaptationSet>", cVar.h().split("/")[0], cVar.g() + "_" + cVar.c(), cVar.a(), cVar.d(), cVar.h(), str, cVar.k(), cVar.b().replace("&", "&amp;"), cVar.j().a(), cVar.j().b());
                }

                private static HashMap<String, String> h() {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("30280", "192000");
                    map.put("30232", "132000");
                    map.put("30216", "64000");
                    return map;
                }

                public static Object[] proxy(Map<String, String> map) {
                    String str = map.get("aid");
                    String str2 = map.get("cid");
                    String str3 = map.get("qn");
                    com.github.catvod.spider.merge.p031f.a aVarE = com.github.catvod.spider.merge.p031f.e.b(com.github.catvod.spider.merge.p036k.b.l(h.b(com.github.catvod.spider.merge.p027b.k.a("https://api.bilibili.com/pgc/player/web/playurl?avid=", str, "&cid=", str2, "&qn="), str3, "&fnval=4048&fourk=1"), e())).b().e();
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = new StringBuilder();
                    for (com.github.catvod.spider.merge.p031f.c cVar : aVarE.a()) {
                        Iterator<String> it = h().keySet().iterator();
                        while (it.hasNext()) {
                            if (cVar.g().equals(it.next())) {
                                sb2.append(g(cVar));
                            }
                        }
                    }
                    for (com.github.catvod.spider.merge.p031f.c cVar2 : aVarE.d()) {
                        if (cVar2.g().equals(str3)) {
                            sb.append(g(cVar2));
                        }
                    }
                    return new Object[]{200, "application/dash+xml", new ByteArrayInputStream(String.format(Locale.getDefault(), "<MPD xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"urn:mpeg:dash:schema:mpd:2011\" xsi:schemaLocation=\"urn:mpeg:dash:schema:mpd:2011 DASH-MPD.xsd\" type=\"static\" mediaPresentationDuration=\"PT%sS\" minBufferTime=\"PT%sS\" profiles=\"urn:mpeg:dash:profile:isoff-on-demand:2011\">\n<Period duration=\"PT%sS\" start=\"PT0S\">\n%s\n%s\n</Period>\n</MPD>", aVarE.b(), aVarE.c(), aVarE.b(), sb.toString(), sb2.toString()).getBytes())};
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObjectOptJSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://api.bilibili.com/pgc/season/index/result?order=" + (map.containsKey("order") ? map.get("order") : "2") + "&season_status=" + (map.containsKey("season_status") ? map.get("season_status") : "-1") + "&style_id=-1&sort=-1&area=-1&pagesize=20&type=1&season_type=" + str + "&page=" + str2, e())).optJSONObject("data");
                    JSONArray jSONArray2 = jSONObjectOptJSONObject.getJSONArray("list");
                    for (int i = 0; i < jSONArray2.length(); i++) {
                        JSONObject jSONObject2 = jSONArray2.getJSONObject(i);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("vod_name", jSONObject2.optString("title"));
                        jSONObject3.put("vod_id", jSONObject2.optString("season_id"));
                        jSONObject3.put("vod_pic", jSONObject2.optString("cover"));
                        jSONObject3.put("vod_remarks", jSONObject2.optString("index_show"));
                        jSONArray.put(jSONObject3);
                    }
                    jSONObject.put("page", jSONObjectOptJSONObject.optString("num"));
                    jSONObject.put("pagecount", Integer.parseInt(jSONObjectOptJSONObject.optString("total")) / Integer.parseInt(jSONObjectOptJSONObject.optString("size")));
                    jSONObject.put("limit", jSONObjectOptJSONObject.optString("size"));
                    jSONObject.put("total", jSONObjectOptJSONObject.optString("total"));
                    jSONObject.put("list", jSONArray);
                    return jSONObject.toString();
                }

                public String detailContent(List<String> list) throws JSONException {
                    if (!this.d) {
                        com.github.catvod.spider.merge.p031f.b bVarA = com.github.catvod.spider.merge.p031f.e.b(com.github.catvod.spider.merge.p036k.b.l("https://api.bilibili.com/x/web-interface/nav", e())).a();
                        this.d = bVarA.m24k();
                        this.c = bVarA.s();
                    }
                    String str = list.get(0);
                    JSONObject jSONObjectM10c = com.github.catvod.spider.merge.A.a.m10c(com.github.catvod.spider.merge.p036k.b.l(com.github.catvod.spider.merge.A.b.a("https://api.bilibili.com/pgc/view/web/season?season_id=", str), e()), "result");
                    com.github.catvod.spider.merge.p028c.e eVarS = com.github.catvod.spider.merge.p028c.e.s(str);
                    eVarS.k(jSONObjectM10c.getString("title"));
                    eVarS.l(jSONObjectM10c.getString("cover"));
                    eVarS.h(jSONObjectM10c.getString("evaluate"));
                    eVarS.i("");
                    eVarS.f(jSONObjectM10c.getString("actors"));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    JSONArray jSONArray = jSONObjectM10c.getJSONArray("episodes");
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        arrayList.add(jSONArray.getJSONObject(i).getString("share_copy") + "$" + jSONArray.getJSONObject(i).getString("aid") + "+" + jSONArray.getJSONObject(i).getString("cid"));
                    }
                    if (arrayList.size() > 0) {
                        linkedHashMap.put("哔哩影视", TextUtils.join("#", arrayList));
                    }
                    if (linkedHashMap.size() > 0) {
                        com.github.catvod.spider.merge.A.a.p(linkedHashMap, "$$$", eVarS, "$$$");
                    }
                    return com.github.catvod.spider.merge.p028c.e.e(eVarS);
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    List listAsList = Arrays.asList("1", "2", "3", "4", "5", "7");
                    List listAsList2 = Arrays.asList("番剧", "电影", "纪录", "国创", "剧集", "综艺");
                    for (int i = 0; i < listAsList.size(); i++) {
                        arrayList.add(new com.github.catvod.spider.merge.p028c.a((String) listAsList.get(i), (String) listAsList2.get(i), null));
                    }
                    return com.github.catvod.spider.merge.p028c.c.s(arrayList, new JSONObject("{\"1\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"更新时间\",\"v\":\"0\"},{\"n\":\"弹幕数量\",\"v\":\"1\"},{\"n\":\"播放数量\",\"v\":\"2\"},{\"n\":\"追看人数\",\"v\":\"3\"},{\"n\":\"最高评分\",\"v\":\"4\"},{\"n\":\"开播时间\",\"v\":\"5\"},{\"n\":\"上映时间\",\"v\":\"6\"}]},{\"key\":\"season_status\",\"name\":\"付费\",\"value\":[{\"n\":\"全部\",\"v\":\"-1\"},{\"n\":\"免费\",\"v\":\"1\"},{\"n\":\"付费\",\"v\":\"2%2C6\"},{\"n\":\"大会员\",\"v\":\"4%2C6\"}]}],\"2\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"更新时间\",\"v\":\"0\"},{\"n\":\"弹幕数量\",\"v\":\"1\"},{\"n\":\"播放数量\",\"v\":\"2\"},{\"n\":\"追看人数\",\"v\":\"3\"},{\"n\":\"最高评分\",\"v\":\"4\"},{\"n\":\"开播时间\",\"v\":\"5\"},{\"n\":\"上映时间\",\"v\":\"6\"}]},{\"key\":\"season_status\",\"name\":\"付费\",\"value\":[{\"n\":\"全部\",\"v\":\"-1\"},{\"n\":\"免费\",\"v\":\"1\"},{\"n\":\"付费\",\"v\":\"2%2C6\"},{\"n\":\"大会员\",\"v\":\"4%2C6\"}]}],\"3\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"更新时间\",\"v\":\"0\"},{\"n\":\"弹幕数量\",\"v\":\"1\"},{\"n\":\"播放数量\",\"v\":\"2\"},{\"n\":\"追看人数\",\"v\":\"3\"},{\"n\":\"最高评分\",\"v\":\"4\"},{\"n\":\"开播时间\",\"v\":\"5\"},{\"n\":\"上映时间\",\"v\":\"6\"}]},{\"key\":\"season_status\",\"name\":\"付费\",\"value\":[{\"n\":\"全部\",\"v\":\"-1\"},{\"n\":\"免费\",\"v\":\"1\"},{\"n\":\"付费\",\"v\":\"2%2C6\"},{\"n\":\"大会员\",\"v\":\"4%2C6\"}]}],\"4\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"更新时间\",\"v\":\"0\"},{\"n\":\"弹幕数量\",\"v\":\"1\"},{\"n\":\"播放数量\",\"v\":\"2\"},{\"n\":\"追看人数\",\"v\":\"3\"},{\"n\":\"最高评分\",\"v\":\"4\"},{\"n\":\"开播时间\",\"v\":\"5\"},{\"n\":\"上映时间\",\"v\":\"6\"}]},{\"key\":\"season_status\",\"name\":\"付费\",\"value\":[{\"n\":\"全部\",\"v\":\"-1\"},{\"n\":\"免费\",\"v\":\"1\"},{\"n\":\"付费\",\"v\":\"2%2C6\"},{\"n\":\"大会员\",\"v\":\"4%2C6\"}]}],\"5\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"更新时间\",\"v\":\"0\"},{\"n\":\"弹幕数量\",\"v\":\"1\"},{\"n\":\"播放数量\",\"v\":\"2\"},{\"n\":\"追看人数\",\"v\":\"3\"},{\"n\":\"最高评分\",\"v\":\"4\"},{\"n\":\"开播时间\",\"v\":\"5\"},{\"n\":\"上映时间\",\"v\":\"6\"}]},{\"key\":\"season_status\",\"name\":\"付费\",\"value\":[{\"n\":\"全部\",\"v\":\"-1\"},{\"n\":\"免费\",\"v\":\"1\"},{\"n\":\"付费\",\"v\":\"2%2C6\"},{\"n\":\"大会员\",\"v\":\"4%2C6\"}]}],\"7\":[{\"key\":\"order\",\"name\":\"排序\",\"value\":[{\"n\":\"更新时间\",\"v\":\"0\"},{\"n\":\"弹幕数量\",\"v\":\"1\"},{\"n\":\"播放数量\",\"v\":\"2\"},{\"n\":\"追看人数\",\"v\":\"3\"},{\"n\":\"最高评分\",\"v\":\"4\"},{\"n\":\"开播时间\",\"v\":\"5\"},{\"n\":\"上映时间\",\"v\":\"6\"}]},{\"key\":\"season_status\",\"name\":\"付费\",\"value\":[{\"n\":\"全部\",\"v\":\"-1\"},{\"n\":\"免费\",\"v\":\"1\"},{\"n\":\"付费\",\"v\":\"2%2C6\"},{\"n\":\"大会员\",\"v\":\"4%2C6\"}]}]}"));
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
                    this.f2a = jsonObject;
                    String asString2 = "";
                    if (jsonObject.has("cookie") && (jsonElement2 = jsonObject.get("cookie")) != null && !jsonElement2.isJsonNull()) {
                        try {
                            asString2 = jsonElement2.getAsString();
                        } catch (Exception unused2) {
                        }
                    }
                    a = asString2;
                    if (asString2.startsWith("http")) {
                        try {
                            JsonObject asJsonObject = JsonParser.parseString(com.github.catvod.spider.merge.p036k.b.l(asString2, null)).getAsJsonObject();
                            if (!asJsonObject.has("cookie") || (jsonElement = asJsonObject.get("cookie")) == null || jsonElement.isJsonNull() || (asString = jsonElement.getAsString()) == null) {
                                a = "";
                            } else {
                                a = asString.trim();
                            }
                        } catch (Exception unused3) {
                            a = "";
                        }
                    }
                    if (TextUtils.isEmpty(a)) {
                        a = "";
                    }
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    String[] strArrSplit = str2.split("\\+");
                    String str3 = strArrSplit[0];
                    String str4 = strArrSplit[1];
                    String str5 = mid;
                    Map<String, String> mapE = e();
                    HashMap map = new HashMap();
                    map.put("aid", str3);
                    map.put("cid", str4);
                    map.put("mid", str5);
                    map.put("played_time", "0");
                    map.put("realtime", "0");
                    map.put("type", "3");
                    map.put("refer_url", "https://www.bilibili.com/");
                    map.put("play_type", "3");
                    Log.d("HeartbeatResponse", com.github.catvod.spider.merge.p036k.b.g("https://api.bilibili.com/x/click-interface/web/heartbeat", map, mapE).a());
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    com.github.catvod.spider.merge.p031f.b bVarB = com.github.catvod.spider.merge.p031f.e.b(com.github.catvod.spider.merge.p036k.b.l(h.a("https://api.bilibili.com/pgc/player/web/playurl?avid=", str3, "&cid=", str4, "&qn=127&fnval=4048&fourk=1"), e())).b();
                    for (int i = 0; i < bVarB.b().size(); i++) {
                        int iIntValue = bVarB.b().get(i).intValue();
                        if ((this.d || iIntValue <= 32) && (this.c || iIntValue <= 80)) {
                            arrayList2.add(bVarB.b().get(i));
                            arrayList.add(bVarB.a().get(i));
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    String strConcat = "https://api.bilibili.com/x/v1/dm/list.so?oid=".concat(str4);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        arrayList3.add((String) arrayList.get(i2));
                        arrayList3.add(Proxy.getUrl() + "?do=biliys&aid=" + str3 + "&cid=" + str4 + "&qn=" + arrayList2.get(i2) + "&type=mpd");
                    }
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    cVar.v(arrayList3);
                    cVar.a(strConcat);
                    cVar.b();
                    cVar.e(e());
                    return cVar.toString();
                }

                public String searchContent(String str, String str2) throws JSONException {
                    ArrayList arrayList = new ArrayList();
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("https://api.bilibili.com/x/web-interface/wbi/search/type?search_type=media_ft&keyword=");
                    sbA.append(URLEncoder.encode(str));
                    sbA.append("&page=");
                    sbA.append(str2);
                    sbA.append("&w_rid=");
                    sbA.append(com.github.catvod.spider.merge.A.a.m9b(32));
                    JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(sbA.toString(), e()));
                    String str3 = "index_show";
                    String str4 = "cover";
                    String str5 = "season_id";
                    if (jSONObject.getJSONObject("data").has("result")) {
                        JSONArray jSONArray = jSONObject.getJSONObject("data").getJSONArray("result");
                        int iC = 0;
                        while (iC < jSONArray.length()) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(iC);
                            String string = jSONObject2.getString(str5);
                            String string2 = jSONObject2.getString(str4);
                            int i = iC;
                            JSONArray jSONArray2 = jSONArray;
                            iC = com.github.catvod.spider.merge.p027b.k.c(string, jSONObject2.getString("title").replaceAll("<[^>]*>", ""), string2, jSONObject2.getString(str3), arrayList, i, 1);
                            str5 = str5;
                            str4 = str4;
                            str3 = str3;
                            jSONArray = jSONArray2;
                            arrayList = arrayList;
                        }
                    }
                    ArrayList arrayList2 = arrayList;
                    String str6 = str3;
                    String str7 = str5;
                    String str8 = str4;
                    StringBuilder sbA2 = com.github.catvod.spider.merge.p026a.a.a("https://api.bilibili.com/x/web-interface/wbi/search/type?search_type=media_bangumi&keyword=");
                    sbA2.append(URLEncoder.encode(str));
                    sbA2.append("&page=");
                    sbA2.append(str2);
                    sbA2.append("&w_rid=");
                    sbA2.append(com.github.catvod.spider.merge.A.a.m9b(32));
                    JSONObject jSONObject3 = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(sbA2.toString(), e()));
                    if (jSONObject3.getJSONObject("data").has("result")) {
                        JSONArray jSONArray3 = jSONObject3.getJSONObject("data").getJSONArray("result");
                        int iC2 = 0;
                        while (iC2 < jSONArray3.length()) {
                            JSONObject jSONObject4 = jSONArray3.getJSONObject(iC2);
                            iC2 = com.github.catvod.spider.merge.p027b.k.c(jSONObject4.getString(str7), jSONObject4.getString("title").replaceAll("<[^>]*>", ""), jSONObject4.getString(str8), jSONObject4.getString(str6), arrayList2, iC2, 1);
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList2);
                }

                public String searchContent(String str, boolean z) {
                    return searchContent(str, "1");
                }

                public String searchContent(String str, boolean z, String str2) {
                    return searchContent(str, str2);
                }
            }
