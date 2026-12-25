            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class S {
                private String a;
                private int b = 0;

                public S(String str) {
                    com.github.catvod.spider.merge.FM.I.c.g(str);
                    this.a = str;
                }

                public static String o(String str) {
                    StringBuilder sbB = com.github.catvod.spider.merge.FM.J.b.b();
                    char[] charArray = str.toCharArray();
                    int length = charArray.length;
                    int i = 0;
                    char c = 0;
                    while (i < length) {
                        char c2 = charArray[i];
                        if (c2 != '\\' || c == '\\') {
                            sbB.append(c2);
                        }
                        i++;
                        c = c2;
                    }
                    return com.github.catvod.spider.merge.FM.J.b.h(sbB);
                }

                /* JADX WARN: Code duplicated, block: B:45:0x007e A[LOOP:0: B:3:0x0008->B:45:0x007e, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:47:0x0055 A[EDGE_INSN: B:47:0x0055->B:38:0x0055 BREAK  A[LOOP:0: B:3:0x0008->B:45:0x007e], SYNTHETIC] */
                public final String a(char c, char c2) {
                    char c3 = 0;
                    boolean z = false;
                    boolean z2 = false;
                    int i = -1;
                    int i2 = -1;
                    int i3 = 0;
                    boolean z3 = false;
                    while (!i()) {
                        char c4 = c();
                        if (c3 != '\\') {
                            if (c4 == '\'' && c4 != c && !z) {
                                z2 = !z2;
                            } else if (c4 == '\"' && c4 != c && !z2) {
                                z = !z;
                            }
                            if (!z2 && !z && !z3) {
                                if (c4 == c) {
                                    i3++;
                                    if (i == -1) {
                                        i = this.b;
                                    }
                                } else if (c4 == c2) {
                                    i3--;
                                }
                            }
                            if (i3 <= 0) {
                                break;
                            }
                            c3 = c4;
                        } else if (c4 == 'Q') {
                            z3 = true;
                        } else if (c4 == 'E') {
                            z3 = false;
                        }
                        if (i3 > 0 && c3 != 0) {
                            i2 = this.b;
                        }
                        if (i3 <= 0) {
                            break;
                            break;
                        }
                        c3 = c4;
                    }
                    String strSubstring = i2 >= 0 ? this.a.substring(i, i2) : "";
                    if (i3 <= 0) {
                        return strSubstring;
                    }
                    com.github.catvod.spider.merge.FM.I.c.a("Did not find balanced marker at '" + strSubstring + "'");
                    throw null;
                }

                public final String b() {
                    String strN;
                    int iIndexOf = this.a.indexOf(")", this.b);
                    if (iIndexOf != -1) {
                        strN = this.a.substring(this.b, iIndexOf);
                        this.b = strN.length() + this.b;
                    } else {
                        strN = n();
                    }
                    j(")");
                    return strN;
                }

                public final char c() {
                    String str = this.a;
                    int i = this.b;
                    this.b = i + 1;
                    return str.charAt(i);
                }

                public final void d(String str) {
                    if (!k(str)) {
                        throw new IllegalStateException("Queue did not match expected sequence");
                    }
                    int length = str.length();
                    int length2 = this.a.length();
                    int i = this.b;
                    if (length > length2 - i) {
                        throw new IllegalStateException("Queue not long enough to consume sequence");
                    }
                    this.b = i + length;
                }

                public final String e() {
                    int i = this.b;
                    while (!i()) {
                        if (!m()) {
                            char[] cArr = {'-', '_'};
                            boolean z = false;
                            if (!i()) {
                                for (int i2 = 0; i2 < 2; i2++) {
                                    if (this.a.charAt(this.b) == cArr[i2]) {
                                        z = true;
                                        break;
                                    }
                                }
                            }
                            if (!z) {
                                break;
                            }
                        }
                        this.b++;
                    }
                    return this.a.substring(i, this.b);
                }

                public final String f() {
                    int i = this.b;
                    while (!i() && (m() || l("*|", "|", "_", "-"))) {
                        this.b++;
                    }
                    return this.a.substring(i, this.b);
                }

                public final String g(String... strArr) {
                    int i = this.b;
                    while (!i() && !l(strArr)) {
                        this.b++;
                    }
                    return this.a.substring(i, this.b);
                }

                public final boolean h() {
                    boolean z = false;
                    while (true) {
                        if (!(!i() && com.github.catvod.spider.merge.FM.J.b.e(this.a.charAt(this.b)))) {
                            return z;
                        }
                        this.b++;
                        z = true;
                    }
                }

                public final boolean i() {
                    return this.a.length() - this.b == 0;
                }

                public final boolean j(String str) {
                    if (!k(str)) {
                        return false;
                    }
                    this.b = str.length() + this.b;
                    return true;
                }

                public final boolean k(String str) {
                    return this.a.regionMatches(true, this.b, str, 0, str.length());
                }

                public final boolean l(String... strArr) {
                    for (String str : strArr) {
                        if (k(str)) {
                            return true;
                        }
                    }
                    return false;
                }

                public final boolean m() {
                    return !i() && Character.isLetterOrDigit(this.a.charAt(this.b));
                }

                public final String n() {
                    String strSubstring = this.a.substring(this.b);
                    this.b = this.a.length();
                    return strSubstring;
                }

                public final String toString() {
                    return this.a.substring(this.b);
                }
            }
