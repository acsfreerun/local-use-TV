            package com.github.catvod.spider;

            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.h;
            import com.github.catvod.spider.merge.p027b.k;
            import java.text.SimpleDateFormat;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.Date;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class SportsGuazi extends Spider {
                public final String b = "KANGEQIU@8868!~.";
                public final String a = "0200010900030207";

                public static HashMap c() {
                    HashMap mapC = h.c("User-Agent", "okhttp/3.12.0", "content-type", "application/x-www-form-urlencoded");
                    mapC.put("user-platform", "null");
                    mapC.put("client-version", "3.0.1.1");
                    mapC.put("client-channel", "");
                    mapC.put("token", "");
                    return mapC;
                }

                /* JADX WARN: Code duplicated, block: B:14:0x009c  */
                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException {
                    String str3 = str;
                    if (!str2.equals("1")) {
                        return "";
                    }
                    HashMap mapC = h.c("hot", "{\"frame\":\"0\",\"hot\":\"1\",\"tag\":\"0\",\"type\":\"0\"}", "nba", "{\"frame\":\"0\",\"hot\":\"0\",\"tag\":\"37\",\"type\":\"0\"}");
                    mapC.put("football", "{\"frame\":\"0\",\"hot\":\"0\",\"tag\":\"0\",\"type\":\"1\"}");
                    mapC.put("basketball", "{\"frame\":\"0\",\"hot\":\"0\",\"tag\":\"0\",\"type\":\"2\"}");
                    if (!mapC.containsKey(str3)) {
                        str3 = "all";
                    }
                    String str4 = (String) mapC.get(str3);
                    HashMap map2 = new HashMap();
                    String str5 = this.b;
                    String str6 = this.a;
                    map2.put("parameter", com.github.catvod.spider.merge.A.a.bo(str4, str5, str6));
                    ArrayList arrayList = new ArrayList();
                    long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd HH:mm");
                    int i = 0;
                    for (JSONArray jSONArray = new JSONArray(com.github.catvod.spider.merge.A.a.an(new JSONObject(com.github.catvod.spider.merge.p036k.b.g("https://api.46d5umpk.com/gz/live/sports?parameter=key", map2, c()).a()).getString("data"), str5, str6)); i < jSONArray.length(); jSONArray = jSONArray) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        long j = jSONObject.getLong("match_time") * 1000;
                        if (j >= jCurrentTimeMillis) {
                            String str7 = simpleDateFormat.format(new Date(j));
                            if (jSONObject.getInt("m_status") < 2) {
                                String string = jSONObject.getString("event_name");
                                String str8 = "" + jSONObject.getInt("mid");
                                String string2 = jSONObject.getJSONObject("home").getString("logo");
                                String str9 = jSONObject.getJSONObject("home").getString("name") + " vs " + jSONObject.getJSONObject("visiting").getString("name");
                                String str10 = string + " " + str7 + " " + jSONObject.getString("match_status_info");
                                int i2 = jSONObject.getJSONObject("home").getInt("score");
                                int i3 = jSONObject.getJSONObject("visiting").getInt("score");
                                if (i2 > 0 || i3 > 0) {
                                    str10 = str10 + " 比分" + i2 + "-" + i3;
                                }
                                k.b(str8, str9, string2, str10, arrayList);
                            }
                        }
                        i++;
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                public String detailContent(List<String> list) throws JSONException {
                    String str = list.get(0);
                    String strJ = com.github.catvod.spider.merge.A.a.j("{\"mid\":\"", str, "\"}");
                    HashMap map = new HashMap();
                    String str2 = this.b;
                    String str3 = this.a;
                    map.put("parameter", com.github.catvod.spider.merge.A.a.bo(strJ, str2, str3));
                    JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.A.a.an(new JSONObject(com.github.catvod.spider.merge.p036k.b.g("https://api.46d5umpk.com/gz/live/detail?parameter=key", map, c()).a()).getString("data"), str2, str3));
                    String string = jSONObject.getJSONObject("home").getString("logo");
                    String str4 = jSONObject.getJSONObject("home").getString("name") + " vs " + jSONObject.getJSONObject("visiting").getString("name");
                    String string2 = jSONObject.getString("match_status_info");
                    int i = jSONObject.getJSONObject("home").getInt("score");
                    int i2 = jSONObject.getJSONObject("visiting").getInt("score");
                    if (i > 0 || i2 > 0) {
                        string2 = string2 + " 比分" + i + "-" + i2;
                    }
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e(str, str4, string, string2);
                    eVar.h(string2 + "");
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(" 瓜子 ");
                    ArrayList arrayList3 = new ArrayList();
                    JSONArray jSONArray = jSONObject.getJSONArray("live_line");
                    for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                        arrayList3.add(jSONObject2.getString("name") + "$" + jSONObject2.getString("m3u8"));
                    }
                    arrayList.add(TextUtils.join("#", arrayList3));
                    eVar.m(TextUtils.join("$$$", arrayList2));
                    eVar.n(TextUtils.join("$$$", arrayList));
                    return com.github.catvod.spider.merge.p028c.c.m(eVar);
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    List listAsList = Arrays.asList("hot", "nba", "football", "basketball");
                    List listAsList2 = Arrays.asList("热门", "NBA", "足球", "篮球");
                    for (int i = 0; i < listAsList.size(); i++) {
                        arrayList.add(new com.github.catvod.spider.merge.p028c.a((String) listAsList.get(i), (String) listAsList2.get(i), null));
                    }
                    return com.github.catvod.spider.merge.p028c.c.a("{}", arrayList);
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    HashMap mapC = h.c("User-Agent", "Lavf/57.83.100", "Referer", "http://WJiZxLXA2.com/");
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    cVar.s(str2);
                    cVar.m19e((Map) mapC);
                    return cVar.toString();
                }
            }
