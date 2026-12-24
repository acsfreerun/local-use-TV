            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import android.util.Base64;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.h;
            import com.github.catvod.spider.merge.p027b.k;
            import com.google.gson.Gson;
            import java.nio.charset.StandardCharsets;
            import java.util.AbstractMap;
            import java.util.ArrayList;
            import java.util.Collections;
            import java.util.HashMap;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import java.util.TreeMap;
            import java.util.regex.Pattern;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class ShortQimao extends Spider {
                public static final Pattern a = Pattern.compile("<[^>]+>");

                /* JADX INFO: renamed from: a, reason: collision with other field name */
                public String f8a = "https://api-store.qmplaylet.com";
                public String b = "https://api-read.qmplaylet.com";

                public static JSONObject a(String str, String str2, LinkedHashMap linkedHashMap) {
                    int i;
                    String str3;
                    Gson gson = com.github.catvod.spider.merge.J.e.a;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("static_score", "0.8");
                    linkedHashMap2.put("uuid", "00000000-6f7c-e347-0000-000000000000");
                    linkedHashMap2.put("device-id", "202504012213236fa2ed536aed584e0cc8a6a09fe2f2d4016cdc5bc74f2d5f");
                    linkedHashMap2.put("mac", "");
                    linkedHashMap2.put("sourceuid", "9494817a02a93435");
                    linkedHashMap2.put("refresh-type", "0");
                    linkedHashMap2.put("model", "M2012K10C");
                    linkedHashMap2.put("wlb-imei", "");
                    linkedHashMap2.put("AUTHORIZATION", "6bcc46919d10d06a");
                    linkedHashMap2.put("brand", "Redmi");
                    linkedHashMap2.put("oaid", "");
                    linkedHashMap2.put("oaid-no-cache", "");
                    linkedHashMap2.put("sys-ver", "11");
                    linkedHashMap2.put("trusted-id", "");
                    linkedHashMap2.put("phone-level", "H");
                    linkedHashMap2.put("imei", "");
                    linkedHashMap2.put("wlb-uid", "6bcc46919d10d06a");
                    linkedHashMap2.put("session-id", String.valueOf(System.currentTimeMillis()));
                    String strEncodeToString = Base64.encodeToString(com.github.catvod.spider.merge.J.e.a.toJson(linkedHashMap2).getBytes(StandardCharsets.UTF_8), 2);
                    StringBuilder sb = new StringBuilder(strEncodeToString.length());
                    for (int i2 = 0; i2 < strEncodeToString.length(); i2++) {
                        char cCharAt = strEncodeToString.charAt(i2);
                        if (cCharAt == '+') {
                            cCharAt = 'P';
                        } else if (cCharAt == '/') {
                            cCharAt = 'X';
                        } else {
                            if (cCharAt >= '0' && cCharAt <= '9') {
                                i = cCharAt - '0';
                                str3 = "MUlErYWbdJ";
                            } else if (cCharAt >= 'A' && cCharAt <= 'Z') {
                                i = cCharAt - 'A';
                                str3 = "9saI0oy_HGitgNA8Fk3hfRqC4p";
                            } else if (cCharAt >= 'a' && cCharAt <= 'z') {
                                i = cCharAt - 'a';
                                str3 = "mBOuc6Kx5T-2zSZ1VvjQ7DwnLe";
                            }
                            cCharAt = str3.charAt(i);
                        }
                        sb.append(cCharAt);
                    }
                    String string = sb.toString();
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap);
                    StringBuilder sb2 = new StringBuilder();
                    for (Map.Entry entry : new TreeMap(linkedHashMap3).entrySet()) {
                        String str4 = entry.getValue() == null ? "" : (String) entry.getValue();
                        sb2.append((String) entry.getKey());
                        sb2.append("=");
                        sb2.append(str4);
                    }
                    sb2.append("d3dGiJc651gSQ8w1");
                    linkedHashMap3.put("sign", com.github.catvod.spider.merge.J.e.a(sb2.toString()));
                    HashMap map = new HashMap();
                    map.put("authorization", "");
                    map.put("reg", "");
                    map.put("is-white", "");
                    map.put("user-agent", "webviewversion/0");
                    map.put("net-env", "1");
                    map.put("channel", "va-vivo_lf");
                    map.put("platform", "android");
                    map.put("application-id", "com.duoduo.read");
                    map.put("app-version", "10001");
                    map.put("qm-params", string);
                    map.put("no-permiss", "3");
                    map.put("sign", com.github.catvod.spider.merge.J.e.a(String.format("AUTHORIZATION=app-version=10001application-id=com.duoduo.readchannel=va-vivo_lfis-white=net-env=1platform=androidqm-params=%sreg=", string) + "d3dGiJc651gSQ8w1"));
                    return new JSONObject(com.github.catvod.spider.merge.p036k.b.m(str + str2, linkedHashMap3, map));
                }

                public final List<com.github.catvod.spider.merge.p028c.e> b(JSONArray jSONArray) {
                    ArrayList arrayList = new ArrayList();
                    if (jSONArray == null) {
                        return arrayList;
                    }
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString("playlet_id", jSONObjectOptJSONObject.optString("id"));
                            if (!TextUtils.isEmpty(strOptString)) {
                                String strOptString2 = jSONObjectOptJSONObject.optString("title");
                                String str = "";
                                if (!TextUtils.isEmpty(strOptString2)) {
                                    strOptString2 = a.matcher(strOptString2).replaceAll("");
                                }
                                String[] strArr = {"image_link", "image", "cover", "vertical_cover", "playlet_cover"};
                                for (int i2 = 0; i2 < 5; i2++) {
                                    String strOptString3 = jSONObjectOptJSONObject.optString(strArr[i2]);
                                    if (!TextUtils.isEmpty(strOptString3)) {
                                        str = strOptString3;
                                        break;
                                    }
                                }
                                String strOptString4 = jSONObjectOptJSONObject.optString("total_episode_num");
                                if (TextUtils.isEmpty(strOptString4)) {
                                    strOptString4 = jSONObjectOptJSONObject.optString("total_num");
                                }
                                if (TextUtils.isEmpty(strOptString4)) {
                                    strOptString4 = jSONObjectOptJSONObject.optString("sub_title");
                                }
                                k.b(strOptString, strOptString2, str, strOptString4, arrayList);
                            }
                        }
                    }
                    return arrayList;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    int i;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("tag_id", str);
                    linkedHashMap.put("next_id", TextUtils.isEmpty(str2) ? "1" : str2);
                    linkedHashMap.put("playlet_privacy", "0".equals(str) ? "0" : "1");
                    JSONObject jSONObjectOptJSONObject = a(this.f8a, "/api/v1/playlet/index", linkedHashMap).optJSONObject("data");
                    JSONArray jSONArrayOptJSONArray = null;
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("list")) {
                        jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list");
                    }
                    List<com.github.catvod.spider.merge.p028c.e> listB = b(jSONArrayOptJSONArray);
                    try {
                        i = Integer.parseInt(str2);
                    } catch (Exception unused) {
                        i = 1;
                    }
                    ArrayList arrayList = (ArrayList) listB;
                    return com.github.catvod.spider.merge.p028c.c.h(arrayList, com.github.catvod.spider.merge.p028c.c.e().w(listB), i, arrayList.isEmpty() ? i : i + 1, 20);
                }

                public String detailContent(List<String> list) {
                    String strOptString;
                    String str = list.get(0);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("playlet_id", str);
                    JSONObject jSONObjectOptJSONObject = a(this.b, "/player/api/v1/playlet/info", linkedHashMap).optJSONObject("data");
                    if (jSONObjectOptJSONObject == null) {
                        return com.github.catvod.spider.merge.p028c.c.m(new com.github.catvod.spider.merge.p028c.e(str, str, "", ""));
                    }
                    String strOptString2 = jSONObjectOptJSONObject.optString("title");
                    String[] strArr = {"image_link", "image", "cover"};
                    int i = 0;
                    while (true) {
                        if (i >= 3) {
                            strOptString = "";
                            break;
                        }
                        strOptString = jSONObjectOptJSONObject.optString(strArr[i]);
                        if (!TextUtils.isEmpty(strOptString)) {
                            break;
                        }
                        i++;
                    }
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e(str, strOptString2, strOptString, "");
                    eVar.h(jSONObjectOptJSONObject.optString("intro"));
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("play_list");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                        return com.github.catvod.spider.merge.p028c.c.m(eVar);
                    }
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                        if (jSONObjectOptJSONObject2 != null) {
                            String strOptString3 = jSONObjectOptJSONObject2.optString("sort");
                            if (TextUtils.isEmpty(strOptString3)) {
                                strOptString3 = String.valueOf(i2 + 1);
                            }
                            String strOptString4 = jSONObjectOptJSONObject2.optString("video_url");
                            if (!TextUtils.isEmpty(strOptString4)) {
                                arrayList.add("第" + strOptString3 + "集$" + strOptString4);
                            }
                        }
                    }
                    eVar.m("七猫");
                    eVar.n(TextUtils.join("#", arrayList));
                    return com.github.catvod.spider.merge.p028c.c.m(eVar);
                }

                public String homeContent(boolean z) {
                    JSONArray jSONArrayOptJSONArray;
                    LinkedHashMap linkedHashMapC = com.github.catvod.spider.merge.A.b.c("tag_id", "0", "playlet_privacy", "1");
                    linkedHashMapC.put("operation", "1");
                    JSONObject jSONObjectOptJSONObject = a(this.f8a, "/api/v1/playlet/index", linkedHashMapC).optJSONObject("data");
                    ArrayList arrayList = new ArrayList();
                    if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("tag_items")) != null) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject2 != null) {
                                String strOptString = jSONObjectOptJSONObject2.optString("tag_id");
                                String strOptString2 = jSONObjectOptJSONObject2.optString("tag_name");
                                if (!TextUtils.isEmpty(strOptString)) {
                                    arrayList.add(new com.github.catvod.spider.merge.p028c.a(strOptString, strOptString2));
                                }
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.i(arrayList);
                }

                public void init(Context context, String str) {
                    super.init(context, str);
                    Map.Entry[] entryArr = {new AbstractMap.SimpleEntry("User-Agent", "okhttp/4.10.0")};
                    HashMap map = new HashMap(1);
                    Map.Entry entry = entryArr[0];
                    Object key = entry.getKey();
                    key.getClass();
                    Object value = entry.getValue();
                    value.getClass();
                    if (map.put(key, value) != null) {
                        throw new IllegalArgumentException("duplicate key: " + key);
                    }
                    JSONObject jSONObjectOptJSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://neptune.qmplaylet.com/playlet-domain-android.json", Collections.unmodifiableMap(map))).optJSONObject("data");
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("bc");
                        String strOptString2 = jSONObjectOptJSONObject.optString("ks");
                        if (!TextUtils.isEmpty(strOptString)) {
                            this.f8a = strOptString.replaceAll("/$", "");
                        }
                        if (TextUtils.isEmpty(strOptString2)) {
                            return;
                        }
                        this.b = strOptString2.replaceAll("/$", "");
                    }
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    com.github.catvod.spider.merge.p028c.c cVarE;
                    if (TextUtils.isEmpty(str2)) {
                        cVarE = com.github.catvod.spider.merge.p028c.c.e().u("");
                    } else {
                        cVarE = com.github.catvod.spider.merge.p028c.c.e().u(str2).e((Map<String, String>) h.c("User-Agent", "webviewversion/0", "Referer", "Dalvik/2.1.0 (Linux; U; Android 11; M2012K10C Build/RP1A.200720.011)"));
                    }
                    return cVarE.k(0).toString();
                }

                public String searchContent(String str, boolean z) {
                    if (TextUtils.isEmpty(str)) {
                        return com.github.catvod.spider.merge.A.a.b();
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("extend", "");
                    linkedHashMap.put("page", "1");
                    linkedHashMap.put("wd", str.trim());
                    linkedHashMap.put("read_preference", "0");
                    linkedHashMap.put("0", "6bcc46919d10d06a" + System.currentTimeMillis());
                    JSONObject jSONObjectOptJSONObject = a(this.f8a, "/api/v1/playlet/search", linkedHashMap).optJSONObject("data");
                    JSONArray jSONArrayOptJSONArray = null;
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("list")) {
                        jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list");
                    }
                    List<com.github.catvod.spider.merge.p028c.e> listB = b(jSONArrayOptJSONArray);
                    return com.github.catvod.spider.merge.p028c.c.h((ArrayList) listB, com.github.catvod.spider.merge.p028c.c.e().w(listB), 1, 1 + 1, 20);
                }
            }
