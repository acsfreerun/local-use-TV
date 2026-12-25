            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.merge.p027b.k;
            import com.github.catvod.spider.merge.p027b.v;
            import java.io.ByteArrayInputStream;
            import java.text.SimpleDateFormat;
            import java.util.ArrayList;
            import java.util.Date;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Locale;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class ACFun extends Spider {
                public static HashMap b() {
                    HashMap mapB = v.b("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    mapB.put("Referer", "https://www.acfun.cn/");
                    return mapB;
                }

                public static Object[] proxy(Map<String, String> map) {
                    JSONArray jSONArrayOptJSONArray;
                    SpiderDebug.log("开始获取弹幕");
                    Object[] objArr = {200, "application/xml", new ByteArrayInputStream("".getBytes())};
                    try {
                        String str = map.get("Id");
                        if (TextUtils.isEmpty(str)) {
                            return objArr;
                        }
                        HashMap map2 = new HashMap();
                        map2.put("resourceId", str);
                        map2.put("resourceType", "9");
                        map2.put("enableAdvanced", "true");
                        map2.put("pcursor", "1");
                        map2.put("count", "200");
                        map2.put("sortType", "1");
                        map2.put("asc", "false");
                        String strA = com.github.catvod.spider.merge.p036k.b.g("https://www.acfun.cn/rest/pc-direct/new-danmaku/list", map2, b()).a();
                        if (TextUtils.isEmpty(strA) || (jSONArrayOptJSONArray = new JSONObject(strA).optJSONArray("danmakus")) == null || jSONArrayOptJSONArray.length() == 0) {
                            return objArr;
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<i>\n");
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject != null) {
                                String strOptString = jSONObjectOptJSONObject.optString("body");
                                if (!TextUtils.isEmpty(strOptString)) {
                                    sb.append("<d p=\"" + Float.toString(jSONObjectOptJSONObject.optLong("position") / 1000.0f) + "," + jSONObjectOptJSONObject.optInt("mode", 1) + ",25," + Integer.toString(jSONObjectOptJSONObject.optInt("color")) + "\">" + strOptString + "</d>\n");
                                }
                            }
                        }
                        sb.append("</i>");
                        objArr[2] = new ByteArrayInputStream(sb.toString().getBytes());
                    } catch (Throwable unused) {
                    }
                    return objArr;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap map) {
                    HashMap map2 = new HashMap();
                    map2.put("sortField", "rankScore");
                    map2.put("channelId", str);
                    map2.put("page", str2);
                    String strA = com.github.catvod.spider.merge.p036k.b.g("https://www.acfun.cn/rest/pc-direct/channel/resource/query/match", map2, b()).a();
                    ArrayList arrayList = new ArrayList();
                    if (TextUtils.isEmpty(strA)) {
                        return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(strA);
                        if (jSONObject.optInt("result") != 0) {
                            return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("feed");
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null) {
                                    String strOptString = jSONObjectOptJSONObject.optString("dougaId");
                                    String strOptString2 = jSONObjectOptJSONObject.optString("title");
                                    String strOptString3 = jSONObjectOptJSONObject.optString("coverUrl");
                                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("user");
                                        k.b(strOptString, strOptString2, strOptString3, "播放：" + (jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("fanCount") : ""), arrayList);
                                    }
                                }
                            }
                        }
                        return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }

                public String detailContent(List list) {
                    int iIndexOf;
                    int iIndexOf2;
                    String strSubstring;
                    String str = (String) list.get(0);
                    String strL = com.github.catvod.spider.merge.p036k.b.l("https://www.acfun.cn/v/ac" + str, b());
                    if (!TextUtils.isEmpty(strL) && (iIndexOf = strL.indexOf("window.videoInfo")) >= 0 && (iIndexOf2 = strL.indexOf(123, iIndexOf)) >= 0) {
                        int i = 0;
                        int i2 = iIndexOf2 + 1;
                        boolean z = false;
                        while (true) {
                            if (i2 >= strL.length()) {
                                strSubstring = "";
                                break;
                            }
                            char cCharAt = strL.charAt(i2);
                            if (z) {
                                if (cCharAt == '\\') {
                                    i2++;
                                } else if (cCharAt == '\"') {
                                    z = false;
                                }
                            } else if (cCharAt == '\"') {
                                z = true;
                            } else if (cCharAt == '{') {
                                i++;
                            } else if (cCharAt != '}') {
                                continue;
                            } else {
                                if (i == 0) {
                                    strSubstring = strL.substring(iIndexOf2, i2 + 1);
                                    break;
                                }
                                i--;
                            }
                            i2++;
                        }
                        if (TextUtils.isEmpty(strSubstring)) {
                            return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                        }
                        com.github.catvod.spider.merge.p028c.e eVarS = com.github.catvod.spider.merge.p028c.e.s(str);
                        try {
                            JSONObject jSONObject = new JSONObject(strSubstring);
                            eVarS.k(jSONObject.optString("title"));
                            eVarS.l(jSONObject.optString("coverUrl"));
                            Object objOpt = jSONObject.opt("description");
                            eVarS.h((objOpt == null || objOpt == JSONObject.NULL) ? "" : objOpt.toString());
                            long jOptLong = jSONObject.optLong("createTimeMillis");
                            if (jOptLong > 0) {
                                eVarS.q(new SimpleDateFormat("yyyy", Locale.ENGLISH).format(new Date(jOptLong)));
                            }
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("user");
                            if (jSONObjectOptJSONObject != null) {
                                eVarS.f(jSONObjectOptJSONObject.optString("name"));
                                eVarS.g(jSONObjectOptJSONObject.optString("ipLocation"));
                            }
                            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("channel");
                            if (jSONObjectOptJSONObject2 != null) {
                                eVarS.e(jSONObjectOptJSONObject2.optString("name"));
                            }
                            String strOptString = jSONObject.optString("title");
                            String strOptString2 = jSONObject.optString("currentVideoId");
                            if (TextUtils.isEmpty(str)) {
                                return com.github.catvod.spider.merge.p028c.c.m(eVarS);
                            }
                            eVarS.m("ACFun");
                            eVarS.n(strOptString + "$" + str + "|" + strOptString2);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        String strM = com.github.catvod.spider.merge.p028c.c.m(eVarS);
                        com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(strM);
                        return strM;
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                }

                public String homeContent(boolean z) throws JSONException {
                    JSONArray jSONArray = new JSONArray();
                    String strL = com.github.catvod.spider.merge.p036k.b.l("https://www.acfun.cn/rest/pc-direct/page/queryNavigators", b());
                    if (TextUtils.isEmpty(strL)) {
                        JSONObject jSONObject = new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("class", jSONArray);
                        jSONObject2.put("filters", jSONObject);
                        return jSONObject2.toString();
                    }
                    try {
                        JSONObject jSONObject3 = new JSONObject(strL);
                        if (jSONObject3.optInt("code") != 200) {
                            JSONObject jSONObject4 = new JSONObject();
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("class", jSONArray);
                            jSONObject5.put("filters", jSONObject4);
                            return jSONObject5.toString();
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("data");
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null) {
                                    int iOptInt = jSONObjectOptJSONObject.optInt("cid");
                                    String strOptString = jSONObjectOptJSONObject.optString("navName");
                                    if (!TextUtils.isEmpty(strOptString)) {
                                        JSONObject jSONObject6 = new JSONObject();
                                        jSONObject6.put("type_id", String.valueOf(iOptInt));
                                        jSONObject6.put("type_name", strOptString);
                                        jSONArray.put(jSONObject6);
                                    }
                                }
                            }
                        }
                        JSONObject jSONObject7 = new JSONObject();
                        JSONObject jSONObject8 = new JSONObject();
                        jSONObject8.put("class", jSONArray);
                        jSONObject8.put("filters", jSONObject7);
                        return jSONObject8.toString();
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }

                public String homeVideoContent() {
                    ArrayList arrayList = new ArrayList();
                    try {
                        String strL = com.github.catvod.spider.merge.p036k.b.l("https://www.acfun.cn/rest/pc-direct/rank/channel?channelId=&subChannelId=&rankLimit=30&rankPeriod=DAY", b());
                        if (TextUtils.isEmpty(strL)) {
                            return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                        }
                        JSONObject jSONObject = new JSONObject(strL);
                        if (jSONObject.optInt("result") != 0) {
                            return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rankList");
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null) {
                                    String strOptString = jSONObjectOptJSONObject.optString("dougaId");
                                    String strOptString2 = jSONObjectOptJSONObject.optString("contentTitle");
                                    String strOptString3 = jSONObjectOptJSONObject.optString("coverUrl");
                                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("user");
                                        k.b(strOptString, strOptString2, strOptString3, "播放：" + (jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("fanCount") : ""), arrayList);
                                    }
                                }
                            }
                        }
                        return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                    } catch (Throwable th) {
                        th.printStackTrace();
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

                public String playerContent$EasyParse(String str, String str2, List list) {
                    JSONArray jSONArrayOptJSONArray;
                    JSONObject jSONObjectOptJSONObject;
                    JSONArray jSONArrayOptJSONArray2;
                    HashMap map = new HashMap();
                    String[] strArrSplit = str2.split("\\|");
                    String str3 = strArrSplit[0];
                    String str4 = strArrSplit.length > 1 ? strArrSplit[1] : str3;
                    map.put("resourceId", str3);
                    map.put("resourceType", "2");
                    String strA = com.github.catvod.spider.merge.p036k.b.g("https://www.acfun.cn/rest/pc-direct/play/playInfo/ksPlayJson", map, b()).a();
                    if (TextUtils.isEmpty(strA)) {
                        return "";
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(strA);
                        if (jSONObject.optInt("result") != 0) {
                            return "";
                        }
                        String strOptString = jSONObject.optJSONObject("playInfo").optString("ksPlayJson");
                        if (TextUtils.isEmpty(strOptString) || (jSONArrayOptJSONArray = new JSONObject(strOptString).optJSONArray("adaptationSet")) == null || jSONArrayOptJSONArray.length() == 0 || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("representation")) == null || jSONArrayOptJSONArray2.length() == 0) {
                            return "";
                        }
                        JSONArray jSONArray = new JSONArray();
                        for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i);
                            if (jSONObjectOptJSONObject2 != null) {
                                String strOptString2 = jSONObjectOptJSONObject2.optString("qualityType");
                                JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("backupUrl");
                                String strOptString3 = "";
                                if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                                    strOptString3 = jSONArrayOptJSONArray3.optString(0);
                                }
                                if (!TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3)) {
                                    jSONArray.put(strOptString2);
                                    jSONArray.put(strOptString3);
                                }
                            }
                        }
                        if (jSONArray.length() == 0) {
                            return "";
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("parse", 0);
                        jSONObject2.put("url", jSONArray);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("Referer", "https://www.acfun.cn/");
                        jSONObject3.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        jSONObject2.put("header", jSONObject3);
                        jSONObject2.put("danmaku", Proxy.getUrl() + "?do=acfun&Id=" + str4);
                        return jSONObject2.toString();
                    } catch (Throwable unused) {
                        return "";
                    }
                }

                public String searchContent(String str, boolean z) {
                    return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                }
            }
