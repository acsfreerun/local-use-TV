            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.v;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.List;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class AppXBW extends Spider {
                private static HashMap CAT = new HashMap();
                private static HashMap SEA = new HashMap();

                public static String a(String str) {
                    String strTrim = str.trim();
                    if (TextUtils.isEmpty(strTrim)) {
                        return "";
                    }
                    if (strTrim.startsWith("//")) {
                        return "https:" + strTrim;
                    }
                    if (strTrim.startsWith("/")) {
                        return "https://www.yikm.net" + strTrim;
                    }
                    if (strTrim.startsWith("http")) {
                        return strTrim;
                    }
                    return "https://www.yikm.net/" + strTrim;
                }

                private static String cacheGet(HashMap map, String str, int i) {
                    int iIndexOf;
                    try {
                        String str2 = (String) map.get(str);
                        if (str2 == null || (iIndexOf = str2.indexOf(10)) < 0) {
                            return null;
                        }
                        if ((System.currentTimeMillis() - Long.parseLong(str2.substring(0, iIndexOf))) / 1000 < i) {
                            return str2.substring(iIndexOf + 1);
                        }
                        return null;
                    } catch (Exception unused) {
                        return null;
                    }
                }

                private static void cachePut(HashMap map, String str, String str2, int i) {
                    try {
                        if (map.size() > 512) {
                            map.clear();
                        }
                        map.put(str, System.currentTimeMillis() + "\n" + str2);
                    } catch (Exception e) {
                    }
                }

                public static String g(String str) throws InterruptedException {
                    boolean z = false;
                    while (true) {
                        try {
                            str = com.github.catvod.spider.merge.p036k.b.l(str, h());
                            return str;
                        } catch (Exception e) {
                            if (z) {
                                return "";
                            }
                            Thread.sleep(200L);
                            z = true;
                        }
                    }
                }

                public static HashMap h() {
                    HashMap mapB = v.b("User-Agent", "Mozilla/5.0 (Linux; Android 8.0; Pixel 2 Build/OPD3.170816.012) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/86.0.4240.198 Mobile Safari/537.36");
                    mapB.put("Referer", "https://www.yikm.net/");
                    return mapB;
                }

                public static String j(String str, boolean z) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("actionId", "browser");
                    jSONObject.put("type", "browser");
                    jSONObject.put("title", "小游戏");
                    jSONObject.put("url", str);
                    jSONObject.put("textZoom", (Object) 100);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("Upgrade-Insecure-Requests", "1");
                    jSONObject2.put("User-Agent", "Mozilla/5.0 (Linux; Android 8.0; Pixel 2 Build/OPD3.170816.012) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/86.0.4240.198 Mobile Safari/537.36");
                    jSONObject.put("header", jSONObject2);
                    if (z) {
                        jSONObject.put("js", "(function(){var SEL='ins.adsbygoogle,'+'iframe[id^=\"aswift_\"],'+'iframe[src*=\"doubleclick\"],'+'iframe[src*=\"googlesyndication\"],'+'div[id^=\"google_ads_\"],'+'[data-ad-slot]';function clean(){var nodes=document.querySelectorAll(SEL),i,el;for(i=0;i<nodes.length;i++){el=nodes[i];if(el.parentNode)el.parentNode.removeChild(el);}}clean();setInterval(clean,800);if(window.MutationObserver){new MutationObserver(clean).observe(document.documentElement,{childList:true,subtree:true});}})();");
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put("pagead2.googlesyndication.com");
                        jSONArray.put("googleads.g.doubleclick.net");
                        jSONObject.put("blockUrls", jSONArray);
                    }
                    return jSONObject.toString();
                }

                public static ArrayList p(String str, boolean z, int i) throws JSONException {
                    ArrayList arrayList = new ArrayList();
                    String[] strArrSplit = str.split("class=\"card\\s+card-blog\"");
                    for (int i2 = 1; i2 < strArrSplit.length; i2++) {
                        String str2 = strArrSplit[i2];
                        Matcher matcher = Pattern.compile("<h4[^>]*>\\s*<a[^>]*href=\"([^\"]+)\"[^>]*>(.*?)</a>", 32).matcher(str2);
                        if (matcher.find()) {
                            String strA = a(matcher.group(1));
                            String strTrim = matcher.group(2).replaceAll("\\s+", " ").trim();
                            if (!TextUtils.isEmpty(strTrim) && !TextUtils.isEmpty(strA) && !strA.contains("javascript")) {
                                Matcher matcher2 = Pattern.compile("<img[^>]*src=\"([^\"]+)\"", 32).matcher(str2);
                                String strA2 = matcher2.find() ? a(matcher2.group(1)) : "";
                                String strJ = j(strA, z);
                                com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                                eVar.j(strJ);
                                eVar.k(strTrim);
                                eVar.l(strA2);
                                eVar.p("action");
                                arrayList.add(eVar);
                                if (arrayList.size() >= i) {
                                    break;
                                }
                            }
                        }
                    }
                    return arrayList;
                }

                public static String q(String str, String str2) {
                    try {
                        return URLEncoder.encode(str, str2);
                    } catch (Exception e) {
                        return str2;
                    }
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    String str3;
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = "1";
                        }
                        int i = Integer.parseInt(str2);
                        if (i < 1) {
                            i = 1;
                        }
                        String str4 = "";
                        if (map != null && (str3 = map.get("class")) != null) {
                            String strTrim = str3.trim();
                            if (strTrim.length() > 0) {
                                if (strTrim.startsWith("https://www.yikm.net")) {
                                    strTrim = strTrim.substring("https://www.yikm.net".length());
                                }
                                str4 = strTrim;
                            }
                        }
                        if (str4.length() <= 0) {
                            String strTrim2 = str.trim();
                            if (strTrim2.startsWith("https://www.yikm.net")) {
                                strTrim2 = strTrim2.substring("https://www.yikm.net".length());
                            }
                            if (!strTrim2.startsWith("/nes?") && strTrim2.matches("[0-9]+")) {
                                str4 = "/nes?tag=" + strTrim2 + "&e=0&page=";
                            } else {
                                str4 = strTrim2;
                            }
                        }
                        String str5 = "https://www.yikm.net" + str4 + i;
                        String str6 = str5 + "|p" + i;
                        String strCacheGet = cacheGet(CAT, str6, 300);
                        if (strCacheGet != null) {
                            return strCacheGet;
                        }
                        String strG = g(str5);
                        ArrayList arrayListP = strG.length() > 0 ? p(strG, false, 40) : new ArrayList();
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.w(arrayListP);
                        String string = cVar.toString();
                        cachePut(CAT, str6, string, 300);
                        return string;
                    } catch (Exception e) {
                        return "{\"list\":[]}";
                    }
                }

                public String detailContent(List<String> list) {
                    String strOptString;
                    String strOptString2;
                    try {
                        String str = list.get(0);
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            strOptString = jSONObject.optString("url");
                            strOptString2 = jSONObject.optString("title");
                        } catch (Exception e) {
                            strOptString = str;
                            strOptString2 = str;
                        }
                        if (TextUtils.isEmpty(strOptString2)) {
                            strOptString2 = "小游戏";
                        }
                        if (TextUtils.isEmpty(strOptString)) {
                            return "{\"list\":[]}";
                        }
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.j(str);
                        eVar.k(strOptString2);
                        eVar.l("");
                        eVar.e("小游戏");
                        eVar.o("点开即玩");
                        eVar.q("");
                        eVar.g("");
                        eVar.i("");
                        eVar.f("");
                        eVar.h(strOptString2 + " 点开即用浏览器打开游玩");
                        eVar.m("在线玩");
                        eVar.n("在线玩$" + strOptString);
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.q(eVar);
                        String string = cVar.toString();
                        com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(string);
                        return string;
                    } catch (Exception e2) {
                        return "{\"list\":[]}";
                    }
                }

                public String homeContent(boolean z) {
                    return "{\"class\":[{\"type_id\":\"/nes?tag=0&page=\",\"type_name\":\"FC\",\"type_flag\":\"[CFS]2-00-S\"},{\"type_id\":\"/nes?tag=9&page=\",\"type_name\":\"街机\",\"type_flag\":\"[CFS]2-00-S\"},{\"type_id\":\"/nes?tag=11&page=\",\"type_name\":\"GBA\",\"type_flag\":\"[CFS]2-00-S\"},{\"type_id\":\"/nes?tag=13&page=\",\"type_name\":\"MD\",\"type_flag\":\"[CFS]2-00-S\"},{\"type_id\":\"/nes?e=5&tag=&page=\",\"type_name\":\"SFC\",\"type_flag\":\"[CFS]2-00-S\"},{\"type_id\":\"/nes?e=7&tag=&page=\",\"type_name\":\"NDS\",\"type_flag\":\"[CFS]2-00-S\"},{\"type_id\":\"/nes?e=6&tag=&page=\",\"type_name\":\"DOS\",\"type_flag\":\"[CFS]2-00-S\"},{\"type_id\":\"/nes?e=8&tag=&page=\",\"type_name\":\"Java\",\"type_flag\":\"[CFS]2-00-S\"},{\"type_id\":\"/nes?e=9&tag=&page=\",\"type_name\":\"Flash\",\"type_flag\":\"[CFS]2-00-S\"}],\"filters\":{\"/nes?tag=0&page=\":[{\"key\":\"class\",\"name\":\"类型\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"动作冒险\",\"v\":\"/nes?tag=2&e=0&page=\"},{\"n\":\"小游戏\",\"v\":\"/nes?tag=8&e=0&page=\"},{\"n\":\"飞行射击\",\"v\":\"/nes?tag=3&e=0&page=\"},{\"n\":\"格斗\",\"v\":\"/nes?tag=4&e=0&page=\"},{\"n\":\"棋牌\",\"v\":\"/nes?tag=5&e=0&page=\"},{\"n\":\"射击\",\"v\":\"/nes?tag=6&e=0&page=\"},{\"n\":\"运动比赛\",\"v\":\"/nes?tag=7&e=0&page=\"},{\"n\":\"角色扮演\",\"v\":\"/nes?tag=10&e=0&page=\"}]}],\"/nes?tag=9&page=\":[{\"key\":\"class\",\"name\":\"类型\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"动作冒险\",\"v\":\"/nes?tag=%E5%8A%A8%E4%BD%9C&e=1&page=\"},{\"n\":\"格斗\",\"v\":\"/nes?tag=%E6%A0%BC%E6%96%97&e=1&page=\"},{\"n\":\"射击\",\"v\":\"/nes?tag=%E5%B0%84%E5%87%BB&e=1&page=\"},{\"n\":\"赛车\",\"v\":\"/nes?tag=%E8%B5%9B%E8%BD%A6&e=1&page=\"},{\"n\":\"体育\",\"v\":\"/nes?tag=%E4%BD%93%E8%82%B2&e=1&page=\"},{\"n\":\"益智游戏\",\"v\":\"/nes?tag=%E7%9B%8A%E6%99%BA&e=1&page=\"},{\"n\":\"其他\",\"v\":\"/nes?tag=%E5%85%B6%E4%BB%96&e=1&page=\"}]}],\"/nes?tag=11&page=\":[{\"key\":\"class\",\"name\":\"类型\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"动作\",\"v\":\"/nes?tag=%E5%8A%A8%E4%BD%9C&e=2&page=\"},{\"n\":\"冒险\",\"v\":\"/nes?tag=%E5%86%92%E9%99%A9&e=2&page=\"},{\"n\":\"角色扮演\",\"v\":\"/nes?tag=%E8%A7%92%E8%89%B2%E6%89%AE%E6%BC%94&e=2&page=\"},{\"n\":\"运动\",\"v\":\"/nes?tag=%E8%BF%90%E5%8A%A8&e=2&page=\"},{\"n\":\"策略\",\"v\":\"/nes?tag=%E7%AD%96%E7%95%A5&e=2&page=\"},{\"n\":\"格斗\",\"v\":\"/nes?tag=%E6%A0%BC%E6%96%97&e=2&page=\"},{\"n\":\"射击\",\"v\":\"/nes?tag=%E5%B0%84%E5%87%BB&e=2&page=\"},{\"n\":\"赛车\",\"v\":\"/nes?tag=%E8%B5%9B%E8%BD%A6&e=2&page=\"},{\"n\":\"体育\",\"v\":\"/nes?tag=%E4%BD%93%E8%82%B2&e=2&page=\"},{\"n\":\"益智游戏\",\"v\":\"/nes?tag=%E7%9B%8A%E6%99%BA&e=2&page=\"},{\"n\":\"模拟\",\"v\":\"/nes?tag=%E6%A8%A1%E6%8B%9F&e=2&page=\"},{\"n\":\"女孩\",\"v\":\"/nes?tag=%E5%A5%B3%E5%AD%A9&e=2&page=\"},{\"n\":\"动漫\",\"v\":\"/nes?tag=%E5%8A%A8%E6%BC%AB&e=2&page=\"},{\"n\":\"口袋妖怪\",\"v\":\"/nes?tag=%E5%8F%A3%E8%A2%8B%E5%A6%96%E6%80%AA&e=2&page=\"},{\"n\":\"赛尔达传说\",\"v\":\"/nes?tag=%E8%B5%9B%E5%B0%94%E8%BE%BE%E4%BC%A0%E8%AF%B4&e=2&page=\"},{\"n\":\"汉化游戏\",\"v\":\"/nes?tag=%E6%B1%89%E5%8C%96&e=2&page=\"}]}],\"/nes?tag=13&page=\":[{\"key\":\"class\",\"name\":\"类型\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"角色扮演\",\"v\":\"/nes?tag=%E8%A7%92%E8%89%B2%E6%89%AE%E6%BC%94&e=3&page=\"},{\"n\":\"动作冒险\",\"v\":\"/nes?tag=%E5%8A%A8%E4%BD%9C%E5%86%92%E9%99%A9&e=3&page=\"},{\"n\":\"策略\",\"v\":\"/nes?tag=%E7%AD%96%E7%95%A5&e=3&page=\"},{\"n\":\"棋牌\",\"v\":\"/nes?tag=%E6%A3%8B%E7%89%8C&e=3&page=\"},{\"n\":\"射击\",\"v\":\"/nes?tag=%E5%B0%84%E5%87%BB&e=3&page=\"},{\"n\":\"模拟经营\",\"v\":\"/nes?tag=%E6%A8%A1%E6%8B%9F%E7%BB%8F%E8%90%A5&e=3&page=\"},{\"n\":\"战棋\",\"v\":\"/nes?tag=%E6%88%98%E6%A3%8B&e=3&page=\"},{\"n\":\"格斗\",\"v\":\"/nes?tag=%E6%A0%BC%E6%96%97&e=3&page=\"},{\"n\":\"动作\",\"v\":\"/nes?tag=%E5%8A%A8%E4%BD%9C&e=3&page=\"},{\"n\":\"解谜\",\"v\":\"/nes?tag=%E8%A7%A3%E8%B0%9C&e=3&page=\"},{\"n\":\"模拟\",\"v\":\"/nes?tag=%E6%A8%A1%E6%8B%9F&e=3&page=\"},{\"n\":\"休闲益智\",\"v\":\"/nes?tag=%E4%BC%91%E9%97%B2%E7%9B%8A%E6%99%BA&e=3&page=\"},{\"n\":\"体育\",\"v\":\"/nes?tag=%E4%BD%93%E8%82%B2&e=3&page=\"},{\"n\":\"音乐\",\"v\":\"/nes?tag=%E9%9F%B3%E4%B9%90&e=3&page=\"}]}],\"/nes?e=5&tag=&page=\":[],\"/nes?e=7&tag=&page=\":[{\"key\":\"class\",\"name\":\"类型\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"角色扮演\",\"v\":\"/nes?tag=%E8%A7%92%E8%89%B2%E6%89%AE%E6%BC%94&e=7&page=\"},{\"n\":\"动作角色扮演\",\"v\":\"/nes?tag=%E5%8A%A8%E4%BD%9C%E8%A7%92%E8%89%B2%E6%89%AE%E6%BC%94&e=7&page=\"},{\"n\":\"模拟角色扮演\",\"v\":\"/nes?tag=%E6%A8%A1%E6%8B%9F%E8%A7%92%E8%89%B2%E6%89%AE%E6%BC%94&e=7&page=\"},{\"n\":\"动作游戏\",\"v\":\"/nes?tag=%E5%8A%A8%E4%BD%9C%E6%B8%B8%E6%88%8F&e=7&page=\"},{\"n\":\"冒险游戏\",\"v\":\"/nes?tag=%E5%86%92%E9%99%A9%E6%B8%B8%E6%88%8F&e=7&page=\"},{\"n\":\"冒险解谜\",\"v\":\"/nes?tag=%E5%86%92%E9%99%A9%E8%A7%A3%E8%B0%9C&e=7&page=\"},{\"n\":\"策略战棋\",\"v\":\"/nes?tag=%E7%AD%96%E7%95%A5%E6%88%98%E6%A3%8B&e=7&page=\"},{\"n\":\"模拟经营\",\"v\":\"/nes?tag=%E6%A8%A1%E6%8B%9F%E7%BB%8F%E8%90%A5&e=7&page=\"},{\"n\":\"体育竞技\",\"v\":\"/nes?tag=%E4%BD%93%E8%82%B2%E7%AB%9E%E6%8A%80&e=7&page=\"},{\"n\":\"赛车竞速\",\"v\":\"/nes?tag=%E8%B5%9B%E8%BD%A6%E7%AB%9E%E9%80%9F&e=7&page=\"},{\"n\":\"格斗游戏\",\"v\":\"/nes?tag=%E6%A0%BC%E6%96%97%E6%B8%B8%E6%88%8F&e=7&page=\"},{\"n\":\"大乱斗游戏\",\"v\":\"/nes?tag=%E5%A4%A7%E4%B9%B1%E6%96%97%E6%B8%B8%E6%88%8F&e=7&page=\"},{\"n\":\"射击游戏\",\"v\":\"/nes?tag=%E5%B0%84%E5%87%BB%E6%B8%B8%E6%88%8F&e=7&page=\"},{\"n\":\"第一人称射击\",\"v\":\"/nes?tag=%E7%AC%AC%E4%B8%80%E4%BA%BA%E7%A7%B0%E5%B0%84%E5%87%BB&e=7&page=\"},{\"n\":\"益智游戏\",\"v\":\"/nes?tag=%E7%9B%8A%E6%99%BA%E6%B8%B8%E6%88%8F&e=7&page=\"},{\"n\":\"养成游戏\",\"v\":\"/nes?tag=%E5%85%BB%E6%88%90%E6%B8%B8%E6%88%8F&e=7&page=\"},{\"n\":\"音乐游戏\",\"v\":\"/nes?tag=%E9%9F%B3%E4%B9%90%E6%B8%B8%E6%88%8F&e=7&page=\"},{\"n\":\"恋爱游戏\",\"v\":\"/nes?tag=%E6%81%8B%E7%88%B1%E6%B8%B8%E6%88%8F&e=7&page=\"},{\"n\":\"卡片游戏\",\"v\":\"/nes?tag=%E5%8D%A1%E7%89%87%E6%B8%B8%E6%88%8F&e=7&page=\"},{\"n\":\"桌面游戏\",\"v\":\"/nes?tag=%E6%A1%8C%E9%9D%A2%E6%B8%B8%E6%88%8F&e=7&page=\"}]}],\"/nes?e=6&tag=&page=\":[],\"/nes?e=8&tag=&page=\":[{\"key\":\"class\",\"name\":\"类型\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"角色扮演\",\"v\":\"/nes?tag=%E8%A7%92%E8%89%B2%E6%89%AE%E6%BC%94&e=8&page=\"},{\"n\":\"益智休闲\",\"v\":\"/nes?tag=%E7%9B%8A%E6%99%BA%E4%BC%91%E9%97%B2&e=8&page=\"},{\"n\":\"飞行游戏\",\"v\":\"/nes?tag=%E9%A3%9E%E8%A1%8C%E6%B8%B8%E6%88%8F&e=8&page=\"},{\"n\":\"动作游戏\",\"v\":\"/nes?tag=%E5%8A%A8%E4%BD%9C%E6%B8%B8%E6%88%8F&e=8&page=\"},{\"n\":\"冒险游戏\",\"v\":\"/nes?tag=%E5%86%92%E9%99%A9%E6%B8%B8%E6%88%8F&e=8&page=\"},{\"n\":\"策略战棋\",\"v\":\"/nes?tag=%E7%AD%96%E7%95%A5%E6%88%98%E6%A3%8B&e=8&page=\"},{\"n\":\"模拟经营\",\"v\":\"/nes?tag=%E6%A8%A1%E6%8B%9F%E7%BB%8F%E8%90%A5&e=8&page=\"},{\"n\":\"体育运动\",\"v\":\"/nes?tag=%E4%BD%93%E8%82%B2%E8%BF%90%E5%8A%A8&e=8&page=\"},{\"n\":\"赛车游戏\",\"v\":\"/nes?tag=%E8%B5%9B%E8%BD%A6%E6%B8%B8%E6%88%8F&e=8&page=\"},{\"n\":\"格斗游戏\",\"v\":\"/nes?tag=%E6%A0%BC%E6%96%97%E6%B8%B8%E6%88%8F&e=8&page=\"},{\"n\":\"射击游戏\",\"v\":\"/nes?tag=%E5%B0%84%E5%87%BB%E6%B8%B8%E6%88%8F&e=8&page=\"},{\"n\":\"棋牌游戏\",\"v\":\"/nes?tag=%E6%A3%8B%E7%89%8C%E6%B8%B8%E6%88%8F&e=8&page=\"},{\"n\":\"养成游戏\",\"v\":\"/nes?tag=%E5%85%BB%E6%88%90%E6%B8%B8%E6%88%8F&e=8&page=\"},{\"n\":\"音乐舞蹈\",\"v\":\"/nes?tag=%E9%9F%B3%E4%B9%90%E8%88%9E%E8%B9%88&e=8&page=\"}]}],\"/nes?e=9&tag=&page=\":[{\"key\":\"class\",\"name\":\"类型\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"RPG冒险\",\"v\":\"/nes?tag=RPG%E5%86%92%E9%99%A9&e=9&page=\"},{\"n\":\"动作\",\"v\":\"/nes?tag=%E5%8A%A8%E4%BD%9C&e=9&page=\"},{\"n\":\"射击\",\"v\":\"/nes?tag=%E5%B0%84%E5%87%BB&e=9&page=\"},{\"n\":\"放置点击类\",\"v\":\"/nes?tag=%E6%94%BE%E7%BD%AE%E7%82%B9%E5%87%BB%E7%B1%BB&e=9&page=\"},{\"n\":\"益智解谜\",\"v\":\"/nes?tag=%E7%9B%8A%E6%99%BA%E8%A7%A3%E8%B0%9C&e=9&page=\"},{\"n\":\"策略防御\",\"v\":\"/nes?tag=%E7%AD%96%E7%95%A5%E9%98%B2%E5%BE%A1&e=9&page=\"},{\"n\":\"经营模拟\",\"v\":\"/nes?tag=%E7%BB%8F%E8%90%A5%E6%A8%A1%E6%8B%9F&e=9&page=\"},{\"n\":\"运动竞速\",\"v\":\"/nes?tag=%E8%BF%90%E5%8A%A8%E7%AB%9E%E9%80%9F&e=9&page=\"},{\"n\":\"音乐绘画\",\"v\":\"/nes?tag=%E9%9F%B3%E4%B9%90%E7%BB%98%E7%94%BB&e=9&page=\"}]}]},\"list\":[]}";
                }

                public String homeVideoContent() {
                    try {
                        JSONArray jSONArray = new JSONObject(categoryContent("/nes?tag=0&page=", "1", false, null)).getJSONArray("list");
                        JSONArray jSONArray2 = new JSONArray();
                        int i = 0;
                        while (true) {
                            int length = jSONArray.length();
                            if (length > 20) {
                                length = 20;
                            }
                            if (i >= length) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("list", jSONArray2);
                                return jSONObject.toString();
                            }
                            jSONArray2.put(jSONArray.getJSONObject(i));
                            i++;
                        }
                    } catch (Exception e) {
                        return "{\"list\":[]}";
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
                    String strTrim;
                    if (str2 != null) {
                        try {
                            strTrim = str2.trim();
                        } catch (Exception e) {
                            return "{\"parse\":0,\"url\":\"\"}";
                        }
                    } else {
                        strTrim = "";
                    }
                    if (TextUtils.isEmpty(strTrim)) {
                        return "{\"parse\":0,\"playUrl\":\"\",\"url\":\"\"}";
                    }
                    if (!strTrim.startsWith("http")) {
                        strTrim = a(strTrim);
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("parse", (Object) 0);
                    jSONObject.put("playUrl", "");
                    jSONObject.put("url", strTrim);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("Upgrade-Insecure-Requests", "1");
                    jSONObject2.put("User-Agent", "Mozilla/5.0 (Linux; Android 8.0; Pixel 2 Build/OPD3.170816.012) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/86.0.4240.198 Mobile Safari/537.36");
                    jSONObject.put("header", jSONObject2);
                    return jSONObject.toString();
                }

                public String searchContent(String str, boolean z) {
                    String strTrim;
                    if (str != null) {
                        try {
                            strTrim = str.trim();
                        } catch (Exception e) {
                            return "{\"list\":[]}";
                        }
                    } else {
                        strTrim = "";
                    }
                    if (TextUtils.isEmpty(strTrim)) {
                        return "{\"list\":[],\"msg\":\"请输入搜索关键词\",\"page\":1}";
                    }
                    String str2 = "1|" + strTrim.toLowerCase();
                    String strCacheGet = cacheGet(SEA, str2, 180);
                    if (strCacheGet != null) {
                        return strCacheGet;
                    }
                    String strG = g("https://www.yikm.net/search?name=" + q(strTrim, strTrim));
                    ArrayList arrayListP = strG.length() > 0 ? p(strG, true, 40) : new ArrayList();
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    cVar.w(arrayListP);
                    JSONObject jSONObject = new JSONObject(cVar.toString());
                    jSONObject.put("page", (Object) 1);
                    if (arrayListP.size() <= 0) {
                        jSONObject.put("msg", "未找到相关游戏，请尝试其他关键词或通过分类浏览");
                    }
                    String string = jSONObject.toString();
                    cachePut(SEA, str2, string, 180);
                    return string;
                }
            }
