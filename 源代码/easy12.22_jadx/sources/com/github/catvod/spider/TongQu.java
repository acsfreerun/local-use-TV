            package com.github.catvod.spider;

            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class TongQu extends Spider {

                /* JADX INFO: renamed from: a, reason: collision with other field name */
                public static final String[] f10a = {"全部", "辅食", "动画", "儿童舞蹈", "少儿英语", "儿童歌曲", "才艺", "播视自制", "故事", "亲子教育", "美术", "其他", "儿童游戏", "识物", "绘本", "古诗", "科普", "儿童玩具", "播视童趣儿童玩具"};

                /* JADX INFO: renamed from: b, reason: collision with other field name */
                public static final String[] f11b = {"all", "28", "582", "3364", "3366", "3367", "3622", "3782", "3822", "3842", "4402", "4583", "4762", "4842", "4843", "4844", "4845", "5102", "5142"};
                public static final Pattern a = Pattern.compile("<div class=\"bj-col4\">([\\s\\S]*?)</div>\\s*</div>", 2);
                public static final Pattern b = Pattern.compile("<div class=\"pubpic\">([\\s\\S]*?)</div>\\s*</div>", 2);
                public static final Pattern c = Pattern.compile("<h2 class=\"video_title\">([^<]+)</h2>");

                public static String a(JSONObject jSONObject) {
                    StringBuilder sb = new StringBuilder(jSONObject.optString("gslb", "https://gslb.boosj.com/gslbm"));
                    sb.append("?");
                    Iterator<String> itKeys = jSONObject.keys();
                    boolean z = true;
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!z) {
                            sb.append('&');
                        }
                        sb.append(next);
                        sb.append('=');
                        String strOptString = jSONObject.optString(next);
                        try {
                            strOptString = URLEncoder.encode(strOptString, "UTF-8").replace("+", "%20");
                        } catch (Exception unused) {
                        }
                        sb.append(strOptString);
                        z = false;
                    }
                    return sb.toString();
                }

                public final String b(String str) {
                    try {
                        HashMap map = new HashMap();
                        map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        map.put("Referer", "https://www.boosj.com/");
                        return com.github.catvod.spider.merge.p036k.b.l(str, map);
                    } catch (Exception unused) {
                        return "";
                    }
                }

                /* JADX WARN: Code duplicated, block: B:43:0x009b  */
                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    int i;
                    String str3;
                    ArrayList arrayList;
                    int i2 = 1;
                    if (TextUtils.isEmpty(str) || "all".equals(str) || "_".equals(str)) {
                        str = "";
                    } else if (str.startsWith("_")) {
                        str = str.substring(1);
                    }
                    String str4 = (map == null || TextUtils.isEmpty(map.get("by"))) ? "" : map.get("by");
                    String str5 = (map == null || TextUtils.isEmpty(map.get("area"))) ? "" : map.get("area");
                    try {
                        i = Integer.parseInt(str2);
                    } catch (Exception unused) {
                        i = 1;
                    }
                    StringBuilder sb = new StringBuilder("https://www.boosj.com/search_res_3362__");
                    if (TextUtils.isEmpty(str)) {
                        if (i == 1 && TextUtils.isEmpty(str4)) {
                            str3 = "____.html";
                        } else {
                            if (i == 1) {
                                sb.append("__");
                            } else {
                                sb.append("_");
                                sb.append(i);
                                sb.append("_");
                                if (!TextUtils.isEmpty(str4)) {
                                }
                                str3 = ".html";
                            }
                            sb.append(str4);
                            str3 = ".html";
                        }
                    } else if (i == 1 && TextUtils.isEmpty(str4)) {
                        sb.append(str);
                        str3 = "__.html";
                    } else {
                        sb.append(str);
                        if (i == 1) {
                            sb.append("__");
                        } else {
                            sb.append("_");
                            sb.append(i);
                            sb.append("_");
                            if (!TextUtils.isEmpty(str4)) {
                            }
                            str3 = ".html";
                        }
                        sb.append(str4);
                        str3 = ".html";
                    }
                    sb.append(str3);
                    sb.append(str5);
                    String strB = b(sb.toString());
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (TextUtils.isEmpty(strB)) {
                        arrayList = new ArrayList();
                    } else {
                        Matcher matcher = a.matcher(strB);
                        while (matcher.find()) {
                            String strGroup = matcher.group(1);
                            Matcher matcher2 = Pattern.compile("boosj\\.com/(\\d+)\\.html").matcher(strGroup);
                            if (matcher2.find()) {
                                String strGroup2 = matcher2.group(1);
                                Matcher matcher3 = Pattern.compile("(?:data-original|src)=\"([^\"]+)\"").matcher(strGroup);
                                String strGroup3 = matcher3.find() ? matcher3.group(1) : "";
                                Matcher matcher4 = Pattern.compile("<h3>[\\s\\S]*?title=\"([^\"]+)\"").matcher(strGroup);
                                String strTrim = matcher4.find() ? matcher4.group(1).trim() : strGroup2;
                                Matcher matcher5 = Pattern.compile("icon_duration[\\s\\S]*?<span class=\"played\">([^<]*)</span>").matcher(strGroup);
                                String strTrim2 = matcher5.find() ? matcher5.group(1).trim() : "";
                                if (strGroup3.startsWith("//")) {
                                    strGroup3 = "https:".concat(strGroup3);
                                }
                                linkedHashMap.put(strGroup2, new com.github.catvod.spider.merge.p028c.e(strGroup2, strTrim, strGroup3, strTrim2));
                            }
                        }
                        arrayList = new ArrayList(linkedHashMap.values());
                    }
                    try {
                        i2 = Integer.parseInt(str2);
                    } catch (Exception unused2) {
                    }
                    return com.github.catvod.spider.merge.p028c.c.e().i(i2, arrayList.isEmpty() ? i2 : i2 + 1, 24, 9999).w(arrayList).toString();
                }

                public String detailContent(List<String> list) {
                    String str = list.get(0);
                    Matcher matcher = c.matcher(b("https://www.boosj.com/" + str + ".html"));
                    String strTrim = matcher.find() ? matcher.group(1).trim() : "";
                    if (TextUtils.isEmpty(strTrim)) {
                        strTrim = str;
                    }
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e(str, strTrim, "", "");
                    eVar.m("童趣");
                    eVar.n("播放$" + str);
                    return com.github.catvod.spider.merge.p028c.c.m(eVar);
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(new com.github.catvod.spider.merge.c.b.a("全部", ""));
                    arrayList3.add(new com.github.catvod.spider.merge.c.b.a("6岁以上", "?p367=370"));
                    arrayList3.add(new com.github.catvod.spider.merge.c.b.a("3~6岁", "?p367=369"));
                    arrayList3.add(new com.github.catvod.spider.merge.c.b.a("0~3岁", "?p367=368"));
                    arrayList2.add(new com.github.catvod.spider.merge.p028c.b("area", "年龄段", arrayList3));
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new com.github.catvod.spider.merge.c.b.a("全部", ""));
                    arrayList4.add(new com.github.catvod.spider.merge.c.b.a("最新发布", "lately"));
                    arrayList4.add(new com.github.catvod.spider.merge.c.b.a("最多播放", "pop"));
                    arrayList4.add(new com.github.catvod.spider.merge.c.b.a("最多评论", "view"));
                    arrayList2.add(new com.github.catvod.spider.merge.p028c.b("by", "排序", arrayList4));
                    for (int i = 0; i < 19; i++) {
                        String[] strArr = f11b;
                        arrayList.add(new com.github.catvod.spider.merge.p028c.a(strArr[i], f10a[i]));
                        linkedHashMap.put(strArr[i], arrayList2);
                    }
                    return com.github.catvod.spider.merge.p028c.c.o(arrayList, linkedHashMap);
                }

                public String homeVideoContent() {
                    ArrayList arrayList;
                    String strB = b("https://www.boosj.com/baby/");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (TextUtils.isEmpty(strB)) {
                        arrayList = new ArrayList();
                    } else {
                        Matcher matcher = b.matcher(strB);
                        while (matcher.find()) {
                            String strGroup = matcher.group(1);
                            Matcher matcher2 = Pattern.compile("boosj\\.com/(\\d+)\\.html").matcher(strGroup);
                            if (matcher2.find()) {
                                String strGroup2 = matcher2.group(1);
                                Matcher matcher3 = Pattern.compile("title=\"([^\"]+)\"").matcher(strGroup);
                                String strTrim = matcher3.find() ? matcher3.group(1).trim() : strGroup2;
                                Matcher matcher4 = Pattern.compile("(?:src|data-original)=\"([^\"]+)\"").matcher(strGroup);
                                String strGroup3 = matcher4.find() ? matcher4.group(1) : "";
                                if (strGroup3.startsWith("//")) {
                                    strGroup3 = "https:".concat(strGroup3);
                                }
                                linkedHashMap.put(strGroup2, new com.github.catvod.spider.merge.p028c.e(strGroup2, strTrim, strGroup3, "推荐"));
                            }
                        }
                        arrayList = new ArrayList(linkedHashMap.values());
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    try {
                        Matcher matcher = Pattern.compile("(\\d+)").matcher(str2);
                        if (!matcher.find()) {
                            return com.github.catvod.spider.merge.p028c.c.e().u("").k(0).toString();
                        }
                        String strGroup = matcher.group(1);
                        JSONObject jSONObject = new JSONObject(b("https://gslb.boosj.com/ipv2.json"));
                        jSONObject.put("_id", strGroup);
                        HashMap map = new HashMap();
                        map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        map.put("Referer", "https://www.boosj.com/");
                        map.put("Referer", "https://www.boosj.com/" + strGroup + ".html");
                        String strL = com.github.catvod.spider.merge.p036k.b.l(a(jSONObject), map);
                        if (!TextUtils.isEmpty(strL) && !strL.contains("Forbidden")) {
                            JSONObject jSONObject2 = new JSONObject(strL);
                            String strOptString = jSONObject2.optString("url");
                            String strOptString2 = jSONObject2.optString("t");
                            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                                strOptString = strOptString + "?" + strOptString2;
                            }
                            return TextUtils.isEmpty(strOptString) ? com.github.catvod.spider.merge.p028c.c.e().u("").k(0).toString() : com.github.catvod.spider.merge.p028c.c.e().u(strOptString).e((Map<String, String>) map).k(0).toString();
                        }
                        return com.github.catvod.spider.merge.p028c.c.e().u("").k(0).toString();
                    } catch (Exception unused) {
                        return com.github.catvod.spider.merge.p028c.c.e().u("").k(0).toString();
                    }
                }

                public String searchContent(String str, boolean z) throws JSONException {
                    ArrayList arrayList;
                    if (TextUtils.isEmpty(str)) {
                        arrayList = new ArrayList();
                    } else {
                        JSONObject jSONObject = new JSONObject(b("https://search.boosj.com/m_ajax?q=" + URLEncoder.encode(str.trim(), "UTF-8") + "&p=1&typeId=3362"));
                        if (jSONObject.optInt("code", 0) == 200) {
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONObject("body").optJSONArray("result");
                            ArrayList arrayList2 = new ArrayList();
                            if (jSONArrayOptJSONArray == null) {
                                return com.github.catvod.spider.merge.p028c.c.n(arrayList2);
                            }
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                                arrayList2.add(new com.github.catvod.spider.merge.p028c.e(String.valueOf(jSONObject2.optInt("id")), jSONObject2.optString("resourceName"), jSONObject2.optString("imageUrl"), jSONObject2.optString("clickNumStr")));
                            }
                            return com.github.catvod.spider.merge.p028c.c.n(arrayList2);
                        }
                        arrayList = new ArrayList();
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }
            }
