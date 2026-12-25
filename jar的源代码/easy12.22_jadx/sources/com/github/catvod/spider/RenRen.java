            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.spider.merge.G.f;
            import com.github.catvod.spider.merge.G.i;
            import com.github.catvod.spider.merge.H.g;
            import com.github.catvod.spider.merge.p027b.k;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.HashSet;
            import java.util.List;
            import java.util.concurrent.TimeUnit;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import okhttp3.Request;
            import okhttp3.Response;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class RenRen extends Pan {
                private String a;

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    int iIndexOf;
                    String str3 = this.a + "/" + str + str2 + ".html";
                    HashMap map2 = new HashMap();
                    map2.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    String strL = com.github.catvod.spider.merge.p036k.b.l(str3, map2);
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0("#movielist li.pure-g.shadow")) {
                        String strA = iVar.n0("a").a("href");
                        com.github.catvod.spider.merge.I.c cVarN0 = iVar.n0("img");
                        String strA2 = cVarN0.a("data-original");
                        if (TextUtils.isEmpty(strA2)) {
                            strA2 = cVarN0.a("src");
                        }
                        String strA3 = iVar.n0("h2 > a").a("title");
                        if (!TextUtils.isEmpty(strA3)) {
                            int iIndexOf2 = strA3.indexOf("《");
                            if (iIndexOf2 != -1 && (iIndexOf = strA3.indexOf("》", iIndexOf2)) != -1) {
                                strA3 = strA3.substring(iIndexOf2 + 1, iIndexOf);
                            }
                            if (!TextUtils.isEmpty(strA3)) {
                                k.b(strA, strA3, strA2, "", arrayList);
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                @Override // com.github.catvod.spider.Pan
                public String detailContent(List list) throws JSONException {
                    String str = (String) list.get(0);
                    String str2 = this.a + str;
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    String strL = com.github.catvod.spider.merge.p036k.b.l(str2, map);
                    if (TextUtils.isEmpty(strL)) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("msg", "获取详情页失败");
                        return jSONObject.toString();
                    }
                    com.github.catvod.spider.merge.p028c.e eVarS = com.github.catvod.spider.merge.p028c.e.s(str);
                    f fVarD = g.d(strL);
                    Matcher matcher = Pattern.compile("《(.*?)》").matcher(fVarD.n0("div.movie-des.shadow > h1").c());
                    eVarS.k(matcher.find() ? matcher.group(1) : "");
                    eVarS.l(fVarD.n0("div.movie-txt img").a("src"));
                    com.github.catvod.spider.merge.I.c cVarN0 = fVarD.n0("div.movie-txt");
                    String string = cVarN0.toString();
                    String strC = cVarN0.c();
                    int iIndexOf = strC.indexOf("导演:");
                    if (iIndexOf != -1) {
                        int i = iIndexOf + 6;
                        int iIndexOf2 = strC.indexOf("编剧:");
                        if (iIndexOf2 != -1) {
                            eVarS.i(strC.substring(i, iIndexOf2).trim());
                        }
                    }
                    int iIndexOf3 = strC.indexOf("主演:");
                    if (iIndexOf3 != -1) {
                        int i2 = iIndexOf3 + 6;
                        int iIndexOf4 = strC.indexOf("类型:");
                        if (iIndexOf4 != -1) {
                            eVarS.f(strC.substring(i2, iIndexOf4).trim().replace(" / ", ","));
                        }
                    }
                    int iIndexOf5 = strC.indexOf("制片国家/地区:");
                    if (iIndexOf5 != -1) {
                        int i3 = iIndexOf5 + 9;
                        int iIndexOf6 = strC.indexOf("语言:");
                        if (iIndexOf6 != -1) {
                            eVarS.g(strC.substring(i3, iIndexOf6).trim().replace(" / ", ","));
                        }
                    }
                    int iIndexOf7 = strC.indexOf("剧情简介：");
                    if (iIndexOf7 != -1) {
                        int i4 = iIndexOf7 + 10;
                        int iIndexOf8 = strC.indexOf("资源：");
                        if (iIndexOf8 != -1) {
                            eVarS.h(strC.substring(i4, iIndexOf8).replaceAll("<[^>]+>", "").replace("&nbsp;", " ").trim());
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    int iIndexOf9 = string.indexOf("href=\"");
                    while (iIndexOf9 != -1) {
                        iIndexOf9 += 6;
                        int iIndexOf10 = string.indexOf("\"", iIndexOf9);
                        if (iIndexOf10 != -1) {
                            String strSubstring = string.substring(iIndexOf9, iIndexOf10);
                            if (strSubstring.contains("pan.baidu.com") || strSubstring.contains("pan.quark.cn") || strSubstring.contains("pan.xunlei.com") || strSubstring.contains("www.aliyundrive.com") || strSubstring.contains("cloud.189.cn")) {
                                int iIndexOf11 = strSubstring.indexOf("#");
                                if (iIndexOf11 != -1) {
                                    strSubstring = strSubstring.substring(0, iIndexOf11);
                                }
                                arrayList.add(strSubstring.replace("&amp;", "&").replace("?entry=nmmecc", ""));
                            }
                            iIndexOf9 = string.indexOf("href=\"", iIndexOf10 + 1);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(new HashSet(arrayList));
                    PanOrder.sort(arrayList2);
                    if (arrayList2.size() > 0) {
                        eVarS.m(detailContentVodPlayFrom(arrayList2));
                        eVarS.n(detailContentVodPlayUrl(arrayList2));
                    }
                    return com.github.catvod.spider.merge.p026a.a.processVodData(com.github.catvod.spider.merge.p028c.c.m(eVarS));
                }

                public String homeContent(boolean z) throws JSONException {
                    JSONArray jSONArray = new JSONArray();
                    List listAsList = Arrays.asList("movie/list_2_", "dianshiju/list_6_", "zongyi/list_10_", "dongman/list_13_");
                    List listAsList2 = Arrays.asList("电影", "电视剧", "老电影", "动漫");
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
                    int iIndexOf;
                    int iIndexOf2;
                    if (TextUtils.isEmpty(str)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    String str2 = this.a + "/plus/search.php?q=" + URLEncoder.encode(str);
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    String strL = com.github.catvod.spider.merge.p036k.b.l(str2, map);
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0("#movielist li.pure-g.shadow")) {
                        String strA = iVar.n0("a").a("href");
                        com.github.catvod.spider.merge.I.c cVarN0 = iVar.n0("img");
                        String strA2 = cVarN0.a("data-original");
                        if (TextUtils.isEmpty(strA2)) {
                            strA2 = cVarN0.a("src");
                        }
                        String strA3 = iVar.n0("h2 > a").a("title");
                        String strReplace = (TextUtils.isEmpty(strA3) || (iIndexOf = strA3.indexOf("《")) == -1 || (iIndexOf2 = strA3.indexOf("》", iIndexOf)) == -1) ? "" : strA3.substring(iIndexOf + 1, iIndexOf2).replace("<font color='red'>", "").replace("</font>", "");
                        if (!TextUtils.isEmpty(strReplace)) {
                            k.b(strA, strReplace, strA2, "", arrayList);
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }
            }
