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
            public class XingChen extends Spider {
                public static HashMap b() {
                    HashMap mapB = v.b("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    mapB.put("Referer", "https://www.ixcyy.tv/");
                    return mapB;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap map) {
                    String strL = com.github.catvod.spider.merge.p036k.b.l("https://www.ixcyy.tv/vs/" + str + "--------" + str2 + "---.html", b());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0("div.public-list-box")) {
                        String strA = iVar.n0("a.public-list-exp").a("href");
                        if (!TextUtils.isEmpty(strA)) {
                            String strA2 = iVar.n0("a.public-list-exp").a("title");
                            if (TextUtils.isEmpty(strA2)) {
                                strA2 = iVar.n0("a.time-title").c();
                            }
                            if (!TextUtils.isEmpty(strA2)) {
                                String strA3 = iVar.n0("img.gen-movie-img").a("data-src");
                                if (!TextUtils.isEmpty(strA3) && !strA3.startsWith("http")) {
                                    strA3 = "https://www.ixcyy.tv" + strA3;
                                }
                                k.b(strA, strA2, strA3, iVar.n0("span.public-list-prb").c().trim(), arrayList);
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                public String detailContent(List list) {
                    StringBuilder sb;
                    String str = (String) list.get(0);
                    if (!str.startsWith("http")) {
                        str = "https://www.ixcyy.tv" + str;
                    }
                    String str2 = str;
                    String strL = com.github.catvod.spider.merge.p036k.b.l(str, b());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    com.github.catvod.spider.merge.p028c.e eVarS = com.github.catvod.spider.merge.p028c.e.s(str2);
                    f fVarD = g.d(strL);
                    eVarS.k(fVarD.n0("h3.slide-info-title").c().trim());
                    eVarS.l(fVarD.n0("div.detail-pic img").a("data-src"));
                    eVarS.o(fVarD.n0("span.slide-info-remarks").get(0).t0().trim());
                    com.github.catvod.spider.merge.I.c cVarN0 = fVarD.n0("span.slide-info-remarks");
                    if (cVarN0.size() >= 3) {
                        eVarS.q(cVarN0.get(1).t0().trim());
                        eVarS.g(cVarN0.get(2).t0().trim());
                    }
                    eVarS.h(fVarD.n0("div#height_limit").c().trim());
                    StringBuilder sb2 = new StringBuilder();
                    StringBuilder sb3 = new StringBuilder();
                    StringBuilder sb4 = new StringBuilder();
                    for (i iVar : fVarD.n0("div.slide-info")) {
                        String strTrim = iVar.n0("strong").c().trim();
                        if (strTrim.startsWith("导演")) {
                            sb = sb2;
                        } else if (strTrim.startsWith("演员")) {
                            sb = sb3;
                        } else if (strTrim.startsWith("主演")) {
                            sb = sb3;
                        } else if (strTrim.startsWith("类型")) {
                            sb = sb4;
                        }
                        Iterator<i> it = iVar.n0("a").iterator();
                        while (it.hasNext()) {
                            sb.append(it.next().t0());
                            sb.append(",");
                        }
                    }
                    int length = sb2.length();
                    if (length > 0) {
                        sb2.setLength(length - 1);
                        eVarS.i(sb2.toString());
                    }
                    int length2 = sb3.length();
                    if (length2 > 0) {
                        sb3.setLength(length2 - 1);
                        eVarS.f(sb3.toString());
                    }
                    int length3 = sb4.length();
                    if (length3 > 0) {
                        sb4.setLength(length3 - 1);
                        eVarS.e(sb4.toString());
                    }
                    StringBuilder sb5 = new StringBuilder();
                    StringBuilder sb6 = new StringBuilder();
                    Iterator<i> it2 = fVarD.n0("div.anthology-tab a").iterator();
                    int i = 0;
                    while (it2.hasNext()) {
                        String strTrim2 = it2.next().t0().trim().replaceAll("\\d+$", "").trim();
                        if (strTrim2.length() != 0) {
                            com.github.catvod.spider.merge.I.c cVarN1 = fVarD.n0("ul.anthology-list-play");
                            if (i >= cVarN1.size()) {
                                break;
                            }
                            i iVar2 = cVarN1.get(i);
                            if (!TextUtils.isEmpty(sb5.toString())) {
                                sb5.append("$$$");
                                sb6.append("$$$");
                            }
                            sb5.append(strTrim2);
                            int i2 = 0;
                            for (i iVar3 : iVar2.n0("li a.this-link")) {
                                if (i2 > 0) {
                                    sb6.append("#");
                                }
                                i2++;
                                String strTrim3 = iVar3.t0().trim();
                                String strD = iVar3.d("href");
                                sb6.append(strTrim3);
                                sb6.append("$");
                                sb6.append(strD);
                            }
                            i++;
                        }
                    }
                    String string = sb5.toString();
                    if (!TextUtils.isEmpty(string)) {
                        eVarS.m(string);
                        eVarS.n(sb6.toString());
                    }
                    String strM = com.github.catvod.spider.merge.p028c.c.m(eVarS);
                    com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(strM);
                    return strM;
                }

                public String homeContent(boolean z) throws JSONException {
                    JSONArray jSONArray = new JSONArray();
                    List listAsList = Arrays.asList("1", "2", "3", "4", "5");
                    List listAsList2 = Arrays.asList("电影", "电视剧", "综艺", "动漫", "短剧");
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

                public String homeVideoContent() {
                    String strL = com.github.catvod.spider.merge.p036k.b.l("https://www.ixcyy.tv", b());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0("div.slide-time-list div.slide-time-bj")) {
                        String strD = iVar.n0("a").get(0).d("href");
                        if (!TextUtils.isEmpty(strD)) {
                            String strTrim = iVar.n0("h3.slide-info-title").c().trim();
                            if (!TextUtils.isEmpty(strTrim)) {
                                String str = "";
                                String strA = iVar.n0("div.slide-time-img3").a("style");
                                if (!TextUtils.isEmpty(strA)) {
                                    Matcher matcher = Pattern.compile("url\\(['\"]?([^'\")]+)['\"]?\\)").matcher(strA);
                                    if (matcher.find()) {
                                        String strGroup = matcher.group(1);
                                        if (!TextUtils.isEmpty(strGroup)) {
                                            str = strGroup;
                                        }
                                    }
                                }
                                com.github.catvod.spider.merge.I.c cVarN0 = iVar.n0("span.slide-info-remarks");
                                k.b(strD, strTrim, str, cVarN0.size() > 1 ? cVarN0.get(1).t0().trim() : "", arrayList);
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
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
                        str3 = "https://www.ixcyy.tv" + str3;
                    }
                    String strL = com.github.catvod.spider.merge.p036k.b.l(str3, b());
                    if (TextUtils.isEmpty(strL)) {
                        return "";
                    }
                    Matcher matcher = Pattern.compile("\"url\"\\s*:\\s*\"([^\"]+\\.m3u8[^\"]*)\"").matcher(strL.replace("\\/", "/"));
                    if (!matcher.find()) {
                        return "";
                    }
                    String strGroup = matcher.group(1);
                    if (TextUtils.isEmpty(strGroup)) {
                        return "";
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("parse", 0);
                        jSONObject.put("url", strGroup);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    return com.github.catvod.spider.merge.p026a.a.addDanmaku(jSONObject.toString());
                }

                public String searchContent(String str, boolean z) {
                    if (TextUtils.isEmpty(str)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    String strL = com.github.catvod.spider.merge.p036k.b.l("https://www.ixcyy.tv/s" + URLEncoder.encode(str, "UTF-8") + ".html", b());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0("div.public-list-box")) {
                        String strA = iVar.n0("a.public-list-exp").a("href");
                        if (!TextUtils.isEmpty(strA)) {
                            String strTrim = iVar.n0("div.thumb-txt").c().trim();
                            if (TextUtils.isEmpty(strTrim)) {
                                strTrim = iVar.n0("a.public-list-exp").a("title");
                            }
                            if (!TextUtils.isEmpty(strTrim)) {
                                String strA2 = iVar.n0("img.gen-movie-img").a("data-src");
                                if (!TextUtils.isEmpty(strA2) && !strA2.startsWith("http")) {
                                    strA2 = "https://www.ixcyy.tv" + strA2;
                                }
                                k.b(strA, strTrim, strA2, iVar.n0("span.public-list-prb").c().trim(), arrayList);
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }
            }
