            package com.github.catvod.spider;

            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.u;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class TuXiaoBei extends Spider {

                /* JADX INFO: renamed from: a, reason: collision with other field name */
                public static final String[][] f12a = {new String[]{"2", "大类·儿歌"}, new String[]{"3", "大类·故事"}, new String[]{"4", "大类·国学"}, new String[]{"25", "大类·启蒙"}};

                /* JADX INFO: renamed from: b, reason: collision with other field name */
                public static final String[][] f13b = {new String[]{"17", "兔小贝原创儿歌"}, new String[]{"16", "睡前儿歌"}, new String[]{"1", "Everybody动起来"}, new String[]{"2", "爸爸妈妈小时候的儿歌"}, new String[]{"3", "宝宝吃饭香"}, new String[]{"4", "乖宝宝不哭闹"}, new String[]{"5", "好宝宝爱上学"}, new String[]{"6", "欢快儿歌"}, new String[]{"9", "经典儿歌"}, new String[]{"10", "快乐的节日"}, new String[]{"11", "快乐的童年"}, new String[]{"12", "流行儿歌"}, new String[]{"13", "美丽四季"}, new String[]{"14", "男孩最爱"}, new String[]{"15", "女孩最爱"}, new String[]{"19", "我爱爸爸妈妈"}, new String[]{"20", "我的动物朋友"}, new String[]{"21", "我的祖国和我"}, new String[]{"22", "舞蹈音乐"}, new String[]{"23", "英文儿歌"}, new String[]{"24", "粤语儿歌"}, new String[]{"25", "早教好习惯"}, new String[]{"56", "放暑假啦"}, new String[]{"57", "我能照顾好自己"}, new String[]{"58", "画一个梦"}, new String[]{"59", "哆啦A梦的神奇口袋"}, new String[]{"60", "你是我的小天使"}, new String[]{"61", "最动听的笑声"}, new String[]{"62", "许个愿吧"}, new String[]{"63", "阳光下的我们"}, new String[]{"89", "智慧成语故事"}, new String[]{"90", "名人成语故事"}, new String[]{"88", "励志成语故事"}, new String[]{"87", "神话成语故事"}, new String[]{"39", "古诗启蒙"}, new String[]{"43", "三字经"}, new String[]{"46", "弟子规"}, new String[]{"48", "千字文"}, new String[]{"54", "十万个为什么"}, new String[]{"55", "神奇的大自然"}, new String[]{"50", "英语宝典"}, new String[]{"51", "数学课堂"}, new String[]{"53", "动物奇缘"}, new String[]{"84", "安全教育"}};
                public static final Pattern a = Pattern.compile("^jsonp\\((.*)\\);?$", 32);
                public static final Pattern b = Pattern.compile("href=\"/play/(\\d+)\"[\\s\\S]*?mip-img[^>]+src=\"([^\"]+)\"[\\s\\S]*?class=\"title\">([^<]+)</p>[\\s\\S]*?class=\"time\">([^<]+)</span>", 2);
                public static final Pattern c = Pattern.compile("video-src=\"(https://resource-cdn\\.tuxiaobei\\.com/[^\"]+\\.mp4)\"", 2);
                public static final Pattern d = Pattern.compile("https://resource-cdn\\.tuxiaobei\\.com/video/[^\"'\\s]+\\.mp4");
                public static final Pattern e = Pattern.compile("<h1[^>]*>([^<]+)</h1>", 2);
                public static final Pattern f = Pattern.compile("<title>([^<]+)</title>", 2);

                public final String a(String str) {
                    try {
                        if (!str.startsWith("http")) {
                            str = "https://bd.tuxiaobei.com/".concat(str);
                        }
                        HashMap map = new HashMap();
                        map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        map.put("Referer", "https://bd.tuxiaobei.com/");
                        return com.github.catvod.spider.merge.p036k.b.l(str, map);
                    } catch (Exception unused) {
                        return "";
                    }
                }

                public final String b(String str, Pattern pattern) {
                    if (TextUtils.isEmpty(str)) {
                        return "";
                    }
                    Matcher matcher = pattern.matcher(str);
                    return matcher.find() ? matcher.group(1).trim() : "";
                }

                public final ArrayList c(String str, Pattern pattern) {
                    ArrayList arrayList = new ArrayList();
                    if (TextUtils.isEmpty(str)) {
                        return arrayList;
                    }
                    Matcher matcher = pattern.matcher(str);
                    while (matcher.find()) {
                        arrayList.add(matcher.group());
                    }
                    return arrayList;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    int iMax;
                    com.github.catvod.spider.merge.p028c.c cVarW;
                    try {
                        iMax = Math.max(1, Integer.parseInt(str2));
                    } catch (Exception unused) {
                        iMax = 1;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (str != null && str.startsWith("api_")) {
                        String strA = a("list/mip-data?typeId=" + str.substring(4) + "&page=" + iMax + "&callback=jsonp");
                        ArrayList arrayList2 = new ArrayList();
                        try {
                            if (TextUtils.isEmpty(strA)) {
                                strA = "";
                            } else {
                                Matcher matcher = a.matcher(strA.trim());
                                if (matcher.find()) {
                                    strA = matcher.group(1);
                                }
                            }
                            JSONObject jSONObject = new JSONObject(strA);
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONObject("data") != null ? jSONObject.optJSONObject("data").optJSONArray("items") : null;
                            if (jSONArrayOptJSONArray != null) {
                                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                    if (jSONObjectOptJSONObject != null) {
                                        String strValueOf = String.valueOf(jSONObjectOptJSONObject.optInt("video_id", 0));
                                        if (!"0".equals(strValueOf)) {
                                            String strOptString = jSONObjectOptJSONObject.optString("name");
                                            String strOptString2 = jSONObjectOptJSONObject.optString("image");
                                            if (TextUtils.isEmpty(strOptString2)) {
                                                strOptString2 = "";
                                            } else if (strOptString2.startsWith("//")) {
                                                strOptString2 = "https:".concat(strOptString2);
                                            }
                                            String strOptString3 = jSONObjectOptJSONObject.optString("duration_string");
                                            if (TextUtils.isEmpty(strOptString3)) {
                                                strOptString3 = jSONObjectOptJSONObject.optString("play_num");
                                            }
                                            arrayList2.add(new com.github.catvod.spider.merge.p028c.e(f(strValueOf, str), strOptString, strOptString2, strOptString3));
                                        }
                                    }
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        cVarW = com.github.catvod.spider.merge.p028c.c.e().i(iMax, arrayList2.isEmpty() ? iMax : iMax + 1, arrayList2.size(), 9999).w(arrayList2);
                    } else if (!(str != null && str.startsWith("sub_")) || iMax > 1) {
                        cVarW = com.github.catvod.spider.merge.p028c.c.e().i(iMax, iMax, 0, 1).w(arrayList);
                    } else {
                        ArrayList arrayListD = d(a("subject/" + str.substring(4)), str);
                        cVarW = com.github.catvod.spider.merge.p028c.c.e().i(1, 1, arrayListD.size(), arrayListD.size()).w(arrayListD);
                    }
                    return cVarW.toString();
                }

                public final ArrayList d(String str, String str2) {
                    ArrayList arrayList = new ArrayList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (TextUtils.isEmpty(str)) {
                        return arrayList;
                    }
                    Matcher matcher = b.matcher(str);
                    while (true) {
                        String strConcat = "";
                        if (!matcher.find()) {
                            break;
                        }
                        String strGroup = matcher.group(1);
                        if (!linkedHashMap.containsKey(strGroup)) {
                            String strGroup2 = matcher.group(2);
                            if (!TextUtils.isEmpty(strGroup2)) {
                                strConcat = strGroup2.startsWith("//") ? "https:".concat(strGroup2) : strGroup2;
                            }
                            linkedHashMap.put(strGroup, new com.github.catvod.spider.merge.p028c.e(f(strGroup, str2), matcher.group(3).trim(), strConcat, matcher.group(4).trim()));
                        }
                    }
                    if (linkedHashMap.isEmpty()) {
                        Matcher matcher2 = Pattern.compile("href=\"/play/(\\d+)\"").matcher(str);
                        while (matcher2.find()) {
                            String strGroup3 = matcher2.group(1);
                            if (!linkedHashMap.containsKey(strGroup3)) {
                                linkedHashMap.put(strGroup3, new com.github.catvod.spider.merge.p028c.e(f(strGroup3, str2), com.github.catvod.spider.merge.A.a.d("视频", strGroup3), "", ""));
                            }
                        }
                    }
                    arrayList.addAll(linkedHashMap.values());
                    return arrayList;
                }

                public String detailContent(List<String> list) {
                    String str = list.get(0);
                    String str2 = (!TextUtils.isEmpty(str) && str.contains("|||")) ? str.split("\\|\\|\\|")[0] : str;
                    String[] strArrE = e(str2);
                    String str3 = strArrE[0];
                    String str4 = strArrE[1];
                    String str5 = strArrE[2];
                    if (!TextUtils.isEmpty(str3)) {
                        str2 = str3;
                    }
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e(str, str2, str4);
                    eVar.m("兔小贝");
                    StringBuilder sb = new StringBuilder();
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "播放";
                    }
                    sb.append(str3);
                    sb.append("$");
                    sb.append(str5);
                    eVar.n(sb.toString());
                    return com.github.catvod.spider.merge.p028c.c.m(eVar);
                }

                public final String[] e(String str) {
                    String strA = a("play/" + str);
                    String strB = b(strA, e);
                    if (TextUtils.isEmpty(strB)) {
                        String strB2 = b(strA, f);
                        if (TextUtils.isEmpty(strB2)) {
                            strB = "";
                        } else {
                            strB = strB2.trim();
                            if (strB.contains("-")) {
                                strB = strB.split("-")[0].trim();
                            }
                            if (strB.contains("_")) {
                                strB = strB.split("_")[0].trim();
                            }
                        }
                    }
                    String strB3 = b(strA, c);
                    if (TextUtils.isEmpty(strB3)) {
                        ArrayList arrayListC = c(strA, d);
                        if (!arrayListC.isEmpty()) {
                            strB3 = (String) arrayListC.get(0);
                        }
                    }
                    String strB4 = b(strA, Pattern.compile("poster=\"(https://resource-cdn\\.tuxiaobei\\.com/[^\"]+)\"", 2));
                    if (TextUtils.isEmpty(strB4)) {
                        ArrayList arrayListC2 = c(strA, Pattern.compile("https://resource-cdn\\.tuxiaobei\\.com/video/[^\"'\\s]+\\.(png|jpg|webp)", 2));
                        if (!arrayListC2.isEmpty()) {
                            strB4 = (String) arrayListC2.get(0);
                        }
                    }
                    return new String[]{strB, strB4, strB3};
                }

                public final String f(String str, String str2) {
                    return u.a(str, "|||", str2);
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    String[][] strArr = f12a;
                    for (int i = 0; i < 4; i++) {
                        String[] strArr2 = strArr[i];
                        arrayList.add(new com.github.catvod.spider.merge.p028c.a("api_" + strArr2[0], strArr2[1]));
                    }
                    String[][] strArr3 = f13b;
                    for (int i2 = 0; i2 < 44; i2++) {
                        String[] strArr4 = strArr3[i2];
                        arrayList.add(new com.github.catvod.spider.merge.p028c.a("sub_" + strArr4[0], strArr4[1]));
                    }
                    return com.github.catvod.spider.merge.p028c.c.i(arrayList);
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    if (!str2.startsWith("http")) {
                        String[] strArrE = e((!TextUtils.isEmpty(str2) && str2.contains("|||")) ? str2.split("\\|\\|\\|")[0] : str2);
                        if (!TextUtils.isEmpty(strArrE[2])) {
                            str2 = strArrE[2];
                        }
                    }
                    com.github.catvod.spider.merge.p028c.c cVarK = com.github.catvod.spider.merge.p028c.c.e().u(str2).k(0);
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Referer", "https://www.tuxiaobei.com/");
                    return cVarK.e((Map<String, String>) map).toString();
                }

                public String searchContent(String str, boolean z) {
                    try {
                        return com.github.catvod.spider.merge.p028c.c.n(d(a("search/index?key=" + URLEncoder.encode(str, "UTF-8")), "api_2"));
                    } catch (Exception unused) {
                        return com.github.catvod.spider.merge.A.a.b();
                    }
                }
            }
