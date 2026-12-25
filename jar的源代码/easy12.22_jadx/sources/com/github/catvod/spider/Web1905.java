            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.G.i;
            import com.github.catvod.spider.merge.p027b.C0295x;
            import com.github.catvod.spider.merge.p027b.h;
            import com.github.catvod.spider.merge.p027b.k;
            import com.github.catvod.spider.merge.p027b.u;
            import com.github.catvod.spider.merge.p038m.I;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.List;
            import java.util.UUID;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Web1905 extends Spider {
                private static final Pattern a = Pattern.compile("play/(.*?).sh");

                private String a(String str) {
                    HashMap mapC = h.c("User-Agent", "Mozilla/5.0 (Linux; Android 17; PKG110 Build/UKQ1.231108.001) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.8127.92 Mobile Safari/537.36", "Referer", "https://www.1905.com/");
                    mapC.put("Accept", "application/json, text/plain, */*");
                    return com.github.catvod.spider.merge.p036k.b.l(str, mapC);
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    JSONArray jSONArrayOptJSONArray = new JSONObject(a("https://www.1905.com/m/api/loadpage/vodlist/?o=3&catid=" + str + "&order=3&page=" + str2)).optJSONArray("list");
                    ArrayList arrayList = new ArrayList();
                    if (jSONArrayOptJSONArray != null) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject != null) {
                                k.b(jSONObjectOptJSONObject.optString("contentid"), jSONObjectOptJSONObject.optString("title"), jSONObjectOptJSONObject.optString("thumb"), jSONObjectOptJSONObject.optString("score"), arrayList);
                            }
                        }
                    }
                    return h.a(str2, new com.github.catvod.spider.merge.p028c.c(), 0, 0, 0, arrayList);
                }

                public String detailContent(List<String> list) {
                    String str = list.get(0);
                    JSONObject jSONObject = new JSONObject(a(u.a("https://www.1905.com/api/content/?m=Vod&a=getVodSidebar&id=", str, "&fomat=json")));
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    eVar.j(str);
                    String strOptString = jSONObject.optString("title");
                    eVar.k(strOptString);
                    eVar.l(jSONObject.optString("thumb"));
                    eVar.o(jSONObject.optString("commendreason"));
                    eVar.h(jSONObject.optString("description"));
                    eVar.i(jSONObject.optString("direct"));
                    eVar.f(jSONObject.optString("starring"));
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(strOptString + "$" + str);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONObject("info").optJSONArray("series_data");
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                        arrayList.add(jSONObjectOptJSONObject.optString("title") + "$" + jSONObjectOptJSONObject.optString("contentid"));
                    }
                    eVar.m("1905");
                    eVar.n(TextUtils.join("#", arrayList));
                    String strM = com.github.catvod.spider.merge.p028c.c.m(eVar);
                    com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(strM);
                    return strM;
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    List listAsList = Arrays.asList("", "922", "927", "586", "178", "1024");
                    List listAsList2 = Arrays.asList("电影", "微电影", "记录片", "晚会", "独家", "综艺");
                    for (int i = 0; i < listAsList.size(); i++) {
                        arrayList.add(new com.github.catvod.spider.merge.p028c.a((String) listAsList.get(i), (String) listAsList2.get(i), null));
                    }
                    return com.github.catvod.spider.merge.p028c.c.p(arrayList, new ArrayList());
                }

                public void init(Context context, String str) {
                    super.init(context, str);
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    String strOptString;
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    long j = 600 + jCurrentTimeMillis;
                    String string = UUID.randomUUID().toString();
                    String str3 = "";
                    String strSubstring = string.replace("-", "").substring(5, 20);
                    String strK = I.k(String.format("cid=%s&expiretime=%d&nonce=%d&page=%s&playerid=%s&type=hls&uuid=%s.dde3d61a0411511d", str2, Long.valueOf(j), Long.valueOf(jCurrentTimeMillis), u.a("https://www.1905.com/vod/play/", str2, ".shtml").replace(":", "%3A").replace("/", "%2F"), strSubstring, string));
                    StringBuilder sb = new StringBuilder();
                    sb.append("https://profile.m1905.com/mvod/getVideoinfo.php?nonce=");
                    sb.append(jCurrentTimeMillis);
                    sb.append("&expiretime=");
                    sb.append(j);
                    sb.append("&cid=");
                    sb.append(str2);
                    C0295x.a(sb, "&uuid=", string, "&playerid=", strSubstring);
                    C0295x.a(sb, "&page=https%3A%2F%2Fwww.1905.com%2Fvod%2Fplay%2F", str2, ".shtml&type=hls&signature=", strK);
                    sb.append("&callback=");
                    JSONObject jSONObjectOptJSONObject = new JSONObject(a(sb.toString()).replace("(", "").replace(")", "")).optJSONObject("data");
                    Iterator<String> itKeys = jSONObjectOptJSONObject.optJSONObject("sign").keys();
                    ArrayList arrayList = new ArrayList();
                    while (itKeys.hasNext()) {
                        arrayList.add(itKeys.next());
                    }
                    if (arrayList.contains("uhd")) {
                        strOptString = jSONObjectOptJSONObject.optJSONObject("sign").optJSONObject("uhd").optString("sign");
                        str3 = "uhd";
                    } else if (arrayList.contains("hd")) {
                        strOptString = jSONObjectOptJSONObject.optJSONObject("sign").optJSONObject("hd").optString("sign");
                        str3 = "hd";
                    } else if (arrayList.contains("sd")) {
                        strOptString = jSONObjectOptJSONObject.optJSONObject("sign").optJSONObject("sd").optString("sign");
                        str3 = "sd";
                    } else {
                        strOptString = "";
                    }
                    String strA = u.a(jSONObjectOptJSONObject.optJSONObject("quality").optJSONObject(str3).optString("host"), strOptString, jSONObjectOptJSONObject.optJSONObject("path").optJSONObject(str3).optString("path"));
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    cVar.k(0);
                    cVar.u(strA);
                    return cVar.toString();
                }

                public String searchContent(String str, boolean z) {
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("https://www.1905.com/search/index-p-type-all-q-");
                    sbA.append(URLEncoder.encode(str));
                    sbA.append(".html");
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : com.github.catvod.spider.merge.D.a.a(a(sbA.toString())).n0("div.movie_box > div > div")) {
                        String strA = iVar.n0("div > ul > li.paly-tab-icon > a").a("href");
                        if (!TextUtils.isEmpty(strA)) {
                            Matcher matcher = a.matcher(strA);
                            if (matcher.find()) {
                                strA = matcher.group(1);
                            }
                            k.b(strA, iVar.n0("div > div.movie-pic > a > img").a("alt"), iVar.n0("div > div.movie-pic > a > img").a("src"), "", arrayList);
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }
            }
