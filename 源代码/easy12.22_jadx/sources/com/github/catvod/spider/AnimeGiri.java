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
            public class AnimeGiri extends Spider {
                public static String a;

                public static HashMap b() {
                    HashMap mapB = v.b("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    mapB.put("Accept", "application/json, text/plain, */*");
                    mapB.put("Accept-Language", "zh-CN,zh;q=0.9");
                    mapB.put("Content-Type", "application/json;charset=UTF-8");
                    mapB.put("Referer", "https://girigirilove.com/");
                    return mapB;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap map) {
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = "1";
                        }
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://m3u8.girigirilove.com/api.php/Vod/get_list?type_id=" + str + "&offset=" + ((Integer.parseInt(str2) - 1) * 20) + "&limit=20", b()));
                        if (jSONObject.optInt("code") != 1) {
                            return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":20,\"total\":0}";
                        }
                        JSONObject jSONObject2 = jSONObject.getJSONObject("info");
                        int iOptInt = jSONObject2.optInt("total");
                        int iOptInt2 = jSONObject2.optInt("limit");
                        if (iOptInt2 <= 0) {
                            iOptInt2 = 20;
                        }
                        JSONArray jSONArray = jSONObject2.getJSONArray("rows");
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("vod_id", String.valueOf(jSONObject3.optInt("vod_id")));
                            jSONObject4.put("vod_name", jSONObject3.optString("vod_name"));
                            jSONObject4.put("vod_pic", jSONObject3.optString("vod_pic"));
                            jSONObject4.put("vod_remarks", jSONObject3.optString("vod_remarks"));
                            jSONArray2.put(jSONObject4);
                        }
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("list", jSONArray2);
                        jSONObject5.put("page", Integer.parseInt(str2));
                        jSONObject5.put("pagecount", ((iOptInt + iOptInt2) - 1) / iOptInt2);
                        jSONObject5.put("limit", iOptInt2);
                        jSONObject5.put("total", iOptInt);
                        return jSONObject5.toString();
                    } catch (Exception e) {
                        return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":20,\"total\":0}";
                    }
                }

                public String detailContent(List list) {
                    try {
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://m3u8.girigirilove.com/api.php/Vod/get_detail?vod_id=" + ((String) list.get(0)), b()));
                        if (jSONObject.optInt("code") != 1) {
                            return "{\"list\":[]}";
                        }
                        JSONObject jSONObject2 = jSONObject.getJSONObject("info");
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.j(String.valueOf(jSONObject2.optInt("vod_id")));
                        eVar.k(jSONObject2.optString("vod_name"));
                        String strOptString = jSONObject2.optString("vod_pic");
                        if (!strOptString.startsWith("http")) {
                            strOptString = "https://m3u8.girigirilove.com/" + strOptString;
                        }
                        eVar.l(strOptString);
                        eVar.o(jSONObject2.optString("vod_remarks"));
                        eVar.e(jSONObject2.optString("vod_class"));
                        eVar.q(jSONObject2.optString("vod_year"));
                        eVar.g(jSONObject2.optString("vod_area"));
                        eVar.f(jSONObject2.optString("vod_actor"));
                        eVar.i(jSONObject2.optString("vod_director"));
                        eVar.h(jSONObject2.optString("vod_content"));
                        eVar.m(jSONObject2.optString("vod_play_from"));
                        eVar.n(jSONObject2.optString("vod_play_url"));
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
                        String[] strArr = {"2", "3", "20", "21", "24", "26"};
                        String[] strArr2 = {"日番", "美番", "真人番剧", "剧场版", "BD副音轨", "演唱会及其他"};
                        for (int i = 0; i < strArr.length; i++) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("type_id", strArr[i]);
                            jSONObject.put("type_name", strArr2[i]);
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
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://m3u8.girigirilove.com/api.php/App2/likeList", b()));
                        if (jSONObject.optInt("code") != 1) {
                            return "{\"list\":[]}";
                        }
                        JSONArray jSONArray = jSONObject.getJSONArray("info");
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("vod_id", String.valueOf(jSONObject2.optInt("vod_id")));
                            jSONObject3.put("vod_name", jSONObject2.optString("vod_name"));
                            jSONObject3.put("vod_pic", jSONObject2.optString("vod_pic"));
                            jSONObject3.put("vod_remarks", jSONObject2.optString("vod_remarks"));
                            jSONArray2.put(jSONObject3);
                        }
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("list", jSONArray2);
                        return jSONObject4.toString();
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
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("parse", (Object) 0);
                        jSONObject.put("url", str2);
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(jSONObject.toString());
                    } catch (Exception e) {
                        return "{\"parse\":0,\"url\":\"\"}";
                    }
                }

                public String searchContent(String str, boolean z) {
                    try {
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://m3u8.girigirilove.com/api.php/Vod/get_list?offset=0&limit=24&vod_name=" + str, b()));
                        if (jSONObject.optInt("code") != 1) {
                            return "{\"list\":[]}";
                        }
                        JSONArray jSONArray = jSONObject.getJSONObject("info").getJSONArray("rows");
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("vod_id", String.valueOf(jSONObject2.optInt("vod_id")));
                            jSONObject3.put("vod_name", jSONObject2.optString("vod_name"));
                            jSONObject3.put("vod_pic", jSONObject2.optString("vod_pic"));
                            jSONObject3.put("vod_remarks", jSONObject2.optString("vod_remarks"));
                            jSONArray2.put(jSONObject3);
                        }
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("list", jSONArray2);
                        return jSONObject4.toString();
                    } catch (Exception e) {
                        return "{\"list\":[]}";
                    }
                }
            }
