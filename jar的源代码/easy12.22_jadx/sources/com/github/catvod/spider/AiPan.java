            package com.github.catvod.spider;

            import android.content.Context;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class AiPan extends Pan {
                private Map a() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Referer", "https://www.aipan.me/");
                    map.put("Accept", "application/json, text/plain, */*");
                    return map;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap map) {
                    try {
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://www.aipan.me/api/movies/list?" + str + "&page=" + str2 + "&pageSize=30", a()));
                        JSONArray jSONArray = jSONObject.getJSONArray("movies");
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("vod_id", jSONObject2.getString("id"));
                            jSONObject3.put("vod_name", jSONObject2.getString("title"));
                            jSONObject3.put("vod_pic", jSONObject2.getString("cover"));
                            String strOptString = jSONObject2.optString("rate");
                            if (strOptString.length() == 0) {
                                strOptString = "0";
                            }
                            jSONObject3.put("vod_remarks", "评分：" + strOptString);
                            jSONArray2.put(jSONObject3);
                        }
                        int iOptInt = jSONObject.optInt("page");
                        int iOptInt2 = jSONObject.optInt("pageSize");
                        int iOptInt3 = jSONObject.optInt("total");
                        int i2 = iOptInt2 > 0 ? ((iOptInt3 - 1) / iOptInt2) + 1 : 1;
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("list", jSONArray2);
                        jSONObject4.put("page", iOptInt);
                        jSONObject4.put("pagecount", i2);
                        jSONObject4.put("limit", iOptInt2);
                        jSONObject4.put("total", iOptInt3);
                        return jSONObject4.toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                @Override // com.github.catvod.spider.Pan
                public String detailContent(List list) {
                    try {
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://www.aipan.me/api/movies/detail/" + ((String) list.get(0)), a()));
                        ArrayList arrayList = new ArrayList();
                        JSONArray jSONArray = jSONObject.getJSONArray("panLinks");
                        for (int i = 0; i < jSONArray.length(); i++) {
                            arrayList.add(jSONArray.getJSONObject(i).getString("url"));
                        }
                        PanOrder.sort(arrayList);
                        String strDetailContentVodPlayFrom = detailContentVodPlayFrom(arrayList);
                        String strDetailContentVodPlayUrl = detailContentVodPlayUrl(arrayList);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("vod_id", jSONObject.optString("aipanId"));
                        jSONObject2.put("vod_name", jSONObject.optString("title"));
                        jSONObject2.put("vod_year", jSONObject.optString("year"));
                        jSONObject2.put("vod_content", jSONObject.optString("synopsis"));
                        jSONObject2.put("vod_area", jSONObject.optString("region"));
                        StringBuilder sb = new StringBuilder();
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("directors");
                        if (jSONArrayOptJSONArray != null) {
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                if (i2 > 0) {
                                    sb.append(",");
                                }
                                sb.append(jSONArrayOptJSONArray.optString(i2));
                            }
                        }
                        jSONObject2.put("vod_director", sb.toString());
                        StringBuilder sb2 = new StringBuilder();
                        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("actors");
                        if (jSONArrayOptJSONArray2 != null) {
                            for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                                if (i3 > 0) {
                                    sb2.append(",");
                                }
                                sb2.append(jSONArrayOptJSONArray2.optString(i3));
                            }
                        }
                        jSONObject2.put("vod_actor", sb2.toString());
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("评分：");
                        String strOptString = jSONObject.optString("imdbRating");
                        if (strOptString.length() == 0) {
                            strOptString = "0";
                        }
                        sb3.append(strOptString);
                        jSONObject2.put("vod_remarks", sb3.toString());
                        jSONObject2.put("vod_play_from", strDetailContentVodPlayFrom);
                        jSONObject2.put("vod_play_url", strDetailContentVodPlayUrl);
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(jSONObject2);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("list", jSONArray2);
                        return com.github.catvod.spider.merge.p026a.a.processVodData(jSONObject3.toString());
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                public String homeContent(boolean z) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("type_id", "top250=1");
                        jSONObject2.put("type_name", "TOP250");
                        jSONArray.put(jSONObject2);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("type_id", "sort=latest");
                        jSONObject3.put("type_name", "最新发布");
                        jSONArray.put(jSONObject3);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("type_id", "imdbMin=8&sort=latest");
                        jSONObject4.put("type_name", "高分精选");
                        jSONArray.put(jSONObject4);
                        jSONObject.put("class", jSONArray);
                        return jSONObject.toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                public String homeVideoContent() {
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://www.aipan.me/api/movies/home", a())).optJSONArray("hero");
                        JSONArray jSONArray = new JSONArray();
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i);
                                JSONObject jSONObject2 = new JSONObject();
                                String strOptString = jSONObject.optString("url");
                                jSONObject2.put("vod_id", strOptString.substring(strOptString.lastIndexOf(47) + 1));
                                jSONObject2.put("vod_name", jSONObject.optString("title"));
                                jSONObject2.put("vod_pic", jSONObject.optString("cover"));
                                String strOptString2 = jSONObject.optString("rate");
                                if (strOptString2.length() == 0) {
                                    strOptString2 = "0";
                                }
                                jSONObject2.put("vod_remarks", "评分：" + strOptString2);
                                jSONArray.put(jSONObject2);
                            }
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("list", jSONArray);
                        return jSONObject3.toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                @Override // com.github.catvod.spider.Pan
                public void init(Context context, String str) {
                    try {
                        super.init(context, str);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                public String searchContent(String str, boolean z) {
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://www.aipan.me/api/movies/search?q=" + URLEncoder.encode(str, "UTF-8"), a())).optJSONArray("movies");
                        JSONArray jSONArray = new JSONArray();
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("vod_id", jSONObject.optString("id"));
                                jSONObject2.put("vod_name", jSONObject.optString("title"));
                                jSONObject2.put("vod_pic", jSONObject.optString("cover"));
                                String strOptString = jSONObject.optString("rate");
                                if (strOptString.length() == 0) {
                                    strOptString = "0";
                                }
                                jSONObject2.put("vod_remarks", "评分：" + strOptString);
                                jSONArray.put(jSONObject2);
                            }
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("list", jSONArray);
                        return jSONObject3.toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }
            }
