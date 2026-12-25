            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import java.security.MessageDigest;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Yidong4K extends Pan {
                public String a;

                private Map<String, String> f() {
                    HashMap map = new HashMap();
                    map.put("Origin", "https://vidsite.cloudseekr.com");
                    map.put("Accept", "application/json, text/plain, */*");
                    map.put("Cache-Control", "no-cache");
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Referer", "https://vidsite.cloudseekr.com/vid/app/");
                    map.put("Pragma", "no-cache");
                    map.put("Content-Type", "application/json; charset=utf-8");
                    map.put("Host", "vidsite.cloudseekr.com");
                    map.put("Connection", "Keep-Alive");
                    return map;
                }

                public final void b() {
                    String strValueOf;
                    if (TextUtils.isEmpty(this.a)) {
                        try {
                            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(("AiNewYiDong4K_" + System.currentTimeMillis() + "_" + System.nanoTime()).getBytes("UTF-8"));
                            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
                            for (byte b : bArrDigest) {
                                sb.append(Character.forDigit((b >> 4) & 15, 16));
                                sb.append(Character.forDigit(b & 15, 16));
                            }
                            strValueOf = sb.toString();
                        } catch (Exception unused) {
                            strValueOf = String.valueOf(System.currentTimeMillis());
                        }
                        this.a = strValueOf;
                    }
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("columnId", Integer.parseInt(str));
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(0);
                    jSONArray.put(0);
                    jSONArray.put(0);
                    jSONObject.put("cateIdList", jSONArray);
                    jSONObject.put("pageIndex", Integer.parseInt(str2));
                    jSONObject.put("pageSize", 9);
                    String strA = com.github.catvod.spider.merge.p036k.b.f("https://vidsite.cloudseekr.com/vidsite/vs/qryPageColumnVideo", jSONObject.toString(), f()).a();
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject(strA);
                    if (!jSONObject3.getString("code").equals("000000")) {
                        jSONObject2.put("list", new JSONArray());
                        jSONObject2.put("page", 1);
                        jSONObject2.put("pagecount", 1);
                        jSONObject2.put("limit", 9);
                        jSONObject2.put("total", 9);
                        return jSONObject2.toString();
                    }
                    JSONObject jSONObject4 = jSONObject3.getJSONObject("data");
                    JSONArray jSONArray2 = jSONObject4.getJSONArray("list");
                    int i = jSONObject4.getInt("total");
                    int i2 = jSONObject4.getInt("pages");
                    JSONArray jSONArray3 = new JSONArray();
                    for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                        JSONObject jSONObject5 = jSONArray2.getJSONObject(i3);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("vod_id", String.valueOf(jSONObject5.getInt("id")));
                        jSONObject6.put("vod_name", jSONObject5.getString("title"));
                        jSONObject6.put("vod_pic", jSONObject5.getString("appCoverUrl"));
                        jSONObject6.put("vod_remarks", "");
                        jSONArray3.put(jSONObject6);
                    }
                    jSONObject2.put("list", jSONArray3);
                    jSONObject2.put("page", Integer.parseInt(str2));
                    jSONObject2.put("pagecount", i2);
                    jSONObject2.put("limit", 9);
                    jSONObject2.put("total", i);
                    return jSONObject2.toString();
                }

                @Override // com.github.catvod.spider.Pan
                public String detailContent(List<String> list) throws JSONException {
                    b();
                    String str = list.get(0);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("videoId", Integer.parseInt(str));
                    jSONObject.put("fprint", this.a);
                    if (!new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://vidsite.cloudseekr.com/vidsite/vs/addAccessRecord", jSONObject.toString(), f()).a()).getString("code").equals("000000")) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("list", new JSONArray());
                        return jSONObject2.toString();
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("videoId", Integer.parseInt(str));
                    jSONObject3.put("fprint", this.a);
                    String strA = com.github.catvod.spider.merge.p036k.b.f("https://vidsite.cloudseekr.com/vidsite/vs/qryVideoDetail", jSONObject3.toString(), f()).a();
                    JSONObject jSONObject4 = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject5 = new JSONObject(strA);
                    if (!jSONObject5.getString("code").equals("000000")) {
                        jSONObject4.put("list", jSONArray);
                        return jSONObject4.toString();
                    }
                    JSONObject jSONObject6 = jSONObject5.getJSONObject("data");
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put("vod_id", String.valueOf(jSONObject6.getInt("id")));
                    jSONObject7.put("vod_name", jSONObject6.getString("title"));
                    jSONObject7.put("vod_pic", jSONObject6.getString("appCoverUrl"));
                    jSONObject7.put("vod_content", jSONObject6.getString("remark"));
                    jSONObject7.put("type_name", jSONObject6.getJSONArray("cateNameList").toString());
                    String string = jSONObject6.getString("resUrl");
                    ArrayList arrayList = new ArrayList();
                    if (string != null && !TextUtils.isEmpty(string)) {
                        arrayList.add(string);
                    }
                    String strDetailContentVodPlayFrom = detailContentVodPlayFrom(arrayList);
                    String strDetailContentVodPlayUrl = detailContentVodPlayUrl(arrayList);
                    jSONObject7.put("vod_play_from", strDetailContentVodPlayFrom);
                    jSONObject7.put("vod_play_url", strDetailContentVodPlayUrl);
                    jSONArray.put(jSONObject7);
                    jSONObject4.put("list", jSONArray);
                    return com.github.catvod.spider.merge.p026a.a.processVodData(jSONObject4.toString());
                }

                public String homeContent(boolean z) throws JSONException {
                    JSONArray jSONArray = new JSONArray();
                    List listAsList = Arrays.asList("1", "2", "3");
                    List listAsList2 = Arrays.asList("电影", "电视剧", "动漫");
                    for (int i = 0; i < listAsList.size(); i++) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type_id", listAsList.get(i));
                        jSONObject.put("type_name", listAsList2.get(i));
                        jSONArray.put(jSONObject);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("class", jSONArray);
                    jSONObject3.put("filters", jSONObject2);
                    return jSONObject3.toString();
                }

                @Override // com.github.catvod.spider.Pan
                public void init(Context context, String str) {
                    try {
                        b();
                        super.init(context, str);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                public String searchContent(String str, boolean z) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("columnId", 0);
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(0);
                    jSONArray.put(0);
                    jSONArray.put(0);
                    jSONObject.put("cateIdList", jSONArray);
                    jSONObject.put("pageIndex", 1);
                    jSONObject.put("pageSize", 9);
                    jSONObject.put("searchKey", str);
                    String strA = com.github.catvod.spider.merge.p036k.b.f("https://vidsite.cloudseekr.com/vidsite/vs/qryPageColumnVideo", jSONObject.toString(), f()).a();
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject(strA);
                    if (!jSONObject3.getString("code").equals("000000")) {
                        jSONObject2.put("list", new JSONArray());
                        jSONObject2.put("page", 1);
                        jSONObject2.put("pagecount", 1);
                        jSONObject2.put("limit", 9);
                        jSONObject2.put("total", 0);
                        return jSONObject2.toString();
                    }
                    JSONObject jSONObject4 = jSONObject3.getJSONObject("data");
                    JSONArray jSONArray2 = jSONObject4.getJSONArray("list");
                    int i = jSONObject4.getInt("total");
                    int i2 = jSONObject4.getInt("pages");
                    JSONArray jSONArray3 = new JSONArray();
                    for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                        JSONObject jSONObject5 = jSONArray2.getJSONObject(i3);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("vod_id", String.valueOf(jSONObject5.getInt("id")));
                        jSONObject6.put("vod_name", jSONObject5.getString("title"));
                        jSONObject6.put("vod_pic", jSONObject5.getString("appCoverUrl"));
                        jSONObject6.put("vod_remarks", "");
                        jSONArray3.put(jSONObject6);
                    }
                    jSONObject2.put("list", jSONArray3);
                    jSONObject2.put("page", 1);
                    jSONObject2.put("pagecount", i2);
                    jSONObject2.put("limit", 9);
                    jSONObject2.put("total", i);
                    return jSONObject2.toString();
                }
            }
