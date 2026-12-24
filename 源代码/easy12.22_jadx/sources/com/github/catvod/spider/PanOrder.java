            package com.github.catvod.spider;

            import android.util.Log;
            import com.github.catvod.spider.merge.p038m.k;
            import com.google.gson.Gson;
            import com.google.gson.JsonObject;
            import java.util.Collections;
            import java.util.Comparator;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            import java.util.regex.Pattern;
            
            /* JADX INFO: loaded from: classes.dex */
            class PanOrder implements Comparator {
                private final Map<String, Integer> orderMap;
                private final Pattern[] patterns;

                public PanOrder(String[] strArr) {
                    HashMap map = new HashMap();
                    this.orderMap = map;
                    for (int i = 0; i < strArr.length; i++) {
                        map.put(strArr[i], Integer.valueOf(i));
                    }
                    this.patterns = new Pattern[]{Pattern.compile("pan\\.baidu\\.com"), Pattern.compile("pan\\.quark\\.cn"), Pattern.compile("drive\\.uc\\.cn"), Pattern.compile("pan\\.xunlei\\.com"), Pattern.compile("www\\.guangyapan\\.com/s/"), Pattern.compile("cloud\\.189\\.cn"), Pattern.compile("www\\.123\\w{3}\\.com"), Pattern.compile("(www\\.aliyundrive\\.com|www\\.alipan\\.com)"), Pattern.compile("caiyun\\.139\\.com")};
                }

                private static String[] getDefaultPanOrder() {
                    return new String[]{"百度", "夸克", "UC", "迅雷", "光鸭", "天翼", "123", "阿里", "移动"};
                }

                private static String[] getPanOrderFromConfig() {
                    JsonObject jsonObject;
                    String asString;
                    try {
                        String strA = k.a(k.d("/config.json"));
                        return (strA == null || strA.isEmpty() || (jsonObject = (JsonObject) new Gson().fromJson(strA, JsonObject.class)) == null || !jsonObject.has("panOrder") || (asString = jsonObject.get("panOrder").getAsString()) == null || asString.isEmpty()) ? getDefaultPanOrder() : asString.split(",");
                    } catch (Exception e) {
                        Log.e("PanUrlComparator", "Error reading config: " + e.getMessage());
                        return getDefaultPanOrder();
                    }
                }

                private String getPanType(String str) {
                    for (int i = 0; i < this.patterns.length; i++) {
                        if (this.patterns[i].matcher(str).find()) {
                            switch (i) {
                                case 0:
                                    return "百度";
                                case 1:
                                    return "夸克";
                                case 2:
                                    return "UC";
                                case 3:
                                    return "迅雷";
                                case 4:
                                    return "光鸭";
                                case 5:
                                    return "天翼";
                                case 6:
                                    return "123";
                                case 7:
                                    return "阿里";
                                case 8:
                                    return "移动";
                            }
                        }
                    }
                    return "other";
                }

                public static void sort(List list) {
                    Collections.sort(list, new PanOrder(getPanOrderFromConfig()));
                }

                @Override // java.util.Comparator
                public int compare(Object obj, Object obj2) {
                    String string;
                    String string2;
                    if (obj == null) {
                        string = "";
                    } else {
                        string = !(obj instanceof String) ? obj.toString() : (String) obj;
                    }
                    if (obj2 == null) {
                        string2 = "";
                    } else {
                        string2 = !(obj2 instanceof String) ? obj2.toString() : (String) obj2;
                    }
                    String panType = getPanType(string);
                    String panType2 = getPanType(string2);
                    Integer num = this.orderMap.get(panType);
                    int iIntValue = num == null ? Integer.MAX_VALUE : num.intValue();
                    Integer num2 = this.orderMap.get(panType2);
                    int iIntValue2 = num2 == null ? Integer.MAX_VALUE : num2.intValue();
                    if (iIntValue < iIntValue2) {
                        return -1;
                    }
                    return iIntValue > iIntValue2 ? 1 : 0;
                }
            }
