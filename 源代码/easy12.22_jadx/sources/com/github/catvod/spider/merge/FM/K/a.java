            package com.github.catvod.spider.merge.FM.K;

            import java.io.IOException;
            import java.util.Arrays;
            import java.util.Map;
            import java.util.regex.Pattern;
            import javax.annotation.Nullable;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class a implements Map.Entry<String, String>, Cloneable {
                private static final String[] d = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};
                private static final Pattern e = Pattern.compile("[a-zA-Z_:][-a-zA-Z0-9_:.]*");
                private static final Pattern f = Pattern.compile("[^-a-zA-Z0-9_:.]");
                private static final Pattern g = Pattern.compile("[^\\x00-\\x1f\\x7f-\\x9f \"'/=]+");
                private static final Pattern h = Pattern.compile("[\\x00-\\x1f\\x7f-\\x9f \"'/=]");
                private String a;

                @Nullable
                private String b;

                @Nullable
                c c;

                public a(String str, @Nullable String str2, @Nullable c cVar) {
                    com.github.catvod.spider.merge.FM.I.c.g(str);
                    String strTrim = str.trim();
                    com.github.catvod.spider.merge.FM.I.c.e(strTrim);
                    this.a = strTrim;
                    this.b = str2;
                    this.c = cVar;
                }

                @Nullable
                public static String b(String str, int i) {
                    if (i == 2) {
                        Pattern pattern = e;
                        if (!pattern.matcher(str).matches()) {
                            String strReplaceAll = f.matcher(str).replaceAll("");
                            if (pattern.matcher(strReplaceAll).matches()) {
                                return strReplaceAll;
                            }
                            return null;
                        }
                    }
                    if (i == 1) {
                        Pattern pattern2 = g;
                        if (!pattern2.matcher(str).matches()) {
                            String strReplaceAll2 = h.matcher(str).replaceAll("");
                            if (pattern2.matcher(strReplaceAll2).matches()) {
                                return strReplaceAll2;
                            }
                            return null;
                        }
                    }
                    return str;
                }

                /* JADX WARN: Code duplicated, block: B:14:0x002a  */
                static void d(String str, @Nullable String str2, Appendable appendable, g gVar) throws IOException {
                    appendable.append(str);
                    boolean z = false;
                    if (gVar.k() == 1) {
                        if (str2 == null) {
                            z = true;
                        } else if (str2.isEmpty() || str2.equalsIgnoreCase(str)) {
                            if (Arrays.binarySearch(d, com.github.catvod.spider.merge.FM.A.l.d(str)) >= 0) {
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        return;
                    }
                    appendable.append("=\"");
                    o.d(appendable, c.i(str2), gVar, true, false, false, false);
                    appendable.append('\"');
                }

                public final String a() {
                    return this.a;
                }

                @Override // java.util.Map.Entry
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final String getValue() {
                    return c.i(this.b);
                }

                public final Object clone() {
                    try {
                        return (a) super.clone();
                    } catch (CloneNotSupportedException e2) {
                        throw new RuntimeException(e2);
                    }
                }

                @Override // java.util.Map.Entry
                public final boolean equals(@Nullable Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj == null || a.class != obj.getClass()) {
                        return false;
                    }
                    a aVar = (a) obj;
                    String str = this.a;
                    if (str == null ? aVar.a != null : !str.equals(aVar.a)) {
                        return false;
                    }
                    String str2 = this.b;
                    String str3 = aVar.b;
                    if (str2 != null) {
                        return str2.equals(str3);
                    }
                    return str3 == null;
                }

                @Override // java.util.Map.Entry
                public final String getKey() {
                    return this.a;
                }

                @Override // java.util.Map.Entry
                public final int hashCode() {
                    String str = this.a;
                    int iHashCode = (str != null ? str.hashCode() : 0) * 31;
                    String str2 = this.b;
                    return iHashCode + (str2 != null ? str2.hashCode() : 0);
                }

                @Override // java.util.Map.Entry
                public final String setValue(@Nullable String str) {
                    int iQ;
                    String str2 = str;
                    String strL = this.b;
                    c cVar = this.c;
                    if (cVar != null && (iQ = cVar.q(this.a)) != -1) {
                        strL = this.c.l(this.a);
                        this.c.c[iQ] = str2;
                    }
                    this.b = str2;
                    return c.i(strL);
                }

                public final String toString() {
                    StringBuilder sbB = com.github.catvod.spider.merge.FM.J.b.b();
                    try {
                        g gVarA0 = new h("").A0();
                        String str = this.a;
                        String str2 = this.b;
                        String strB = b(str, gVarA0.k());
                        if (strB != null) {
                            d(strB, str2, sbB, gVarA0);
                        }
                        return com.github.catvod.spider.merge.FM.J.b.h(sbB);
                    } catch (IOException e2) {
                        throw new com.github.catvod.spider.merge.FM.H.a(e2);
                    }
                }
            }
