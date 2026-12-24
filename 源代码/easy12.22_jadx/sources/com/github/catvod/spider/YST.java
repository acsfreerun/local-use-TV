            package com.github.catvod.spider;

            import android.content.Context;
            import com.github.catvod.crawler.Spider;
            import java.util.HashMap;
            import java.util.List;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class YST extends Spider {
                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    JSONObject jSONObjectOptJSONObject;
                    JSONArray jSONArrayOptJSONArray;
                    JSONObject jSONObjectOptJSONObject2;
                    try {
                        HashMap map2 = new HashMap();
                        map2.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        map2.put("Referer", "https://www.btime.com/");
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://pc.api.btime.com/btimeweb/infoFlow?list_id=" + str + "&refresh=1&count=2000&expands=pageinfo", map2));
                        if (jSONObject.optInt("errno") != 0 || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list")) == null) {
                            return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":20,\"total\":0}";
                        }
                        JSONArray jSONArray = new JSONArray();
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject3 != null) {
                                String strOptString = jSONObjectOptJSONObject3.optString("gid");
                                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("data");
                                if (jSONObjectOptJSONObject4 != null) {
                                    String strOptString2 = jSONObjectOptJSONObject4.optString("title");
                                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject4.optJSONArray("covers");
                                    String strOptString3 = "";
                                    String strOptString4 = (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) ? "" : jSONArrayOptJSONArray2.optString(0);
                                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject4.optJSONArray("corner");
                                    if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0 && (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray3.optJSONObject(0)) != null) {
                                        strOptString3 = jSONObjectOptJSONObject2.optString("text");
                                    }
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("vod_id", strOptString);
                                    jSONObject2.put("vod_name", strOptString2);
                                    jSONObject2.put("vod_pic", strOptString4);
                                    jSONObject2.put("vod_remarks", strOptString3);
                                    jSONArray.put(jSONObject2);
                                }
                            }
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("list", jSONArray);
                        jSONObject3.put("page", "1");
                        jSONObject3.put("pagecount", 1);
                        jSONObject3.put("limit", 20);
                        jSONObject3.put("total", 20);
                        return jSONObject3.toString();
                    } catch (Exception e) {
                        return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":20,\"total\":0}";
                    }
                }

                public String detailContent(List<String> list) {
                    JSONObject jSONObjectOptJSONObject;
                    JSONObject jSONObjectOptJSONObject2;
                    String str = list.get(0);
                    try {
                        HashMap map = new HashMap();
                        map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        map.put("Referer", "https://www.btime.com/");
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://app.api.btime.com/video/play?id=" + str, map));
                        if (jSONObject.optInt("errno") != 0 || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
                            return "{\"list\":[]}";
                        }
                        String strOptString = jSONObjectOptJSONObject.optString("video_covers");
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("video_stream");
                        String strOptString2 = "";
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                            strOptString2 = jSONObjectOptJSONObject2.optString("stream_url");
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("vod_id", str);
                        jSONObject2.put("vod_name", "");
                        jSONObject2.put("vod_pic", strOptString);
                        jSONObject2.put("vod_play_from", "养生堂");
                        jSONObject2.put("vod_play_url", "养生堂$" + strOptString2);
                        jSONObject2.put("vod_actor", "");
                        jSONObject2.put("vod_director", "");
                        jSONObject2.put("vod_content", "");
                        jSONObject2.put("vod_year", "");
                        jSONObject2.put("vod_area", "");
                        jSONObject2.put("vod_remarks", "");
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(jSONObject2);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("list", jSONArray);
                        return jSONObject3.toString();
                    } catch (Exception e) {
                        return "{\"list\":[]}";
                    }
                }

                public String homeContent(boolean z) {
                    JSONArray jSONArray = new JSONArray();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type_id", "btv_08da67cea600bf3c78973427bfaba12d_s0_2026");
                        jSONObject.put("type_name", "2026");
                        jSONArray.put(jSONObject);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("type_id", "btv_08da67cea600bf3c78973427bfaba12d_s0_2025");
                        jSONObject2.put("type_name", "2025");
                        jSONArray.put(jSONObject2);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("type_id", "btv_08da67cea600bf3c78973427bfaba12d_s0_2024");
                        jSONObject3.put("type_name", "2024");
                        jSONArray.put(jSONObject3);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("type_id", "btv_08da67cea600bf3c78973427bfaba12d_s0_2023");
                        jSONObject4.put("type_name", "2023");
                        jSONArray.put(jSONObject4);
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("type_id", "btv_08da67cea600bf3c78973427bfaba12d_s0_2022");
                        jSONObject5.put("type_name", "2022");
                        jSONArray.put(jSONObject5);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("type_id", "btv_08da67cea600bf3c78973427bfaba12d_s0_2021");
                        jSONObject6.put("type_name", "2021");
                        jSONArray.put(jSONObject6);
                        JSONObject jSONObject7 = new JSONObject();
                        jSONObject7.put("type_id", "btv_08da67cea600bf3c78973427bfaba12d_s0_2020");
                        jSONObject7.put("type_name", "2020");
                        jSONArray.put(jSONObject7);
                        JSONObject jSONObject8 = new JSONObject();
                        jSONObject8.put("type_id", "btv_08da67cea600bf3c78973427bfaba12d_s0_2019");
                        jSONObject8.put("type_name", "2019");
                        jSONArray.put(jSONObject8);
                        JSONObject jSONObject9 = new JSONObject();
                        jSONObject9.put("type_id", "btv_08da67cea600bf3c78973427bfaba12d_s0_2018");
                        jSONObject9.put("type_name", "2018");
                        jSONArray.put(jSONObject9);
                        JSONObject jSONObject10 = new JSONObject();
                        jSONObject10.put("class", jSONArray);
                        jSONObject10.put("list", new JSONArray());
                        return jSONObject10.toString();
                    } catch (Exception e) {
                        return "{\"class\":[],\"list\":[]}";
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
                    if (str2 == null || str2.isEmpty()) {
                        return "{\"parse\":0,\"url\":\"\"}";
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("parse", 0);
                    jSONObject.put("url", str2);
                    return jSONObject.toString();
                }
            }
