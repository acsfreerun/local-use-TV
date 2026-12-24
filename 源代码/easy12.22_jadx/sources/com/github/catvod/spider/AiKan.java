            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.h;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class AiKan extends Spider {
                private String a = "http://43.248.117.123:4680";
                private String b = "";

                private JSONObject c(String str) {
                    try {
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(this.a + str, d()));
                        if (jSONObject.optInt("code") == 1) {
                            return jSONObject.optJSONObject("data");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return new JSONObject();
                }

                private HashMap<String, String> d() {
                    return h.c("User-Agent", "okhttp/4.9.3", "Accept", "application/json");
                }

                private List<com.github.catvod.spider.merge.p028c.e> parseVodList(JSONArray jSONArray) {
                    ArrayList arrayList = new ArrayList();
                    if (jSONArray == null) {
                        return arrayList;
                    }
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString("vod_id");
                            String strOptString2 = jSONObjectOptJSONObject.optString("vod_name");
                            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                                arrayList.add(new com.github.catvod.spider.merge.p028c.e(strOptString, strOptString2, jSONObjectOptJSONObject.optString("vod_pic"), jSONObjectOptJSONObject.optString("vod_remarks")));
                            }
                        }
                    }
                    return arrayList;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    String str3 = "time";
                    if (map == null && !map.containsKey("order")) {
                        str3 = map.get("order");
                    }
                    try {
                        JSONObject jSONObjectC = c(String.format("/apptov5/v1/vod/lists?type_id=%s&order=%s&page=%s&pageSize=21", str, str3, str2));
                        List<com.github.catvod.spider.merge.p028c.e> vodList = parseVodList(jSONObjectC.optJSONArray("data"));
                        int i = Integer.parseInt(str2);
                        ArrayList arrayList = (ArrayList) vodList;
                        int iOptInt = jSONObjectC.optInt("total", arrayList.size());
                        int i2 = arrayList.size() >= 21 ? i + 1 : i;
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.w(vodList);
                        cVar.i(i, i2, 21, iOptInt);
                        return cVar.toString();
                    } catch (Exception unused) {
                        return com.github.catvod.spider.merge.p028c.c.c("分类加载失败");
                    }
                }

                public String detailContent(List<String> list) {
                    JSONArray jSONArrayOptJSONArray;
                    try {
                        String str = list.get(0);
                        JSONObject jSONObjectC = c("/apptov5/v1/vod/getVod?id=" + URLEncoder.encode(str, "UTF-8"));
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.j(jSONObjectC.optString("vod_id", str));
                        String strOptString = jSONObjectC.optString("vod_name");
                        eVar.k(strOptString);
                        this.b = strOptString;
                        eVar.l(jSONObjectC.optString("vod_pic"));
                        eVar.q(jSONObjectC.optString("vod_year"));
                        eVar.g(jSONObjectC.optString("vod_area"));
                        eVar.e(jSONObjectC.optString("vod_class"));
                        eVar.f(jSONObjectC.optString("vod_actor"));
                        eVar.i(jSONObjectC.optString("vod_director"));
                        eVar.h(jSONObjectC.optString("vod_content", jSONObjectC.optString("vod_blurb")));
                        eVar.o(jSONObjectC.optString("vod_remarks"));
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectC.optJSONArray("vod_play_list");
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        if (jSONArrayOptJSONArray2 != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i);
                                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("player_info");
                                String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("show") : "线路" + (i + 1);
                                String strOptString3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("from") : "";
                                if (!strOptString2.contains("有广告") && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("urls")) != null && jSONArrayOptJSONArray.length() != 0) {
                                    ArrayList arrayList3 = new ArrayList();
                                    int i2 = 0;
                                    while (i2 < jSONArrayOptJSONArray.length()) {
                                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i2);
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("第");
                                        i2++;
                                        sb.append(i2);
                                        sb.append("集");
                                        String strOptString4 = jSONObjectOptJSONObject3.optString("name", sb.toString());
                                        String strOptString5 = jSONObjectOptJSONObject3.optString("url");
                                        if (!TextUtils.isEmpty(strOptString5)) {
                                            arrayList3.add(strOptString4 + "$" + strOptString5 + "@" + strOptString3 + "@" + this.b + "@" + strOptString4);
                                        }
                                    }
                                    if (!arrayList3.isEmpty()) {
                                        arrayList.add(strOptString2);
                                        arrayList2.add(TextUtils.join("#", arrayList3));
                                    }
                                }
                            }
                        }
                        eVar.m(TextUtils.join("$$$", arrayList));
                        eVar.n(TextUtils.join("$$$", arrayList2));
                        return com.github.catvod.spider.merge.p028c.c.m(eVar);
                    } catch (Exception unused) {
                        return com.github.catvod.spider.merge.p028c.c.c("详情加载失败");
                    }
                }

                public String homeContent(boolean z) {
                    try {
                        List listAsList = Arrays.asList(new com.github.catvod.spider.merge.p028c.a("1", "电影"), new com.github.catvod.spider.merge.p028c.a("2", "电视剧"), new com.github.catvod.spider.merge.p028c.a("3", "综艺"), new com.github.catvod.spider.merge.p028c.a("4", "动漫"), new com.github.catvod.spider.merge.p028c.a("23", "短剧"));
                        ArrayList arrayList = new ArrayList();
                        JSONArray jSONArrayOptJSONArray = c("/apptov5/v1/home/data?id=1&mold=1").optJSONArray("sections");
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null) {
                                    arrayList.addAll(parseVodList(jSONObjectOptJSONObject.optJSONArray("items")));
                                }
                            }
                        }
                        JSONObject jSONObject = new JSONObject();
                        if (z) {
                            jSONObject = new JSONObject();
                        }
                        return com.github.catvod.spider.merge.p028c.c.r(listAsList, arrayList, jSONObject);
                    } catch (Exception unused) {
                        return com.github.catvod.spider.merge.p028c.c.c("首页加载失败");
                    }
                }

                public void init(Context context, String str) {
                    try {
                        if (TextUtils.isEmpty(str)) {
                            return;
                        }
                        this.a = str;
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    String lowerCase;
                    try {
                        String[] strArrSplit = str2.split("@");
                        String str3 = strArrSplit[0];
                        int length = strArrSplit.length;
                        String str4 = length > 1 ? strArrSplit[1] : "";
                        String str5 = length > 2 ? strArrSplit[2] : "";
                        String str6 = length > 3 ? strArrSplit[3] : "";
                        if (str3.matches(".*(m3u8|mp4|flv).*")) {
                            com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                            cVar.u(str3);
                            cVar.e((Map<String, String>) d());
                            return cVar.toString();
                        }
                        String strTrim = str4.trim();
                        if ("RR".equalsIgnoreCase(strTrim)) {
                            lowerCase = "rrsp";
                        } else if ("BBA".equalsIgnoreCase(strTrim)) {
                            lowerCase = "bba";
                        } else if ("NBY".equalsIgnoreCase(strTrim)) {
                            lowerCase = "mayi";
                        } else if ("YYNB".equalsIgnoreCase(strTrim)) {
                            lowerCase = "yynb2";
                        } else {
                            lowerCase = !Arrays.asList("qq", "qiyi", "youku", "mgtv", "mg", "migu").contains(strTrim.toLowerCase()) ? strTrim.toLowerCase() : "huaqi";
                        }
                        HashMap map = new HashMap();
                        map.put("play_url", str3);
                        map.put("label", lowerCase);
                        map.put("key", str4);
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.g(this.a + "/apptov5/v1/parsing/proxy", map, d()).a());
                        if (jSONObject.optInt("code") == 1) {
                            String strOptString = jSONObject.optJSONObject("data").optString("url");
                            if (!TextUtils.isEmpty(strOptString)) {
                                String str7 = Proxy.getUrl() + "?do=appdanmu&vodName=" + str5 + "&vodIndex=" + str6;
                                com.github.catvod.spider.merge.p028c.c cVar2 = new com.github.catvod.spider.merge.p028c.c();
                                cVar2.u(strOptString);
                                cVar2.e((Map<String, String>) d());
                                cVar2.a(str7);
                                return cVar2.toString();
                            }
                        }
                        com.github.catvod.spider.merge.p028c.c cVar3 = new com.github.catvod.spider.merge.p028c.c();
                        cVar3.u(str3);
                        cVar3.e((Map<String, String>) d());
                        cVar3.a(Proxy.getUrl() + "?do=appdanmu&vodName=" + str5 + "&vodIndex=" + str6);
                        return cVar3.toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return com.github.catvod.spider.merge.p028c.c.c("播放链接解析失败");
                    }
                }

                public String searchContent(String str, boolean z) {
                    try {
                        return com.github.catvod.spider.merge.p028c.c.n(parseVodList(c("/apptov5/v1/search/lists?wd=" + URLEncoder.encode(str, "UTF-8") + "&page=1").optJSONArray("data")));
                    } catch (Exception unused) {
                        return com.github.catvod.spider.merge.p028c.c.c("搜索加载失败");
                    }
                }
            }
