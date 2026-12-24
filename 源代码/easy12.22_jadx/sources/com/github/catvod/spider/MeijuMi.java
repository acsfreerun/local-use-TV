            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.merge.G.f;
            import com.github.catvod.spider.merge.G.i;
            import com.github.catvod.spider.merge.H.g;
            import com.github.catvod.spider.merge.p027b.v;
            import java.net.URLDecoder;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.List;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class MeijuMi extends Spider {
                public static String a = "https://www.meijumi.net";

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
                    int i;
                    int iIndexOf;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        String strReplace = str2.equals("1") ? "{cateId}" : "{cateId}page/" + str2 + "/";
                        if (z && map != null && map.size() > 0) {
                            for (String str3 : map.keySet()) {
                                String str4 = map.get(str3);
                                if (str4.length() > 0) {
                                    strReplace = strReplace.replace("{" + str3 + "}", str4);
                                }
                            }
                        }
                        com.github.catvod.spider.merge.I.c cVarN0 = g.d(com.github.catvod.spider.merge.p036k.b.l(strReplace.replaceAll("\\{cateId\\}", str), c())).n0("div#post_list_box article");
                        for (int i2 = 0; i2 < cVarN0.size(); i2++) {
                            i iVar = cVarN0.get(i2);
                            String strA = iVar.n0("a").a("title");
                            int iIndexOf2 = strA.indexOf("《");
                            if (iIndexOf2 >= 0 && (iIndexOf = strA.indexOf("》", (i = iIndexOf2 + 1))) >= 0) {
                                strA = strA.substring(i + 0, iIndexOf - i);
                            }
                            String strTrim = strA.replace("迅雷下载", "").trim();
                            String strA2 = iVar.n0("img").a("src");
                            String strC = iVar.n0(".gxts").c();
                            String strA3 = iVar.n0("a").a("href");
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("vod_id", strA3);
                            jSONObject2.put("vod_name", strTrim);
                            jSONObject2.put("vod_pic", b(strA2));
                            jSONObject2.put("vod_remarks", strC);
                            jSONArray.put(jSONObject2);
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
                        f fVarD = g.d(com.github.catvod.spider.merge.p036k.b.l(list.get(0), c()));
                        String strD = fVarD.n0("div.single-content img").get(0).d("src");
                        String strTrim = fVarD.n0(".entry-title").c().replace("迅雷下载", "").trim();
                        ArrayList arrayList = new ArrayList();
                        try {
                            com.github.catvod.spider.merge.I.c cVarN0 = fVarD.n0("div.single-content a[href^=magnet],a[href^=ed2k]");
                            for (int i = 0; i < cVarN0.size(); i++) {
                                i iVar = cVarN0.get(i);
                                String strC = iVar.n0("a").c();
                                String strA = iVar.n0("a").a("href");
                                if (strA.startsWith("ed2k:")) {
                                    Matcher matcher = Pattern.compile("\\|file\\|(.*?)\\|").matcher(URLDecoder.decode(strA));
                                    if (matcher.find()) {
                                        strC = matcher.group(1);
                                    }
                                } else if (strA.startsWith("magnet:")) {
                                    Matcher matcher2 = Pattern.compile("(^|&)dn=([^&]*)(&|$)").matcher(URLDecoder.decode(strA));
                                    if (matcher2.find()) {
                                        strC = matcher2.group(2);
                                    }
                                }
                                arrayList.add(strC + "$" + strA);
                            }
                        } catch (Exception e) {
                            SpiderDebug.log(e);
                        }
                        String strJoin = arrayList.size() > 0 ? TextUtils.join("#", arrayList) : "";
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("vod_id", list.get(0));
                        jSONObject2.put("vod_name", strTrim);
                        jSONObject2.put("vod_pic", b(strD));
                        jSONObject2.put("vod_content", "");
                        jSONObject2.put("vod_play_from", "美剧迷");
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
                        for (i iVar : g.d(com.github.catvod.spider.merge.p036k.b.l(a, c())).n0("ul.nav-menu a")) {
                            String strT0 = iVar.t0();
                            if (!strT0.contains("更新") && !strT0.contains("推荐") && !strT0.contains("首页") && !strT0.contains("韩剧") && !strT0.contains("即将")) {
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

                public String searchContent(String str, boolean z) {
                    try {
                        JSONArray jSONArray = new JSONArray();
                        com.github.catvod.spider.merge.I.c cVarN0 = g.d(com.github.catvod.spider.merge.p036k.b.l(a + "/?s=" + URLEncoder.encode(str), c())).n0("ul.search-page article");
                        for (int i = 0; i < cVarN0.size(); i++) {
                            i iVar = cVarN0.get(i);
                            String strTrim = iVar.n0("a").a("title").replace("迅雷下载", "").trim();
                            String strA = iVar.n0("img").a("src");
                            String strC = iVar.n0(".gxts").c();
                            String strA2 = iVar.n0("a").a("href");
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("vod_id", strA2);
                            jSONObject.put("vod_name", strTrim);
                            jSONObject.put("vod_pic", b(strA));
                            jSONObject.put("vod_remarks", strC);
                            jSONArray.put(jSONObject);
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("list", jSONArray);
                        return jSONObject2.toString();
                    } catch (Exception e) {
                        SpiderDebug.log(e);
                        return "";
                    }
                }
            }
