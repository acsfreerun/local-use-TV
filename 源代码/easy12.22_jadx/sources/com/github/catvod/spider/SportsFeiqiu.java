            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.h;
            import com.github.catvod.spider.merge.p027b.k;
            import com.github.catvod.spider.merge.p027b.v;
            import java.net.URLEncoder;
            import java.security.InvalidAlgorithmParameterException;
            import java.security.InvalidKeyException;
            import java.security.NoSuchAlgorithmException;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import java.util.UUID;
            import javax.crypto.NoSuchPaddingException;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class SportsFeiqiu extends Spider {
                public static String a = "";
                public static String b = "";
                public static String c = "";
                public static String d = "http://api.j9y5m8k8w7q9h8a.xyz";

                public static HashMap e() {
                    HashMap mapB = v.b("User-Agent", "okhttp/4.2.2");
                    mapB.put("imei", a);
                    mapB.put("device", "1");
                    mapB.put("platform", "fqzb");
                    mapB.put("base", c);
                    return mapB;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    HashMap map2 = new HashMap();
                    if (map != null && map.size() > 0) {
                        map2.putAll(map);
                    }
                    String strBo = com.github.catvod.spider.merge.A.a.bo("{\"sport_id\":\"" + str + "\",\"tab\":\"0\",\"hot\":\"0\"}", "zNuZTzWqOliEgJAL", "zNuZTzWqOliEgJAL");
                    StringBuilder sb = new StringBuilder();
                    sb.append(d);
                    sb.append("/v220/schedule?data=" + URLEncoder.encode(strBo));
                    String strL = com.github.catvod.spider.merge.p036k.b.l(sb.toString(), e());
                    int i = Integer.parseInt(str2);
                    int iCeil = (int) Math.ceil(((double) Integer.MAX_VALUE) / ((double) 999));
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayB = com.github.catvod.spider.merge.A.a.b(strL, "data", "list");
                    for (int i2 = 0; i2 < jSONArrayB.length(); i2++) {
                        JSONArray jSONArray = jSONArrayB.getJSONObject(i2).getJSONArray("list");
                        String string = jSONArrayB.getJSONObject(i2).getString("tab");
                        int iC = 0;
                        while (iC < jSONArray.length()) {
                            JSONObject jSONObject = jSONArray.getJSONObject(iC);
                            String strA = com.github.catvod.spider.merge.A.a.a(jSONObject, "match_id", new StringBuilder(), "|||", "sport_id");
                            String string2 = jSONObject.getString("home_logo");
                            JSONArray jSONArray2 = jSONArrayB;
                            iC = k.c(strA, com.github.catvod.spider.merge.A.a.a(jSONObject, "home_name", new StringBuilder(), " vs ", "away_name"), string2, string.contains("matching") ? jSONObject.getString("alias_name") + jSONObject.getString("home_score") + ":" + jSONObject.getString("away_score") + " 直播中" : jSONObject.getString("alias_name") + jSONObject.getString("match_date") + " 未开赛", arrayList, iC, 1);
                            jSONArray = jSONArray;
                            string = string;
                            jSONArrayB = jSONArray2;
                        }
                    }
                    cVar.z(arrayList);
                    cVar.r(i, iCeil, 999, Integer.MAX_VALUE);
                    return cVar.toString();
                }

                public String detailContent(List<String> list) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    String str = list.get(0).split("\\|\\|\\|")[0];
                    String strBo = com.github.catvod.spider.merge.A.a.bo(com.github.catvod.spider.merge.A.a.g("{\"sport_id\":\"", list.get(0).split("\\|\\|\\|")[1], "\",\"match_id\":\"", str, "\",\"page\":\"0\",\"page_size\":\"18\"}"), "zNuZTzWqOliEgJAL", "zNuZTzWqOliEgJAL");
                    StringBuilder sb = new StringBuilder();
                    sb.append(d);
                    sb.append("/v171/matchs_live?data=" + URLEncoder.encode(strBo));
                    String strAn = com.github.catvod.spider.merge.A.a.an(com.github.catvod.spider.merge.p036k.b.l(sb.toString(), e()), "zNuZTzWqOliEgJAL", "zNuZTzWqOliEgJAL");
                    JSONObject jSONObject = new JSONObject(strAn).getJSONArray("data").getJSONObject(0);
                    com.github.catvod.spider.merge.p028c.e eVarS = com.github.catvod.spider.merge.p028c.e.s(str);
                    eVarS.k(jSONObject.getString("room_title"));
                    JSONArray jSONArray = new JSONObject(strAn).getJSONArray("data");
                    ArrayList arrayList = new ArrayList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        String string = jSONObject2.getString("user_nickname");
                        if (string.isEmpty()) {
                            string = "比赛原声";
                        }
                        StringBuilder sbA = k.a(string, "$");
                        sbA.append(jSONObject2.getString("chatroom_id"));
                        sbA.append("|||");
                        sbA.append(list.get(0));
                        arrayList.add(sbA.toString());
                    }
                    if (arrayList.size() > 0) {
                        linkedHashMap.put("飞球", TextUtils.join("#", arrayList));
                    }
                    if (linkedHashMap.size() > 0) {
                        com.github.catvod.spider.merge.A.a.p(linkedHashMap, "$$$", eVarS, "$$$");
                    }
                    return com.github.catvod.spider.merge.p028c.c.m(eVarS);
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    List listAsList = Arrays.asList("1", "2", "101", "3");
                    List listAsList2 = Arrays.asList("足球", "篮球", "电竞", "其他");
                    for (int i = 0; i < listAsList.size(); i++) {
                        arrayList.add(new com.github.catvod.spider.merge.p028c.a((String) listAsList.get(i), (String) listAsList2.get(i), null));
                    }
                    return com.github.catvod.spider.merge.p028c.c.r(arrayList, new ArrayList(), new JSONObject());
                }

                public void init(Context context) {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "okhttp/4.2.2");
                    d = new JSONArray(com.github.catvod.spider.merge.A.a.an(com.github.catvod.spider.merge.p036k.b.l("https://pullcfg.butueaa.cn/domain/master/raw/18", map), "zNuZTzWqOliEgJAL", "zNuZTzWqOliEgJAL")).getString(0);
                    String string = UUID.randomUUID().toString();
                    a = string;
                    c = com.github.catvod.spider.merge.A.a.bo("{\"api-version\":\"11\",\"im-uid\":\"\",\"invit-code\":\"\",\"version\":\"2.3.6\",\"os-ver\":\"9\",\"imid\":\"\",\"phone-model\":\"22081212C\",\"imtoken\":\"\",\"dun-imei\":\"\",\"imei\":\"" + string + "\",\"device\":\"1\"}", "zNuZTzWqOliEgJAL", "zNuZTzWqOliEgJAL");
                    b = new JSONObject(com.github.catvod.spider.merge.A.a.an(com.github.catvod.spider.merge.p036k.b.l(h.b(new StringBuilder(), d, "/v191/domain"), e()), "zNuZTzWqOliEgJAL", "zNuZTzWqOliEgJAL")).getJSONObject("data").getJSONArray("openim_zb_api_list").getString(0);
                    System.out.println("wexfnw");
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    String str3 = str2.split("\\|\\|\\|")[0];
                    String str4 = str2.split("\\|\\|\\|")[1];
                    String str5 = str2.split("\\|\\|\\|")[2];
                    StringBuilder sbF = com.github.catvod.spider.merge.A.a.f("{\"room_id\":\"", str3, "\",\"sport_id\":\"", str5, "\",\"match_id\":\"");
                    sbF.append(str4);
                    sbF.append("\"}");
                    String strBo = com.github.catvod.spider.merge.A.a.bo(sbF.toString(), "zNuZTzWqOliEgJAL", "zNuZTzWqOliEgJAL");
                    StringBuilder sb = new StringBuilder();
                    sb.append(d);
                    sb.append("/v131/room?data=" + URLEncoder.encode(strBo));
                    com.github.catvod.spider.merge.p036k.b.l(sb.toString(), e());
                    StringBuilder sb2 = new StringBuilder("{\"room_id\":\"");
                    sb2.append(str3);
                    sb2.append("\",\"sport_id\":\"");
                    com.github.catvod.spider.merge.p028c.c cVarH = com.github.catvod.spider.merge.p028c.c.h(new JSONObject(com.github.catvod.spider.merge.A.a.an(com.github.catvod.spider.merge.p036k.b.g(h.b(new StringBuilder(), b, "/v230/play/url"), v.b("data", com.github.catvod.spider.merge.A.a.bo(com.github.catvod.spider.merge.A.a.n(sb2, str5, "\",\"match_id\":\"", str4, "\",\"code_id\":\"gqzm\"}"), "zNuZTzWqOliEgJAL", "zNuZTzWqOliEgJAL")), e()).a(), "zNuZTzWqOliEgJAL", "zNuZTzWqOliEgJAL")).getJSONObject("data").getString("play_url"));
                    HashMap map = new HashMap();
                    map.put("User-Agent", "okhttp/4.2.2");
                    cVarH.m19e((Map) map);
                    return cVarH.toString();
                }
            }
