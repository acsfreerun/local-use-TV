            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.G.f;
            import com.github.catvod.spider.merge.G.i;
            import com.github.catvod.spider.merge.H.g;
            import com.github.catvod.spider.merge.p027b.k;
            import com.github.catvod.spider.merge.p027b.v;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.List;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class AnimeBashi extends Spider {
                public static HashMap b() {
                    HashMap mapB = v.b("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    mapB.put("Referer", "https://dm84.top/");
                    return mapB;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap map) {
                    String strL = com.github.catvod.spider.merge.p036k.b.l("https://dm84.top/list-" + str + "-" + str2 + ".html", b());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0("ul.v_list li div.item")) {
                        String strA = iVar.n0("a.title").a("href");
                        if (!TextUtils.isEmpty(strA)) {
                            String strA2 = iVar.n0("a.title").a("title");
                            if (TextUtils.isEmpty(strA2)) {
                                strA2 = iVar.n0("a.title").c();
                            }
                            if (!TextUtils.isEmpty(strA2)) {
                                String strA3 = iVar.n0("a.cover").a("data-bg");
                                if (!TextUtils.isEmpty(strA3) && !strA3.startsWith("http")) {
                                    strA3 = "https://dm84.top" + strA3;
                                }
                                k.b(strA, strA2, strA3, iVar.n0("span.desc").c().trim(), arrayList);
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                public String detailContent(List list) {
                    String str = (String) list.get(0);
                    if (!str.startsWith("http")) {
                        str = "https://dm84.top" + str;
                    }
                    String str2 = str;
                    String strL = com.github.catvod.spider.merge.p036k.b.l(str, b());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    com.github.catvod.spider.merge.p028c.e eVarS = com.github.catvod.spider.merge.p028c.e.s(str2);
                    f fVarD = g.d(strL);
                    eVarS.k(fVarD.n0("h1.v_title a").c().trim());
                    eVarS.l(fVarD.n0("div.cover img").a("src"));
                    eVarS.o(fVarD.n0("p.v_desc span.desc").c().trim());
                    Iterator<i> it = fVarD.n0("div#intro p").iterator();
                    String strTrim = "";
                    String strTrim2 = "";
                    String strTrim3 = "";
                    while (it.hasNext()) {
                        String strTrim4 = it.next().t0().trim();
                        if (strTrim4.startsWith("剧情：")) {
                            strTrim = strTrim4.substring(3).trim();
                        } else if (strTrim4.startsWith("导演：")) {
                            strTrim2 = strTrim4.substring(3).trim();
                        } else if (strTrim4.startsWith("主演：")) {
                            strTrim3 = strTrim4.substring(3).trim();
                        }
                    }
                    eVarS.h(strTrim);
                    eVarS.f(strTrim2);
                    eVarS.i(strTrim3);
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = new StringBuilder();
                    int i = 0;
                    for (i iVar : fVarD.n0("div#play_list ul.play_list")) {
                        if (i > 0) {
                            sb.append("$$$");
                            sb2.append("$$$");
                        }
                        sb.append("线路" + (i + 1));
                        StringBuilder sb3 = new StringBuilder();
                        Object[] array = iVar.n0("li").toArray();
                        int length = array.length + (-1);
                        int i2 = 0;
                        while (length >= 0) {
                            com.github.catvod.spider.merge.I.c cVarN0 = ((i) array[length]).n0("a");
                            String strA = cVarN0.a("href");
                            if (TextUtils.isEmpty(strA)) {
                                length--;
                            } else {
                                String strTrim5 = cVarN0.c().trim();
                                if (i2 > 0) {
                                    sb3.append("#");
                                }
                                i2++;
                                sb3.append(strTrim5);
                                sb3.append("$");
                                sb3.append(strA);
                                length--;
                            }
                        }
                        sb2.append(sb3.toString());
                        i++;
                    }
                    String string = sb.toString();
                    if (!TextUtils.isEmpty(string)) {
                        eVarS.m(string);
                        eVarS.n(sb2.toString());
                    }
                    String strM = com.github.catvod.spider.merge.p028c.c.m(eVarS);
                    com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(strM);
                    return strM;
                }

                public String homeContent(boolean z) throws JSONException {
                    JSONArray jSONArray = new JSONArray();
                    List listAsList = Arrays.asList("1", "2", "3", "4");
                    List listAsList2 = Arrays.asList("国漫", "日漫", "欧美动漫", "动漫电影");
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

                public String playerContent$EasyParse(String str, String str2, List list) {
                    String str3 = str2;
                    com.github.catvod.spider.merge.p026a.a.V(str3);
                    if (!str3.startsWith("http")) {
                        str3 = "https://dm84.top" + str3;
                    }
                    String strL = com.github.catvod.spider.merge.p036k.b.l(str3, b());
                    if (TextUtils.isEmpty(strL)) {
                        return "";
                    }
                    String strA = g.d(strL).n0("div.p_box iframe").a("src");
                    if (TextUtils.isEmpty(strA)) {
                        return "";
                    }
                    String strL2 = com.github.catvod.spider.merge.p036k.b.l(strA, b());
                    if (TextUtils.isEmpty(strL2)) {
                        return "";
                    }
                    Matcher matcher = Pattern.compile("\"url\":\\s*\"([^\"]+)\"").matcher(strL2);
                    String strGroup = matcher.find() ? matcher.group(1) : "";
                    Matcher matcher2 = Pattern.compile("\"t\":\\s*(\\d+)").matcher(strL2);
                    String strGroup2 = matcher2.find() ? matcher2.group(1) : "0";
                    Matcher matcher3 = Pattern.compile("\"key\":\\s*\"([^\"]+)\"").matcher(strL2);
                    String strGroup3 = matcher3.find() ? matcher3.group(1) : "";
                    if (TextUtils.isEmpty(strGroup) || TextUtils.isEmpty(strGroup3)) {
                        return "";
                    }
                    HashMap mapB = b();
                    mapB.put("Content-Type", "application/json");
                    mapB.put("Origin", "https://hhjx.hhplayer.com");
                    String strA2 = com.github.catvod.spider.merge.p036k.b.f("https://hhjx.hhplayer.com/api/parse", "{\"url\":\"" + strGroup + "\",\"t\":" + strGroup2 + ",\"key\":\"" + strGroup3 + "\",\"client_fallback\":false}", mapB).a();
                    if (TextUtils.isEmpty(strA2)) {
                        return "";
                    }
                    String string = "";
                    try {
                        string = new JSONObject(strA2).getString("url");
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    if (TextUtils.isEmpty(string)) {
                        return "";
                    }
                    if (string.startsWith("http://")) {
                        string = "https://" + string.substring(7);
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("parse", 0);
                        jSONObject.put("url", string);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                    return com.github.catvod.spider.merge.p026a.a.addDanmaku(jSONObject.toString());
                }

                public String searchContent(String str, boolean z) {
                    if (TextUtils.isEmpty(str)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    String strL = com.github.catvod.spider.merge.p036k.b.l("https://dm84.top/s----------.html?wd=" + URLEncoder.encode(str), b());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0("ul.v_list li div.item")) {
                        String strA = iVar.n0("a.title").a("href");
                        if (!TextUtils.isEmpty(strA)) {
                            String strA2 = iVar.n0("a.title").a("title");
                            if (TextUtils.isEmpty(strA2)) {
                                strA2 = iVar.n0("a.title").c();
                            }
                            if (!TextUtils.isEmpty(strA2)) {
                                String strA3 = iVar.n0("a.cover").a("data-bg");
                                if (!TextUtils.isEmpty(strA3) && !strA3.startsWith("http")) {
                                    strA3 = "https://dm84.top" + strA3;
                                }
                                k.b(strA, strA2, strA3, iVar.n0("span.desc").c().trim(), arrayList);
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }
            }
