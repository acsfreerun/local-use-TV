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
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.List;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class DianYingG extends Spider {
                public static HashMap b() {
                    HashMap mapB = v.b("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    mapB.put("Referer", "https://www.dyg123.net/");
                    return mapB;
                }

                private void parseInfo(f fVar, com.github.catvod.spider.merge.p028c.e eVar) {
                    String strTrim = "";
                    String strTrim2 = "";
                    StringBuilder sb = new StringBuilder();
                    String strTrim3 = "";
                    String strTrim4 = "";
                    StringBuilder sb2 = new StringBuilder();
                    boolean z = false;
                    Iterator<i> it = fVar.n0("div.ct-l div").iterator();
                    while (it.hasNext()) {
                        String strT0 = it.next().t0();
                        if (strT0 != null) {
                            String strTrim5 = strT0.trim();
                            if (!strTrim5.isEmpty()) {
                                if (strTrim5.startsWith("◎片\u3000\u3000名:")) {
                                    strTrim = strTrim5.substring(6).replace("\u3000", "").trim();
                                } else if (strTrim5.startsWith("◎导\u3000\u3000演:")) {
                                    strTrim2 = strTrim5.substring(6).replace("\u3000", "").trim();
                                } else if (strTrim5.startsWith("◎主\u3000\u3000演:")) {
                                    String strTrim6 = strTrim5.substring(6).replace("\u3000", "").trim();
                                    if (sb.length() > 0) {
                                        sb.append(" / ");
                                    }
                                    sb.append(strTrim6);
                                    z = false;
                                } else if (strTrim5.startsWith("◎年\u3000\u3000代:")) {
                                    strTrim3 = strTrim5.substring(6).replace("\u3000", "").trim();
                                } else if (strTrim5.startsWith("◎产\u3000\u3000地:")) {
                                    strTrim4 = strTrim5.substring(6).replace("\u3000", "").trim();
                                } else if (strTrim5.startsWith("◎简\u3000\u3000介")) {
                                    z = true;
                                } else if (strTrim5.startsWith("◎")) {
                                    z = false;
                                } else if (z) {
                                    String strReplace = strTrim5.replace("\u3000", "");
                                    if (sb2.length() > 0) {
                                        sb2.append("\n");
                                    }
                                    sb2.append(strReplace);
                                } else if (sb.length() > 0 && !strTrim5.contains("◎") && !strTrim5.contains("【")) {
                                    String strReplace2 = strTrim5.replace("\u3000", "");
                                    sb.append(" / ");
                                    sb.append(strReplace2);
                                }
                            }
                        }
                    }
                    String string = sb.toString();
                    String string2 = sb2.toString();
                    eVar.k(strTrim);
                    eVar.i(strTrim2);
                    eVar.f(string);
                    eVar.q(strTrim3);
                    eVar.g(strTrim4);
                    eVar.h(string2);
                }

                private String parseSearchList(String str) {
                    ArrayList arrayList = new ArrayList();
                    try {
                        for (i iVar : g.d(str).n0("div.index-area ul li")) {
                            com.github.catvod.spider.merge.I.c cVarN0 = iVar.n0("a.link-hover");
                            String strA = cVarN0.a("href");
                            if (!TextUtils.isEmpty(strA)) {
                                String strA2 = cVarN0.a("title");
                                if (TextUtils.isEmpty(strA2)) {
                                    strA2 = iVar.n0("p.name").c();
                                }
                                if (!TextUtils.isEmpty(strA2)) {
                                    String strTrim = strA2.trim();
                                    com.github.catvod.spider.merge.I.c cVarN1 = iVar.n0("a.link-hover img");
                                    String strA3 = cVarN1.a("data-original");
                                    if (TextUtils.isEmpty(strA3)) {
                                        strA3 = cVarN1.a("src");
                                    }
                                    if (!TextUtils.isEmpty(strA3) && !strA3.startsWith("http")) {
                                        strA3 = "https://www.dyg123.net" + strA3;
                                    }
                                    String strC = iVar.n0("p.other i").c();
                                    if (strC == null) {
                                        strC = "";
                                    }
                                    k.b(strA, strTrim, strA3, strC.trim(), arrayList);
                                }
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                public String categoryContent(String str, String str2, boolean z, HashMap map) {
                    int i;
                    ArrayList arrayList = new ArrayList();
                    try {
                        i = Integer.parseInt(str2);
                    } catch (Exception e) {
                        i = 1;
                    }
                    try {
                        StringBuilder sb = new StringBuilder();
                        sb.append("https://www.dyg123.net");
                        if (i <= 1) {
                            sb.append("/");
                            sb.append(str);
                        } else {
                            sb.append("/");
                            sb.append(str);
                            sb.append("/index_");
                            sb.append(i);
                            sb.append(".html");
                        }
                        String strL = com.github.catvod.spider.merge.p036k.b.l(sb.toString(), b());
                        if (TextUtils.isEmpty(strL)) {
                            return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                        }
                        for (i iVar : g.d(strL).n0("div.index-area ul li")) {
                            com.github.catvod.spider.merge.I.c cVarN0 = iVar.n0("a.link-hover");
                            String strA = cVarN0.a("href");
                            if (!TextUtils.isEmpty(strA)) {
                                String strA2 = cVarN0.a("title");
                                if (TextUtils.isEmpty(strA2)) {
                                    strA2 = iVar.n0("p.name").c();
                                }
                                if (!TextUtils.isEmpty(strA2)) {
                                    String strTrim = strA2.trim();
                                    com.github.catvod.spider.merge.I.c cVarN1 = iVar.n0("a.link-hover img");
                                    String strA3 = cVarN1.a("data-original");
                                    if (TextUtils.isEmpty(strA3)) {
                                        strA3 = cVarN1.a("src");
                                    }
                                    if (!TextUtils.isEmpty(strA3) && !strA3.startsWith("http")) {
                                        strA3 = "https://www.dyg123.net" + strA3;
                                    }
                                    String strC = iVar.n0("p.other i").c();
                                    if (strC == null) {
                                        strC = "";
                                    }
                                    k.b(strA, strTrim, strA3, strC.trim(), arrayList);
                                }
                            }
                        }
                        return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }

                public String detailContent(List list) {
                    String str = (String) list.get(0);
                    if (!str.startsWith("http")) {
                        str = "https://www.dyg123.net" + str;
                    }
                    com.github.catvod.spider.merge.p028c.e eVarS = com.github.catvod.spider.merge.p028c.e.s(str);
                    String strL = com.github.catvod.spider.merge.p036k.b.l(str, b());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.m(eVarS);
                    }
                    f fVarD = g.d(strL);
                    parseInfo(fVarD, eVarS);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int i = 0;
                    Iterator<i> it = fVarD.n0("div.ct-l a").iterator();
                    while (it.hasNext()) {
                        String strD = it.next().d("href");
                        if (!TextUtils.isEmpty(strD) && strD.startsWith("magnet:")) {
                            i++;
                            String str2 = "磁力" + i;
                            arrayList.add(str2);
                            arrayList2.add(str2 + "$" + strD);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        eVarS.m("");
                        eVarS.n("");
                    } else {
                        eVarS.m(TextUtils.join("$$$", arrayList));
                        eVarS.n(TextUtils.join("$$$", arrayList2));
                    }
                    String strM = com.github.catvod.spider.merge.p028c.c.m(eVarS);
                    com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(strM);
                    return strM;
                }

                public String homeContent(boolean z) {
                    JSONArray jSONArray = new JSONArray();
                    List listAsList = Arrays.asList("dy", "dsj", "dongman", "duanju", "zyjm");
                    List listAsList2 = Arrays.asList("电影", "电视剧", "动漫", "短剧", "综艺");
                    for (int i = 0; i < listAsList.size(); i++) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("type_id", listAsList.get(i));
                            jSONObject.put("type_name", listAsList2.get(i));
                            jSONArray.put(jSONObject);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.put("class", jSONArray);
                        jSONObject3.put("filters", jSONObject2);
                        return jSONObject3.toString();
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                        return "";
                    }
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
                    try {
                        com.github.catvod.spider.merge.p026a.a.V(str2);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("parse", 0);
                        jSONObject.put("url", str2 == null ? "" : str2);
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(jSONObject.toString());
                    } catch (JSONException e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                public String searchContent(String str, boolean z) {
                    try {
                        HashMap map = new HashMap();
                        map.put("keyboard", str);
                        map.put("submit", "搜 索");
                        map.put("show", "title,zhuyan");
                        map.put("tempid", "1");
                        String strP = com.github.catvod.spider.merge.p036k.b.p("https://www.dyg123.net/e/search/index.php", map, b());
                        if (TextUtils.isEmpty(strP)) {
                            return "";
                        }
                        String strL = com.github.catvod.spider.merge.p036k.b.l("https://www.dyg123.net/e/search/" + strP, b());
                        return TextUtils.isEmpty(strL) ? "" : parseSearchList(strL);
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }
            }
