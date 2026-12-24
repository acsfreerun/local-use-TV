            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import android.util.Base64;
            import com.github.catvod.crawler.Spider;
            import java.io.ByteArrayInputStream;
            import java.net.URI;
            import java.net.URLDecoder;
            import java.net.URLEncoder;
            import java.nio.charset.Charset;
            import java.security.MessageDigest;
            import java.text.SimpleDateFormat;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.Calendar;
            import java.util.Collection;
            import java.util.Collections;
            import java.util.Comparator;
            import java.util.Date;
            import java.util.HashMap;
            import java.util.HashSet;
            import java.util.Iterator;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Locale;
            import java.util.Map;
            import java.util.Random;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import javax.crypto.Cipher;
            import javax.crypto.spec.IvParameterSpec;
            import javax.crypto.spec.SecretKeySpec;
            import okhttp3.Response;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Hxq extends Spider {
                private static final Charset A;
                private static final byte[] J;
                private static final byte[] K;
                private static final byte[] O;
                private static final byte[] P;
                private static final String[] S;
                private static final String[][] T;
                private static final HashMap U;
                private static final LinkedHashMap V;
                private static final int[][] X;
                private static final String[] Y;
                public static final /* synthetic */ int Z = 0;
                private long b;
                private String c;
                private String d;
                private String e;
                private String f;
                private String g;
                private boolean h;
                private boolean m;
                private ArrayList w;
                private ArrayList x;
                private ArrayList y;
                private ArrayList z;
                private static final String B = "https://hxqapi.hiyun.tv";
                private static final String C = "6.9";
                private static final String D = "a_8350";
                private static final String E = "qq";
                private static final String F = "25128PNA1C";
                private static final String G = "Xiaomi";
                private static final String H = "17";
                private static final String I = "HanjuTV/6.9 (25128PNA1C; Android 17; Scale/2.00)";
                private static final String L = "34F9Q53w/HJW8E6Q";
                private static final String M = "2E159Q/Z8979WckQ";
                private static final String N = "rSwCIIUMYCiHZXIVfgxlxylE9eGqfmwMg5V8mRSBB55vN8P3bNpXkUrv9MFhYOvm";
                private static final String Q = "https://voldn-ser01.51touxiang.com";
                private static final String R = "tdc.8350";
                private static final String W = "金李朴崔郑姜赵尹张韩吴申黄安宋柳车全高许洪文河南白权元徐蔡成罗裴朱";
                private String a = "https://hxqapi.hiyun.tv";
                private String i = "rSwCIIUMYCiHZXIVfgxlxylE9eGqfmwMg5V8mRSBB55vN8P3bNpXkUrv9MFhYOvm";
                private String j = "";
                private String k = "";
                private String l = "";
                private boolean n = true;
                private boolean o = true;
                private String p = "10";
                private ArrayList q = new ArrayList(Arrays.asList(S));
                private final Object r = new Object();
                private final HashMap s = new HashMap();
                private final HashMap t = new HashMap();
                private final HashMap u = new HashMap();
                private final HashMap v = new HashMap();

                class Episode {
                    String a;
                    int b;
                    String c;
                    boolean d;

                    private Episode() {
                    }

                    /* synthetic */ Episode(int i) {
                        this();
                    }
                }

                class VodItem {
                    String a;
                    String b;
                    String c;
                    String d;
                    long e;
                    int f;
                    int g;

                    private VodItem() {
                        this.g = Integer.MAX_VALUE;
                    }

                    /* synthetic */ VodItem(int i) {
                        this();
                    }
                }

                static {
                    Charset charsetForName = Charset.forName("UTF-8");
                    A = charsetForName;
                    J = "f349wghhe784tqwh".getBytes(charsetForName);
                    K = "d3w8hf94fidk38lk".getBytes(charsetForName);
                    O = "e2320a0c5c7320a9".getBytes(charsetForName);
                    P = "cf99167f1f087475".getBytes(charsetForName);
                    S = new String[]{"npHKizhZnQPBj4i_b07o", "MexJZ4EcjqR8Yn1uw_i3", "PIeNuuJuDVVutWUwycHi"};
                    T = new String[][]{new String[]{"rank", "排行榜"}, new String[]{"1", "韩剧"}, new String[]{"2", "综艺"}, new String[]{"3", "电影"}, new String[]{"star", "明星"}};
                    HashMap map = new HashMap();
                    U = map;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    V = linkedHashMap;
                    X = new int[][]{new int[]{1, 0}, new int[]{31, 1}, new int[]{2, 2}, new int[]{4, 3}, new int[]{38, 4}, new int[]{34, 5}, new int[]{35, 6}, new int[]{36, 7}, new int[]{20, 8}, new int[]{18, 9}, new int[]{5, 10}, new int[]{39, 11}, new int[]{22, 12}, new int[]{3, 13}, new int[]{9, 14}, new int[]{21, 15}, new int[]{13, 16}, new int[]{15, 17}, new int[]{12, 18}, new int[]{7, 19}, new int[]{10, 20}, new int[]{16, 21}};
                    Y = new String[]{"日播榜", "周播榜", "月播榜", "2027年榜", "2026年榜", "2025年榜", "2024年榜", "2023年榜", "2022年榜", "2021年榜", "2020年榜", "2019年榜", "热搜榜", "热剧榜", "高分榜", "口碑榜", "好评榜", "高甜榜", "高虐榜", "爱情榜", "古言榜", "悬疑榜", "奇幻榜"};
                    map.put(1, "韩剧");
                    map.put(2, "综艺");
                    map.put(3, "电影");
                    linkedHashMap.put("1", new String[][]{new String[]{"全部", "-1"}, new String[]{"青春校园", "5"}, new String[]{"都市爱情", "6"}, new String[]{"偶像恋爱", "7"}, new String[]{"短篇网剧", "8"}, new String[]{"宫廷古装", "9"}, new String[]{"科幻异能", "10"}, new String[]{"优质动漫", "83"}, new String[]{"奇幻穿越", "11"}, new String[]{"律政检法", "12"}, new String[]{"警匪动作", "13"}, new String[]{"恐怖惊悚", "82"}, new String[]{"悬疑刑侦", "14"}, new String[]{"情景喜剧", "15"}, new String[]{"家庭情感", "16"}, new String[]{"职场医疗", "17"}, new String[]{"虐恋情深", "18"}, new String[]{"战争历史", "80"}, new String[]{"特辑花絮", "19"}, new String[]{"灾难", "95"}, new String[]{"剧情", "96"}, new String[]{"成长治愈", "98"}, new String[]{"轻喜剧", "99"}, new String[]{"复仇爽剧", "101"}, new String[]{"奇幻异能", "64"}, new String[]{"奇幻冒险", "66"}});
                    linkedHashMap.put("2", new String[][]{new String[]{"全部", "-1"}, new String[]{"娱乐搞笑", "20"}, new String[]{"真人秀", "21"}, new String[]{"烧脑推理", "24"}, new String[]{"脱口秀", "29"}, new String[]{"旅游冒险", "22"}, new String[]{"地方美食", "23"}, new String[]{"Idol团综", "25"}, new String[]{"明星选秀", "26"}, new String[]{"美妆频道", "27"}, new String[]{"音乐放送", "28"}, new String[]{"好物推荐", "84"}, new String[]{"颁奖大赏", "30"}});
                    linkedHashMap.put("3", new String[][]{new String[]{"全部", "-1"}, new String[]{"剧情", "31"}, new String[]{"爱情", "32"}, new String[]{"伦理", "33"}, new String[]{"动作", "34"}, new String[]{"犯罪", "35"}, new String[]{"动画", "77"}, new String[]{"恐怖", "41"}, new String[]{"灾难", "36"}, new String[]{"喜剧", "37"}, new String[]{"奇幻", "44"}, new String[]{"悬疑", "40"}, new String[]{"文艺", "39"}, new String[]{"科幻", "43"}, new String[]{"历史", "38"}, new String[]{"战争", "42"}, new String[]{"亲情", "78"}, new String[]{"日本", "79"}, new String[]{"励志", "97"}, new String[]{"谍战", "102"}});
                }

                private Object[] A(int i, String str) {
                    if (TextUtils.isEmpty(str)) {
                        str = "金";
                    }
                    JSONObject jSONObjectX = x(i, str, "star");
                    JSONArray jSONArrayOptJSONArray = jSONObjectX.optJSONArray("starList");
                    ArrayList arrayList = new ArrayList();
                    if (jSONArrayOptJSONArray != null) {
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                            VodItem vodItemD0 = d0(jSONArrayOptJSONArray.optJSONObject(i2));
                            if (vodItemD0 != null) {
                                arrayList.add(vodItemD0);
                            }
                        }
                    }
                    return new Object[]{arrayList, Boolean.valueOf(jSONObjectX.optBoolean("more") || (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() >= 15))};
                }

                private ArrayList B(String str, String str2, String str3) {
                    String str4 = TextUtils.isEmpty(str) ? "1" : str;
                    String strTrim = TextUtils.isEmpty(str2) ? "new" : str2.trim();
                    String strTrim2 = TextUtils.isEmpty(str3) ? "-1" : str3.trim();
                    String str5 = "_stype_boards|" + str4 + "|" + strTrim + "|" + strTrim2;
                    HashMap map = this.u;
                    if (map.containsKey(str5)) {
                        return new ArrayList((Collection) map.get(str5));
                    }
                    String[][] strArr = (String[][]) V.get(str4);
                    if (strArr == null) {
                        strArr = new String[][]{new String[]{"全部", "-1"}};
                    }
                    ArrayList arrayList = new ArrayList();
                    for (String[] strArr2 : strArr) {
                        if (!"-1".equals(strArr2[1]) && !"".equals(strArr2[1]) && !"全部".equals(strArr2[1])) {
                            arrayList.add(strArr2);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        arrayList.add(new String[]{"全部", "-1"});
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        try {
                            arrayList2.add(o(str4, ((String[]) it.next())[1], strTrim, strTrim2));
                        } catch (Exception unused) {
                        }
                    }
                    ArrayList arrayListK = K(arrayList2);
                    if (arrayListK.isEmpty()) {
                        try {
                            arrayListK = o(str4, "-1", strTrim, strTrim2);
                            if ("new".equals(strTrim)) {
                                arrayListK = c0(arrayListK);
                            }
                        } catch (Exception unused2) {
                            arrayListK = new ArrayList();
                        }
                    }
                    map.put(str5, new ArrayList(arrayListK));
                    return arrayListK;
                }

                private Object[] C(int i, int i2) {
                    int i3;
                    int i4 = 1;
                    int iMax = Math.max(1, i);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    boolean z = false;
                    String[] strArr = {"1", "2", "3"};
                    int i5 = 0;
                    while (i5 < 3) {
                        String str = strArr[i5];
                        int i6 = 1;
                        while (i6 <= 3) {
                            JSONObject jSONObjectF = F("/api/series/cate?stype=" + str + "&sort=new&page=" + i6, z, z);
                            JSONArray jSONArrayOptJSONArray = jSONObjectF.optJSONArray("seriesList");
                            if (jSONArrayOptJSONArray != null) {
                                for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7 += i4) {
                                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i7);
                                    if (jSONObjectOptJSONObject != null) {
                                        if (jSONObjectOptJSONObject.has("isFinished") && !jSONObjectOptJSONObject.optBoolean("isFinished")) {
                                            String strOptString = jSONObjectOptJSONObject.optString("sid");
                                            if (!TextUtils.isEmpty(strOptString) && !linkedHashMap.containsKey(strOptString)) {
                                                linkedHashMap.put(strOptString, jSONObjectOptJSONObject);
                                            }
                                        }
                                        i4 = 1;
                                    }
                                }
                            }
                            if (!jSONObjectF.optBoolean("more")) {
                                i4 = 1;
                                break;
                            }
                            i4 = 1;
                            i6++;
                            z = false;
                        }
                        i5 += i4;
                        z = false;
                    }
                    ArrayList arrayList = new ArrayList(linkedHashMap.values());
                    Collections.sort(arrayList, new Comparator<JSONObject>() { // from class: com.github.catvod.spider.Hxq.3
                        @Override // java.util.Comparator
                        public int compare(JSONObject jSONObject, JSONObject jSONObject2) {
                            long j;
                            long j2;
                            try {
                                j = Long.parseLong(String.valueOf(jSONObject.opt("updateTime")));
                            } catch (Exception unused) {
                                j = 0;
                            }
                            try {
                                j2 = Long.parseLong(String.valueOf(jSONObject2.opt("updateTime")));
                            } catch (Exception unused2) {
                                j2 = 0;
                            }
                            if (j == 0) {
                                try {
                                    j = Long.parseLong(String.valueOf(jSONObject.opt("publishTime")));
                                } catch (Exception unused3) {
                                }
                            }
                            if (j2 == 0) {
                                try {
                                    j2 = Long.parseLong(String.valueOf(jSONObject2.opt("publishTime")));
                                } catch (Exception unused4) {
                                }
                            }
                            return Long.compare(j2, j);
                        }
                    });
                    int i8 = (iMax - i4) * i2;
                    ArrayList arrayList2 = new ArrayList();
                    int i9 = i8;
                    while (true) {
                        i3 = i8 + i2;
                        if (i9 >= Math.min(arrayList.size(), i3)) {
                            break;
                        }
                        VodItem vodItemH0 = h0((JSONObject) arrayList.get(i9));
                        if (vodItemH0 != null) {
                            arrayList2.add(vodItemH0);
                        }
                        i9++;
                    }
                    return new Object[]{arrayList2, Boolean.valueOf(i3 < arrayList.size())};
                }

                private static JSONObject D() throws JSONException {
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("n", "热门明星");
                    jSONObject.put("v", "hot");
                    jSONArray.put(jSONObject);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("n", "人气明星");
                    jSONObject2.put("v", "rank");
                    jSONArray.put(jSONObject2);
                    int i = 0;
                    while (true) {
                        String str = W;
                        if (i >= str.length()) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("key", "smode");
                            jSONObject3.put("name", "筛选");
                            jSONObject3.put("value", jSONArray);
                            return jSONObject3;
                        }
                        String strValueOf = String.valueOf(str.charAt(i));
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("n", strValueOf);
                        jSONObject4.put("v", "name:" + strValueOf);
                        jSONArray.put(jSONObject4);
                        i++;
                    }
                }

                private static String E(String... strArr) {
                    for (String str : strArr) {
                        if (!TextUtils.isEmpty(str) && !"null".equals(str)) {
                            return str;
                        }
                    }
                    return "";
                }

                private JSONObject F(String str, boolean z, boolean z2) {
                    try {
                        HashMap mapB0 = z ? b0() : d();
                        if (z && !this.h) {
                            try {
                                com.github.catvod.spider.merge.p036k.b.m(this.a + "/api/common/configs", null, b0());
                            } catch (Exception unused) {
                            }
                            this.h = true;
                        }
                        String strM = com.github.catvod.spider.merge.p036k.b.m(this.a + str, null, mapB0);
                        if (TextUtils.isEmpty(strM)) {
                            return new JSONObject();
                        }
                        JSONObject jSONObject = new JSONObject(strM);
                        return (z2 && (jSONObject.opt("data") instanceof String)) ? j(jSONObject) : jSONObject;
                    } catch (Exception unused2) {
                        return new JSONObject();
                    }
                }

                private static boolean G(String str) {
                    if (str == null) {
                        str = "";
                    }
                    String str2 = str.toLowerCase(Locale.US).split("\\?", 2)[0];
                    return str2.endsWith(".m3u8") || str2.contains("/m3u8/");
                }

                private static boolean H(String str) {
                    if (str == null) {
                        str = "";
                    }
                    String str2 = str.toLowerCase(Locale.US).split("\\?", 2)[0];
                    return str2.endsWith(".mp4") || str2.contains("/video/");
                }

                private List<int[]> I() {
                    ArrayList arrayList = this.x;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        return this.x;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        JSONArray jSONArrayOptJSONArray = F("/api/series/rank", false, false).optJSONArray("rankings");
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("rid")) {
                                    arrayList2.add(new int[]{jSONObjectOptJSONObject.optInt("rid"), i});
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                    if (arrayList2.isEmpty()) {
                        for (int[] iArr : X) {
                            arrayList2.add(new int[]{iArr[0], iArr[1]});
                        }
                    }
                    final HashMap map = new HashMap();
                    map.put(com.github.catvod.spider.merge.A.a.t(84, map, com.github.catvod.spider.merge.A.a.t(83, map, com.github.catvod.spider.merge.A.a.t(82, map, com.github.catvod.spider.merge.A.a.t(81, map, com.github.catvod.spider.merge.A.a.t(80, map, com.github.catvod.spider.merge.A.a.t(72, map, com.github.catvod.spider.merge.A.a.t(71, map, com.github.catvod.spider.merge.A.a.t(70, map, com.github.catvod.spider.merge.A.a.t(61, map, com.github.catvod.spider.merge.A.a.t(60, map, com.github.catvod.spider.merge.A.a.t(56, map, com.github.catvod.spider.merge.A.a.t(55, map, com.github.catvod.spider.merge.A.a.t(54, map, com.github.catvod.spider.merge.A.a.t(53, map, com.github.catvod.spider.merge.A.a.t(52, map, com.github.catvod.spider.merge.A.a.t(51, map, com.github.catvod.spider.merge.A.a.t(50, map, com.github.catvod.spider.merge.A.a.t(40, map, com.github.catvod.spider.merge.A.a.t(30, map, com.github.catvod.spider.merge.A.a.t(20, map, com.github.catvod.spider.merge.A.a.t(10, map, 1, 31), 2), 4), 38), 34), 35), 36), 20), 18), 5), 39), 22), 3), 9), 21), 13), 15), 12), 7), 10), 16), 85);
                    Collections.sort(arrayList2, new Comparator<int[]>() { // from class: com.github.catvod.spider.Hxq.2
                        @Override // java.util.Comparator
                        public int compare(int[] iArr2, int[] iArr3) {
                            Integer numValueOf = Integer.valueOf(iArr2[0]);
                            HashMap map2 = map;
                            int iIntValue = map2.containsKey(numValueOf) ? ((Integer) map2.get(Integer.valueOf(iArr2[0]))).intValue() : 100;
                            int iIntValue2 = map2.containsKey(Integer.valueOf(iArr3[0])) ? ((Integer) map2.get(Integer.valueOf(iArr3[0]))).intValue() : 100;
                            return iIntValue != iIntValue2 ? Integer.compare(iIntValue, iIntValue2) : Integer.compare(iArr3[0], iArr2[0]);
                        }
                    });
                    this.x = arrayList2;
                    return arrayList2;
                }

                private static String J(String str) {
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                        if (str == null) {
                            str = "";
                        }
                        byte[] bArrDigest = messageDigest.digest(str.getBytes(A));
                        StringBuilder sb = new StringBuilder();
                        for (byte b : bArrDigest) {
                            sb.append(String.format("%02x", Integer.valueOf(b & 255)));
                        }
                        return sb.toString();
                    } catch (Exception unused) {
                        return "";
                    }
                }

                private static ArrayList K(ArrayList arrayList) {
                    VodItem vodItem;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        List<VodItem> list = (List) it.next();
                        if (list != null) {
                            for (VodItem vodItem2 : list) {
                                if (vodItem2 != null && !TextUtils.isEmpty(vodItem2.a) && ((vodItem = (VodItem) linkedHashMap.get(vodItem2.a)) == null || vodItem2.e >= vodItem.e)) {
                                    linkedHashMap.put(vodItem2.a, vodItem2);
                                }
                            }
                        }
                    }
                    return c0(new ArrayList(linkedHashMap.values()));
                }

                private static String L(String str) {
                    String str2 = "";
                    String strTrim = str == null ? "" : str.trim();
                    if (TextUtils.isEmpty(strTrim)) {
                        return "";
                    }
                    boolean zStartsWith = strTrim.startsWith("/m3u8/");
                    String str3 = Q;
                    if (zStartsWith || strTrim.startsWith("/video/")) {
                        strTrim = str3.replaceAll("/+$", "") + strTrim;
                    }
                    try {
                        URI uriCreate = URI.create(strTrim);
                        String path = uriCreate.getPath() == null ? "" : uriCreate.getPath();
                        String rawQuery = uriCreate.getRawQuery() == null ? "" : uriCreate.getRawQuery();
                        String scheme = "https";
                        String host = URI.create(str3).getHost();
                        String host2 = uriCreate.getHost();
                        if (host2 != null && host2.contains("51touxiang.com")) {
                            host = URI.create(str3).getHost();
                        } else if (host2 != null) {
                            scheme = TextUtils.isEmpty(uriCreate.getScheme()) ? "https" : uriCreate.getScheme();
                            host = host2;
                        }
                        Matcher matcher = Pattern.compile("/m3u8/([A-Za-z0-9_]+)(?:\\.m3u8)?").matcher(path);
                        if (matcher.find()) {
                            String str4 = "/m3u8/" + matcher.group(1) + ".m3u8";
                            StringBuilder sb = new StringBuilder();
                            sb.append(scheme);
                            sb.append("://");
                            sb.append(host);
                            sb.append(str4);
                            if (!TextUtils.isEmpty(rawQuery)) {
                                str2 = "?" + rawQuery;
                            }
                            sb.append(str2);
                            return sb.toString();
                        }
                        if (Pattern.compile("/video/[A-Za-z0-9_]+\\.mp4$").matcher(path).find()) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(scheme);
                            sb2.append("://");
                            sb2.append(host);
                            sb2.append(path);
                            if (!TextUtils.isEmpty(rawQuery)) {
                                str2 = "?" + rawQuery;
                            }
                            sb2.append(str2);
                            return sb2.toString();
                        }
                        if (Pattern.compile("^[A-Za-z0-9_]{20,}$").matcher(strTrim).matches()) {
                            return str3.replaceAll("/+$", "") + "/m3u8/" + strTrim + ".m3u8";
                        }
                        if (strTrim.startsWith("http") && (strTrim.contains(".m3u8") || strTrim.contains(".mp4"))) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(scheme);
                            sb3.append("://");
                            sb3.append(host);
                            sb3.append(path);
                            if (!TextUtils.isEmpty(rawQuery)) {
                                str2 = "?" + rawQuery;
                            }
                            sb3.append(str2);
                            return sb3.toString();
                        }
                        return strTrim;
                    } catch (Exception unused) {
                    }
                }

                private static String M(List list, int i, int i2, boolean z, Integer num) {
                    int iMax;
                    int iMax2;
                    int iMax3 = Math.max(1, i);
                    int iMax4 = Math.max(1, i2);
                    if (num == null) {
                        iMax = list != null ? list.size() : 0;
                        iMax2 = z ? iMax3 + 1 : iMax3;
                    } else {
                        iMax = Math.max(0, num.intValue());
                        iMax2 = iMax != 0 ? Math.max(1, ((iMax + iMax4) - 1) / iMax4) : 1;
                    }
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    cVar.r(iMax3, iMax2, iMax4, iMax);
                    cVar.z(g0(list));
                    return cVar.toString();
                }

                private static Object[] N(ArrayList arrayList, int i) {
                    int iMax = Math.max(1, i);
                    int iMax2 = Math.max(1, 24);
                    int i2 = (iMax - 1) * iMax2;
                    return new Object[]{i2 >= arrayList.size() ? new ArrayList() : new ArrayList(arrayList.subList(i2, Math.min(arrayList.size(), i2 + iMax2))), Boolean.valueOf(i2 + iMax2 < arrayList.size())};
                }

                private static String O(JSONObject jSONObject) {
                    if (jSONObject == null) {
                        return "";
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("image");
                    if (jSONObjectOptJSONObject != null) {
                        String[] strArr = {"thumb", "poster", "url"};
                        for (int i = 0; i < 3; i++) {
                            String strOptString = jSONObjectOptJSONObject.optString(strArr[i]);
                            if (!TextUtils.isEmpty(strOptString)) {
                                return strOptString;
                            }
                        }
                    }
                    String[] strArr2 = {"thumb", "poster", "posterThumb", "pic"};
                    for (int i2 = 0; i2 < 4; i2++) {
                        String strOptString2 = jSONObject.optString(strArr2[i2]);
                        if (!TextUtils.isEmpty(strOptString2)) {
                            return strOptString2;
                        }
                    }
                    return "";
                }

                private static String P(String str, String str2) {
                    try {
                        String url = Proxy.getUrl();
                        if (TextUtils.isEmpty(url)) {
                            return "";
                        }
                        String str3 = url.contains("?") ? "&" : "?";
                        StringBuilder sb = new StringBuilder();
                        sb.append(url);
                        sb.append(str3);
                        sb.append("do=hxq&type=");
                        sb.append(str2);
                        sb.append("&url=");
                        if (str == null) {
                            str = "";
                        }
                        sb.append(l(Base64.encodeToString(str.getBytes(A), 2)));
                        return sb.toString();
                    } catch (Throwable unused) {
                        return "";
                    }
                }

                private JSONArray Q() throws JSONException {
                    String str;
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("n", "全部");
                    jSONObject.put("v", "-1");
                    jSONArray.put(jSONObject);
                    for (int[] iArr : (ArrayList) I()) {
                        JSONObject jSONObject2 = new JSONObject();
                        int i = iArr[0];
                        int i2 = 0;
                        while (true) {
                            int[][] iArr2 = X;
                            if (i2 >= iArr2.length) {
                                try {
                                    JSONArray jSONArrayOptJSONArray = F("/api/series/rank", false, false).optJSONArray("rankings");
                                    if (jSONArrayOptJSONArray == null) {
                                        str = "榜" + i;
                                        break;
                                        break;
                                    }
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= jSONArrayOptJSONArray.length()) {
                                            str = "榜" + i;
                                            break;
                                        }
                                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                                        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optInt("rid") == i) {
                                            String strTrim = jSONObjectOptJSONObject.optString("title").trim();
                                            if ("年榜".equals(strTrim)) {
                                                strTrim = Calendar.getInstance().get(1) + "年榜";
                                            }
                                            if (TextUtils.isEmpty(strTrim)) {
                                                strTrim = "榜" + i;
                                            }
                                            str = strTrim;
                                            break;
                                        }
                                        i3++;
                                    }
                                } catch (Exception unused) {
                                }
                            } else {
                                if (iArr2[i2][0] == i) {
                                    str = Y[i2];
                                    break;
                                }
                                i2++;
                            }
                        }
                        jSONObject2.put("n", str);
                        jSONObject2.put("v", String.valueOf(iArr[0]));
                        jSONArray.put(jSONObject2);
                    }
                    return jSONArray;
                }

                private static String R(JSONObject jSONObject) {
                    if (jSONObject == null) {
                        return "";
                    }
                    ArrayList arrayList = new ArrayList();
                    int iOptInt = jSONObject.optInt("category", 0);
                    HashMap map = U;
                    if (map.containsKey(Integer.valueOf(iOptInt))) {
                        arrayList.add((String) map.get(Integer.valueOf(iOptInt)));
                    }
                    Object objOpt = jSONObject.opt("count");
                    if (objOpt == null || "".equals(String.valueOf(objOpt))) {
                        objOpt = jSONObject.opt("lastSerialNo");
                    }
                    if (objOpt == null || "".equals(String.valueOf(objOpt))) {
                        objOpt = jSONObject.opt("totalEpisode");
                    }
                    if (objOpt != null && !"".equals(String.valueOf(objOpt)) && !"null".equals(String.valueOf(objOpt))) {
                        arrayList.add(objOpt + "集");
                    }
                    if (jSONObject.has("isFinished")) {
                        if (jSONObject.optBoolean("isFinished")) {
                            arrayList.add("完结");
                        } else {
                            arrayList.add("更新中");
                        }
                    }
                    String strE = E(jSONObject.optString("score"), jSONObject.optString("rankScore"));
                    if (!TextUtils.isEmpty(strE)) {
                        arrayList.add(strE);
                    }
                    return TextUtils.join(" · ", arrayList);
                }

                private ArrayList S(String str, boolean z) {
                    String str2;
                    if (TextUtils.isEmpty(str) || str.startsWith("ep_")) {
                        return new ArrayList();
                    }
                    try {
                        str2 = r(str)[0];
                    } catch (Exception unused) {
                        str2 = "";
                    }
                    if (TextUtils.isEmpty(str2)) {
                        return new ArrayList();
                    }
                    Object[] objArrW = w(str, str2);
                    JSONObject jSONObject = (JSONObject) objArrW[0];
                    int iIntValue = ((Integer) objArrW[1]).intValue();
                    ArrayList arrayListZ = Z(jSONObject);
                    if (!arrayListZ.isEmpty()) {
                        return arrayListZ;
                    }
                    if (iIntValue == 10401 || jSONObject == null) {
                        ArrayList arrayList = new ArrayList();
                        for (String str3 : this.q) {
                            if (!TextUtils.isEmpty(str3) && !str3.equals(str) && !arrayList.contains(str3)) {
                                arrayList.add(str3);
                            }
                        }
                        int iMin = z ? Math.min(2, arrayList.size()) : arrayList.size();
                        for (int i = 0; i < iMin; i++) {
                            String str4 = (String) arrayList.get(i);
                            Object[] objArrW2 = w(str4, str2);
                            ArrayList arrayListZ2 = Z((JSONObject) objArrW2[0]);
                            if (!arrayListZ2.isEmpty()) {
                                return arrayListZ2;
                            }
                            if (z) {
                                break;
                            }
                            if (((Integer) objArrW2[1]).intValue() == 10401 && X()) {
                                ArrayList arrayListZ3 = Z((JSONObject) w(str4, str2)[0]);
                                if (!arrayListZ3.isEmpty()) {
                                    return arrayListZ3;
                                }
                            }
                        }
                    }
                    if (z) {
                        return new ArrayList();
                    }
                    for (int i2 = 0; i2 < 3 && X(); i2++) {
                        Object[] objArrW3 = w(str, str2);
                        ArrayList arrayListZ4 = Z((JSONObject) objArrW3[0]);
                        if (!arrayListZ4.isEmpty()) {
                            return arrayListZ4;
                        }
                        if (((Integer) objArrW3[1]).intValue() != 10401) {
                            break;
                        }
                    }
                    return new ArrayList();
                }

                private ArrayList T(String str, boolean z) {
                    if (TextUtils.isEmpty(str)) {
                        return new ArrayList();
                    }
                    synchronized (this.r) {
                        try {
                            if (this.s.containsKey(str)) {
                                return new ArrayList((Collection) this.s.get(str));
                            }
                            ArrayList arrayListS = S(str, z);
                            if (!arrayListS.isEmpty()) {
                                this.s.put(str, new ArrayList(arrayListS));
                            }
                            return new ArrayList(arrayListS);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }

                private static String U(String str, String str2) {
                    String strL;
                    int i = 0;
                    int i2 = 1;
                    try {
                        URI uriCreate = URI.create(str2);
                        String strReplaceAll = Q.replaceAll("/+$", "");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        String rawQuery = uriCreate.getRawQuery();
                        if (!TextUtils.isEmpty(rawQuery)) {
                            String[] strArrSplit = rawQuery.split("&");
                            int length = strArrSplit.length;
                            int i3 = 0;
                            while (i3 < length) {
                                String str3 = strArrSplit[i3];
                                int iIndexOf = str3.indexOf(61);
                                String strSubstring = iIndexOf >= 0 ? str3.substring(i, iIndexOf) : str3;
                                String strSubstring2 = iIndexOf >= 0 ? str3.substring(iIndexOf + i2) : "";
                                try {
                                    strSubstring = URLDecoder.decode(strSubstring, "UTF-8");
                                    strSubstring2 = URLDecoder.decode(strSubstring2, "UTF-8");
                                } catch (Exception unused) {
                                }
                                linkedHashMap.put(strSubstring, strSubstring2);
                                i3++;
                                i = 0;
                                i2 = 1;
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        String[] strArr = {"pid", "utk", "uk", "spl", "t", "sign", "ip"};
                        for (int i4 = 0; i4 < 7; i4++) {
                            String str4 = strArr[i4];
                            if (linkedHashMap.containsKey(str4) && !TextUtils.isEmpty((CharSequence) linkedHashMap.get(str4))) {
                                if (sb.length() > 0) {
                                    sb.append("&");
                                }
                                sb.append(l(str4));
                                sb.append("=");
                                sb.append(l((String) linkedHashMap.get(str4)));
                            }
                        }
                        if (sb.length() > 0) {
                            rawQuery = sb.toString();
                        } else if (rawQuery == null) {
                            rawQuery = "";
                        }
                        String str5 = TextUtils.isEmpty(rawQuery) ? "" : "?" + rawQuery;
                        StringBuilder sb2 = new StringBuilder();
                        for (String str6 : str.split("\n", -1)) {
                            String strReplace = str6.replace("\r", "");
                            String strTrim = strReplace.trim();
                            if (TextUtils.isEmpty(strTrim) || strTrim.startsWith("#")) {
                                sb2.append(strReplace);
                            } else {
                                if (strTrim.startsWith("http://") || strTrim.startsWith("https://")) {
                                    strL = L(strTrim);
                                } else if (strTrim.startsWith("/")) {
                                    strL = strReplaceAll + strTrim;
                                } else {
                                    String path = uriCreate.getPath() == null ? "/" : uriCreate.getPath();
                                    int iLastIndexOf = path.lastIndexOf(47);
                                    strL = URI.create(strReplaceAll + (iLastIndexOf >= 0 ? path.substring(0, iLastIndexOf + 1) : "/")).resolve(strTrim).toString();
                                }
                                if (!strL.contains("?") && !TextUtils.isEmpty(str5)) {
                                    strL = strL + str5;
                                }
                                sb2.append(strL);
                            }
                            sb2.append("\n");
                        }
                        return sb2.toString();
                    } catch (Exception unused2) {
                        return str;
                    }
                }

                private static String V() {
                    StringBuilder sb = new StringBuilder(16);
                    Random random = new Random();
                    for (int i = 0; i < 16; i++) {
                        sb.append("0123456789abcdef".charAt(random.nextInt("0123456789abcdef".length())));
                    }
                    return sb.toString();
                }

                private static String W() {
                    StringBuilder sb = new StringBuilder(20);
                    Random random = new Random();
                    for (int i = 0; i < 20; i++) {
                        sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(random.nextInt("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".length())));
                    }
                    return sb.toString();
                }

                private boolean X() {
                    if (this.m) {
                        return false;
                    }
                    this.d = V();
                    this.e = V();
                    this.b = System.currentTimeMillis() - 1209600000;
                    String strW = W();
                    this.c = strW;
                    this.g = J(strW);
                    this.f = b(J, K, this.c);
                    this.h = false;
                    return true;
                }

                private String Y(String str, JSONObject jSONObject) {
                    if (TextUtils.isEmpty(this.j)) {
                        return "";
                    }
                    try {
                        String strA = com.github.catvod.spider.merge.p036k.b.f(this.j + "/" + str, jSONObject.toString(), d()).a();
                        if (TextUtils.isEmpty(strA)) {
                            return "";
                        }
                        JSONObject jSONObject2 = new JSONObject(strA);
                        return E(jSONObject2.optString("result"), jSONObject2.optString("data"));
                    } catch (Exception unused) {
                        return "";
                    }
                }

                private ArrayList Z(JSONObject jSONObject) {
                    JSONArray jSONArrayOptJSONArray;
                    String str;
                    String strTrim;
                    String str2;
                    String strL;
                    ArrayList arrayList = new ArrayList();
                    if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("datas")) == null) {
                        return arrayList;
                    }
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString("data");
                            if (!TextUtils.isEmpty(strOptString)) {
                                String strI = i();
                                if (TextUtils.isEmpty(strI)) {
                                    strI = i();
                                }
                                try {
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("data", strOptString);
                                    jSONObject2.put("extra", strI);
                                    jSONObject2.put("smid", strI);
                                    jSONObject2.put("uid", this.c);
                                    String strY = Y("dec", jSONObject2);
                                    if (TextUtils.isEmpty(strY)) {
                                        if (!TextUtils.isEmpty(strOptString)) {
                                            try {
                                                byte[] bArrDecode = Base64.decode(strOptString, 0);
                                                StringBuilder sb = new StringBuilder();
                                                if (strI == null) {
                                                    strI = "";
                                                }
                                                sb.append(strI);
                                                sb.append(L);
                                                String strJ = J(sb.toString());
                                                String strSubstring = strJ.substring(0, 16);
                                                Charset charset = A;
                                                byte[] bArrC = c(bArrDecode, strSubstring.getBytes(charset), strJ.substring(16, 32).getBytes(charset));
                                                str = bArrC.length == 0 ? "" : new String(bArrC, charset);
                                            } catch (Exception unused) {
                                            }
                                        }
                                        strTrim = str.trim();
                                    } else {
                                        strTrim = strY.trim();
                                    }
                                } catch (Exception unused2) {
                                }
                                if (TextUtils.isEmpty(strTrim)) {
                                    str2 = "";
                                } else {
                                    try {
                                        JSONObject jSONObject3 = new JSONObject(strTrim);
                                        String[] strArr = {"playUrl", "url", "page", "m3u8"};
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 < 4) {
                                                String strOptString2 = jSONObject3.optString(strArr[i2]);
                                                if (TextUtils.isEmpty(strOptString2)) {
                                                    i2++;
                                                } else {
                                                    strL = L(strOptString2);
                                                }
                                            } else {
                                                strTrim = jSONObject3.toString();
                                                Matcher matcher = Pattern.compile("https?://[^\\s\"']+/(?:m3u8|video)/[A-Za-z0-9_]+(?:\\.m3u8|\\.mp4)?").matcher(strTrim);
                                                if (matcher.find()) {
                                                    strL = L(matcher.group(0));
                                                } else {
                                                    Matcher matcher2 = Pattern.compile("/m3u8/([A-Za-z0-9_]{20,})(?:\\.m3u8)?").matcher(strTrim);
                                                    str2 = matcher2.find() ? Q.replaceAll("/+$", "") + "/m3u8/" + matcher2.group(1) + ".m3u8" : "";
                                                }
                                            }
                                            str2 = strL;
                                        }
                                    } catch (Exception unused3) {
                                    }
                                }
                                if (!TextUtils.isEmpty(str2) && !arrayList.contains(str2)) {
                                    arrayList.add(str2);
                                }
                            }
                        }
                    }
                    return arrayList;
                }

                static double a(JSONObject jSONObject) {
                    String[] strArr = {"rank", "rankScore", "score"};
                    for (int i = 0; i < 3; i++) {
                        String str = strArr[i];
                        try {
                            if (jSONObject.has(str)) {
                                return Double.parseDouble(String.valueOf(jSONObject.opt(str)));
                            }
                            continue;
                        } catch (Exception unused) {
                        }
                    }
                    return 0.0d;
                }

                private static JSONArray a0(String str) throws JSONException {
                    JSONArray jSONArray = new JSONArray();
                    String[][] strArr = (String[][]) V.get(str);
                    if (strArr == null) {
                        strArr = new String[][]{new String[]{"全部", "-1"}};
                    }
                    JSONArray jSONArray2 = new JSONArray();
                    for (String[] strArr2 : strArr) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", strArr2[0]);
                        jSONObject.put("v", strArr2[1]);
                        jSONArray2.put(jSONObject);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("key", "cid");
                    jSONObject2.put("name", "类型");
                    jSONObject2.put("value", jSONArray2);
                    jSONArray.put(jSONObject2);
                    JSONArray jSONArray3 = new JSONArray();
                    String[][] strArr3 = {new String[]{"最新", "new"}, new String[]{"最热", "hot"}, new String[]{"好评", "score"}};
                    for (int i = 0; i < 3; i++) {
                        String[] strArr4 = strArr3[i];
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("n", strArr4[0]);
                        jSONObject3.put("v", strArr4[1]);
                        jSONArray3.put(jSONObject3);
                    }
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("key", "sort");
                    jSONObject4.put("name", "排序");
                    jSONObject4.put("value", jSONArray3);
                    jSONArray.put(new JSONArray().put(jSONObject4).optJSONObject(0));
                    JSONArray jSONArray4 = new JSONArray();
                    String[][] strArr5 = {new String[]{"全部", "-1"}, new String[]{"2027", "2027"}, new String[]{"2026", "2026"}, new String[]{"2025", "2025"}, new String[]{"2024", "2024"}, new String[]{"2023", "2023"}, new String[]{"2022", "2022"}, new String[]{"2021", "2021"}, new String[]{"2020", "2020"}, new String[]{"2015-2019", "2015-2019"}, new String[]{"更早", "1-2014"}};
                    for (int i2 = 0; i2 < 11; i2++) {
                        String[] strArr6 = strArr5[i2];
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("n", strArr6[0]);
                        jSONObject5.put("v", strArr6[1]);
                        jSONArray4.put(jSONObject5);
                    }
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put("key", "year");
                    jSONObject6.put("name", "年份");
                    jSONObject6.put("value", jSONArray4);
                    jSONArray.put(jSONObject6);
                    return jSONArray;
                }

                private static String b(byte[] bArr, byte[] bArr2, String str) {
                    try {
                        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                        cipher.init(1, new SecretKeySpec(bArr, "AES"), new IvParameterSpec(bArr2));
                        if (str == null) {
                            str = "";
                        }
                        return Base64.encodeToString(cipher.doFinal(str.getBytes(A)), 2);
                    } catch (Exception unused) {
                        return "";
                    }
                }

                private HashMap b0() {
                    String str = "{\"emu\":0,\"ou\":0,\"it\":" + this.b + ",\"iit\":" + this.b + ",\"bs\":0,\"uid\":\"" + this.c + "\",\"pc\":0,\"tm\":81,\"d8m\":\"0,0,0,0,0,0,0,4\",\"md\":\"" + F + "\",\"maker\":\"" + G + "\",\"osv\":\"" + H + "\",\"br\":95,\"rpc\":0,\"scc\":2,\"plc\":6,\"toc\":19,\"tsc\":10,\"ts\":" + System.currentTimeMillis() + ",\"pa\":1,\"crec\":0,\"nw\":2,\"px\":\"0\",\"isp\":\"\",\"ai\":\"" + this.d + "\",\"oa\":\"" + this.e + "\",\"dpc\":0,\"dsc\":0,\"qpc\":0,\"apad\":0,\"pk\":\"com.babycloud.hanju\"}";
                    String strSubstring = this.g.substring(0, 16);
                    Charset charset = A;
                    String strB = b(strSubstring.getBytes(charset), this.g.substring(16, 32).getBytes(charset), str);
                    HashMap mapD = d();
                    mapD.put("said", this.d);
                    mapD.put("uk", this.f);
                    mapD.put("sign", strB);
                    if (!TextUtils.isEmpty(this.k)) {
                        mapD.put("auth-token", this.k);
                    }
                    if (!TextUtils.isEmpty(this.l)) {
                        mapD.put("auth-uid", this.l);
                    }
                    return mapD;
                }

                private static byte[] c(byte[] bArr, byte[] bArr2, byte[] bArr3) {
                    try {
                        try {
                            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                            cipher.init(2, new SecretKeySpec(bArr2, "AES"), new IvParameterSpec(bArr3));
                            return cipher.doFinal(bArr);
                        } catch (Exception unused) {
                            Cipher cipher2 = Cipher.getInstance("AES/CBC/NoPadding");
                            cipher2.init(2, new SecretKeySpec(bArr2, "AES"), new IvParameterSpec(bArr3));
                            byte[] bArrDoFinal = cipher2.doFinal(bArr);
                            int length = bArrDoFinal.length;
                            while (length > 0 && bArrDoFinal[length - 1] == 0) {
                                length--;
                            }
                            return length == bArrDoFinal.length ? bArrDoFinal : Arrays.copyOf(bArrDoFinal, length);
                        }
                    } catch (Exception unused2) {
                        return new byte[0];
                    }
                }

                private static ArrayList c0(ArrayList arrayList) {
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    Collections.sort(arrayList2, new Comparator<VodItem>() { // from class: com.github.catvod.spider.Hxq.1
                        @Override // java.util.Comparator
                        public int compare(VodItem vodItem, VodItem vodItem2) {
                            return Long.compare(vodItem2.e, vodItem.e);
                        }
                    });
                    return arrayList2;
                }

                private static HashMap d() {
                    HashMap map = new HashMap();
                    map.put("vc", D);
                    map.put("vn", C);
                    map.put("ch", E);
                    map.put("app", "hj");
                    map.put("User-Agent", I);
                    map.put("Accept-Encoding", "gzip");
                    map.put("Connection", "Keep-Alive");
                    return map;
                }

                private static VodItem d0(JSONObject jSONObject) {
                    int i;
                    int i2;
                    String str;
                    int i3 = 0;
                    if (jSONObject == null) {
                        return null;
                    }
                    String strOptString = jSONObject.optString(jSONObject.has("sid") ? "sid" : "id");
                    String strTrim = jSONObject.optString("name").trim();
                    if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strTrim)) {
                        return null;
                    }
                    try {
                        i = Integer.parseInt(String.valueOf(jSONObject.opt("fansCount")));
                    } catch (Exception unused) {
                        i = 0;
                    }
                    try {
                        i2 = Integer.parseInt(String.valueOf(jSONObject.opt("rank")));
                    } catch (Exception unused2) {
                        i2 = Integer.MAX_VALUE;
                    }
                    VodItem vodItem = new VodItem(i3);
                    vodItem.a = "star|" + strOptString + "|" + strTrim;
                    vodItem.b = strTrim;
                    vodItem.c = E(jSONObject.optString("thumb"), O(jSONObject));
                    if (i > 0) {
                        str = "粉丝 " + i;
                    } else {
                        str = "明星";
                    }
                    vodItem.d = str;
                    vodItem.f = i;
                    vodItem.g = i2;
                    return vodItem;
                }

                private static ArrayList e(JSONArray jSONArray) {
                    ArrayList<JSONObject> arrayList = new ArrayList();
                    if (jSONArray != null) {
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject != null) {
                                arrayList.add(jSONObjectOptJSONObject);
                            }
                        }
                    }
                    if ("0".equals("") || "1".equals("")) {
                        int i2 = Integer.parseInt("");
                        ArrayList arrayList2 = new ArrayList();
                        for (JSONObject jSONObject : arrayList) {
                            Integer numValueOf = null;
                            if (jSONObject != null) {
                                if (jSONObject.has("isFinished")) {
                                    numValueOf = Integer.valueOf(jSONObject.optBoolean("isFinished") ? 1 : 0);
                                } else if (jSONObject.has("finished")) {
                                    try {
                                        numValueOf = Integer.valueOf(Integer.parseInt(String.valueOf(jSONObject.opt("finished"))) != 0 ? 1 : 0);
                                    } catch (Exception unused) {
                                        numValueOf = Integer.valueOf(jSONObject.optBoolean("finished") ? 1 : 0);
                                    }
                                }
                            }
                            if (numValueOf != null && numValueOf.intValue() == i2) {
                                arrayList2.add(jSONObject);
                            }
                        }
                        arrayList = arrayList2;
                    }
                    if ("new".equals("")) {
                        Collections.sort(arrayList, new Comparator<JSONObject>() { // from class: com.github.catvod.spider.Hxq.4
                            @Override // java.util.Comparator
                            public int compare(JSONObject jSONObject2, JSONObject jSONObject3) {
                                long j;
                                long j2 = 0;
                                try {
                                    j = Long.parseLong(String.valueOf(jSONObject2.opt("publishTime")));
                                } catch (Exception unused2) {
                                    j = 0;
                                }
                                try {
                                    j2 = Long.parseLong(String.valueOf(jSONObject3.opt("publishTime")));
                                } catch (Exception unused3) {
                                }
                                return Long.compare(j2, j);
                            }
                        });
                    } else if ("hot".equals("")) {
                        Collections.sort(arrayList, new Comparator<JSONObject>() { // from class: com.github.catvod.spider.Hxq.5
                            @Override // java.util.Comparator
                            public int compare(JSONObject jSONObject2, JSONObject jSONObject3) {
                                return Double.compare(Hxq.a(jSONObject3), Hxq.a(jSONObject2));
                            }
                        });
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        VodItem vodItemH0 = h0((JSONObject) it.next());
                        if (vodItemH0 != null) {
                            arrayList3.add(vodItemH0);
                        }
                    }
                    return arrayList3;
                }

                private static ArrayList e0(JSONArray jSONArray) {
                    ArrayList arrayList = new ArrayList();
                    if (jSONArray == null) {
                        return arrayList;
                    }
                    for (int i = 0; i < jSONArray.length(); i++) {
                        VodItem vodItemD0 = d0(jSONArray.optJSONObject(i));
                        if (vodItemD0 != null) {
                            String str = vodItemD0.d;
                            if (str == null) {
                                str = "明星";
                            }
                            if (!str.startsWith("明星")) {
                                vodItemD0.d = "明星 · ".concat(str);
                            }
                            arrayList.add(vodItemD0);
                        }
                    }
                    return arrayList;
                }

                private static String f(String str) {
                    String strTrim = str == null ? "" : str.trim();
                    if (TextUtils.isEmpty(strTrim)) {
                        return "";
                    }
                    try {
                        try {
                            int length = strTrim.length() % 4;
                            if (length > 0) {
                                strTrim = strTrim + "====".substring(length);
                            }
                            return new String(Base64.decode(strTrim, 0), A);
                        } catch (Exception unused) {
                            return URLDecoder.decode(str, "UTF-8");
                        }
                    } catch (Exception unused2) {
                        return str;
                    }
                }

                private static String f0(String str) {
                    return TextUtils.isEmpty(str) ? "" : str.replaceAll("(?is)<script[^>]*>.*?</script>", "").replaceAll("(?is)<style[^>]*>.*?</style>", "").replaceAll("(?i)<br\\s*/?>", "\n").replaceAll("<[^>]+>", "").replaceAll("\\s+\\n", "\n").replace("&nbsp;", " ").replace("&amp;", "&").replace("&quot;", "\"").replace("&#39;", "'").replace("&lt;", "<").replace("&gt;", ">").trim();
                }

                private static void f1(String str, com.github.catvod.spider.merge.p028c.e eVar) {
                    if (str == null || str.isEmpty()) {
                        eVar.i("");
                        eVar.f("");
                        eVar.g("");
                        eVar.h("");
                        return;
                    }
                    String strTrim = "";
                    String strTrim2 = "";
                    String strTrim3 = "";
                    StringBuilder sb = new StringBuilder();
                    for (String str2 : str.split("\n")) {
                        String strTrim4 = str2.trim();
                        if (!strTrim4.isEmpty()) {
                            if (strTrim4.startsWith("导演:") || strTrim4.startsWith("导演：")) {
                                strTrim = strTrim4.substring(3).trim();
                            } else if (strTrim4.startsWith("主演:") || strTrim4.startsWith("主演：")) {
                                strTrim2 = strTrim4.substring(3).trim();
                            } else if (strTrim4.startsWith("制片国家/地区:") || strTrim4.startsWith("制片国家/地区：")) {
                                strTrim3 = strTrim4.substring(8).trim();
                            } else if (!strTrim4.startsWith("编剧:") && !strTrim4.startsWith("编剧：") && !strTrim4.startsWith("类型:") && !strTrim4.startsWith("类型：") && !strTrim4.startsWith("语言:") && !strTrim4.startsWith("语言：") && !strTrim4.startsWith("集数:") && !strTrim4.startsWith("集数：") && !strTrim4.startsWith("又名:") && !strTrim4.startsWith("又名：")) {
                                sb.append(strTrim4);
                                sb.append("\n");
                            }
                        }
                    }
                    String strTrim5 = sb.toString().trim();
                    eVar.i(strTrim);
                    eVar.f(strTrim2);
                    eVar.g(strTrim3);
                    eVar.h(strTrim5);
                }

                private String g(List<Episode> list, boolean z) {
                    int size;
                    String str;
                    int i = 0;
                    int i2 = 1;
                    if (list.isEmpty()) {
                        return "";
                    }
                    if (!z) {
                        size = 1;
                        break;
                    }
                    int iMin = Math.min(2, list.size());
                    int i3 = 0;
                    while (true) {
                        if (i3 < iMin) {
                            Episode episode = list.get(i3);
                            if (episode != null && !TextUtils.isEmpty(episode.a) && !episode.a.startsWith("ep_")) {
                                ArrayList arrayListT = T(episode.a, true);
                                if (arrayListT.size() > 1) {
                                    size = arrayListT.size();
                                    break;
                                }
                                if (arrayListT.size() == 1) {
                                }
                            }
                            i3++;
                        }
                        size = 1;
                        break;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Episode episode2 : list) {
                        int i4 = episode2.b;
                        if (i4 <= 0) {
                            i4 = 1;
                        }
                        String str2 = episode2.c;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String strTrim = str2.replaceAll("[$#]+", " ").trim();
                        String str3 = episode2.a;
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (size <= i2 || TextUtils.isEmpty(str3) || str3.startsWith("ep_")) {
                            String str4 = "第" + i4 + "集";
                            if (!TextUtils.isEmpty(strTrim)) {
                                str4 = "第" + i4 + "集 " + strTrim;
                            }
                            StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a(str4);
                            sbA.append("$");
                            sbA.append(str3);
                            arrayList.add(sbA.toString());
                            i = 0;
                        } else {
                            int i5 = 0;
                            while (i5 < size) {
                                if (i5 != 0 || TextUtils.isEmpty(strTrim)) {
                                    str = "第" + i4 + "集 " + (i5 + 1) + "/" + size;
                                } else {
                                    str = "第" + i4 + "集 " + (strTrim.length() > 12 ? strTrim.substring(i, 12) : strTrim) + " " + (i5 + 1) + "/" + size;
                                }
                                StringBuilder sbA2 = com.github.catvod.spider.merge.p026a.a.a(str.replaceAll("[$#]+", " ").trim());
                                sbA2.append("$");
                                sbA2.append(str3);
                                sbA2.append("~~");
                                sbA2.append(i5);
                                arrayList.add(sbA2.toString());
                                i5++;
                                i = 0;
                            }
                        }
                        i2 = 1;
                    }
                    return TextUtils.join("#", arrayList);
                }

                private static ArrayList g0(List list) {
                    com.github.catvod.spider.merge.p028c.e eVar;
                    ArrayList arrayList = new ArrayList();
                    if (list == null) {
                        return arrayList;
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        VodItem vodItem = (VodItem) it.next();
                        if (vodItem == null) {
                            eVar = null;
                        } else {
                            String str = vodItem.a;
                            String str2 = vodItem.b;
                            String str3 = vodItem.c;
                            String str4 = vodItem.d;
                            if (str4 == null) {
                                str4 = "";
                            }
                            eVar = new com.github.catvod.spider.merge.p028c.e(str, str2, str3, str4);
                        }
                        if (eVar != null) {
                            arrayList.add(eVar);
                        }
                    }
                    return arrayList;
                }

                private static HashMap h() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", R);
                    map.put("Accept", "*/*");
                    return map;
                }

                private static VodItem h0(JSONObject jSONObject) {
                    long j;
                    VodItem vodItem = null;
                    if (jSONObject == null) {
                        return null;
                    }
                    String strE = E(jSONObject.optString("sid"), jSONObject.optString("seriesId"), jSONObject.optString("id"));
                    String strE2 = E(jSONObject.optString("name"), jSONObject.optString("title"));
                    if (!TextUtils.isEmpty(strE) && !TextUtils.isEmpty(strE2)) {
                        vodItem = new VodItem(0);
                        vodItem.a = strE;
                        vodItem.b = strE2;
                        vodItem.c = O(jSONObject);
                        vodItem.d = R(jSONObject);
                        try {
                            j = Long.parseLong(String.valueOf(jSONObject.opt("updateTime")));
                        } catch (Exception unused) {
                            j = 0;
                        }
                        if (j == 0) {
                            try {
                                j = Long.parseLong(String.valueOf(jSONObject.opt("publishTime")));
                            } catch (Exception unused2) {
                            }
                        }
                        vodItem.e = j;
                    }
                    return vodItem;
                }

                private String i() {
                    return TextUtils.isEmpty(this.g) ? J(this.c) : this.g;
                }

                private JSONObject j(JSONObject jSONObject) {
                    try {
                        String strOptString = jSONObject.optString("data");
                        if (TextUtils.isEmpty(strOptString)) {
                            return jSONObject;
                        }
                        String strOptString2 = jSONObject.optString("key");
                        if (TextUtils.isEmpty(strOptString2)) {
                            String strOptString3 = jSONObject.optString("ts");
                            if (!TextUtils.isEmpty(strOptString3)) {
                                strOptString2 = J(this.c + strOptString3);
                            }
                        }
                        if (TextUtils.isEmpty(strOptString2)) {
                            return jSONObject;
                        }
                        String strJ = J(strOptString2 + L);
                        byte[] bArrDecode = Base64.decode(strOptString, 0);
                        String strSubstring = strJ.substring(0, 16);
                        Charset charset = A;
                        return new JSONObject(new String(c(bArrDecode, strSubstring.getBytes(charset), strJ.substring(16, 32).getBytes(charset)), charset).replaceAll("[\\x00-\\x1f\\x7f-\\x9f]", ""));
                    } catch (Exception unused) {
                        return jSONObject;
                    }
                }

                /* JADX WARN: Code duplicated, block: B:47:0x00c5  */
                private String k(String str) {
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    String strOptString;
                    String str6 = str;
                    String[] strArrSplit = str6.split("\\|", 3);
                    String string = "";
                    String str7 = strArrSplit.length > 1 ? strArrSplit[1] : "";
                    String strE = strArrSplit.length > 2 ? strArrSplit[2] : "";
                    if (TextUtils.isEmpty(strE) && !TextUtils.isEmpty(str7)) {
                        strE = str7;
                    }
                    JSONObject jSONObjectX = x(1, strE, "star");
                    JSONArray jSONArrayOptJSONArray = jSONObjectX.optJSONArray("starList");
                    if (jSONArrayOptJSONArray != null) {
                        int i = 0;
                        while (true) {
                            if (i >= jSONArrayOptJSONArray.length()) {
                                strOptString = "";
                                break;
                            }
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject != null && (String.valueOf(jSONObjectOptJSONObject.opt("sid")).equals(str7) || strE.equals(jSONObjectOptJSONObject.optString("name")))) {
                                string = jSONObjectOptJSONObject.optString("thumb");
                                strOptString = jSONObjectOptJSONObject.optString("fansCount");
                                strE = E(jSONObjectOptJSONObject.optString("name"), strE);
                                break;
                            }
                            i++;
                        }
                        if (TextUtils.isEmpty(string) && jSONArrayOptJSONArray.length() > 0) {
                            string = jSONArrayOptJSONArray.optJSONObject(0).optString("thumb");
                        }
                        String str8 = string;
                        string = strOptString;
                        str2 = str8;
                    } else {
                        str2 = "";
                    }
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectX.optJSONArray("seriesList");
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    if (jSONArrayOptJSONArray2 != null) {
                        int i2 = 0;
                        while (i2 < jSONArrayOptJSONArray2.length() && arrayList2.size() < 6) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                            if (jSONObjectOptJSONObject2 == null) {
                                str4 = str2;
                            } else {
                                String strOptString2 = jSONObjectOptJSONObject2.optString("sid");
                                String strTrim = jSONObjectOptJSONObject2.optString("name").trim();
                                if (TextUtils.isEmpty(strOptString2)) {
                                    str4 = str2;
                                } else if (TextUtils.isEmpty(strTrim)) {
                                    str4 = str2;
                                } else {
                                    ArrayList arrayListS = s(strOptString2, null);
                                    if (arrayListS.isEmpty()) {
                                        str4 = str2;
                                    } else {
                                        String strTrim2 = strTrim.replaceAll("[$#]+", " ").trim();
                                        if (!TextUtils.isEmpty(strTrim2)) {
                                            strOptString2 = strTrim2;
                                        }
                                        arrayList2.add(strOptString2);
                                        ArrayList arrayList3 = new ArrayList();
                                        Iterator it = arrayListS.iterator();
                                        while (it.hasNext()) {
                                            Episode episode = (Episode) it.next();
                                            StringBuilder sb = new StringBuilder();
                                            Iterator it2 = it;
                                            String str9 = str2;
                                            sb.append("[");
                                            sb.append(strOptString2);
                                            sb.append("]第");
                                            sb.append(episode.b);
                                            sb.append("集");
                                            String string2 = sb.toString();
                                            if (TextUtils.isEmpty(episode.c)) {
                                                str5 = strOptString2;
                                            } else {
                                                str5 = strOptString2;
                                                String strTrim3 = episode.c.replaceAll("[$#]+", " ").trim();
                                                if (!TextUtils.isEmpty(strTrim3)) {
                                                    string2 = string2 + " " + strTrim3;
                                                }
                                            }
                                            if (!episode.d) {
                                                arrayList3.add(episode.a);
                                            }
                                            StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a(string2);
                                            sbA.append("$");
                                            sbA.append(episode.a);
                                            arrayList.add(sbA.toString());
                                            strOptString2 = str5;
                                            it = it2;
                                            str2 = str9;
                                        }
                                        str4 = str2;
                                        if (!arrayList3.isEmpty()) {
                                            ArrayList arrayList4 = new ArrayList(arrayList3);
                                            for (String str10 : this.q) {
                                                if (!arrayList4.contains(str10)) {
                                                    arrayList4.add(str10);
                                                }
                                            }
                                            this.q = arrayList4;
                                        }
                                    }
                                }
                            }
                            i2++;
                            str2 = str4;
                        }
                    }
                    String str11 = str2;
                    if (TextUtils.isEmpty(string)) {
                        string = "明星";
                    } else {
                        try {
                            string = "粉丝 " + Integer.parseInt(string);
                        } catch (Exception unused) {
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        StringBuilder sbA2 = com.github.catvod.spider.merge.p026a.a.a(string);
                        sbA2.append(" · ");
                        sbA2.append(arrayList2.size());
                        sbA2.append("部可播");
                        string = sbA2.toString();
                    }
                    if (arrayList.isEmpty()) {
                        ArrayList arrayList5 = new ArrayList();
                        if (jSONArrayOptJSONArray2 != null) {
                            for (int i3 = 0; i3 < Math.min(15, jSONArrayOptJSONArray2.length()); i3++) {
                                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i3);
                                if (jSONObjectOptJSONObject3 != null && !TextUtils.isEmpty(jSONObjectOptJSONObject3.optString("name"))) {
                                    arrayList5.add(jSONObjectOptJSONObject3.optString("name"));
                                }
                            }
                        }
                        arrayList.add("暂无直链，请搜索剧名$");
                        str3 = "韩小圈明星 · " + strE + "\n" + TextUtils.join(" / ", arrayList5);
                    } else {
                        str3 = "韩小圈明星 · " + strE + "\n作品：" + TextUtils.join("、", arrayList2);
                    }
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    eVar.j(str6);
                    if (!TextUtils.isEmpty(strE)) {
                        str6 = strE;
                    }
                    eVar.k(str6);
                    eVar.l(str11);
                    eVar.o(string);
                    eVar.f(strE);
                    eVar.h(str3);
                    eVar.m("韩小圈");
                    eVar.n(TextUtils.join("#", arrayList));
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(eVar);
                    return com.github.catvod.spider.merge.p028c.c.i(arrayList6);
                }

                private static String l(String str) {
                    try {
                        return URLEncoder.encode(str == null ? "" : str, "UTF-8");
                    } catch (Exception unused) {
                        return str == null ? "" : str;
                    }
                }

                private static String m(HashMap map, String... strArr) {
                    for (String str : strArr) {
                        String str2 = (String) map.get(str);
                        if (!TextUtils.isEmpty(str2)) {
                            return str2;
                        }
                    }
                    return "";
                }

                private ArrayList n(String str, JSONObject[] jSONObjectArr) {
                    JSONObject jSONObjectY = y(str);
                    if (jSONObjectArr.length > 0) {
                        jSONObjectArr[0] = jSONObjectY;
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObjectY.optJSONArray("buckets");
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet = new HashSet();
                    if (jSONArrayOptJSONArray != null) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject != null) {
                                String strTrim = jSONObjectOptJSONObject.optString("sid").trim();
                                if (!TextUtils.isEmpty(strTrim) && !hashSet.contains(strTrim)) {
                                    hashSet.add(strTrim);
                                    String strTrim2 = jSONObjectOptJSONObject.optString("title", "正片").trim();
                                    if (TextUtils.isEmpty(strTrim2)) {
                                        strTrim2 = "正片";
                                    }
                                    String strTrim3 = strTrim2.replaceAll("[$#]+", " ").trim();
                                    if (TextUtils.isEmpty(strTrim3)) {
                                        strTrim3 = "正片";
                                    }
                                    HashMap map = new HashMap();
                                    map.put("sid", strTrim);
                                    map.put("title", strTrim3);
                                    arrayList.add(map);
                                }
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        HashMap map2 = new HashMap();
                        map2.put("sid", str);
                        map2.put("title", "正片");
                        arrayList.add(map2);
                    }
                    return arrayList;
                }

                private ArrayList o(String str, String str2, String str3, String str4) {
                    ArrayList arrayList;
                    HashMap map;
                    String str5 = TextUtils.isEmpty(str) ? "1" : str;
                    String strTrim = TextUtils.isEmpty(str2) ? "-1" : str2.trim();
                    String strTrim2 = TextUtils.isEmpty(str3) ? "new" : str3.trim();
                    String strTrim3 = TextUtils.isEmpty(str4) ? "-1" : str4.trim();
                    String str6 = "_cate_all|" + str5 + "|" + strTrim + "|" + strTrim2 + "|" + strTrim3;
                    HashMap map2 = this.t;
                    if (map2.containsKey(str6)) {
                        return new ArrayList((Collection) map2.get(str6));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    HashSet hashSet = new HashSet();
                    int i = 1;
                    int i2 = 0;
                    while (true) {
                        if (i > 60) {
                            arrayList = arrayList2;
                            map = map2;
                            break;
                        }
                        int i3 = i;
                        HashSet hashSet2 = hashSet;
                        arrayList = arrayList2;
                        map = map2;
                        Object[] objArrP = p(i, str5, strTrim, strTrim2, strTrim3);
                        List<VodItem> list = (List) objArrP[0];
                        boolean zBooleanValue = ((Boolean) objArrP[1]).booleanValue();
                        int i4 = 0;
                        for (VodItem vodItem : list) {
                            if (vodItem != null && !TextUtils.isEmpty(vodItem.a) && !hashSet2.contains(vodItem.a)) {
                                hashSet2.add(vodItem.a);
                                arrayList.add(vodItem);
                                i4++;
                            }
                        }
                        int i5 = (list.isEmpty() || i4 == 0) ? i2 + 1 : 0;
                        if (i5 >= 1 || !zBooleanValue) {
                            break;
                        }
                        i = i3 + 1;
                        arrayList2 = arrayList;
                        hashSet = hashSet2;
                        i2 = i5;
                        map2 = map;
                    }
                    ArrayList arrayListC0 = "new".equals(strTrim2) ? c0(arrayList) : arrayList;
                    map.put(str6, new ArrayList(arrayListC0));
                    return arrayListC0;
                }

                private Object[] p(int i, String str, String str2, String str3, String str4) {
                    int iMax = Math.max(1, i);
                    if (TextUtils.isEmpty(str)) {
                        str = "1";
                    }
                    String strTrim = TextUtils.isEmpty(str2) ? "-1" : str2.trim();
                    String strTrim2 = TextUtils.isEmpty(str3) ? "hot" : str3.trim();
                    String strTrim3 = TextUtils.isEmpty(str4) ? "-1" : str4.trim();
                    StringBuilder sb = new StringBuilder();
                    sb.append("stype=");
                    sb.append(l(str));
                    sb.append("&sort=");
                    sb.append(l(strTrim2));
                    sb.append("&page=");
                    sb.append(iMax);
                    boolean z = ("".equals(strTrim3) || "-1".equals(strTrim3) || "None".equals(strTrim3) || "全部".equals(strTrim3)) ? false : true;
                    boolean z2 = ("".equals(strTrim) || "-1".equals(strTrim) || "None".equals(strTrim) || "全部".equals(strTrim)) ? false : true;
                    if (z) {
                        sb.append("&year=");
                        sb.append(l(strTrim3));
                        if (z2) {
                            sb.append("&cate=");
                            sb.append(l(strTrim));
                        }
                    } else if (z2) {
                        sb.append("&cid=");
                        sb.append(l(strTrim));
                    }
                    JSONArray jSONArrayOptJSONArray = F("/api/series/cate?" + ((Object) sb), false, false).optJSONArray("seriesList");
                    ArrayList arrayList = new ArrayList();
                    if (jSONArrayOptJSONArray != null) {
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                            VodItem vodItemH0 = h0(jSONArrayOptJSONArray.optJSONObject(i2));
                            if (vodItemH0 != null) {
                                arrayList.add(vodItemH0);
                            }
                        }
                    }
                    return new Object[]{arrayList, Boolean.valueOf(jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() >= 12)};
                }

                public static Object[] proxy(Map<String, String> map) {
                    return new Hxq().localProxy(map);
                }

                private JSONObject q(String str) {
                    JSONObject jSONObjectOptJSONObject = F("/api/series/detail?sid=" + l(str), false, false).optJSONObject("series");
                    return jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
                }

                private String[] r(String str) {
                    String str2;
                    JSONObject jSONObjectOptJSONObject = F("/api/series2/episode/detail?pid=" + l(str) + "&refer=" + l(this.i), true, true).optJSONObject("playItem");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("sources");
                    JSONObject jSONObject = (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) ? new JSONObject() : jSONArrayOptJSONArray.optJSONObject(0);
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    String strOptString = jSONObject.optString("scid");
                    String strOptString2 = jSONObject.optString("data");
                    String strOptString3 = "";
                    if (!TextUtils.isEmpty(strOptString2)) {
                        if (TextUtils.isEmpty(strOptString2)) {
                            str2 = "";
                        } else {
                            try {
                                str2 = new String(c(Base64.decode(strOptString2, 0), O, P), A);
                            } catch (Exception unused) {
                                str2 = "";
                            }
                        }
                        try {
                            JSONArray jSONArray = new JSONArray(str2);
                            if (jSONArray.length() > 0) {
                                strOptString3 = jSONArray.optJSONObject(0).optString("smid");
                            }
                        } catch (Exception unused2) {
                        }
                    }
                    return new String[]{strOptString, strOptString3};
                }

                private ArrayList s(String str, JSONObject jSONObject) {
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("playItems");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                        jSONArrayOptJSONArray = y(str).optJSONArray("playItems");
                    }
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                        try {
                            jSONArrayOptJSONArray = F("/api/series2/episodes?sid=" + l(str), true, true).optJSONArray("playItems");
                        } catch (Exception unused) {
                            jSONArrayOptJSONArray = null;
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    if (jSONArrayOptJSONArray != null) {
                        int i = 0;
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                            if (jSONObjectOptJSONObject != null) {
                                String strE = E(jSONObjectOptJSONObject.optString("pid"), jSONObjectOptJSONObject.optString("programId"), jSONObjectOptJSONObject.optString("id"));
                                if (!TextUtils.isEmpty(strE)) {
                                    int i3 = i2 + 1;
                                    try {
                                        if (jSONObjectOptJSONObject.has("serialNo")) {
                                            i3 = Integer.parseInt(String.valueOf(jSONObjectOptJSONObject.opt("serialNo")));
                                        } else if (jSONObjectOptJSONObject.has("sort")) {
                                            i3 = Integer.parseInt(String.valueOf(jSONObjectOptJSONObject.opt("sort")));
                                        }
                                    } catch (Exception unused2) {
                                    }
                                    Episode episode = new Episode(i);
                                    episode.a = strE;
                                    episode.b = i3;
                                    episode.c = E(jSONObjectOptJSONObject.optString("title"), jSONObjectOptJSONObject.optString("name"));
                                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("permission");
                                    episode.d = jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject2.optInt("allowPlay", 1) == 0 || jSONObjectOptJSONObject2.optInt("type") == 101);
                                    arrayList.add(episode);
                                }
                            }
                        }
                        Collections.sort(arrayList, new Comparator<Episode>() { // from class: com.github.catvod.spider.Hxq.8
                            @Override // java.util.Comparator
                            public int compare(Episode episode2, Episode episode3) {
                                return Integer.compare(episode2.b, episode3.b);
                            }
                        });
                    }
                    return arrayList;
                }

                private Object[] t() {
                    JSONObject jSONObjectF = F("/api/series/index?offset=" + ((Math.max(1, 1) - 1) * 16), false, false);
                    JSONArray jSONArrayOptJSONArray = jSONObjectF.optJSONArray("seriesList");
                    return new Object[]{e(jSONArrayOptJSONArray), Boolean.valueOf(jSONObjectF.optBoolean("more") || (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() >= 16))};
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v0 */
                /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
                /* JADX WARN: Type inference failed for: r1v4 */
                private ArrayList u(String str) {
                    ?? r1 = 0;
                    StringBuilder sb = new StringBuilder();
                    sb.append("_rank_all|");
                    sb.append(str);
                    String string = sb.toString();
                    HashMap map = this.v;
                    if (map.containsKey(string)) {
                        return new ArrayList((Collection) map.get(string));
                    }
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet = new HashSet();
                    int i = 1;
                    for (int i2 = 20; i <= i2; i2 = 20) {
                        JSONObject jSONObjectF = F("/api/series/rank?rid=" + l(str) + "&page=" + i, r1, r1);
                        JSONArray jSONArrayOptJSONArray = jSONObjectF.optJSONArray("seriesList");
                        ArrayList arrayList2 = new ArrayList();
                        if (jSONArrayOptJSONArray != null) {
                            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                                VodItem vodItemH0 = h0(jSONArrayOptJSONArray.optJSONObject(i3));
                                if (vodItemH0 != null) {
                                    arrayList2.add(vodItemH0);
                                }
                            }
                        }
                        Boolean boolValueOf = Boolean.valueOf(jSONObjectF.optBoolean("more") || (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() >= 8));
                        Object[] objArr = new Object[2];
                        objArr[r1] = arrayList2;
                        objArr[1] = boolValueOf;
                        List<VodItem> list = (List) objArr[r1];
                        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                        int i4 = 0;
                        for (VodItem vodItem : list) {
                            if (vodItem != null && !TextUtils.isEmpty(vodItem.a) && !hashSet.contains(vodItem.a)) {
                                hashSet.add(vodItem.a);
                                arrayList.add(vodItem);
                                i4++;
                            }
                        }
                        if (list.isEmpty() || i4 == 0 || !zBooleanValue) {
                            break;
                        }
                        i++;
                        r1 = 0;
                    }
                    map.put(string, new ArrayList(arrayList));
                    return arrayList;
                }

                private ArrayList v() {
                    ArrayList arrayList = this.w;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        return new ArrayList(this.w);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = ((ArrayList) I()).iterator();
                    while (it.hasNext()) {
                        try {
                            arrayList2.add(u(String.valueOf(((int[]) it.next())[0])));
                        } catch (Exception unused) {
                        }
                    }
                    ArrayList arrayListK = K(arrayList2);
                    this.w = new ArrayList(arrayListK);
                    return arrayListK;
                }

                private Object[] w(String str, String str2) {
                    String strJ;
                    String[] strArr;
                    int i;
                    int i2;
                    StringBuilder sb = new StringBuilder(32);
                    Random random = new Random();
                    for (int i3 = 0; i3 < 32; i3++) {
                        sb.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".length())));
                    }
                    String string = sb.toString();
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    String str3 = TextUtils.isEmpty(this.p) ? "10" : this.p;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("t", String.valueOf(jCurrentTimeMillis));
                    linkedHashMap.put("dt", "android");
                    String str4 = C;
                    linkedHashMap.put("version", str4);
                    linkedHashMap.put("uuid", string);
                    linkedHashMap.put("pid", str);
                    linkedHashMap.put("scid", str2);
                    linkedHashMap.put("re", "1");
                    linkedHashMap.put("sq", str3);
                    linkedHashMap.put("udid", i());
                    StringBuilder sb2 = new StringBuilder();
                    String[] strArr2 = {"t", "dt", "version", "uuid", "udid", "pid", "scid", "re", "sq"};
                    for (int i4 = 0; i4 < 9; i4++) {
                        String str5 = strArr2[i4];
                        if (sb2.length() > 0) {
                            sb2.append("&");
                        }
                        sb2.append(str5);
                        sb2.append("=");
                        sb2.append((String) linkedHashMap.get(str5));
                    }
                    String string2 = sb2.toString();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("qs", string2);
                        jSONObject.put("uid", this.c);
                        jSONObject.put("said", this.d);
                        strJ = Y("sign", jSONObject);
                        if (TextUtils.isEmpty(strJ)) {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            String[] strArrSplit = string2.split("&");
                            int i5 = 0;
                            for (int length = strArrSplit.length; i5 < length; length = i) {
                                String str6 = strArrSplit[i5];
                                if (TextUtils.isEmpty(str6)) {
                                    strArr = strArrSplit;
                                    i = length;
                                } else {
                                    int iIndexOf = str6.indexOf(61);
                                    if (iIndexOf >= 0) {
                                        strArr = strArrSplit;
                                        try {
                                            i = length;
                                            try {
                                                linkedHashMap2.put(URLDecoder.decode(str6.substring(0, iIndexOf), "UTF-8"), URLDecoder.decode(str6.substring(iIndexOf + 1), "UTF-8"));
                                            } catch (Exception unused) {
                                                if (iIndexOf >= 0) {
                                                    i2 = 1;
                                                    linkedHashMap2.put(str6.substring(0, iIndexOf), str6.substring(iIndexOf + 1));
                                                } else {
                                                    i2 = 1;
                                                    linkedHashMap2.put(str6, "");
                                                }
                                            }
                                        } catch (Exception unused2) {
                                            i = length;
                                        }
                                    } else {
                                        strArr = strArrSplit;
                                        i = length;
                                        linkedHashMap2.put(URLDecoder.decode(str6, "UTF-8"), "");
                                    }
                                }
                                i2 = 1;
                                i5 += i2;
                                strArrSplit = strArr;
                            }
                            ArrayList<String> arrayList = new ArrayList();
                            for (String str7 : linkedHashMap2.keySet()) {
                                if (!"sign".equals(str7)) {
                                    arrayList.add(str7);
                                }
                            }
                            Collections.sort(arrayList, Collections.reverseOrder());
                            StringBuilder sb3 = new StringBuilder();
                            for (String str8 : arrayList) {
                                sb3.append("&");
                                sb3.append(str8);
                                sb3.append("=");
                                sb3.append((String) linkedHashMap2.get(str8));
                            }
                            sb3.append("&");
                            sb3.append(M);
                            strJ = J(sb3.toString());
                        }
                    } catch (Exception unused3) {
                    }
                    if (TextUtils.isEmpty(strJ)) {
                        return new Object[]{null, -1};
                    }
                    String string3 = "t=" + jCurrentTimeMillis + "&dt=android&version=" + str4 + "&uuid=" + string + "&pid=" + l(str) + "&scid=" + l(str2) + "&re=1";
                    if (!TextUtils.isEmpty(str3)) {
                        StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a(string3);
                        sbA.append("&sq=");
                        sbA.append(l(str3));
                        string3 = sbA.toString();
                    }
                    try {
                        String strM = com.github.catvod.spider.merge.p036k.b.m(this.a + "/api/series/rslvV4?" + string3 + "&sign=" + l(strJ), null, b0());
                        if (TextUtils.isEmpty(strM)) {
                            return new Object[]{null, -1};
                        }
                        JSONObject jSONObject2 = new JSONObject(strM);
                        int iOptInt = jSONObject2.optInt("rescode", -1);
                        if (iOptInt == 0) {
                            return new Object[]{jSONObject2, 0};
                        }
                        Integer numValueOf = Integer.valueOf(iOptInt);
                        try {
                            Object[] objArr = new Object[2];
                            objArr[0] = null;
                            objArr[1] = numValueOf;
                            return objArr;
                        } catch (Exception unused4) {
                            return new Object[]{null, -1};
                        }
                    } catch (Exception unused5) {
                    }
                }

                private JSONObject x(int i, String str, String str2) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("/api/search/s5?k=");
                    sb.append(l(str == null ? "" : str.trim()));
                    sb.append("&srefer=");
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "search_input";
                    }
                    sb.append(l(str2));
                    sb.append("&type=0&page=");
                    sb.append(i);
                    return F(sb.toString(), true, true);
                }

                private JSONObject y(String str) {
                    try {
                        return F("/api/series2/detail/normal?sid=" + l(str) + "&refer=" + l(this.i), true, true);
                    } catch (Exception unused) {
                        return new JSONObject();
                    }
                }

                private Object[] z(int i, String str) {
                    VodItem vodItem;
                    int iMax = Math.max(1, i);
                    ArrayList arrayList = "rank".equals(str) ? this.z : this.y;
                    if (arrayList == null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        String str2 = W;
                        int iMin = Math.min(16, str2.length());
                        for (int i2 = 0; i2 < iMin; i2++) {
                            try {
                                JSONArray jSONArrayOptJSONArray = x(1, String.valueOf(str2.charAt(i2)), "star").optJSONArray("starList");
                                if (jSONArrayOptJSONArray != null) {
                                    for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                                        VodItem vodItemD0 = d0(jSONArrayOptJSONArray.optJSONObject(i3));
                                        if (vodItemD0 != null && ((vodItem = (VodItem) linkedHashMap.get(vodItemD0.a)) == null || vodItemD0.f > vodItem.f)) {
                                            linkedHashMap.put(vodItemD0.a, vodItemD0);
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(linkedHashMap.values());
                        if ("rank".equals(str)) {
                            Collections.sort(arrayList2, new Comparator<VodItem>() { // from class: com.github.catvod.spider.Hxq.6
                                @Override // java.util.Comparator
                                public int compare(VodItem vodItem2, VodItem vodItem3) {
                                    int i4 = vodItem2.g;
                                    int i5 = vodItem3.g;
                                    return i4 != i5 ? Integer.compare(i4, i5) : Integer.compare(vodItem3.f, vodItem2.f);
                                }
                            });
                        } else {
                            Collections.sort(arrayList2, new Comparator<VodItem>() { // from class: com.github.catvod.spider.Hxq.7
                                @Override // java.util.Comparator
                                public int compare(VodItem vodItem2, VodItem vodItem3) {
                                    int i4 = vodItem2.f;
                                    int i5 = vodItem3.f;
                                    return i4 != i5 ? Integer.compare(i5, i4) : Integer.compare(vodItem2.g, vodItem3.g);
                                }
                            });
                        }
                        if ("rank".equals(str)) {
                            this.z = arrayList2;
                        } else {
                            this.y = arrayList2;
                        }
                        arrayList = arrayList2;
                    }
                    int i4 = (iMax - 1) * 20;
                    return new Object[]{i4 >= arrayList.size() ? new ArrayList() : new ArrayList(arrayList.subList(i4, Math.min(arrayList.size(), i4 + 20))), Boolean.valueOf(i4 + 20 < arrayList.size())};
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    int i;
                    ArrayList arrayListB;
                    Object[] objArrZ;
                    try {
                        i = Integer.parseInt(String.valueOf(str2).trim());
                    } catch (Exception unused) {
                        i = 1;
                    }
                    try {
                        int iMax = Math.max(1, i);
                        String strTrim = TextUtils.isEmpty(str) ? "1" : str.trim();
                        HashMap<String, String> map2 = map == null ? new HashMap<>() : map;
                        if ("new".equals(strTrim)) {
                            strTrim = "1";
                            if (!map2.containsKey("sort")) {
                                map2.put("sort", "new");
                            }
                        } else if ("variety".equals(strTrim) || "热播综艺".equals(strTrim)) {
                            strTrim = "2";
                            if (!map2.containsKey("sort")) {
                                map2.put("sort", "hot");
                            }
                        } else if ("c1".equals(strTrim) || "精选".equals(strTrim) || "热门推荐".equals(strTrim) || "jx".equals(strTrim)) {
                            strTrim = "1";
                            if (!map2.containsKey("sort")) {
                                map2.put("sort", "hot");
                            }
                        } else if ("c2".equals(strTrim)) {
                            strTrim = "2";
                        } else if ("c3".equals(strTrim)) {
                            strTrim = "3";
                        } else if ("新剧速递".equals(strTrim)) {
                            strTrim = "1";
                            if (!map2.containsKey("sort")) {
                                map2.put("sort", "new");
                            }
                        } else if ("追剧不能停".equals(strTrim)) {
                            strTrim = "updating";
                        }
                        if ("updating".equals(strTrim)) {
                            Object[] objArrC = C(iMax, 20);
                            return M((List) objArrC[0], iMax, 20, ((Boolean) objArrC[1]).booleanValue(), null);
                        }
                        if ("star".equals(strTrim)) {
                            String strTrim2 = E(m(map2, "smode", "letter"), "hot").trim();
                            boolean zStartsWith = strTrim2.startsWith("name:");
                            String str3 = W;
                            if (zStartsWith) {
                                String strSubstring = strTrim2.substring(5);
                                if (TextUtils.isEmpty(strSubstring)) {
                                    strSubstring = String.valueOf(str3.charAt(0));
                                }
                                objArrZ = A(iMax, strSubstring);
                            } else if (str3.contains(strTrim2)) {
                                objArrZ = A(iMax, strTrim2);
                            } else {
                                objArrZ = ("rank".equals(strTrim2) || "人气".equals(strTrim2) || "人气明星".equals(strTrim2)) ? z(iMax, "rank") : z(iMax, "hot");
                            }
                            return M((List) objArrZ[0], iMax, 20, ((Boolean) objArrZ[1]).booleanValue(), null);
                        }
                        if ("rank".equals(strTrim)) {
                            String strTrim3 = E(m(map2, "rid"), "-1").trim();
                            ArrayList arrayListV = ("".equals(strTrim3) || "-1".equals(strTrim3) || "全部".equals(strTrim3) || "all".equals(strTrim3)) ? v() : u(strTrim3);
                            Object[] objArrN = N(arrayListV, iMax);
                            return M((List) objArrN[0], iMax, 24, ((Boolean) objArrN[1]).booleanValue(), Integer.valueOf(arrayListV.size()));
                        }
                        if (!"1".equals(strTrim) && !"2".equals(strTrim) && !"3".equals(strTrim)) {
                            ArrayList arrayListB2 = B("1", "new", "-1");
                            Object[] objArrN2 = N(arrayListB2, iMax);
                            return M((List) objArrN2[0], iMax, 24, ((Boolean) objArrN2[1]).booleanValue(), Integer.valueOf(arrayListB2.size()));
                        }
                        String strM = m(map2, "cid", "cate");
                        if (TextUtils.isEmpty(strM)) {
                            strM = "-1";
                        }
                        String strTrim4 = strM.trim();
                        String strTrim5 = E(m(map2, "sort"), "new").trim();
                        String strTrim6 = E(m(map2, "year"), "-1").trim();
                        if ("".equals(strTrim4) || "-1".equals(strTrim4) || "全部".equals(strTrim4) || "all".equals(strTrim4)) {
                            arrayListB = B(strTrim, strTrim5, strTrim6);
                        } else {
                            arrayListB = o(strTrim, strTrim4, strTrim5, strTrim6);
                            if ("new".equals(strTrim5)) {
                                arrayListB = c0(arrayListB);
                            }
                        }
                        Object[] objArrN3 = N(arrayListB, iMax);
                        return M((List) objArrN3[0], iMax, 24, ((Boolean) objArrN3[1]).booleanValue(), Integer.valueOf(arrayListB.size()));
                    } catch (Exception unused2) {
                        return "";
                    }
                }

                public String detailContent(List<String> list) {
                    String strValueOf;
                    String strSubstring;
                    String str;
                    String str2 = "";
                    if (list != null) {
                        try {
                            strValueOf = list.isEmpty() ? "" : String.valueOf(list.get(0));
                        } catch (Exception unused) {
                            return "";
                        }
                    }
                    if (TextUtils.isEmpty(strValueOf)) {
                        return com.github.catvod.spider.merge.p028c.c.i(new ArrayList());
                    }
                    if (strValueOf.startsWith("star|")) {
                        return k(strValueOf);
                    }
                    JSONObject jSONObjectQ = q(strValueOf);
                    if (jSONObjectQ.length() == 0) {
                        return com.github.catvod.spider.merge.p028c.c.i(new ArrayList());
                    }
                    String strE = E(jSONObjectQ.optString("name"), strValueOf);
                    String strO = O(jSONObjectQ);
                    String strR = R(jSONObjectQ);
                    String strF0 = f0(E(jSONObjectQ.optString("intro"), jSONObjectQ.optString("shorthand")));
                    String strOptString = jSONObjectQ.optString("crew");
                    Object objOpt = jSONObjectQ.opt("publishTime");
                    if (objOpt == null || "".equals(String.valueOf(objOpt))) {
                        strSubstring = "";
                    } else {
                        try {
                            long j = Long.parseLong(String.valueOf(objOpt));
                            strSubstring = j > 10000000000L ? new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date(j)) : String.valueOf(objOpt).substring(0, Math.min(4, String.valueOf(objOpt).length()));
                        } catch (Exception unused2) {
                            strSubstring = String.valueOf(objOpt).substring(0, Math.min(10, String.valueOf(objOpt).length()));
                        }
                    }
                    JSONObject[] jSONObjectArr = new JSONObject[1];
                    ArrayList arrayListN = n(strValueOf, jSONObjectArr);
                    JSONObject jSONObject = jSONObjectArr[0];
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList<Object[]> arrayList5 = new ArrayList();
                    Iterator it = arrayListN.iterator();
                    while (it.hasNext()) {
                        Iterator it2 = it;
                        Map map = (Map) it.next();
                        String str3 = strF0;
                        str = str2;
                        try {
                            String str4 = strOptString;
                            String str5 = (String) map.get("sid");
                            String str6 = strSubstring;
                            String str7 = (String) map.get("title");
                            ArrayList<Episode> arrayListS = s(str5, strValueOf.equals(str5) ? jSONObject : null);
                            for (Episode episode : arrayListS) {
                                if (!episode.d) {
                                    arrayList3.add(episode.a);
                                }
                            }
                            arrayList5.add(new Object[]{str7, arrayListS});
                            str2 = str;
                            it = it2;
                            strF0 = str3;
                            strOptString = str4;
                            strSubstring = str6;
                        } catch (Exception unused3) {
                            return str;
                        }
                    }
                    String str8 = strF0;
                    String str9 = strSubstring;
                    str = str2;
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList(arrayList3);
                        for (String str10 : this.q) {
                            if (!arrayList6.contains(str10)) {
                                arrayList6.add(str10);
                            }
                        }
                        this.q = arrayList6;
                    }
                    for (Object[] objArr : arrayList5) {
                        String str11 = (String) objArr[0];
                        List<Episode> list2 = (List) objArr[1];
                        if (list2 != null && !list2.isEmpty()) {
                            String strG = g(list2, this.o);
                            if (!TextUtils.isEmpty(strG)) {
                                arrayList.add(str11);
                                arrayList2.add(strG);
                                arrayList4.add(str11 + list2.size() + "集");
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        arrayList.add("正片");
                        int iOptInt = jSONObjectQ.optInt("count", 0);
                        if (iOptInt > 0) {
                            ArrayList arrayList7 = new ArrayList();
                            for (int i = 1; i <= iOptInt; i++) {
                                arrayList7.add("第" + i + "集$ep_" + i);
                            }
                            arrayList2.add(TextUtils.join("#", arrayList7));
                        } else {
                            arrayList2.add(strE.replaceAll("[$#]+", " ").trim() + "$");
                        }
                    }
                    if (arrayList4.size() > 1) {
                        strR = TextUtils.join(" · ", Arrays.asList(strR, TextUtils.join(" / ", arrayList4)));
                    }
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    eVar.j(strValueOf);
                    eVar.k(strE);
                    eVar.l(strO);
                    eVar.o(strR);
                    eVar.q(str9);
                    f1(str8, eVar);
                    eVar.m(TextUtils.join("$$$", arrayList));
                    eVar.n(TextUtils.join("$$$", arrayList2));
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(eVar);
                    String strI = com.github.catvod.spider.merge.p028c.c.i(arrayList8);
                    com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(strI);
                    return strI;
                }

                public String homeContent(boolean z) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        for (String[] strArr : T) {
                            arrayList.add(new com.github.catvod.spider.merge.p028c.a(strArr[0], strArr[1], null));
                        }
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("key", "rid");
                        jSONObject2.put("name", "榜单");
                        jSONObject2.put("value", Q());
                        jSONArray.put(jSONObject2);
                        jSONObject.put("rank", jSONArray);
                        jSONObject.put("1", a0("1"));
                        jSONObject.put("2", a0("2"));
                        jSONObject.put("3", a0("3"));
                        jSONObject.put("star", new JSONArray().put(D()));
                        return com.github.catvod.spider.merge.p028c.c.s(arrayList, jSONObject);
                    } catch (Exception unused) {
                        return "";
                    }
                }

                /* JADX WARN: Type inference failed for: r14v0, types: [com.github.catvod.spider.Hxq$1Adder] */
                public String homeVideoContent() {
                    try {
                        final ArrayList arrayList = new ArrayList();
                        final HashSet hashSet = new HashSet();
                        ?? r14 = new Object(this) { // from class: com.github.catvod.spider.Hxq.1Adder
                            final void a(String str, List list) {
                                String string;
                                int i = 0;
                                int i2 = Hxq.Z;
                                ArrayList<VodItem> arrayList2 = new ArrayList();
                                if (list != null) {
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        VodItem vodItem = (VodItem) it.next();
                                        VodItem vodItem2 = new VodItem(i);
                                        vodItem2.a = vodItem.a;
                                        vodItem2.b = vodItem.b;
                                        vodItem2.c = vodItem.c;
                                        vodItem2.e = vodItem.e;
                                        String str2 = vodItem.d;
                                        String strTrim = str2 == null ? "" : str2.trim();
                                        if (TextUtils.isEmpty(strTrim)) {
                                            string = str;
                                        } else {
                                            StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a(str);
                                            sbA.append(" · ");
                                            sbA.append(strTrim);
                                            string = sbA.toString();
                                        }
                                        vodItem2.d = string;
                                        arrayList2.add(vodItem2);
                                    }
                                }
                                for (VodItem vodItem3 : arrayList2) {
                                    if (vodItem3 != null && !TextUtils.isEmpty(vodItem3.a)) {
                                        String str3 = vodItem3.a;
                                        HashSet hashSet2 = hashSet;
                                        if (hashSet2.contains(str3)) {
                                            continue;
                                        } else {
                                            hashSet2.add(vodItem3.a);
                                            arrayList.add(vodItem3);
                                            i++;
                                            if (i >= 8) {
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        };
                        try {
                            r14.a("精选", (List) t()[0]);
                        } catch (Exception unused) {
                        }
                        try {
                            Object[] objArrP = p(1, "1", "-1", "hot", "-1");
                            Object[] objArrP2 = p(2, "1", "-1", "hot", "-1");
                            ArrayList arrayList2 = new ArrayList((List) objArrP[0]);
                            arrayList2.addAll((List) objArrP2[0]);
                            r14.a("热门推荐", arrayList2);
                        } catch (Exception unused2) {
                        }
                        try {
                            Object[] objArrP3 = p(1, "1", "-1", "new", "-1");
                            Object[] objArrP4 = p(2, "1", "-1", "new", "-1");
                            ArrayList arrayList3 = new ArrayList((List) objArrP3[0]);
                            arrayList3.addAll((List) objArrP4[0]);
                            r14.a("新剧速递", arrayList3);
                        } catch (Exception unused3) {
                        }
                        try {
                            r14.a("热播综艺", (List) p(1, "2", "-1", "hot", "-1")[0]);
                        } catch (Exception unused4) {
                        }
                        try {
                            r14.a("追剧不能停", (List) C(1, 16)[0]);
                        } catch (Exception unused5) {
                        }
                        int size = arrayList.size();
                        List listSubList = arrayList;
                        if (size > 48) {
                            listSubList = arrayList.subList(0, 48);
                        }
                        return com.github.catvod.spider.merge.p028c.c.i(g0(listSubList));
                    } catch (Exception unused6) {
                        return "";
                    }
                }

                public void init(Context context, String str) {
                    try {
                        this.a = B;
                        this.b = System.currentTimeMillis() - 1209600000;
                        this.c = W();
                        this.d = V();
                        this.e = V();
                        this.g = J(this.c);
                        String str2 = this.c;
                        byte[] bArr = J;
                        byte[] bArr2 = K;
                        this.f = b(bArr, bArr2, str2);
                        this.h = false;
                        this.i = N;
                        this.j = "";
                        this.k = "";
                        this.l = "";
                        this.m = false;
                        this.n = true;
                        this.o = true;
                        this.p = "10";
                        String[] strArr = S;
                        this.q = new ArrayList(Arrays.asList(strArr));
                        this.s.clear();
                        this.t.clear();
                        this.u.clear();
                        this.v.clear();
                        this.w = null;
                        this.x = null;
                        this.y = null;
                        this.z = null;
                        String strTrim = str == null ? "" : str.trim();
                        if (strTrim.startsWith("{")) {
                            JSONObject jSONObject = new JSONObject(strTrim);
                            if (!TextUtils.isEmpty(jSONObject.optString("uid"))) {
                                String strOptString = jSONObject.optString("uid");
                                this.c = strOptString;
                                this.g = J(strOptString);
                                this.f = b(bArr, bArr2, this.c);
                                this.h = false;
                                this.m = true;
                            }
                            if (!TextUtils.isEmpty(jSONObject.optString("said"))) {
                                this.d = jSONObject.optString("said");
                            }
                            if (!TextUtils.isEmpty(jSONObject.optString("refer"))) {
                                this.i = jSONObject.optString("refer");
                            }
                            if (!TextUtils.isEmpty(jSONObject.optString("rpc"))) {
                                this.j = jSONObject.optString("rpc").replaceAll("/+$", "");
                            }
                            String strE = E(jSONObject.optString("auth-token"), jSONObject.optString("auth_token"));
                            if (!TextUtils.isEmpty(strE)) {
                                this.k = strE;
                            }
                            String strE2 = E(jSONObject.optString("auth-uid"), jSONObject.optString("auth_uid"));
                            if (!TextUtils.isEmpty(strE2)) {
                                this.l = strE2;
                            }
                            Object objOpt = jSONObject.opt("use_proxy");
                            if (objOpt != null) {
                                String strValueOf = String.valueOf(objOpt);
                                if ("0".equals(strValueOf) || "false".equalsIgnoreCase(strValueOf)) {
                                    this.n = false;
                                }
                            }
                            Object objOpt2 = jSONObject.opt("split_parts");
                            if (objOpt2 != null) {
                                String strValueOf2 = String.valueOf(objOpt2);
                                if ("0".equals(strValueOf2) || "false".equalsIgnoreCase(strValueOf2)) {
                                    this.o = false;
                                }
                                if ("1".equals(strValueOf2) || "true".equalsIgnoreCase(strValueOf2)) {
                                    this.o = true;
                                }
                            }
                            if (jSONObject.has("sq") && !TextUtils.isEmpty(jSONObject.optString("sq"))) {
                                this.p = jSONObject.optString("sq");
                            }
                            if (TextUtils.isEmpty(jSONObject.optString("carrier"))) {
                                return;
                            }
                            ArrayList arrayList = new ArrayList();
                            this.q = arrayList;
                            arrayList.add(jSONObject.optString("carrier"));
                            for (String str3 : strArr) {
                                if (!this.q.contains(str3)) {
                                    this.q.add(str3);
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                }

                public boolean isVideoFormat(String str) {
                    String lowerCase = str == null ? "" : str.toLowerCase(Locale.US);
                    if (lowerCase.contains("type=hls") || lowerCase.contains("type=m3u8") || lowerCase.contains("type=mp4list")) {
                        return false;
                    }
                    return lowerCase.contains(".m3u8") || lowerCase.contains(".mp4");
                }

                public Object[] localProxy(Map<String, String> map) {
                    JSONArray jSONArray;
                    Map<String, String> map2 = map == null ? new HashMap<>() : map;
                    String lowerCase = String.valueOf(map2.get("type") == null ? "" : map2.get("type")).toLowerCase(Locale.US);
                    String str = map2.get("url") == null ? "" : map2.get("url");
                    String strF = f(str);
                    if (!strF.startsWith("http") && !strF.trim().startsWith("[")) {
                        try {
                            strF = URLDecoder.decode(str, "UTF-8");
                        } catch (Exception unused) {
                        }
                    }
                    boolean zStartsWith = strF.startsWith("http");
                    Charset charset = A;
                    if (!zStartsWith && !strF.trim().startsWith("[")) {
                        return new Object[]{400, "text/plain", new ByteArrayInputStream("bad url".getBytes(charset))};
                    }
                    if (!"mp4list".equals(lowerCase) && !"plist".equals(lowerCase)) {
                        if (!"hls".equals(lowerCase) && !"m3u8".equals(lowerCase)) {
                            return new Object[]{200, "text/plain", new ByteArrayInputStream("ok".getBytes(charset))};
                        }
                        try {
                            Response responseD = com.github.catvod.spider.merge.p036k.b.d(strF, h());
                            try {
                                byte[] bArrBytes = responseD.body() == null ? new byte[0] : responseD.body().bytes();
                                responseD.close();
                                String str2 = bArrBytes.length >= 16 ? new String(bArrBytes, 0, Math.min(16, bArrBytes.length), charset) : "";
                                String str3 = strF.toLowerCase(Locale.US).split("\\?", 2)[0];
                                if (!str2.contains("ftyp") && !str3.endsWith(".mp4") && !strF.contains("/video/")) {
                                    String str4 = new String(bArrBytes, charset);
                                    return !str4.trim().startsWith("#EXTM3U") ? new Object[]{Integer.valueOf(responseD.code()), "application/octet-stream", new ByteArrayInputStream(bArrBytes)} : new Object[]{200, "application/vnd.apple.mpegurl", new ByteArrayInputStream(U(str4, strF).getBytes(charset))};
                                }
                                return new Object[]{200, "video/mp4", new ByteArrayInputStream(bArrBytes)};
                            } catch (Throwable th) {
                                responseD.close();
                                throw th;
                            }
                        } catch (Exception e) {
                            return new Object[]{500, "text/plain", new ByteArrayInputStream((e.getMessage() == null ? "error" : e.getMessage()).getBytes(charset))};
                        }
                    }
                    try {
                        try {
                            jSONArray = new JSONArray(strF);
                        } catch (Exception unused2) {
                            jSONArray = new JSONArray(f(str));
                        }
                    } catch (Exception unused3) {
                        jSONArray = new JSONArray();
                    }
                    if (jSONArray.length() == 0) {
                        return new Object[]{400, "text/plain", new ByteArrayInputStream("bad mp4 list".getBytes(charset))};
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("#EXTM3U\n#EXT-X-VERSION:3\n#EXT-X-PLAYLIST-TYPE:VOD\n");
                    sb.append("#EXT-X-TARGETDURATION:");
                    sb.append(600);
                    sb.append("\n#EXT-X-MEDIA-SEQUENCE:0\n");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String strTrim = String.valueOf(jSONArray.opt(i)).trim();
                        if (!TextUtils.isEmpty(strTrim)) {
                            sb.append("#EXTINF:");
                            sb.append(600);
                            sb.append(",\n");
                            sb.append(strTrim);
                            sb.append("\n");
                        }
                    }
                    sb.append("#EXT-X-ENDLIST\n");
                    return new Object[]{200, "application/vnd.apple.mpegurl", new ByteArrayInputStream(sb.toString().getBytes(charset))};
                }

                public boolean manualVideoCheck() {
                    return true;
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    String strTrim;
                    Integer numValueOf;
                    com.github.catvod.spider.merge.p026a.a.V(str2);
                    if (str2 == null) {
                        strTrim = "";
                    } else {
                        try {
                            strTrim = str2.trim();
                        } catch (Exception unused) {
                            return "";
                        }
                    }
                    HashMap mapH = h();
                    if (!strTrim.startsWith("http://") && !strTrim.startsWith("https://")) {
                        if (strTrim.contains("|")) {
                            strTrim = strTrim.substring(strTrim.lastIndexOf(124) + 1).trim();
                        }
                        if (strTrim.contains("$")) {
                            strTrim = strTrim.substring(strTrim.lastIndexOf(36) + 1).trim();
                        }
                        if (strTrim.contains("~~")) {
                            int iLastIndexOf = strTrim.lastIndexOf("~~");
                            String strSubstring = strTrim.substring(2 + iLastIndexOf);
                            strTrim = strTrim.substring(0, iLastIndexOf);
                            try {
                                numValueOf = Integer.valueOf(Integer.parseInt(strSubstring));
                            } catch (Exception unused2) {
                                numValueOf = 0;
                            }
                        } else {
                            numValueOf = null;
                        }
                        ArrayList arrayListT = T(strTrim, false);
                        if (arrayListT.isEmpty()) {
                            com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                            cVar.l(0);
                            cVar.s("");
                            cVar.m19e((Map) mapH);
                            cVar.m22p("解析失败");
                            return com.github.catvod.spider.merge.p026a.a.addDanmaku(cVar.toString());
                        }
                        if (numValueOf != null) {
                            int iIntValue = numValueOf.intValue();
                            if (iIntValue < 0 || iIntValue >= arrayListT.size()) {
                                iIntValue = Math.min(Math.max(iIntValue, 0), arrayListT.size() - 1);
                            }
                            String str3 = (String) arrayListT.get(iIntValue);
                            if (this.n && G(str3)) {
                                String strP = P(str3, "hls");
                                if (!TextUtils.isEmpty(strP)) {
                                    str3 = strP;
                                }
                            }
                            com.github.catvod.spider.merge.p028c.c cVar2 = new com.github.catvod.spider.merge.p028c.c();
                            cVar2.l(0);
                            cVar2.s(str3);
                            cVar2.m19e((Map) mapH);
                            return com.github.catvod.spider.merge.p026a.a.addDanmaku(cVar2.toString());
                        }
                        if (arrayListT.size() > 1) {
                            Iterator it = arrayListT.iterator();
                            do {
                                if (!it.hasNext()) {
                                    com.github.catvod.spider.merge.p028c.c cVar3 = new com.github.catvod.spider.merge.p028c.c();
                                    cVar3.l(0);
                                    cVar3.y(arrayListT);
                                    cVar3.m19e((Map) mapH);
                                    return com.github.catvod.spider.merge.p026a.a.addDanmaku(cVar3.toString());
                                }
                            } while (H((String) it.next()));
                        }
                        String str4 = (String) arrayListT.get(0);
                        if (this.n && G(str4)) {
                            String strP2 = P(str4, "hls");
                            if (!TextUtils.isEmpty(strP2)) {
                                str4 = strP2;
                            }
                        }
                        com.github.catvod.spider.merge.p028c.c cVar4 = new com.github.catvod.spider.merge.p028c.c();
                        cVar4.l(0);
                        cVar4.s(str4);
                        cVar4.m19e((Map) mapH);
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(cVar4.toString());
                    }
                    com.github.catvod.spider.merge.p028c.c cVar5 = new com.github.catvod.spider.merge.p028c.c();
                    cVar5.l(0);
                    cVar5.s(strTrim);
                    cVar5.m19e((Map) mapH);
                    return com.github.catvod.spider.merge.p026a.a.addDanmaku(cVar5.toString());
                }

                public Object[] proxyLocal(Map<String, String> map) {
                    return localProxy(map);
                }

                public String searchContent(String str, boolean z) {
                    return searchContent(str, z, "1");
                }

                public String searchContent(String str, boolean z, String str2) {
                    int i;
                    boolean z2 = false;
                    try {
                        i = Integer.parseInt(String.valueOf(str2).trim());
                    } catch (Exception unused) {
                        i = 1;
                    }
                    try {
                        int iMax = Math.max(1, i);
                        String strTrim = str == null ? "" : str.trim();
                        if (TextUtils.isEmpty(strTrim)) {
                            return M(new ArrayList(), iMax, 20, false, null);
                        }
                        JSONObject jSONObjectX = x(iMax, strTrim, "search_input");
                        JSONArray jSONArrayOptJSONArray = jSONObjectX.optJSONArray("seriesList");
                        if ((jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) && jSONObjectX.optJSONObject("seriesData") != null) {
                            jSONArrayOptJSONArray = jSONObjectX.optJSONObject("seriesData").optJSONArray("seriesList");
                        }
                        ArrayList arrayListE = e(jSONArrayOptJSONArray);
                        ArrayList arrayListE0 = e0(jSONObjectX.optJSONArray("starList"));
                        ArrayList<VodItem> arrayList = new ArrayList();
                        if (iMax > 1 || arrayListE0.isEmpty()) {
                            arrayList.addAll(arrayListE);
                            arrayList.addAll(arrayListE0);
                        } else {
                            arrayList.addAll(arrayListE0);
                            arrayList.addAll(arrayListE);
                        }
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (VodItem vodItem : arrayList) {
                            if (vodItem != null && !TextUtils.isEmpty(vodItem.a) && !hashSet.contains(vodItem.a)) {
                                hashSet.add(vodItem.a);
                                arrayList2.add(vodItem);
                            }
                        }
                        if (jSONObjectX.optBoolean("more") || (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() >= 15)) {
                            z2 = true;
                        }
                        return M(arrayList2, iMax, 20, z2, null);
                    } catch (Exception unused2) {
                        return "";
                    }
                }
            }
