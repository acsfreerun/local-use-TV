            package com.github.catvod.spider;

            import android.content.Context;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.FM.A.l;
            import com.github.catvod.spider.merge.FM.K.h;
            import com.github.catvod.spider.merge.FM.K.m;
            import com.github.catvod.spider.merge.FM.p002b.v;
            import com.github.catvod.spider.merge.FM.p003c.g;
            import com.github.catvod.spider.merge.FM.p003c.j;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.List;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Wwys extends Spider {
                private static String a;

                private HashMap<String, String> a() {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("User-Agent", "Mozilla/5.0 (Linux; Android 17; PKG110 Build/UKQ1.231108.001) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.8127.92 Mobile Safari/537.36");
                    return map;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    ArrayList arrayList = new ArrayList();
                    if (map.get("cateId") != null) {
                        str = map.get("cateId");
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(a);
                    for (m mVar : l.g(com.github.catvod.spider.merge.FM.p013m.c.n(v.a("/vod-list-id-%s-pg-%s-order--by-time-class-0-year-0-letter--area--lang-.html", new Object[]{str, str2}, sb), a())).o0(".resize_list > li")) {
                        com.github.catvod.spider.merge.FM.p014n.b.a(mVar.o0("a").a("href").replaceAll("\\D+", ""), mVar.o0("a[title]").a("title"), mVar.o0("div > img").a("src"), mVar.o0("span.sBottom").i(), arrayList);
                    }
                    return g.q(arrayList);
                }

                public String detailContent(List<String> list) {
                    h hVarG = l.g(com.github.catvod.spider.merge.FM.p013m.c.n(a.concat("/vod-detail-id-").concat(list.get(0)).concat(".html"), a()));
                    String strA = hVarG.o0(".title > a:nth-child(1)").a("title");
                    String strI = hVarG.o0("div.desc_item:nth-child(2) > font:nth-child(2)").i();
                    String strA2 = hVarG.o0(".page-hd > a:nth-child(1) > img:nth-child(1)").a("src");
                    String strI2 = hVarG.o0("div.desc_item:nth-child(3) > a").i();
                    String strI3 = hVarG.o0(".detail-con > p:nth-child(3)").i();
                    String strI4 = hVarG.o0("div.desc_item:nth-child(4) > a").i();
                    Matcher matcher = Pattern.compile("mac_url='([^']*)'").matcher(l.g(com.github.catvod.spider.merge.FM.p013m.c.n(a.concat("/vod-play-id-").concat(list.get(0)).concat("-src-1-num-1.html"), a())).c0());
                    if (!matcher.find()) {
                        return "";
                    }
                    String strGroup = matcher.group(1);
                    j jVar = new j();
                    jVar.g(list.get(0));
                    jVar.i(strA2);
                    jVar.h(strA);
                    jVar.c(strI2);
                    jVar.l(strI);
                    jVar.e(strI3);
                    jVar.f(strI4);
                    jVar.j("在线播放");
                    jVar.k(strGroup);
                    String strP = g.p(jVar);
                    com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(strP);
                    return strP;
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    JSONObject jSONObject = new JSONObject("{\"1\": [{\"key\": \"cateId\", \"name\": \"类型\", \"value\": [{\"n\": \"全部\", \"v\": \"1\"}, {\"n\": \"动作片\", \"v\": \"5\"}, {\"n\": \"喜剧片\", \"v\": \"6\"}, {\"n\": \"爱情片\", \"v\": \"7\"}, {\"n\": \"科幻片\", \"v\": \"8\"}, {\"n\": \"恐怖片\", \"v\": \"9\"}, {\"n\": \"剧情片\", \"v\": \"10\"}, {\"n\": \"战争片\", \"v\": \"11\"}, {\"n\": \"惊悚片\", \"v\": \"16\"}, {\"n\": \"奇幻片\", \"v\": \"17\"}]}], \"2\": [{\"key\": \"cateId\", \"name\": \"类型\", \"value\": [{\"n\": \"全部\", \"v\": \"2\"}, {\"n\": \"国产剧\", \"v\": \"12\"}, {\"n\": \"港台剧\", \"v\": \"13\"}, {\"n\": \"日韩剧\", \"v\": \"14\"}, {\"n\": \"欧美剧\", \"v\": \"15\"}]}]}");
                    h hVarG = l.g(com.github.catvod.spider.merge.FM.p013m.c.n(a, a()));
                    for (m mVar : hVarG.o0("#topnav > ul:nth-child(1) li")) {
                        arrayList2.add(new com.github.catvod.spider.merge.FM.p003c.a(mVar.o0("a").a("href").split("-")[3], mVar.o0("a").i()));
                    }
                    for (m mVar2 : hVarG.o0("section.mod:nth-child(3) > div:nth-child(2) ul.resize_list")) {
                        String strA = mVar2.o0("a div.pic img").a("data-src");
                        com.github.catvod.spider.merge.FM.p014n.b.a(mVar2.o0("a").a("href").replaceAll("\\D+", ""), mVar2.o0("a").a("title"), strA, mVar2.o0("a > div > span > span").i(), arrayList);
                    }
                    return g.u(arrayList2, arrayList, jSONObject);
                }

                public void init(Context context, String str) {
                    if (str.isEmpty()) {
                        return;
                    }
                    a = str;
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    com.github.catvod.spider.merge.p026a.a.V(str2);
                    Matcher matcher = Pattern.compile("src=\"(.*?)'").matcher(com.github.catvod.spider.merge.FM.p013m.c.n(a + "/player/wwgz.js", a()));
                    Matcher matcher2 = Pattern.compile("src\\s*=\\s*'([^']+)'\\s*\\+\\s*videoUrl").matcher(com.github.catvod.spider.merge.FM.p013m.c.n(com.github.catvod.spider.merge.FM.p007g.j.b(matcher.find() ? matcher.group(1) : "", str2), a()));
                    Matcher matcher3 = Pattern.compile("url: '([^']*)'").matcher(com.github.catvod.spider.merge.FM.p013m.c.n(com.github.catvod.spider.merge.FM.p007g.j.b(matcher2.find() ? matcher2.group(1) : "", str2), a()));
                    String strGroup = matcher3.find() ? matcher3.group(1) : "";
                    if (strGroup.isEmpty()) {
                        Matcher matcher4 = Pattern.compile("src=\"(.*?)'").matcher(com.github.catvod.spider.merge.FM.p013m.c.n(a + "/player/lzm3u8.js", a()));
                        Matcher matcher5 = Pattern.compile("\"url\":\\s*\"([^\"]+)\"").matcher(com.github.catvod.spider.merge.FM.p013m.c.n(com.github.catvod.spider.merge.FM.p007g.j.b(matcher4.find() ? matcher4.group(1) : "", str2), a()));
                        strGroup = matcher5.find() ? matcher5.group(1) : "";
                    }
                    g gVar = new g();
                    gVar.x(strGroup);
                    gVar.f(a());
                    return com.github.catvod.spider.merge.p026a.a.addDanmaku(gVar.toString());
                }

                public String searchContent(String str, boolean z) {
                    ArrayList arrayList = new ArrayList();
                    for (m mVar : l.g(com.github.catvod.spider.merge.FM.p013m.c.n(a.concat("/index.php?m=vod-search&wd=").concat(str), a())).o0("#data_list > li")) {
                        String strA = mVar.o0("div:nth-child(1) > a:nth-child(1) > img:nth-child(1)").a("data-src");
                        com.github.catvod.spider.merge.FM.p014n.b.a(mVar.o0("div:nth-child(1) > a:nth-child(1)").a("href").replaceAll("\\D+", ""), mVar.o0("div:nth-child(2) > span:nth-child(1)").i(), strA, mVar.o0("div:nth-child(2) > span:nth-child(3)").i(), arrayList);
                    }
                    return g.q(arrayList);
                }
            }
