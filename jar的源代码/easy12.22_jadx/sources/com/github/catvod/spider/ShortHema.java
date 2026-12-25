            package com.github.catvod.spider;

            import android.content.Context;
            import android.os.Build;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.k;
            import com.github.catvod.spider.merge.p027b.u;
            import java.util.ArrayList;
            import java.util.Collections;
            import java.util.HashMap;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class ShortHema extends Spider {
                public static String a(Object obj) {
                    if (obj instanceof String) {
                        String str = (String) obj;
                        return str.startsWith("http") ? str : "";
                    }
                    if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        for (int i = 0; i < jSONArray.length(); i++) {
                            String strOptString = jSONArray.optString(i);
                            if (strOptString.startsWith("http")) {
                                return strOptString;
                            }
                        }
                    }
                    return "";
                }

                public static ArrayList b(JSONArray jSONArray) throws JSONException {
                    ArrayList arrayList = new ArrayList();
                    if (jSONArray == null) {
                        return arrayList;
                    }
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        String strOptString = jSONObject.optString("bookId");
                        String strOptString2 = jSONObject.optString("bookName");
                        String strOptString3 = jSONObject.optString("coverWap");
                        String strOptString4 = jSONObject.optString("finishStatusCn");
                        if (!TextUtils.isEmpty(jSONObject.optString("updateNum"))) {
                            StringBuilder sbA = k.a(strOptString4, "/");
                            sbA.append(jSONObject.optString("updateNum"));
                            sbA.append("集");
                            strOptString4 = sbA.toString();
                        }
                        String strOptString5 = jSONObject.optString("videoStarsNum");
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e(strOptString, strOptString2, strOptString3, strOptString4);
                        if (!TextUtils.isEmpty(strOptString5)) {
                            eVar.q(strOptString5 + "分");
                        }
                        arrayList.add(eVar);
                    }
                    return arrayList;
                }

                public static ArrayList c(JSONObject jSONObject) {
                    JSONArray jSONArrayOptJSONArray;
                    JSONArray jSONArrayOptJSONArray2;
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("columnData");
                    if (jSONArrayOptJSONArray3 != null) {
                        for (int i = 0; i < jSONArrayOptJSONArray3.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray3.optJSONObject(i);
                            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("videoData")) != null) {
                                arrayList.addAll(b(jSONArrayOptJSONArray2));
                            }
                        }
                    }
                    if (arrayList.isEmpty() && (jSONArrayOptJSONArray = jSONObject.optJSONArray("videoData")) != null) {
                        arrayList.addAll(b(jSONArrayOptJSONArray));
                    }
                    return arrayList;
                }

                public static String d(Object obj, String str) {
                    if (obj == null) {
                        return "";
                    }
                    if (obj instanceof String) {
                        String str2 = (String) obj;
                        return str2.startsWith("http") ? str2 : "";
                    }
                    if (!(obj instanceof JSONObject)) {
                        return "";
                    }
                    JSONObject jSONObject = (JSONObject) obj;
                    if (!TextUtils.isEmpty(str) && jSONObject.has(str)) {
                        String strA = a(jSONObject.get(str));
                        if (!TextUtils.isEmpty(strA)) {
                            return strA;
                        }
                    }
                    String strOptString = jSONObject.optString("mp4Url");
                    if (strOptString.startsWith("http")) {
                        return strOptString;
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("mp4SwitchUrl");
                    if (jSONArrayOptJSONArray != null) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            String strOptString2 = jSONArrayOptJSONArray.optString(i);
                            if (strOptString2.startsWith("http")) {
                                return strOptString2;
                            }
                        }
                    }
                    JSONArray jSONArrayNames = jSONObject.names();
                    if (jSONArrayNames != null) {
                        for (int i2 = 0; i2 < jSONArrayNames.length(); i2++) {
                            String strA2 = a(jSONObject.get(jSONArrayNames.optString(i2)));
                            if (!TextUtils.isEmpty(strA2)) {
                                return strA2;
                            }
                        }
                    }
                    return "";
                }

                /* JADX WARN: Code duplicated, block: B:11:0x002e  */
                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws Exception {
                    int i;
                    int i2 = Integer.parseInt(str);
                    if (map == null || !map.containsKey("class")) {
                        i = 0;
                    } else {
                        String str3 = map.get("class");
                        if (TextUtils.isEmpty(str3) || !str3.contains("@")) {
                            i = 0;
                        } else {
                            i = Integer.parseInt(str3.split("@")[0]);
                        }
                    }
                    int i3 = Integer.parseInt(str2);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("recSwitch", true);
                    jSONObject.put("pageFlag", i3 > 1 ? String.valueOf(i3 - 1) : "");
                    jSONObject.put("theaterSubscriptSwitch", true);
                    jSONObject.put("channelGroupId", i2);
                    if (i > 0) {
                        jSONObject.put("channelId", i);
                    }
                    JSONObject jSONObjectB1 = com.github.catvod.spider.merge.J.b.b1("/free-video-portal/portal/1125", jSONObject, false);
                    ArrayList arrayListC = c(jSONObjectB1);
                    int i4 = jSONObjectB1.optBoolean("hasMore", arrayListC.size() >= 18) ? i3 + 1 : i3;
                    return com.github.catvod.spider.merge.p028c.c.e().w(arrayListC).i(i3, i4, 18, i4 * 18).toString();
                }

                public String detailContent(List<String> list) throws Exception {
                    String str = list.get(0);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("bookId", str);
                    jSONObject.put("needNextChapter", 0);
                    jSONObject.put("isNeedAlias", "");
                    jSONObject.put("bookAlias", "");
                    jSONObject.put("resolutionRate", "1080P");
                    JSONObject jSONObjectB1 = com.github.catvod.spider.merge.J.b.b1("/free-video-portal/portal/1131", jSONObject, false);
                    JSONObject jSONObjectOptJSONObject = jSONObjectB1.optJSONObject("videoInfo");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = jSONObjectB1;
                    }
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e(str, jSONObjectOptJSONObject.optString("bookName"), jSONObjectOptJSONObject.optString("coverWap"));
                    eVar.o(jSONObjectOptJSONObject.optString("finishStatusCn"));
                    eVar.h(jSONObjectOptJSONObject.optString("introduction"));
                    eVar.f(jSONObjectOptJSONObject.optString("protagonist"));
                    JSONArray jSONArrayOptJSONArray = jSONObjectB1.optJSONArray("chapterList");
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("chapterList");
                    }
                    if (jSONArrayOptJSONArray == null) {
                        return com.github.catvod.spider.merge.p028c.c.m(eVar);
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                        String strOptString = jSONObject2.optString("chapterName");
                        String strA = u.a(str, "@", jSONObject2.optString("chapterId"));
                        arrayList.add(strOptString + "$" + strA);
                        arrayList2.add(strOptString + "$" + strA);
                        arrayList3.add(strOptString + "$" + strA);
                    }
                    eVar.m("河马");
                    eVar.n(TextUtils.join("#", arrayList) + "$$$" + TextUtils.join("#", arrayList2) + "$$$" + TextUtils.join("#", arrayList3));
                    return com.github.catvod.spider.merge.p028c.c.m(eVar);
                }

                public String homeContent(boolean z) throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("recSwitch", true);
                    jSONObject.put("pageFlag", "");
                    jSONObject.put("theaterSubscriptSwitch", true);
                    JSONObject jSONObjectB1 = com.github.catvod.spider.merge.J.b.b1("/free-video-portal/portal/1125", jSONObject, false);
                    ArrayList arrayList = new ArrayList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ArrayList arrayList2 = new ArrayList();
                    JSONArray jSONArrayOptJSONArray = jSONObjectB1.optJSONArray("channelGroupData");
                    if (jSONArrayOptJSONArray != null) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                            String strValueOf = String.valueOf(jSONObject2.optInt("channelGroupId"));
                            String strOptString = jSONObject2.optString("channelGroupName");
                            if ("全部".equals(strOptString)) {
                                strOptString = "推荐";
                            }
                            arrayList.add(new com.github.catvod.spider.merge.p028c.a(strValueOf, strOptString));
                            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("channelData");
                            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() != 0) {
                                ArrayList arrayList3 = new ArrayList();
                                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                                    JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i2);
                                    String strValueOf2 = String.valueOf(jSONObject3.optInt("channelId"));
                                    String strOptString2 = jSONObject3.optString("channelName");
                                    arrayList3.add(new com.github.catvod.spider.merge.c.b.a(strOptString2, u.a(strValueOf2, "@", strOptString2)));
                                }
                                if (!arrayList3.isEmpty()) {
                                    linkedHashMap.put(strValueOf, Collections.singletonList(new com.github.catvod.spider.merge.p028c.b("class", "类型", arrayList3)));
                                }
                            }
                        }
                    }
                    arrayList2.addAll(c(jSONObjectB1));
                    return com.github.catvod.spider.merge.p028c.c.q(arrayList, arrayList2, linkedHashMap);
                }

                public void init(Context context, String str) {
                    super.init(context, str);
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) throws Exception {
                    com.github.catvod.spider.merge.p028c.c cVarU;
                    JSONObject jSONObjectOptJSONObject;
                    int iIndexOf = str2.indexOf(64);
                    String strD = "";
                    if (iIndexOf <= 0 || iIndexOf >= str2.length() - 1) {
                        cVarU = com.github.catvod.spider.merge.p028c.c.e().u("");
                    } else {
                        String strSubstring = str2.substring(0, iIndexOf);
                        String strSubstring2 = str2.substring(iIndexOf + 1);
                        JSONObject jSONObjectE = com.github.catvod.spider.merge.A.b.e("bookId", strSubstring, "chapterId", strSubstring2);
                        jSONObjectE.put("unClockType", "load");
                        jSONObjectE.put("tierPlaySource", JSONObject.NULL);
                        jSONObjectE.put("chapterIds", new JSONArray().put(strSubstring2));
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("expId", JSONObject.NULL);
                        jSONObject.put("logId", JSONObject.NULL);
                        jSONObject.put("originName", "bigdata_rec");
                        jSONObject.put("recId", JSONObject.NULL);
                        jSONObject.put("scene", "dzmf_video_sc_reco");
                        jSONObject.put("sceneId", "dzmf_video_sc_reco");
                        jSONObject.put("strategyId", "godum7go");
                        jSONObject.put("strategyName", "omap");
                        jSONObjectE.put("omap", jSONObject);
                        JSONObject jSONObjectB1 = com.github.catvod.spider.merge.J.b.b1("/free-video-portal/portal/1139", jSONObjectE, false);
                        if (jSONObjectB1 != null) {
                            JSONArray jSONArrayOptJSONArray = jSONObjectB1.optJSONArray("chapterInfo");
                            JSONObject jSONObjectOptJSONObject2 = (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) ? jSONObjectB1.optJSONObject("chapterInfo") : jSONArrayOptJSONArray.optJSONObject(0);
                            strD = jSONObjectOptJSONObject2 != null ? d(jSONObjectOptJSONObject2.opt("content"), str) : "";
                            if (TextUtils.isEmpty(strD) && jSONObjectB1.has("ad") && (jSONObjectOptJSONObject = jSONObjectB1.optJSONObject("ad")) != null) {
                                strD = d(jSONObjectOptJSONObject.opt("content"), str);
                            }
                        }
                        HashMap map = new HashMap();
                        map.put("User-Agent", "aliplayer(appv=2.7.1&av=7.1.0&av2=7.1.0_46933858&os=android&ov=11&dm=" + Build.MODEL + ")");
                        cVarU = com.github.catvod.spider.merge.p028c.c.e().u(strD).e((Map<String, String>) map);
                    }
                    return cVarU.toString();
                }

                public String searchContent(String str, boolean z) throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("keyword", str == null ? "" : str.trim());
                    jSONObject.put("page", 1);
                    jSONObject.put("size", 15);
                    jSONObject.put("hotWordType", 2);
                    JSONObject jSONObjectB1 = com.github.catvod.spider.merge.J.b.b1("/free-video-portal/portal/1803", jSONObject, false);
                    JSONArray jSONArrayOptJSONArray = jSONObjectB1.optJSONArray("searchVos");
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = jSONObjectB1.optJSONArray("content");
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(b(jSONArrayOptJSONArray));
                }
            }
