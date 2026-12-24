            package com.github.catvod.spider;

            import android.text.TextUtils;
            import android.util.Log;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.h;
            import com.github.catvod.spider.merge.p027b.v;
            import com.github.catvod.spider.merge.p038m.k;
            import com.google.gson.JsonArray;
            import com.google.gson.JsonObject;
            import java.io.File;
            import java.net.URLDecoder;
            import java.net.URLEncoder;
            import java.text.SimpleDateFormat;
            import java.util.Date;
            import java.util.HashMap;
            import java.util.Map;
            import java.util.Random;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class QuarkPan extends Spider {

                /* JADX INFO: renamed from: short, reason: not valid java name */
                private static final short[] f7short = {1973, 1937, 1925, 1942, 1935, 1936, 1921, 1929, 1940, 442, 486, 497, 502, 500, 487, 497, 442, 449, 451, 471, 506, 493, 442, 484, 480, 500, 487, 510, 458, 502, 506, 506, 510, 508, 496, 443, 481, 493, 481, 3072, 3084, 3084, 3080, 3082, 3078, 3038, 2946, 2965, 2962, 2960, 2947, 2965, 3038, 2981, 2983, 3038, 2944, 2948, 2960, 2947, 2970, 2990, 2962, 2974, 2974, 2970, 2968, 2964, 3039, 2949, 2953, 2949, 294, 316, 291, 318, 314, 306, 1697, 1697, 1697, 1697, 1685, 1685, 1724, 1724, 1814, 1871, 1804, 1806, 1817, 1796, 1794, 1795, 1842, 1817, 1812, 1821, 1800, 1871, 1879, 1887, 1857, 1871, 1803, 1796, 1793, 1800, 1793, 1796, 1822, 1817, 1871, 1879, 1846, 1871, 2332, 2403, 2322, 2332, 2395, 2374, 2397, 2386, 2379, 2394, 2395, 2401, 2392, 2391, 2394, 2381, 2332, 2308, 2405, 2403, 2371, 1153, 1181, 1181, 1177, 1178, 1235, 1222, 1222, 1165, 1179, 1152, 1183, 1164, 1220, 1177, 1162, 1223, 1176, 1180, 1160, 1179, 1154, 1223, 1162, 1159, 1222, 1240, 1222, 1162, 1157, 1158, 1180, 1165, 1165, 1179, 1152, 1183, 1164, 1222, 1167, 1152, 1157, 1164, 1222, 1165, 1164, 1157, 1164, 1181, 1164, 1238, 1177, 1179, 1236, 1180, 1162, 1177, 1179, 1158, 1231, 1167, 1179, 1236, 1177, 1162, 1231, 1180, 1162, 1206, 1177, 1160, 1179, 1160, 1156, 1206, 1178, 1181, 1179, 1236, 2219, 2191, 2203, 2184, 2193, 2222, 2207, 2199, 2186, 2238, 2207, 2198, 2207, 2190, 2207, 1793, 1831, 1841, 1830, 1913, 1813, 1843, 1841, 1850, 1824, 2424, 2394, 2383, 2396, 2393, 2393, 2388, 2330, 2304, 2331, 2309, 2325, 2333, 2402, 2396, 2395, 2385, 2394, 2370, 2374, 2325, 2427, 2401, 2325, 2308, 2309, 2331, 2309, 2318, 2325, 2402, 2396, 2395, 2307, 2305, 2318, 2325, 2381, 2307, 2305, 2332, 2325, 2420, 2373, 2373, 2393, 2384, 2402, 2384, 2391, 2430, 2396, 2369, 2330, 2304, 2310, 2306, 2331, 2310, 2307, 2325, 2333, 2430, 2429, 2401, 2424, 2425, 2329, 2325, 2393, 2396, 2398, 2384, 2325, 2418, 2384, 2390, 2398, 2394, 2332, 2325, 2372, 2368, 2388, 2375, 2398, 2328, 2390, 2393, 2394, 2368, 2385, 2328, 2385, 2375, 2396, 2371, 2384, 2330, 2311, 2331, 2304, 2331, 2311, 2309, 2325, 2422, 2397, 2375, 2394, 2392, 2384, 2330, 2308, 2309, 2309, 2331, 2309, 2331, 2305, 2317, 2316, 2307, 2331, 2308, 2307, 2309, 2325, 2416, 2393, 2384, 2390, 2369, 2375, 2394, 2395, 2330, 2308, 2317, 2331, 2310, 2331, 2304, 2331, 2305, 2328, 2391, 2305, 2306, 2317, 2305, 2316, 2308, 2308, 2309, 2309, 2325, 2406, 2388, 2387, 2388, 2375, 2396, 2330, 2304, 2310, 2306, 2331, 2310, 2307, 2325, 2422, 2397, 2388, 2395, 2395, 2384, 2393, 2330, 2373, 2390, 2398, 2398, 2410, 2394, 2369, 2397, 2384, 2375, 2410, 2390, 2397, 3136, 3180, 3180, 3176, 3178, 3174, 2506, 2534, 2535, 2557, 2540, 2535, 2557, 2468, 2525, 2544, 2553, 2540, 2290, 2275, 2275, 2303, 2298, 2288, 2290, 2279, 2298, 2300, 2301, 2236, 2297, 2272, 2300, 2301, 2216, 2288, 2299, 2290, 2273, 2272, 2294, 2279, 2222, 2246, 2247, 2261, 2238, 2219, 1363, 1380, 1383, 1380, 1395, 1380, 1395, 1485, 1489, 1489, 1493, 1494, 1439, 1418, 1418, 1493, 1476, 1483, 1419, 1492, 1488, 1476, 1495, 1486, 1419, 1478, 1483, 1418, 1385, 1364, 1359, 1345, 1359, 1352, 1338, 1318, 1318, 1314, 1313, 1384, 1405, 1405, 1314, 1331, 1340, 1404, 1315, 1319, 1331, 1312, 1337, 1404, 1329, 1340, 1520, 1528, 1518, 1518, 1532, 1530, 1528, 1100, 1077, 1049, 1027, 1040, 1039, 1111, 1107, 1107, 1107, 1107, 1100, 1077, 1036, 1039, 1054, 1033, 1026, 1077, 1032, 1035, 1028, 1028, 1039, 1048, 1111, 1115, 1100, 1077, 1036, 1039, 1054, 1033, 1026, 1077, 1049, 1026, 1035, 1048, 1039, 1111, 1115, 1100, 1077, 1036, 1039, 1054, 1033, 1026, 1077, 1054, 1029, 1054, 1035, 1030, 1111, 1115, 1100, 1077, 1049, 1029, 1048, 1054, 1111, 1036, 1027, 1030, 1039, 1077, 1054, 1043, 1050, 1039, 1104, 1035, 1049, 1033, 1094, 1036, 1027, 1030, 1039, 1077, 1028, 1035, 1031, 1039, 1104, 1038, 1039, 1049, 1033, 697, 761, 752, 749, 764, 762, 674, 687, 697, 704, 751, 766, 760, 762, 674, 499, 421, 433, 444, 423, 394, 435, 444, 433, 488, 1493, 1408, 1415, 1436, 1432, 1430, 1437, 1486, 2598, 2618, 2618, 2622, 2621, 2676, 2657, 2657, 2602, 2620, 2599, 2616, 2603, 2656, 2623, 2619, 2607, 2620, 2597, 2656, 2605, 2592, 2657, 2687, 2657, 2605, 2594, 2593, 2619, 2602, 2602, 2620, 2599, 2616, 2603, 2657, 2621, 2598, 2607, 2620, 2603, 2657, 2621, 2598, 2607, 2620, 2603, 2622, 2607, 2601, 2603, 2657, 2602, 2603, 2618, 2607, 2599, 2594, 2673, 2622, 2620, 2675, 2619, 2605, 2622, 2620, 2593, 2664, 2600, 2620, 2675, 2622, 2605, 2664, 2622, 2617, 2602, 2577, 2599, 2602, 2675, 1624, 1629, 1607, 1600, 2339, 2340, 2367, 2363, 2357, 2366, 2167, 2162, 2151, 2162, 3101, 2972, 2973, 3018, 2972, 3022, 2974, 2972, 2974, 2971, 2961, 2960, 2969, 1034, 493, 497, 497, 501, 502, 447, 426, 426, 481, 503, 492, 499, 480, 427, 500, 496, 484, 503, 494, 427, 486, 491, 426, 436, 426, 486, 489, 490, 496, 481, 481, 503, 492, 499, 480, 426, 502, 493, 484, 503, 480, 426, 502, 493, 484, 503, 480, 501, 484, 482, 480, 426, 497, 490, 494, 480, 491, 442, 501, 503, 440, 496, 486, 501, 503, 490, 419, 483, 503, 440, 501, 486, 3159, 3086, 3164, 3163, 3144, 3187, 3141, 3144, 3086, 3094, 3086, 1522, 1532, 1522, 1440, 1457, 1443, 1443, 1459, 1471, 1460, 1461, 1522, 1514, 1522, 1522, 1453, 1844, 1839, 1830, 1845, 1826, 1880, 1879, 1868, 1869, 1866, 1889, 1880, 1879, 1882, 1136, 1151, 1138, 949, 942, 935, 948, 931, 921, 928, 943, 930, 921, 946, 937, 941, 931, 936, 2711, 2699, 2699, 2703, 2700, 2757, 2768, 2768, 2715, 2701, 2710, 2697, 2714, 2770, 2703, 2716, 2769, 2702, 2698, 2718, 2701, 2708, 2769, 2716, 2705, 2768, 2766, 2768, 2716, 2707, 2704, 2698, 2715, 2715, 2701, 2710, 2697, 2714, 2768, 2700, 2711, 2718, 2701, 2714, 2768, 2700, 2711, 2718, 2701, 2714, 2703, 2718, 2712, 2714, 2768, 2700, 2718, 2697, 2714, 2752, 2703, 2701, 2754, 2698, 2716, 2703, 2701, 2704, 2777, 2713, 2701, 2754, 2703, 2716, 1217, 1176, 1244, 1235, 1246, 1253, 1238, 1235, 1225, 1230, 1176, 1152, 1249, 1176, 380, 259, 370, 380, 312, 
                311, 314, 257, 298, 305, 309, 315, 304, 257, 306, 311, 301, 298, 380, 356, 261, 380, 1436, 1507, 1426, 1436, 1486, 1498, 1495, 1484, 1505, 1496, 1495, 1498, 1436, 1412, 1436, 1422, 1436, 1426, 1436, 1482, 1489, 1505, 1486, 1498, 1495, 1484, 1505, 1496, 1495, 1498, 1436, 1412, 1436, 1162, 1156, 1162, 1240, 1247, 1228, 1271, 1217, 1228, 1162, 1170, 1162, 2792, 2790, 2792, 2745, 2750, 2725, 2721, 2735, 2724, 2792, 2800, 2792, 3053, 2994, 733, 729, 1519, 1514, 1535, 1514, 664, 653, 671, 647, 691, 670, 649, 671, 668, 1152, 1157, 1168, 1157, 786, 768, 791, 772, 830, 768, 786, 2458, 2440, 2463, 2444, 2486, 2440, 2458, 2486, 2461, 2438, 2457, 2486, 2447, 2432, 2445, 2458, 3258, 3258, 3258, 3258, 3214, 3214, 3239, 3239, 2132, 2126, 2129, 2124, 2120, 2112, 3153, 3149, 3149, 3145, 3146, 3075, 3094, 3094, 3165, 3147, 3152, 3151, 3164, 3092, 3145, 3162, 3095, 3144, 3148, 3160, 3147, 3154, 3095, 3162, 3159, 3094, 3080, 3094, 3162, 3157, 3158, 3148, 3165, 3165, 3147, 3152, 3151, 3164, 3094, 3167, 3152, 3157, 3164, 3094, 3146, 3158, 3147, 3149, 3078, 3145, 3147, 3076, 3148, 3162, 3145, 3147, 3158, 3103, 3167, 3147, 3076, 3145, 3162, 3103, 3148, 3162, 3174, 3145, 3160, 3147, 3160, 3156, 3174, 3146, 3149, 3147, 3076, 3103, 3145, 3165, 3152, 3147, 3174, 3167, 3152, 3165, 3076, 3081, 3103, 3174, 3145, 3160, 3166, 3164, 3076, 3080, 3103, 3174, 3146, 3152, 3139, 3164, 3076, 3084, 3081, 3103, 3174, 3167, 3164, 3149, 3162, 3153, 3174, 3149, 3158, 3149, 3160, 3157, 3076, 3080, 3103, 3174, 3167, 3164, 3149, 3162, 3153, 3174, 3146, 3148, 3163, 3174, 3165, 3152, 3147, 3146, 3076, 3081, 3103, 3174, 3146, 3158, 3147, 3149, 3076, 3167, 3152, 3157, 3164, 3174, 3149, 3136, 3145, 3164, 3075, 3160, 3146, 3162, 3093, 3148, 3145, 3165, 3160, 3149, 3164, 3165, 3174, 3160, 3149, 3075, 3165, 3164, 3146, 3162, 692, 689, 676, 689, 692, 689, 683, 684, 997, 1002, 999, 645, 650, 655, 646, 700, 653, 642, 654, 646, 2053, 2140, 2062, 2074, 2071, 2060, 2081, 2072, 2071, 2074, 2140, 2116, 2140, 2126, 2140, 2130, 2140, 2072, 2071, 2066, 2075, 2081, 2064, 2079, 2067, 2075, 2140, 2116, 2140, 940, 930, 940, 1002, 999, 1020, 977, 1022, 1007, 1018, 998, 940, 948, 940, 940, 930, 940, 1002, 999, 1020, 977, 999, 992, 999, 1018, 977, 994, 993, 1005, 997, 940, 948, 1000, 1007, 994, 1021, 1003, 1011, 3304, 3316, 3316, 3312, 3315, 3258, 3247, 3247, 3300, 3314, 3305, 3318, 3301, 3245, 3312, 3299, 3246, 3313, 3317, 3297, 3314, 3307, 3246, 3299, 3310, 3247, 3249, 3247, 3299, 3308, 3311, 3317, 3300, 3300, 3314, 3305, 3318, 3301, 3247, 3302, 3305, 3308, 3301, 3263, 3312, 3314, 3261, 3317, 3299, 3312, 3314, 3311, 3238, 3302, 3314, 3261, 3312, 3299, 3238, 3317, 3299, 3295, 3312, 3297, 3314, 3297, 3309, 3295, 3315, 3316, 3314, 3261};
                private static String a = "";
                private static String d = "";
                private static String y = "";
                private static String z = e.c(f7short, 0, 9, 2020);

                public static void checkquarkcookie() {
                    String strA;
                    String strA2 = null;
                    try {
                        File file = new File(e.c(f7short, 9, 30, 405));
                        if (file.exists() && (strA = k.a(file)) != null) {
                            String strTrim = strA.trim();
                            if (!strTrim.isEmpty()) {
                                strA2 = new JSONObject(strTrim).optString(a.e(f7short, 39, 6, 3171), "").trim();
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    if (strA2 == null) {
                        try {
                            File file2 = new File(d.e(f7short, 45, 27, 3057));
                            if (file2.exists()) {
                                strA2 = k.a(file2);
                            }
                        } catch (Throwable unused2) {
                        }
                    }
                    if (TextUtils.isEmpty(strA2)) {
                        return;
                    }
                    d = strA2;
                }

                public static void checktime() {
                    String strA = k.a(getCache(d.e(f7short, 72, 6, 343)));
                    if (!strA.trim().isEmpty()) {
                        if (Integer.parseInt(strA) >= Integer.parseInt(new SimpleDateFormat(b.d(f7short, 78, 8, 1752)).format(new Date()))) {
                            return;
                        }
                    }
                    l();
                }

                private static void deleteQuarkTemp() {
                    String str = a;
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    try {
                        com.github.catvod.spider.merge.p036k.b.f(d.e(f7short, 137, 79, 1257), e.c(f7short, 86, 30, 1901) + str + a.e(f7short, 116, 21, 2366), j());
                        a = "";
                    } catch (Exception e) {
                        Log.e(a.e(f7short, 216, 15, 2298), e.getMessage());
                    }
                }

                public static File getCache(String str) {
                    return k.d(str);
                }

                private static Map<String, String> j() {
                    HashMap mapB = v.b(d.e(f7short, 231, 10, 1876), e.c(f7short, 241, 192, 2357));
                    mapB.put(d.e(f7short, 433, 6, 3075), d);
                    mapB.put(a.e(f7short, 439, 12, 2441), d.e(f7short, 451, 30, 2195));
                    mapB.put(a.e(f7short, 481, 7, 1281), a.e(f7short, 488, 21, 1445));
                    mapB.put(d.e(f7short, 509, 6, 1318), e.c(f7short, 515, 20, 1362));
                    return mapB;
                }

                private static void l() {
                    JSONObject jSONObjectOptJSONObject;
                    JSONObject jSONObjectOptJSONObject2;
                    JSONObject jSONObjectOptJSONObject3;
                    JSONArray jSONArrayOptJSONArray;
                    String strE = a.e(f7short, 535, 7, 1437);
                    String strD = b.d(f7short, 542, 92, 1130);
                    String strC = e.c(f7short, 634, 15, 671);
                    String strE2 = d.e(f7short, 649, 10, 469);
                    String strC2 = e.c(f7short, 659, 8, 1523);
                    String strC3 = e.c(f7short, 667, 81, 2638);
                    String strD2 = b.d(f7short, 748, 4, 1588);
                    String strE3 = a.e(f7short, 752, 6, 2384);
                    String strD3 = b.d(f7short, 758, 4, 2067);
                    String strD4 = b.d(f7short, 762, 1, 3174);
                    String strC4 = e.c(f7short, 763, 12, 2984);
                    String strE4 = d.e(f7short, 775, 1, 1143);
                    try {
                        String strA = com.github.catvod.spider.merge.p036k.b.f(a.e(f7short, 776, 72, 389), e.c(f7short, 848, 11, 3116) + strC4 + e.c(f7short, 859, 16, 1488), j()).a();
                        if (strA == null || !strA.contains(strE3)) {
                            return;
                        }
                        if (strA.contains(strD4) || strA.contains(strE4)) {
                            String strEncode = URLEncoder.encode(new JSONObject(strA).getJSONObject(strD3).getString(strE3));
                            String strL = com.github.catvod.spider.merge.p036k.b.l(strC3 + strC4 + strC2 + strEncode + strE2 + 0 + strC + 1 + strD, j());
                            if (strL.contains(strD4) || strL.contains(strE4)) {
                                String strL2 = com.github.catvod.spider.merge.p036k.b.l(strC3 + strC4 + strC2 + strEncode + strE2 + new JSONObject(strL).getJSONObject(strD3).getJSONObject(a.e(f7short, 875, 5, 1863)).getString(a.e(f7short, 880, 9, 1854)) + strC + 1 + strD, j());
                                if (strL2.contains(strD4) || strL2.contains(strE4)) {
                                    JSONArray jSONArray = new JSONObject(strL2).getJSONObject(strD3).getJSONArray(strD2);
                                    if (jSONArray.length() == 0) {
                                        return;
                                    }
                                    m();
                                    JSONObject jSONObject = jSONArray.getJSONObject(new Random().nextInt(jSONArray.length()));
                                    String string = jSONObject.getString(e.c(f7short, 889, 3, 1046));
                                    String string2 = jSONObject.getString(d.e(f7short, 892, 15, 966));
                                    String strA2 = com.github.catvod.spider.merge.p036k.b.f(a.e(f7short, 907, 74, 2815), e.c(f7short, 981, 14, 1210) + string + a.e(f7short, 995, 22, 350) + string2 + a.e(f7short, 1017, 33, 1470) + y + d.e(f7short, 1050, 12, 1192) + strC4 + b.d(f7short, 1062, 12, 2762) + URLDecoder.decode(strEncode) + e.c(f7short, 1074, 2, 3023), j()).a();
                                    if (strA2.contains(strD4) || strA2.contains(strE4)) {
                                        JSONObject jSONObject2 = new JSONObject(strA2);
                                        if (jSONObject2.has(strE) && jSONObject2.getString(strE).equals(a.e(f7short, 1076, 2, 690))) {
                                            JSONObject jSONObjectOptJSONObject4 = jSONObject2.optJSONObject(b.d(f7short, 1078, 4, 1419));
                                            if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject(e.c(f7short, 1082, 9, 748))) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(a.e(f7short, 1091, 4, 1252))) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(e.c(f7short, 1095, 7, 865))) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray(e.c(f7short, 1102, 16, 2537))) != null && jSONArrayOptJSONArray.length() > 0) {
                                                String strOptString = jSONArrayOptJSONArray.optString(0);
                                                if (!TextUtils.isEmpty(strOptString)) {
                                                    a = strOptString;
                                                }
                                            }
                                            k.c(getCache(b.d(f7short, 1126, 6, 2085)), new SimpleDateFormat(d.e(f7short, 1118, 8, 3267)).format(new Date()));
                                            if (TextUtils.isEmpty(a)) {
                                                return;
                                            }
                                            try {
                                                Thread.sleep(5000L);
                                            } catch (InterruptedException e) {
                                            }
                                            deleteQuarkTemp();
                                        }
                                    }
                                }
                            }
                        }
                    } catch (JSONException | Exception e2) {
                        System.err.println(e2.getMessage());
                    }
                }

                private static void m() {
                    String strD;
                    String str = y;
                    if (str == null || str.isEmpty()) {
                        JsonObject jsonObjectC = com.github.catvod.spider.merge.A.a.c(com.github.catvod.spider.merge.p036k.b.l(e.c(f7short, 1132, 174, 3129), j()));
                        String strD2 = b.d(f7short, 1306, 4, 720);
                        JsonArray asJsonArray = jsonObjectC.getAsJsonObject(strD2).getAsJsonArray(b.d(f7short, 1310, 4, 728));
                        int i = 0;
                        while (true) {
                            int size = asJsonArray.size();
                            strD = b.d(f7short, 1314, 3, 899);
                            if (i >= size) {
                                break;
                            }
                            if (z.equals(asJsonArray.get(i).getAsJsonObject().get(e.c(f7short, 1317, 9, 739)).getAsString())) {
                                y = asJsonArray.get(i).getAsJsonObject().get(strD).getAsString();
                                break;
                            }
                            i++;
                        }
                        if (y.isEmpty()) {
                            y = com.github.catvod.spider.merge.A.a.c(com.github.catvod.spider.merge.p036k.b.f(e.c(f7short, 1393, 72, 3200), h.b(com.github.catvod.spider.merge.p026a.a.a(e.c(f7short, 1326, 29, 2174)), z, e.c(f7short, 1355, 38, 910)), j()).a()).getAsJsonObject(strD2).get(strD).getAsString();
                        }
                    }
                }
            }
