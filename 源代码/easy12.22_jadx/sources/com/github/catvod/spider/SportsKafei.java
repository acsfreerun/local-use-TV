            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.List;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class SportsKafei extends Spider {
                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = "1";
                        }
                        HashMap map2 = new HashMap();
                        map2.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        map2.put("Accept", "application/json");
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://kafeizhibo.cc/api/v1/schedule?type=" + str + "&page=" + str2 + "&size=30", map2));
                        if (jSONObject.optInt("code") != 200) {
                            return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":30,\"total\":0}";
                        }
                        JSONArray jSONArray = jSONObject.getJSONArray("data");
                        if (jSONArray.length() == 0) {
                            return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":30,\"total\":0}";
                        }
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            JSONObject jSONObject3 = new JSONObject();
                            JSONObject jSONObject4 = jSONObject2.getJSONObject("archor");
                            if (jSONObject4 != null) {
                                jSONObject3.put("vod_id", jSONObject4.getString("room_id"));
                            }
                            jSONObject3.put("vod_name", jSONObject2.getString("home_team") + " VS " + jSONObject2.getString("away_team"));
                            jSONObject3.put("vod_pic", jSONObject2.getString("home_team_logo"));
                            jSONObject3.put("vod_remarks", jSONObject2.getString("league_name"));
                            jSONArray2.put(jSONObject3);
                        }
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("list", jSONArray2);
                        jSONObject5.put("page", str2);
                        jSONObject5.put("pagecount", 100);
                        jSONObject5.put("limit", 30);
                        jSONObject5.put("total", 6000);
                        return jSONObject5.toString();
                    } catch (Exception e) {
                        return "{\"list\":[],\"page\":1,\"pagecount\":1,\"limit\":30,\"total\":0}";
                    }
                }

                public String detailContent(List<String> list) {
                    try {
                        String str = "https://kafeizhibo.cc/api/v1/room/" + list.get(0);
                        HashMap map = new HashMap();
                        map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        map.put("Accept", "application/json");
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(str, map));
                        if (jSONObject.optInt("code") != 200) {
                            return "{\"list\":[]}";
                        }
                        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("room_info");
                        JSONArray jSONArray = jSONObject2.getJSONArray("signals");
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("vod_id", jSONObject3.getString("room_id"));
                        jSONObject4.put("vod_name", jSONObject3.getString("title"));
                        jSONObject4.put("vod_pic", "");
                        jSONObject4.put("vod_director", jSONObject3.getString("league"));
                        jSONObject4.put("vod_actor", jSONObject3.getString("home_team") + " VS " + jSONObject3.getString("away_team"));
                        jSONObject4.put("vod_content", "");
                        jSONObject4.put("vod_year", "");
                        jSONObject4.put("vod_area", "");
                        jSONObject4.put("vod_remarks", "");
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject5 = jSONArray.getJSONObject(i);
                            String string = jSONObject5.getString("name");
                            String string2 = jSONObject5.getString("stream_url");
                            if (i > 0) {
                                sb.append("#");
                            }
                            sb.append(string);
                            sb.append("$");
                            sb.append(string2);
                        }
                        jSONObject4.put("vod_play_from", "咖啡体育");
                        jSONObject4.put("vod_play_url", sb.toString());
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(jSONObject4);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("list", jSONArray2);
                        return jSONObject6.toString();
                    } catch (Exception e) {
                        return "{\"list\":[]}";
                    }
                }

                public String homeContent(boolean z) throws JSONException {
                    JSONArray jSONArray = new JSONArray();
                    List listAsList = Arrays.asList("hot", "1", "2");
                    List listAsList2 = Arrays.asList("热门", "足球", "篮球");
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

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("url", str2);
                        jSONObject.put("parse", 0);
                        jSONObject.put("header", new JSONObject());
                        return jSONObject.toString();
                    } catch (JSONException e) {
                        e.printStackTrace();
                        return "{\"parse\":0,\"url\":\"\",\"header\":{}}";
                    }
                }
            }
