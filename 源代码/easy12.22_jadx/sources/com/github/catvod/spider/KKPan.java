            package com.github.catvod.spider;

            import android.content.Context;
            import java.net.URLEncoder;
            import java.util.Collections;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class KKPan extends Pan {
                private Map a() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Referer", "https://www.kkpans.com/");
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
                    if (str.equals("guangya")) {
                        return "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260625/kqrL/1200X800/guangya.jpg/webp";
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
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://www.kkpans.com/api/resources/public?page=" + str2 + "&limit=24&platform=" + str + "&sort=hot", a()));
                        JSONArray jSONArray = jSONObject.getJSONArray("data");
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            if (jSONObject2.optString("file_type").equals("video")) {
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("vod_id", jSONObject2.optString("share_link"));
                                jSONObject3.put("vod_name", jSONObject2.optString("file_name"));
                                jSONObject3.put("vod_pic", getCloudIcon(jSONObject2.optString("target_platform")));
                                jSONObject3.put("vod_remarks", jSONObject2.optString("updated_at"));
                                jSONArray2.put(jSONObject3);
                            }
                        }
                        int iOptInt = jSONObject.optInt("page");
                        int iOptInt2 = jSONObject.optInt("limit");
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
                public String detailContent(List<String> list) {
                    return super.detailContent(Collections.singletonList(list.get(0)));
                }

                public String homeContent(boolean z) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("type_id", "quark");
                        jSONObject2.put("type_name", "夸克网盘");
                        jSONArray.put(jSONObject2);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("type_id", "baidu");
                        jSONObject3.put("type_name", "百度网盘");
                        jSONArray.put(jSONObject3);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("type_id", "guangya");
                        jSONObject4.put("type_name", "光鸭云盘");
                        jSONArray.put(jSONObject4);
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("type_id", "xunlei");
                        jSONObject5.put("type_name", "迅雷云盘");
                        jSONArray.put(jSONObject5);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("type_id", "uc");
                        jSONObject6.put("type_name", "UC网盘");
                        jSONArray.put(jSONObject6);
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
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://www.kkpans.com/api/resources/public?page=1&limit=24&search=" + URLEncoder.encode(str, "UTF-8") + "&sort=featured", a())).optJSONArray("data");
                        JSONArray jSONArray = new JSONArray();
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i);
                                if (jSONObject.optString("file_type").equals("video")) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("vod_id", jSONObject.optString("share_link"));
                                    jSONObject2.put("vod_name", jSONObject.optString("file_name"));
                                    jSONObject2.put("vod_pic", getCloudIcon(jSONObject.optString("target_platform")));
                                    jSONObject2.put("vod_remarks", jSONObject.optString("updated_at"));
                                    jSONArray.put(jSONObject2);
                                }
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
