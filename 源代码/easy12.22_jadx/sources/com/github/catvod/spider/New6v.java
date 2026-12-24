            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.merge.G.f;
            import com.github.catvod.spider.merge.G.i;
            import com.github.catvod.spider.merge.H.g;
            import com.github.catvod.spider.merge.J.q;
            import com.github.catvod.spider.merge.p027b.v;
            import java.net.URLDecoder;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class New6v extends Spider {
                public static String a = "https://www.6v520.net";

                public static String b(String str) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        return str + "@Headers=" + jSONObject.toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return str;
                    }
                }

                public static HashMap c() {
                    HashMap mapB = v.b("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    mapB.put("Referer", a.concat("/"));
                    return mapB;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        String strReplace = "{cateId}";
                        if (!str2.equals("1")) {
                            strReplace = "{cateId}index_" + str2 + ".html";
                            if (str.contains(".html")) {
                                return "";
                            }
                        }
                        if (z && map != null && map.size() > 0) {
                            for (String str3 : map.keySet()) {
                                String str4 = map.get(str3);
                                if (str4.length() > 0) {
                                    strReplace = strReplace.replace("{" + str3 + "}", str4);
                                }
                            }
                        }
                        String strReplaceAll = strReplace.replaceAll("\\{cateId\\}", str);
                        if (!str.contains("http")) {
                            strReplaceAll = q.f(a, strReplaceAll);
                        }
                        f fVarD = g.d(com.github.catvod.spider.merge.p036k.b.l(strReplaceAll, c()));
                        int i = 0;
                        if (str.contains("/qian")) {
                            com.github.catvod.spider.merge.I.c cVarN0 = fVarD.n0("div#tab-content li");
                            while (i < cVarN0.size()) {
                                i iVar = cVarN0.get(i);
                                String strC = iVar.n0("a").c();
                                if (strC.contains("《") && strC.contains("》")) {
                                    strC = strC.substring(strC.indexOf("《"));
                                }
                                String strA = iVar.n0("a").a("href");
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("vod_id", strA);
                                jSONObject2.put("vod_name", strC);
                                jSONObject2.put("vod_pic", "");
                                jSONObject2.put("vod_remarks", "");
                                jSONArray.put(jSONObject2);
                                i++;
                            }
                        } else {
                            com.github.catvod.spider.merge.I.c cVarN1 = fVarD.n0("ul#post_container li");
                            while (i < cVarN1.size()) {
                                i iVar2 = cVarN1.get(i);
                                String strC2 = iVar2.n0("h2").c();
                                String strA2 = iVar2.n0("img").a("src");
                                String strC3 = iVar2.n0(".info_date").c();
                                String strA3 = iVar2.n0("a").a("href");
                                com.github.catvod.spider.merge.I.c cVar = cVarN1;
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("vod_id", strA3);
                                jSONObject3.put("vod_name", strC2);
                                jSONObject3.put("vod_pic", b(strA2));
                                jSONObject3.put("vod_remarks", strC3);
                                jSONArray.put(jSONObject3);
                                i++;
                                cVarN1 = cVar;
                            }
                        }
                        jSONObject.put("page", str2);
                        jSONObject.put("pagecount", Integer.MAX_VALUE);
                        jSONObject.put("limit", jSONArray.length());
                        jSONObject.put("total", Integer.MAX_VALUE);
                        jSONObject.put("list", jSONArray);
                        return jSONObject.toString();
                    } catch (Exception e) {
                        SpiderDebug.log(e);
                        return "";
                    }
                }

                public String detailContent(List<String> list) {
                    try {
                        f fVarD = g.d(com.github.catvod.spider.merge.p036k.b.l(q.f(a, list.get(0)), c()));
                        String strD = fVarD.n0("div#post_content img").get(0).d("src");
                        String strC = fVarD.n0("div#content>div>h1").c();
                        ArrayList arrayList = new ArrayList();
                        try {
                            com.github.catvod.spider.merge.I.c cVarN0 = fVarD.n0("div#post_content a[href^=magnet],a[href^=ed2k]");
                            for (int i = 0; i < cVarN0.size(); i++) {
                                i iVar = cVarN0.get(i);
                                String strC2 = iVar.n0("a").c();
                                String strA = iVar.n0("a").a("href");
                                if (strA.startsWith("ed2k:")) {
                                    Matcher matcher = Pattern.compile("\\|file\\|(.*?)\\|").matcher(URLDecoder.decode(strA));
                                    if (matcher.find()) {
                                        strC2 = matcher.group(1);
                                    }
                                } else if (strA.startsWith("magnet:")) {
                                    Matcher matcher2 = Pattern.compile("(^|&)dn=([^&]*)(&|$)").matcher(URLDecoder.decode(strA));
                                    if (matcher2.find()) {
                                        strC2 = matcher2.group(2);
                                    }
                                }
                                arrayList.add(strC2 + "$" + strA);
                            }
                        } catch (Exception e) {
                            SpiderDebug.log(e);
                        }
                        String strJoin = arrayList.size() > 0 ? TextUtils.join("#", arrayList) : "";
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("vod_id", list.get(0));
                        jSONObject2.put("vod_name", strC);
                        jSONObject2.put("vod_pic", b(strD));
                        jSONObject2.put("vod_content", "");
                        jSONObject2.put("vod_play_from", "新6V");
                        jSONObject2.put("vod_play_url", strJoin);
                        jSONArray.put(jSONObject2);
                        jSONObject.put("list", jSONArray);
                        String string = jSONObject.toString();
                        com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(string);
                        return string;
                    } catch (Exception e2) {
                        SpiderDebug.log(e2);
                        return "";
                    }
                }

                public String homeContent(boolean z) {
                    try {
                        JSONArray jSONArray = new JSONArray();
                        for (i iVar : g.d(com.github.catvod.spider.merge.p036k.b.l(a, c())).n0("ul#menus a")) {
                            String strT0 = iVar.t0();
                            if (!strT0.contains("首页") && !strT0.contains("最新") && !strT0.contains("旧版")) {
                                String strD = iVar.d("href");
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("type_id", strD);
                                jSONObject.put("type_name", strT0);
                                jSONArray.put(jSONObject);
                            }
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("class", jSONArray);
                        if (z) {
                            jSONObject2.put("filters", new JSONObject("{}"));
                        }
                        return jSONObject2.toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                public void init(Context context, String str) {
                    super.init(context, str);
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
                    try {
                        JSONObject jSONObject = new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        jSONObject.put("url", str2);
                        if (str2.startsWith("tvbox") || str2.startsWith("ed2k")) {
                            jSONObject.put("parse", 0);
                        } else {
                            jSONObject.put("header", jSONObject2.toString());
                            jSONObject.put("parse", 1);
                        }
                        jSONObject.put("playUrl", "");
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(jSONObject.toString());
                    } catch (Exception e) {
                        SpiderDebug.log(e);
                        return "";
                    }
                }

                public String searchContent(String str, boolean z) throws JSONException {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("show", "title");
                    linkedHashMap.put("tempid", "1");
                    linkedHashMap.put("tbname", "article");
                    linkedHashMap.put("mid", "1");
                    linkedHashMap.put("dopost", "search");
                    linkedHashMap.put("submit", "");
                    linkedHashMap.put("keyboard", str);
                    String strA = com.github.catvod.spider.merge.p036k.b.g("https://www.hao6v.org/e/search/so.php", linkedHashMap, c()).a();
                    JSONArray jSONArray = new JSONArray();
                    com.github.catvod.spider.merge.I.c cVarN0 = g.d(strA).n0("ul#post_container li");
                    for (int i = 0; i < cVarN0.size(); i++) {
                        i iVar = cVarN0.get(i);
                        String strC = iVar.n0("h2").c();
                        if (strC.contains("《") && strC.contains("》")) {
                            strC = strC.substring(strC.indexOf("《"));
                        }
                        String strA2 = iVar.n0("img").a("src");
                        String strC2 = iVar.n0(".info_date").c();
                        String strA3 = iVar.n0("a").a("href");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("vod_id", strA3);
                        jSONObject.put("vod_name", strC);
                        jSONObject.put("vod_pic", b(strA2));
                        jSONObject.put("vod_remarks", strC2);
                        jSONArray.put(jSONObject);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("list", jSONArray);
                    return jSONObject2.toString();
                }
            }
