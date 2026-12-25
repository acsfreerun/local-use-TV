            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p038m.C0296a;
            import java.net.URLEncoder;
            import java.util.HashMap;
            import java.util.List;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class AppTe extends Spider {
                private static HashMap getHeaders() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Linux; Android 12; Pixel 6 Build/SD1A.210817.036; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/121.0.6167.178 Mobile Safari/537.36");
                    map.put("clientname", "baitiane");
                    map.put("version", "220");
                    return map;
                }

                private static boolean isKeepKey(String str) {
                    return "selfbte".equals(str) || "zijianm3u8".equals(str) || "shvip".equals(str) || "qsvip".equals(str) || "SH4K".equals(str) || "jsm3u8".equals(str) || "1080zyk".equals(str) || "bfzym3u8".equals(str) || "ffm3u8".equals(str) || "hnm3u8".equals(str);
                }

                private static String join(JSONArray jSONArray) {
                    if (jSONArray == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        if (i > 0) {
                            sb.append("/");
                        }
                        sb.append(jSONArray.optString(i));
                    }
                    return sb.toString();
                }

                private static String request(String str) {
                    try {
                        String strL = com.github.catvod.spider.merge.p036k.b.l(str, getHeaders());
                        JSONObject jSONObject = new JSONObject(strL);
                        if (jSONObject.has("data")) {
                            Object obj = jSONObject.get("data");
                            if (obj instanceof String) {
                                String str2 = (String) obj;
                                if (str2.length() > 32) {
                                    String strB = C0296a.b(str2, "fb2ab11fa8111d7f", "43xGSCM9PQX8lTgU");
                                    if (!TextUtils.isEmpty(strB)) {
                                        return strB;
                                    }
                                }
                                return str2;
                            }
                        }
                        return strL;
                    } catch (Exception e) {
                        return null;
                    }
                }

                public String categoryContent(String str, String str2, boolean z, HashMap map) throws JSONException {
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = "1";
                        }
                        JSONArray jSONArrayOptJSONArray = new JSONObject(request("https://api.bteys.com/api/film/library?type=" + str + "&ext_type=all&area=all&year=all&by=all&page=" + str2 + "&clientname=baitiane&version=220")).optJSONArray("Library");
                        if (jSONArrayOptJSONArray == null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("list", new JSONArray());
                            jSONObject.put("page", Integer.parseInt(str2));
                            jSONObject.put("pagecount", 1);
                            jSONObject.put("limit", 9);
                            jSONObject.put("total", 0);
                            return jSONObject.toString();
                        }
                        JSONArray jSONArray = new JSONArray();
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("vod_id", jSONObject2.getString("id"));
                            jSONObject3.put("vod_name", jSONObject2.getString("title"));
                            jSONObject3.put("vod_pic", jSONObject2.getString("pic"));
                            jSONObject3.put("vod_remarks", jSONObject2.optString("remark"));
                            jSONArray.put(jSONObject3);
                        }
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("list", jSONArray);
                        jSONObject4.put("page", Integer.parseInt(str2));
                        jSONObject4.put("pagecount", 9999);
                        jSONObject4.put("limit", 9);
                        jSONObject4.put("total", 0);
                        return jSONObject4.toString();
                    } catch (Exception e) {
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("list", new JSONArray());
                        jSONObject5.put("page", 1);
                        jSONObject5.put("pagecount", 1);
                        jSONObject5.put("limit", 9);
                        jSONObject5.put("total", 0);
                        return jSONObject5.toString();
                    }
                }

                public String detailContent(List list) {
                    JSONObject jSONObjectOptJSONObject;
                    JSONObject jSONObjectOptJSONObject2;
                    JSONArray jSONArrayOptJSONArray;
                    try {
                        String strRequest = request("https://api.bteys.com/api/index/detail?id=" + ((String) list.get(0)) + "&clientname=baitiane&version=220");
                        if (TextUtils.isEmpty(strRequest) || (jSONObjectOptJSONObject = new JSONObject(strRequest).optJSONObject("detail")) == null) {
                            return "{\"list\":[]}";
                        }
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.j(String.valueOf(jSONObjectOptJSONObject.optInt("id")));
                        eVar.k(jSONObjectOptJSONObject.optString("title"));
                        eVar.l(jSONObjectOptJSONObject.optString("pic"));
                        eVar.q(jSONObjectOptJSONObject.optString("year"));
                        eVar.h(jSONObjectOptJSONObject.optString("blurb"));
                        eVar.f(join(jSONObjectOptJSONObject.optJSONArray("actors")));
                        eVar.i(join(jSONObjectOptJSONObject.optJSONArray("director")));
                        eVar.g(join(jSONObjectOptJSONObject.optJSONArray("area")));
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = new StringBuilder();
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("players");
                        for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                            JSONObject jSONObject = jSONArrayOptJSONArray2.getJSONObject(i);
                            if (isKeepKey(jSONObject.optString("key")) && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("app_parse")) != null) {
                                String strTrim = jSONObjectOptJSONObject2.optString("url").trim();
                                if (!TextUtils.isEmpty(strTrim) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("datas")) != null && jSONArrayOptJSONArray.length() > 0) {
                                    StringBuilder sb3 = new StringBuilder();
                                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                                        String strOptString = jSONObject2.optString("text");
                                        String strOptString2 = jSONObject2.optString("play_url");
                                        if (i2 > 0) {
                                            sb3.append("#");
                                        }
                                        sb3.append(strOptString);
                                        sb3.append("$");
                                        sb3.append(strTrim);
                                        sb3.append(strOptString2);
                                    }
                                    if (sb.length() > 0) {
                                        sb.append("$$$");
                                    }
                                    sb.append(jSONObject.optString("name"));
                                    if (sb2.length() > 0) {
                                        sb2.append("$$$");
                                    }
                                    sb2.append(sb3.toString());
                                }
                            }
                        }
                        eVar.m(sb.toString());
                        eVar.n(sb2.toString());
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.q(eVar);
                        String string = cVar.toString();
                        com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(string);
                        return string;
                    } catch (Exception e) {
                        return "{\"list\":[]}";
                    }
                }

                public String homeContent(boolean z) throws JSONException {
                    JSONArray jSONArray = new JSONArray();
                    try {
                        String strRequest = request("https://api.bteys.com/api/film/library?type=1&ext_type=all&area=all&year=all&by=all&page=1&clientname=baitiane&version=220");
                        if (TextUtils.isEmpty(strRequest)) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("class", jSONArray);
                            return jSONObject.toString();
                        }
                        JSONObject jSONObjectOptJSONObject = new JSONObject(strRequest).optJSONObject("Classify");
                        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("types")) {
                            JSONArray jSONArray2 = jSONObjectOptJSONObject.getJSONArray("types");
                            for (int i = 0; i < jSONArray2.length(); i++) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(i);
                                String string = jSONObject2.getString("type_id");
                                if (!"all".equals(string)) {
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("type_id", string);
                                    jSONObject3.put("type_name", jSONObject2.getString("type_name"));
                                    jSONArray.put(jSONObject3);
                                }
                            }
                        }
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("class", jSONArray);
                        return jSONObject4.toString();
                    } catch (Exception e) {
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("class", jSONArray);
                        return jSONObject5.toString();
                    }
                }

                public String homeVideoContent() throws JSONException {
                    JSONArray jSONArray = new JSONArray();
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONArray(request("https://api.bteys.com/api/index/index?clientname=baitiane&version=220")).getJSONObject(0).optJSONArray("list").getJSONObject(0).optJSONArray("vidoes");
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("vod_id", jSONObject.getString("id"));
                            String strOptString = jSONObject.optString("title");
                            String strOptString2 = jSONObject.optString("name");
                            if (strOptString.length() <= 0) {
                                strOptString = strOptString2;
                            }
                            jSONObject2.put("vod_name", strOptString);
                            String strOptString3 = jSONObject.optString("picUrl");
                            String strOptString4 = jSONObject.optString("pic");
                            if (strOptString3.length() <= 0) {
                                strOptString3 = strOptString4;
                            }
                            jSONObject2.put("vod_pic", strOptString3);
                            jSONObject2.put("vod_remarks", jSONObject.optString("msg"));
                            jSONArray.put(jSONObject2);
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("list", jSONArray);
                        return jSONObject3.toString();
                    } catch (Exception e) {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("list", jSONArray);
                        return jSONObject4.toString();
                    }
                }

                public void init(Context context, String str) {
                    try {
                        super.init(context, str);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List list) {
                    try {
                        if (!str2.startsWith("http")) {
                            return "{\"parse\":0,\"url\":\"\"}";
                        }
                        com.github.catvod.spider.merge.p026a.a.V(str2);
                        String strL = com.github.catvod.spider.merge.p036k.b.l(str2, getHeaders());
                        if (TextUtils.isEmpty(strL)) {
                            return "{\"parse\":0,\"url\":\"\"}";
                        }
                        String strOptString = new JSONObject(strL).optString("url");
                        if (TextUtils.isEmpty(strOptString)) {
                            return "{\"parse\":0,\"url\":\"\"}";
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("parse", 0);
                        jSONObject.put("url", strOptString);
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(jSONObject.toString());
                    } catch (Exception e) {
                        return "{\"parse\":0,\"url\":\"\"}";
                    }
                }

                public String searchContent(String str, boolean z) {
                    try {
                        String strRequest = request("https://api.bteys.com/api/search/searchvideo?keyword=" + URLEncoder.encode(str, "UTF-8") + "&page=1&pagesize=10&clientname=baitiane&version=220");
                        if (TextUtils.isEmpty(strRequest)) {
                            return "{\"list\":[]}";
                        }
                        JSONArray jSONArray = new JSONArray(strRequest);
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("vod_id", jSONObject.getString("id"));
                            jSONObject2.put("vod_name", jSONObject.optString("title"));
                            jSONObject2.put("vod_pic", jSONObject.optString("pic"));
                            jSONArray2.put(jSONObject2);
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("list", jSONArray2);
                        return jSONObject3.toString();
                    } catch (Exception e) {
                        return "{\"list\":[]}";
                    }
                }
            }
