            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.merge.p027b.B;
            import com.github.catvod.spider.merge.p027b.G;
            import com.github.catvod.spider.merge.p027b.P;
            import com.github.catvod.spider.merge.p027b.X;
            import com.github.catvod.spider.merge.p027b.i;
            import com.github.catvod.spider.merge.p027b.j;
            import com.github.catvod.spider.merge.p027b.l;
            import com.github.catvod.spider.merge.p027b.m;
            import com.github.catvod.spider.merge.p027b.w;
            import com.github.catvod.spider.merge.p038m.C0301f;
            import com.github.catvod.spider.merge.p038m.I;
            import java.io.ByteArrayInputStream;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.Iterator;
            import java.util.List;
            import java.util.Map;
            import java.util.TreeMap;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Pan extends Spider {
                private static String a;

                /* JADX INFO: renamed from: a, reason: collision with other field name */
                public static final Pattern f5a = Pattern.compile("(www\\.aliyundrive\\.com|www\\.alipan\\.com)/s/([^/]+)(/folder/([^/]+))?");
                public static final Pattern b = Pattern.compile("pan\\.quark\\.cn/s/([^/?#]+)(?:#/list/share)?(?:\\?pwd=([^&]+))?(?:[#&].*)?$");
                public static final Pattern c = Pattern.compile("drive\\.uc\\.cn/s/([0-9a-fA-F]{8,20})(?:\\?pwd=([^&]+))?(?:\\?public=1)?(?:[#&].*)?$");
                public static final Pattern d = Pattern.compile("cloud\\.189\\.(?:cn|com)/(?:[^/?#]+/)?(?:share\\.html#/)?t/([A-Za-z0-9]+)(?:\\?pwd=([A-Za-z0-9]+)|[（(]访问码：([A-Za-z0-9]+)[）)])?");
                public static final Pattern e = Pattern.compile("(?:www\\.)?123(?:[a-zA-Z0-9]{3}|pan)\\.(?:com|cn)/(?:s|123pan)/([^/?#]+)(?:\\?pwd=([^&#]+))?(?:[&#].*)?$");
                public static final Pattern f = Pattern.compile("pan\\.baidu\\.com/(?:s/1([^?]+)\\?pwd=([^&]+)$|share/init\\?surl=([^&]+)(?:&pwd=([^&]+))?)");
                public static final Pattern g = Pattern.compile("pan\\.xunlei\\.com/s/([^?#/]+)(?:\\?pwd=([^&#]+))?");
                public static final Pattern h = Pattern.compile("www\\.guangyapan\\.com/s/([^?#/]+)(?:\\?code=([^&#]+))?");
                public static final Pattern i = Pattern.compile("(?:/w/i/|\\?linkID=|/m/i\\?)([\\w]+)");

                private static com.github.catvod.spider.merge.p028c.e a(Matcher matcher, String str) {
                    String strGroup;
                    String strGroup2;
                    String strGroup3;
                    String str2;
                    if ("ali".equals(str)) {
                        return i.d().k(matcher.group(2), matcher.groupCount() == 4 ? matcher.group(4) : "");
                    }
                    if ("quark".equals(str)) {
                        String strGroup4 = matcher.group(1);
                        String strGroup5 = matcher.group(2);
                        return w.e().p(strGroup4, strGroup5 != null ? strGroup5 : "");
                    }
                    if ("uc".equals(str)) {
                        String strGroup6 = matcher.group(1);
                        String strGroup7 = matcher.group(2);
                        return B.c().m(strGroup6, strGroup7 != null ? strGroup7 : "");
                    }
                    if ("cloud189".equals(str)) {
                        String strGroup8 = matcher.group(1);
                        if (strGroup8 == null) {
                            return new com.github.catvod.spider.merge.p028c.e();
                        }
                        String strGroup9 = matcher.group(2);
                        if (strGroup9 != null) {
                            str2 = strGroup9;
                        } else {
                            String strGroup10 = matcher.group(3);
                            str2 = strGroup10 != null ? strGroup10 : "";
                        }
                        return l.c().q(strGroup8, str2);
                    }
                    if ("cloud123".equals(str)) {
                        String strGroup11 = matcher.group(1);
                        if (strGroup11 == null) {
                            return new com.github.catvod.spider.merge.p028c.e();
                        }
                        String strGroup12 = matcher.group(2);
                        return m.a().h(strGroup11, strGroup12 != null ? strGroup12 : "");
                    }
                    if ("baidu".equals(str)) {
                        String strGroup13 = matcher.group(1);
                        if (strGroup13 != null) {
                            strGroup2 = strGroup13;
                            strGroup3 = matcher.group(2);
                        } else {
                            strGroup2 = matcher.group(3);
                            strGroup3 = matcher.group(4);
                        }
                        if (strGroup2 == null) {
                            strGroup2 = "";
                        }
                        if (strGroup3 == null) {
                            strGroup3 = "";
                        }
                        return j.f().s(strGroup2, strGroup3);
                    }
                    if ("xunlei".equals(str)) {
                        String strGroup14 = matcher.group(1);
                        String strGroup15 = matcher.group(2);
                        if (strGroup14 == null) {
                            return new com.github.catvod.spider.merge.p028c.e();
                        }
                        if (strGroup15 == null) {
                            strGroup15 = "";
                        }
                        return X.m().A(strGroup14, strGroup15);
                    }
                    if (!"guangya".equals(str)) {
                        if ("mobile".equals(str) && (strGroup = matcher.group(1)) != null) {
                            return P.a().a(strGroup, "");
                        }
                        return new com.github.catvod.spider.merge.p028c.e();
                    }
                    String strGroup16 = matcher.group(1);
                    String strGroup17 = matcher.group(2);
                    if (strGroup16 == null) {
                        return new com.github.catvod.spider.merge.p028c.e();
                    }
                    if (strGroup17 == null) {
                        strGroup17 = "";
                    }
                    return G.r().F(strGroup16, strGroup17);
                }

                public static String a(String str) {
                    return str.replaceAll("\\[\\d{4,8}\\]", "");
                }

                private void checkValid(String str) {
                    if (TextUtils.isEmpty(str)) {
                        I.i("来晚啦，该分享已失效！");
                        return;
                    }
                    try {
                        JSONArray jSONArray = new JSONObject(str).getJSONArray("list");
                        if (jSONArray.length() != 0 && jSONArray.getJSONObject(0).length() != 0) {
                            return;
                        }
                        I.i("来晚啦，该分享已失效！");
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }

                public static String processExtractionCode(String str) {
                    if (str == null) {
                        str = "";
                    }
                    return Pattern.compile("提取码[\\s:]*").matcher(str).replaceAll("?pwd=");
                }

                public static String processJsonResponse(String str) throws JSONException {
                    String str2 = a;
                    JSONObject jSONObject = new JSONObject(str);
                    JSONArray jSONArray = jSONObject.getJSONArray("list");
                    int length = jSONArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                        jSONObject2.put("vod_content", str2);
                        String strOptString = jSONObject2.optString("vod_play_from", "");
                        String str3 = "";
                        if (!strOptString.isEmpty()) {
                            if (strOptString.contains("阿里")) {
                                str3 = "阿里云盘";
                            } else if (strOptString.contains("夸克")) {
                                str3 = "夸克网盘";
                            } else if (strOptString.contains("UC")) {
                                str3 = "UC网盘";
                            } else if (strOptString.contains("天翼")) {
                                str3 = "天翼云盘";
                            } else if (strOptString.contains("123")) {
                                str3 = "123云盘";
                            } else if (strOptString.contains("百度")) {
                                str3 = "百度网盘";
                            } else if (strOptString.contains("迅雷")) {
                                str3 = "迅雷云盘";
                            } else if (strOptString.contains("光鸭")) {
                                str3 = "光鸭云盘";
                            } else {
                                str3 = strOptString.contains("移动") ? "移动云盘" : "";
                            }
                        }
                        jSONObject2.put("type_name", str3);
                    }
                    return jSONObject.toString();
                }

                public static String processPan(String str) throws JSONException {
                    JSONObject jSONObject = new JSONObject(str);
                    String strOptString = jSONObject.optString("url");
                    if (!strOptString.startsWith("http://127.0.0.1:5266")) {
                        return str;
                    }
                    String strOptString2 = jSONObject.optString("header");
                    jSONObject.remove("header");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        String strEncode = strOptString2;
                        try {
                            strEncode = URLEncoder.encode(strOptString2, "UTF-8");
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        strOptString = strOptString + "&header=" + strEncode;
                    } else if (0 == 0) {
                    }
                    jSONObject.put("url", strOptString);
                    return jSONObject.toString();
                }

                public static Object[] proxy(Map<String, String> map) {
                    int i2;
                    int i3;
                    String str = map.get("site");
                    String str2 = map.get("shareId");
                    String str3 = map.get("fileId");
                    String str4 = map.get("fileToken");
                    String[] strArrD = "2".equals(map.get("type")) ? com.github.catvod.spider.merge.F.a.d(str, str2, str3, str4) : com.github.catvod.spider.merge.F.a.c(str, str2, str3, str4);
                    String str5 = strArrD[0];
                    if (TextUtils.isEmpty(str5)) {
                        return new Object[]{200, "text/plain; charset=utf-8", new ByteArrayInputStream("播放链接为空".getBytes("UTF-8"))};
                    }
                    try {
                        i2 = Integer.parseInt(strArrD[1]);
                    } catch (NumberFormatException unused) {
                        i2 = 16;
                    }
                    try {
                        i3 = Integer.parseInt(strArrD[2]) * 1024;
                    } catch (NumberFormatException unused2) {
                        i3 = 131072;
                    }
                    TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                    for (String str6 : map.keySet()) {
                        treeMap.put(str6, map.get(str6));
                    }
                    treeMap.remove("do");
                    treeMap.remove("site");
                    treeMap.remove("shareId");
                    treeMap.remove("fileId");
                    treeMap.remove("fileToken");
                    treeMap.remove("url");
                    treeMap.remove("host");
                    treeMap.remove("thread");
                    treeMap.remove("chunkSize");
                    treeMap.remove("remote-addr");
                    treeMap.remove("http-client-ip");
                    return new C0301f(str5, treeMap, i2, i3).e();
                }

                public String detailContent(List<String> list) {
                    String str;
                    String strFilterCloudDiskLinks = com.github.catvod.spider.merge.p026a.a.filterCloudDiskLinks(list.get(0).trim());
                    if (!strFilterCloudDiskLinks.startsWith("http")) {
                        I.i(strFilterCloudDiskLinks);
                        return "";
                    }
                    a = strFilterCloudDiskLinks;
                    Matcher matcher = f5a.matcher(strFilterCloudDiskLinks);
                    if (matcher.find()) {
                        str = "ali";
                    } else {
                        matcher = b.matcher(strFilterCloudDiskLinks);
                        if (matcher.find()) {
                            str = "quark";
                        } else {
                            matcher = c.matcher(strFilterCloudDiskLinks);
                            if (matcher.find()) {
                                str = "uc";
                            } else {
                                matcher = d.matcher(strFilterCloudDiskLinks);
                                if (matcher.find()) {
                                    str = "cloud189";
                                } else {
                                    matcher = e.matcher(strFilterCloudDiskLinks);
                                    if (matcher.find()) {
                                        str = "cloud123";
                                    } else {
                                        matcher = f.matcher(strFilterCloudDiskLinks);
                                        if (matcher.find()) {
                                            str = "baidu";
                                        } else {
                                            matcher = g.matcher(strFilterCloudDiskLinks);
                                            if (matcher.find()) {
                                                str = "xunlei";
                                            } else {
                                                matcher = h.matcher(strFilterCloudDiskLinks);
                                                if (matcher.find()) {
                                                    str = "guangya";
                                                } else {
                                                    matcher = i.matcher(strFilterCloudDiskLinks);
                                                    if (!matcher.find()) {
                                                        return "";
                                                    }
                                                    str = "mobile";
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    String strM = com.github.catvod.spider.merge.p028c.c.m(a(matcher, str));
                    checkValid(strM);
                    return com.github.catvod.spider.merge.p026a.a.processVodData(processJsonResponse(strM));
                }

                public String detailContentVodPlayFrom(List<String> list) {
                    if (list.size() == 0) {
                        return "";
                    }
                    ArrayList arrayList = new ArrayList();
                    int i2 = 1;
                    while (i2 <= list.size()) {
                        int i3 = i2 - 1;
                        String str = list.get(i3);
                        if (com.github.catvod.spider.merge.p026a.a.filterCloudDiskLinks(str).startsWith("http")) {
                            int i4 = 0;
                            if (!str.contains(".ali")) {
                                if (!list.get(i3).contains("quark")) {
                                    if (!list.get(i3).contains("uc.")) {
                                        if (!list.get(i3).contains(".189")) {
                                            if (!list.get(i3).contains(".123")) {
                                                if (!list.get(i3).contains(".baidu")) {
                                                    if (!list.get(i3).contains(".xunlei")) {
                                                        if (!list.get(i3).contains(".guangya")) {
                                                            if (list.get(i3).contains(".139")) {
                                                                while (true) {
                                                                    List<String> mobileOptions = Config.getMobileOptions();
                                                                    if (i4 >= mobileOptions.size()) {
                                                                        break;
                                                                    }
                                                                    arrayList.add(mobileOptions.get(i4).concat("#").concat(String.valueOf(i2)));
                                                                    i4++;
                                                                }
                                                            }
                                                        } else {
                                                            while (true) {
                                                                List<String> guangyaOptions = Config.getGuangyaOptions();
                                                                if (i4 >= guangyaOptions.size()) {
                                                                    break;
                                                                }
                                                                arrayList.add(guangyaOptions.get(i4).concat("#").concat(String.valueOf(i2)));
                                                                i4++;
                                                            }
                                                        }
                                                    } else {
                                                        while (true) {
                                                            List<String> xunleiOptions = Config.getXunleiOptions();
                                                            if (i4 >= xunleiOptions.size()) {
                                                                break;
                                                            }
                                                            arrayList.add(xunleiOptions.get(i4).concat("#").concat(String.valueOf(i2)));
                                                            i4++;
                                                        }
                                                    }
                                                } else {
                                                    while (true) {
                                                        List<String> baiduOptions = Config.getBaiduOptions();
                                                        if (i4 >= baiduOptions.size()) {
                                                            break;
                                                        }
                                                        arrayList.add(baiduOptions.get(i4).concat("#").concat(String.valueOf(i2)));
                                                        i4++;
                                                    }
                                                }
                                            } else {
                                                while (true) {
                                                    List<String> list2 = Config.get123Options();
                                                    if (i4 >= list2.size()) {
                                                        break;
                                                    }
                                                    arrayList.add(list2.get(i4).concat("#").concat(String.valueOf(i2)));
                                                    i4++;
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                List<String> tianyiOptions = Config.getTianyiOptions();
                                                if (i4 >= tianyiOptions.size()) {
                                                    break;
                                                }
                                                arrayList.add(tianyiOptions.get(i4).concat("#").concat(String.valueOf(i2)));
                                                i4++;
                                            }
                                        }
                                    } else {
                                        while (true) {
                                            List<String> uCOptions = Config.getUCOptions();
                                            if (i4 >= uCOptions.size()) {
                                                break;
                                            }
                                            arrayList.add(uCOptions.get(i4).concat("#").concat(String.valueOf(i2)));
                                            i4++;
                                        }
                                    }
                                } else {
                                    while (true) {
                                        List<String> quarkOptions = Config.getQuarkOptions();
                                        if (i4 >= quarkOptions.size()) {
                                            break;
                                        }
                                        arrayList.add(quarkOptions.get(i4).concat("#").concat(String.valueOf(i2)));
                                        i4++;
                                    }
                                }
                            } else {
                                while (true) {
                                    List<String> aliOptions = Config.getAliOptions();
                                    if (i4 >= aliOptions.size()) {
                                        break;
                                    }
                                    arrayList.add(aliOptions.get(i4).concat("#").concat(String.valueOf(i2)));
                                    i4++;
                                }
                            }
                            i2++;
                        } else {
                            i2++;
                        }
                    }
                    return TextUtils.join("$$$", arrayList);
                }

                public String detailContentVodPlayUrl(List<String> list) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<String> it = list.iterator();
                    while (it.hasNext()) {
                        String strProcessExtractionCode = processExtractionCode(com.github.catvod.spider.merge.p026a.a.filterCloudDiskLinks(it.next()));
                        SpiderDebug.log("url:" + strProcessExtractionCode);
                        Matcher matcher = f5a.matcher(strProcessExtractionCode);
                        if (matcher.find()) {
                            arrayList.add(a(matcher, "ali").c());
                        }
                        Matcher matcher2 = b.matcher(strProcessExtractionCode);
                        if (matcher2.find()) {
                            arrayList.add(a(matcher2, "quark").c());
                        }
                        Matcher matcher3 = c.matcher(strProcessExtractionCode);
                        if (matcher3.find()) {
                            arrayList.add(a(matcher3, "uc").c());
                        }
                        Matcher matcher4 = d.matcher(strProcessExtractionCode);
                        if (matcher4.find()) {
                            arrayList.add(a(matcher4, "cloud189").c());
                        }
                        Matcher matcher5 = e.matcher(strProcessExtractionCode);
                        if (matcher5.find()) {
                            arrayList.add(a(matcher5, "cloud123").c());
                        }
                        Matcher matcher6 = f.matcher(strProcessExtractionCode);
                        if (matcher6.find()) {
                            arrayList.add(a(matcher6, "baidu").c());
                        }
                        Matcher matcher7 = g.matcher(strProcessExtractionCode);
                        if (matcher7.find()) {
                            arrayList.add(a(matcher7, "xunlei").c());
                        }
                        Matcher matcher8 = h.matcher(strProcessExtractionCode);
                        if (matcher8.find()) {
                            arrayList.add(a(matcher8, "guangya").c());
                        }
                        Matcher matcher9 = i.matcher(strProcessExtractionCode);
                        if (matcher9.find()) {
                            arrayList.add(a(matcher9, "mobile").c());
                        }
                    }
                    return TextUtils.join("$$$", arrayList);
                }

                public void init(Context context, String str) {
                    try {
                        super.init(context, str);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    com.github.catvod.spider.merge.p026a.a.V(str2);
                    if (str.contains("阿里")) {
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(i.d().q(str2.split("\\+"), str));
                    }
                    if (str.contains("夸克")) {
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(processPan(w.e().s(str2.split("\\+"), str)));
                    }
                    if (str.contains("UC")) {
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(processPan(B.c().q(str2.split("\\+"), str)));
                    }
                    if (str.contains("天翼")) {
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(l.c().s(str2.split("\\+"), str));
                    }
                    if (str.contains("123")) {
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(m.a().k(str2.split("\\+"), str));
                    }
                    if (str.contains("百度")) {
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(processPan(j.f().q(new String[]{str2}, str)));
                    }
                    if (str.contains("迅雷")) {
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(X.m().J(str2.split("\\+"), str));
                    }
                    if (str.contains("光鸭")) {
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(G.r().N(str2.split("\\+"), str));
                    }
                    return str.contains("移动") ? com.github.catvod.spider.merge.p026a.a.addDanmaku(P.a().q(str2.split("\\+"))) : "";
                }
            }
