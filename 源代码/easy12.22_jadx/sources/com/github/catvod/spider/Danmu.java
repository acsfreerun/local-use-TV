            package com.github.catvod.spider;

            import android.text.TextUtils;
            import android.util.Log;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.merge.Z.C0288h;
            import com.github.catvod.spider.merge.p038m.I;
            import com.github.catvod.spider.merge.p038m.k;
            import com.github.catvod.spider.merge.p038m.l;
            import java.io.ByteArrayInputStream;
            import java.net.URLDecoder;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.Map;
            import java.util.Random;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Danmu extends Spider {
                public static Object[] Danmaku(Map<String, String> map) throws JSONException {
                    Log.d("MapContent", "Map = " + map.toString());
                    Object[] objArr = new Object[3];
                    objArr[0] = 200;
                    objArr[1] = "application/json";
                    String cachedSearchKeyword = getCachedSearchKeyword(map.get("name"));
                    int iD = d(map.get("episode"));
                    String strL = com.github.catvod.spider.merge.p036k.b.l("http://127.0.0.1:5266/danmu/search?keywords=" + cachedSearchKeyword, null);
                    if (strL == null) {
                        strL = "{}";
                    }
                    JSONObject jSONObject = new JSONObject(strL);
                    JSONArray jSONArray = new JSONArray();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        JSONArray jSONArray2 = jSONObject.getJSONArray(itKeys.next());
                        int length = jSONArray2.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject2 = jSONArray2.getJSONObject(i);
                            String string = jSONObject2.getString("vod_name");
                            String string2 = jSONObject2.getString("platform");
                            int i2 = Integer.parseInt(jSONObject2.getString("count"));
                            String str = string + "  •  " + string2 + "  第" + iD + "集  (共" + i2 + "集)";
                            String str2 = "http://127.0.0.1:9978/proxy?do=pushdanmu&site=js&url=vodurl://" + string + "@" + iD + "@" + i2 + "@" + string2;
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("name", str);
                            jSONObject3.put("url", str2);
                            jSONObject3.put("source", string2);
                            jSONArray.put(jSONObject3);
                        }
                    }
                    objArr[2] = new ByteArrayInputStream(filterDanmuResult(jSONArray, map).toString().getBytes());
                    return objArr;
                }

                public static Object[] Danmu(Map<String, String> map) throws JSONException {
                    SpiderDebug.log("开始获取弹幕");
                    Object[] objArr = {200, "application/xml", new ByteArrayInputStream("".getBytes())};
                    String str = map.get("vodName");
                    if (TextUtils.isEmpty(str)) {
                        return objArr;
                    }
                    String realName = getRealName(str);
                    int iD = d(map.get("vodIndex"));
                    boolean z = false;
                    String strA = k.a(k.d("/config.json"));
                    if (!TextUtils.isEmpty(strA) && "彩色".equals(new JSONObject(strA).optString("danmuColor"))) {
                        z = true;
                    }
                    String strB = C0288h.b(realName, iD);
                    if (TextUtils.isEmpty(strB)) {
                        strB = getDanmuFromOK360(realName, iD);
                    }
                    if (TextUtils.isEmpty(strB)) {
                        strB = getDanmuFrom5266(realName, iD);
                    }
                    if (TextUtils.isEmpty(strB)) {
                        strB = getDanmuFrom5266Space(realName, iD);
                    }
                    if (TextUtils.isEmpty(strB)) {
                        I.i("弹幕加载失败");
                        return objArr;
                    }
                    String danmuUrl2 = formatDanmuUrl2(strB);
                    String strUpdateDanmuColors = z ? updateDanmuColors(danmuUrl2) : updateDanmuWhite(danmuUrl2);
                    if (!TextUtils.isEmpty(strUpdateDanmuColors)) {
                        I.i("弹幕加载成功");
                    }
                    l.a("searchvodname", "");
                    objArr[2] = new ByteArrayInputStream(strUpdateDanmuColors.getBytes());
                    return objArr;
                }

                public static Object[] DiyDanmu(Map<String, String> map) {
                    SpiderDebug.log("开始获取弹幕");
                    Object[] objArr = {200, "application/xml", new ByteArrayInputStream("".getBytes())};
                    JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("http://127.0.0.1:9978/media", new HashMap()));
                    String realName = getRealName(jSONObject.optString("title"));
                    String strOptString = jSONObject.optString("artist");
                    String str = !TextUtils.isEmpty(strOptString) ? strOptString : realName;
                    if (TextUtils.isEmpty(realName)) {
                        return objArr;
                    }
                    int iD = d(str);
                    boolean z = false;
                    String strA = k.a(k.d("/config.json"));
                    if (!TextUtils.isEmpty(strA) && "彩色".equals(new JSONObject(strA).optString("danmuColor"))) {
                        z = true;
                    }
                    String strB = C0288h.b(realName, iD);
                    if (TextUtils.isEmpty(strB)) {
                        strB = getDanmuFromOK360(realName, iD);
                    }
                    if (TextUtils.isEmpty(strB)) {
                        strB = getDanmuFrom1314(realName, iD);
                    }
                    if (TextUtils.isEmpty(strB)) {
                        I.i("弹幕加载失败");
                        return objArr;
                    }
                    String danmuUrl2 = formatDanmuUrl2(strB);
                    String strUpdateDanmuColors = z ? updateDanmuColors(danmuUrl2) : updateDanmuWhite(danmuUrl2);
                    if (!TextUtils.isEmpty(strUpdateDanmuColors)) {
                        I.i("弹幕加载成功");
                    }
                    l.a("searchvodname", "");
                    objArr[2] = new ByteArrayInputStream(strUpdateDanmuColors.getBytes());
                    return objArr;
                }

                public static Object[] PushDanmu(Map<String, String> map) {
                    boolean z = false;
                    Object[] objArr = {200, "application/xml", new ByteArrayInputStream("".getBytes())};
                    String strA = k.a(k.d("/config.json"));
                    if (!TextUtils.isEmpty(strA) && "彩色".equals(new JSONObject(strA).optString("danmuColor"))) {
                        z = true;
                    }
                    String str = map.get("site");
                    String strDecode = map.get("url");
                    if (!TextUtils.isEmpty(strDecode) && !strDecode.startsWith("http")) {
                        strDecode = URLDecoder.decode(strDecode);
                    }
                    String strUpdateDanmuColors = "";
                    if ("js".equals(str)) {
                        String danmuUrl2 = formatDanmuUrl2(strDecode);
                        strUpdateDanmuColors = z ? updateDanmuColors(danmuUrl2) : updateDanmuWhite(danmuUrl2);
                        if (TextUtils.isEmpty(strUpdateDanmuColors)) {
                            I.i("弹幕加载失败");
                        } else {
                            I.i("弹幕加载成功");
                        }
                    }
                    l.a("searchvodname", "");
                    objArr[2] = new ByteArrayInputStream(strUpdateDanmuColors.getBytes());
                    return objArr;
                }

                public static int d(String str) {
                    if (str != null && !str.isEmpty()) {
                        String strReplaceAll = str.replaceAll("\\[.*?\\]", "");
                        Matcher matcher = Pattern.compile("第(\\d+)[集期话]").matcher(strReplaceAll);
                        if (matcher.find()) {
                            return Integer.parseInt(matcher.group(1));
                        }
                        if (strReplaceAll.contains("S") && strReplaceAll.contains("E")) {
                            Matcher matcher2 = Pattern.compile("S\\d+E(\\d{2,3})").matcher(strReplaceAll);
                            if (matcher2.find()) {
                                return Integer.parseInt(matcher2.group(1));
                            }
                        } else {
                            Matcher matcher3 = Pattern.compile("·E(\\d+)·").matcher(strReplaceAll);
                            if (matcher3.find()) {
                                return Integer.parseInt(matcher3.group(1));
                            }
                            Matcher matcher4 = Pattern.compile("(\\d{4})[-._]?(\\d{2})[-._]?(\\d{2})").matcher(strReplaceAll);
                            if (matcher4.find()) {
                                return Integer.parseInt(matcher4.group(1) + matcher4.group(2) + matcher4.group(3));
                            }
                            Matcher matcher5 = Pattern.compile("(\\d+)([a-zA-Z]*|(?:\\s+.*)?)").matcher(strReplaceAll.split("\\.")[0]);
                            if (matcher5.find()) {
                                return Integer.parseInt(matcher5.group(1));
                            }
                        }
                    }
                    return 1;
                }

                public static JSONArray filterDanmuResult(JSONArray jSONArray, Map<String, String> map) {
                    int iIndexOf;
                    if (jSONArray == null || jSONArray.length() == 0 || map == null) {
                        return jSONArray;
                    }
                    String strB = l.b("searchvodname");
                    if (strB == null || strB.length() <= 0) {
                        strB = map.get("name");
                    }
                    if (strB == null || strB.length() == 0) {
                        return jSONArray;
                    }
                    try {
                        String strB2 = l.b("danmakucache");
                        if (strB2 == null || strB2.length() == 0) {
                            strB2 = "{}";
                        }
                        String strOptString = new JSONObject(strB2).optString(strB);
                        boolean z = false;
                        if (strOptString == null || strOptString.length() == 0) {
                            z = true;
                            strOptString = strB;
                        }
                        JSONArray jSONArray2 = new JSONArray();
                        JSONArray jSONArray3 = new JSONArray();
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String strOptString2 = jSONObject.optString("name");
                            boolean zContains = false;
                            if (z && strOptString2 != null && (iIndexOf = strOptString2.indexOf("  •")) != -1) {
                                zContains = strOptString2.substring(0, iIndexOf).equals(strOptString);
                            } else if (strOptString2 != null) {
                                zContains = strOptString2.contains(strOptString);
                            }
                            if (zContains) {
                                jSONArray2.put(jSONObject);
                            } else {
                                jSONArray3.put(jSONObject);
                            }
                        }
                        jSONArray = mergeArrays(jSONArray2, jSONArray3);
                        return jSONArray;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return jSONArray;
                    }
                }

                public static String formatDanmuUrl(String str) {
                    if (str == null || str.length() == 0) {
                        return "";
                    }
                    HashMap map = new HashMap();
                    String strL = com.github.catvod.spider.merge.p036k.b.l("https://danmu.huaqi.pro/?url=" + str, map);
                    if (strL != null && strL.length() > 0 && strL.startsWith("{") && strL.contains("\"code\":23")) {
                        return strL;
                    }
                    String strL2 = com.github.catvod.spider.merge.p036k.b.l("https://dmku.hls.one/?ac=dm&url=" + str, map);
                    if (strL2 != null && strL2.length() > 0 && strL2.startsWith("{") && strL2.contains("\"code\":23")) {
                        return strL2;
                    }
                    String strL3 = com.github.catvod.spider.merge.p036k.b.l("https://danmu.zxz.ee/?type=json&id=" + str, map);
                    if (strL3 != null && strL3.length() > 0 && strL3.startsWith("{") && strL3.contains("\"code\":23")) {
                        return strL3;
                    }
                    String strL4 = com.github.catvod.spider.merge.p036k.b.l("https://dm.ruyijx.com?ac=dm&url=" + str, map);
                    return (strL4 == null || strL4.length() <= 0 || !strL4.startsWith("{") || !strL4.contains("\"code\":23")) ? "" : strL4;
                }

                public static String formatDanmuUrl2(String str) {
                    if (str == null || str.length() == 0) {
                        return "";
                    }
                    if (str.startsWith("<?xml version=\"1.0\" encoding=\"UTF-8\"?>")) {
                        return str;
                    }
                    if (str.startsWith("http")) {
                        return com.github.catvod.spider.merge.p036k.b.l("http://127.0.0.1:5266/danmu/get?url=" + str + "&format=xml", new HashMap());
                    }
                    if (str.startsWith("vodid://")) {
                        String[] strArrSplit = str.substring("vodid://".length()).split("@");
                        return com.github.catvod.spider.merge.p036k.b.l("http://127.0.0.1:5266/danmu/get?url=" + strArrSplit[0] + "&platform=" + strArrSplit[1] + "&format=xml", new HashMap());
                    }
                    if (!str.startsWith("vodurl://")) {
                        return "";
                    }
                    String[] strArrSplit2 = str.substring("vodurl://".length()).split("@");
                    String str2 = strArrSplit2[0];
                    String str3 = strArrSplit2[1];
                    String str4 = strArrSplit2[2];
                    String str5 = strArrSplit2[3];
                    processDanmuRequest(str2, str5);
                    return com.github.catvod.spider.merge.p036k.b.l("http://127.0.0.1:5266/danmu/auto?name=" + str2 + "&episode=" + str3 + "&total=" + str4 + "&platform=" + str5 + "&format=xml", new HashMap());
                }

                public static String generateCombinedRGB() {
                    String[] strArr = {"16711680", "16776960", "65280", "255", "16711935", "8388736", "16753920", "65535", "16777215", "16761087", "16777087", "8978431", "6527999", "16744447", "16756735", "8454143", "16724787", "16777215", "16752723", "16776951", "10000639", "5729279", "16645625", "16185078", "12334518", "13882321", "16777215", "16209488", "16772810", "16766758", "16777014", "16772362", "16773119", "14410239", "11835903", "16777215"};
                    return strArr[new Random().nextInt(strArr.length)];
                }

                public static String generateCombinedWhite() {
                    String[] strArr = {"16777215", "16777215", "16777215", "16777215", "16777215", "16777215", "16777215", "16777215", "16777215", "16777215", "16777215", "16777215", "16777215", "16777215", "16777215", "16711680", "16776960", "255", "65280", "8388736"};
                    return strArr[new Random().nextInt(strArr.length)];
                }

                public static String getCachedSearchKeyword(String str) {
                    if (str == null || str.length() == 0) {
                        return str;
                    }
                    try {
                        String strB = l.b("searchvodname");
                        if (strB != null && strB.length() > 0) {
                            return strB;
                        }
                        String strB2 = l.b("danmakucache");
                        if (strB2 == null || strB2.length() == 0) {
                            strB2 = "{}";
                        }
                        String strOptString = new JSONObject(strB2).optString(str);
                        if (strOptString == null || strOptString.length() == 0) {
                            return str;
                        }
                        int iIndexOf = strOptString.indexOf("  •");
                        return iIndexOf != -1 ? strOptString.substring(0, iIndexOf) : strOptString;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return str;
                    }
                }

                public static String getDanmuFrom5266(String str, int i) {
                    try {
                        String strK = com.github.catvod.spider.merge.p036k.b.k("http://127.0.0.1:5266/danmu/auto?name=" + URLEncoder.encode(str, "UTF-8") + "&episode=" + i + "&format=xml");
                        if (TextUtils.isEmpty(strK)) {
                            return "";
                        }
                        return (strK.indexOf("<d") < 0 || strK.indexOf("</d>") < 0) ? "" : strK;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                public static String getDanmuFrom5266Space(String str, int i) throws JSONException {
                    try {
                        String strK = com.github.catvod.spider.merge.p036k.b.k("http://127.0.0.1:5266/danmu/auto?name=" + URLEncoder.encode(getOriginalVideoName(str), "UTF-8") + "&episode=" + i + "&format=xml");
                        if (TextUtils.isEmpty(strK)) {
                            return "";
                        }
                        return (strK.indexOf("<d") < 0 || strK.indexOf("</d>") < 0) ? "" : strK;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                public static String getDanmuFromOK360(String str, int i) {
                    JSONObject jSONObjectOptJSONObject;
                    JSONObject jSONObjectOptJSONObject2;
                    JSONArray jSONArrayOptJSONArray;
                    JSONObject jSONObjectOptJSONObject3;
                    int iIndexOf;
                    int iIndexOf2;
                    int iIndexOf3;
                    int iIndexOf4;
                    try {
                        String strK = com.github.catvod.spider.merge.p036k.b.k("http://127.0.0.1:9978/media");
                        if (TextUtils.isEmpty(strK) || !strK.startsWith("{")) {
                            return "";
                        }
                        long jOptLong = new JSONObject(strK).optLong("duration");
                        if (jOptLong == 0) {
                            return "";
                        }
                        long j = (jOptLong / 1000) / 60;
                        String str2 = j < 30 ? "动漫" : j < 70 ? "电视剧" : "电影";
                        String strK2 = com.github.catvod.spider.merge.p036k.b.k(String.format("https://api.so.360kan.com/index?force_v=1&kw=%s&from=&pageno=1&v_ap=1&tab=all", URLEncoder.encode(str, "UTF-8")));
                        if (TextUtils.isEmpty(strK2) || (jSONObjectOptJSONObject = new JSONObject(strK2).optJSONObject("data")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("longData")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("rows")) == null || jSONArrayOptJSONArray.length() == 0) {
                            return "";
                        }
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                            JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(i2);
                            String strOptString = jSONObjectOptJSONObject4.optString("titleTxt");
                            if ((TextUtils.isEmpty(strOptString) || strOptString.contains(str)) && str2.equals(jSONObjectOptJSONObject4.optString("cat_name"))) {
                                String strOptString2 = "";
                                if (str2.equals("电影")) {
                                    JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("playlinks");
                                    if (jSONObjectOptJSONObject5 != null) {
                                        String strOptString3 = jSONObjectOptJSONObject5.optString("qq");
                                        if (TextUtils.isEmpty(strOptString3)) {
                                            String strOptString4 = jSONObjectOptJSONObject5.optString("qiyi");
                                            if (TextUtils.isEmpty(strOptString4)) {
                                                String strOptString5 = jSONObjectOptJSONObject5.optString("youku");
                                                if (TextUtils.isEmpty(strOptString5)) {
                                                    String strOptString6 = jSONObjectOptJSONObject5.optString("imgo");
                                                    if (!TextUtils.isEmpty(strOptString6)) {
                                                        strOptString2 = strOptString6;
                                                    }
                                                } else {
                                                    strOptString2 = strOptString5;
                                                }
                                            } else {
                                                strOptString2 = strOptString4;
                                            }
                                        } else {
                                            strOptString2 = strOptString3;
                                        }
                                    }
                                } else {
                                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject4.optJSONArray("seriesPlaylinks");
                                    if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() == 0) {
                                        return "";
                                    }
                                    int i3 = (i <= 0 ? 0 : i) - 1;
                                    if (i3 < 0 || i3 >= jSONArrayOptJSONArray2.length() || (jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i3)) == null) {
                                        return "";
                                    }
                                    strOptString2 = jSONObjectOptJSONObject3.optString("url");
                                }
                                if (TextUtils.isEmpty(strOptString2)) {
                                    return "";
                                }
                                if (strOptString2.startsWith("https://v.qq.com/") && strOptString2.contains(".html") && (iIndexOf4 = strOptString2.indexOf(".html")) != -1) {
                                    strOptString2 = strOptString2.substring(0, ".html".length() + iIndexOf4);
                                } else if (strOptString2.startsWith("https://www.iqiyi.com/") && strOptString2.contains(".html") && (iIndexOf3 = strOptString2.indexOf(".html")) != -1) {
                                    strOptString2 = strOptString2.substring(0, ".html".length() + iIndexOf3);
                                } else if (strOptString2.startsWith("http://www.mgtv.com/") && strOptString2.contains(".html") && (iIndexOf2 = strOptString2.indexOf(".html")) != -1) {
                                    strOptString2 = strOptString2.substring(0, ".html".length() + iIndexOf2);
                                } else if (strOptString2.startsWith("https://v.youku.com") && (iIndexOf = strOptString2.indexOf("vid=")) != -1) {
                                    int i4 = iIndexOf + 4;
                                    int iIndexOf5 = strOptString2.indexOf("&", i4);
                                    if (iIndexOf5 == -1) {
                                        iIndexOf5 = strOptString2.length();
                                    }
                                    String strSubstring = strOptString2.substring(i4, iIndexOf5);
                                    if (!TextUtils.isEmpty(strSubstring)) {
                                        strOptString2 = "https://v.youku.com/v_show/id_" + strSubstring + ".html";
                                    }
                                }
                                return strOptString2;
                            }
                        }
                        return "";
                    } catch (Exception e) {
                        SpiderDebug.log(e.getMessage());
                        e.printStackTrace();
                        return "";
                    }
                }

                private static String getOriginalVideoName(String str) throws JSONException {
                    String strB = l.b("danmuvodname");
                    if (TextUtils.isEmpty(strB)) {
                        return strB;
                    }
                    String strB2 = l.b("searchvodname");
                    if (!TextUtils.isEmpty(strB2) && !"获取视频名称失败".equals(strB2)) {
                        String strB3 = l.b("danmucache");
                        if (TextUtils.isEmpty(strB3)) {
                            strB3 = "{}";
                        }
                        JSONObject jSONObject = new JSONObject(strB3);
                        if (!jSONObject.has(strB)) {
                            jSONObject.put(strB, strB2);
                        }
                        if (jSONObject.length() > 20) {
                            Iterator<String> itKeys = jSONObject.keys();
                            ArrayList arrayList = new ArrayList();
                            while (itKeys.hasNext()) {
                                arrayList.add(itKeys.next());
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            for (int size = arrayList.size() - 20; size < arrayList.size(); size++) {
                                String str2 = (String) arrayList.get(size);
                                jSONObject2.put(str2, jSONObject.getString(str2));
                            }
                            jSONObject = jSONObject2;
                        }
                        l.a("danmucache", jSONObject.toString());
                        l.a("searchvodname", "");
                    }
                    String strB4 = l.b("danmucache");
                    if (TextUtils.isEmpty(strB4)) {
                        return strB;
                    }
                    String strOptString = new JSONObject(strB4).optString(strB);
                    return !TextUtils.isEmpty(strOptString) ? strOptString : strB;
                }

                public static String getRealName(String str) {
                    return Pattern.compile("[（(【<][臻真]彩[）)】>]").matcher(str).replaceAll("").trim();
                }

                public static JSONArray mergeArrays(JSONArray jSONArray, JSONArray jSONArray2) {
                    JSONArray jSONArray3 = new JSONArray();
                    if (jSONArray != null) {
                        for (int i = 0; i < jSONArray.length(); i++) {
                            Object objOpt = jSONArray.opt(i);
                            if (objOpt != null) {
                                jSONArray3.put(objOpt);
                            }
                        }
                    }
                    if (jSONArray2 != null) {
                        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                            Object objOpt2 = jSONArray2.opt(i2);
                            if (objOpt2 != null) {
                                jSONArray3.put(objOpt2);
                            }
                        }
                    }
                    return jSONArray3;
                }

                public static void processDanmuRequest(String str, String str2) {
                    if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
                        return;
                    }
                    try {
                        String str3 = str + "  •  " + str2;
                        String strL = com.github.catvod.spider.merge.p036k.b.l("http://127.0.0.1:9978/media", new HashMap());
                        if (strL == null || strL.length() == 0) {
                            strL = "{}";
                        }
                        String strOptString = new JSONObject(strL).optString("title");
                        if (strOptString == null || strOptString.length() == 0) {
                            return;
                        }
                        String strB = l.b("danmakucache");
                        if (strB == null || strB.length() == 0) {
                            strB = "{}";
                        }
                        JSONObject jSONObject = new JSONObject(strB);
                        jSONObject.put(strOptString, str3);
                        if (jSONObject.length() > 20) {
                            Iterator<String> itKeys = jSONObject.keys();
                            ArrayList arrayList = new ArrayList();
                            while (itKeys.hasNext()) {
                                arrayList.add(itKeys.next());
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            for (int size = arrayList.size() - 20; size < arrayList.size(); size++) {
                                String str4 = (String) arrayList.get(size);
                                jSONObject2.put(str4, jSONObject.getString(str4));
                            }
                            jSONObject = jSONObject2;
                        }
                        l.a("danmakucache", jSONObject.toString());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                public static String updateDanmuColors(String str) {
                    if (str == null || str.length() == 0) {
                        return str;
                    }
                    StringBuilder sb = new StringBuilder();
                    int i = 0;
                    while (true) {
                        int iIndexOf = str.indexOf("<d p=\"", i);
                        if (iIndexOf < 0) {
                            sb.append(str.substring(i));
                            return sb.toString();
                        }
                        int iIndexOf2 = str.indexOf("\">", iIndexOf);
                        if (iIndexOf2 <= 0) {
                            sb.append(str.substring(i));
                            return sb.toString();
                        }
                        sb.append(str.substring(i, iIndexOf));
                        String[] strArrSplit = str.substring(iIndexOf + 6, iIndexOf2).split(",");
                        if (strArrSplit.length < 4) {
                            sb.append("<d p=\"");
                            sb.append(strArrSplit);
                            sb.append("\">");
                            i = iIndexOf2 + 2;
                        } else {
                            strArrSplit[3] = generateCombinedRGB();
                            sb.append("<d p=\"");
                            sb.append(strArrSplit[0]);
                            for (int i2 = 1; i2 < strArrSplit.length; i2++) {
                                sb.append(",");
                                sb.append(strArrSplit[i2]);
                            }
                            sb.append("\">");
                            i = iIndexOf2 + 2;
                        }
                    }
                }

                public static String updateDanmuWhite(String str) {
                    if (str == null || str.length() == 0) {
                        return str;
                    }
                    StringBuilder sb = new StringBuilder();
                    int i = 0;
                    while (true) {
                        int iIndexOf = str.indexOf("<d p=\"", i);
                        if (iIndexOf < 0) {
                            sb.append(str.substring(i));
                            return sb.toString();
                        }
                        int iIndexOf2 = str.indexOf("\">", iIndexOf);
                        if (iIndexOf2 <= 0) {
                            sb.append(str.substring(i));
                            return sb.toString();
                        }
                        sb.append(str.substring(i, iIndexOf));
                        String[] strArrSplit = str.substring(iIndexOf + 6, iIndexOf2).split(",");
                        if (strArrSplit.length < 4) {
                            sb.append("<d p=\"");
                            sb.append(strArrSplit);
                            sb.append("\">");
                            i = iIndexOf2 + 2;
                        } else {
                            strArrSplit[3] = generateCombinedWhite();
                            sb.append("<d p=\"");
                            sb.append(strArrSplit[0]);
                            for (int i2 = 1; i2 < strArrSplit.length; i2++) {
                                sb.append(",");
                                sb.append(strArrSplit[i2]);
                            }
                            sb.append("\">");
                            i = iIndexOf2 + 2;
                        }
                    }
                }
            }
