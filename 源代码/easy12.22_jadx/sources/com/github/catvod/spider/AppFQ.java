            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.v;
            import java.util.HashMap;
            import java.util.List;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class AppFQ extends Spider {
                public static String a;

                public static HashMap b() {
                    HashMap mapB = v.b("User-Agent", "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");
                    mapB.put("Accept", "application/json, text/plain, */*");
                    mapB.put("Accept-Language", "zh-CN,zh;q=0.9");
                    mapB.put("Content-Type", "application/json;charset=UTF-8");
                    mapB.put("Referer", "https://app.qyig.cc/");
                    return mapB;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = "1";
                        }
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://app.qyig.cc/app-api/v1/videos?page=" + str2 + "&size=20&type_id=" + str, b()));
                        if (jSONObject.optInt("code") != 0) {
                            return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":20,\"total\":0}";
                        }
                        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                        JSONArray jSONArray = jSONObject2.getJSONArray("items");
                        if (jSONArray.length() == 0) {
                            return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":20,\"total\":0}";
                        }
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("vod_id", String.valueOf(jSONObject3.optInt("id")));
                            jSONObject4.put("vod_name", jSONObject3.optString("name"));
                            jSONObject4.put("vod_pic", jSONObject3.optString("poster"));
                            jSONObject4.put("vod_remarks", jSONObject3.optString("remarks"));
                            jSONArray2.put(jSONObject4);
                        }
                        JSONObject jSONObject5 = jSONObject2.getJSONObject("pagination");
                        int iOptInt = jSONObject5.optInt("total");
                        int iOptInt2 = jSONObject5.optInt("size");
                        if (iOptInt2 <= 0) {
                            iOptInt2 = 20;
                        }
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("list", jSONArray2);
                        jSONObject6.put("page", Integer.parseInt(str2));
                        jSONObject6.put("pagecount", ((iOptInt + iOptInt2) - 1) / iOptInt2);
                        jSONObject6.put("limit", iOptInt2);
                        jSONObject6.put("total", iOptInt);
                        return jSONObject6.toString();
                    } catch (Exception e) {
                        return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":20,\"total\":0}";
                    }
                }

                public String detailContent(List<String> list) {
                    try {
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://app.qyig.cc/app-api/v1/videos/" + list.get(0), b()));
                        if (jSONObject.optInt("code") != 0) {
                            return "{\"list\":[]}";
                        }
                        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.j(String.valueOf(jSONObject2.optInt("id")));
                        String strOptString = jSONObject2.optString("title");
                        eVar.k(strOptString);
                        eVar.l(jSONObject2.optString("poster"));
                        eVar.o(jSONObject2.optString("remarks"));
                        eVar.e(jSONObject2.optString("type_name"));
                        eVar.q(jSONObject2.optString("year"));
                        eVar.g(jSONObject2.optString("area"));
                        eVar.i(jSONObject2.optString("director"));
                        eVar.f(jSONObject2.optString("actor"));
                        eVar.h(jSONObject2.optString("content"));
                        JSONArray jSONArray = jSONObject2.getJSONArray("play_sources");
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = new StringBuilder();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                            String strOptString2 = jSONObject3.optString("name");
                            if (sb.length() > 0) {
                                sb.append("$$$");
                            }
                            if (sb2.length() > 0) {
                                sb2.append("$$$");
                            }
                            sb.append(strOptString2);
                            JSONArray jSONArray2 = jSONObject3.getJSONArray("items");
                            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                                JSONObject jSONObject4 = jSONArray2.getJSONObject(i2);
                                String strOptString3 = jSONObject4.optString("name");
                                String strOptString4 = jSONObject4.optString("url");
                                if (i2 > 0) {
                                    sb2.append("#");
                                }
                                sb2.append(strOptString3);
                                sb2.append("$");
                                sb2.append(strOptString4);
                                sb2.append("|");
                                sb2.append(strOptString);
                                sb2.append("|");
                                sb2.append(strOptString3);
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
                        e.printStackTrace();
                        return "{\"list\":[]}";
                    }
                }

                public String homeContent(boolean z) {
                    try {
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://app.qyig.cc/app-api/v1/categories", b()));
                        if (jSONObject.optInt("code") != 0) {
                            return "{\"class\":[]}";
                        }
                        JSONArray jSONArray = jSONObject.getJSONObject("data").getJSONArray("items");
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("type_id", String.valueOf(jSONObject2.optInt("id")));
                            jSONObject3.put("type_name", jSONObject2.optString("name"));
                            jSONArray2.put(jSONObject3);
                        }
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("class", jSONArray2);
                        return jSONObject4.toString();
                    } catch (Exception e) {
                        return "{\"class\":[]}";
                    }
                }

                public String homeVideoContent() {
                    try {
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://app.qyig.cc/app-api/v1/home", b()));
                        if (jSONObject.optInt("code") != 0) {
                            return "{\"list\":[]}";
                        }
                        JSONArray jSONArray = jSONObject.getJSONObject("data").getJSONArray("featured");
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            String strValueOf = String.valueOf(jSONObject2.optInt("id"));
                            String strOptString = jSONObject2.optString("title");
                            String strOptString2 = jSONObject2.optString("poster");
                            String strOptString3 = jSONObject2.optString("remarks");
                            String strOptString4 = jSONObject2.optString("type_name");
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("vod_id", strValueOf);
                            jSONObject3.put("vod_name", strOptString);
                            jSONObject3.put("vod_pic", strOptString2);
                            jSONObject3.put("vod_remarks", strOptString3);
                            jSONObject3.put("type_name", strOptString4);
                            jSONArray2.put(jSONObject3);
                        }
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("list", jSONArray2);
                        return jSONObject4.toString();
                    } catch (Exception e) {
                        e.printStackTrace();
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

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    try {
                        String[] strArrSplit = str2.split("\\|");
                        String str3 = strArrSplit[0];
                        String str4 = Proxy.getUrl() + "?do=appdanmu&vodName=" + strArrSplit[1] + "&vodIndex=" + strArrSplit[2];
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("parse", (Object) 0);
                        jSONObject.put("url", str3);
                        jSONObject.put("danmaku", str4);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("User-Agent", (String) b().get("User-Agent"));
                        jSONObject2.put("Referer", "https://app.qyig.cc/");
                        jSONObject.put("header", jSONObject2);
                        return jSONObject.toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "{\"parse\":0,\"url\":\"\"}";
                    }
                }

                public String searchContent(String str, boolean z) {
                    try {
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://app.qyig.cc/app-api/v1/search?q=" + str, b()));
                        if (jSONObject.optInt("code") != 0) {
                            return "{\"list\":[]}";
                        }
                        JSONArray jSONArray = jSONObject.getJSONObject("data").getJSONArray("items");
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            String strValueOf = String.valueOf(jSONObject2.optInt("id"));
                            String strOptString = jSONObject2.optString("title");
                            String strOptString2 = jSONObject2.optString("poster");
                            String strOptString3 = jSONObject2.optString("remarks");
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("vod_id", strValueOf);
                            jSONObject3.put("vod_name", strOptString);
                            jSONObject3.put("vod_pic", strOptString2);
                            jSONObject3.put("vod_remarks", strOptString3);
                            jSONArray2.put(jSONObject3);
                        }
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("list", jSONArray2);
                        return jSONObject4.toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "{\"list\":[]}";
                    }
                }
            }
