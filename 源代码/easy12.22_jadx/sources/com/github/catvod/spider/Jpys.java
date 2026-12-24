            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import java.net.HttpURLConnection;
            import java.net.URL;
            import java.net.URLEncoder;
            import java.security.MessageDigest;
            import java.util.HashMap;
            import java.util.LinkedHashMap;
            import java.util.List;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Jpys extends Spider {
                private String a = "";

                private JSONObject api(String str, String str2) {
                    try {
                        String strValueOf = String.valueOf(System.currentTimeMillis());
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        linkedHashMap.put("Accept", "application/json, text/plain, */*");
                        linkedHashMap.put("deviceId", "63ffad23-a598-4f96-85d7-7bf5f3e4a0a2");
                        linkedHashMap.put("Referer", this.a + "/");
                        linkedHashMap.put("Origin", this.a);
                        linkedHashMap.put("t", strValueOf);
                        linkedHashMap.put("sign", sign(str2.replace("{t}", strValueOf)));
                        String strL = com.github.catvod.spider.merge.p036k.b.l(this.a + str, linkedHashMap);
                        return TextUtils.isEmpty(strL) ? new JSONObject() : new JSONObject(strL);
                    } catch (Throwable th) {
                        return new JSONObject();
                    }
                }

                private boolean checkDomainValid(String str) {
                    try {
                        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                        httpURLConnection.setInstanceFollowRedirects(true);
                        httpURLConnection.setRequestMethod("HEAD");
                        httpURLConnection.setConnectTimeout(10000);
                        httpURLConnection.setReadTimeout(10000);
                        int responseCode = httpURLConnection.getResponseCode();
                        boolean z = responseCode >= 200 && responseCode <= 399;
                        try {
                            httpURLConnection.disconnect();
                            return z;
                        } catch (Exception e) {
                            return z;
                        }
                    } catch (Exception e2) {
                        return false;
                    }
                }

                private static String hex(byte[] bArr) {
                    StringBuilder sb = new StringBuilder();
                    for (byte b : bArr) {
                        String hexString = Integer.toHexString(b & 255);
                        if (hexString.length() == 1) {
                            sb.append("0");
                        }
                        sb.append(hexString);
                    }
                    return sb.toString();
                }

                private static String sign(String str) {
                    try {
                        return hex(MessageDigest.getInstance("SHA-1").digest(hex(MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"))).getBytes("UTF-8")));
                    } catch (Throwable th) {
                        return "";
                    }
                }

                public String categoryContent(String str, String str2, boolean z, HashMap map) {
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = "1";
                        }
                        int i = Integer.parseInt(str2);
                        JSONObject jSONObjectApi = api("/api/mw-movie/anonymous/video/list?pageNum=" + i + "&pageSize=30&sort=1&sortBy=1&type1=" + str, "pageNum=" + i + "&pageSize=30&sort=1&sortBy=1&type1=" + str + "&key=cb808529bae6b6be45ecfab29a4889bc&t={t}");
                        if (jSONObjectApi.optInt("code") != 200) {
                            return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":30,\"total\":0}";
                        }
                        JSONObject jSONObject = jSONObjectApi.getJSONObject("data");
                        int iOptInt = jSONObject.optInt("totalCount");
                        int iOptInt2 = jSONObject.optInt("pageSize");
                        if (iOptInt2 <= 0) {
                            iOptInt2 = 30;
                        }
                        JSONArray jSONArray = jSONObject.getJSONArray("list");
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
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
                        return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":30,\"total\":0}";
                    }
                }

                public String detailContent(List list) {
                    String str = (String) list.get(0);
                    try {
                        JSONObject jSONObjectApi = api("/api/mw-movie/anonymous/video/detail?id=" + str, "id=" + str + "&key=cb808529bae6b6be45ecfab29a4889bc&t={t}");
                        if (jSONObjectApi.optInt("code") != 200) {
                            return "{\"list\":[]}";
                        }
                        JSONObject jSONObject = jSONObjectApi.getJSONObject("data");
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
                        eVar.m("金牌");
                        JSONArray jSONArray = jSONObject.getJSONArray("episodeList");
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            String strOptString = jSONObject2.optString("name");
                            String strOptString2 = jSONObject2.optString("nid");
                            if (i > 0) {
                                sb.append("#");
                            }
                            sb.append(strOptString);
                            sb.append("$");
                            sb.append(str);
                            sb.append("|");
                            sb.append(strOptString2);
                        }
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
                        String[] strArr = {"1", "2", "3", "4"};
                        String[] strArr2 = {"电影", "电视剧", "综艺", "动漫"};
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
                    JSONObject jSONObjectOptJSONObject;
                    try {
                        JSONObject jSONObjectApi = api("/api/mw-movie/anonymous/home/banner?clientType=3", "clientType=3&key=cb808529bae6b6be45ecfab29a4889bc&t={t}");
                        if (jSONObjectApi.optInt("code") != 200) {
                            return "{\"list\":[]}";
                        }
                        JSONArray jSONArray = jSONObjectApi.getJSONArray("data");
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            if (jSONObject.optInt("isAd") != 1 && (jSONObjectOptJSONObject = jSONObject.optJSONObject("videoData")) != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("vod_id", String.valueOf(jSONObjectOptJSONObject.optInt("vodId")));
                                jSONObject2.put("vod_name", jSONObjectOptJSONObject.optString("vodName"));
                                jSONObject2.put("vod_pic", jSONObjectOptJSONObject.optString("vodPic"));
                                jSONObject2.put("vod_remarks", jSONObjectOptJSONObject.optString("vodRemarks"));
                                jSONArray2.put(jSONObject2);
                            }
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("list", jSONArray2);
                        return jSONObject3.toString();
                    } catch (Exception e) {
                        return "{\"list\":[]}";
                    }
                }

                public void init(Context context, String str) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    for (String str2 : str.split(",")) {
                        if (checkDomainValid(str2)) {
                            this.a = str2.trim();
                            return;
                        }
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
                        JSONObject jSONObjectApi = api("/api/mw-movie/anonymous/v2/video/episode/url?clientType=1&id=" + str3 + "&nid=" + str4, "clientType=1&id=" + str3 + "&nid=" + str4 + "&key=cb808529bae6b6be45ecfab29a4889bc&t={t}");
                        if (jSONObjectApi.optInt("code") != 200) {
                            return "{\"parse\":0,\"url\":[]}";
                        }
                        JSONArray jSONArray = jSONObjectApi.getJSONObject("data").getJSONArray("list");
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String strOptString = jSONObject.optString("resolutionName");
                            String strOptString2 = jSONObject.optString("url");
                            jSONArray2.put(strOptString);
                            jSONArray2.put(strOptString2);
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
                    String strTrim = "";
                    if (str != null) {
                        try {
                            strTrim = str.trim();
                        } catch (Exception e) {
                            return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":12,\"total\":0}";
                        }
                    }
                    if (strTrim.isEmpty()) {
                        return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":12,\"total\":0}";
                    }
                    JSONObject jSONObjectApi = api("/api/mw-movie/anonymous/video/searchByWordPageable?keyword=" + URLEncoder.encode(strTrim, "UTF-8") + "&pageNum=1&pageSize=12&type=false", "keyword=" + strTrim + "&pageNum=1&pageSize=12&type=false&key=cb808529bae6b6be45ecfab29a4889bc&t={t}");
                    if (jSONObjectApi.optInt("code") != 200) {
                        return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":12,\"total\":0}";
                    }
                    JSONArray jSONArray = jSONObjectApi.getJSONObject("data").getJSONArray("list");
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
                    jSONObject3.put("page", 1);
                    jSONObject3.put("pagecount", 1);
                    jSONObject3.put("limit", 12);
                    jSONObject3.put("total", jSONArray2.length());
                    return jSONObject3.toString();
                }
            }
