            package com.github.catvod.spider.merge.p027b;

            import java.util.Iterator;
            import java.util.Objects;
            import java.util.regex.Pattern;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class Xa {
                public static final /* synthetic */ int a = 0;

                static {
                    Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
                }

                public static String a(String str, String str2) {
                    return str == null ? str2 : str;
                }

                public static int b(String str, String str2, int i) {
                    if (str == null || str2 == null) {
                        return -1;
                    }
                    return str.indexOf(str2.toString(), i);
                }

                public static boolean c(CharSequence charSequence) {
                    int length = charSequence == null ? 0 : charSequence.length();
                    if (length == 0) {
                        return true;
                    }
                    for (int i = 0; i < length; i++) {
                        if (!Character.isWhitespace(charSequence.charAt(i))) {
                            return false;
                        }
                    }
                    return true;
                }

                public static boolean d(CharSequence charSequence) {
                    return charSequence == null || charSequence.length() == 0;
                }

                public static boolean e(CharSequence charSequence) {
                    return !c(charSequence);
                }

                public static String f(Iterable<?> iterable, String str) {
                    Iterator<?> it;
                    if (iterable == null || (it = iterable.iterator()) == null) {
                        return null;
                    }
                    if (!it.hasNext()) {
                        return "";
                    }
                    Object next = it.next();
                    if (!it.hasNext()) {
                        return Objects.toString(next, "");
                    }
                    StringBuilder sb = new StringBuilder(256);
                    if (next != null) {
                        sb.append(next);
                    }
                    while (it.hasNext()) {
                        sb.append(str);
                        Object next2 = it.next();
                        if (next2 != null) {
                            sb.append(next2);
                        }
                    }
                    return sb.toString();
                }

                public static String g(String str, String str2) {
                    return (d(str) || d(str2) || !str.endsWith(str2)) ? str : str.substring(0, str.length() - str2.length());
                }

                public static String h(String str, String str2, String str3) {
                    if (d(str) || d(str2) || str3 == null) {
                        return str;
                    }
                    int i = 0;
                    int iB = b(str, str2, 0);
                    if (iB == -1) {
                        return str;
                    }
                    int length = str2.length();
                    StringBuilder sb = new StringBuilder(str.length() + (Math.max(str3.length() - length, 0) * 16));
                    int i2 = -1;
                    while (iB != -1) {
                        sb.append((CharSequence) str, i, iB);
                        sb.append(str3);
                        i = iB + length;
                        i2--;
                        if (i2 == 0) {
                            break;
                        }
                        iB = b(str, str2, i);
                    }
                    sb.append((CharSequence) str, i, str.length());
                    return sb.toString();
                }

                public static String i(int i, String str) {
                    if (str == null) {
                        return null;
                    }
                    if (i < 0) {
                        i += str.length();
                    }
                    if (i < 0) {
                        i = 0;
                    }
                    return i > str.length() ? "" : str.substring(i);
                }

                public static String j(String str, int i, int i2) {
                    if (str == null) {
                        return null;
                    }
                    if (i2 < 0) {
                        i2 += str.length();
                    }
                    if (i < 0) {
                        i += str.length();
                    }
                    if (i2 > str.length()) {
                        i2 = str.length();
                    }
                    if (i > i2) {
                        return "";
                    }
                    if (i < 0) {
                        i = 0;
                    }
                    if (i2 < 0) {
                        i2 = 0;
                    }
                    return str.substring(i, i2);
                }
            }
