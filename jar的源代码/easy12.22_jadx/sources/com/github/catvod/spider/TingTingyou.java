            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.v;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.List;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class TingTingyou extends Spider {
                public static String a;

                public static HashMap b() {
                    HashMap mapB = v.b("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    mapB.put("Referer", "https://www.tingyou.fm/");
                    mapB.put("Origin", "https://www.tingyou.fm");
                    mapB.put("Content-Type", "application/json");
                    return mapB;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = "1";
                        }
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://api-preview.toulaopao.cc/api/h5/listening/rank?section=" + str + "&page=" + str2, b()));
                        if (!"成功".equals(jSONObject.optString("detail", ""))) {
                            return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":20,\"total\":0}";
                        }
                        JSONArray jSONArray = jSONObject.getJSONArray("items");
                        if (jSONArray.length() == 0) {
                            return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":20,\"total\":0}";
                        }
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("vod_id", jSONObject2.optString("id"));
                            jSONObject3.put("vod_name", jSONObject2.optString("title"));
                            jSONObject3.put("vod_pic", jSONObject2.optString("cover_url"));
                            jSONObject3.put("vod_remarks", jSONObject2.optString("type"));
                            jSONArray2.put(jSONObject3);
                        }
                        int iOptInt = jSONObject.optInt("total");
                        int iOptInt2 = jSONObject.optInt("page_size");
                        if (iOptInt2 <= 0) {
                            iOptInt2 = 30;
                        }
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("list", jSONArray2);
                        jSONObject4.put("page", Integer.parseInt(str2));
                        jSONObject4.put("pagecount", ((iOptInt + iOptInt2) - 1) / iOptInt2);
                        jSONObject4.put("limit", iOptInt2);
                        jSONObject4.put("total", iOptInt);
                        return jSONObject4.toString();
                    } catch (Exception e) {
                        return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":20,\"total\":0}";
                    }
                }

                public String detailContent(List<String> list) {
                    String str = list.get(0);
                    try {
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://api-preview.toulaopao.cc/api/h5/listening/album/" + str, b()));
                        if (!"成功".equals(jSONObject.optString("detail", ""))) {
                            return "{\"list\":[]}";
                        }
                        String strOptString = jSONObject.optString("id");
                        String strOptString2 = jSONObject.optString("title");
                        String strOptString3 = jSONObject.optString("cover_url");
                        String strOptString4 = jSONObject.optString("count");
                        String strOptString5 = jSONObject.optString("type");
                        String strOptString6 = jSONObject.optString("synopsis");
                        String strOptString7 = jSONObject.optString("author");
                        String strOptString8 = jSONObject.optString("teller");
                        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://api-preview.toulaopao.cc/api/h5/listening/chapters/" + str, b()));
                        if (!"成功".equals(jSONObject2.optString("detail", ""))) {
                            return "{\"list\":[]}";
                        }
                        JSONArray jSONArray = jSONObject2.getJSONArray("chapters");
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                            if (sb.length() > 0) {
                                sb.append("#");
                            }
                            sb.append(jSONObject3.optString("title"));
                            sb.append("$");
                            sb.append(str);
                            sb.append("|");
                            sb.append(jSONObject3.optString("index"));
                        }
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("vod_id", strOptString);
                        jSONObject4.put("vod_name", strOptString2);
                        jSONObject4.put("vod_pic", strOptString3);
                        jSONObject4.put("vod_remarks", strOptString4);
                        jSONObject4.put("vod_content", strOptString6);
                        jSONObject4.put("vod_director", strOptString7);
                        jSONObject4.put("vod_actor", strOptString8);
                        jSONObject4.put("type_name", strOptString5);
                        jSONObject4.put("vod_play_from", "听友");
                        jSONObject4.put("vod_play_url", sb.toString());
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(jSONObject4);
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("list", jSONArray2);
                        return jSONObject5.toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "{\"list\":[]}";
                    }
                }

                public String homeContent(boolean z) {
                    JSONArray jSONArray = new JSONArray();
                    try {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(Arrays.asList("latest", "hot", "recommend", "serial", "storytelling"));
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.addAll(Arrays.asList("最新", "热门", "推荐", "连载", "评书"));
                        for (int i = 0; i < arrayList.size(); i++) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("type_id", (String) arrayList.get(i));
                            jSONObject.put("type_name", (String) arrayList2.get(i));
                            jSONArray.put(jSONObject);
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("class", jSONArray);
                        return jSONObject2.toString();
                    } catch (Exception e) {
                        return "{\"class\":[]}";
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

                public String playerContent$EasyParse(String str, String str2, List<String> list) throws JSONException {
                    try {
                        String[] strArrSplit = str2.split("\\|");
                        if (strArrSplit.length >= 2) {
                            String str3 = strArrSplit[0];
                            String str4 = strArrSplit[1];
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("album_id", str3);
                            jSONObject.put("chapter_idx", Integer.parseInt(str4));
                            String strOptString = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://api-preview.toulaopao.cc/api/h5/listening/play", jSONObject.toString(), b()).a()).optString("play_url");
                            if (!TextUtils.isEmpty(strOptString)) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("parse", 0);
                                jSONObject2.put("url", strOptString);
                                jSONObject2.put("header", new JSONObject());
                                return jSONObject2.toString();
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("parse", 0);
                    jSONObject3.put("url", "");
                    jSONObject3.put("header", new JSONObject());
                    return jSONObject3.toString();
                }

                public String searchContent(String str, boolean z) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("keyword", str);
                        jSONObject.put("page", 1);
                        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://api-preview.toulaopao.cc/api/h5/listening/search", jSONObject.toString(), b()).a());
                        if (!"成功".equals(jSONObject2.optString("detail", ""))) {
                            return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":20,\"total\":0}";
                        }
                        JSONArray jSONArray = jSONObject2.getJSONArray("results");
                        if (jSONArray.length() == 0) {
                            return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":20,\"total\":0}";
                        }
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("vod_id", jSONObject3.optString("id"));
                            jSONObject4.put("vod_name", jSONObject3.optString("title"));
                            jSONObject4.put("vod_pic", jSONObject3.optString("cover_url"));
                            jSONObject4.put("vod_remarks", jSONObject3.optString("type"));
                            jSONArray2.put(jSONObject4);
                        }
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("list", jSONArray2);
                        jSONObject5.put("page", 1);
                        jSONObject5.put("pagecount", 100);
                        jSONObject5.put("limit", 20);
                        jSONObject5.put("total", 2000);
                        return jSONObject5.toString();
                    } catch (Exception e) {
                        return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":20,\"total\":0}";
                    }
                }
            }
