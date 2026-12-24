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
            public class AnimeHuazi extends Spider {
                public static String a;

                public static HashMap b() {
                    HashMap mapB = v.b("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    mapB.put("Accept", "application/json, text/plain, */*");
                    mapB.put("Accept-Language", "zh-CN,zh;q=0.9");
                    mapB.put("Content-Type", "application/json;charset=UTF-8");
                    mapB.put("Referer", "https://www.huazidm.com/");
                    return mapB;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap map) {
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = "1";
                        }
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://www.huazidm.com/api/videos?page=" + str2 + "&pageSize=24&typeId=" + str + "&sort=time", b()));
                        JSONArray jSONArray = jSONObject.getJSONArray("list");
                        int iOptInt = jSONObject.optInt("total");
                        int iOptInt2 = jSONObject.optInt("pageSize");
                        if (iOptInt2 <= 0) {
                            iOptInt2 = 24;
                        }
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("vod_id", String.valueOf(jSONObject2.optInt("vodId")));
                            jSONObject3.put("vod_name", jSONObject2.optString("vodName"));
                            jSONObject3.put("vod_pic", jSONObject2.optString("vodPic"));
                            jSONObject3.put("vod_remarks", jSONObject2.optString("vodRemarks"));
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
                        return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":24,\"total\":0}";
                    }
                }

                public String detailContent(List list) {
                    try {
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://www.huazidm.com/api/videos/" + ((String) list.get(0)), b())).getJSONObject("data");
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.j(String.valueOf(jSONObject.optInt("vodId")));
                        eVar.k(jSONObject.optString("vodName"));
                        eVar.l(jSONObject.optString("vodPic"));
                        eVar.o(jSONObject.optString("vodRemarks"));
                        eVar.e(jSONObject.optString("vodClass"));
                        eVar.q(jSONObject.optString("vodYear"));
                        eVar.g(jSONObject.optString("vodArea"));
                        eVar.f(jSONObject.optString("vodActor"));
                        eVar.i(jSONObject.optString("vodDirector"));
                        eVar.h(jSONObject.optString("vodContent"));
                        JSONArray jSONArray = jSONObject.getJSONArray("playSources");
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = new StringBuilder();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            String strOptString = jSONObject2.optString("sourceCode");
                            String strOptString2 = jSONObject2.optString("sourceName");
                            if (sb.length() > 0) {
                                sb.append("$$$");
                            }
                            sb.append(strOptString2);
                            if (sb2.length() > 0) {
                                sb2.append("$$$");
                            }
                            JSONArray jSONArray2 = jSONObject2.getJSONArray("episodes");
                            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                                JSONObject jSONObject3 = jSONArray2.getJSONObject(i2);
                                String strOptString3 = jSONObject3.optString("name");
                                String strOptString4 = jSONObject3.optString("url");
                                if (i2 > 0) {
                                    sb2.append("#");
                                }
                                sb2.append(strOptString3);
                                sb2.append("$");
                                sb2.append(strOptString);
                                sb2.append("|");
                                sb2.append(strOptString4);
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

                public String homeContent(boolean z) {
                    try {
                        JSONArray jSONArray = new JSONArray();
                        String[] strArr = {"1", "2", "3", "4", "20"};
                        String[] strArr2 = {"TV动画", "剧场", "美漫", "特摄", "连载动画"};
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
                        JSONArray jSONArray = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://www.huazidm.com/api/videos?page=1&pageSize=10&sort=week", b())).getJSONArray("list");
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("vod_id", String.valueOf(jSONObject.optInt("vodId")));
                            jSONObject2.put("vod_name", jSONObject.optString("vodName"));
                            jSONObject2.put("vod_pic", jSONObject.optString("vodPic"));
                            jSONObject2.put("vod_remarks", jSONObject.optString("vodRemarks"));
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
                        String[] strArrSplit = str2.split("\\|");
                        String str3 = strArrSplit[0];
                        String str4 = strArrSplit[1];
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("url", str4);
                        jSONObject.put("sourceCode", str3);
                        String strOptString = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://www.huazidm.com/api/play/resolve", jSONObject.toString(), b()).a()).optString("playUrl");
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("parse", (Object) 0);
                        jSONObject2.put("url", strOptString);
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(jSONObject2.toString());
                    } catch (Exception e) {
                        return "{\"parse\":0,\"url\":\"\"}";
                    }
                }

                public String searchContent(String str, boolean z) {
                    JSONArray jSONArrayOptJSONArray;
                    try {
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://www.huazidm.com/api/search?q=" + str + "&page=1&pageSize=24", AppFQ.b()));
                        if (jSONObject.optInt("code") == 4001 || (jSONArrayOptJSONArray = jSONObject.optJSONArray("list")) == null) {
                            return "{\"list\":[]}";
                        }
                        JSONArray jSONArray = new JSONArray();
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("vod_id", String.valueOf(jSONObject2.optInt("vodId")));
                            jSONObject3.put("vod_name", jSONObject2.optString("vodName"));
                            jSONObject3.put("vod_pic", jSONObject2.optString("vodPic"));
                            jSONObject3.put("vod_remarks", jSONObject2.optString("vodRemarks"));
                            jSONArray.put(jSONObject3);
                        }
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("list", jSONArray);
                        return jSONObject4.toString();
                    } catch (Exception e) {
                        return "{\"list\":[]}";
                    }
                }
            }
