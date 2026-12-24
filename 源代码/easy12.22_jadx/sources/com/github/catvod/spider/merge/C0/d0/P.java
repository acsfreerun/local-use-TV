            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class P {
                private String a;
                private int b = 0;

                public P(String str) {
                    com.github.catvod.spider.merge.C0.N.a.k(str);
                    this.a = str;
                }

                public static String o(String str) {
                    StringBuilder sbA = com.github.catvod.spider.merge.C0.b0.b.a();
                    char[] charArray = str.toCharArray();
                    int length = charArray.length;
                    int i = 0;
                    char c = 0;
                    while (i < length) {
                        char c2 = charArray[i];
                        if (c2 != '\\' || c == '\\') {
                            sbA.append(c2);
                        }
                        i++;
                        c = c2;
                    }
                    return com.github.catvod.spider.merge.C0.b0.b.g(sbA);
                }

                /* JADX WARN: Code duplicated, block: B:19:0x0032 A[LOOP:0: B:3:0x0008->B:19:0x0032, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:41:0x000e A[EDGE_INSN: B:41:0x000e->B:5:0x000e BREAK  A[LOOP:0: B:3:0x0008->B:19:0x0032], SYNTHETIC] */
                public final String a(char c, char c2) {
                    boolean z;
                    char c3 = 0;
                    boolean z2 = false;
                    boolean z3 = false;
                    int i = 0;
                    int i2 = -1;
                    int i3 = -1;
                    while (!i()) {
                        char c4 = c();
                        if (c3 != '\\') {
                            if (c4 != '\'' || c4 == c || z2) {
                                z = (c4 != '\"' || c4 == c || z3) ? z2 : !z2;
                            } else {
                                z3 = !z3;
                                z = z2;
                            }
                            if (!z3 && !z) {
                                if (c4 == c) {
                                    i++;
                                    if (i2 == -1) {
                                        i2 = this.b;
                                    }
                                } else if (c4 == c2) {
                                    i--;
                                }
                            }
                            if (i > 0) {
                                break;
                            }
                            z2 = z;
                        } else {
                            z = z2;
                        }
                        if (i > 0 && c3 != 0) {
                            i3 = this.b;
                        }
                        c3 = c4;
                        if (i > 0) {
                            break;
                            break;
                        }
                        z2 = z;
                    }
                    String strSubstring = i3 >= 0 ? this.a.substring(i2, i3) : "";
                    if (i <= 0) {
                        return strSubstring;
                    }
                    com.github.catvod.spider.merge.C0.N.a.a("Did not find balanced marker at '" + strSubstring + "'");
                    throw null;
                }

                public final String b() {
                    String strN;
                    int iIndexOf = this.a.indexOf(")", this.b);
                    if (iIndexOf != -1) {
                        strN = this.a.substring(this.b, iIndexOf);
                        this.b += strN.length();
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
                    this.b = length + i;
                }

                public final String e() {
                    boolean z;
                    int i = this.b;
                    while (!i()) {
                        if (!m()) {
                            if (!i()) {
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= 2) {
                                        z = false;
                                        break;
                                    }
                                    if (this.a.charAt(this.b) == new char[]{'-', '_'}[i2]) {
                                        z = true;
                                        break;
                                    }
                                    i2++;
                                }
                            } else {
                                z = false;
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
                        if (!(!i() && com.github.catvod.spider.merge.C0.b0.b.d(this.a.charAt(this.b)))) {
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
                    this.b += str.length();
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
