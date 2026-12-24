            package com.github.catvod.spider;

            import android.text.TextUtils;
            import android.util.Base64;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.h;
            import com.github.catvod.spider.merge.p027b.u;
            import com.google.protobuf.DescriptorProtos;
            import java.net.URLEncoder;
            import java.nio.charset.StandardCharsets;
            import java.security.MessageDigest;
            import java.util.ArrayList;
            import java.util.Collections;
            import java.util.HashMap;
            import java.util.HashSet;
            import java.util.Iterator;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class QiShui extends Spider {

                /* JADX INFO: renamed from: a, reason: collision with other field name */
                public static final String[][] f6a = {new String[]{"推荐", "0"}, new String[]{"小说", "7517124833219647498"}, new String[]{"音乐", "7475643857839036443"}, new String[]{"现言", "7532767202778847282"}, new String[]{"爽文", "7532779130690492426"}, new String[]{"助眠", "7425531925765429274"}, new String[]{"脱口秀", "7446747083388524571"}, new String[]{"男频", "7532758933284804618"}, new String[]{"女频", "7532763414768146458"}, new String[]{"影视解说", "7425531055719716915"}, new String[]{"相声", "7426586511761954843"}, new String[]{"历史", "7425531262276229158"}, new String[]{"社会时政", "7517125056763320329"}, new String[]{"科普", "7425531697234319397"}, new String[]{"财经", "7425531430040328218"}, new String[]{"职场", "7446749038886688778"}, new String[]{"悬疑", "7532766138716510235"}, new String[]{"重生", "7532768064795465774"}, new String[]{"脑洞", "7532768160219568179"}, new String[]{"穿越", "7532767797405112347"}};
                public static final String[] a = {"默认模式", "熟悉模式", "新鲜模式", "图书馆", "专注模式", "摸鱼", "深夜EMO", "DJ模式", "助眠模式", "动感健身", "抖音漫游", "洗澡", "Chill放松", "快乐时光", "电音", "好运", "粤语", "通勤必听", "失恋必听", "躺平", "欧美", "打扫", "国风", "打游戏", "驾车", "说唱", "沉浸0.8x", "夜晚", "治愈", "轻音乐", "小酒馆", "KTV必点", "起床", "浪漫情歌", "摇滚", "R&B", "佛系时间", "怀旧老歌", "民谣", "甜美女声", "K-pop", "日语", "旅行", "儿歌", "雨天", "海边", "乡村", "古典"};

                public static String C(int i, int i2) {
                    String str;
                    int iMax = Math.max(0, i / DescriptorProtos.Edition.EDITION_2023_VALUE);
                    if (iMax >= 900) {
                        str = "无损音质";
                    } else if (iMax >= 190) {
                        str = "极高音质";
                    } else {
                        str = iMax >= 96 ? "标准音质" : "省流音质";
                    }
                    if (iMax <= 0) {
                        StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a(str);
                        sbA.append(i2 + 1);
                        return sbA.toString();
                    }
                    return str + "(" + iMax + "K)";
                }

                public static com.github.catvod.spider.merge.p028c.e D(JSONObject jSONObject) {
                    JSONObject jSONObjectH = h(jSONObject);
                    if (jSONObjectH == null || TextUtils.isEmpty(jSONObjectH.optString("id"))) {
                        return null;
                    }
                    String strC = c(jSONObjectH);
                    JSONObject jSONObjectOptJSONObject = jSONObjectH.optJSONObject("album");
                    String[] strArr = new String[3];
                    strArr[0] = strC;
                    strArr[1] = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("name") : "";
                    strArr[2] = "汽水音乐";
                    String strFirstNonEmpty = firstNonEmpty(strArr);
                    if (!TextUtils.isEmpty("") && !TextUtils.isEmpty(strFirstNonEmpty)) {
                        strFirstNonEmpty = com.github.catvod.spider.merge.A.a.d(" · ", strFirstNonEmpty);
                    } else if (!TextUtils.isEmpty("")) {
                        strFirstNonEmpty = "";
                    }
                    String strM = jSONObjectOptJSONObject != null ? m(jSONObjectOptJSONObject.opt("url_cover")) : "";
                    if (TextUtils.isEmpty(strM)) {
                        strM = m(jSONObjectH.opt("url_cover"));
                    }
                    return new com.github.catvod.spider.merge.p028c.e(jSONObjectH.optString("id"), firstNonEmpty(jSONObjectH.optString("name"), "未知歌曲"), strM, strFirstNonEmpty);
                }

                public static JSONObject E(String str, String str2) {
                    try {
                        String strConcat = str2.concat(":");
                        if (str != null && str.startsWith(strConcat)) {
                            return new JSONObject(new String(Base64.decode(str.substring(strConcat.length()), 10), StandardCharsets.UTF_8));
                        }
                        return null;
                    } catch (Exception unused) {
                        return null;
                    }
                }

                public static String c(JSONObject jSONObject) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("artists");
                    if (jSONArrayOptJSONArray == null) {
                        return "";
                    }
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            String strFirstNonEmpty = firstNonEmpty(jSONObjectOptJSONObject.optString("name"), jSONObjectOptJSONObject.optString("simple_display_name"));
                            if (!TextUtils.isEmpty(strFirstNonEmpty)) {
                                arrayList.add(strFirstNonEmpty);
                            }
                        }
                    }
                    return n(" / ", arrayList);
                }

                public static ArrayList f(JSONArray jSONArray) {
                    ArrayList arrayList = new ArrayList();
                    if (jSONArray == null) {
                        return arrayList;
                    }
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObjectH = h(jSONArray.optJSONObject(i));
                        if (jSONObjectH != null) {
                            arrayList.add(jSONObjectH);
                        }
                    }
                    return arrayList;
                }

                public static String firstNonEmpty(String... strArr) {
                    for (String str : strArr) {
                        if (!TextUtils.isEmpty(str)) {
                            return str;
                        }
                    }
                    return "";
                }

                public static JSONObject h(JSONObject jSONObject) {
                    if (jSONObject == null) {
                        return null;
                    }
                    if (!TextUtils.isEmpty(jSONObject.optString("id")) && (!TextUtils.isEmpty(jSONObject.optString("name")) || !TextUtils.isEmpty(jSONObject.optString("title")))) {
                        return jSONObject;
                    }
                    String[][] strArr = {new String[]{"track"}, new String[]{"entity", "track_wrapper", "track"}, new String[]{"track_wrapper", "track"}, new String[]{"entity", "track"}};
                    for (int i = 0; i < 4; i++) {
                        JSONObject jSONObjectOptJSONObject = jSONObject;
                        for (String str : strArr[i]) {
                            if (jSONObjectOptJSONObject == null) {
                                break;
                            }
                            jSONObjectOptJSONObject = jSONObjectOptJSONObject.optJSONObject(str);
                        }
                        if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(jSONObjectOptJSONObject.optString("id"))) {
                            return jSONObjectOptJSONObject;
                        }
                    }
                    return null;
                }

                public static JSONObject i(JSONArray jSONArray, String str) {
                    if (jSONArray != null) {
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject != null && str.equals(jSONObjectOptJSONObject.optString("id"))) {
                                return jSONObjectOptJSONObject;
                            }
                        }
                    }
                    return new JSONObject();
                }

                public static boolean j(JSONObject jSONObject) {
                    if (!jSONObject.has("encrypt_info") || jSONObject.isNull("encrypt_info")) {
                        return false;
                    }
                    Object objOpt = jSONObject.opt("encrypt_info");
                    if (objOpt instanceof JSONObject) {
                        return ((JSONObject) objOpt).length() > 0;
                    }
                    if (objOpt instanceof String) {
                        return !TextUtils.isEmpty((String) objOpt);
                    }
                    if (objOpt instanceof Boolean) {
                        return ((Boolean) objOpt).booleanValue();
                    }
                    if (objOpt instanceof Number) {
                        return ((Number) objOpt).doubleValue() != 0.0d;
                    }
                    return objOpt != null;
                }

                /* JADX WARN: Code duplicated, block: B:15:0x0033  */
                public static String m(Object obj) {
                    String strValueOf;
                    if (!(obj instanceof JSONObject)) {
                        return "";
                    }
                    JSONObject jSONObject = (JSONObject) obj;
                    String strOptString = jSONObject.optString("uri");
                    Object objOpt = jSONObject.opt("urls");
                    if (objOpt instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) objOpt;
                        if (jSONArray.length() > 0) {
                            objOpt = jSONArray.opt(0);
                            strValueOf = String.valueOf(objOpt);
                        } else {
                            strValueOf = "";
                        }
                    } else if (objOpt == null || objOpt == JSONObject.NULL) {
                        strValueOf = "";
                    } else {
                        strValueOf = String.valueOf(objOpt);
                    }
                    if (TextUtils.isEmpty(strValueOf) || !strValueOf.replaceAll("/+$", "").endsWith("/img")) {
                        return firstNonEmpty(strValueOf, strOptString);
                    }
                    if (TextUtils.isEmpty(strOptString)) {
                        return "";
                    }
                    String str = strValueOf.replaceAll("/+$", "") + "/" + strOptString.replaceAll("^/+", "");
                    String strOptString2 = jSONObject.optString("template_prefix");
                    if (TextUtils.isEmpty(strOptString2)) {
                        return str;
                    }
                    return str + "~" + strOptString2 + "-ori.image";
                }

                public static String n(String str, ArrayList arrayList) {
                    if (arrayList.isEmpty()) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (i > 0) {
                            sb.append(str);
                        }
                        sb.append((String) arrayList.get(i));
                    }
                    return sb.toString();
                }

                public static String p(String str) {
                    try {
                        byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes(StandardCharsets.UTF_8));
                        StringBuilder sb = new StringBuilder();
                        for (byte b : bArrDigest) {
                            sb.append(String.format("%02x", Byte.valueOf(b)));
                        }
                        return sb.toString();
                    } catch (Exception unused) {
                        return String.valueOf(Math.abs(str.hashCode()));
                    }
                }

                public static JSONObject q(String str, String str2, String str3, String str4) throws JSONException {
                    JSONObject jSONObjectE = com.github.catvod.spider.merge.A.b.e("id", str, "name", str2);
                    jSONObjectE.put("kind", str3);
                    if (str4 == null) {
                        str4 = "";
                    }
                    jSONObjectE.put("sub", str4);
                    return jSONObjectE;
                }

                public static String r(String str) {
                    return str == null ? "" : str.toLowerCase().replace(" ", "");
                }

                public static String s(String str, JSONObject jSONObject) {
                    try {
                        return str + ":" + Base64.encodeToString(jSONObject.toString().getBytes(StandardCharsets.UTF_8), 11);
                    } catch (Exception unused) {
                        return str.concat(":");
                    }
                }

                public static String t(boolean z, int i, int i2, ArrayList arrayList) {
                    int iMax = Math.max(1, i);
                    return com.github.catvod.spider.merge.p028c.c.b(Integer.valueOf(iMax), Integer.valueOf(z ? iMax + 1 : iMax), Integer.valueOf(i2), Integer.valueOf(arrayList.size() + ((iMax - 1) * i2) + (z ? i2 : 0)), arrayList);
                }

                public static void w(String str, JSONObject jSONObject) {
                    try {
                        jSONObject.put(str, JSONObject.NULL);
                    } catch (Exception unused) {
                    }
                }

                public static String y(String str) {
                    return TextUtils.isEmpty(str) ? "播放" : str.replace("$", " ").replace("#", " ");
                }

                public final JSONObject A(String str) {
                    try {
                        return a("/luna/h5/seo_track?track_id=" + URLEncoder.encode(String.valueOf(str), "UTF-8") + "&device_platform=web");
                    } catch (Exception unused) {
                        return new JSONObject();
                    }
                }

                public final com.github.catvod.spider.merge.p028c.e B(String str) {
                    JSONObject jSONObjectA = A(str);
                    JSONObject jSONObjectH = h(jSONObjectA.optJSONObject("seo_track"));
                    if (jSONObjectH == null) {
                        jSONObjectH = com.github.catvod.spider.merge.A.a.m10c("id", str);
                    }
                    com.github.catvod.spider.merge.p028c.e eVarD = D(jSONObjectH);
                    if (eVarD == null) {
                        eVarD = new com.github.catvod.spider.merge.p028c.e(str, "汽水音乐", "", "汽水音乐");
                    }
                    String strC = c(jSONObjectH);
                    JSONObject jSONObjectOptJSONObject = jSONObjectH.optJSONObject("album");
                    ArrayList<JSONObject> arrayListD = d(jSONObjectA);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    if (arrayListD.isEmpty()) {
                        arrayList.add("汽水音乐");
                        arrayList2.add(y(jSONObjectH.optString("name")) + "$a:" + str + ":auto");
                    } else {
                        for (JSONObject jSONObject : arrayListD) {
                            arrayList.add(jSONObject.optString("label"));
                            arrayList2.add(y(jSONObjectH.optString("name")) + "$a:" + str + ":" + jSONObject.optString("key"));
                        }
                    }
                    eVarD.e("音乐");
                    eVarD.f(strC);
                    String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("name") : "未知专辑";
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectA.optJSONObject("lyric");
                    String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("content") : "";
                    if (strOptString2.length() > 1800) {
                        strOptString2 = strOptString2.substring(0, 1800);
                    }
                    eVarD.h("专辑：" + firstNonEmpty(strOptString, "未知专辑") + "\n" + strOptString2);
                    eVarD.m(n("$$$", arrayList));
                    eVarD.n(n("$$$", arrayList2));
                    return eVarD;
                }

                public final JSONObject a(String str) {
                    try {
                        String strL = com.github.catvod.spider.merge.p036k.b.l("https://api.qishui.com" + str, k());
                        return TextUtils.isEmpty(strL) ? new JSONObject() : new JSONObject(strL);
                    } catch (Exception e) {
                        e.getMessage();
                        return new JSONObject();
                    }
                }

                public final JSONObject b(String str, String str2, JSONObject jSONObject) {
                    try {
                        String strConcat = "https://api.qishui.com".concat(str);
                        if (!TextUtils.isEmpty(str2)) {
                            strConcat = strConcat + "?" + str2;
                        }
                        String string = jSONObject.toString();
                        Map<String, String> mapK = k();
                        ((HashMap) mapK).put("Content-Type", "application/json; charset=utf-8");
                        String strA = com.github.catvod.spider.merge.p036k.b.f(strConcat, string, mapK).a();
                        return TextUtils.isEmpty(strA) ? new JSONObject() : new JSONObject(strA);
                    } catch (Exception e) {
                        e.getMessage();
                        return new JSONObject();
                    }
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    int iMax = 1;
                    try {
                        iMax = Math.max(1, Integer.parseInt(str2));
                    } catch (Exception unused) {
                    }
                    try {
                        if ("home".equals(String.valueOf(str))) {
                            return l(iMax);
                        }
                        if ("discover".equals(String.valueOf(str))) {
                            return g(iMax);
                        }
                        String str3 = "0";
                        if (map != null && !TextUtils.isEmpty(map.get("cate"))) {
                            str3 = map.get("cate");
                        }
                        return o(iMax, str3);
                    } catch (Exception e) {
                        e.getMessage();
                        return t(false, iMax, 20, new ArrayList());
                    }
                }

                public final ArrayList d(JSONObject jSONObject) {
                    ArrayList<JSONObject> arrayList = new ArrayList();
                    try {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("track_player");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        Object objOpt = jSONObjectOptJSONObject.opt("video_model");
                        JSONObject jSONObject2 = new JSONObject();
                        if ((objOpt instanceof String) && !TextUtils.isEmpty((String) objOpt)) {
                            try {
                                jSONObject2 = new JSONObject((String) objOpt);
                            } catch (Exception unused) {
                            }
                        } else if (objOpt instanceof JSONObject) {
                            jSONObject2 = (JSONObject) objOpt;
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("video_list");
                        int i = 2;
                        char c = 1;
                        if (jSONArrayOptJSONArray != null) {
                            int i2 = 0;
                            while (i2 < jSONArrayOptJSONArray.length()) {
                                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                                if (jSONObjectOptJSONObject2 != null && !j(jSONObjectOptJSONObject2)) {
                                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("video_meta");
                                    if (jSONObjectOptJSONObject3 == null) {
                                        jSONObjectOptJSONObject3 = new JSONObject();
                                    }
                                    int iOptInt = jSONObjectOptJSONObject3.optInt("bitrate", 0);
                                    if (iOptInt <= 0) {
                                        iOptInt = jSONObjectOptJSONObject3.optInt("real_bitrate", 0);
                                    }
                                    String[] strArr = new String[i];
                                    strArr[0] = jSONObjectOptJSONObject2.optString("main_url");
                                    strArr[c] = jSONObjectOptJSONObject2.optString("backup_url");
                                    String strFirstNonEmpty = firstNonEmpty(strArr);
                                    if (!TextUtils.isEmpty(strFirstNonEmpty)) {
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("key", firstNonEmpty(jSONObjectOptJSONObject3.optString("quality"), String.valueOf(i2)));
                                        jSONObject3.put("label", C(iOptInt, i2));
                                        jSONObject3.put("bitrate", iOptInt);
                                        jSONObject3.put("url", strFirstNonEmpty);
                                        arrayList.add(jSONObject3);
                                    }
                                }
                                i2++;
                                i = 2;
                                c = 1;
                            }
                        }
                        if (arrayList.isEmpty() && !TextUtils.isEmpty(jSONObjectOptJSONObject.optString("url_player_info"))) {
                            String strL = com.github.catvod.spider.merge.p036k.b.l(jSONObjectOptJSONObject.optString("url_player_info"), k());
                            if (TextUtils.isEmpty(strL)) {
                                strL = "{}";
                            }
                            JSONObject jSONObjectOptJSONObject4 = new JSONObject(strL).optJSONObject("Result");
                            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optJSONObject("Data") : null;
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optJSONArray("PlayInfoList") : null;
                            if (jSONArrayOptJSONArray2 != null) {
                                for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                                    JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray2.optJSONObject(i3);
                                    if (jSONObjectOptJSONObject6 != null) {
                                        int iOptInt2 = jSONObjectOptJSONObject6.optInt("Bitrate", 0);
                                        String strFirstNonEmpty2 = firstNonEmpty(jSONObjectOptJSONObject6.optString("MainPlayUrl"), jSONObjectOptJSONObject6.optString("BackupPlayUrl"));
                                        if (!TextUtils.isEmpty(strFirstNonEmpty2)) {
                                            JSONObject jSONObject4 = new JSONObject();
                                            jSONObject4.put("key", String.valueOf(i3));
                                            jSONObject4.put("label", C(iOptInt2, i3));
                                            jSONObject4.put("bitrate", iOptInt2);
                                            jSONObject4.put("url", strFirstNonEmpty2);
                                            arrayList.add(jSONObject4);
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Exception e) {
                        e.getMessage();
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (JSONObject jSONObject5 : arrayList) {
                        linkedHashMap.put(jSONObject5.optString("key") + "|" + jSONObject5.optInt("bitrate"), jSONObject5);
                    }
                    ArrayList arrayList2 = new ArrayList(linkedHashMap.values());
                    Collections.sort(arrayList2, new com.github.catvod.spider.merge.J.d());
                    return arrayList2;
                }

                public String detailContent(List<String> list) {
                    List listX;
                    String str;
                    List listE;
                    if (list == null || list.isEmpty()) {
                        return com.github.catvod.spider.merge.A.a.b();
                    }
                    String str2 = list.get(0);
                    try {
                        JSONObject jSONObjectE = E(str2, "video");
                        if (jSONObjectE != null) {
                            int iOptInt = jSONObjectE.optInt("duration", 0) / DescriptorProtos.Edition.EDITION_2023_VALUE;
                            com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e(str2, firstNonEmpty(jSONObjectE.optString("name"), "听抖音"), jSONObjectE.optString("pic"), iOptInt > 0 ? String.format("%02d:%02d", Integer.valueOf(iOptInt / 60), Integer.valueOf(iOptInt % 60)) : "听抖音");
                            eVar.f(jSONObjectE.optString("author"));
                            eVar.h(firstNonEmpty(jSONObjectE.optString("name"), "汽水音乐"));
                            eVar.m("抖音视频");
                            eVar.n("播放$v:" + jSONObjectE.optString("vid"));
                            return com.github.catvod.spider.merge.p028c.c.m(eVar);
                        }
                        JSONObject jSONObjectE2 = E(str2, "collection");
                        if (jSONObjectE2 != null) {
                            String strOptString = jSONObjectE2.optString("kind");
                            if ("radio".equals(strOptString)) {
                                listE = x(jSONObjectE2.optString("id"));
                            } else if ("brief_chart".equals(strOptString) || "chart".equals(strOptString)) {
                                listE = e(jSONObjectE2.optString("id"));
                            } else {
                                listE = "playlist".equals(strOptString) ? v(jSONObjectE2.optString("id")) : new ArrayList();
                            }
                            if (listE.isEmpty()) {
                                listE = (List) z(1, firstNonEmpty(jSONObjectE2.optString("name"), "热门歌曲"))[1];
                            }
                            return com.github.catvod.spider.merge.p028c.c.m(u(str2, listE, jSONObjectE2));
                        }
                        JSONObject jSONObjectE3 = E(str2, "mode");
                        if (jSONObjectE3 == null) {
                            return com.github.catvod.spider.merge.p028c.c.m(B(str2));
                        }
                        String strOptString2 = jSONObjectE3.optString("id");
                        if (!"default".equals(strOptString2)) {
                            if ("familiar".equals(strOptString2)) {
                                listX = x("7408841207276748809");
                            } else if ("fresh".equals(strOptString2)) {
                                str = "7060812597884869927";
                            } else {
                                listX = (List) z(1, firstNonEmpty(jSONObjectE3.optString("name"), "热门歌曲"))[1];
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("name", jSONObjectE3.optString("name"));
                            jSONObject.put("pic", jSONObjectE3.optString("pic"));
                            jSONObject.put("desc", "听歌模式");
                            com.github.catvod.spider.merge.p028c.e eVarU = u(str2, listX, jSONObject);
                            eVarU.h("汽水音乐 · 听歌模式");
                            return com.github.catvod.spider.merge.p028c.c.m(eVarU);
                        }
                        str = "7036274230471712007";
                        listX = e(str);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("name", jSONObjectE3.optString("name"));
                        jSONObject2.put("pic", jSONObjectE3.optString("pic"));
                        jSONObject2.put("desc", "听歌模式");
                        com.github.catvod.spider.merge.p028c.e eVarU2 = u(str2, listX, jSONObject2);
                        eVarU2.h("汽水音乐 · 听歌模式");
                        return com.github.catvod.spider.merge.p028c.c.m(eVarU2);
                    } catch (Exception e) {
                        e.getMessage();
                        com.github.catvod.spider.merge.p028c.e eVar2 = new com.github.catvod.spider.merge.p028c.e(str2, "汽水音乐", "", "汽水音乐");
                        eVar2.m("汽水音乐");
                        eVar2.n("播放$a:" + str2 + ":auto");
                        return com.github.catvod.spider.merge.p028c.c.m(eVar2);
                    }
                }

                public final ArrayList e(String str) {
                    JSONArray jSONArrayOptJSONArray;
                    try {
                        JSONObject jSONObjectA = a("/luna/charts/" + URLEncoder.encode(String.valueOf(str), "UTF-8"));
                        JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject("chart");
                        if (jSONObjectOptJSONObject != null) {
                            jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("track_ranks");
                            if (jSONArrayOptJSONArray == null) {
                                jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("tracks");
                            }
                        } else {
                            jSONArrayOptJSONArray = null;
                        }
                        if (jSONArrayOptJSONArray == null) {
                            jSONArrayOptJSONArray = jSONObjectA.optJSONArray("track_ranks");
                        }
                        if (jSONArrayOptJSONArray == null) {
                            jSONArrayOptJSONArray = jSONObjectA.optJSONArray("tracks");
                        }
                        if (jSONArrayOptJSONArray == null) {
                            jSONArrayOptJSONArray = jSONObjectA.optJSONArray("items");
                        }
                        return f(jSONArrayOptJSONArray);
                    } catch (Exception e) {
                        e.getMessage();
                        return new ArrayList();
                    }
                }

                /* JADX WARN: Code duplicated, block: B:59:0x018d  */
                public final String g(int i) throws JSONException {
                    JSONArray jSONArrayOptJSONArray;
                    Iterator it;
                    JSONArray jSONArray;
                    JSONObject jSONObjectOptJSONObject;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ab_param", "");
                    w("selected_boost", jSONObject);
                    w("playlist_mix_param", jSONObject);
                    w("feed_discover_extra", jSONObject);
                    jSONObject.put("first_request", true);
                    JSONObject jSONObjectB = b("/luna/discover", null, jSONObject);
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectB.optJSONArray("blocks");
                    if (jSONArrayOptJSONArray2 != null) {
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                            if (jSONObjectOptJSONObject2 != null) {
                                arrayList.add(jSONObjectOptJSONObject2);
                            }
                        }
                    }
                    for (int i3 = 0; i3 < 2; i3++) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("block_type", "discover_playlist_mix");
                        jSONObject2.put("sub_channel_id", 0);
                        w("latest_douyin_liked_playlist_show_ts", jSONObject2);
                        jSONObject2.put("feed_discover_extra", new JSONObject());
                        w("cursor", jSONObject2);
                        jSONObject2.put("count", 50);
                        w("session_id", jSONObject2);
                        jSONObject2.put("ab_param", "");
                        JSONObject jSONObjectB2 = b("/luna/discover/mix", null, jSONObject2);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("inner_block", jSONObjectB2.optJSONArray("inner_block") != null ? jSONObjectB2.optJSONArray("inner_block") : new JSONArray());
                        jSONObject3.put("title", "发现");
                        arrayList.add(jSONObject3);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    HashSet hashSet = new HashSet();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        JSONObject jSONObject4 = (JSONObject) it2.next();
                        JSONArray jSONArrayOptJSONArray3 = jSONObject4.optJSONArray("inner_block");
                        if (jSONArrayOptJSONArray3 == null) {
                            if (jSONObject4.optJSONArray("resources") != null) {
                                jSONArrayOptJSONArray3 = new JSONArray().put(jSONObject4);
                            }
                        }
                        int i4 = 0;
                        while (i4 < jSONArrayOptJSONArray3.length()) {
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3.optJSONObject(i4);
                            if (jSONObjectOptJSONObject3 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("resources")) != null) {
                                int i5 = 0;
                                while (i5 < jSONArrayOptJSONArray.length()) {
                                    JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(i5);
                                    if (jSONObjectOptJSONObject4 == null) {
                                        it = it2;
                                        jSONArray = jSONArrayOptJSONArray3;
                                    } else {
                                        JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("style");
                                        if (jSONObjectOptJSONObject5 == null) {
                                            jSONObjectOptJSONObject5 = new JSONObject();
                                        }
                                        it = it2;
                                        String strFirstNonEmpty = firstNonEmpty(jSONObjectOptJSONObject4.optString("type"), "radio");
                                        jSONArray = jSONArrayOptJSONArray3;
                                        String strFirstNonEmpty2 = firstNonEmpty(jSONObjectOptJSONObject4.optString("resource_id"), jSONObjectOptJSONObject3.optString("inner_block_id"));
                                        String strA = u.a(strFirstNonEmpty, ":", strFirstNonEmpty2);
                                        if (!TextUtils.isEmpty(strFirstNonEmpty2) && !hashSet.contains(strA)) {
                                            hashSet.add(strA);
                                            Object objOpt = jSONObjectOptJSONObject5.opt("cover_url");
                                            if (objOpt == null || objOpt == JSONObject.NULL) {
                                                Object objOpt2 = jSONObjectOptJSONObject5.opt("cover_url_list");
                                                if (objOpt2 instanceof JSONArray) {
                                                    JSONArray jSONArray2 = (JSONArray) objOpt2;
                                                    if (jSONArray2.length() > 0) {
                                                        objOpt = jSONArray2.opt(0);
                                                    } else {
                                                        objOpt = new JSONObject();
                                                    }
                                                } else {
                                                    objOpt = new JSONObject();
                                                }
                                            }
                                            JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject4.optJSONObject("entity");
                                            if ((objOpt == null || objOpt == JSONObject.NULL) && jSONObjectOptJSONObject6 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject6.optJSONObject("playlist")) != null) {
                                                objOpt = jSONObjectOptJSONObject.opt("url_cover");
                                            }
                                            JSONObject jSONObjectE = com.github.catvod.spider.merge.A.b.e("id", strFirstNonEmpty2, "kind", strFirstNonEmpty);
                                            jSONObjectE.put("name", firstNonEmpty(jSONObjectOptJSONObject5.optString("title"), jSONObjectOptJSONObject3.optString("title"), "发现"));
                                            jSONObjectE.put("desc", firstNonEmpty(jSONObjectOptJSONObject5.optString("desc"), jSONObject4.optString("title"), "发现"));
                                            jSONObjectE.put("pic", m(objOpt));
                                            String strOptString = jSONObjectE.optString("desc");
                                            if (strOptString.length() > 80) {
                                                strOptString = strOptString.substring(0, 80);
                                            }
                                            arrayList2.add(new com.github.catvod.spider.merge.p028c.e(s("collection", jSONObjectE), jSONObjectE.optString("name"), jSONObjectE.optString("pic"), strOptString));
                                        }
                                    }
                                    i5++;
                                    it2 = it;
                                    hashSet = hashSet;
                                    jSONArrayOptJSONArray3 = jSONArray;
                                }
                            }
                            i4++;
                            it2 = it2;
                            hashSet = hashSet;
                            jSONArrayOptJSONArray3 = jSONArrayOptJSONArray3;
                        }
                    }
                    return t(false, i, Math.max(1, arrayList2.size()), arrayList2);
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new com.github.catvod.spider.merge.p028c.a("home", "模式"));
                    arrayList.add(new com.github.catvod.spider.merge.p028c.a("discover", "发现"));
                    arrayList.add(new com.github.catvod.spider.merge.p028c.a("listen_video", "听抖音"));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ArrayList arrayList2 = new ArrayList();
                    String[][] strArr = f6a;
                    for (int i = 0; i < 20; i++) {
                        String[] strArr2 = strArr[i];
                        arrayList2.add(new com.github.catvod.spider.merge.c.b.a(strArr2[0], strArr2[1]));
                    }
                    ArrayList arrayList3 = new ArrayList();
                    com.github.catvod.spider.merge.p028c.b.a("cate", "分类", arrayList2, arrayList3);
                    linkedHashMap.put("listen_video", arrayList3);
                    return com.github.catvod.spider.merge.p028c.c.q(arrayList, new ArrayList(), linkedHashMap);
                }

                public String homeVideoContent() {
                    try {
                        return l(1);
                    } catch (Exception e) {
                        e.getMessage();
                        return t(false, 1, 20, new ArrayList());
                    }
                }

                public final Map<String, String> k() {
                    HashMap mapC = h.c("User-Agent", "Mozilla/5.0 (Linux; Android 10; TVBox) AppleWebKit/537.36 Chrome/124 Safari/537.36", "Accept", "application/json, text/plain, */*");
                    mapC.put("Referer", "https://music.douyin.com/");
                    return mapC;
                }

                public final String l(int i) throws JSONException {
                    JSONArray jSONArrayOptJSONArray;
                    String strOptString;
                    String strOptString2;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ab_param", "");
                    w("feed_extra", jSONObject);
                    JSONObject jSONObjectB = b("/luna/feed/mode", null, jSONObject);
                    ArrayList<JSONObject> arrayList = new ArrayList();
                    arrayList.add(q("default", "默认模式", "preference", ""));
                    arrayList.add(q("familiar", "熟悉模式", "preference", ""));
                    arrayList.add(q("fresh", "新鲜模式", "preference", ""));
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectB.optJSONArray("feed_mode_block");
                    if (jSONArrayOptJSONArray2 != null) {
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i2);
                            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("feed_mode")) != null) {
                                for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i3);
                                    if (jSONObjectOptJSONObject2 != null) {
                                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("entity");
                                        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject("feed_scene_mode") : null;
                                        if (jSONObjectOptJSONObject4 != null) {
                                            strOptString2 = jSONObjectOptJSONObject4.optString("scene_mode_id");
                                            strOptString = jSONObjectOptJSONObject4.optString("sub_queue_type");
                                        } else {
                                            strOptString = "";
                                            strOptString2 = strOptString;
                                        }
                                        if (TextUtils.isEmpty(strOptString2)) {
                                            strOptString2 = jSONObjectOptJSONObject2.optString("text");
                                        }
                                        arrayList.add(q(strOptString2, firstNonEmpty(jSONObjectOptJSONObject2.optString("text"), "听歌模式"), "scene", strOptString));
                                    }
                                }
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    HashSet hashSet = new HashSet();
                    for (JSONObject jSONObject2 : arrayList) {
                        String strOptString3 = jSONObject2.optString("id");
                        String strOptString4 = jSONObject2.optString("name");
                        String strR = r(strOptString4);
                        if (!TextUtils.isEmpty(strOptString3) && !hashSet.contains(strR)) {
                            hashSet.add(strR);
                            jSONObject2.put("pic", "https://is1-ssl.mzstatic.com/image/thumb/Purple211/v4/23/19/5a/23195ac8-3fbf-d33b-16ed-20854f9afd35/AppIcon-0-0-1x_U007epad-0-1-0-85-220.png/512x512bb.jpg");
                            arrayList2.add(new com.github.catvod.spider.merge.p028c.e(s("mode", jSONObject2), strOptString4, "https://is1-ssl.mzstatic.com/image/thumb/Purple211/v4/23/19/5a/23195ac8-3fbf-d33b-16ed-20854f9afd35/AppIcon-0-0-1x_U007epad-0-1-0-85-220.png/512x512bb.jpg", "听歌模式"));
                        }
                    }
                    HashMap map = new HashMap();
                    for (int i4 = 0; i4 < 48; i4++) {
                        map.put(r(a[i4]), Integer.valueOf(i4));
                    }
                    Collections.sort(arrayList2, new com.github.catvod.spider.merge.J.c(map));
                    return t(false, i, Math.max(1, arrayList2.size()), arrayList2);
                }

                public final String o(int i, String str) throws JSONException {
                    char c;
                    String str2;
                    JSONObject jSONObjectOptJSONObject;
                    JSONObject jSONObjectOptJSONObject2;
                    JSONObject jSONObjectOptJSONObject3;
                    String[][] strArr = f6a;
                    int i2 = 0;
                    while (true) {
                        c = 1;
                        if (i2 >= 20) {
                            str2 = "推荐";
                            break;
                        }
                        String[] strArr2 = strArr[i2];
                        if (strArr2[1].equals(String.valueOf(str))) {
                            str2 = strArr2[0];
                            break;
                        }
                        i2++;
                    }
                    if ("推荐".equals(str2)) {
                        str2 = "热门视频";
                    }
                    JSONObject jSONObjectE = com.github.catvod.spider.merge.A.b.e("search_type", "listen_video", "q", str2);
                    if (i <= 1) {
                        w("cursor", jSONObjectE);
                    } else {
                        jSONObjectE.put("cursor", String.valueOf((i - 1) * 20));
                    }
                    jSONObjectE.put("search_id", p(str2 + ":video"));
                    jSONObjectE.put("search_method", "input");
                    jSONObjectE.put("search_scene", "search_result");
                    jSONObjectE.put("scene_name", "listen_video");
                    JSONObject jSONObjectI = i(b("/luna/search/listen_video", "device_platform=web", jSONObjectE).optJSONArray("result_groups"), "listen_video");
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayOptJSONArray = jSONObjectI.optJSONArray("data");
                    if (jSONArrayOptJSONArray != null) {
                        int i3 = 0;
                        while (i3 < jSONArrayOptJSONArray.length()) {
                            JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(i3);
                            if (jSONObjectOptJSONObject4 != null) {
                                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("entity");
                                JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optJSONObject("video") : null;
                                if (jSONObjectOptJSONObject6 != null) {
                                    String strOptString = jSONObjectOptJSONObject6.optString("vid");
                                    if (TextUtils.isEmpty(strOptString) && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject6.optJSONObject("clip")) != null) {
                                        strOptString = jSONObjectOptJSONObject3.optString("vid");
                                    }
                                    if (!TextUtils.isEmpty(strOptString)) {
                                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject6.optJSONArray("artists");
                                        String strOptString2 = (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0 || (jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("user_info")) == null || TextUtils.isEmpty(jSONObjectOptJSONObject2.optString("nickname"))) ? "汽水视频" : jSONObjectOptJSONObject2.optString("nickname");
                                        String[] strArr3 = new String[3];
                                        strArr3[0] = jSONObjectOptJSONObject6.optString("title");
                                        strArr3[c] = jSONObjectOptJSONObject6.optString("description");
                                        strArr3[2] = "听抖音";
                                        String strFirstNonEmpty = firstNonEmpty(strArr3);
                                        JSONObject jSONObjectD = com.github.catvod.spider.merge.A.b.d("vid", strOptString);
                                        jSONObjectD.put("video_id", jSONObjectOptJSONObject6.optString("video_id"));
                                        jSONObjectD.put("name", strFirstNonEmpty);
                                        Object objOpt = jSONObjectOptJSONObject6.opt("cover_url");
                                        Object objOpt2 = jSONObjectOptJSONObject6.opt("image_url");
                                        if (objOpt == null || objOpt == JSONObject.NULL) {
                                            objOpt = objOpt2;
                                        }
                                        jSONObjectD.put("pic", m(objOpt));
                                        jSONObjectD.put("author", strOptString2);
                                        jSONObjectD.put("duration", jSONObjectOptJSONObject6.optInt("duration", 0));
                                        arrayList.add(new com.github.catvod.spider.merge.p028c.e(s("video", jSONObjectD), strFirstNonEmpty, jSONObjectD.optString("pic"), strOptString2));
                                    }
                                }
                            }
                            i3++;
                            c = 1;
                        }
                    }
                    return t(jSONObjectI.optBoolean("has_more"), i, 20, arrayList);
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    String str3;
                    if (str2 == null) {
                        str2 = "";
                    }
                    try {
                        if (str2.startsWith("v:")) {
                            String str4 = "https://aweme.snssdk.com/aweme/v1/play/?video_id=" + URLEncoder.encode(str2.substring(2), "UTF-8") + "&ratio=1080p&line=0";
                            HashMap map = new HashMap();
                            map.put("User-Agent", "Mozilla/5.0 (Linux; Android 10; TVBox) AppleWebKit/537.36 Chrome/124 Safari/537.36");
                            return com.github.catvod.spider.merge.p028c.c.e().u(str4).k(0).e((Map<String, String>) map).toString();
                        }
                        String str5 = "auto";
                        if (str2.startsWith("a:")) {
                            String[] strArrSplit = str2.split(":", 3);
                            str3 = strArrSplit.length > 1 ? strArrSplit[1] : "";
                            if (strArrSplit.length > 2) {
                                str5 = strArrSplit[2];
                            }
                        } else {
                            str3 = str2;
                        }
                        ArrayList<JSONObject> arrayListD = d(A(str3));
                        if (arrayListD.isEmpty()) {
                            return com.github.catvod.spider.merge.p028c.c.e().u("").k(0).e(k()).toString();
                        }
                        JSONObject jSONObject = (JSONObject) arrayListD.get(0);
                        for (JSONObject jSONObject2 : arrayListD) {
                            if (str5.equals(jSONObject2.optString("key"))) {
                                jSONObject = jSONObject2;
                                break;
                            }
                        }
                        return com.github.catvod.spider.merge.p028c.c.e().u(jSONObject.optString("url")).k(0).e(k()).toString();
                    } catch (Exception e) {
                        e.getMessage();
                        return com.github.catvod.spider.merge.p028c.c.e().u(str2).k(1).e((Map<String, String>) new HashMap()).toString();
                    }
                }

                public String searchContent(String str, boolean z) {
                    return searchContent(str, z, "1");
                }

                public String searchContent(String str, boolean z, String str2) {
                    int iMax;
                    if (TextUtils.isEmpty(str)) {
                        return com.github.catvod.spider.merge.A.a.b();
                    }
                    try {
                        iMax = Math.max(1, Integer.parseInt(str2));
                    } catch (Exception unused) {
                        iMax = 1;
                    }
                    try {
                        Object[] objArrZ = z(iMax, str.trim());
                        JSONObject jSONObject = (JSONObject) objArrZ[0];
                        List list = (List) objArrZ[1];
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            com.github.catvod.spider.merge.p028c.e eVarD = D((JSONObject) it.next());
                            if (eVarD != null) {
                                arrayList.add(eVarD);
                            }
                        }
                        return t(jSONObject.optBoolean("has_more"), iMax, 20, arrayList);
                    } catch (Exception e) {
                        e.getMessage();
                        return t(false, 1, 20, new ArrayList());
                    }
                }

                public final com.github.catvod.spider.merge.p028c.e u(String str, List list, JSONObject jSONObject) {
                    ArrayList<JSONObject> arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        JSONObject jSONObject2 = (JSONObject) it.next();
                        if (jSONObject2 != null && !TextUtils.isEmpty(jSONObject2.optString("id"))) {
                            arrayList.add(jSONObject2);
                        }
                    }
                    ArrayList<JSONObject> arrayList2 = new ArrayList();
                    for (int i = 0; i < Math.min(3, arrayList.size()); i++) {
                        arrayList2 = d(A(((JSONObject) arrayList.get(i)).optString("id")));
                        if (!arrayList2.isEmpty()) {
                            break;
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    if (arrayList2.isEmpty()) {
                        arrayList3.add("最高音质");
                        ArrayList arrayList5 = new ArrayList();
                        for (JSONObject jSONObject3 : arrayList) {
                            arrayList5.add(y(jSONObject3.optString("name")) + "$a:" + jSONObject3.optString("id") + ":auto");
                        }
                        arrayList4.add(n("#", arrayList5));
                    } else {
                        for (JSONObject jSONObject4 : arrayList2) {
                            arrayList3.add(jSONObject4.optString("label"));
                            ArrayList arrayList6 = new ArrayList();
                            for (JSONObject jSONObject5 : arrayList) {
                                arrayList6.add(y(jSONObject5.optString("name")) + "$a:" + jSONObject5.optString("id") + ":" + jSONObject4.optString("key"));
                            }
                            arrayList4.add(n("#", arrayList6));
                        }
                    }
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e(str, firstNonEmpty(jSONObject.optString("name"), "汽水音乐"), jSONObject.optString("pic"), firstNonEmpty(jSONObject.optString("desc"), "汽水音乐"));
                    eVar.h(firstNonEmpty(jSONObject.optString("desc"), "汽水音乐 App 分类"));
                    eVar.m(n("$$$", arrayList3));
                    eVar.n(n("$$$", arrayList4));
                    return eVar;
                }

                public final ArrayList v(String str) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("playlist_id", String.valueOf(str));
                    w("cursor", jSONObject);
                    jSONObject.put("count", 100);
                    w("type", jSONObject);
                    JSONObject jSONObject2 = new JSONObject();
                    w("har", jSONObject2);
                    w("commerce_block_pattern", jSONObject2);
                    jSONObject.put("feed_playlist_extra", jSONObject2);
                    w("sort_type", jSONObject);
                    w("session_id", jSONObject);
                    jSONObject.put("reverse", false);
                    jSONObject.put("ab_param", "");
                    jSONObject.put("limited_free_scene", 0);
                    return f(b("/luna/playlist/detail", "max_length=4194304", jSONObject).optJSONArray("media_resources"));
                }

                public final ArrayList x(String str) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("radio_id", String.valueOf(str));
                    jSONObject.put("played_media", new JSONArray());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("real_groups", new JSONArray());
                    jSONObject.put("feed_radio_media_extra", jSONObject2);
                    jSONObject.put("flow_type", 2);
                    jSONObject.put("full_media", true);
                    return f(b("/luna/feed/radio/tracks", null, jSONObject).optJSONArray("items"));
                }

                public final Object[] z(int i, String str) throws JSONException {
                    JSONObject jSONObjectE = com.github.catvod.spider.merge.A.b.e("search_type", "track", "q", str);
                    if (i <= 1) {
                        w("cursor", jSONObjectE);
                    } else {
                        jSONObjectE.put("cursor", String.valueOf((i - 1) * 20));
                    }
                    jSONObjectE.put("search_id", p(str));
                    jSONObjectE.put("search_method", "input");
                    jSONObjectE.put("search_scene", "search_result");
                    JSONObject jSONObjectI = i(b("/luna/search/track", "device_platform=web", jSONObjectE).optJSONArray("result_groups"), "tracks");
                    return new Object[]{jSONObjectI, f(jSONObjectI.optJSONArray("data"))};
                }
            }
