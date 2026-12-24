            package com.github.catvod.spider.merge.C0.c0;

            import com.github.catvod.spider.merge.C0.d0.C0014a;
            import java.io.IOException;
            import java.io.StringReader;
            import java.nio.charset.CharsetEncoder;
            import java.util.HashMap;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class n {
                private static final char[] a = {',', ';'};
                private static final HashMap<String, String> b = new HashMap<>();

                static {
                    new g();
                }

                static void a(m mVar, String str, int i) {
                    int i2;
                    mVar.c = new String[i];
                    mVar.d = new int[i];
                    mVar.e = new int[i];
                    mVar.f = new String[i];
                    C0014a c0014a = new C0014a(new StringReader(str), str.length());
                    int i3 = 0;
                    while (!c0014a.t()) {
                        String strO = c0014a.o('=');
                        c0014a.a();
                        int i4 = Integer.parseInt(c0014a.p(a), 36);
                        char cS = c0014a.s();
                        c0014a.a();
                        if (cS == ',') {
                            i2 = Integer.parseInt(c0014a.o(';'), 36);
                            c0014a.a();
                        } else {
                            i2 = -1;
                        }
                        int i5 = Integer.parseInt(c0014a.o('&'), 36);
                        c0014a.a();
                        mVar.c[i3] = strO;
                        mVar.d[i3] = i4;
                        mVar.e[i5] = i4;
                        mVar.f[i5] = strO;
                        if (i2 != -1) {
                            b.put(strO, new String(new int[]{i4, i2}, 0, 2));
                        }
                        i3++;
                    }
                    if (!(i3 == i)) {
                        throw new IllegalArgumentException("Unexpected count of entities loaded");
                    }
                }

                private static void b(Appendable appendable, m mVar, int i) throws IOException {
                    Appendable appendableAppend;
                    String strJ = mVar.j(i);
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
                    int i = m.extended.i(str);
                    if (i == -1) {
                        return 0;
                    }
                    iArr[0] = i;
                    return 1;
                }

                /* JADX WARN: Code duplicated, block: B:32:0x0060  */
                /* JADX WARN: Code duplicated, block: B:55:0x00a7  */
                static void d(Appendable appendable, String str, g gVar, boolean z, boolean z2, boolean z3) {
                    boolean z4;
                    String str2;
                    boolean zCanEncode;
                    m mVarC = gVar.c();
                    CharsetEncoder charsetEncoderB = gVar.b();
                    int i = gVar.f;
                    int length = str.length();
                    boolean z5 = false;
                    boolean z6 = false;
                    int iCharCount = 0;
                    while (iCharCount < length) {
                        int iCodePointAt = str.codePointAt(iCharCount);
                        if (z2) {
                            if (!com.github.catvod.spider.merge.C0.b0.b.d(iCodePointAt)) {
                                z4 = true;
                                z6 = false;
                            } else if ((!z3 || z5) && !z6) {
                                appendable.append(' ');
                                z6 = true;
                            }
                            iCharCount = Character.charCount(iCodePointAt) + iCharCount;
                        } else {
                            z4 = z5;
                        }
                        if (iCodePointAt < 65536) {
                            char c = (char) iCodePointAt;
                            if (c != '\"') {
                                if (c == '&') {
                                    str2 = "&amp;";
                                } else if (c != '<') {
                                    if (c != '>') {
                                        if (c != 160) {
                                            int iA = com.github.catvod.spider.merge.C0.l.a.a(i);
                                            if (iA != 0) {
                                                zCanEncode = iA != 1 ? charsetEncoderB.canEncode(c) : true;
                                            } else {
                                                zCanEncode = c < 128;
                                            }
                                            if (zCanEncode) {
                                                appendable.append(c);
                                                z5 = z4;
                                            } else {
                                                b(appendable, mVarC, iCodePointAt);
                                                z5 = z4;
                                            }
                                        } else {
                                            str2 = mVarC != m.xhtml ? "&nbsp;" : "&#xa0;";
                                        }
                                    } else if (z) {
                                        appendable.append(c);
                                        z5 = z4;
                                    } else {
                                        str2 = "&gt;";
                                    }
                                } else if (!z || mVarC == m.xhtml || gVar.g() == 2) {
                                    str2 = "&lt;";
                                } else {
                                    appendable.append(c);
                                    z5 = z4;
                                }
                                appendable.append(str2);
                                z5 = z4;
                            } else if (z) {
                                str2 = "&quot;";
                                appendable.append(str2);
                                z5 = z4;
                            } else {
                                appendable.append(c);
                                z5 = z4;
                            }
                        } else {
                            str2 = new String(Character.toChars(iCodePointAt));
                            if (charsetEncoderB.canEncode(str2)) {
                                appendable.append(str2);
                                z5 = z4;
                            } else {
                                b(appendable, mVarC, iCodePointAt);
                                z5 = z4;
                            }
                        }
                        iCharCount = Character.charCount(iCodePointAt) + iCharCount;
                    }
                }

                public static boolean e(String str) {
                    return m.base.i(str) != -1;
                }

                public static boolean f(String str) {
                    return m.extended.i(str) != -1;
                }
            }
