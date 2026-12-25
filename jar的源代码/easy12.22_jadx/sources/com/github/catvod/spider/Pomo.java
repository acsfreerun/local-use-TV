            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.spider.merge.G.f;
            import com.github.catvod.spider.merge.G.i;
            import com.github.catvod.spider.merge.H.g;
            import com.github.catvod.spider.merge.p027b.k;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.HashSet;
            import java.util.Iterator;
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
            public class Pomo extends Pan {
                private String a;

                private HashMap d() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Referer", this.a + "/");
                    map.put("Origin", this.a);
                    map.put("Accept-Language", "zh-CN,zh;q=0.9,en-US;q=0.8,en;q=0.7,zh-TW;q=0.6");
                    return map;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    String strL = com.github.catvod.spider.merge.p036k.b.l(this.a + "/" + str + "/page/" + str2, d());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0("div.bg-cardbg")) {
                        String strA = iVar.n0("a").a("href");
                        if (!TextUtils.isEmpty(strA)) {
                            String strC = iVar.n0("h3").c();
                            if (!TextUtils.isEmpty(strC)) {
                                String strA2 = iVar.n0("img").a("src");
                                if (TextUtils.isEmpty(strA2)) {
                                    strA2 = "";
                                }
                                StringBuilder sb = new StringBuilder();
                                Iterator<i> it = iVar.n0("div.tag-container div.tag").iterator();
                                while (it.hasNext()) {
                                    sb.append(it.next().t0());
                                    sb.append(" ");
                                }
                                k.b(strA, strC, strA2, sb.toString().trim(), arrayList);
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                @Override // com.github.catvod.spider.Pan
                public String detailContent(List<String> list) {
                    String str = list.get(0);
                    String strL = com.github.catvod.spider.merge.p036k.b.l(str, d());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    eVar.j(str);
                    eVar.k(fVarD.n0("h2.x-dbjs-title").c().trim().replaceAll("[(（][^)）]*[)）]", "").trim());
                    eVar.l(fVarD.n0(".x-dbjs-poster img").a("src"));
                    eVar.h(fVarD.n0(".x-dbjs-desc-block p").c().trim());
                    eVar.o(fVarD.n0(".rating-badge").c().trim());
                    Iterator<i> it = fVarD.n0(".x-dbjs-meta .meta-row").iterator();
                    while (it.hasNext()) {
                        String strT0 = it.next().t0();
                        if (!TextUtils.isEmpty(strT0)) {
                            if (strT0.startsWith("导演")) {
                                eVar.i(strT0.replace("导演：", ""));
                            } else if (strT0.startsWith("国家")) {
                                eVar.g(strT0.replace("国家：", ""));
                            } else if (strT0.startsWith("演员阵容")) {
                                eVar.f(strT0.replace("演员阵容：", ""));
                            } else if (strT0.startsWith("时间")) {
                                String strTrim = strT0.replace("时间：", "").trim();
                                if (strTrim.length() >= 4) {
                                    strTrim = strTrim.substring(0, 4);
                                } else if (TextUtils.isEmpty(strTrim)) {
                                }
                                eVar.q(strTrim);
                            }
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    Matcher matcher = Pattern.compile("https?://(?:pan\\.quark\\.cn/s/|drive\\.uc\\.cn/s/|pan\\.baidu\\.com/s/|pan\\.xunlei\\.com/s/)[A-Za-z0-9_-]+(?:\\?[A-Za-z0-9_=&%-]+)?").matcher(strL);
                    while (matcher.find()) {
                        arrayList.add(matcher.group());
                    }
                    ArrayList arrayList2 = new ArrayList(new HashSet(arrayList));
                    PanOrder.sort(arrayList2);
                    if (arrayList2.size() > 0) {
                        eVar.m(detailContentVodPlayFrom(arrayList2));
                        eVar.n(detailContentVodPlayUrl(arrayList2));
                    }
                    return com.github.catvod.spider.merge.p026a.a.processVodData(com.github.catvod.spider.merge.p028c.c.m(eVar));
                }

                public String homeContent(boolean z) throws JSONException {
                    JSONArray jSONArray = new JSONArray();
                    String[] strArr = {"huayurm", "jiating", "donghuadadiany", "lengmenjiapian", "paihangbang", "sort/12", "dianshiju"};
                    String[] strArr2 = {"华语热门", "家庭影院", "动画大电影", "热门佳片", "TOP250", "蓝光原盘", "剧集"};
                    for (int i = 0; i < strArr.length; i++) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type_id", strArr[i]);
                        jSONObject.put("type_name", strArr2[i]);
                        jSONArray.put(jSONObject);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject2.put("class", jSONArray);
                    jSONObject2.put("filters", jSONObject3);
                    return jSONObject2.toString();
                }

                public String homeVideoContent() {
                    String strL = com.github.catvod.spider.merge.p036k.b.l(this.a, d());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0("div.bg-cardbg")) {
                        String strA = iVar.n0("a").a("href");
                        if (!TextUtils.isEmpty(strA)) {
                            String strC = iVar.n0("h3").c();
                            if (!TextUtils.isEmpty(strC)) {
                                String strA2 = iVar.n0("img").a("src");
                                if (TextUtils.isEmpty(strA2)) {
                                    strA2 = "";
                                }
                                StringBuilder sb = new StringBuilder();
                                Iterator<i> it = iVar.n0("div.tag-container div.tag").iterator();
                                while (it.hasNext()) {
                                    sb.append(it.next().t0());
                                    sb.append(" ");
                                }
                                k.b(strA, strC, strA2, sb.toString().trim(), arrayList);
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
                    String strL = com.github.catvod.spider.merge.p036k.b.l(this.a + "//?keyword=" + URLEncoder.encode(str), d());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0("div.bg-cardbg")) {
                        String strA = iVar.n0("a").a("href");
                        if (!TextUtils.isEmpty(strA)) {
                            String strC = iVar.n0("h3").c();
                            if (!TextUtils.isEmpty(strC)) {
                                String strA2 = iVar.n0("img").a("src");
                                if (TextUtils.isEmpty(strA2)) {
                                    strA2 = "";
                                }
                                StringBuilder sb = new StringBuilder();
                                Iterator<i> it = iVar.n0("div.tag-container div.tag").iterator();
                                while (it.hasNext()) {
                                    sb.append(it.next().t0());
                                    sb.append(" ");
                                }
                                k.b(strA, strC, strA2, sb.toString().trim(), arrayList);
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }
            }
