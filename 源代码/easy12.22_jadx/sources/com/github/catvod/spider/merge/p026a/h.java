            package com.github.catvod.spider.merge.p026a;

            import com.github.catvod.spider.merge.p038m.I;
            import java.util.HashSet;
            import java.util.List;
            import java.util.regex.Pattern;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class h {
                private static final HashSet<String> ISO = new HashSet<>();

                private h() {
                }

                public static String addrOf(String str) {
                    if (str == null) {
                        return "";
                    }
                    int iIndexOf = str.indexOf(36);
                    return iIndexOf >= 0 ? str.substring(iIndexOf + 1) : str;
                }

                public static String clean(String str) {
                    return str == null ? "" : str.replaceAll("\\[\\d{4,8}\\]", "").replace("#", "").replace("$", "").replace("+", "").trim();
                }

                private static boolean digit(char c) {
                    return c >= '0' && c <= '9';
                }

                public static String ext(String str) {
                    if (str == null) {
                        return "";
                    }
                    int iLastIndexOf = str.lastIndexOf(46);
                    if (iLastIndexOf >= 0) {
                        str = str.substring(iLastIndexOf + 1);
                    }
                    return str.toLowerCase();
                }

                public static boolean isIso(String str) {
                    return "iso".equals(ext(str));
                }

                public static boolean isVideo(String str) {
                    return I.a.contains(ext(str));
                }

                public static String join(String[] strArr) {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < strArr.length; i++) {
                        if (i > 0) {
                            sb.append("+");
                        }
                        sb.append(safe(strArr[i]));
                    }
                    return sb.toString();
                }

                public static int natural(String str, String str2) {
                    char lowerCase;
                    char lowerCase2;
                    if (str == null) {
                        str = "";
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    int length = str.length();
                    int length2 = str2.length();
                    int i = 0;
                    int i2 = 0;
                    while (i < length && i2 < length2) {
                        char cCharAt = str.charAt(i);
                        char cCharAt2 = str2.charAt(i2);
                        if (digit(cCharAt) && digit(cCharAt2)) {
                            while (i < length && str.charAt(i) == '0') {
                                i++;
                            }
                            int i3 = i;
                            while (i3 < length && digit(str.charAt(i3))) {
                                i3++;
                            }
                            while (i2 < length2 && str2.charAt(i2) == '0') {
                                i2++;
                            }
                            int i4 = i2;
                            while (i4 < length2 && digit(str2.charAt(i4))) {
                                i4++;
                            }
                            int i5 = i3 - i;
                            int i6 = i4 - i2;
                            if (i5 != i6) {
                                return i5 - i6;
                            }
                            for (int i7 = 0; i7 < i5; i7++) {
                                char cCharAt3 = str.charAt(i + i7);
                                char cCharAt4 = str2.charAt(i2 + i7);
                                if (cCharAt3 != cCharAt4) {
                                    return cCharAt3 - cCharAt4;
                                }
                            }
                            i2 = i4;
                            i = i3;
                        } else {
                            if (cCharAt != cCharAt2 && (lowerCase = Character.toLowerCase(cCharAt)) != (lowerCase2 = Character.toLowerCase(cCharAt2))) {
                                return lowerCase - lowerCase2;
                            }
                            i++;
                            i2++;
                        }
                    }
                    return (length - i) - (length2 - i2);
                }

                public static String pack(String str, String str2, String str3) {
                    return join(new String[]{str, str2, str3});
                }

                public static String pad(String str) {
                    return (str == null || str.length() == 0) ? "-" : str;
                }

                public static void rememberIso(String str) {
                    if (str != null) {
                        try {
                            if (str.length() == 0) {
                                return;
                            }
                            if (ISO.size() >= 2000) {
                                ISO.clear();
                            }
                            ISO.add(str);
                        } catch (Throwable th) {
                        }
                    }
                }

                private static String safe(String str) {
                    return str == null ? "" : str.replace("+", "");
                }

                public static void sort(List<String[]> list) {
                    if (list == null || list.size() < 2) {
                        return;
                    }
                    for (int i = 1; i < list.size(); i++) {
                        String[] strArr = list.get(i);
                        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
                        int i2 = i - 1;
                        while (i2 >= 0) {
                            String[] strArr2 = list.get(i2);
                            if (natural((strArr2 == null || strArr2.length == 0) ? "" : strArr2[0], str) <= 0) {
                                break;
                            }
                            list.set(i2 + 1, strArr2);
                            i2--;
                        }
                        list.set(i2 + 1, strArr);
                    }
                }

                public static String[] split(String str, int i) {
                    String[] strArr = new String[i];
                    for (int i2 = 0; i2 < i; i2++) {
                        strArr[i2] = "";
                    }
                    if (str == null) {
                        return strArr;
                    }
                    String[] strArrSplit = str.split(Pattern.quote("+"), i);
                    for (int i3 = 0; i3 < strArrSplit.length && i3 < i; i3++) {
                        strArr[i3] = strArrSplit[i3];
                    }
                    return strArr;
                }

                public static String tail(String str) {
                    if (str == null || str.length() == 0) {
                        return "";
                    }
                    int iLastIndexOf = str.lastIndexOf(47);
                    return iLastIndexOf >= 0 ? str.substring(iLastIndexOf + 1) : str;
                }

                public static String[] unpack(String str) {
                    if (str != null && str.indexOf("+") >= 0) {
                        return split(str, 3);
                    }
                    String[] strArr = new String[3];
                    strArr[0] = "";
                    if (str == null) {
                        str = "";
                    }
                    strArr[1] = str;
                    strArr[2] = "";
                    return strArr;
                }

                public static boolean wasIso(String str) {
                    if (str == null) {
                        return false;
                    }
                    try {
                        return ISO.contains(str);
                    } catch (Throwable th) {
                        return false;
                    }
                }
            }
