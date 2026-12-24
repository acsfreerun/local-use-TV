            package com.github.catvod.spider;

            import android.text.TextUtils;
            import android.util.Base64;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.h;
            import com.github.catvod.spider.merge.p027b.k;
            import com.github.catvod.spider.merge.p038m.I;
            import java.nio.charset.StandardCharsets;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            import javax.crypto.Cipher;
            import javax.crypto.spec.SecretKeySpec;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class ShortXingya extends Spider {
                public String a = "";

                public static ArrayList c(JSONArray jSONArray, String str) {
                    JSONObject jSONObjectOptJSONObject;
                    ArrayList arrayList = new ArrayList();
                    if (jSONArray == null) {
                        return arrayList;
                    }
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("theater")) != null) {
                            String strValueOf = String.valueOf(jSONObjectOptJSONObject.optInt("id"));
                            String strOptString = jSONObjectOptJSONObject.optString("title");
                            String strOptString2 = jSONObjectOptJSONObject.optString("cover_url");
                            String strOptString3 = jSONObjectOptJSONObject.optString(str);
                            if (TextUtils.isEmpty(strOptString3)) {
                                strOptString3 = jSONObjectOptJSONObject.optString("play_amount_str");
                            }
                            k.b(strValueOf, strOptString, strOptString2, strOptString3, arrayList);
                        }
                    }
                    return arrayList;
                }

                public final Map<String, String> a() throws Exception {
                    if (TextUtils.isEmpty(this.a)) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        JSONObject jSONObjectE = com.github.catvod.spider.merge.A.b.e("device", I.a(String.valueOf(jCurrentTimeMillis)), "package_name", "com.jz.xydj");
                        jSONObjectE.put("install_first_open", true);
                        jSONObjectE.put("first_install_time", jCurrentTimeMillis);
                        jSONObjectE.put("last_update_time", jCurrentTimeMillis);
                        jSONObjectE.put("timestamp", jCurrentTimeMillis);
                        String string = jSONObjectE.toString();
                        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
                        cipher.init(1, new SecretKeySpec("B@ecf920Od8A4df7".getBytes(StandardCharsets.UTF_8), "AES"));
                        String strEncodeToString = Base64.encodeToString(cipher.doFinal(string.getBytes(StandardCharsets.UTF_8)), 2);
                        HashMap mapC = h.c("platform", "1", "user_agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        mapC.put("content-type", "application/json; charset=utf-8");
                        String strOptString = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://u.shytkjgs.com/user/v3/account/login", strEncodeToString, mapC).a()).getJSONObject("data").optString("token");
                        this.a = strOptString;
                        if (TextUtils.isEmpty(strOptString)) {
                            throw new Exception("星芽登录失败");
                        }
                    }
                    HashMap map = new HashMap();
                    map.put("authorization", this.a);
                    map.put("platform", "1");
                    map.put("version_name", "3.8.3.1");
                    return map;
                }

                public final JSONObject b(String str) {
                    return new JSONObject(com.github.catvod.spider.merge.p036k.b.l(com.github.catvod.spider.merge.A.a.d("https://app.whjzjx.cn", str), a()));
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    int iMax = 1;
                    try {
                        iMax = Math.max(1, Integer.parseInt(str2));
                    } catch (Exception unused) {
                    }
                    return com.github.catvod.spider.merge.p028c.c.e().i(iMax, iMax + 1, 90, 9999).w(c(b("/v1/theater/home_page?theater_class_id=" + str + "&page_num=" + iMax + "&page_size=24").optJSONObject("data").optJSONArray("list"), "theme")).toString();
                }

                public String detailContent(List<String> list) throws JSONException {
                    String str;
                    String str2 = list.get(0);
                    JSONObject jSONObject = b("/v2/theater_parent/detail?theater_parent_id=" + str2).getJSONObject("data");
                    String strOptString = jSONObject.optString("introduction");
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("desc_tags");
                    String strOptString2 = (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) ? "" : jSONArrayOptJSONArray.optString(0);
                    String strOptString3 = jSONObject.optString("filing");
                    StringBuilder sb = new StringBuilder();
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("theaters");
                    if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                        if (TextUtils.isEmpty(jSONObject.optString("video_url"))) {
                            str = "无播放源";
                        } else {
                            sb.append("1$");
                            sb.append(jSONObject.optString("video_url"));
                        }
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e(str2, jSONObject.optString("title", str2), jSONObject.optString("cover_url", ""), strOptString3);
                        eVar.h(strOptString);
                        eVar.g(strOptString2);
                        eVar.m(str);
                        eVar.n(sb.toString());
                        return com.github.catvod.spider.merge.p028c.c.m(eVar);
                    }
                    for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i);
                        if (sb.length() > 0) {
                            sb.append("#");
                        }
                        sb.append(jSONObject2.optString("num"));
                        sb.append("$");
                        sb.append(jSONObject2.optString("son_video_url"));
                    }
                    str = "星芽";
                    com.github.catvod.spider.merge.p028c.e eVar2 = new com.github.catvod.spider.merge.p028c.e(str2, jSONObject.optString("title", str2), jSONObject.optString("cover_url", ""), strOptString3);
                    eVar2.h(strOptString);
                    eVar2.g(strOptString2);
                    eVar2.m(str);
                    eVar2.n(sb.toString());
                    return com.github.catvod.spider.merge.p028c.c.m(eVar2);
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new com.github.catvod.spider.merge.p028c.a("1", "剧场"));
                    arrayList.add(new com.github.catvod.spider.merge.p028c.a("3", "新剧"));
                    arrayList.add(new com.github.catvod.spider.merge.p028c.a("2", "热播"));
                    arrayList.add(new com.github.catvod.spider.merge.p028c.a("7", "星选"));
                    arrayList.add(new com.github.catvod.spider.merge.p028c.a("5", "阳光"));
                    return com.github.catvod.spider.merge.p028c.c.p(arrayList, new ArrayList());
                }

                public String homeVideoContent() {
                    return com.github.catvod.spider.merge.p028c.c.n(c(b("/v1/theater/home_page?theater_class_id=1&class2_id=4&page_num=1&page_size=24").optJSONObject("data").optJSONArray("list"), "play_amount_str"));
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    com.github.catvod.spider.merge.p028c.c cVarE;
                    if (TextUtils.isEmpty(str2)) {
                        cVarE = com.github.catvod.spider.merge.p028c.c.e().u("");
                    } else {
                        com.github.catvod.spider.merge.p028c.c cVarU = com.github.catvod.spider.merge.p028c.c.e().u(str2);
                        HashMap map = new HashMap();
                        map.put("User-Agent", "Linux; Android 12; Pixel 3 XL) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/98.0.4758.101 Mobile Safari/537.36");
                        cVarE = cVarU.e((Map<String, String>) map);
                    }
                    return cVarE.k(0).toString();
                }

                public String searchContent(String str, boolean z) throws JSONException {
                    JSONObject jSONObjectOptJSONObject;
                    JSONArray jSONArrayOptJSONArray;
                    if (TextUtils.isEmpty(str)) {
                        return com.github.catvod.spider.merge.A.a.b();
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("text", str.trim());
                    JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://app.whjzjx.cn/v3/search", jSONObject.toString(), a()).a());
                    ArrayList arrayList = new ArrayList();
                    JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("data");
                    if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("theater")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("search_data")) != null) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject3 != null) {
                                String strOptString = jSONObjectOptJSONObject3.optString("id");
                                if (TextUtils.isEmpty(strOptString) || "0".equals(strOptString)) {
                                    long jOptLong = jSONObjectOptJSONObject3.optLong("id", 0L);
                                    if (jOptLong > 0) {
                                        strOptString = String.valueOf(jOptLong);
                                    }
                                }
                                if (!TextUtils.isEmpty(strOptString) && !"0".equals(strOptString)) {
                                    arrayList.add(new com.github.catvod.spider.merge.p028c.e(strOptString, jSONObjectOptJSONObject3.optString("title"), jSONObjectOptJSONObject3.optString("cover_url"), jSONObjectOptJSONObject3.optString("score_str")));
                                }
                            }
                        }
                        return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }
            }
