            package com.github.catvod.spider;

            import android.content.Context;
            import android.os.Build;
            import android.text.TextUtils;
            import android.util.Base64;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.v;
            import java.nio.charset.StandardCharsets;
            import java.security.MessageDigest;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import java.util.Random;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class ShortWeiguan extends Spider {
                public String a = "";
                public String b = "";
                public String c = "";

                public final Map<String, String> a() {
                    return v.b("User-Agent", "okhttp/5.1.0");
                }

                public final List<com.github.catvod.spider.merge.p028c.e> b(JSONArray jSONArray) throws JSONException {
                    ArrayList arrayList = new ArrayList();
                    if (jSONArray == null) {
                        return arrayList;
                    }
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        arrayList.add(new com.github.catvod.spider.merge.p028c.e(jSONObject.optString("oneId"), jSONObject.optString("title"), jSONObject.optString("horzPoster"), jSONObject.optString("episodeCount")));
                    }
                    return arrayList;
                }

                public final String c() {
                    return "?version_code=1600&version_name=1.6.0&device_name=" + this.a + "&device_type=phone&is_first_day=true&is_first_24h=true&app_launch_way=icon&default_homepage=homepage_interaction&device_owning_firm=" + this.b + "&font_scale=default&os_type=1&clientInfo=" + this.c;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException {
                    if (map != null && map.containsKey("cateId")) {
                        str = map.get("cateId");
                    }
                    JSONObject jSONObjectE = com.github.catvod.spider.merge.A.b.e("audience", "全部", "order", "最新");
                    jSONObjectE.put("page", Integer.parseInt(str2));
                    jSONObjectE.put("pageSize", 30);
                    jSONObjectE.put("searchWord", "");
                    jSONObjectE.put("subject", str);
                    List<com.github.catvod.spider.merge.p028c.e> listB = b(new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://api.drama.9ddm.com/drama/home/search" + c(), jSONObjectE.toString(), a()).a()).getJSONArray("data"));
                    int i = Integer.parseInt(str2);
                    return com.github.catvod.spider.merge.p028c.c.e().w(listB).i(i, ((ArrayList) listB).size() < 30 ? i : i + 1, 30, 0).toString();
                }

                public String detailContent(List<String> list) throws JSONException {
                    String str = list.get(0);
                    JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://api.drama.9ddm.com/drama/home/shortVideoDetail" + c() + "&oneId=" + str + "&page=1&pageSize=1000&userId=0&queryAll=true", a()));
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e(str, jSONObject.optString("title"), jSONObject.optString("vertPoster"));
                    eVar.o("短剧");
                    eVar.h(jSONObject.optString("description"));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    JSONArray jSONArray = jSONObject.getJSONArray("data");
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        arrayList.add(jSONObject2.optString("playOrder") + "$" + Base64.encodeToString(jSONObject2.getJSONArray("videoClarityList").toString().getBytes(StandardCharsets.UTF_8), 2));
                    }
                    if (!arrayList.isEmpty()) {
                        linkedHashMap.put("短剧", TextUtils.join("#", arrayList));
                    }
                    if (!linkedHashMap.isEmpty()) {
                        eVar.m(TextUtils.join("$$$", linkedHashMap.keySet()));
                        eVar.n(TextUtils.join("$$$", linkedHashMap.values()));
                    }
                    return com.github.catvod.spider.merge.p028c.c.m(eVar);
                }

                public String homeContent(boolean z) throws JSONException {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://api.drama.9ddm.com/drama/home/shortVideoTags" + c(), a())).getJSONArray("tags");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String string = jSONArray.getString(i);
                        arrayList.add(new com.github.catvod.spider.merge.p028c.a(string, string));
                    }
                    return com.github.catvod.spider.merge.p028c.c.i(arrayList);
                }

                public void init(Context context, String str) {
                    String string;
                    super.init(context, str);
                    this.a = Build.MODEL;
                    this.b = Build.BRAND;
                    Random random = new Random();
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < 10; i++) {
                        sb.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt(62)));
                    }
                    try {
                        byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(sb.toString().getBytes(StandardCharsets.UTF_8));
                        StringBuilder sb2 = new StringBuilder();
                        for (byte b : bArrDigest) {
                            String hexString = Integer.toHexString(b & 255);
                            if (hexString.length() == 1) {
                                sb2.append('0');
                            }
                            sb2.append(hexString);
                        }
                        string = sb2.toString();
                    } catch (Exception unused) {
                        string = sb.toString();
                    }
                    this.c = string;
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) throws JSONException {
                    JSONArray jSONArray = new JSONArray(new String(Base64.decode(str2, 0), StandardCharsets.UTF_8));
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        arrayList.add(jSONObject.optString("name"));
                        arrayList.add(jSONObject.optString("url"));
                    }
                    return com.github.catvod.spider.merge.p028c.c.e().v(arrayList).e(a()).toString();
                }

                public String searchContent(String str, boolean z) throws JSONException {
                    JSONObject jSONObjectE = com.github.catvod.spider.merge.A.b.e("audience", "", "order", "");
                    jSONObjectE.put("page", 1);
                    jSONObjectE.put("pageSize", 30);
                    jSONObjectE.put("searchWord", str == null ? "" : str.trim());
                    jSONObjectE.put("subject", "");
                    JSONArray jSONArrayOptJSONArray = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://api.drama.9ddm.com/drama/home/search" + c(), jSONObjectE.toString(), a()).a()).optJSONArray("data");
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(b(jSONArrayOptJSONArray));
                }
            }
