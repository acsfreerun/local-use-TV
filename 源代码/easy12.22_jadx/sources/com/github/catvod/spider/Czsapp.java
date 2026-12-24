            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import android.util.Base64;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.merge.FM.A.l;
            import com.github.catvod.spider.merge.FM.K.h;
            import com.github.catvod.spider.merge.FM.K.m;
            import com.github.catvod.spider.merge.FM.M.C0164g;
            import com.github.catvod.spider.merge.FM.p003c.g;
            import com.github.catvod.spider.merge.FM.p003c.j;
            import com.github.catvod.spider.merge.FM.p016p.f;
            import java.io.BufferedReader;
            import java.io.ByteArrayInputStream;
            import java.io.StringReader;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import okhttp3.Response;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Czsapp extends Spider {
                private static final Pattern a = Pattern.compile("\"([^\"]+)\";var [\\d\\w]+=function dncry.*md5.enc.Utf8.parse\\(\"([\\d\\w]+)\".*md5.enc.Utf8.parse\\(([\\d]+)\\)");
                private static final Pattern b = Pattern.compile("video: \\{url: \"([^\"]+)\"");
                private static final Pattern c = Pattern.compile("subtitle: \\{url:\"([^\"]+\\.vtt)\"");
                private static String d;
                private static String e;

                private Map<String, String> b() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Referer", e);
                    map.put("Accept-Language", "zh-CN,zh;q=0.9,en-US;q=0.8,en;q=0.7,zh-TW;q=0.6");
                    return map;
                }

                private void c(List<j> list, h hVar) {
                    for (m mVar : hVar.o0(".bt_img.mi_ne_kd > ul >li")) {
                        list.add(new j(mVar.o0("a").a("href"), mVar.o0(".dytit > a").i(), mVar.o0("img").a("data-original"), mVar.o0(".jidi span").i()));
                    }
                }

                private void d(List<j> list, h hVar) {
                    for (m mVar : hVar.o0(".bt_img.mi_ne_kd > ul >li")) {
                        String strA = mVar.o0("a").a("href");
                        list.add(new j(d + strA, mVar.o0(".dytit > a").i(), mVar.o0("img").a("src"), mVar.o0(".jidi span").i()));
                    }
                }

                public static Object[] loadSub(Map<String, String> map) {
                    int i;
                    String str = map.get("url");
                    try {
                        com.github.catvod.spider.merge.FM.p016p.a aVar = new com.github.catvod.spider.merge.FM.p016p.a() { // from class: com.github.catvod.spider.Czsapp.1
                            @Override // com.github.catvod.spider.merge.FM.p016p.c
                            protected final void a(Exception exc) {
                            }

                            @Override // com.github.catvod.spider.merge.FM.p016p.c
                            protected final /* bridge */ /* synthetic */ void b(Response response) {
                            }
                        };
                        f.c(f.b(), str, b(), aVar);
                        Response result = aVar.getResult();
                        if (result.code() == 404) {
                            return new Object[]{200, "application/octet-stream", new ByteArrayInputStream("WEBVTT".getBytes())};
                        }
                        byte[] bArrBytes = result.body().bytes();
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrBytes, 0, 16);
                        BufferedReader bufferedReader = new BufferedReader(new StringReader(com.github.catvod.spider.merge.FM.E.a.a(com.github.catvod.spider.merge.FM.p015o.a.c(Arrays.copyOfRange(bArrBytes, 16, bArrBytes.length), bArrCopyOfRange, bArrCopyOfRange, "AES/CBC/PKCS7Padding")).replaceAll("(\\d{2}:\\d{2}:\\d{2}.\\d{3}.+\\d{2}:\\d{2}:\\d{2}.\\d{3}).*", "$1").replaceAll("(\\d{2}:\\d{2}.\\d{3}).*?( --> )(\\d{2}:\\d{2}.\\d{3}).*", "00:$1$200:$3").replaceAll("<.*><.*>(.*)<.*><.*>", "$1").replaceAll("&(.*);", "").replaceAll(".*NOTE.*", "")));
                        ArrayList arrayList = new ArrayList();
                        int i2 = 1;
                        String line = bufferedReader.readLine();
                        while (line != null) {
                            if (line.matches("\\d{2}:\\d{2}:\\d{2}.\\d{3}.+\\d{2}:\\d{2}:\\d{2}.\\d{3}") && ((String) arrayList.get(arrayList.size() - 1)).trim().isEmpty()) {
                                arrayList.add(String.valueOf(i2));
                                i = i2 + 1;
                            } else {
                                i = i2;
                            }
                            arrayList.add(line);
                            line = bufferedReader.readLine();
                            i2 = i;
                        }
                        return new Object[]{200, "application/octet-stream", new ByteArrayInputStream(TextUtils.join("\n", arrayList).getBytes())};
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        SpiderDebug.log(e2);
                        return null;
                    }
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    ArrayList arrayList = new ArrayList();
                    String str3 = d + String.format("/%s/page/%s", str, str2);
                    HashMap map2 = new HashMap();
                    map2.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map2.put("Referer", e);
                    c(arrayList, l.g(com.github.catvod.spider.merge.FM.p013m.c.n(str3, map2)));
                    return g.q(arrayList);
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:14:0x00d0  */
                public String detailContent(List<String> list) {
                    String str;
                    String str2;
                    byte b2;
                    h hVarG = l.g(com.github.catvod.spider.merge.FM.p013m.c.n(list.get(0), b()));
                    C0164g c0164gO0 = hVarG.o0(".paly_list_btn a");
                    ArrayList arrayList = new ArrayList();
                    int i = 0;
                    while (true) {
                        int i2 = i;
                        if (i2 >= c0164gO0.size()) {
                            break;
                        }
                        m mVar = c0164gO0.get(i2);
                        arrayList.add(mVar.o0("a").i() + "$" + mVar.o0("a").a("href"));
                        i = i2 + 1;
                    }
                    String strI = hVarG.o0("div.moviedteail_tt > h1").i();
                    String strA = hVarG.o0("div.dyimg > img").a("src");
                    String strI2 = hVarG.o0("div.yp_context").i();
                    String strI3 = hVarG.o0(".moviedteail_list > li:nth-child(6)  > a").i();
                    String strI4 = hVarG.o0(".moviedteail_list > li:nth-child(8)  > a").i();
                    Iterator<m> it = hVarG.o0("ul.moviedteail_list > li").iterator();
                    String str3 = "";
                    String str4 = "";
                    String str5 = "";
                    String str6 = "";
                    while (it.hasNext()) {
                        String strTrim = it.next().v0().trim();
                        if (strTrim.length() >= 4) {
                            try {
                                String strSubstring = strTrim.substring(0, 2);
                                String strSubstring2 = strTrim.substring(3);
                                switch (strSubstring) {
                                    case "地区":
                                        b2 = 1;
                                        break;
                                    case "年份":
                                        b2 = 2;
                                        break;
                                    case "类型":
                                        b2 = 0;
                                        break;
                                    case "豆瓣":
                                        b2 = 3;
                                        break;
                                    default:
                                        b2 = -1;
                                        break;
                                }
                                if (b2 == 0) {
                                    str6 = strSubstring2;
                                    str = str5;
                                    str2 = str3;
                                } else if (b2 == 1) {
                                    str = str5;
                                    str4 = strSubstring2;
                                    str2 = str3;
                                } else if (b2 == 2) {
                                    str = str5;
                                    str2 = strSubstring2;
                                } else if (b2 != 3) {
                                    str = str5;
                                    str2 = str3;
                                } else {
                                    str = strSubstring2;
                                    str2 = str3;
                                }
                            } catch (Exception e2) {
                                SpiderDebug.log(e2);
                                str = str5;
                                str2 = str3;
                            }
                        } else {
                            str = str5;
                            str2 = str3;
                        }
                        str3 = str2;
                        str5 = str;
                    }
                    j jVar = new j();
                    jVar.g(list.get(0));
                    jVar.i(strA);
                    jVar.h(strI);
                    jVar.n(str3);
                    jVar.d(str4);
                    jVar.c(strI4);
                    jVar.l(str5);
                    jVar.e(strI2);
                    jVar.f(strI3);
                    jVar.j("厂长资源");
                    jVar.k(TextUtils.join("#", arrayList));
                    jVar.b(str6);
                    String strP = g.p(jVar);
                    com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(strP);
                    return strP;
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    new LinkedHashMap();
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    String str = e;
                    map.put("Referer", str);
                    h hVarG = l.g(com.github.catvod.spider.merge.FM.p013m.c.n(str, map));
                    for (m mVar : hVarG.o0(".navlist > li")) {
                        String strA = mVar.o0("a").a("href");
                        String strI = mVar.o0("a").i();
                        if (!strI.equals("首页")) {
                            arrayList2.add(new com.github.catvod.spider.merge.FM.p003c.a(strA, strI));
                        }
                    }
                    c(arrayList, hVarG);
                    return g.s(arrayList2, arrayList);
                }

                public void init(Context context, String str) {
                    try {
                        d = str;
                        e = d + "/";
                    } catch (Exception e2) {
                        d = "";
                        e = "";
                    }
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    String strGroup;
                    String strG;
                    try {
                        com.github.catvod.spider.merge.p026a.a.V(str2);
                        String strN = com.github.catvod.spider.merge.FM.p013m.c.n(str2, b());
                        h hVarG = l.g(strN);
                        Matcher matcher = a.matcher(strN);
                        if (matcher.find()) {
                            String strD = com.github.catvod.spider.merge.FM.p015o.a.d(Base64.decode(matcher.group(1), 0), matcher.group(2).getBytes(), matcher.group(3).getBytes(), "AES/CBC/PKCS7Padding");
                            Matcher matcher2 = b.matcher(strD);
                            strG = matcher2.find() ? matcher2.group(1) : "";
                            Matcher matcher3 = c.matcher(strD);
                            strGroup = matcher3.find() ? matcher3.group(1) : "";
                        } else {
                            strGroup = "";
                            strG = "";
                        }
                        if (TextUtils.isEmpty(strG)) {
                            String strA = hVarG.o0("div.videoplay > iframe").a("src");
                            HashMap map = new HashMap();
                            map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                            map.put("Upgrade-Insecure-Requests", "1");
                            map.put("Sec-Fetch-Dest", "iframe");
                            map.put("Referer", e);
                            map.put("Sec-Fetch-Site", "cross-site");
                            new JSONObject(map);
                            Matcher matcher4 = Pattern.compile("var result_v2 = (\\{.*?\\});", 32).matcher(com.github.catvod.spider.merge.FM.p013m.c.n(strA, map));
                            strG = com.github.catvod.spider.merge.FM.p015o.a.g(new StringBuilder(new JSONObject(matcher4.find() ? matcher4.group(1) : "").getString("data")).reverse().toString());
                        }
                        JSONObject jSONObject = new JSONObject(b());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("parse", "0");
                        jSONObject2.put("playUrl", "");
                        jSONObject2.put("url", strG);
                        jSONObject2.put("header", jSONObject.toString());
                        if (!TextUtils.isEmpty(strGroup)) {
                            jSONObject2.put("subf", "/vtt/utf-8");
                            jSONObject2.put("subt", Proxy.getUrl() + "?do=czspp&url=" + URLEncoder.encode(strGroup));
                        }
                        return jSONObject2.toString();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        SpiderDebug.log(e2);
                        g gVarE = g.e();
                        gVarE.x(str2);
                        gVarE.l();
                        gVarE.f(b());
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(gVarE.o());
                    }
                }

                public String searchContent(String str, boolean z) {
                    String str2 = (d + "/nimasile?q=") + str;
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Referer", d);
                    h hVarG = l.g(com.github.catvod.spider.merge.FM.p013m.c.n(str2, map));
                    ArrayList arrayList = new ArrayList();
                    d(arrayList, hVarG);
                    return g.q(arrayList);
                }
            }
