            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.G.f;
            import com.github.catvod.spider.merge.G.i;
            import com.github.catvod.spider.merge.H.g;
            import com.github.catvod.spider.merge.p027b.k;
            import com.github.catvod.spider.merge.p027b.v;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.List;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class AnimeXifan extends Spider {
                public static HashMap b() {
                    HashMap mapB = v.b("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    mapB.put("Referer", "https://next.xifanacg.com/");
                    return mapB;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap map) {
                    int iIndexOf;
                    int iLastIndexOf;
                    JSONObject jSONObjectOptJSONObject;
                    String strL = com.github.catvod.spider.merge.p036k.b.l("https://next.xifanacg.com/browse?type=2&format=" + str + "&sort=created_at&page=" + str2, b());
                    if (!TextUtils.isEmpty(strL) && (iIndexOf = strL.indexOf("ItemList")) >= 0 && (iLastIndexOf = strL.lastIndexOf(123, iIndexOf)) >= 0) {
                        int i = iLastIndexOf;
                        int i2 = 0;
                        boolean z2 = false;
                        boolean z3 = false;
                        while (i < strL.length()) {
                            char cCharAt = strL.charAt(i);
                            if (z3) {
                                z3 = false;
                            } else if (cCharAt == '\\') {
                                z3 = true;
                            } else if (cCharAt == '\"') {
                                z2 = !z2;
                            } else if (z2) {
                                continue;
                            } else if (cCharAt != '{') {
                                if (cCharAt == '}' && (i2 = i2 - 1) == 0) {
                                    i++;
                                    break;
                                }
                            } else {
                                i2++;
                            }
                            i++;
                        }
                        try {
                            JSONArray jSONArrayOptJSONArray = new JSONObject(strL.substring(iLastIndexOf, i)).optJSONArray("itemListElement");
                            if (jSONArrayOptJSONArray == null) {
                                return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                            }
                            ArrayList arrayList = new ArrayList();
                            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i3);
                                if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("item")) != null) {
                                    k.b(jSONObjectOptJSONObject.optString("url"), jSONObjectOptJSONObject.optString("name"), jSONObjectOptJSONObject.optString("image"), jSONObjectOptJSONObject.optString("datePublished"), arrayList);
                                }
                            }
                            return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                        } catch (JSONException e) {
                            return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                }

                public String detailContent(List list) {
                    String strL = com.github.catvod.spider.merge.p036k.b.l((String) list.get(0), b());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    String strReplace = strL.replace("\\\"", "\"");
                    f fVarD = g.d(strL);
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    eVar.k(fVarD.n0("h1").c().trim());
                    Iterator<i> it = fVarD.n0("img").iterator();
                    while (it.hasNext()) {
                        String strD = it.next().d("src");
                        if (!TextUtils.isEmpty(strD) && strD.contains("img2.xfmanga.top")) {
                            eVar.l(strD);
                            break;
                        }
                    }
                    eVar.h(fVarD.n0("p.whitespace-pre-line").c().trim());
                    Matcher matcher = Pattern.compile("\\{\"id\":\\d+,\"code\":\"[^\"]*\",\"name\":\"[^\"]*\",\"episodes\":\\[.*?\\]\\}").matcher(strReplace);
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = new StringBuilder();
                    int i = 0;
                    while (matcher.find()) {
                        String strGroup = matcher.group();
                        Matcher matcher2 = Pattern.compile("\"name\":\"([^\"]*)\"").matcher(strGroup);
                        String strGroup2 = matcher2.find() ? matcher2.group(1) : "";
                        Matcher matcher3 = Pattern.compile("\"code\":\"([^\"]*)\"").matcher(strGroup);
                        String strGroup3 = matcher3.find() ? matcher3.group(1) : "";
                        if (i > 0) {
                            sb.append("$$$");
                        }
                        sb.append(strGroup2);
                        Matcher matcher4 = Pattern.compile("\\{\"id\":(\\d+),\"kind\":\"[^\"]*\",\"title\":\"([^\"]*)\",[^}]*?\"episode_number\":(\\d+)").matcher(strGroup);
                        int i2 = 0;
                        while (matcher4.find()) {
                            String strGroup4 = matcher4.group(1);
                            String strGroup5 = matcher4.group(2);
                            String strGroup6 = matcher4.group(3);
                            if (i2 > 0) {
                                sb2.append("#");
                            }
                            sb2.append(strGroup6);
                            sb2.append(" ");
                            if (!TextUtils.isEmpty(strGroup5)) {
                                sb2.append(strGroup5);
                            }
                            sb2.append("$");
                            sb2.append("https://next.xifanacg.com");
                            int iIndexOf = strGroup6.indexOf("/anime/");
                            if (iIndexOf >= 0) {
                                sb2.append(strGroup6.substring(iIndexOf));
                            } else {
                                sb2.append("/anime/");
                                sb2.append(strGroup6);
                            }
                            sb2.append("/play/");
                            sb2.append(strGroup4);
                            sb2.append("?source=");
                            sb2.append(strGroup3);
                            i2++;
                        }
                        i++;
                        sb2.append("$$$");
                    }
                    int length = sb2.length();
                    if (length >= 3) {
                        sb2.setLength(length - 3);
                    }
                    if (!TextUtils.isEmpty(sb.toString())) {
                        eVar.m(sb.toString());
                        eVar.n(sb2.toString());
                    }
                    String strM = com.github.catvod.spider.merge.p028c.c.m(eVar);
                    com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(strM);
                    return strM;
                }

                public String homeContent(boolean z) throws JSONException {
                    JSONArray jSONArray = new JSONArray();
                    String[] strArr = {"tv", "movie", "ova", "web", "other"};
                    String[] strArr2 = {"TV动画", "剧场版", "OVA", "Web动画", "其他"};
                    for (int i = 0; i < 5; i++) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type_id", strArr[i]);
                        jSONObject.put("type_name", strArr2[i]);
                        jSONArray.put(jSONObject);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("class", jSONArray);
                    jSONObject3.put("filters", jSONObject2);
                    return jSONObject3.toString();
                }

                public String homeVideoContent() {
                    int iIndexOf;
                    int iLastIndexOf;
                    JSONObject jSONObjectOptJSONObject;
                    String strReplace = com.github.catvod.spider.merge.p036k.b.l("https://next.xifanacg.com", b()).replace("\\\"", "\"");
                    if (!TextUtils.isEmpty(strReplace) && (iIndexOf = strReplace.indexOf("ItemList")) >= 0 && (iLastIndexOf = strReplace.lastIndexOf(123, iIndexOf)) >= 0) {
                        int i = iLastIndexOf;
                        int i2 = 0;
                        boolean z = false;
                        boolean z2 = false;
                        while (i < strReplace.length()) {
                            char cCharAt = strReplace.charAt(i);
                            if (z2) {
                                z2 = false;
                            } else if (cCharAt == '\\') {
                                z2 = true;
                            } else if (cCharAt == '\"') {
                                z = !z;
                            } else if (z) {
                                continue;
                            } else if (cCharAt != '{') {
                                if (cCharAt == '}' && (i2 = i2 - 1) == 0) {
                                    i++;
                                    break;
                                }
                            } else {
                                i2++;
                            }
                            i++;
                        }
                        try {
                            JSONArray jSONArrayOptJSONArray = new JSONObject(strReplace.substring(iLastIndexOf, i)).optJSONArray("itemListElement");
                            if (jSONArrayOptJSONArray == null) {
                                return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                            }
                            ArrayList arrayList = new ArrayList();
                            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i3);
                                if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("item")) != null) {
                                    k.b(jSONObjectOptJSONObject.optString("url"), jSONObjectOptJSONObject.optString("name"), jSONObjectOptJSONObject.optString("image"), "", arrayList);
                                }
                            }
                            return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                        } catch (JSONException e) {
                            return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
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

                public String playerContent$EasyParse(String str, String str2, List list) throws JSONException {
                    com.github.catvod.spider.merge.p026a.a.V(str2);
                    String strOptString = "";
                    int iIndexOf = str2.indexOf("/play/") + 6;
                    int iIndexOf2 = str2.indexOf(63, iIndexOf);
                    if (iIndexOf2 < 0) {
                        iIndexOf2 = str2.length();
                    }
                    String strTrim = str2.substring(iIndexOf, iIndexOf2).trim();
                    int iIndexOf3 = str2.indexOf("source=") + 7;
                    int iIndexOf4 = str2.indexOf(38, iIndexOf3);
                    if (iIndexOf4 < 0) {
                        iIndexOf4 = str2.length();
                    }
                    String strSubstring = str2.substring(iIndexOf3, iIndexOf4);
                    strSubstring.trim();
                    int i = 4;
                    if (strSubstring.equals("AL")) {
                        i = 1;
                    } else if (strSubstring.equals("CS")) {
                        i = 2;
                    } else if (strSubstring.equals("xfy2")) {
                        i = 5;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("action", "fallback");
                    jSONObject.put("episode_id", Integer.parseInt(strTrim));
                    jSONObject.put("source_id", i);
                    String string = jSONObject.toString();
                    HashMap mapB = b();
                    mapB.put("Content-Type", "application/json");
                    try {
                        strOptString = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://api.xifanacg.com/functions/v1/issue-web-playback", string, mapB).a()).optString("url");
                    } catch (Exception unused) {
                    }
                    if (TextUtils.isEmpty(strOptString)) {
                        return "";
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("parse", 0);
                        jSONObject2.put("url", strOptString);
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(jSONObject2.toString());
                    } catch (Exception unused2) {
                        return "";
                    }
                }

                public String searchContent(String str, boolean z) {
                    int iOptInt;
                    if (TextUtils.isEmpty(str)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("search_term", str);
                        jSONObject.put("page_number", 1);
                        jSONObject.put("items_per_page", 24);
                        jSONObject.put("sort_by", "created_at");
                        jSONObject.put("sort_order", "desc");
                        String string = jSONObject.toString();
                        HashMap mapB = b();
                        mapB.put("Content-Type", "application/json");
                        mapB.put("apikey", "sb_publishable_OBIVAWACIX6lPXrO98_z24_HcsmalkA");
                        String strA = com.github.catvod.spider.merge.p036k.b.f("https://api.xifanacg.com/rest/v1/rpc/search_animes", string, mapB).a();
                        if (TextUtils.isEmpty(strA)) {
                            return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                        }
                        try {
                            JSONArray jSONArray = new JSONArray(strA);
                            ArrayList arrayList = new ArrayList();
                            for (int i = 0; i < jSONArray.length(); i++) {
                                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null && (iOptInt = jSONObjectOptJSONObject.optInt("id")) != 0) {
                                    String strOptString = jSONObjectOptJSONObject.optString("title");
                                    if (!TextUtils.isEmpty(strOptString)) {
                                        k.b("https://next.xifanacg.com/anime/" + iOptInt, strOptString, jSONObjectOptJSONObject.optString("cover_url"), jSONObjectOptJSONObject.optInt("release_year") + " · " + jSONObjectOptJSONObject.optDouble("bangumi_score"), arrayList);
                                    }
                                }
                            }
                            return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                        } catch (JSONException e) {
                            return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                        }
                    } catch (JSONException e2) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                }
            }
