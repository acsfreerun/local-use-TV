            package com.github.catvod.spider.merge.p027b;

            import java.util.Iterator;
            import java.util.Objects;
            import java.util.regex.Pattern;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class Ga {
                public static final /* synthetic */ int a = 0;

                static {
                    Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
                }

                public static int a(String str, String str2, int i) {
                    if (str == null || str2 == null) {
                        return -1;
                    }
                    return str.indexOf(str2.toString(), i);
                }

                public static boolean b(CharSequence charSequence) {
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

                public static boolean c(CharSequence charSequence) {
                    return charSequence == null || charSequence.length() == 0;
                }

                public static boolean d(CharSequence charSequence) {
                    return !Gf.b(charSequence);
                }

                public static String e(Iterable<?> iterable, String str) {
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

                public static String f(String str, String str2) {
                    return (c(str) || c(str2) || !str.endsWith(str2)) ? str : str.substring(0, str.length() - str2.length());
                }

                public static String g(String str, String str2, String str3) {
                    if (c(str) || c(str2) || str3 == null) {
                        return str;
                    }
                    int i = 0;
                    int iA = a(str, str2, 0);
                    if (iA == -1) {
                        return str;
                    }
                    int length = str2.length();
                    StringBuilder sb = new StringBuilder(str.length() + (Math.max(str3.length() - length, 0) * 16));
                    int i2 = -1;
                    while (iA != -1) {
                        sb.append((CharSequence) str, i, iA);
                        sb.append(str3);
                        i = iA + length;
                        i2--;
                        if (i2 == 0) {
                            break;
                        }
                        iA = a(str, str2, i);
                    }
                    sb.append((CharSequence) str, i, str.length());
                    return sb.toString();
                }

                public static String h(int i, String str) {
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

                public static String i(String str, int i, int i2) {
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
