            package com.github.catvod.spider;

            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.FM.A.l;
            import com.github.catvod.spider.merge.FM.K.h;
            import com.github.catvod.spider.merge.FM.K.m;
            import com.github.catvod.spider.merge.FM.L.P;
            import com.github.catvod.spider.merge.FM.M.C0164g;
            import com.github.catvod.spider.merge.FM.p002b.v;
            import com.github.catvod.spider.merge.FM.p003c.g;
            import com.github.catvod.spider.merge.FM.p003c.j;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.Collections;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            
            /* JADX INFO: loaded from: classes.dex */
            public class FirstAid extends Spider {
                private final String a = "https://m.youlai.cn";

                private Map<String, String> a() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    return map;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    String[] strArrSplit = str.split("\\|");
                    String str3 = strArrSplit[0];
                    int i = Integer.parseInt(strArrSplit[1]);
                    if (map.get("cateId") != null) {
                        str3 = map.get("cateId");
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.a);
                    h hVarG = l.g(com.github.catvod.spider.merge.FM.p013m.c.n(v.a("/%s", new Object[]{str3}, sb), a()));
                    String str4 = hVarG.o0(".block100").d(i).a("src");
                    C0164g c0164gH = hVarG.o0(".jj-title-li").d(i).h(".list-br3");
                    ArrayList arrayList = new ArrayList();
                    for (m mVar : c0164gH) {
                        arrayList.add(new j(this.a + mVar.o0("a").a("href"), mVar.o0("a").i(), str4));
                    }
                    g gVar = new g();
                    gVar.k(1, 1, 0, c0164gH.size());
                    gVar.z(arrayList);
                    return gVar.toString();
                }

                public String detailContent(List<String> list) {
                    h hVarG = l.g(com.github.catvod.spider.merge.FM.p013m.c.n(list.get(0), a()));
                    String strI = hVarG.o0(".video-title.h1-title").i();
                    String strA = hVarG.o0(".video-cover.list-flex-in img").a("src");
                    String strI2 = hVarG.o0("span.doc-name").i();
                    String strI3 = hVarG.o0(".img-text-con").i();
                    String strA2 = hVarG.o0("#video source").a("src");
                    if (strA2.isEmpty()) {
                        strA2 = hVarG.o0("#video").a("src");
                    }
                    StringBuilder sbB = P.b(strI);
                    sbB.append("$");
                    sbB.append(strA2);
                    String string = sbB.toString();
                    j jVar = new j();
                    jVar.g(list.get(0));
                    jVar.i(strA);
                    jVar.h(strI);
                    jVar.c(strI2);
                    jVar.d("中国");
                    jVar.e(strI3);
                    jVar.j("Qile");
                    jVar.k(string);
                    return g.p(jVar);
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    List listAsList = Arrays.asList("jijiu|0", "jijiu|1", "jijiu|2", "jijiu|3", "jijiu|4", "jijiu|5", "jijiu|6", "jijiu|7");
                    List listAsList2 = Arrays.asList("急救技能", "家庭生活", "急危重症", "常见损伤", "动物致伤", "海洋急救", "中毒急救", "意外事故");
                    for (int i = 0; i < listAsList.size(); i++) {
                        arrayList.add(new com.github.catvod.spider.merge.FM.p003c.a((String) listAsList.get(i), (String) listAsList2.get(i)));
                    }
                    return g.s(arrayList, Collections.emptyList());
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    g gVar = new g();
                    gVar.x(str2);
                    gVar.f(a());
                    return gVar.toString();
                }

                public String searchContent(String str, boolean z) {
                    C0164g c0164gO0 = l.g(com.github.catvod.spider.merge.FM.p013m.c.n("https://m.youlai.cn/cse/search?q=" + URLEncoder.encode(str), a())).o0(".search-video-li.list-br2");
                    ArrayList arrayList = new ArrayList();
                    for (m mVar : c0164gO0) {
                        String str2 = this.a + mVar.o0("a").a("href");
                        String strI = mVar.o0("h5.line-clamp1").i();
                        String strA = mVar.o0("dt.logo-bg img").a("src");
                        if (!strA.startsWith("https")) {
                            strA = "https:" + strA;
                        }
                        arrayList.add(new j(str2, strI, strA));
                    }
                    return g.q(arrayList);
                }
            }
