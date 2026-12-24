            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.spider.merge.G.f;
            import com.github.catvod.spider.merge.G.i;
            import com.github.catvod.spider.merge.H.g;
            import com.github.catvod.spider.merge.p038m.I;
            import com.github.catvod.spider.merge.p038m.k;
            import com.google.gson.Gson;
            import com.google.gson.JsonElement;
            import com.google.gson.JsonObject;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.List;
            import java.util.concurrent.ConcurrentHashMap;
            import java.util.concurrent.TimeUnit;
            import okhttp3.Request;
            import okhttp3.Response;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Qiwei extends Pan {
                private String a;
                private HashMap b = new HashMap();
                private ConcurrentHashMap<String, String> c = new ConcurrentHashMap<>();

                private com.github.catvod.spider.merge.p028c.e buildVod(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e(str, str2, str3, "", false);
                    eVar.f(str6);
                    eVar.i(str7);
                    eVar.h(str8);
                    eVar.g(str5);
                    eVar.q(str4);
                    return eVar;
                }

                private HashMap d() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Referer", this.a + "/");
                    map.put("Origin", this.a);
                    map.put("Accept-Language", "zh-CN,zh;q=0.9,en-US;q=0.8,en;q=0.7,zh-TW;q=0.6");
                    return map;
                }

                private String e(String str, String str2) {
                    if (!str2.equals("1")) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    String strL = com.github.catvod.spider.merge.p036k.b.l(this.a + str, d());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    com.github.catvod.spider.merge.I.c cVarN0 = g.d(strL).n0("div.down-link");
                    if (cVarN0.size() < 2) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    i iVar = cVarN0.get(1);
                    com.github.catvod.spider.merge.I.c cVarN1 = iVar.n0("ul.nav-tabs li.title");
                    com.github.catvod.spider.merge.I.c cVarN2 = iVar.n0("div.down-list ul");
                    ArrayList arrayList = new ArrayList();
                    int i = 0;
                    while (i < cVarN2.size()) {
                        i iVar2 = cVarN2.get(i);
                        String strTrim = cVarN1.get(i).t0().trim();
                        if (TextUtils.isEmpty(strTrim)) {
                            i++;
                        } else if (strTrim.contains("115")) {
                            i++;
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            for (i iVar3 : iVar2.n0("a")) {
                                String strD = iVar3.d("href");
                                if (!TextUtils.isEmpty(strD)) {
                                    String strT0 = iVar3.t0();
                                    if (TextUtils.isEmpty(strT0)) {
                                        strT0 = "";
                                    }
                                    String strTrim2 = strT0.trim();
                                    if (!strTrim2.contains("网盘下载")) {
                                        arrayList2.add(g(strD + "@" + str, strTrim2, strTrim));
                                    }
                                }
                            }
                            if (arrayList2.isEmpty()) {
                                i++;
                            } else {
                                String str3 = "folder@" + strTrim;
                                this.b.put(str3, arrayList2);
                                arrayList.add(h(str3, strTrim));
                                i++;
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                private String f(String str, String str2) {
                    if (!str2.equals("1")) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    String strL = com.github.catvod.spider.merge.p036k.b.l(this.a + str, d());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    com.github.catvod.spider.merge.I.c cVarN0 = g.d(strL).n0("div.down-link");
                    if (cVarN0.size() < 2) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    i iVar = cVarN0.get(1);
                    com.github.catvod.spider.merge.I.c cVarN1 = iVar.n0("ul.nav-tabs li.title");
                    com.github.catvod.spider.merge.I.c cVarN2 = iVar.n0("div.down-list ul");
                    ArrayList arrayList = new ArrayList();
                    int i = 0;
                    while (i < cVarN2.size()) {
                        i iVar2 = cVarN2.get(i);
                        String strTrim = cVarN1.get(i).t0().trim();
                        if (TextUtils.isEmpty(strTrim)) {
                            i++;
                        } else if (strTrim.contains("115")) {
                            i++;
                        } else {
                            for (i iVar3 : iVar2.n0("a")) {
                                String strD = iVar3.d("href");
                                if (!TextUtils.isEmpty(strD)) {
                                    String strT0 = iVar3.t0();
                                    if (TextUtils.isEmpty(strT0)) {
                                        strT0 = "";
                                    }
                                    String strTrim2 = strT0.trim();
                                    if (!strTrim2.contains("网盘下载")) {
                                        arrayList.add(g(strD + "@" + str, strTrim2, strTrim));
                                    }
                                }
                            }
                            i++;
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                private com.github.catvod.spider.merge.p028c.e g(String str, String str2, String str3) {
                    return new com.github.catvod.spider.merge.p028c.e(str, str2, getCloudIcon(str3), "", com.github.catvod.spider.merge.c.e.a.c(), false);
                }

                private static String getCloudIcon(String str) {
                    if (str.contains("阿里")) {
                        return "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/8Yr6/1200X800/aliyun.jpg/webp";
                    }
                    if (str.contains("夸克")) {
                        return "https://img.51shazhu.com/autoupload/g1b6f/20260807/bsds/1200X800/quark.jpg/webp";
                    }
                    if (str.contains("UC")) {
                        return "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/kbEn/1200X800/uc.jpg/webp";
                    }
                    if (str.contains("百度")) {
                        return "https://img.51shazhu.com/autoupload/g1b6f/20260806/V6JN/1200X800/baidu.jpg/webp";
                    }
                    if (str.contains("迅雷")) {
                        return "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260623/4oPO/1200X800/xunlei.jpg/webp";
                    }
                    if (str.contains("光鸭")) {
                        return "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260625/kqrL/1200X800/guangya.jpg/webp";
                    }
                    if (str.contains("天翼")) {
                        return "https://img.51shazhu.com/autoupload/g1b6f/20260807/kltE/1200X800/189.jpg/webp";
                    }
                    return str.contains("123") ? "https://img.51shazhu.com/autoupload/g1b6f/20260806/bp2h/1200X800/123.jpg/webp" : "";
                }

                private com.github.catvod.spider.merge.p028c.e h(String str, String str2) {
                    return new com.github.catvod.spider.merge.p028c.e(str, str2, getCloudIcon(str2), "", com.github.catvod.spider.merge.c.e.a.c(), true);
                }

                private boolean isFileListView() {
                    String asString = "";
                    try {
                        JsonElement jsonElement = ((JsonObject) new Gson().fromJson(k.a(k.d("/config.json")), JsonObject.class)).get("panView");
                        if (jsonElement != null) {
                            asString = jsonElement.getAsString();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return "文件列表视图".equals(asString);
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    Object obj;
                    if (str.startsWith("/mv/")) {
                        return !isFileListView() ? e(str, str2) : f(str, str2);
                    }
                    if (str.startsWith("folder@")) {
                        return (!str2.equals("1") || (obj = this.b.get(str)) == null) ? com.github.catvod.spider.merge.p028c.c.n(new ArrayList()) : com.github.catvod.spider.merge.p028c.c.n((List<com.github.catvod.spider.merge.p028c.e>) obj);
                    }
                    String strL = com.github.catvod.spider.merge.p036k.b.l(this.a + "/vt/" + str + "-" + str2 + ".html", d());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0("ul.content-list li")) {
                        String strA = iVar.n0("a").a("href");
                        if (!TextUtils.isEmpty(strA)) {
                            String strA2 = iVar.n0("a").a("title");
                            if (!TextUtils.isEmpty(strA2)) {
                                String strA3 = iVar.n0("img").a("src");
                                String strC = iVar.n0("div.tag").c();
                                if (TextUtils.isEmpty(strC)) {
                                    strC = "";
                                }
                                arrayList.add(new com.github.catvod.spider.merge.p028c.e(strA, strA2, strA3, strC.trim(), true));
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                @Override // com.github.catvod.spider.Pan
                public String detailContent(List<String> list) {
                    String[] strArrSplit = list.get(0).split("@", 2);
                    if (strArrSplit.length < 2) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    String str = strArrSplit[0];
                    String str2 = strArrSplit[1];
                    String str3 = this.a + str2;
                    String strL = this.c.get(str3);
                    if (strL == null) {
                        strL = com.github.catvod.spider.merge.p036k.b.l(str3, d());
                        if (TextUtils.isEmpty(strL)) {
                            return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                        }
                        ConcurrentHashMap<String, String> concurrentHashMap = this.c;
                        concurrentHashMap.clear();
                        concurrentHashMap.put(str3, strL);
                    }
                    f fVarD = g.d(strL);
                    String strTrim = fVarD.n0("h1").c().trim();
                    CharSequence charSequenceTrim = fVarD.n0("h1 span.year").c().trim();
                    if (!TextUtils.isEmpty(charSequenceTrim)) {
                        strTrim = strTrim.replace(charSequenceTrim, "").trim();
                    }
                    String strA = fVarD.n0("div.row div.img img").a("src");
                    if (TextUtils.isEmpty(strA)) {
                        strA = "";
                    }
                    String strTrim2 = fVarD.n0("h1 span.year").c().trim().replace("(", "").replace(")", "").trim();
                    String strTrim3 = "";
                    String strTrim4 = "";
                    String strTrim5 = "";
                    Iterator<i> it = fVarD.n0("p").iterator();
                    while (it.hasNext()) {
                        String strTrim6 = it.next().t0().trim();
                        if (!TextUtils.isEmpty(strTrim6)) {
                            if (strTrim6.startsWith("导演")) {
                                strTrim5 = "";
                                strTrim3 = strTrim6.replace("导演：", "").trim();
                            } else if (strTrim6.startsWith("主演")) {
                                strTrim5 = "";
                                strTrim4 = strTrim6.replace("主演：", "").trim();
                            } else if (strTrim6.startsWith("地区")) {
                                strTrim5 = strTrim6.replace("地区：", "").trim();
                            }
                        }
                    }
                    String strTrim7 = fVarD.n0("p.sqjj_a").c().trim();
                    if (TextUtils.isEmpty(strTrim7)) {
                        strTrim7 = fVarD.n0("p.zkjj_a").c().trim();
                    }
                    String str4 = strTrim7;
                    String str5 = strTrim;
                    com.github.catvod.spider.merge.p028c.e eVarBuildVod = buildVod(str2, str5, strA, strTrim2, strTrim5, strTrim4, strTrim3, str4);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str);
                    String strDetailContentVodPlayFrom = detailContentVodPlayFrom(arrayList);
                    String strDetailContentVodPlayUrl = detailContentVodPlayUrl(arrayList);
                    if (TextUtils.isEmpty(strDetailContentVodPlayUrl)) {
                        I.i("来晚啦，该分享已失效！");
                    }
                    eVarBuildVod.m(strDetailContentVodPlayFrom);
                    eVarBuildVod.n(strDetailContentVodPlayUrl);
                    return com.github.catvod.spider.merge.p026a.a.processVodData(com.github.catvod.spider.merge.p028c.c.m(eVarBuildVod));
                }

                public String homeContent(boolean z) throws JSONException {
                    JSONArray jSONArray = new JSONArray();
                    List listAsList = Arrays.asList("1", "2", "3", "4", "30");
                    List listAsList2 = Arrays.asList("电影", "剧集", "综艺", "动漫", "短剧");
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
                    String strL = com.github.catvod.spider.merge.p036k.b.l(this.a, d());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    com.github.catvod.spider.merge.I.c cVarN0 = g.d(strL).n0("div.foucebox div.bd div.showDiv");
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : cVarN0) {
                        String strA = iVar.n0("a").a("href");
                        if (!TextUtils.isEmpty(strA)) {
                            String strTrim = iVar.n0("h3").c().trim();
                            if (!TextUtils.isEmpty(strTrim)) {
                                String strA2 = iVar.n0("a img").a("src");
                                if (TextUtils.isEmpty(strA2)) {
                                    strA2 = "";
                                }
                                arrayList.add(new com.github.catvod.spider.merge.p028c.e(strA, strTrim, strA2, "", true));
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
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
                    if (TextUtils.isEmpty(str)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    String strL = com.github.catvod.spider.merge.p036k.b.l(this.a + "/Ajax/suggest?mid=1&wd=" + URLEncoder.encode(str) + "&limit=20", d());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    JSONArray jSONArrayOptJSONArray = new JSONObject(strL).optJSONArray("list");
                    ArrayList arrayList = new ArrayList();
                    if (jSONArrayOptJSONArray == null) {
                        return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                    }
                    int length = jSONArrayOptJSONArray.length();
                    int i = 0;
                    while (i < length) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject == null) {
                            i++;
                        } else {
                            String strOptString = jSONObjectOptJSONObject.optString("id");
                            if (TextUtils.isEmpty(strOptString)) {
                                i++;
                            } else {
                                String strOptString2 = jSONObjectOptJSONObject.optString("name");
                                if (TextUtils.isEmpty(strOptString2)) {
                                    i++;
                                } else {
                                    arrayList.add(new com.github.catvod.spider.merge.p028c.e("/mv/" + strOptString + ".html", strOptString2, jSONObjectOptJSONObject.optString("pic"), "", true));
                                    i++;
                                }
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }
            }
