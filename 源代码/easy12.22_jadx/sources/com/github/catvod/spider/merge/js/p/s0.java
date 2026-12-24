            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class s0 implements AutoCloseable {
                public static final char[] b = {'*', '|', '_', '-'};
                public final a a;

                public s0(String str) {
                    this.a = new a(str);
                }

                public static boolean e(char c) {
                    return c == '-' || com.github.catvod.spider.merge.js.n.j.g(c) || c == '_' || com.github.catvod.spider.merge.js.n.j.e(c) || c >= 128;
                }

                public static String g(String str) {
                    if (str.indexOf(92) == -1) {
                        return str;
                    }
                    StringBuilder sbB = com.github.catvod.spider.merge.js.n.j.b();
                    char c = 0;
                    for (char c2 : str.toCharArray()) {
                        if (c2 == '\\') {
                            if (c == '\\') {
                                sbB.append(c2);
                                c = 0;
                            }
                        } else {
                            sbB.append(c2);
                        }
                        c = c2;
                    }
                    return com.github.catvod.spider.merge.js.n.j.l(sbB);
                }

                public final void a() {
                    a aVar = this.a;
                    if (aVar.k()) {
                        return;
                    }
                    aVar.a();
                }

                public final String b(char c, char c2) {
                    StringBuilder sbB = com.github.catvod.spider.merge.js.n.j.b();
                    a aVar = this.a;
                    if (aVar.e - aVar.d < 1024) {
                        aVar.f = 0;
                    }
                    aVar.b();
                    aVar.h = aVar.d;
                    char c3 = 0;
                    boolean z = false;
                    boolean z2 = false;
                    int i = 0;
                    boolean z3 = false;
                    while (!aVar.k()) {
                        char cD = aVar.d();
                        if (c3 == '\\') {
                            if (cD == 'Q') {
                                z3 = true;
                            } else if (cD == 'E') {
                                z3 = false;
                            }
                            sbB.append(cD);
                        } else {
                            if (cD == '\'' && cD != c && !z) {
                                z2 = !z2;
                            } else if (cD == '\"' && cD != c && !z2) {
                                z = !z;
                            }
                            if (z2 || z || z3) {
                                sbB.append(cD);
                            } else if (cD == c) {
                                i++;
                                if (i > 1) {
                                    sbB.append(cD);
                                }
                            } else if (cD != c2 || (i = i - 1) > 0) {
                                sbB.append(cD);
                            }
                        }
                        if (i <= 0) {
                            break;
                        }
                        c3 = cD;
                    }
                    String strL = com.github.catvod.spider.merge.js.n.j.l(sbB);
                    if (i <= 0) {
                        return strL;
                    }
                    aVar.t();
                    throw new com.github.catvod.spider.merge.js.m.h("Did not find balanced marker at '" + strL + "'");
                }

                public final String c() {
                    char cJ;
                    a aVar = this.a;
                    if (aVar.k()) {
                        throw new IllegalArgumentException("CSS identifier expected, but end of input found");
                    }
                    aVar.b();
                    int i = aVar.d;
                    int i2 = aVar.e;
                    char[] cArr = aVar.c;
                    int i3 = i;
                    while (i3 < i2 && e(cArr[i3])) {
                        i3++;
                    }
                    aVar.d = i3;
                    String strC = i3 > i ? a.c(aVar.c, aVar.a, i, i3 - i) : "";
                    char cJ2 = aVar.j();
                    if (cJ2 != '\\' && cJ2 != 0) {
                        return strC;
                    }
                    StringBuilder sbB = com.github.catvod.spider.merge.js.n.j.b();
                    if (!strC.isEmpty()) {
                        sbB.append(strC);
                    }
                    while (!aVar.k()) {
                        char cJ3 = aVar.j();
                        if (!e(cJ3)) {
                            if (cJ3 != 0) {
                                if (cJ3 != '\\') {
                                    break;
                                }
                                a();
                                if (!aVar.k() && ((cJ = aVar.j()) == '\n' || cJ == '\r' || cJ == '\f')) {
                                    aVar.u();
                                    break;
                                }
                                if (aVar.k()) {
                                    sbB.append((char) 65533);
                                } else {
                                    char cD = aVar.d();
                                    if (com.github.catvod.spider.merge.js.n.j.h(cD)) {
                                        aVar.u();
                                        aVar.b();
                                        int i4 = aVar.d;
                                        int i5 = aVar.e;
                                        char[] cArr2 = aVar.c;
                                        int i6 = i4;
                                        while (i6 < i5 && i6 - i4 < 6 && com.github.catvod.spider.merge.js.n.j.h(cArr2[i6])) {
                                            i6++;
                                        }
                                        aVar.d = i6;
                                        String strC2 = i6 > i4 ? a.c(aVar.c, aVar.a, i4, i6 - i4) : "";
                                        try {
                                            int i7 = Integer.parseInt(strC2, 16);
                                            if (i7 == 0 || !Character.isValidCodePoint(i7) || Character.isSurrogate((char) i7)) {
                                                sbB.append((char) 65533);
                                            } else {
                                                sbB.appendCodePoint(i7);
                                            }
                                            if (!aVar.k()) {
                                                char cJ4 = aVar.j();
                                                if (cJ4 == '\r') {
                                                    a();
                                                    if (!aVar.k() && aVar.j() == '\n') {
                                                        a();
                                                    }
                                                } else if (cJ4 == ' ' || cJ4 == '\t' || cJ4 == '\n' || cJ4 == '\r' || cJ4 == '\f') {
                                                    a();
                                                }
                                            }
                                        } catch (NumberFormatException e) {
                                            throw new IllegalArgumentException("Invalid escape sequence: ".concat(strC2), e);
                                        }
                                    } else {
                                        sbB.append(cD);
                                    }
                                }
                            } else {
                                a();
                                sbB.append((char) 65533);
                            }
                        } else {
                            sbB.append(aVar.d());
                        }
                    }
                    return com.github.catvod.spider.merge.js.n.j.l(sbB);
                }

                @Override // java.lang.AutoCloseable
                public final void close() {
                    this.a.close();
                }

                public final boolean d() {
                    boolean z = false;
                    while (com.github.catvod.spider.merge.js.n.j.i(this.a.j())) {
                        a();
                        z = true;
                    }
                    return z;
                }

                public final boolean f(char c) {
                    a aVar = this.a;
                    if (!aVar.n(c)) {
                        return false;
                    }
                    aVar.d();
                    return true;
                }

                public final String toString() {
                    return this.a.toString();
                }
            }
