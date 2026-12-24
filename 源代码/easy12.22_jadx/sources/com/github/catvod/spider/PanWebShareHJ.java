            package com.github.catvod.spider;

            import android.content.Context;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.merge.FM.A.l;
            import com.github.catvod.spider.merge.FM.K.h;
            import com.github.catvod.spider.merge.FM.K.m;
            import com.github.catvod.spider.merge.FM.M.C0164g;
            import com.github.catvod.spider.merge.FM.M.S;
            import com.github.catvod.spider.merge.FM.p003c.g;
            import com.github.catvod.spider.merge.FM.p003c.j;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.List;
            import java.util.Map;
            import java.util.concurrent.TimeUnit;
            import okhttp3.OkHttpClient;
            import okhttp3.Request;
            import okhttp3.Response;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class PanWebShareHJ extends Pan {
                private String f;

                static {
                    new OkHttpClient();
                }

                public static String d(String str) {
                    if (!str.contains("douban")) {
                        return str;
                    }
                    try {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        sb.append("@Headers=");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        jSONObject.put("Referer", "https://www.douban.com/");
                        sb.append(jSONObject.toString());
                        return sb.toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return str;
                    }
                }

                private Map<String, String> g() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Referer", this.f + "/");
                    return map;
                }

                private String h(h hVar, String str) {
                    for (m mVar : hVar.o0(".module-info-item")) {
                        if (mVar.v0().contains(str)) {
                            List<String> listC = mVar.o0("a").c();
                            StringBuilder sb = new StringBuilder();
                            Iterator it = ((ArrayList) listC).iterator();
                            if (it.hasNext()) {
                                while (true) {
                                    sb.append((CharSequence) it.next());
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    sb.append((CharSequence) ",");
                                }
                            }
                            return sb.toString();
                        }
                    }
                    return "";
                }

                private String i(h hVar, String str) {
                    for (m mVar : hVar.o0(".module-info-tag-link a")) {
                        String strC = mVar.c("href");
                        if (strC != null && strC.contains(str)) {
                            return mVar.v0();
                        }
                    }
                    return "";
                }

                private String j(String str) {
                    C0164g c0164gO0 = l.g(com.github.catvod.spider.merge.FM.p013m.c.n(this.f + "/index.php/vod/search/wd/" + URLEncoder.encode(str) + ".html", g())).o0(".module-card-item, .module-item");
                    ArrayList arrayList = new ArrayList();
                    for (m mVar : c0164gO0) {
                        com.github.catvod.spider.merge.FM.p014n.b.a(mVar.o0(".module-card-item-poster").a("href"), mVar.o0(".module-card-item-title a").i(), d(mVar.o0(".module-item-pic img").a("data-original")), mVar.o0(".module-item-note").i(), arrayList);
                    }
                    return g.q(arrayList);
                }

                private String j2(h hVar, String str) {
                    StringBuilder sb = new StringBuilder();
                    int i = 0;
                    for (m mVar : hVar.o0(".module-info-tag-link a")) {
                        String strC = mVar.c("href");
                        if (strC != null && strC.contains(str)) {
                            if (i > 0) {
                                sb.append((CharSequence) ",");
                            }
                            sb.append(mVar.v0());
                            i++;
                        }
                    }
                    return sb.toString();
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    String str3;
                    String str4;
                    String str5;
                    String str6;
                    if (map.get("cateId") != null) {
                        str = map.get("cateId");
                    }
                    String str7 = "";
                    if (map.get("area") != null) {
                        str3 = "/area/" + map.get("area");
                    } else {
                        str3 = "";
                    }
                    if (map.get("by") != null) {
                        str4 = "/by/" + map.get("by");
                    } else {
                        str4 = "";
                    }
                    if (map.get("year") != null) {
                        str5 = "/year/" + map.get("year");
                    } else {
                        str5 = "";
                    }
                    if (map.get("class") != null) {
                        str6 = "/class/" + map.get("class");
                    } else {
                        str6 = "";
                    }
                    if (map.get("lang") != null) {
                        str7 = "/lang/" + map.get("lang");
                    }
                    String str8 = this.f + "/index.php/vod/show/id/" + str + "/page/" + str2 + str6 + str3 + str7 + str5 + str4 + ".html";
                    SpiderDebug.log("categoryContent cateUrl: " + str8);
                    List<j> vodList = parseVodList(l.g(com.github.catvod.spider.merge.FM.p013m.c.n(str8, g())).o0(".module-item"));
                    g gVar = new g();
                    gVar.z(vodList);
                    return gVar.toString();
                }

                @Override // com.github.catvod.spider.Pan
                public String detailContent(List<String> list) {
                    String str;
                    if (list.get(0).startsWith("http")) {
                        str = list.get(0);
                    } else {
                        str = this.f + list.get(0);
                    }
                    h hVarG = l.g(com.github.catvod.spider.merge.FM.p013m.c.n(str, g()));
                    j jVar = new j();
                    List<String> listB = hVarG.o0(".down-card-url").b("href");
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    String strV0 = S.a(".module-info-heading h1", hVarG).v0();
                    int i = 0;
                    while (true) {
                        ArrayList arrayList6 = (ArrayList) listB;
                        if (i >= arrayList6.size()) {
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.addAll(arrayList);
                            arrayList7.addAll(arrayList2);
                            arrayList7.addAll(arrayList3);
                            arrayList7.addAll(arrayList4);
                            arrayList7.addAll(arrayList5);
                            PanOrder.sort(arrayList7);
                            jVar.j(detailContentVodPlayFrom(arrayList7));
                            jVar.k(detailContentVodPlayUrl(arrayList7));
                            String strD = d(S.a(".module-info-poster img", hVarG).c("data-original"));
                            String strI = i(hVarG, "/area/");
                            String strJ2 = j2(hVarG, "/class/");
                            String strI2 = hVarG.o0(".module-info-introduction-content p").i();
                            String strH = h(hVarG, "导演");
                            String strH2 = h(hVarG, "主演");
                            String strH3 = h(hVarG, "上映");
                            String strH4 = h(hVarG, "集数");
                            jVar.g(list.get(0));
                            jVar.i(strD);
                            jVar.n(strH3);
                            jVar.h(strV0);
                            jVar.d(strI);
                            jVar.c(strH2);
                            jVar.l(strH4);
                            jVar.e(strI2);
                            jVar.f(strH);
                            jVar.b(strJ2);
                            return com.github.catvod.spider.merge.p026a.a.processVodData(g.p(jVar));
                        }
                        if (Pan.f5a.matcher((CharSequence) arrayList6.get(i)).find()) {
                            arrayList.add((String) arrayList6.get(i));
                        }
                        if (Pan.b.matcher((CharSequence) arrayList6.get(i)).find()) {
                            arrayList2.add((String) arrayList6.get(i));
                        }
                        if (Pan.c.matcher((CharSequence) arrayList6.get(i)).find()) {
                            arrayList3.add((String) arrayList6.get(i));
                        }
                        if (Pan.d.matcher((CharSequence) arrayList6.get(i)).find()) {
                            arrayList4.add((String) arrayList6.get(i));
                        }
                        if (Pan.e.matcher((CharSequence) arrayList6.get(i)).find()) {
                            arrayList5.add((String) arrayList6.get(i));
                        }
                        if (Pan.f.matcher((CharSequence) arrayList6.get(i)).find()) {
                            arrayList5.add((String) arrayList6.get(i));
                        }
                        if (Pan.g.matcher((CharSequence) arrayList6.get(i)).find()) {
                            arrayList5.add((String) arrayList6.get(i));
                        }
                        if (Pan.h.matcher((CharSequence) arrayList6.get(i)).find()) {
                            arrayList5.add((String) arrayList6.get(i));
                        }
                        i++;
                    }
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    h hVarG = l.g(com.github.catvod.spider.merge.FM.p013m.c.n(this.f, g()));
                    for (m mVar : hVarG.o0("li.navbar-item a.links")) {
                        String strC = mVar.c("href");
                        if (strC != null && strC.contains("/id/")) {
                            if (arrayList.size() >= 7) {
                                break;
                            }
                            String strC2 = mVar.c("title");
                            if (strC2 != null && !strC2.contains("115")) {
                                arrayList.add(new com.github.catvod.spider.merge.FM.p003c.a(strC.substring(strC.indexOf("/id/") + 4, strC.indexOf(".html")), strC2));
                            }
                        }
                    }
                    return g.u(arrayList, parseVodList(hVarG.o0(".module-main .module-poster-item.module-item")), new JSONObject("{\"1\":[{\"key\":\"cateId\",\"name\":\"类型\",\"value\":[{\"n\":\"全部\",\"v\":\"1\"},{\"n\":\"科幻片\",\"v\":\"6\"},{\"n\":\"爱情片\",\"v\":\"7\"},{\"n\":\"战争片\",\"v\":\"8\"},{\"n\":\"恐怖片\",\"v\":\"9\"},{\"n\":\"高码片\",\"v\":\"10\"},{\"n\":\"动画片\",\"v\":\"11\"},{\"n\":\"动作片\",\"v\":\"12\"}]},{\"key\":\"class\",\"name\":\"剧情\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"喜剧\",\"v\":\"喜剧\"},{\"n\":\"爱情\",\"v\":\"爱情\"},{\"n\":\"恐怖\",\"v\":\"恐怖\"},{\"n\":\"动作\",\"v\":\"动作\"},{\"n\":\"科幻\",\"v\":\"科幻\"},{\"n\":\"剧情\",\"v\":\"剧情\"},{\"n\":\"战争\",\"v\":\"战争\"},{\"n\":\"警匪\",\"v\":\"警匪\"},{\"n\":\"犯罪\",\"v\":\"犯罪\"},{\"n\":\"动画\",\"v\":\"动画\"},{\"n\":\"奇幻\",\"v\":\"奇幻\"},{\"n\":\"武侠\",\"v\":\"武侠\"},{\"n\":\"冒险\",\"v\":\"冒险\"},{\"n\":\"枪战\",\"v\":\"枪战\"},{\"n\":\"悬疑\",\"v\":\"悬疑\"},{\"n\":\"惊悚\",\"v\":\"惊悚\"},{\"n\":\"经典\",\"v\":\"经典\"}]},{\"key\":\"area\",\"name\":\"地区\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"大陆\",\"v\":\"大陆\"},{\"n\":\"香港\",\"v\":\"香港\"},{\"n\":\"台湾\",\"v\":\"台湾\"},{\"n\":\"美国\",\"v\":\"美国\"},{\"n\":\"法国\",\"v\":\"法国\"},{\"n\":\"英国\",\"v\":\"英国\"},{\"n\":\"日本\",\"v\":\"日本\"},{\"n\":\"韩国\",\"v\":\"韩国\"},{\"n\":\"德国\",\"v\":\"德国\"},{\"n\":\"泰国\",\"v\":\"泰国\"},{\"n\":\"印度\",\"v\":\"印度\"},{\"n\":\"意大利\",\"v\":\"意大利\"},{\"n\":\"西班牙\",\"v\":\"西班牙\"},{\"n\":\"加拿大\",\"v\":\"加拿大\"},{\"n\":\"其他\",\"v\":\"其他\"}]},{\"key\":\"year\",\"name\":\"年份\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"2027\",\"v\":\"2027\"},{\"n\":\"2026\",\"v\":\"2026\"},{\"n\":\"2025\",\"v\":\"2025\"},{\"n\":\"2024\",\"v\":\"2024\"},{\"n\":\"2023\",\"v\":\"2023\"},{\"n\":\"2022\",\"v\":\"2022\"},{\"n\":\"2021\",\"v\":\"2021\"},{\"n\":\"2020\",\"v\":\"2020\"},{\"n\":\"2019\",\"v\":\"2019\"},{\"n\":\"2018\",\"v\":\"2018\"},{\"n\":\"2017\",\"v\":\"2017\"},{\"n\":\"2016\",\"v\":\"2016\"},{\"n\":\"2015\",\"v\":\"2015\"},{\"n\":\"2014\",\"v\":\"2014\"},{\"n\":\"2013\",\"v\":\"2013\"},{\"n\":\"2012\",\"v\":\"2012\"},{\"n\":\"2011\",\"v\":\"2011\"},{\"n\":\"2010\",\"v\":\"2010\"}]},{\"key\":\"by\",\"name\":\"排序\",\"value\":[{\"n\":\"时间\",\"v\":\"time\"},{\"n\":\"人气\",\"v\":\"hits\"},{\"n\":\"评分\",\"v\":\"score\"}]}],\"2\":[{\"key\":\"cateId\",\"name\":\"类型\",\"value\":[{\"n\":\"全部\",\"v\":\"2\"},{\"n\":\"国产剧\",\"v\":\"13\"},{\"n\":\"日韩剧\",\"v\":\"14\"},{\"n\":\"欧美剧\",\"v\":\"15\"},{\"n\":\"港台剧\",\"v\":\"16\"}]},{\"key\":\"class\",\"name\":\"剧情\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"古装\",\"v\":\"古装\"},{\"n\":\"战争\",\"v\":\"战争\"},{\"n\":\"青春偶像\",\"v\":\"青春偶像\"},{\"n\":\"喜剧\",\"v\":\"喜剧\"},{\"n\":\"家庭\",\"v\":\"家庭\"},{\"n\":\"犯罪\",\"v\":\"犯罪\"},{\"n\":\"动作\",\"v\":\"动作\"},{\"n\":\"奇幻\",\"v\":\"奇幻\"},{\"n\":\"剧情\",\"v\":\"剧情\"},{\"n\":\"历史\",\"v\":\"历史\"},{\"n\":\"经典\",\"v\":\"经典\"},{\"n\":\"乡村\",\"v\":\"乡村\"},{\"n\":\"情景\",\"v\":\"情景\"},{\"n\":\"商战\",\"v\":\"商战\"},{\"n\":\"网剧\",\"v\":\"网剧\"},{\"n\":\"其他\",\"v\":\"其他\"}]},{\"key\":\"area\",\"name\":\"地区\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"大陆\",\"v\":\"大陆\"},{\"n\":\"香港\",\"v\":\"香港\"},{\"n\":\"台湾\",\"v\":\"台湾\"},{\"n\":\"美国\",\"v\":\"美国\"},{\"n\":\"日本\",\"v\":\"日本\"},{\"n\":\"韩国\",\"v\":\"韩国\"},{\"n\":\"泰国\",\"v\":\"泰国\"},{\"n\":\"英国\",\"v\":\"英国\"},{\"n\":\"新加坡\",\"v\":\"新加坡\"},{\"n\":\"其他\",\"v\":\"其他\"}]},{\"key\":\"year\",\"name\":\"年份\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"2027\",\"v\":\"2027\"},{\"n\":\"2026\",\"v\":\"2026\"},{\"n\":\"2025\",\"v\":\"2025\"},{\"n\":\"2024\",\"v\":\"2024\"},{\"n\":\"2023\",\"v\":\"2023\"},{\"n\":\"2022\",\"v\":\"2022\"},{\"n\":\"2021\",\"v\":\"2021\"},{\"n\":\"2020\",\"v\":\"2020\"},{\"n\":\"2019\",\"v\":\"2019\"},{\"n\":\"2018\",\"v\":\"2018\"},{\"n\":\"2017\",\"v\":\"2017\"},{\"n\":\"2016\",\"v\":\"2016\"},{\"n\":\"2015\",\"v\":\"2015\"},{\"n\":\"2014\",\"v\":\"2014\"},{\"n\":\"2013\",\"v\":\"2013\"},{\"n\":\"2012\",\"v\":\"2012\"},{\"n\":\"2011\",\"v\":\"2011\"},{\"n\":\"2010\",\"v\":\"2010\"}]},{\"key\":\"by\",\"name\":\"排序\",\"value\":[{\"n\":\"时间\",\"v\":\"time\"},{\"n\":\"人气\",\"v\":\"hits\"},{\"n\":\"评分\",\"v\":\"score\"}]}],\"3\":[{\"key\":\"cateId\",\"name\":\"类型\",\"value\":[{\"n\":\"全部\",\"v\":\"3\"},{\"n\":\"日韩\",\"v\":\"22\"},{\"n\":\"国产\",\"v\":\"20\"},{\"n\":\"欧美\",\"v\":\"21\"}]},{\"key\":\"year\",\"name\":\"年份\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"2027\",\"v\":\"2027\"},{\"n\":\"2026\",\"v\":\"2026\"},{\"n\":\"2025\",\"v\":\"2025\"},{\"n\":\"2024\",\"v\":\"2024\"},{\"n\":\"2023\",\"v\":\"2023\"},{\"n\":\"2022\",\"v\":\"2022\"},{\"n\":\"2021\",\"v\":\"2021\"},{\"n\":\"2020\",\"v\":\"2020\"},{\"n\":\"2019\",\"v\":\"2019\"},{\"n\":\"2018\",\"v\":\"2018\"},{\"n\":\"2017\",\"v\":\"2017\"},{\"n\":\"2016\",\"v\":\"2016\"},{\"n\":\"2015\",\"v\":\"2015\"},{\"n\":\"2014\",\"v\":\"2014\"},{\"n\":\"2013\",\"v\":\"2013\"},{\"n\":\"2012\",\"v\":\"2012\"},{\"n\":\"2011\",\"v\":\"2011\"},{\"n\":\"2010\",\"v\":\"2010\"},{\"n\":\"2009\",\"v\":\"2009\"},{\"n\":\"2008\",\"v\":\"2008\"},{\"n\":\"2007\",\"v\":\"2007\"},{\"n\":\"2006\",\"v\":\"2006\"},{\"n\":\"2005\",\"v\":\"2005\"},{\"n\":\"2004\",\"v\":\"2004\"}]},{\"key\":\"by\",\"name\":\"排序\",\"value\":[{\"n\":\"时间\",\"v\":\"time\"},{\"n\":\"人气\",\"v\":\"hits\"},{\"n\":\"评分\",\"v\":\"score\"}]}],\"4\":[{\"key\":\"area\",\"name\":\"地区\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"大陆\",\"v\":\"大陆\"},{\"n\":\"日本\",\"v\":\"日本\"},{\"n\":\"欧美\",\"v\":\"欧美\"},{\"n\":\"其他\",\"v\":\"其他\"}]},{\"key\":\"year\",\"name\":\"年份\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"2027\",\"v\":\"2027\"},{\"n\":\"2026\",\"v\":\"2026\"},{\"n\":\"2025\",\"v\":\"2025\"},{\"n\":\"2024\",\"v\":\"2024\"},{\"n\":\"2023\",\"v\":\"2023\"},{\"n\":\"2022\",\"v\":\"2022\"},{\"n\":\"2021\",\"v\":\"2021\"},{\"n\":\"2020\",\"v\":\"2020\"},{\"n\":\"2019\",\"v\":\"2019\"},{\"n\":\"2018\",\"v\":\"2018\"},{\"n\":\"2017\",\"v\":\"2017\"},{\"n\":\"2016\",\"v\":\"2016\"},{\"n\":\"2015\",\"v\":\"2015\"},{\"n\":\"2014\",\"v\":\"2014\"},{\"n\":\"2013\",\"v\":\"2013\"},{\"n\":\"2012\",\"v\":\"2012\"},{\"n\":\"2011\",\"v\":\"2011\"},{\"n\":\"2010\",\"v\":\"2010\"},{\"n\":\"2009\",\"v\":\"2009\"},{\"n\":\"2008\",\"v\":\"2008\"},{\"n\":\"2007\",\"v\":\"2007\"},{\"n\":\"2006\",\"v\":\"2006\"},{\"n\":\"2005\",\"v\":\"2005\"},{\"n\":\"2004\",\"v\":\"2004\"}]},{\"key\":\"by\",\"name\":\"排序\",\"value\":[{\"n\":\"时间\",\"v\":\"time\"},{\"n\":\"人气\",\"v\":\"hits\"},{\"n\":\"评分\",\"v\":\"score\"}]}],\"5\":[{\"key\":\"year\",\"name\":\"年份\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"2027\",\"v\":\"2027\"},{\"n\":\"2026\",\"v\":\"2026\"},{\"n\":\"2025\",\"v\":\"2025\"},{\"n\":\"2024\",\"v\":\"2024\"},{\"n\":\"2023\",\"v\":\"2023\"},{\"n\":\"2022\",\"v\":\"2022\"},{\"n\":\"2021\",\"v\":\"2021\"},{\"n\":\"2020\",\"v\":\"2020\"},{\"n\":\"2019\",\"v\":\"2019\"},{\"n\":\"2018\",\"v\":\"2018\"},{\"n\":\"2017\",\"v\":\"2017\"},{\"n\":\"2016\",\"v\":\"2016\"},{\"n\":\"2015\",\"v\":\"2015\"},{\"n\":\"2014\",\"v\":\"2014\"},{\"n\":\"2013\",\"v\":\"2013\"},{\"n\":\"2012\",\"v\":\"2012\"},{\"n\":\"2011\",\"v\":\"2011\"},{\"n\":\"2010\",\"v\":\"2010\"}]},{\"key\":\"by\",\"name\":\"排序\",\"value\":[{\"n\":\"时间\",\"v\":\"time\"},{\"n\":\"人气\",\"v\":\"hits\"},{\"n\":\"评分\",\"v\":\"score\"}]}],\"26\":[{\"key\":\"cateId\",\"name\":\"类型\",\"value\":[{\"n\":\"全部\",\"v\":\"26\"},{\"n\":\"高分电影\",\"v\":\"29\"},{\"n\":\"高分剧集\",\"v\":\"27\"},{\"n\":\"高分外剧\",\"v\":\"30\"},{\"n\":\"国漫之光\",\"v\":\"28\"}]},{\"key\":\"year\",\"name\":\"年份\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"2027\",\"v\":\"2027\"},{\"n\":\"2026\",\"v\":\"2026\"},{\"n\":\"2025\",\"v\":\"2025\"},{\"n\":\"2024\",\"v\":\"2024\"},{\"n\":\"2023\",\"v\":\"2023\"},{\"n\":\"2022\",\"v\":\"2022\"},{\"n\":\"2021\",\"v\":\"2021\"},{\"n\":\"2020\",\"v\":\"2020\"},{\"n\":\"2019\",\"v\":\"2019\"},{\"n\":\"2018\",\"v\":\"2018\"},{\"n\":\"2017\",\"v\":\"2017\"},{\"n\":\"2016\",\"v\":\"2016\"},{\"n\":\"2015\",\"v\":\"2015\"},{\"n\":\"2014\",\"v\":\"2014\"},{\"n\":\"2013\",\"v\":\"2013\"},{\"n\":\"2012\",\"v\":\"2012\"},{\"n\":\"2011\",\"v\":\"2011\"},{\"n\":\"2010\",\"v\":\"2010\"},{\"n\":\"2009\",\"v\":\"2009\"},{\"n\":\"2008\",\"v\":\"2008\"},{\"n\":\"2007\",\"v\":\"2007\"},{\"n\":\"2006\",\"v\":\"2006\"},{\"n\":\"2005\",\"v\":\"2005\"},{\"n\":\"2004\",\"v\":\"2004\"}]},{\"key\":\"by\",\"name\":\"排序\",\"value\":[{\"n\":\"时间\",\"v\":\"time\"},{\"n\":\"人气\",\"v\":\"hits\"},{\"n\":\"评分\",\"v\":\"score\"}]}]}"));
                }

                @Override // com.github.catvod.spider.Pan
                public void init(Context context, String str) {
                    JSONArray jSONArray;
                    int length;
                    if (str.isEmpty() || (length = (jSONArray = new JSONObject(str).getJSONArray("site")).length()) == 0) {
                        return;
                    }
                    for (int i = 0; i < length; i++) {
                        String strTrim = jSONArray.getString(i).trim();
                        if (!strTrim.isEmpty()) {
                            try {
                                Response responseExecute = com.github.catvod.spider.merge.p036k.b.a().newBuilder().connectTimeout(5L, TimeUnit.SECONDS).readTimeout(5L, TimeUnit.SECONDS).writeTimeout(3L, TimeUnit.SECONDS).build().newCall(new Request.Builder().url(strTrim).head().build()).execute();
                                int iCode = responseExecute.code();
                                if (iCode >= 200 && iCode < 400) {
                                    this.f = strTrim;
                                    responseExecute.close();
                                    return;
                                }
                                responseExecute.close();
                            } catch (Exception unused) {
                                continue;
                            }
                        }
                    }
                }

                public List<j> parseVodList(C0164g c0164g) {
                    ArrayList arrayList = new ArrayList();
                    for (m mVar : c0164g) {
                        String strC = mVar.c("href");
                        String strC2 = mVar.c("title");
                        if (!"臻彩".equals(strC2)) {
                            com.github.catvod.spider.merge.FM.p014n.b.a(strC, strC2, d(mVar.o0(".module-item-pic img").a("data-original")), mVar.o0(".module-item-note").i(), arrayList);
                        }
                    }
                    return arrayList;
                }

                public String searchContent(String str, boolean z) {
                    return j(str);
                }

                public String searchContent(String str, boolean z, String str2) {
                    return j(str);
                }
            }
