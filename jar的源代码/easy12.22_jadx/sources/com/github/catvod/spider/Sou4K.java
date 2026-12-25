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
            public class Sou4K extends Pan {
                private Map a() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Referer", "https://sou4k.com/");
                    map.put("Accept", "application/json, text/plain, */*");
                    return map;
                }

                private static String getCloudIcon(String str) {
                    if (str.equals("aliyun")) {
                        return "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/8Yr6/1200X800/aliyun.jpg/webp";
                    }
                    if (str.equals("quark")) {
                        return "https://img.51shazhu.com/autoupload/g1b6f/20260807/bsds/1200X800/quark.jpg/webp";
                    }
                    if (str.equals("uc")) {
                        return "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/kbEn/1200X800/uc.jpg/webp";
                    }
                    if (str.equals("baidu")) {
                        return "https://img.51shazhu.com/autoupload/g1b6f/20260806/V6JN/1200X800/baidu.jpg/webp";
                    }
                    if (str.equals("xunlei")) {
                        return "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260623/4oPO/1200X800/xunlei.jpg/webp";
                    }
                    if (str.equals("tianyi")) {
                        return "https://img.51shazhu.com/autoupload/g1b6f/20260807/kltE/1200X800/189.jpg/webp";
                    }
                    if (str.equals("123")) {
                        return "https://img.51shazhu.com/autoupload/g1b6f/20260806/bp2h/1200X800/123.jpg/webp";
                    }
                    return str.equals("mobile") ? "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/D9nT/1200X800/139.jpg/webp" : "";
                }

                public String categoryContent(String str, String str2, boolean z, HashMap map) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (!"1".equals(str2)) {
                            jSONObject.put("list", new JSONArray());
                            return jSONObject.toString();
                        }
                        JSONArray jSONArrayOptJSONArray = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://sou4k.com/api/recommend/" + str, a())).optJSONArray("data");
                        JSONArray jSONArray = new JSONArray();
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    String strOptString = jSONObjectOptJSONObject.optString("title");
                                    jSONObject2.put("vod_id", strOptString);
                                    jSONObject2.put("vod_name", strOptString);
                                    String strOptString2 = jSONObjectOptJSONObject.optString("poster_url");
                                    if (!strOptString2.startsWith("http")) {
                                        strOptString2 = "https://sou4k.com/" + strOptString2;
                                    }
                                    jSONObject2.put("vod_pic", strOptString2);
                                    jSONObject2.put("vod_remarks", "评分：" + jSONObjectOptJSONObject.optString("vote_average"));
                                    jSONArray.put(jSONObject2);
                                }
                            }
                        }
                        jSONObject.put("list", jSONArray);
                        return jSONObject.toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                @Override // com.github.catvod.spider.Pan
                public String detailContent(List list) {
                    JSONArray jSONArrayOptJSONArray;
                    try {
                        String str = (String) list.get(0);
                        JSONObject jSONObjectOptJSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://sou4k.com/api/search?q=" + URLEncoder.encode(str, "UTF-8") + "&page=1&page_size=9999", a())).optJSONObject("data");
                        if (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("results")) == null) {
                            return "";
                        }
                        JSONArray jSONArray = new JSONArray();
                        int length = jSONArrayOptJSONArray.length();
                        if (length > 30) {
                            length = 30;
                        }
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject2 != null && "cloud".equals(jSONObjectOptJSONObject2.optString("type"))) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("disk_type", jSONObjectOptJSONObject2.optString("disk_type"));
                                jSONObject.put("share_url", jSONObjectOptJSONObject2.optString("share_url"));
                                jSONObject.put("pwd", jSONObjectOptJSONObject2.optString("pwd"));
                                jSONArray.put(jSONObject);
                            }
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("items", jSONArray);
                        String string = jSONObject2.toString();
                        Map mapA = a();
                        mapA.put("Content-Type", "application/json");
                        JSONArray jSONArrayOptJSONArray2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://sou4k.com/api/check-links", string, mapA).a()).optJSONArray("results");
                        if (jSONArrayOptJSONArray2 == null) {
                            return "";
                        }
                        ArrayList arrayList = new ArrayList();
                        int length2 = jSONArrayOptJSONArray2.length();
                        for (int i2 = 0; i2 < length2 && arrayList.size() < 3; i2++) {
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i2);
                            if (jSONObjectOptJSONObject3 != null && "链接有效".equals(jSONObjectOptJSONObject3.optString("summary"))) {
                                arrayList.add(jSONObjectOptJSONObject3.optString("url"));
                            }
                        }
                        PanOrder.sort(arrayList);
                        String strDetailContentVodPlayFrom = detailContentVodPlayFrom(arrayList);
                        String strDetailContentVodPlayUrl = detailContentVodPlayUrl(arrayList);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("vod_id", str);
                        jSONObject3.put("vod_name", str);
                        jSONObject3.put("vod_play_from", strDetailContentVodPlayFrom);
                        jSONObject3.put("vod_play_url", strDetailContentVodPlayUrl);
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(jSONObject3);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("list", jSONArray2);
                        return com.github.catvod.spider.merge.p026a.a.processVodData(jSONObject4.toString());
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
                        jSONObject2.put("type_id", "high_score");
                        jSONObject2.put("type_name", "电影排行");
                        jSONArray.put(jSONObject2);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("type_id", "classic_tv");
                        jSONObject3.put("type_name", "剧集排行");
                        jSONArray.put(jSONObject3);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("type_id", "short");
                        jSONObject4.put("type_name", "短剧排行");
                        jSONArray.put(jSONObject4);
                        jSONObject.put("class", jSONArray);
                        return jSONObject.toString();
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
                    return null;
                }
            }
