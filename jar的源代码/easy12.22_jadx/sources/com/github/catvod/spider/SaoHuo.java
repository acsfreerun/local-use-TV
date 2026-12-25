            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.FM.A.l;
            import com.github.catvod.spider.merge.FM.K.h;
            import com.github.catvod.spider.merge.FM.K.m;
            import com.github.catvod.spider.merge.FM.L.P;
            import com.github.catvod.spider.merge.FM.M.C0164g;
            import com.github.catvod.spider.merge.FM.p003c.g;
            import com.github.catvod.spider.merge.FM.p003c.j;
            import java.net.URLDecoder;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.Base64;
            import java.util.HashMap;
            import java.util.LinkedHashMap;
            import java.util.List;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class SaoHuo extends Spider {
                private String a;
                String b = "";

                private HashMap<String, String> a() {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("accept-language", "zh-CN,zh;q=0.9,en-US;q=0.8,en;q=0.7");
                    if (!TextUtils.isEmpty(this.b)) {
                        map.put("Cookie", this.b);
                    }
                    return map;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    h hVarG = l.g(com.github.catvod.spider.merge.FM.p013m.c.n(this.a + String.format("/list/%s-%s.html", str, str2), a()));
                    ArrayList arrayList = new ArrayList();
                    for (m mVar : hVarG.o0(".v_list .v_img")) {
                        com.github.catvod.spider.merge.FM.p014n.b.a(this.a + mVar.o0("a").a("href"), mVar.o0("a").a("title"), mVar.o0("img").a("data-original"), mVar.o0(".v_note").i(), arrayList);
                    }
                    return g.q(arrayList);
                }

                public String detailContent(List<String> list) {
                    h hVarG = l.g(com.github.catvod.spider.merge.FM.p013m.c.n(list.get(0), a()));
                    C0164g c0164gO0 = hVarG.o0("#play_link li");
                    C0164g c0164gO1 = hVarG.o0(".play_from ul.from_list li");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int i = 0;
                    while (true) {
                        int i2 = i;
                        if (i2 >= c0164gO0.size()) {
                            String strI = hVarG.o0("h1.v_title").i();
                            StringBuilder sbB = P.b(URLDecoder.decode(new String(Base64.getDecoder().decode("566A5LuL77ya")), "UTF-8"));
                            sbB.append(hVarG.o0("p.p_txt").i());
                            String string = sbB.toString();
                            String[] strArrSplit = hVarG.o0(".v_info_box p").i().split(" / 导演:| / 主演:");
                            String str = strArrSplit[0];
                            String str2 = strArrSplit[1];
                            String str3 = strArrSplit[2];
                            j jVar = new j();
                            jVar.g(list.get(0));
                            jVar.h(strI);
                            jVar.b(str);
                            jVar.c(str3);
                            jVar.e(string);
                            jVar.f(str2);
                            jVar.j(TextUtils.join("$$$", linkedHashMap.keySet()));
                            jVar.k(TextUtils.join("$$$", linkedHashMap.values()));
                            String strP = g.p(jVar);
                            com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(strP);
                            return strP;
                        }
                        String strV0 = c0164gO1.get(i2).v0();
                        ArrayList arrayList = new ArrayList();
                        C0164g c0164gO2 = c0164gO0.get(i2).o0("a");
                        for (int size = c0164gO2.size() - 1; size >= 0; size--) {
                            String strC = c0164gO2.get(size).c("href");
                            StringBuilder sbB2 = P.b(c0164gO2.get(size).v0());
                            sbB2.append("$");
                            sbB2.append(strC);
                            arrayList.add(sbB2.toString());
                        }
                        if (arrayList.size() > 0) {
                            linkedHashMap.put(strV0, TextUtils.join("#", arrayList));
                        }
                        i = i2 + 1;
                    }
                }

                public String homeContent(boolean z) {
                    HashMap<String, String> mapA = a();
                    mapA.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    ArrayList arrayList = new ArrayList();
                    List listAsList = Arrays.asList("1", "2", "20", "4");
                    List listAsList2 = Arrays.asList("电影", "电视剧", "国产剧", "动漫");
                    for (int i = 0; i < listAsList.size(); i++) {
                        arrayList.add(new com.github.catvod.spider.merge.FM.p003c.a((String) listAsList.get(i), (String) listAsList2.get(i)));
                    }
                    JSONObject jSONObject = new JSONObject("{\"1\": [{\"key\": \"cateId\", \"name\": \"类型\", \"value\": [{\"n\": \"全部\", \"v\": \"1\"}, {\"n\": \"喜剧\", \"v\": \"6\"}, {\"n\": \"爱情\", \"v\": \"7\"}, {\"n\": \"恐怖\", \"v\": \"8\"}, {\"n\": \"动作\", \"v\": \"9\"}, {\"n\": \"科幻\", \"v\": \"10\"}, {\"n\": \"战争\", \"v\": \"11\"}, {\"n\": \"犯罪\", \"v\": \"12\"}, {\"n\": \"动画\", \"v\": \"13\"}, {\"n\": \"奇幻\", \"v\": \"14\"}, {\"n\": \"剧情\", \"v\": \"15\"}, {\"n\": \"冒险\", \"v\": \"16\"}, {\"n\": \"悬疑\", \"v\": \"17\"}, {\"n\": \"惊悚\", \"v\": \"18\"}, {\"n\": \"其他\", \"v\": \"20\"}]}],\"2\": [{\"key\": \"cateId\", \"name\": \"类型\", \"value\": [{\"n\": \"全部\", \"v\": \"2\"}, {\"n\": \"国产剧\", \"v\": \"20\"}, {\"n\": \"TVB\", \"v\": \"21\"}, {\"n\": \"韩剧\", \"v\": \"22\"}, {\"n\": \"美剧\", \"v\": \"23\"}, {\"n\": \"日剧\", \"v\": \"24\"}, {\"n\": \"英剧\", \"v\": \"25\"}, {\"n\": \"台剧\", \"v\": \"26\"}, {\"n\": \"其他\", \"v\": \"27\"}]}],\"3\": [{\"key\": \"cateId\", \"name\": \"类型\", \"value\": [{\"n\": \"全部\", \"v\": \"4\"}, {\"n\": \"搞笑\", \"v\": \"38\"}, {\"n\": \"恋爱\", \"v\": \"39\"}, {\"n\": \"热血\", \"v\": \"40\"}, {\"n\": \"格斗\", \"v\": \"41\"}, {\"n\": \"美少女\", \"v\": \"42\"}, {\"n\": \"魔法\", \"v\": \"43\"}, {\"n\": \"机战\", \"v\": \"44\"}, {\"n\": \"校园\", \"v\": \"45\"}, {\"n\": \"亲子\", \"v\": \"46\"}, {\"n\": \"童话\", \"v\": \"47\"}, {\"n\": \"冒险\", \"v\": \"48\"}, {\"n\": \"真人\", \"v\": \"49\"}, {\"n\": \"LOLI\", \"v\": \"50\"}, {\"n\": \"其他\", \"v\": \"51\"}]}]}");
                    com.github.catvod.spider.merge.FM.p013m.e eVarB = com.github.catvod.spider.merge.FM.p013m.c.b(this.a, mapA);
                    List<String> list = eVarB.c().get("set-cookie");
                    if (!(list == null) && !list.isEmpty()) {
                        this.b = list.get(0);
                    }
                    h hVarG = l.g(eVarB.a());
                    ArrayList arrayList2 = new ArrayList();
                    for (m mVar : hVarG.o0(".v_list .v_img")) {
                        if (arrayList2.size() > 5) {
                            break;
                        }
                        com.github.catvod.spider.merge.FM.p014n.b.a(this.a + mVar.o0("a").a("href"), mVar.o0("a").a("title"), mVar.o0("img").a("data-original"), mVar.o0(".v_note").i(), arrayList2);
                    }
                    return g.u(arrayList, arrayList2, jSONObject);
                }

                public void init(Context context, String str) {
                    HashMap<String, String> mapA = a();
                    mapA.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    super.init(context, str);
                    C0164g c0164gO0 = l.g(com.github.catvod.spider.merge.FM.p013m.c.n("http://shapp.us/", mapA)).o0(".content-top a");
                    String strC = c0164gO0.isEmpty() ? "" : c0164gO0.get(0).c("href");
                    if (!strC.isEmpty()) {
                        str = strC;
                    }
                    this.a = str;
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    com.github.catvod.spider.merge.p026a.a.V(str2);
                    String strA = l.g(com.github.catvod.spider.merge.FM.p013m.c.n(this.a.concat(str2), a())).o0("iframe").a("src");
                    g gVar = new g();
                    gVar.x(strA);
                    gVar.l();
                    gVar.f(a());
                    String string = gVar.toString();
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        String strOptString = jSONObject.optString("url");
                        String strOptString2 = jSONObject.optString("header");
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("url", strOptString);
                        jSONObject2.put("header", strOptString2);
                        jSONObject2.put("parse", 1);
                        jSONObject2.put("jx", 0);
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(jSONObject2.toString());
                    } catch (Exception e) {
                        return string;
                    }
                }

                public String searchContent(String str, boolean z) {
                    h hVarG = l.g(com.github.catvod.spider.merge.FM.p013m.c.n(this.a + "/s----------.html?wd=" + URLEncoder.encode(str), a()));
                    ArrayList arrayList = new ArrayList();
                    for (m mVar : hVarG.o0(".v_list .v_img")) {
                        com.github.catvod.spider.merge.FM.p014n.b.a(this.a + mVar.o0("a").a("href"), mVar.o0("a").a("title"), mVar.o0("img").a("data-original"), mVar.o0(".v_note").i(), arrayList);
                    }
                    return g.q(arrayList);
                }
            }
