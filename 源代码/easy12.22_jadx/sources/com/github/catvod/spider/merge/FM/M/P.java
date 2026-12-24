            package com.github.catvod.spider.merge.FM.M;

            import java.util.ArrayList;
            import java.util.List;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class P {
                private static final String[] d = {",", ">", "+", "~", " "};
                private static final String[] e = {"=", "!=", "^=", "$=", "*=", "~="};
                private static final Pattern f = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);
                private static final Pattern g = Pattern.compile("([+-])?(\\d+)");
                private final com.github.catvod.spider.merge.FM.L.S a;
                private final String b;
                private final List<N> c = new ArrayList();

                private P(String str) {
                    com.github.catvod.spider.merge.FM.I.c.e(str);
                    String strTrim = str.trim();
                    this.b = strTrim;
                    this.a = new com.github.catvod.spider.merge.FM.L.S(strTrim);
                }

                /* JADX WARN: Code duplicated, block: B:33:0x00b9  */
                /* JADX WARN: Code duplicated, block: B:35:0x00bd  */
                /* JADX WARN: Code duplicated, block: B:37:0x00c1  */
                /* JADX WARN: Code duplicated, block: B:39:0x00c5 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:40:0x00c7  */
                /* JADX WARN: Code duplicated, block: B:42:0x00cb  */
                /* JADX WARN: Code duplicated, block: B:43:0x00ce  */
                /* JADX WARN: Code duplicated, block: B:45:0x00e5  */
                /* JADX WARN: Code duplicated, block: B:47:0x00f5  */
                /* JADX WARN: Code duplicated, block: B:48:0x0106  */
                /* JADX WARN: Code duplicated, block: B:49:0x0117  */
                /* JADX WARN: Code duplicated, block: B:50:0x0128  */
                /* JADX WARN: Code duplicated, block: B:53:0x013b  */
                /* JADX WARN: Code duplicated, block: B:54:0x0148  */
                /* JADX WARN: Type inference failed for: r10v3, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.M.N>] */
                /* JADX WARN: Type inference failed for: r1v10, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.M.N>] */
                /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.M.N>] */
                /* JADX WARN: Type inference failed for: r7v0, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.M.N>] */
                private void a(char c) {
                    N c0161d;
                    N n;
                    boolean z;
                    C0161d c0161d2;
                    AbstractC0163f abstractC0163f;
                    String str;
                    this.a.h();
                    StringBuilder sbB = com.github.catvod.spider.merge.FM.J.b.b();
                    while (!this.a.i()) {
                        if (this.a.k("(")) {
                            sbB.append("(");
                            sbB.append(this.a.a('(', ')'));
                            str = ")";
                        } else if (this.a.k("[")) {
                            sbB.append("[");
                            sbB.append(this.a.a('[', ']'));
                            str = "]";
                        } else if (!this.a.l(d)) {
                            sbB.append(this.a.c());
                        } else if (sbB.length() > 0) {
                            break;
                        } else {
                            this.a.c();
                        }
                        sbB.append(str);
                    }
                    N nJ = j(com.github.catvod.spider.merge.FM.J.b.h(sbB));
                    if (this.c.size() == 1) {
                        c0161d = (N) this.c.get(0);
                        if ((c0161d instanceof C0162e) && c != ',') {
                            C0162e c0162e = (C0162e) c0161d;
                            int i = c0162e.b;
                            n = i > 0 ? c0162e.a.get(i - 1) : null;
                            z = true;
                        }
                        this.c.clear();
                        if (c != ' ') {
                            c0161d2 = new C0161d(new X(n), nJ);
                        } else if (c != '>') {
                            c0161d2 = new C0161d(new U(n), nJ);
                        } else {
                            if (c != '~') {
                                if (c != '+') {
                                    c0161d2 = new C0161d(new V(n), nJ);
                                } else {
                                    if (c == ',') {
                                        throw new Q("Unknown combinator '%s'", Character.valueOf(c));
                                    }
                                    if (n instanceof C0162e) {
                                        abstractC0163f = (C0162e) n;
                                    } else {
                                        C0162e c0162e2 = new C0162e();
                                        c0162e2.a.add(n);
                                        c0162e2.b();
                                        abstractC0163f = c0162e2;
                                    }
                                    abstractC0163f.a.add(nJ);
                                    abstractC0163f.b();
                                }
                                if (z) {
                                    C0162e c0162e3 = (C0162e) c0161d;
                                    c0162e3.a.set(c0162e3.b - 1, abstractC0163f);
                                } else {
                                    c0161d = abstractC0163f;
                                }
                                this.c.add(c0161d);
                            }
                            c0161d2 = new C0161d(new Y(n), nJ);
                        }
                        abstractC0163f = c0161d2;
                        if (z) {
                            C0162e c0162e4 = (C0162e) c0161d;
                            c0162e4.a.set(c0162e4.b - 1, abstractC0163f);
                        } else {
                            c0161d = abstractC0163f;
                        }
                        this.c.add(c0161d);
                    }
                    c0161d = new C0161d(this.c);
                    n = c0161d;
                    z = false;
                    this.c.clear();
                    if (c != ' ') {
                        c0161d2 = new C0161d(new X(n), nJ);
                    } else if (c != '>') {
                        c0161d2 = new C0161d(new U(n), nJ);
                    } else {
                        if (c != '~') {
                            if (c != '+') {
                                c0161d2 = new C0161d(new V(n), nJ);
                            } else {
                                if (c == ',') {
                                    throw new Q("Unknown combinator '%s'", Character.valueOf(c));
                                }
                                if (n instanceof C0162e) {
                                    abstractC0163f = (C0162e) n;
                                } else {
                                    C0162e c0162e5 = new C0162e();
                                    c0162e5.a.add(n);
                                    c0162e5.b();
                                    abstractC0163f = c0162e5;
                                }
                                abstractC0163f.a.add(nJ);
                                abstractC0163f.b();
                            }
                            if (z) {
                                C0162e c0162e6 = (C0162e) c0161d;
                                c0162e6.a.set(c0162e6.b - 1, abstractC0163f);
                            } else {
                                c0161d = abstractC0163f;
                            }
                            this.c.add(c0161d);
                        }
                        c0161d2 = new C0161d(new Y(n), nJ);
                    }
                    abstractC0163f = c0161d2;
                    if (z) {
                        C0162e c0162e7 = (C0162e) c0161d;
                        c0162e7.a.set(c0162e7.b - 1, abstractC0163f);
                    } else {
                        c0161d = abstractC0163f;
                    }
                    this.c.add(c0161d);
                }

                private int b() {
                    String strTrim = this.a.b().trim();
                    int i = com.github.catvod.spider.merge.FM.J.b.f;
                    boolean z = false;
                    if (strTrim != null && strTrim.length() != 0) {
                        int length = strTrim.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            if (Character.isDigit(strTrim.codePointAt(i2))) {
                            }
                        }
                        z = true;
                    }
                    com.github.catvod.spider.merge.FM.I.c.d(z, "Index must be numeric");
                    return Integer.parseInt(strTrim);
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                private void c(boolean z) {
                    String str = z ? ":containsOwn" : ":contains";
                    this.a.d(str);
                    String strO = com.github.catvod.spider.merge.FM.L.S.o(this.a.a('(', ')'));
                    com.github.catvod.spider.merge.FM.I.c.f(strO, str + "(text) query must not be empty");
                    this.c.add(z ? new r(strO) : new C0175s(strO, 0));
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                private void d(boolean z) {
                    String str = z ? ":containsWholeOwnText" : ":containsWholeText";
                    this.a.d(str);
                    String strO = com.github.catvod.spider.merge.FM.L.S.o(this.a.a('(', ')'));
                    com.github.catvod.spider.merge.FM.I.c.f(strO, str + "(text) query must not be empty");
                    this.c.add(z ? new C0176t(strO, 0) : new C0177u(strO));
                }

                /* JADX WARN: Code duplicated, block: B:22:0x0075 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:23:0x0077  */
                /* JADX WARN: Code duplicated, block: B:24:0x007f  */
                /* JADX WARN: Code duplicated, block: B:25:0x0087 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:26:0x0089  */
                /* JADX WARN: Code duplicated, block: B:27:0x0091  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r9v10 */
                /* JADX WARN: Type inference failed for: r9v4, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r9v7 */
                /* JADX WARN: Type inference failed for: r9v8 */
                /* JADX WARN: Type inference failed for: r9v9 */
                private void e(boolean z, boolean z2) {
                    int i;
                    AbstractC0178v g2;
                    ?? r9;
                    String strE = com.github.catvod.spider.merge.FM.A.l.e(this.a.b());
                    Matcher matcher = f.matcher(strE);
                    Matcher matcher2 = g.matcher(strE);
                    int i2 = 0;
                    if (!"odd".equals(strE)) {
                        if ("even".equals(strE)) {
                            i = 0;
                        } else if (matcher.matches()) {
                            int i3 = matcher.group(3) != null ? Integer.parseInt(matcher.group(1).replaceFirst("^\\+", "")) : 1;
                            i = matcher.group(4) != null ? Integer.parseInt(matcher.group(4).replaceFirst("^\\+", "")) : 0;
                            i2 = i3;
                        } else {
                            if (!matcher2.matches()) {
                                throw new Q("Could not parse nth-index '%s': unexpected format", strE);
                            }
                            i = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                        }
                        if (z2) {
                            if (z) {
                                List<N> list = this.c;
                                g2 = new I(i2, i);
                                r9 = list;
                            } else {
                                List<N> list2 = this.c;
                                g2 = new J(i2, i);
                                r9 = list2;
                            }
                        } else if (z) {
                            List<N> list3 = this.c;
                            g2 = new H(i2, i);
                            r9 = list3;
                        } else {
                            List<N> list4 = this.c;
                            g2 = new G(i2, i);
                            r9 = list4;
                        }
                        r9.add(g2);
                    }
                    i = 1;
                    i2 = 2;
                    if (z2) {
                        if (z) {
                            List<N> list5 = this.c;
                            g2 = new I(i2, i);
                            r9 = list5;
                        } else {
                            List<N> list6 = this.c;
                            g2 = new J(i2, i);
                            r9 = list6;
                        }
                    } else if (z) {
                        List<N> list7 = this.c;
                        g2 = new H(i2, i);
                        r9 = list7;
                    } else {
                        List<N> list8 = this.c;
                        g2 = new G(i2, i);
                        r9 = list8;
                    }
                    r9.add(g2);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v113, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r0v77, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r0v82, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r1v27, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference incomplete: some casts might be missing */
                private void f() {
                    List<N> list;
                    N l;
                    List<N> list2;
                    N e2;
                    List<N> list3;
                    N c0172o;
                    List<N> list4;
                    N c0166i;
                    if (this.a.j("#")) {
                        String strE = this.a.e();
                        com.github.catvod.spider.merge.FM.I.c.e(strE);
                        this.c.add(new C0179w(strE));
                        return;
                    }
                    int i = 1;
                    if (this.a.j(".")) {
                        String strE2 = this.a.e();
                        com.github.catvod.spider.merge.FM.I.c.e(strE2);
                        this.c.add(new C0166i(strE2.trim(), i));
                        return;
                    }
                    int i2 = 0;
                    if (this.a.m() || this.a.k("*|")) {
                        String strE3 = com.github.catvod.spider.merge.FM.A.l.e(this.a.f());
                        com.github.catvod.spider.merge.FM.I.c.e(strE3);
                        if (strE3.startsWith("*|")) {
                            this.c.add(new C0162e(new C0175s(strE3.substring(2), 1), new C0176t(strE3.replace("*|", ":"), i)));
                            return;
                        } else {
                            if (strE3.contains("|")) {
                                strE3 = strE3.replace("|", ":");
                            }
                            this.c.add(new C0175s(strE3, 1));
                            return;
                        }
                    }
                    if (this.a.k("[")) {
                        com.github.catvod.spider.merge.FM.L.S s = new com.github.catvod.spider.merge.FM.L.S(this.a.a('[', ']'));
                        String strG = s.g(e);
                        com.github.catvod.spider.merge.FM.I.c.e(strG);
                        s.h();
                        if (s.i()) {
                            if (strG.startsWith("^")) {
                                list4 = this.c;
                                c0166i = new C0168k(strG.substring(1), 0);
                            } else {
                                list4 = this.c;
                                c0166i = new C0166i(strG, i2);
                            }
                            list4.add(c0166i);
                            return;
                        }
                        if (s.j("=")) {
                            list3 = this.c;
                            c0172o = new C0169l(strG, s.n());
                        } else if (s.j("!=")) {
                            list3 = this.c;
                            c0172o = new C0173p(strG, s.n());
                        } else if (s.j("^=")) {
                            list3 = this.c;
                            c0172o = new C0174q(strG, s.n());
                        } else if (s.j("$=")) {
                            list3 = this.c;
                            c0172o = new C0171n(strG, s.n());
                        } else if (s.j("*=")) {
                            list3 = this.c;
                            c0172o = new C0170m(strG, s.n());
                        } else {
                            if (!s.j("~=")) {
                                throw new Q("Could not parse attribute query '%s': unexpected token at '%s'", this.b, s.n());
                            }
                            list3 = this.c;
                            c0172o = new C0172o(strG, Pattern.compile(s.n()));
                        }
                        list3.add(c0172o);
                        return;
                    }
                    if (this.a.j("*")) {
                        this.c.add(new C0165h());
                        return;
                    }
                    if (this.a.j(":lt(")) {
                        this.c.add(new A(b()));
                        return;
                    }
                    if (this.a.j(":gt(")) {
                        this.c.add(new C0182z(b()));
                        return;
                    }
                    if (this.a.j(":eq(")) {
                        this.c.add(new C0180x(b()));
                        return;
                    }
                    if (this.a.k(":has(")) {
                        this.a.d(":has");
                        String strA = this.a.a('(', ')');
                        com.github.catvod.spider.merge.FM.I.c.f(strA, ":has(selector) sub-select must not be empty");
                        this.c.add(new T(j(strA)));
                        return;
                    }
                    if (this.a.k(":contains(")) {
                        c(false);
                        return;
                    }
                    if (this.a.k(":containsOwn(")) {
                        c(true);
                        return;
                    }
                    if (this.a.k(":containsWholeText(")) {
                        d(false);
                        return;
                    }
                    if (this.a.k(":containsWholeOwnText(")) {
                        d(true);
                        return;
                    }
                    if (this.a.k(":containsData(")) {
                        this.a.d(":containsData");
                        String strO = com.github.catvod.spider.merge.FM.L.S.o(this.a.a('(', ')'));
                        com.github.catvod.spider.merge.FM.I.c.f(strO, ":containsData(text) query must not be empty");
                        this.c.add(new C0168k(strO, 1));
                        return;
                    }
                    if (this.a.k(":matches(")) {
                        g(false);
                        return;
                    }
                    if (this.a.k(":matchesOwn(")) {
                        g(true);
                        return;
                    }
                    if (this.a.k(":matchesWholeText(")) {
                        h(false);
                        return;
                    }
                    if (this.a.k(":matchesWholeOwnText(")) {
                        h(true);
                        return;
                    }
                    if (this.a.k(":not(")) {
                        this.a.d(":not");
                        String strA2 = this.a.a('(', ')');
                        com.github.catvod.spider.merge.FM.I.c.f(strA2, ":not(selector) subselect must not be empty");
                        this.c.add(new W(j(strA2)));
                        return;
                    }
                    if (this.a.j(":nth-child(")) {
                        e(false, false);
                        return;
                    }
                    if (this.a.j(":nth-last-child(")) {
                        e(true, false);
                        return;
                    }
                    if (this.a.j(":nth-of-type(")) {
                        e(false, true);
                        return;
                    }
                    if (this.a.j(":nth-last-of-type(")) {
                        e(true, true);
                        return;
                    }
                    if (this.a.j(":first-child")) {
                        list = this.c;
                        l = new C(i2);
                    } else if (this.a.j(":last-child")) {
                        list = this.c;
                        l = new E(i2);
                    } else if (this.a.j(":first-of-type")) {
                        list = this.c;
                        l = new D();
                    } else {
                        if (!this.a.j(":last-of-type")) {
                            if (this.a.j(":only-child")) {
                                list2 = this.c;
                                e2 = new C(i);
                            } else if (this.a.j(":only-of-type")) {
                                list = this.c;
                                l = new K();
                            } else if (this.a.j(":empty")) {
                                list = this.c;
                                l = new B();
                            } else if (this.a.j(":root")) {
                                list2 = this.c;
                                e2 = new E(i);
                            } else {
                                if (!this.a.j(":matchText")) {
                                    throw new Q("Could not parse query '%s': unexpected token at '%s'", this.b, this.a.n());
                                }
                                list = this.c;
                                l = new L();
                            }
                            list2.add(e2);
                            return;
                        }
                        list = this.c;
                        l = new F();
                    }
                    list.add(l);
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                private void g(boolean z) {
                    String str = z ? ":matchesOwn" : ":matches";
                    this.a.d(str);
                    String strA = this.a.a('(', ')');
                    com.github.catvod.spider.merge.FM.I.c.f(strA, str + "(regex) query must not be empty");
                    this.c.add(z ? new C0166i(Pattern.compile(strA), 2) : new M(Pattern.compile(strA)));
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                private void h(boolean z) {
                    String str = z ? ":matchesWholeOwnText" : ":matchesWholeText";
                    this.a.d(str);
                    String strA = this.a.a('(', ')');
                    com.github.catvod.spider.merge.FM.I.c.f(strA, str + "(regex) query must not be empty");
                    this.c.add(z ? new C0168k(Pattern.compile(strA)) : new r(Pattern.compile(strA)));
                }

                public static N j(String str) {
                    try {
                        return new P(str).i();
                    } catch (IllegalArgumentException e2) {
                        throw new Q(e2.getMessage());
                    }
                }

                /* JADX WARN: Code duplicated, block: B:12:0x003e A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:24:0x0040 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:6:0x001c A[LOOP:0: B:7:0x001f->B:6:0x001c, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:9:0x0027  */
                /* JADX WARN: Type inference incomplete: some casts might be missing */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:11:0x0037). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0040 -> B:14:0x0042). Please report as a decompilation issue!!! */
                /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
                    java.lang.StackOverflowError
                    	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
                    	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
                    */
                final com.github.catvod.spider.merge.FM.M.N i() {
                    /*
                        r4 = this;
                        com.github.catvod.spider.merge.FM.L.S r0 = r4.a
                        r0.h()
                        com.github.catvod.spider.merge.FM.L.S r0 = r4.a
                        java.lang.String[] r1 = com.github.catvod.spider.merge.FM.M.P.d
                        boolean r0 = r0.l(r1)
                        if (r0 == 0) goto L1b
                        java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r4.c
                        com.github.catvod.spider.merge.FM.M.Z r1 = new com.github.catvod.spider.merge.FM.M.Z
                        r1.<init>()
                        r0.add(r1)
                        r0 = r4
                        goto L37
                    L1b:
                        r0 = r4
                    L1c:
                        r0.f()
                    L1f:
                        com.github.catvod.spider.merge.FM.L.S r1 = r0.a
                        boolean r1 = r1.i()
                        if (r1 != 0) goto L46
                        com.github.catvod.spider.merge.FM.L.S r1 = r0.a
                        boolean r1 = r1.h()
                        com.github.catvod.spider.merge.FM.L.S r2 = r0.a
                        java.lang.String[] r3 = com.github.catvod.spider.merge.FM.M.P.d
                        boolean r2 = r2.l(r3)
                        if (r2 == 0) goto L3e
                    L37:
                        com.github.catvod.spider.merge.FM.L.S r1 = r0.a
                        char r1 = r1.c()
                        goto L42
                    L3e:
                        if (r1 == 0) goto L1c
                        r1 = 32
                    L42:
                        r0.a(r1)
                        goto L1f
                    L46:
                        java.util.List<com.github.catvod.spider.merge.FM.M.N> r1 = r0.c
                        int r1 = r1.size()
                        r2 = 1
                        if (r1 != r2) goto L59
                        java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r0.c
                        r1 = 0
                        java.lang.Object r0 = r0.get(r1)
                        com.github.catvod.spider.merge.FM.M.N r0 = (com.github.catvod.spider.merge.FM.M.N) r0
                        return r0
                    L59:
                        com.github.catvod.spider.merge.FM.M.d r1 = new com.github.catvod.spider.merge.FM.M.d
                        java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r0.c
                        r1.<init>(r0)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.FM.M.P.i():com.github.catvod.spider.merge.FM.M.N");
                }

                public final String toString() {
                    return this.b;
                }
            }
