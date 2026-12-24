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
            public class UCPan extends Spider {

                /* JADX INFO: renamed from: short, reason: not valid java name */
                private static final short[] f14short = {904, 926, 937, 952, 944, 941, 2169, 2159, 2168, 2149, 2145, 2153, 677, 677, 677, 677, 657, 657, 696, 696, 1164, 1232, 1223, 1216, 1218, 1233, 1223, 1164, 1271, 1269, 1249, 1228, 1243, 1164, 1238, 1216, 1276, 1216, 1228, 1228, 1224, 1226, 1222, 1165, 1239, 1243, 1239, 2857, 2853, 2853, 2849, 2851, 2863, 1234, 1166, 1177, 1182, 1180, 1167, 1177, 1234, 1193, 1195, 1234, 1160, 1182, 1186, 1182, 1170, 1170, 1174, 1172, 1176, 1235, 1161, 1157, 1161, 2106, 2147, 2080, 2082, 2101, 2088, 2094, 2095, 2078, 2101, 2104, 2097, 2084, 2147, 2171, 2163, 2157, 2147, 2087, 2088, 2093, 2084, 2093, 2088, 2098, 2101, 2147, 2171, 2074, 2147, 2857, 2902, 2855, 2857, 2926, 2931, 2920, 2919, 2942, 2927, 2926, 2900, 2925, 2914, 2927, 2936, 2857, 2865, 2896, 2902, 2934, 1665, 1693, 1693, 1689, 1690, 1747, 1734, 1734, 1689, 1674, 1732, 1672, 1689, 1664, 1735, 1692, 1674, 1735, 1674, 1671, 1734, 1752, 1734, 1674, 1669, 1670, 1692, 1677, 1677, 1691, 1664, 1695, 1676, 1734, 1679, 1664, 1669, 1676, 1734, 1677, 1676, 1669, 1676, 1693, 1676, 1750, 1689, 1691, 1748, 1724, 1706, 1707, 1691, 1670, 1694, 1690, 1676, 1691, 1743, 1679, 1691, 1748, 1689, 1674, 1796, 1810, 1797, 1844, 1852, 1825, 1813, 1844, 1853, 1844, 1829, 1844, 1817, 1855, 1833, 1854, 1889, 1805, 1835, 1833, 1826, 1848, 1684, 1718, 1699, 1712, 1717, 1717, 1720, 1782, 1772, 1783, 1769, 1785, 1777, 1678, 1712, 1719, 1725, 1718, 1710, 1706, 1785, 1687, 1677, 1785, 1768, 1769, 1783, 1769, 1762, 1785, 1678, 1712, 1719, 1775, 1773, 1762, 1785, 1697, 1775, 1773, 1776, 1785, 1688, 1705, 1705, 1717, 1724, 1678, 1724, 1723, 1682, 1712, 1709, 1782, 1772, 1770, 1774, 1783, 1770, 1775, 1785, 1777, 1682, 1681, 1677, 1684, 1685, 1781, 1785, 1717, 1712, 1714, 1724, 1785, 1694, 1724, 1722, 1714, 1718, 1776, 1785, 1708, 1722, 1780, 1722, 1717, 1718, 1708, 1725, 1780, 1725, 1707, 1712, 1711, 1724, 1782, 1771, 1783, 1772, 1783, 1771, 1769, 1785, 1690, 1713, 1707, 1718, 1716, 1724, 1782, 1768, 1769, 1769, 1783, 1769, 1783, 1773, 1761, 1760, 1775, 1783, 1768, 1775, 1769, 1785, 1692, 1717, 1724, 1722, 1709, 1707, 1718, 1719, 1782, 1768, 1761, 1783, 1770, 1783, 1772, 1783, 1773, 1780, 1723, 1773, 1774, 1761, 1773, 1760, 1768, 1768, 1769, 1769, 1785, 1674, 1720, 1727, 1720, 1707, 1712, 1782, 1772, 1770, 1774, 1783, 1770, 1775, 1785, 1690, 1713, 1720, 1719, 1719, 1724, 1717, 1782, 1705, 1722, 1714, 1714, 1670, 1718, 1709, 1713, 1724, 1707, 1670, 1722, 1713, 1930, 1958, 1958, 1954, 1952, 1964, 585, 613, 612, 638, 623, 612, 638, 551, 606, 627, 634, 623, 796, 781, 781, 785, 788, 798, 796, 777, 788, 786, 787, 850, 791, 782, 786, 787, 838, 798, 789, 796, 783, 782, 792, 777, 832, 808, 809, 827, 848, 837, 947, 900, 903, 900, 915, 900, 915, 1415, 1435, 1435, 1439, 1436, 1493, 1472, 1472, 1419, 1437, 1414, 1433, 1418, 1473, 1434, 1420, 1473, 1420, 1409, 1472, 2789, 2776, 2755, 2765, 2755, 2756, 2944, 2972, 2972, 2968, 2971, 3026, 3015, 3015, 2956, 2970, 2945, 2974, 2957, 3014, 2973, 2955, 3014, 2955, 2950, 2227, 2235, 2221, 2221, 2239, 2233, 2235, 1533, 1412, 1448, 1458, 1441, 1470, 1510, 1506, 1506, 1506, 1506, 1533, 1412, 1469, 1470, 1455, 1464, 1459, 1412, 1465, 1466, 1461, 1461, 1470, 1449, 1510, 1514, 1533, 1412, 1469, 1470, 1455, 1464, 1459, 1412, 1448, 1459, 1466, 1449, 1470, 1510, 1514, 1533, 1412, 1469, 1470, 1455, 1464, 1459, 1412, 1455, 1460, 1455, 1466, 1463, 1510, 1514, 1533, 1412, 1448, 1460, 1449, 1455, 1510, 1469, 1458, 1463, 1470, 1412, 1455, 1442, 1451, 1470, 1505, 1466, 1448, 1464, 1527, 1469, 1458, 1463, 1470, 1412, 1461, 1466, 1462, 1470, 1505, 1471, 1470, 1448, 1464, 3084, 3148, 3141, 3160, 3145, 3151, 3095, 3098, 3084, 3189, 3162, 3147, 3149, 3151, 3095, 2127, 2073, 2061, 2048, 2075, 2102, 2063, 2048, 2061, 2132, 1985, 1940, 1939, 1928, 1932, 1922, 1929, 2010, 1095, 1115, 1115, 1119, 1116, 1045, 1024, 1024, 1119, 1100, 1026, 1102, 1119, 1094, 1025, 1114, 1100, 1025, 1100, 1089, 1024, 1054, 1024, 1100, 1091, 1088, 1114, 1099, 1099, 1117, 1094, 1113, 1098, 1024, 1116, 1095, 1102, 1117, 1098, 1024, 1116, 1095, 1102, 1117, 1098, 1119, 1102, 1096, 1098, 1024, 1099, 1098, 1115, 1102, 1094, 1091, 1040, 1119, 1117, 1042, 1146, 1132, 1133, 1117, 1088, 1112, 1116, 1098, 1117, 1033, 1097, 1117, 1042, 1119, 1100, 1033, 1119, 1112, 1099, 1136, 1094, 1099, 1042, 951, 946, 936, 943, 3302, 3297, 3322, 3326, 3312, 3323, 2062, 2059, 2078, 2059, 2168, 3287, 3285, 3202, 3212, 3281, 3212, 3206, 3206, 3212, 3287, 3281, 3201, 3200, 1759, 1917, 1889, 1889, 1893, 1894, 1839, 1850, 1850, 1893, 1910, 1848, 1908, 1893, 1916, 1851, 1888, 1910, 1851, 1910, 1915, 1850, 1828, 1850, 1910, 1913, 1914, 1888, 1905, 1905, 1895, 1916, 1891, 1904, 1850, 1894, 1917, 1908, 1895, 1904, 1850, 1894, 1917, 1908, 1895, 1904, 1893, 1908, 1906, 1904, 1850, 1889, 1914, 1918, 1904, 1915, 1834, 1893, 1895, 1832, 1856, 1878, 1879, 1895, 1914, 1890, 1894, 1904, 1895, 1843, 1907, 1895, 1832, 1893, 1910, 303, 374, 292, 291, 304, 267, 317, 304, 374, 366, 374, 2011, 2005, 2011, 1929, 1944, 1930, 1930, 1946, 1942, 1949, 1948, 2011, 1987, 2011, 2011, 1924, 1986, 2009, 2000, 1987, 2004, 2610, 2621, 2598, 2599, 2592, 2571, 2610, 2621, 2608, 967, 968, 965, 1163, 1168, 1177, 1162, 1181, 1191, 1182, 1169, 1180, 1191, 1164, 1175, 1171, 1181, 1174, 1571, 1599, 1599, 1595, 1592, 1649, 1636, 1636, 1595, 1576, 1638, 1578, 1595, 1570, 1637, 1598, 1576, 1637, 1576, 1573, 1636, 1658, 1636, 1576, 1575, 1572, 1598, 1583, 1583, 1593, 1570, 1597, 1582, 1636, 1592, 1571, 1578, 1593, 1582, 1636, 1592, 1571, 1578, 1593, 1582, 1595, 1578, 1580, 1582, 1636, 1592, 1578, 1597, 1582, 1652, 1595, 1593, 1654, 1566, 1544, 1545, 1593, 1572, 1596, 1592, 1582, 1593, 1645, 1581, 1593, 1654, 1595, 1576, 2300, 2213, 2273, 2286, 2275, 2264, 2283, 2286, 2292, 2291, 2213, 2237, 2268, 2213, 797, 866, 787, 797, 857, 854, 859, 864, 843, 848, 852, 858, 849, 864, 851, 854, 844, 843, 797, 773, 868, 797, 1641, 1558, 1639, 1641, 1595, 1583, 1570, 1593, 1556, 1581, 1570, 
                1583, 1641, 1649, 1641, 1659, 1641, 1639, 1641, 1599, 1572, 1556, 1595, 1583, 1570, 1593, 1556, 1581, 1570, 1583, 1641, 1649, 1641, 854, 856, 854, 772, 771, 784, 811, 797, 784, 854, 846, 854, 1858, 1868, 1858, 1811, 1812, 1807, 1803, 1797, 1806, 1858, 1882, 1858, 1505, 1470, 313, 317, 2591, 2586, 2575, 2586, 545, 564, 550, 574, 522, 551, 560, 550, 549, 3127, 3122, 3111, 3122, 1127, 1141, 1122, 1137, 1099, 1141, 1127, 2140, 2126, 2137, 2122, 2160, 2126, 2140, 2160, 2139, 2112, 2143, 2160, 2121, 2118, 2123, 2140, 2424, 2424, 2424, 2424, 2380, 2380, 2405, 2405, 939, 957, 938, 951, 947, 955, 1778, 1774, 1774, 1770, 1769, 1696, 1717, 1717, 1770, 1785, 1719, 1787, 1770, 1779, 1716, 1775, 1785, 1716, 1785, 1780, 1717, 1707, 1717, 1785, 1782, 1781, 1775, 1790, 1790, 1768, 1779, 1772, 1791, 1717, 1788, 1779, 1782, 1791, 1717, 1769, 1781, 1768, 1774, 1701, 1770, 1768, 1703, 1743, 1753, 1752, 1768, 1781, 1773, 1769, 1791, 1768, 1724, 1788, 1768, 1703, 1770, 1785, 1724, 1770, 1790, 1779, 1768, 1733, 1788, 1779, 1790, 1703, 1706, 1724, 1733, 1770, 1787, 1789, 1791, 1703, 1707, 1724, 1733, 1769, 1779, 1760, 1791, 1703, 1704, 1706, 1706, 1724, 1733, 1788, 1791, 1774, 1785, 1778, 1733, 1774, 1781, 1774, 1787, 1782, 1703, 1707, 1724, 1733, 1788, 1791, 1774, 1785, 1778, 1733, 1769, 1775, 1784, 1733, 1790, 1779, 1768, 1769, 1703, 1706, 1724, 1733, 1769, 1781, 1768, 1774, 1703, 1788, 1779, 1782, 1791, 1733, 1774, 1763, 1770, 1791, 1696, 1787, 1769, 1785, 1718, 1788, 1779, 1782, 1791, 1733, 1780, 1787, 1783, 1791, 1696, 1787, 1769, 1785, 1568, 1573, 1584, 1573, 2844, 2841, 2819, 2820, 3326, 3313, 3324, 1960, 1959, 1954, 1963, 1937, 1952, 1967, 1955, 1963, 3302, 3263, 3309, 3321, 3316, 3311, 3266, 3323, 3316, 3321, 3263, 3239, 3263, 3245, 3263, 3249, 3263, 3323, 3316, 3313, 3320, 3266, 3315, 3324, 3312, 3320, 3263, 3239, 3263, 1785, 1783, 1785, 1727, 1714, 1705, 1668, 1707, 1722, 1711, 1715, 1785, 1761, 1785, 1785, 1783, 1785, 1727, 1714, 1705, 1668, 1714, 1717, 1714, 1711, 1668, 1719, 1716, 1720, 1712, 1785, 1761, 1725, 1722, 1719, 1704, 1726, 1702, 2180, 2200, 2200, 2204, 2207, 2262, 2243, 2243, 2204, 2191, 2241, 2189, 2204, 2181, 2242, 2201, 2191, 2242, 2191, 2178, 2243, 2269, 2243, 2191, 2176, 2179, 2201, 2184, 2184, 2206, 2181, 2202, 2185, 2243, 2186, 2181, 2176, 2185, 2259, 2204, 2206, 2257, 2233, 2223, 2222, 2206, 2179, 2203, 2207, 2185, 2206, 2250, 2186, 2206, 2257, 2204, 2191};
                private static String a = "";
                private static String d = "";
                private static String y = "";
                private static String z = e.c(f14short, 0, 6, 989);

                public static void checktime() {
                    String strA = k.a(getCache(b.d(f14short, 6, 6, 2060)));
                    if (!strA.trim().isEmpty()) {
                        if (Integer.parseInt(strA) >= Integer.parseInt(new SimpleDateFormat(a.e(f14short, 12, 8, 732)).format(new Date()))) {
                            return;
                        }
                    }
                    l();
                }

                public static void checkuccookie() {
                    String strA;
                    String strA2 = null;
                    try {
                        File file = new File(e.c(f14short, 20, 27, 1187));
                        if (file.exists() && (strA = k.a(file)) != null) {
                            String strTrim = strA.trim();
                            if (!strTrim.isEmpty()) {
                                strA2 = new JSONObject(strTrim).optString(d.e(f14short, 47, 6, 2890), "").trim();
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    if (strA2 == null) {
                        try {
                            File file2 = new File(e.c(f14short, 53, 24, 1277));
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

                private static void deleteUCTemp() {
                    String str = a;
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    try {
                        com.github.catvod.spider.merge.p036k.b.f(a.e(f14short, 128, 64, 1769), b.d(f14short, 77, 30, 2113) + str + a.e(f14short, 107, 21, 2827), j());
                        a = "";
                    } catch (Exception e) {
                        Log.e(b.d(f14short, 192, 12, 1873), e.getMessage());
                    }
                }

                public static File getCache(String str) {
                    return k.d(str);
                }

                private static Map<String, String> j() {
                    HashMap mapB = v.b(e.c(f14short, 204, 10, 1868), d.e(f14short, 214, 189, 1753));
                    mapB.put(b.d(f14short, 403, 6, 1993), d);
                    mapB.put(b.d(f14short, 409, 12, 522), b.d(f14short, 421, 30, 893));
                    mapB.put(d.e(f14short, 451, 7, 993), e.c(f14short, 458, 20, 1519));
                    mapB.put(b.d(f14short, 478, 6, 2730), a.e(f14short, 484, 19, 3048));
                    return mapB;
                }

                private static void l() {
                    JSONObject jSONObjectOptJSONObject;
                    JSONObject jSONObjectOptJSONObject2;
                    JSONObject jSONObjectOptJSONObject3;
                    JSONArray jSONArrayOptJSONArray;
                    String strE = a.e(f14short, 503, 7, 2270);
                    String strD = b.d(f14short, 510, 92, 1499);
                    String strD2 = b.d(f14short, 602, 15, 3114);
                    String strE2 = d.e(f14short, 617, 10, 2153);
                    String strE3 = d.e(f14short, 627, 8, 2023);
                    String strC = e.c(f14short, 635, 83, 1071);
                    String strE4 = a.e(f14short, 718, 4, 987);
                    String strE5 = d.e(f14short, 722, 6, 3221);
                    String strD3 = b.d(f14short, 728, 4, 2154);
                    String strC2 = e.c(f14short, 732, 1, 2051);
                    String strD4 = b.d(f14short, 733, 13, 3252);
                    String strC3 = e.c(f14short, 746, 1, 1698);
                    try {
                        String strA = com.github.catvod.spider.merge.p036k.b.f(e.c(f14short, 747, 74, 1813), e.c(f14short, 821, 11, 340) + strD4 + a.e(f14short, 832, 16, 2041), j()).a();
                        if (strA == null || !strA.contains(strE5)) {
                            return;
                        }
                        if (strA.contains(strC2) || strA.contains(strC3)) {
                            String strEncode = URLEncoder.encode(new JSONObject(strA).getJSONObject(strD3).getString(strE5));
                            String strL = com.github.catvod.spider.merge.p036k.b.l(strC + strD4 + strE3 + strEncode + strE2 + 0 + strD2 + 1 + strD, j());
                            if (strL.contains(strC2) || strL.contains(strC3)) {
                                String strL2 = com.github.catvod.spider.merge.p036k.b.l(strC + strD4 + strE3 + strEncode + strE2 + new JSONObject(strL).getJSONObject(strD3).getJSONObject(b.d(f14short, 848, 5, 1969)).getString(b.d(f14short, 853, 9, 2644)) + strD2 + 1 + strD, j());
                                if (strL2.contains(strC2) || strL2.contains(strC3)) {
                                    JSONArray jSONArray = new JSONObject(strL2).getJSONObject(strD3).getJSONArray(strE4);
                                    if (jSONArray.length() == 0) {
                                        return;
                                    }
                                    m();
                                    JSONObject jSONObject = jSONArray.getJSONObject(new Random().nextInt(jSONArray.length()));
                                    String string = jSONObject.getString(d.e(f14short, 862, 3, 929));
                                    String string2 = jSONObject.getString(a.e(f14short, 865, 15, 1272));
                                    String strA2 = com.github.catvod.spider.merge.p036k.b.f(a.e(f14short, 880, 73, 1611), a.e(f14short, 953, 14, 2183) + string + b.d(f14short, 967, 22, 831) + string2 + e.c(f14short, 989, 33, 1611) + y + d.e(f14short, 1022, 12, 884) + strD4 + a.e(f14short, 1034, 12, 1888) + URLDecoder.decode(strEncode) + e.c(f14short, 1046, 2, 1475), j()).a();
                                    if (strA2.contains(strC2) || strA2.contains(strC3)) {
                                        JSONObject jSONObject2 = new JSONObject(strA2);
                                        if (jSONObject2.has(strE) && jSONObject2.getString(strE).equals(a.e(f14short, 1048, 2, 342))) {
                                            JSONObject jSONObjectOptJSONObject4 = jSONObject2.optJSONObject(a.e(f14short, 1050, 4, 2683));
                                            if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject(a.e(f14short, 1054, 9, 597))) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(b.d(f14short, 1063, 4, 3155))) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(e.c(f14short, 1067, 7, 1044))) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray(b.d(f14short, 1074, 16, 2095))) != null && jSONArrayOptJSONArray.length() > 0) {
                                                String strOptString = jSONArrayOptJSONArray.optString(0);
                                                if (!TextUtils.isEmpty(strOptString)) {
                                                    a = strOptString;
                                                }
                                            }
                                            k.c(getCache(d.e(f14short, 1098, 6, 990)), new SimpleDateFormat(d.e(f14short, 1090, 8, 2305)).format(new Date()));
                                            if (TextUtils.isEmpty(a)) {
                                                return;
                                            }
                                            try {
                                                Thread.sleep(5000L);
                                            } catch (InterruptedException e) {
                                            }
                                            deleteUCTemp();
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
                    String strE;
                    String str = y;
                    if (str == null || str.isEmpty()) {
                        JsonObject jsonObjectC = com.github.catvod.spider.merge.A.a.c(com.github.catvod.spider.merge.p036k.b.l(a.e(f14short, 1104, 158, 1690), j()));
                        String strD = b.d(f14short, 1262, 4, 1604);
                        JsonArray asJsonArray = jsonObjectC.getAsJsonObject(strD).getAsJsonArray(e.c(f14short, 1266, 4, 2928));
                        int i = 0;
                        while (true) {
                            int size = asJsonArray.size();
                            strE = a.e(f14short, 1270, 3, 3224);
                            if (i >= size) {
                                break;
                            }
                            if (z.equals(asJsonArray.get(i).getAsJsonObject().get(d.e(f14short, 1273, 9, 1998)).getAsString())) {
                                y = asJsonArray.get(i).getAsJsonObject().get(strE).getAsString();
                                break;
                            }
                            i++;
                        }
                        if (y.isEmpty()) {
                            y = com.github.catvod.spider.merge.A.a.c(com.github.catvod.spider.merge.p036k.b.f(b.d(f14short, 1349, 57, 2284), h.b(com.github.catvod.spider.merge.p026a.a.a(b.d(f14short, 1282, 29, 3229)), z, a.e(f14short, 1311, 38, 1755)), j()).a()).getAsJsonObject(strD).get(strE).getAsString();
                        }
                    }
                }
            }
