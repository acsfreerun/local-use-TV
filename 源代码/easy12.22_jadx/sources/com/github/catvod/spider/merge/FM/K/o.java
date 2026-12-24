            package com.github.catvod.spider.merge.FM.K;

            import com.github.catvod.spider.merge.FM.L.C0107a;
            import com.github.catvod.spider.merge.FM.p023x.C0211g;
            import java.io.IOException;
            import java.io.StringReader;
            import java.nio.charset.CharsetEncoder;
            import java.util.HashMap;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class o {
                private static final char[] a = {',', ';'};
                private static final HashMap<String, String> b = new HashMap<>();

                static {
                    new g();
                }

                static void a(n nVar, String str, int i) {
                    int i2;
                    nVar.a = new String[i];
                    nVar.b = new int[i];
                    nVar.c = new int[i];
                    nVar.d = new String[i];
                    C0107a c0107a = new C0107a(new StringReader(str), str.length());
                    int i3 = 0;
                    while (!c0107a.w()) {
                        try {
                            String strP = c0107a.p('=');
                            c0107a.a();
                            int i4 = Integer.parseInt(c0107a.q(a), 36);
                            char cU = c0107a.u();
                            c0107a.a();
                            if (cU == ',') {
                                i2 = Integer.parseInt(c0107a.p(';'), 36);
                                c0107a.a();
                            } else {
                                i2 = -1;
                            }
                            int i5 = Integer.parseInt(c0107a.p('&'), 36);
                            c0107a.a();
                            nVar.a[i3] = strP;
                            nVar.b[i3] = i4;
                            nVar.c[i5] = i4;
                            nVar.d[i5] = strP;
                            if (i2 != -1) {
                                b.put(strP, new String(new int[]{i4, i2}, 0, 2));
                            }
                            i3++;
                        } catch (Throwable th) {
                            c0107a.d();
                            throw th;
                        }
                    }
                    com.github.catvod.spider.merge.FM.I.c.d(i3 == i, "Unexpected count of entities loaded");
                    c0107a.d();
                }

                private static void b(Appendable appendable, n nVar, int i) throws IOException {
                    Appendable appendableAppend;
                    String strJ = nVar.j(i);
                    if ("".equals(strJ)) {
                        appendableAppend = appendable.append("&#x");
                        strJ = Integer.toHexString(i);
                    } else {
                        appendableAppend = appendable.append('&');
                    }
                    appendableAppend.append(strJ).append(';');
                }

                public static int c(String str, int[] iArr) {
                    String str2 = b.get(str);
                    if (str2 != null) {
                        iArr[0] = str2.codePointAt(0);
                        iArr[1] = str2.codePointAt(1);
                        return 2;
                    }
                    int i = n.extended.i(str);
                    if (i == -1) {
                        return 0;
                    }
                    iArr[0] = i;
                    return 1;
                }

                /* JADX WARN: Code duplicated, block: B:21:0x004a  */
                /* JADX WARN: Code duplicated, block: B:29:0x005b  */
                /* JADX WARN: Code duplicated, block: B:31:0x005f  */
                /* JADX WARN: Code duplicated, block: B:33:0x0063  */
                /* JADX WARN: Code duplicated, block: B:35:0x0067  */
                /* JADX WARN: Code duplicated, block: B:37:0x006b  */
                /* JADX WARN: Code duplicated, block: B:38:0x006d  */
                /* JADX WARN: Code duplicated, block: B:40:0x0073 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:41:0x0075  */
                /* JADX WARN: Code duplicated, block: B:42:0x007a  */
                /* JADX WARN: Code duplicated, block: B:45:0x007f  */
                /* JADX WARN: Code duplicated, block: B:48:0x0083  */
                /* JADX WARN: Code duplicated, block: B:50:0x0087  */
                /* JADX WARN: Code duplicated, block: B:51:0x008a  */
                /* JADX WARN: Code duplicated, block: B:52:0x008d A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:53:0x008f  */
                /* JADX WARN: Code duplicated, block: B:54:0x0092  */
                /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
                /* JADX WARN: Code duplicated, block: B:61:0x00a5 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
                /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
                /* JADX WARN: Code duplicated, block: B:66:0x00bd A[PHI: r6
  0x00bd: PHI (r6v1 java.lang.String) = 
  (r6v0 java.lang.String)
  (r6v6 java.lang.String)
  (r6v8 java.lang.String)
  (r6v10 java.lang.String)
  (r6v14 java.lang.String)
  (r6v17 java.lang.String)
  (r6v18 java.lang.String)
 binds: [B:65:0x00bb, B:62:0x00a7, B:60:0x00a2, B:59:0x009f, B:53:0x008f, B:51:0x008a, B:50:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:67:0x00c1  */
                static void d(Appendable appendable, String str, g gVar, boolean z, boolean z2, boolean z3, boolean z4) throws IOException {
                    String str2;
                    char c;
                    int iA;
                    n nVarD = gVar.d();
                    CharsetEncoder charsetEncoderB = gVar.b();
                    int i = gVar.d;
                    int length = str.length();
                    int iCharCount = 0;
                    boolean z5 = false;
                    boolean z6 = false;
                    boolean z7 = false;
                    while (iCharCount < length) {
                        int iCodePointAt = str.codePointAt(iCharCount);
                        boolean zCanEncode = true;
                        if (z2) {
                            if (!com.github.catvod.spider.merge.FM.J.b.e(iCodePointAt)) {
                                if (z5) {
                                    appendable.append(' ');
                                    z5 = false;
                                }
                                z6 = true;
                                z7 = false;
                                if (iCodePointAt < 65536) {
                                    c = (char) iCodePointAt;
                                    if (c != '\t') {
                                        if (c != '\"') {
                                            if (c != '&') {
                                                str2 = "&amp;";
                                            } else if (c == '<') {
                                                if (z) {
                                                }
                                                str2 = "&lt;";
                                            } else if (c != '>') {
                                                if (c != 160) {
                                                    if (c >= ' ') {
                                                        iA = C0211g.a(i);
                                                        if (iA != 0) {
                                                            if (iA != 1) {
                                                                zCanEncode = charsetEncoderB.canEncode(c);
                                                            }
                                                        } else if (c >= 128) {
                                                            zCanEncode = false;
                                                        }
                                                        if (!zCanEncode) {
                                                        }
                                                    }
                                                    b(appendable, nVarD, iCodePointAt);
                                                } else if (nVarD != n.xhtml) {
                                                    str2 = "&nbsp;";
                                                } else {
                                                    str2 = "&#xa0;";
                                                }
                                            } else if (!z) {
                                                str2 = "&gt;";
                                            }
                                            appendable.append(str2);
                                        } else if (z) {
                                            str2 = "&quot;";
                                            appendable.append(str2);
                                        }
                                    }
                                    appendable.append(c);
                                } else {
                                    str2 = new String(Character.toChars(iCodePointAt));
                                    if (charsetEncoderB.canEncode(str2)) {
                                        appendable.append(str2);
                                    } else {
                                        b(appendable, nVarD, iCodePointAt);
                                    }
                                }
                            } else if ((!z3 || z6) && !z7) {
                                if (z4) {
                                    z5 = true;
                                } else {
                                    appendable.append(' ');
                                    z7 = true;
                                }
                            }
                        } else if (iCodePointAt < 65536) {
                            c = (char) iCodePointAt;
                            if (c != '\t' && c != '\n' && c != '\r') {
                                if (c != '\"') {
                                    if (c != '&') {
                                        str2 = "&amp;";
                                    } else if (c == '<') {
                                        if (c != '>') {
                                            if (c != 160) {
                                                if (c >= ' ') {
                                                    iA = C0211g.a(i);
                                                    if (iA != 0) {
                                                        if (iA != 1) {
                                                            zCanEncode = charsetEncoderB.canEncode(c);
                                                        }
                                                    } else if (c >= 128) {
                                                        zCanEncode = false;
                                                    }
                                                    if (!zCanEncode) {
                                                    }
                                                }
                                                b(appendable, nVarD, iCodePointAt);
                                            } else if (nVarD != n.xhtml) {
                                                str2 = "&nbsp;";
                                            } else {
                                                str2 = "&#xa0;";
                                            }
                                        } else if (!z) {
                                            str2 = "&gt;";
                                        }
                                    } else if (z || nVarD == n.xhtml || gVar.k() == 2) {
                                        str2 = "&lt;";
                                    }
                                    appendable.append(str2);
                                } else if (z) {
                                    str2 = "&quot;";
                                    appendable.append(str2);
                                }
                            }
                            appendable.append(c);
                        } else {
                            str2 = new String(Character.toChars(iCodePointAt));
                            if (charsetEncoderB.canEncode(str2)) {
                                appendable.append(str2);
                            } else {
                                b(appendable, nVarD, iCodePointAt);
                            }
                        }
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }

                public static boolean e(String str) {
                    return n.base.i(str) != -1;
                }

                public static boolean f(String str) {
                    return n.extended.i(str) != -1;
                }
            }
