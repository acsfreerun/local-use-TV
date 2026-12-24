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
            import java.util.Iterator;
            import java.util.List;
            import java.util.Map;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class BanYunDao extends Pan {
                private String a;

                private Map<String, String> a() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Referer", this.a + "/");
                    return map;
                }

                private static String cleanTitle(String str) {
                    return TextUtils.isEmpty(str) ? str : str.replaceAll("\\s*\\([^)]*\\)", "").trim();
                }

                private String detailContentPanSo(String str) {
                    String strL = com.github.catvod.spider.merge.p036k.b.l(str, a());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    com.github.catvod.spider.merge.p028c.e eVarS = com.github.catvod.spider.merge.p028c.e.s(str);
                    eVarS.k(cleanTitle(fVarD.n0("article h1").c()));
                    ArrayList arrayList = new ArrayList();
                    Iterator<i> it = fVarD.n0("article button[data-open-link]").iterator();
                    while (it.hasNext()) {
                        String strD = it.next().d("data-url");
                        if (!TextUtils.isEmpty(strD) && strD.startsWith("http")) {
                            arrayList.add(strD);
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

                private static String getCloudIcon(String str) {
                    if (str.equals("阿里云盘")) {
                        return "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/8Yr6/1200X800/aliyun.jpg/webp";
                    }
                    if (str.equals("夸克网盘")) {
                        return "https://img.51shazhu.com/autoupload/g1b6f/20260807/bsds/1200X800/quark.jpg/webp";
                    }
                    if (str.equals("UC网盘")) {
                        return "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/kbEn/1200X800/uc.jpg/webp";
                    }
                    if (str.equals("百度网盘")) {
                        return "https://img.51shazhu.com/autoupload/g1b6f/20260806/V6JN/1200X800/baidu.jpg/webp";
                    }
                    if (str.equals("迅雷云盘")) {
                        return "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260623/4oPO/1200X800/xunlei.jpg/webp";
                    }
                    if (str.equals("光鸭云盘")) {
                        return "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260625/kqrL/1200X800/guangya.jpg/webp";
                    }
                    return str.equals("123云盘") ? "https://img.51shazhu.com/autoupload/g1b6f/20260806/bp2h/1200X800/123.jpg/webp" : "";
                }

                public String categoryContent(String str, String str2, boolean z, HashMap map) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.a);
                    sb.append("/category-");
                    sb.append(str);
                    if (str2.equals("1")) {
                        sb.append(".html");
                    } else {
                        sb.append("_");
                        sb.append(str2);
                        sb.append(".html");
                    }
                    String strL = com.github.catvod.spider.merge.p036k.b.l(sb.toString(), a());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0("section.ds-cate-posts div.ds-grid article.ds-card")) {
                        String strA = iVar.n0("a.ds-card__cover-link").a("href");
                        if (!TextUtils.isEmpty(strA)) {
                            String strCleanTitle = cleanTitle(iVar.n0("h3.ds-card__title a span").c());
                            if (!TextUtils.isEmpty(strCleanTitle)) {
                                String strA2 = iVar.n0("img.ds-card__cover").a("src");
                                if (!TextUtils.isEmpty(strA2) && !strA2.startsWith("http")) {
                                    strA2 = this.a + strA2;
                                }
                                k.b(strA, strCleanTitle, strA2, iVar.n0("a.ds-card__cat").c().trim(), arrayList);
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                @Override // com.github.catvod.spider.Pan
                public String detailContent(List list) {
                    String str = (String) list.get(0);
                    if (str.startsWith("https://so.movedaos.com/")) {
                        return detailContentPanSo(str);
                    }
                    String strL = com.github.catvod.spider.merge.p036k.b.l(str, a());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    com.github.catvod.spider.merge.p028c.e eVarS = com.github.catvod.spider.merge.p028c.e.s(str);
                    f fVarD = g.d(strL);
                    eVarS.k(cleanTitle(fVarD.n0("h1.ds-media__title").c()));
                    String strA = fVarD.n0("img.ds-media__poster").a("src");
                    if (!TextUtils.isEmpty(strA) && !strA.startsWith("http")) {
                        strA = this.a + strA;
                    }
                    eVarS.l(strA);
                    eVarS.o(fVarD.n0("dl.ds-media__meta-list div:nth-child(1) dd").c().trim());
                    eVarS.f(fVarD.n0("dd[itemprop=director]").c().trim());
                    eVarS.i(fVarD.n0("dd[itemprop=actor]").c().trim());
                    String strTrim = fVarD.n0("dd[itemprop=genre]").c().trim();
                    eVarS.m("");
                    String strTrim2 = fVarD.n0("div.ds-media__intro").c().trim();
                    if (TextUtils.isEmpty(strTrim2)) {
                        eVarS.h(strTrim);
                    } else {
                        eVarS.h(strTrim2);
                    }
                    ArrayList arrayList = new ArrayList();
                    Matcher matcher = Pattern.compile("https?://(?:pan\\.quark\\.cn|drive\\.uc\\.cn|pan\\.baidu\\.com|pan\\.xunlei\\.com)/[^\\s\"'<>\\\\]+").matcher(strL);
                    while (matcher.find()) {
                        arrayList.add(matcher.group());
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
                    List listAsList = Arrays.asList("2", "3", "4", "5");
                    List listAsList2 = Arrays.asList("影视", "动漫", "电影", "韩剧");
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
                    String strL = com.github.catvod.spider.merge.p036k.b.l(this.a, a());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0("div.ds-hot-scroll a.ds-hot-card")) {
                        String strD = iVar.d("href");
                        if (!TextUtils.isEmpty(strD)) {
                            String strCleanTitle = cleanTitle(iVar.n0("h3.ds-hot-card__title").c());
                            if (!TextUtils.isEmpty(strCleanTitle)) {
                                String strA = iVar.n0("img.ds-hot-card__cover").a("src");
                                if (!TextUtils.isEmpty(strA) && !strA.startsWith("http")) {
                                    strA = this.a + strA;
                                }
                                k.b(strD, strCleanTitle, strA, iVar.n0("span.ds-hot-card__cat").c().trim(), arrayList);
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                @Override // com.github.catvod.spider.Pan
                public void init(Context context, String str) {
                    super.init(context, str);
                    if (TextUtils.isEmpty(str)) {
                        str = "https://pan.movedaos.com";
                    }
                    this.a = str;
                }

                public String searchContent(String str, boolean z) {
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(this.a + "/zb_users/plugin/panso_search/api.php?q=" + URLEncoder.encode(str) + "&page=1&limit=10", a())).optJSONArray("list");
                        if (jSONArrayOptJSONArray != null) {
                            ArrayList arrayList = new ArrayList();
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null) {
                                    String strOptString = jSONObjectOptJSONObject.optString("url");
                                    if (!TextUtils.isEmpty(strOptString)) {
                                        String strCleanTitle = cleanTitle(jSONObjectOptJSONObject.optString("title"));
                                        if (!TextUtils.isEmpty(strCleanTitle)) {
                                            arrayList.add(new com.github.catvod.spider.merge.p028c.e(strOptString, strCleanTitle, getCloudIcon(jSONObjectOptJSONObject.optString("drive")), jSONObjectOptJSONObject.optString("category").trim()));
                                        }
                                    }
                                }
                            }
                            return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                        }
                    } catch (Exception unused) {
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                }
            }
