            package com.github.catvod.spider;

            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.h;
            import com.github.catvod.spider.merge.p027b.v;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class BeiLeHu extends Spider {
                public static final LinkedHashMap<String, String> a;

                static {
                    LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
                    a = linkedHashMap;
                    linkedHashMap.put("56", "儿歌");
                    linkedHashMap.put("63", "故事");
                    linkedHashMap.put("62", "少儿");
                    linkedHashMap.put("61", "古诗");
                    linkedHashMap.put("64", "认知");
                    linkedHashMap.put("65", "习惯");
                }

                public static JSONArray a(int i, int i2, HashMap map) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("age", 1);
                    jSONObject.put("appver", "6.1.9");
                    jSONObject.put("egvip_status", 0);
                    jSONObject.put("svip_status", 0);
                    jSONObject.put("vps", 60);
                    jSONObject.put("subcateId", i2);
                    jSONObject.put("p", i);
                    JSONObject jSONObjectOptJSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://vd.ubestkid.com/api/v1/bv/video", jSONObject.toString(), map).a()).optJSONObject("result");
                    if (jSONObjectOptJSONObject != null) {
                        return jSONObjectOptJSONObject.optJSONArray("items");
                    }
                    return null;
                }

                public static ArrayList b(JSONArray jSONArray, int i) throws JSONException {
                    StringBuilder sb;
                    String str;
                    String string;
                    ArrayList arrayList = new ArrayList();
                    if (jSONArray == null) {
                        return arrayList;
                    }
                    int length = jSONArray.length();
                    if (i <= 0) {
                        i = jSONArray.length();
                    }
                    int iMin = Math.min(length, i);
                    for (int i2 = 0; i2 < iMin; i2++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i2);
                        String strOptString = jSONObject.optString("url");
                        if (!TextUtils.isEmpty(strOptString)) {
                            String strOptString2 = jSONObject.optString("title", "贝乐虎");
                            String strOptString3 = jSONObject.optString("image");
                            String str2 = strOptString + "@@" + strOptString2 + "@@" + strOptString3;
                            int iOptInt = jSONObject.optInt("endInterval", 0);
                            if (iOptInt <= 0) {
                                string = "";
                            } else {
                                int i3 = iOptInt / 10;
                                int i4 = i3 / 60;
                                int i5 = i3 % 60;
                                if (i5 < 10) {
                                    sb = new StringBuilder();
                                    sb.append(i4);
                                    str = ":0";
                                } else {
                                    sb = new StringBuilder();
                                    sb.append(i4);
                                    str = ":";
                                }
                                sb.append(str);
                                sb.append(i5);
                                string = sb.toString();
                            }
                            if (TextUtils.isEmpty(string)) {
                                string = jSONObject.optString("brand", "");
                            }
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e(str2, strOptString2, strOptString3, string));
                        }
                    }
                    return arrayList;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    int i;
                    try {
                        i = Integer.parseInt(str2);
                    } catch (Exception unused) {
                        i = 1;
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(b(a(i, Integer.parseInt(str), h.c("Content-Type", "application/json", "User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36")), 0));
                }

                public String detailContent(List<String> list) {
                    String[] strArrSplit = list.get(0).split("@@");
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    eVar.j(list.get(0));
                    eVar.k(strArrSplit.length > 1 ? strArrSplit[1] : "贝乐虎");
                    if (strArrSplit.length > 2) {
                        eVar.l(strArrSplit[2]);
                    }
                    eVar.e("少儿");
                    eVar.m("贝乐虎");
                    eVar.n("播放$" + strArrSplit[0]);
                    return com.github.catvod.spider.merge.p028c.c.m(eVar);
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, String> entry : a.entrySet()) {
                        arrayList.add(new com.github.catvod.spider.merge.p028c.a(entry.getKey(), entry.getValue()));
                    }
                    return com.github.catvod.spider.merge.p028c.c.p(arrayList, b(a(1, 1, h.c("Content-Type", "application/json", "appver", "6.1.9")), 20));
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    if (str2.contains("播放")) {
                        str2 = str2.split("播放")[0];
                    }
                    if (str2.contains("$")) {
                        str2 = str2.substring(str2.indexOf(36) + 1);
                    }
                    return com.github.catvod.spider.merge.p028c.c.e().u(str2).e((Map<String, String>) v.b("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36")).toString();
                }

                public String searchContent(String str, boolean z) {
                    return com.github.catvod.spider.merge.A.a.b();
                }
            }
