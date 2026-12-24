            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.merge.G.f;
            import com.github.catvod.spider.merge.G.i;
            import com.github.catvod.spider.merge.H.g;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.LinkedHashMap;
            import java.util.List;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Djuu extends Spider {
                public static ArrayList a = new ArrayList();

                public final String b(String str) {
                    try {
                        StringBuilder sb = new StringBuilder("https://m.djuu.com");
                        sb.append(str);
                        sb.append("@Headers=");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        jSONObject.put("Referer", "https://m.djuu.com/");
                        sb.append(jSONObject.toString());
                        return sb.toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                public final HashMap c(String str) {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Referer", "https://m.djuu.com/");
                    return map;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    String strConcat;
                    String strC;
                    com.github.catvod.spider.merge.I.c cVarN0;
                    String strC2;
                    String strB;
                    String strA;
                    Djuu djuu = this;
                    String str3 = str;
                    String str4 = "div.fs-5";
                    try {
                        if (str3.equals("djlist")) {
                            a = new ArrayList();
                            if (!str2.equals("1")) {
                                return "";
                            }
                            strConcat = "https://m.djuu.com/".concat(str3);
                        } else {
                            strConcat = "https://m.djuu.com" + str3.replace("{pg}", str2);
                        }
                        f fVarD = g.d(com.github.catvod.spider.merge.p036k.b.l(strConcat, djuu.c("https://m.djuu.com")));
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        if (str3.equals("djlist")) {
                            cVarN0 = fVarD.n0("div.my-3 div.mb-2");
                            strC = "";
                        } else {
                            com.github.catvod.spider.merge.I.c cVarN1 = fVarD.n0("div#djuu-musiclist-djlist div.djuu-list-item");
                            strC = fVarD.n0("div.fs-4").c();
                            cVarN0 = cVarN1;
                        }
                        int i = 0;
                        while (i < cVarN0.size()) {
                            i iVar = cVarN0.get(i);
                            if (str3.equals("djlist")) {
                                strC2 = iVar.n0(str4).c();
                                strB = djuu.b(iVar.n0("img").a("src"));
                                strA = iVar.n0(str4).a("onclick").split("\\('")[1].split("'\\)")[0].replace("1_1.html", "1_{pg}.html");
                            } else {
                                strC2 = iVar.n0("div.me-2 > span").c();
                                strB = djuu.b("/static/mobile/images/play/logo.png");
                                strA = iVar.n0("div.djuu-list-item").a("data-bs-id");
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            if (str3.equals("djlist")) {
                                jSONObject2.put("vod_tag", "folder");
                                jSONObject2.put("vod_id", strA);
                            } else {
                                jSONObject2.put("vod_tag", "file");
                                jSONObject2.put("vod_id", strA + "$$$" + strC2 + "$$$" + strB + "$$$" + strC);
                                ArrayList arrayList = a;
                                StringBuilder sb = new StringBuilder();
                                sb.append(strC2);
                                sb.append("$");
                                sb.append(strA);
                                arrayList.add(sb.toString());
                            }
                            jSONObject2.put("vod_name", strC2);
                            jSONObject2.put("vod_pic", strB);
                            jSONArray.put(jSONObject2);
                            i++;
                            djuu = this;
                            str3 = str;
                            str4 = str4;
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

                public final String d(String str, String str2) {
                    try {
                        a = new ArrayList();
                        String str3 = "https://m.djuu.com/search?musicname=" + URLEncoder.encode(str);
                        if (!str2.equals("1")) {
                            str3 = "https://m.djuu.com/search?musicname=" + URLEncoder.encode(str) + "&page=" + str2;
                        }
                        f fVarD = g.d(com.github.catvod.spider.merge.p036k.b.l(str3, c("https://m.djuu.com")));
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        com.github.catvod.spider.merge.I.c cVarN0 = fVarD.n0("div#djuu-musiclist-search div.djuu-list-item");
                        for (int i = 0; i < cVarN0.size(); i++) {
                            i iVar = cVarN0.get(i);
                            String strC = iVar.n0("div.me-2 > span").c();
                            String strB = b("/static/mobile/images/play/logo.png");
                            String strA = iVar.n0("div.djuu-list-item").a("data-bs-id");
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("vod_id", strA + "$$$" + strC + "$$$" + strB + "$$$");
                            jSONObject2.put("vod_name", strC);
                            jSONObject2.put("vod_pic", strB);
                            jSONObject2.put("vod_tag", "file");
                            jSONObject2.put("vod_remarks", "");
                            jSONArray.put(jSONObject2);
                        }
                        jSONObject.put("list", jSONArray);
                        return jSONObject.toString();
                    } catch (Exception e) {
                        SpiderDebug.log(e);
                        return "";
                    }
                }

                public String detailContent(List<String> list) {
                    try {
                        String[] strArrSplit = list.get(0).split("\\$\\$\\$");
                        String str = strArrSplit[0];
                        JSONObject jSONObject = new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("vod_id", list);
                        jSONObject2.put("vod_name", a.size() >= 1 ? strArrSplit[3] : strArrSplit[1]);
                        jSONObject2.put("vod_pic", strArrSplit[2]);
                        jSONObject2.put("vod_play_from", "DJ呦呦网");
                        if (a.size() >= 1) {
                            jSONObject2.put("vod_play_url", TextUtils.join("#", a));
                        } else {
                            jSONObject2.put("vod_play_url", strArrSplit[1] + "$" + str);
                        }
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(jSONObject2);
                        jSONObject.put("list", jSONArray);
                        return jSONObject.toString();
                    } catch (Exception e) {
                        SpiderDebug.log(e);
                        return "";
                    }
                }

                public String homeContent(boolean z) {
                    try {
                        JSONArray jSONArray = new JSONArray();
                        String[] strArrSplit = "曲库".split("&");
                        String[] strArrSplit2 = "djlist".split("&");
                        for (int i = 0; i < strArrSplit.length; i++) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("type_id", strArrSplit2[i]);
                            jSONObject.put("type_name", strArrSplit[i]);
                            if (strArrSplit[i].contains("曲库")) {
                                jSONObject.put("type_flag", "1");
                            }
                            jSONArray.put(jSONObject);
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("class", jSONArray);
                        jSONObject2.put("filters", new JSONObject("{}"));
                        return jSONObject2.toString();
                    } catch (Exception e) {
                        SpiderDebug.log(e);
                        return "";
                    }
                }

                public void init(Context context, String str) {
                    try {
                        super.init(context, str);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    String strA;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        jSONObject.put("Referer", "https://m.djuu.com/");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("id", str2);
                        try {
                            strA = com.github.catvod.spider.merge.p036k.b.g("https://m.djuu.com/play/music", linkedHashMap, c("https://m.djuu.com")).a();
                        } catch (Throwable th) {
                            th.printStackTrace();
                            strA = null;
                        }
                        String strOptString = new JSONObject(strA).getJSONObject("data").optString("url");
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("url", strOptString);
                        jSONObject2.put("parse", 0);
                        jSONObject2.put("playUrl", "");
                        jSONObject2.put("header", jSONObject.toString());
                        return jSONObject2.toString();
                    } catch (Exception e) {
                        SpiderDebug.log(e);
                        return "";
                    }
                }

                public String searchContent(String str, boolean z) {
                    return d(str, "1");
                }

                public String searchContent(String str, boolean z, String str2) {
                    return d(str, str2);
                }
            }
