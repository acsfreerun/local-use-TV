            package com.github.catvod.spider;

            import android.content.Context;
            import com.github.catvod.spider.merge.G.f;
            import com.github.catvod.spider.merge.G.i;
            import com.github.catvod.spider.merge.H.g;
            import com.github.catvod.spider.merge.p027b.k;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.List;
            import java.util.concurrent.TimeUnit;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import okhttp3.Request;
            import okhttp3.Response;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.4KZhinan, reason: invalid class name */
            /* JADX INFO: loaded from: classes.dex */
            public class C4KZhinan extends Pan {
                private String a;

                public static List<String> extractQuarkLinks(String str) {
                    ArrayList arrayList = new ArrayList();
                    if (str != null && !str.isEmpty()) {
                        Matcher matcher = Pattern.compile("href\\s*=\\s*\"(https?://(?:pan\\.quark\\.cn/s/|drive\\.uc\\.cn/s/|pan\\.baidu\\.com/(?:s/1|share/init)|pan\\.xunlei\\.com/s/)[^\"]*)\"").matcher(str);
                        while (matcher.find()) {
                            arrayList.add(matcher.group(1));
                        }
                    }
                    return arrayList;
                }

                public final String b(String str, String str2) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.a);
                    sb.append("/page/" + str2 + "?post_type=book&s=" + URLEncoder.encode(str));
                    String string = sb.toString();
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    com.github.catvod.spider.merge.I.c cVarN0 = g.d(com.github.catvod.spider.merge.p036k.b.l(string, map)).n0(".posts-item.book-item.d-flex.style-book-v");
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : cVarN0) {
                        k.b(iVar.n0("div.item-header > div > a").a("href"), iVar.n0("div.item-body.flex-fill > h3 > a").c(), iVar.n0("div.item-header > div > a > img").a("data-src"), iVar.n0("div.item-body.flex-fill > div").c(), arrayList);
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    if (map.get("cateId") != null) {
                        str = map.get("cateId");
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.a);
                    sb.append(str + "/page/" + str2);
                    String string = sb.toString();
                    HashMap map2 = new HashMap();
                    map2.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    f fVarD = g.d(com.github.catvod.spider.merge.p036k.b.l(string, map2));
                    int i = Integer.parseInt(str2);
                    int iCeil = (int) Math.ceil(((double) Integer.MAX_VALUE) / ((double) 50));
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0(".posts-item.book-item.d-flex.style-book-v")) {
                        k.b(iVar.n0("div.item-header > div > a").a("href"), iVar.n0("div.item-body.flex-fill > h3 > a").c(), iVar.n0("div.item-header > div > a > img").a("data-src"), iVar.n0("div.item-body.flex-fill > div").c(), arrayList);
                    }
                    cVar.z(arrayList);
                    cVar.r(i, iCeil, 50, Integer.MAX_VALUE);
                    return cVar.toString();
                }

                @Override // com.github.catvod.spider.Pan
                public String detailContent(List<String> list) {
                    int i;
                    String str = list.get(0);
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    f fVarD = g.d(com.github.catvod.spider.merge.p036k.b.l(str, map));
                    com.github.catvod.spider.merge.p028c.e eVarS = com.github.catvod.spider.merge.p028c.e.s(str);
                    eVarS.k(fVarD.n0("div.d-flex.flex-wrap.mb-4 > div.site-name-box.flex-fill.mb-3 > h1").c());
                    eVarS.l(fVarD.n0("div.book-cover.text-center.mr-0.mr-md-3.mt-4.mt-md-0 > img").a("data-src"));
                    String strC = fVarD.n0("div.panel.site-content.card > div > div > p").c();
                    int iIndexOf = strC.indexOf("导演:");
                    if (iIndexOf != -1) {
                        int i2 = iIndexOf + 6;
                        int iIndexOf2 = strC.indexOf("编剧:");
                        if (iIndexOf2 != -1) {
                            eVarS.i(strC.substring(i2, iIndexOf2).trim());
                        }
                    }
                    int iIndexOf3 = strC.indexOf("主演:");
                    if (iIndexOf3 != -1) {
                        int i3 = iIndexOf3 + 6;
                        int iIndexOf4 = strC.indexOf("类型:");
                        if (iIndexOf4 != -1) {
                            eVarS.f(strC.substring(i3, iIndexOf4).trim().replace(" / ", ","));
                        }
                    }
                    int iIndexOf5 = strC.indexOf("制片国家/地区:");
                    if (iIndexOf5 != -1) {
                        int i4 = iIndexOf5 + 9;
                        int iIndexOf6 = strC.indexOf("语言:");
                        if (iIndexOf6 != -1) {
                            eVarS.g(strC.substring(i4, iIndexOf6).trim());
                        }
                    }
                    int iIndexOf7 = strC.indexOf("IMDb: ");
                    eVarS.h((iIndexOf7 == -1 || (i = iIndexOf7 + 16) >= strC.length()) ? strC : strC.substring(i).trim());
                    List<String> listExtractQuarkLinks = extractQuarkLinks(fVarD.n0("div.book-info.flex-fill > div.site-body.text-sm > div.mt-n2 > div.site-go.mt-3").toString());
                    eVarS.m(detailContentVodPlayFrom(listExtractQuarkLinks));
                    eVarS.n(detailContentVodPlayUrl(listExtractQuarkLinks));
                    return com.github.catvod.spider.merge.p026a.a.processVodData(com.github.catvod.spider.merge.p028c.c.m(eVarS));
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    List listAsList = Arrays.asList("/books/zuixin", "/books/top250", "/books/juji", "/books/dianying");
                    List listAsList2 = Arrays.asList("最新", "top250", "剧集", "电影");
                    for (int i = 0; i < listAsList.size(); i++) {
                        arrayList.add(new com.github.catvod.spider.merge.p028c.a((String) listAsList.get(i), (String) listAsList2.get(i), null));
                    }
                    return com.github.catvod.spider.merge.p028c.c.a("{}", arrayList);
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
                                    this.a = strTrim;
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

                public String searchContent(String str, boolean z) {
                    return b(str, "1");
                }

                public String searchContent(String str, boolean z, String str2) {
                    return b(str, str2);
                }
            }
