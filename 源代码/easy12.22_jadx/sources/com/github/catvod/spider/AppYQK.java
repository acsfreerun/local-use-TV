            package com.github.catvod.spider;

            import com.github.catvod.crawler.Spider;
            import com.google.gson.Gson;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import java.util.Random;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class AppYQK extends Spider {
                public static final char[] a = new char[62];
                public static final Random b = new Random();
                public final String e = "https://yz1018.o5r52at9v.com".concat("/v2/api/home/header");
                public final String d = "https://yz1018.o5r52at9v.com".concat("/v2/api/channel/topicListView");
                public final String f = "https://yz1018.o5r52at9v.com".concat("/v2/api/vodInfo/index");
                public final String g = "https://yz1018.o5r52at9v.com".concat("/v2/api/vodInfo/epDetail");
                public final String c = "https://yz1018.o5r52at9v.com".concat("/v2/api/vodInfo/playUrl");

                static {
                    int i;
                    int i2;
                    int i3 = 0;
                    while (true) {
                        i = 10;
                        if (i3 >= 10) {
                            break;
                        }
                        a[i3] = (char) (i3 + 48);
                        i3++;
                    }
                    while (true) {
                        if (i >= 36) {
                            break;
                        }
                        a[i] = (char) (i + 55);
                        i++;
                    }
                    for (i2 = 36; i2 < 62; i2++) {
                        a[i2] = (char) (i2 + 61);
                    }
                }

                public static String getSign(LinkedHashMap<String, String> linkedHashMap) {
                    linkedHashMap.put("appKey", "3359de478f8d45638125e446a10ec541");
                    StringBuilder sb = new StringBuilder();
                    for (Map.Entry<String, String> entry : linkedHashMap.entrySet()) {
                        sb.append(entry.getKey());
                        sb.append("=");
                        sb.append(entry.getValue());
                        sb.append("&");
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    linkedHashMap.remove("appKey");
                    linkedHashMap.put("sign", com.github.catvod.spider.merge.J.e.a(sb.toString()));
                    return new Gson().toJson(linkedHashMap);
                }

                public static String getUUID() {
                    int iNextInt;
                    StringBuilder sb = new StringBuilder();
                    for (char c : "xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx".toCharArray()) {
                        Random random = b;
                        if (c != 'x') {
                            if (c != 'y') {
                                sb.append(c);
                            } else {
                                iNextInt = (random.nextInt(16) & 3) | 8;
                            }
                        } else {
                            iNextInt = random.nextInt(16);
                        }
                        sb.append(Integer.toHexString(iNextInt));
                    }
                    String string = sb.toString();
                    String str = String.format("%016x", Long.valueOf(System.currentTimeMillis()));
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a(string);
                    sbA.append("-");
                    sbA.append(str);
                    sbA.toString();
                    return str;
                }

                public static HashMap h() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Origin", "https://yqk1.app");
                    map.put("Referer", "https://yqk1.app/");
                    return map;
                }

                public static String i() {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < 32; i++) {
                        sb.append(a[b.nextInt(62)]);
                    }
                    return sb.toString();
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String strI = i();
                    String uuid = getUUID();
                    linkedHashMap.put("appId", "e6ddefe09e0349739874563459f56c54");
                    linkedHashMap.put("channelId", str);
                    linkedHashMap.put("cus1tom", "aabbcc");
                    linkedHashMap.put("deviceInfo", "Android");
                    linkedHashMap.put("reqDomain", "yqk1.app");
                    linkedHashMap.put("requestId", strI);
                    linkedHashMap.put("udid", uuid);
                    linkedHashMap.put("version", "1.2.7.194");
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = com.github.catvod.spider.merge.p026a.a.g(com.github.catvod.spider.merge.p036k.b.f(this.d, getSign(linkedHashMap), h()).a()).getJSONObject("data").getJSONArray("topicList");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONArray jSONArray2 = jSONArray.getJSONObject(i).getJSONArray("vodList");
                        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                            JSONObject jSONObject = jSONArray2.getJSONObject(i2);
                            String string = jSONObject.getString("vodId");
                            String string2 = jSONObject.getString("vodName");
                            String string3 = jSONObject.getString("coverImg");
                            Object objOpt = jSONObject.opt("remark");
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e(string, string2, string3, objOpt != JSONObject.NULL ? objOpt.toString() : ""));
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.b(Integer.valueOf(Integer.parseInt(str2)), com.github.catvod.spider.merge.A.a.e(str2, 1), -1, Integer.valueOf(arrayList.size()), arrayList);
                }

                public String detailContent(List<String> list) throws JSONException {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String strI = i();
                    String uuid = getUUID();
                    linkedHashMap.put("appId", "e6ddefe09e0349739874563459f56c54");
                    linkedHashMap.put("cus1tom", "aabbcc");
                    linkedHashMap.put("deviceInfo", "Android");
                    linkedHashMap.put("reqDomain", "yqk1.app");
                    linkedHashMap.put("requestId", strI);
                    linkedHashMap.put("udid", uuid);
                    linkedHashMap.put("version", "1.2.7.194");
                    linkedHashMap.put("vodId", list.get(0));
                    JSONObject jSONObject = com.github.catvod.spider.merge.p026a.a.g(com.github.catvod.spider.merge.p036k.b.f(this.f, getSign(linkedHashMap), h()).a()).getJSONObject("data");
                    String string = jSONObject.getString("areaName");
                    String string2 = jSONObject.getString("year");
                    String string3 = jSONObject.getString("vodName");
                    Object objOpt = jSONObject.opt("updateRemark");
                    String string4 = objOpt != JSONObject.NULL ? objOpt.toString() : "";
                    String string5 = jSONObject.getString("coverImg");
                    String str = jSONObject.getString("intro");
                    StringBuilder sb = new StringBuilder();
                    if (jSONObject.has("actorList")) {
                        JSONArray jSONArray = jSONObject.getJSONArray("actorList");
                        for (int i = 0; i < jSONArray.length(); i++) {
                            sb.append(jSONArray.getJSONObject(i).getString("vodWorkerName"));
                            sb.append(" ");
                        }
                    }
                    StringBuilder sb2 = new StringBuilder();
                    StringBuilder sb3 = new StringBuilder();
                    JSONArray jSONArray2 = jSONObject.getJSONArray("playerList");
                    int i2 = 0;
                    while (i2 < jSONArray2.length()) {
                        JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                        JSONArray jSONArray3 = jSONObject2.getJSONArray("epList");
                        String string6 = jSONObject2.getString("playerName");
                        String str2 = str;
                        String string7 = jSONObject2.getString("totalEpCount");
                        sb3.append(string6);
                        sb3.append(String.format("共(%s)集", string7));
                        sb3.append("$$$");
                        StringBuilder sb4 = new StringBuilder();
                        int i3 = 0;
                        while (i3 < jSONArray3.length()) {
                            JSONObject jSONObject3 = jSONArray3.getJSONObject(i3);
                            StringBuilder sb5 = sb3;
                            String string8 = jSONObject3.getString("epId");
                            sb4.append(jSONObject3.getString("epName"));
                            sb4.append("$");
                            sb4.append(string8);
                            sb4.append("#");
                            i3++;
                            sb3 = sb5;
                            sb = sb;
                        }
                        StringBuilder sb6 = sb;
                        StringBuilder sb7 = sb3;
                        int length = jSONArray2.length() - 1;
                        sb2.append((CharSequence) sb4);
                        if (i2 != length) {
                            sb2.append("$$$");
                        }
                        i2++;
                        str = str2;
                        sb3 = sb7;
                        sb = sb6;
                    }
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    eVar.j(list.get(0));
                    eVar.k(string3);
                    eVar.o(string4);
                    eVar.l(string5);
                    eVar.g(string);
                    eVar.q(string2);
                    eVar.f(sb.toString());
                    eVar.h(str);
                    eVar.m(sb3.toString());
                    eVar.n(sb2.toString());
                    String strM = com.github.catvod.spider.merge.p028c.c.m(eVar);
                    com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(strM);
                    return strM;
                }

                public String homeContent(boolean z) throws JSONException {
                    ArrayList arrayList = new ArrayList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String strI = i();
                    String uuid = getUUID();
                    linkedHashMap.put("appId", "e6ddefe09e0349739874563459f56c54");
                    linkedHashMap.put("cus1tom", "aabbcc");
                    linkedHashMap.put("deviceInfo", "Android");
                    linkedHashMap.put("reqDomain", "yqk1.app");
                    linkedHashMap.put("requestId", strI);
                    linkedHashMap.put("udid", uuid);
                    linkedHashMap.put("version", "1.2.7.194");
                    JSONArray jSONArray = com.github.catvod.spider.merge.p026a.a.g(com.github.catvod.spider.merge.p036k.b.f(this.e, getSign(linkedHashMap), h()).a()).getJSONObject("data").getJSONArray("channeList");
                    int i = 0;
                    while (i < jSONArray.length()) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        String string = jSONObject.getString("channelId");
                        String string2 = jSONObject.getString("channelName");
                        if (string2.equals("短剧")) {
                            i++;
                        } else if (string2.equals("体育")) {
                            i++;
                        } else {
                            arrayList.add(new com.github.catvod.spider.merge.p028c.a(string, string2, string));
                            i++;
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.p(arrayList, new ArrayList());
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) throws JSONException {
                    com.github.catvod.spider.merge.p026a.a.V(str2);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String strI = i();
                    String uuid = getUUID();
                    linkedHashMap.put("appId", "e6ddefe09e0349739874563459f56c54");
                    linkedHashMap.put("cus1tom", "aabbcc");
                    linkedHashMap.put("deviceInfo", "Android");
                    linkedHashMap.put("reqDomain", "yqk1.app");
                    linkedHashMap.put("requestId", strI);
                    linkedHashMap.put("udid", uuid);
                    linkedHashMap.put("version", "1.2.7.194");
                    linkedHashMap.put("vodEpId", str2);
                    JSONArray jSONArray = com.github.catvod.spider.merge.p026a.a.g(com.github.catvod.spider.merge.p036k.b.f(this.g, getSign(linkedHashMap), h()).a()).getJSONArray("data");
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        if (jSONObject.getString("canPlay").equals("true")) {
                            String string = jSONObject.getString("vodResolution");
                            StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a(jSONObject.getString("showName"));
                            sbA.append("$");
                            sbA.append(string);
                            arrayList.add(sbA.toString());
                        }
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String[] strArrSplit = ((String) it.next()).split("\\$");
                        String str3 = strArrSplit[0];
                        String str4 = strArrSplit[1];
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        String strI2 = i();
                        String uuid2 = getUUID();
                        linkedHashMap3.put("appId", "e6ddefe09e0349739874563459f56c54");
                        linkedHashMap3.put("cus1tom", "aabbcc");
                        linkedHashMap3.put("deviceInfo", "Android");
                        linkedHashMap3.put("epId", str2);
                        linkedHashMap3.put("reqDomain", "yqk1.app");
                        linkedHashMap3.put("requestId", strI2);
                        linkedHashMap3.put("udid", uuid2);
                        linkedHashMap3.put("version", "1.2.7.194");
                        linkedHashMap3.put("vodResolution", str4);
                        linkedHashMap2.put(str3, com.github.catvod.spider.merge.p026a.a.g(com.github.catvod.spider.merge.p036k.b.f(this.c, getSign(linkedHashMap3), h()).a()).getJSONObject("data").getString("playUrl"));
                    }
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    cVar.m(linkedHashMap2);
                    cVar.m19e((Map) h());
                    return com.github.catvod.spider.merge.p026a.a.addDanmaku(cVar.toString());
                }

                public String searchContent(String str, boolean z) throws JSONException {
                    ArrayList arrayList = new ArrayList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String strI = i();
                    String uuid = getUUID();
                    linkedHashMap.put("appId", "e6ddefe09e0349739874563459f56c54");
                    linkedHashMap.put("cus1tom", "aabbcc");
                    linkedHashMap.put("deviceInfo", "Android");
                    linkedHashMap.put("keyword", str);
                    linkedHashMap.put("nextCount", "15");
                    linkedHashMap.put("reqDomain", "yqk1.app");
                    linkedHashMap.put("requestId", strI);
                    linkedHashMap.put("udid", uuid);
                    linkedHashMap.put("version", "1.2.7.194");
                    JSONArray jSONArray = com.github.catvod.spider.merge.p026a.a.g(com.github.catvod.spider.merge.p036k.b.f("https://yz1018.o5r52at9v.com/v1/api/search/search", getSign(linkedHashMap), h()).a()).getJSONObject("data").getJSONArray("items");
                    int i = 0;
                    while (i < jSONArray.length()) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        if (jSONObject.optString("flags", "").contains("短剧")) {
                            i++;
                        } else {
                            String string = jSONObject.getString("vodId");
                            String string2 = jSONObject.getString("vodName");
                            String string3 = jSONObject.getString("coverImg");
                            Object objOpt = jSONObject.opt("remark");
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e(string, string2, string3, objOpt != JSONObject.NULL ? objOpt.toString() : ""));
                            i++;
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }
            }
