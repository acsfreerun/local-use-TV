            package com.github.catvod.spider;

            import android.content.Context;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p038m.k;
            import java.util.HashMap;
            import java.util.List;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class ALLLive extends Spider {
                private static String faToken;

                public String categoryContent(String str, String str2, boolean z, HashMap map) throws JSONException {
                    JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("http://127.0.0.1:5266/alllive/recommend?site=" + str + "&page=" + str + "&fa=" + faToken, null));
                    if (jSONObject.optInt("code") != 0) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("list", new JSONArray());
                        return jSONObject2.toString();
                    }
                    JSONArray jSONArray = jSONObject.getJSONObject("data").getJSONArray("items");
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                        String string = jSONObject3.getString("room_id");
                        String string2 = jSONObject3.getString("title");
                        String string3 = jSONObject3.getString("cover");
                        String string4 = jSONObject3.getString("user_name");
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("vod_id", str + "@" + string);
                        jSONObject4.put("vod_name", string2);
                        jSONObject4.put("vod_pic", string3);
                        jSONObject4.put("vod_remarks", string4);
                        jSONArray2.put(jSONObject4);
                    }
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("list", jSONArray2);
                    return jSONObject5.toString();
                }

                public String detailContent(List list) throws JSONException {
                    String str = (String) list.get(0);
                    String[] strArrSplit = str.split("@");
                    String str2 = strArrSplit[0];
                    String str3 = strArrSplit[1];
                    StringBuilder sbAppend = new StringBuilder().append("http://127.0.0.1:5266/alllive/detail?site=").append(str2).append("&room_id=").append(str3).append("&fa=");
                    String str4 = faToken;
                    JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(sbAppend.append(str4).toString(), null));
                    if (jSONObject.optInt("code") != 0) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("list", new JSONArray());
                        return jSONObject2.toString();
                    }
                    JSONObject jSONObject3 = jSONObject.getJSONObject("data");
                    String string = jSONObject3.getString("title");
                    String string2 = jSONObject3.getString("cover");
                    String string3 = jSONObject3.getString("user_name");
                    JSONObject jSONObject4 = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("http://127.0.0.1:5266/alllive/qualities?site=" + str2 + "&room_id=" + str3 + "&fa=" + str4, null));
                    if (jSONObject4.optInt("code") != 0) {
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("list", new JSONArray());
                        return jSONObject5.toString();
                    }
                    JSONArray jSONArray = jSONObject4.getJSONArray("data");
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String string4 = jSONArray.getJSONObject(i).getString("quality");
                        if (i > 0) {
                            sb.append("$$$");
                        }
                        sb.append(string4);
                    }
                    String string5 = sb.toString();
                    StringBuilder sb2 = new StringBuilder();
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        String string6 = jSONArray.getJSONObject(i2).getString("quality");
                        if (i2 > 0) {
                            sb2.append("$$$");
                        }
                        sb2.append("直播$");
                        sb2.append(str);
                        sb2.append("@");
                        sb2.append(string6);
                    }
                    String string7 = sb2.toString();
                    JSONObject jSONObject6 = new JSONObject();
                    JSONArray jSONArray2 = new JSONArray();
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put("vod_id", str);
                    jSONObject7.put("vod_name", string);
                    jSONObject7.put("vod_pic", string2);
                    jSONObject7.put("vod_remarks", string3);
                    jSONObject7.put("vod_play_from", string5);
                    jSONObject7.put("vod_play_url", string7);
                    jSONArray2.put(jSONObject7);
                    jSONObject6.put("list", jSONArray2);
                    return jSONObject6.toString();
                }

                public String homeContent(boolean z) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("type_id", "douyu");
                    jSONObject2.put("type_name", "斗鱼");
                    jSONArray.put(jSONObject2);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("type_id", "huya");
                    jSONObject3.put("type_name", "虎牙");
                    jSONArray.put(jSONObject3);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("type_id", "douyin");
                    jSONObject4.put("type_name", "抖音");
                    jSONArray.put(jSONObject4);
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("type_id", "kuaishou");
                    jSONObject5.put("type_name", "快手");
                    jSONArray.put(jSONObject5);
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put("type_id", "bilibili");
                    jSONObject6.put("type_name", "哔哩");
                    jSONArray.put(jSONObject6);
                    jSONObject.put("class", jSONArray);
                    return jSONObject.toString();
                }

                public void init(Context context, String str) throws InterruptedException {
                    super.init(context, str);
                    for (int i = 0; i < 10; i++) {
                        try {
                            if (com.github.catvod.spider.merge.p036k.b.l("http://127.0.0.1:5266/api/ping", null).equals("ok")) {
                                try {
                                    String strA = k.a(k.d("/iptv_auth_token"));
                                    if (strA == null) {
                                        strA = "";
                                    }
                                    faToken = strA;
                                    return;
                                } catch (Exception e) {
                                    return;
                                }
                            }
                            Thread.sleep(1000L);
                        } catch (Exception e2) {
                        }
                    }
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List list) throws JSONException {
                    String[] strArrSplit = str2.split("@");
                    String str3 = strArrSplit[0];
                    String str4 = strArrSplit[1];
                    JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("http://127.0.0.1:5266/alllive/play_urls?site=" + str3 + "&room_id=" + str4 + "&quality=" + strArrSplit[2] + "&fa=" + faToken, null));
                    if (jSONObject.optInt("code") != 0) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("url", new JSONArray());
                        jSONObject2.put("header", "{}");
                        return jSONObject2.toString();
                    }
                    JSONObject jSONObject3 = jSONObject.getJSONObject("data");
                    String string = jSONObject3.getString("quality");
                    JSONArray jSONArray = jSONObject3.getJSONArray("urls");
                    JSONObject jSONObject4 = jSONObject3.getJSONObject("headers");
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        jSONArray2.put(string + (i + 1));
                        jSONArray2.put(jSONArray.getString(i));
                    }
                    String string2 = jSONObject4.toString();
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("url", jSONArray2);
                    jSONObject5.put("header", string2);
                    jSONObject5.put("danmaku", "ws://127.0.0.1:5266/alllive/danmaku/ws?site=" + str3 + "&room_id=" + str4 + "&fa=" + faToken);
                    return jSONObject5.toString();
                }

                public String searchContent(String str, boolean z) {
                    return null;
                }
            }
