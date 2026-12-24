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
            import java.util.concurrent.TimeUnit;
            import okhttp3.Request;
            import okhttp3.Response;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class HDmoli extends Pan {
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
                    String strL = com.github.catvod.spider.merge.p036k.b.l(this.a + "/mlist/index" + str + "-" + str2 + ".html", d());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0("ul.myui-vodlist li")) {
                        String strA = iVar.n0("a.myui-vodlist__thumb").a("href");
                        if (!TextUtils.isEmpty(strA)) {
                            String strA2 = iVar.n0("a.myui-vodlist__thumb").a("title");
                            String strA3 = iVar.n0("a.myui-vodlist__thumb").a("data-original");
                            String strC = iVar.n0("span.pic-text").c();
                            if (!TextUtils.isEmpty(strA2)) {
                                if (TextUtils.isEmpty(strC)) {
                                    strC = "";
                                }
                                k.b(strA, strA2, strA3, strC, arrayList);
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                @Override // com.github.catvod.spider.Pan
                public String detailContent(List<String> list) {
                    String str = list.get(0);
                    String strL = com.github.catvod.spider.merge.p036k.b.l(this.a + str, d());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    com.github.catvod.spider.merge.p028c.e eVarS = com.github.catvod.spider.merge.p028c.e.s(str);
                    f fVarD = g.d(strL);
                    eVarS.k(fVarD.n0("h1").c().trim().replaceAll("更新至.*集", "").replaceAll("全\\d+集", "").trim());
                    Iterator<i> it = fVarD.n0("img").iterator();
                    while (it.hasNext()) {
                        String strD = it.next().d("data-original");
                        if (!TextUtils.isEmpty(strD)) {
                            if (!strD.startsWith("http")) {
                                strD = this.a + strD;
                            }
                            eVarS.l(strD);
                            break;
                        }
                    }
                    for (i iVar : fVarD.n0("p")) {
                        String strT0 = iVar.t0();
                        if (!TextUtils.isEmpty(strT0)) {
                            if (strT0.startsWith("演员")) {
                                eVarS.f(iVar.n0("a").c());
                            } else if (strT0.startsWith("导演")) {
                                eVarS.i(iVar.n0("a").c());
                            } else if (strT0.contains("剧情简介") || strT0.contains("短评")) {
                                eVarS.h(strT0);
                            }
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator<i> it2 = fVarD.n0("a").iterator();
                    while (it2.hasNext()) {
                        String strD2 = it2.next().d("href");
                        if (!TextUtils.isEmpty(strD2) && (strD2.contains("pan.quark.cn") || strD2.contains("pan.baidu.com") || strD2.contains("drive.uc.cn"))) {
                            arrayList.add(strD2);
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
                    List listAsList = Arrays.asList("1", "2", "41");
                    List listAsList2 = Arrays.asList("电影", "剧集", "动画");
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
                    f fVarD = g.d(strL);
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0("ul.myui-vodlist li")) {
                        String strA = iVar.n0("a.myui-vodlist__thumb").a("href");
                        if (!TextUtils.isEmpty(strA)) {
                            String strA2 = iVar.n0("a.myui-vodlist__thumb").a("title");
                            String strA3 = iVar.n0("a.myui-vodlist__thumb").a("data-original");
                            String strC = iVar.n0("span.pic-text").c();
                            if (!TextUtils.isEmpty(strA2)) {
                                if (TextUtils.isEmpty(strC)) {
                                    strC = "";
                                }
                                k.b(strA, strA2, strA3, strC, arrayList);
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
                    String strL = com.github.catvod.spider.merge.p036k.b.l(this.a + "/search/-------------.html?wd=" + URLEncoder.encode(str), d());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0("ul#searchList li")) {
                        String strA = iVar.n0("a.myui-vodlist__thumb").a("href");
                        if (!TextUtils.isEmpty(strA)) {
                            String strA2 = iVar.n0("a.myui-vodlist__thumb").a("title");
                            String strA3 = iVar.n0("a.myui-vodlist__thumb").a("data-original");
                            String strC = iVar.n0("span.pic-text").c();
                            if (!TextUtils.isEmpty(strA2)) {
                                if (!TextUtils.isEmpty(strA3) && !strA3.startsWith("http")) {
                                    strA3 = this.a + strA3;
                                }
                                k.b(strA, strA2, strA3, TextUtils.isEmpty(strC) ? "" : strC.trim(), arrayList);
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }
            }
