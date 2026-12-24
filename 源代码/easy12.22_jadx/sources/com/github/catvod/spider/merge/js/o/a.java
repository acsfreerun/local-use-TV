            package com.github.catvod.spider.merge.js.o;

            import java.util.Arrays;
            import java.util.Map;
            import java.util.Objects;
            import java.util.regex.Pattern;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class a implements Map.Entry, Cloneable {
                public static final String[] d = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};
                public static final Pattern e = Pattern.compile("[^-a-zA-Z0-9_:.]+");
                public static final Pattern f = Pattern.compile("[\\x00-\\x1f\\x7f-\\x9f \"'/=]+");
                public final String a;
                public String b;
                public c c;

                public a(String str, String str2, c cVar) {
                    com.github.catvod.spider.merge.js.m.g.e(str);
                    String strTrim = str.trim();
                    com.github.catvod.spider.merge.js.m.g.c(strTrim);
                    this.a = strTrim;
                    this.b = str2;
                    this.c = cVar;
                }

                public static String a(String str, int i) {
                    if (str.isEmpty()) {
                        return "_";
                    }
                    if (i == 2) {
                        int length = str.length();
                        if (length != 0 && c(str.charAt(0))) {
                            int i2 = 1;
                            while (true) {
                                if (i2 < length) {
                                    char cCharAt = str.charAt(i2);
                                    if ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || ((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '-' || cCharAt == '_' || cCharAt == ':' || cCharAt == '.'))) {
                                        i2++;
                                    }
                                }
                            }
                        }
                        String strReplaceAll = e.matcher(str).replaceAll("_");
                        if (c(strReplaceAll.charAt(0))) {
                            return strReplaceAll;
                        }
                        StringBuilder sbB = com.github.catvod.spider.merge.js.n.j.b();
                        sbB.append('_');
                        sbB.append(strReplaceAll);
                        return com.github.catvod.spider.merge.js.n.j.l(sbB);
                    }
                    if (i != 1) {
                        return str;
                    }
                    int length2 = str.length();
                    if (length2 != 0) {
                        for (int i3 = 0; i3 < length2; i3++) {
                            char cCharAt2 = str.charAt(i3);
                            if (cCharAt2 > 31 && ((cCharAt2 < 127 || cCharAt2 > 159) && cCharAt2 != ' ' && cCharAt2 != '\"' && cCharAt2 != '\'' && cCharAt2 != '/' && cCharAt2 != '=')) {
                            }
                        }
                        return str;
                    }
                    return f.matcher(str).replaceAll("_");
                }

                public static void b(String str, String str2, com.github.catvod.spider.merge.js.n.b bVar, h hVar) {
                    bVar.b(str);
                    if (str2 != null) {
                        if ((str2.isEmpty() || str2.equalsIgnoreCase(str)) && Arrays.binarySearch(d, com.github.catvod.spider.merge.js.n.b.c(str)) >= 0) {
                            return;
                        }
                        bVar.b("=\"");
                        s.c(bVar, c.b(str2), hVar, 2);
                        bVar.a('\"');
                    }
                }

                public static boolean c(char c) {
                    if (c < 'a' || c > 'z') {
                        return (c >= 'A' && c <= 'Z') || c == '_' || c == ':';
                    }
                    return true;
                }

                public final Object clone() {
                    try {
                        return (a) super.clone();
                    } catch (CloneNotSupportedException e2) {
                        throw new RuntimeException(e2);
                    }
                }

                @Override // java.util.Map.Entry
                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj == null || a.class != obj.getClass()) {
                        return false;
                    }
                    a aVar = (a) obj;
                    return this.a.equals(aVar.a) && Objects.equals(this.b, aVar.b);
                }

                @Override // java.util.Map.Entry
                public final Object getKey() {
                    return this.a;
                }

                @Override // java.util.Map.Entry
                public final Object getValue() {
                    return c.b(this.b);
                }

                @Override // java.util.Map.Entry
                public final int hashCode() {
                    return Objects.hash(this.a, this.b);
                }

                @Override // java.util.Map.Entry
                public final Object setValue(Object obj) {
                    String str;
                    int iG;
                    String str2 = (String) obj;
                    String strD = this.b;
                    c cVar = this.c;
                    if (cVar != null && (iG = cVar.g((str = this.a))) != -1) {
                        strD = this.c.d(str);
                        this.c.c[iG] = str2;
                    }
                    this.b = str2;
                    return c.b(strD);
                }

                public final String toString() {
                    StringBuilder sbB = com.github.catvod.spider.merge.js.n.j.b();
                    com.github.catvod.spider.merge.js.n.b bVarE = com.github.catvod.spider.merge.js.n.b.e(sbB);
                    h hVar = new h();
                    b(a(this.a, 1), this.b, bVarE, hVar);
                    return com.github.catvod.spider.merge.js.n.j.l(sbB);
                }
            }
