            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.v;
            import java.net.URLEncoder;
            import java.util.HashMap;
            import java.util.List;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class AnimeTsukimi extends Spider {
                public static String a;

                public static HashMap b() {
                    HashMap mapB = v.b("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    mapB.put("Accept", "application/json, text/plain, */*");
                    mapB.put("Accept-Language", "zh-CN,zh;q=0.9");
                    mapB.put("Content-Type", "application/json;charset=UTF-8");
                    mapB.put("Referer", "https://tsukimi.cc/");
                    return mapB;
                }

                public static String proxyImage(String str) {
                    if (str == null || str.length() == 0 || str.startsWith("https://i0.wp.com/")) {
                        return str;
                    }
                    if (str.startsWith("http://")) {
                        str = str.substring(7);
                    } else if (str.startsWith("https://")) {
                        str = str.substring(8);
                    }
                    return "https://i0.wp.com/" + str;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap map) {
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = "1";
                        }
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://tsukimi.cc/api/catalog?genre=" + str + "&limit=18&page=" + str2 + "&sort=heat", b()));
                        JSONArray jSONArray = jSONObject.getJSONArray("items");
                        int iOptInt = jSONObject.optInt("total");
                        int iOptInt2 = jSONObject.optInt("limit");
                        if (iOptInt2 <= 0) {
                            iOptInt2 = 18;
                        }
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("vod_id", jSONObject2.optString("id"));
                            jSONObject3.put("vod_name", jSONObject2.optString("title"));
                            jSONObject3.put("vod_pic", proxyImage(jSONObject2.optString("cover")));
                            jSONObject3.put("vod_remarks", jSONObject2.optString("category"));
                            jSONArray2.put(jSONObject3);
                        }
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("list", jSONArray2);
                        jSONObject4.put("page", Integer.parseInt(str2));
                        jSONObject4.put("pagecount", ((iOptInt + iOptInt2) - 1) / iOptInt2);
                        jSONObject4.put("limit", iOptInt2);
                        jSONObject4.put("total", iOptInt);
                        return jSONObject4.toString();
                    } catch (Exception e) {
                        return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":18,\"total\":0}";
                    }
                }

                public String detailContent(List list) {
                    String str = (String) list.get(0);
                    try {
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://tsukimi.cc/api/catalog/" + str, b()));
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.j(jSONObject.optString("id"));
                        eVar.k(jSONObject.optString("title"));
                        eVar.l(proxyImage(jSONObject.optString("cover")));
                        eVar.o(jSONObject.optString("category"));
                        eVar.q(jSONObject.optString("year"));
                        eVar.h(jSONObject.optString("synopsis"));
                        int iOptInt = jSONObject.optInt("episodes");
                        StringBuilder sb = new StringBuilder();
                        for (int i = 1; i <= iOptInt; i++) {
                            if (sb.length() > 0) {
                                sb.append("#");
                            }
                            sb.append(String.valueOf(i));
                            sb.append("$");
                            sb.append(str);
                            sb.append("?episode=");
                            sb.append(String.valueOf(i));
                        }
                        eVar.m("赏月动漫");
                        eVar.n(sb.toString());
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.q(eVar);
                        String string = cVar.toString();
                        com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(string);
                        return string;
                    } catch (Exception e) {
                        return "{\"list\":[]}";
                    }
                }

                public String homeContent(boolean z) {
                    try {
                        JSONArray jSONArray = new JSONArray();
                        for (String str : new String[]{"奇幻", "科幻", "日常", "恋爱", "悬疑", "治愈", "音乐", "战斗", "搞笑", "运动", "冒险"}) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("type_id", str);
                            jSONObject.put("type_name", str);
                            jSONArray.put(jSONObject);
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("class", jSONArray);
                        return jSONObject2.toString();
                    } catch (Exception e) {
                        return "{\"class\":[]}";
                    }
                }

                public String homeVideoContent() {
                    try {
                        JSONArray jSONArray = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://tsukimi.cc/api/catalog?limit=18&page=1&sort=heat", b())).getJSONArray("items");
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("vod_id", jSONObject.optString("id"));
                            jSONObject2.put("vod_name", jSONObject.optString("title"));
                            jSONObject2.put("vod_pic", proxyImage(jSONObject.optString("cover")));
                            jSONObject2.put("vod_remarks", jSONObject.optString("category"));
                            jSONArray2.put(jSONObject2);
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("list", jSONArray2);
                        return jSONObject3.toString();
                    } catch (Exception e) {
                        return "{\"list\":[]}";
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
                        com.github.catvod.spider.merge.p026a.a.V(str2);
                        JSONArray jSONArray = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://tsukimi.cc/api/playback/" + str2 + "&source_provider=auto", b())).getJSONArray("lines");
                        int length = jSONArray.length();
                        if (length > 5) {
                            length = 5;
                        }
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String strOptString = jSONObject.optString("name");
                            String strOptString2 = jSONObject.optString("url");
                            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                                jSONArray2.put(strOptString);
                                jSONArray2.put(strOptString2);
                            }
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("parse", (Object) 0);
                        jSONObject2.put("url", jSONArray2);
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(jSONObject2.toString());
                    } catch (Exception e) {
                        return "{\"parse\":0,\"url\":[]}";
                    }
                }

                public String searchContent(String str, boolean z) {
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://tsukimi.cc/api/catalog?limit=18&page=1&q=" + URLEncoder.encode(str, "UTF-8") + "&sort=match", b())).optJSONArray("items");
                        if (jSONArrayOptJSONArray == null) {
                            return "{\"list\":[]}";
                        }
                        JSONArray jSONArray = new JSONArray();
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("vod_id", jSONObject.optString("id"));
                            jSONObject2.put("vod_name", jSONObject.optString("title"));
                            jSONObject2.put("vod_pic", proxyImage(jSONObject.optString("cover")));
                            jSONObject2.put("vod_remarks", jSONObject.optString("category"));
                            jSONArray.put(jSONObject2);
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("list", jSONArray);
                        return jSONObject3.toString();
                    } catch (Exception e) {
                        return "{\"list\":[]}";
                    }
                }
            }
