            package com.github.catvod.spider.merge.C0.e0;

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
                private final com.github.catvod.spider.merge.C0.d0.P a;
                private final String b;
                private final List<N> c = new ArrayList();

                private P(String str) {
                    com.github.catvod.spider.merge.C0.N.a.i(str);
                    String strTrim = str.trim();
                    this.b = strTrim;
                    this.a = new com.github.catvod.spider.merge.C0.d0.P(strTrim);
                }

                /* JADX WARN: Code duplicated, block: B:25:0x009b  */
                /* JADX WARN: Code duplicated, block: B:27:0x009f  */
                /* JADX WARN: Code duplicated, block: B:29:0x00a3  */
                /* JADX WARN: Code duplicated, block: B:31:0x00a7 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:32:0x00a9  */
                /* JADX WARN: Code duplicated, block: B:34:0x00ad  */
                /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
                /* JADX WARN: Code duplicated, block: B:44:0x00e5  */
                /* JADX WARN: Code duplicated, block: B:45:0x00f3  */
                /* JADX WARN: Code duplicated, block: B:47:0x010c  */
                /* JADX WARN: Code duplicated, block: B:48:0x011e  */
                /* JADX WARN: Code duplicated, block: B:49:0x0130  */
                /* JADX WARN: Code duplicated, block: B:50:0x0143  */
                /* JADX WARN: Code duplicated, block: B:51:0x0156  */
                /* JADX WARN: Instruction removed from duplicated block: B:45:0x00f3, please report this as an issue */
                /* JADX WARN: Type inference incomplete: some casts might be missing */
                private void a(char c) {
                    N c0068d;
                    N n;
                    N n2;
                    boolean z;
                    N c0068d2;
                    C0069e c0069e;
                    String str;
                    this.a.h();
                    StringBuilder sbA = com.github.catvod.spider.merge.C0.b0.b.a();
                    while (!this.a.i()) {
                        if (this.a.k("(")) {
                            sbA.append("(");
                            sbA.append(this.a.a('(', ')'));
                            str = ")";
                        } else if (this.a.k("[")) {
                            sbA.append("[");
                            sbA.append(this.a.a('[', ']'));
                            str = "]";
                        } else if (this.a.l(d)) {
                            break;
                        } else {
                            sbA.append(this.a.c());
                        }
                        sbA.append(str);
                    }
                    N nH = h(com.github.catvod.spider.merge.C0.b0.b.g(sbA));
                    if (this.c.size() == 1) {
                        c0068d = this.c.get(0);
                        if ((c0068d instanceof C0069e) && c != ',') {
                            C0069e c0069e2 = (C0069e) c0068d;
                            int i = c0069e2.b;
                            n = i > 0 ? c0069e2.a.get(i - 1) : null;
                            n2 = c0068d;
                            z = true;
                        }
                        this.c.clear();
                        if (c != ' ') {
                            c0068d2 = new C0068d(new W(n), nH);
                        } else if (c != '>') {
                            c0068d2 = new C0068d(new T(n), nH);
                        } else if (c != '~') {
                            c0068d2 = new C0068d(new X(n), nH);
                        } else if (c != '+') {
                            c0068d2 = new C0068d(new U(n), nH);
                        } else {
                            if (c == ',') {
                                throw new Q("Unknown combinator: " + c, new Object[0]);
                            }
                            if (n instanceof C0069e) {
                                c0069e = (C0069e) n;
                            } else {
                                c0069e = new C0069e();
                                c0069e.a.add(n);
                                c0069e.b();
                            }
                            c0069e.a.add(nH);
                            c0069e.b();
                            c0068d2 = c0069e;
                        }
                        if (z) {
                            C0069e c0069e3 = (C0069e) n2;
                            c0069e3.a.set(c0069e3.b - 1, c0068d2);
                        } else {
                            n2 = c0068d2;
                        }
                        this.c.add(n2);
                    }
                    c0068d = new C0068d(this.c);
                    n = c0068d;
                    n2 = c0068d;
                    z = false;
                    this.c.clear();
                    if (c != ' ') {
                        c0068d2 = new C0068d(new W(n), nH);
                    } else if (c != '>') {
                        c0068d2 = new C0068d(new T(n), nH);
                    } else if (c != '~') {
                        c0068d2 = new C0068d(new X(n), nH);
                    } else if (c != '+') {
                        c0068d2 = new C0068d(new U(n), nH);
                    } else {
                        if (c == ',') {
                            throw new Q("Unknown combinator: " + c, new Object[0]);
                        }
                        if (n instanceof C0069e) {
                            c0069e = (C0069e) n;
                        } else {
                            c0069e = new C0069e();
                            c0069e.a.add(n);
                            c0069e.b();
                        }
                        c0069e.a.add(nH);
                        c0069e.b();
                        c0068d2 = c0069e;
                    }
                    if (z) {
                        C0069e c0069e4 = (C0069e) n2;
                        c0069e4.a.set(c0069e4.b - 1, c0068d2);
                    } else {
                        n2 = c0068d2;
                    }
                    this.c.add(n2);
                }

                private int b() {
                    boolean z = false;
                    String strTrim = this.a.b().trim();
                    int i = com.github.catvod.spider.merge.C0.b0.b.d;
                    if (strTrim != null && strTrim.length() != 0) {
                        int length = strTrim.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            if (Character.isDigit(strTrim.codePointAt(i2))) {
                            }
                        }
                        z = true;
                    }
                    if (z) {
                        return Integer.parseInt(strTrim);
                    }
                    throw new IllegalArgumentException("Index must be numeric");
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v10 */
                /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r0v9 */
                private void c(boolean z) {
                    Object c0082s;
                    ?? r0;
                    this.a.d(z ? ":containsOwn" : ":contains");
                    String strO = com.github.catvod.spider.merge.C0.d0.P.o(this.a.a('(', ')'));
                    com.github.catvod.spider.merge.C0.N.a.j(strO, ":contains(text) query must not be empty");
                    if (z) {
                        List<N> list = this.c;
                        c0082s = new r(strO);
                        r0 = list;
                    } else {
                        List<N> list2 = this.c;
                        c0082s = new C0082s(strO);
                        r0 = list2;
                    }
                    r0.add(c0082s);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v10 */
                /* JADX WARN: Type inference failed for: r1v11 */
                /* JADX WARN: Type inference failed for: r1v12 */
                /* JADX WARN: Type inference failed for: r1v13 */
                /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
                private void d(boolean z, boolean z2) {
                    int i;
                    int i2;
                    Object e2;
                    ?? r1;
                    int i3 = 1;
                    String strD = com.github.catvod.spider.merge.C0.x.a.d(this.a.b());
                    Matcher matcher = f.matcher(strD);
                    Matcher matcher2 = g.matcher(strD);
                    if ("odd".equals(strD)) {
                        i = 2;
                        i2 = i3;
                    } else if ("even".equals(strD)) {
                        i3 = 0;
                        i = 2;
                        i2 = i3;
                    } else if (matcher.matches()) {
                        i = matcher.group(3) != null ? Integer.parseInt(matcher.group(1).replaceFirst("^\\+", "")) : 1;
                        i2 = matcher.group(4) != null ? Integer.parseInt(matcher.group(4).replaceFirst("^\\+", "")) : 0;
                    } else {
                        if (!matcher2.matches()) {
                            throw new Q("Could not parse nth-index '%s': unexpected format", strD);
                        }
                        i = 0;
                        i2 = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                    }
                    if (z2) {
                        if (z) {
                            List<N> list = this.c;
                            e2 = new G(i, i2);
                            r1 = list;
                        } else {
                            List<N> list2 = this.c;
                            e2 = new H(i, i2);
                            r1 = list2;
                        }
                    } else if (z) {
                        List<N> list3 = this.c;
                        e2 = new F(i, i2);
                        r1 = list3;
                    } else {
                        List<N> list4 = this.c;
                        e2 = new E(i, i2);
                        r1 = list4;
                    }
                    r1.add(e2);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v119, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r0v69, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r1v45, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r1v67, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference incomplete: some casts might be missing */
                private void e() {
                    List<N> list;
                    Object j;
                    List<N> list2;
                    Object c;
                    List<N> list3;
                    Object c0079o;
                    List<N> list4;
                    Object c0073i;
                    int i = 2;
                    int i2 = 0;
                    int i3 = 1;
                    if (this.a.j("#")) {
                        String strE = this.a.e();
                        com.github.catvod.spider.merge.C0.N.a.i(strE);
                        this.c.add(new C0084u(strE));
                        return;
                    }
                    if (this.a.j(".")) {
                        String strE2 = this.a.e();
                        com.github.catvod.spider.merge.C0.N.a.i(strE2);
                        this.c.add(new C0073i(strE2.trim(), i3));
                        return;
                    }
                    if (this.a.m() || this.a.k("*|")) {
                        String strD = com.github.catvod.spider.merge.C0.x.a.d(this.a.f());
                        com.github.catvod.spider.merge.C0.N.a.i(strD);
                        if (strD.startsWith("*|")) {
                            this.c.add(new C0069e(new M(strD), new C0073i(strD.replace("*|", ":"), i)));
                            return;
                        }
                        if (strD.contains("|")) {
                            strD = strD.replace("|", ":");
                        }
                        this.c.add(new M(strD));
                        return;
                    }
                    if (this.a.k("[")) {
                        com.github.catvod.spider.merge.C0.d0.P p = new com.github.catvod.spider.merge.C0.d0.P(this.a.a('[', ']'));
                        String strG = p.g(e);
                        com.github.catvod.spider.merge.C0.N.a.i(strG);
                        p.h();
                        if (p.i()) {
                            if (strG.startsWith("^")) {
                                list4 = this.c;
                                c0073i = new C0075k(strG.substring(1), 0);
                            } else {
                                list4 = this.c;
                                c0073i = new C0073i(strG, i2);
                            }
                            list4.add(c0073i);
                            return;
                        }
                        if (p.j("=")) {
                            list3 = this.c;
                            c0079o = new C0076l(strG, p.n());
                        } else if (p.j("!=")) {
                            list3 = this.c;
                            c0079o = new C0080p(strG, p.n());
                        } else if (p.j("^=")) {
                            list3 = this.c;
                            c0079o = new C0081q(strG, p.n());
                        } else if (p.j("$=")) {
                            list3 = this.c;
                            c0079o = new C0078n(strG, p.n());
                        } else if (p.j("*=")) {
                            list3 = this.c;
                            c0079o = new C0077m(strG, p.n());
                        } else {
                            if (!p.j("~=")) {
                                throw new Q("Could not parse attribute query '%s': unexpected token at '%s'", this.b, p.n());
                            }
                            list3 = this.c;
                            c0079o = new C0079o(strG, Pattern.compile(p.n()));
                        }
                        list3.add(c0079o);
                        return;
                    }
                    if (this.a.j("*")) {
                        this.c.add(new C0072h());
                        return;
                    }
                    if (this.a.j(":lt(")) {
                        this.c.add(new C0088y(b()));
                        return;
                    }
                    if (this.a.j(":gt(")) {
                        this.c.add(new C0087x(b()));
                        return;
                    }
                    if (this.a.j(":eq(")) {
                        this.c.add(new C0085v(b()));
                        return;
                    }
                    if (this.a.k(":has(")) {
                        this.a.d(":has");
                        String strA = this.a.a('(', ')');
                        com.github.catvod.spider.merge.C0.N.a.j(strA, ":has(el) subselect must not be empty");
                        this.c.add(new S(h(strA)));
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
                    if (this.a.k(":containsData(")) {
                        this.a.d(":containsData");
                        String strO = com.github.catvod.spider.merge.C0.d0.P.o(this.a.a('(', ')'));
                        com.github.catvod.spider.merge.C0.N.a.j(strO, ":containsData(text) query must not be empty");
                        this.c.add(new C0075k(strO, 1));
                        return;
                    }
                    if (this.a.k(":matches(")) {
                        f(false);
                        return;
                    }
                    if (this.a.k(":matchesOwn(")) {
                        f(true);
                        return;
                    }
                    if (this.a.k(":not(")) {
                        this.a.d(":not");
                        String strA2 = this.a.a('(', ')');
                        com.github.catvod.spider.merge.C0.N.a.j(strA2, ":not(selector) subselect must not be empty");
                        this.c.add(new V(h(strA2)));
                        return;
                    }
                    if (this.a.j(":nth-child(")) {
                        d(false, false);
                        return;
                    }
                    if (this.a.j(":nth-last-child(")) {
                        d(true, false);
                        return;
                    }
                    if (this.a.j(":nth-of-type(")) {
                        d(false, true);
                        return;
                    }
                    if (this.a.j(":nth-last-of-type(")) {
                        d(true, true);
                        return;
                    }
                    if (this.a.j(":first-child")) {
                        list = this.c;
                        j = new A(i2);
                    } else if (this.a.j(":last-child")) {
                        list = this.c;
                        j = new C(i2);
                    } else if (this.a.j(":first-of-type")) {
                        list = this.c;
                        j = new B();
                    } else {
                        if (!this.a.j(":last-of-type")) {
                            if (this.a.j(":only-child")) {
                                list2 = this.c;
                                c = new A(i3);
                            } else if (this.a.j(":only-of-type")) {
                                list = this.c;
                                j = new I();
                            } else if (this.a.j(":empty")) {
                                list = this.c;
                                j = new C0089z();
                            } else if (this.a.j(":root")) {
                                list2 = this.c;
                                c = new C(i3);
                            } else {
                                if (!this.a.j(":matchText")) {
                                    throw new Q("Could not parse query '%s': unexpected token at '%s'", this.b, this.a.n());
                                }
                                list = this.c;
                                j = new J();
                            }
                            list2.add(c);
                            return;
                        }
                        list = this.c;
                        j = new D();
                    }
                    list.add(j);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r0v8 */
                /* JADX WARN: Type inference failed for: r0v9 */
                private void f(boolean z) {
                    Object k;
                    ?? r0;
                    this.a.d(z ? ":matchesOwn" : ":matches");
                    String strA = this.a.a('(', ')');
                    com.github.catvod.spider.merge.C0.N.a.j(strA, ":matches(regex) query must not be empty");
                    if (z) {
                        List<N> list = this.c;
                        k = new L(Pattern.compile(strA));
                        r0 = list;
                    } else {
                        List<N> list2 = this.c;
                        k = new K(Pattern.compile(strA));
                        r0 = list2;
                    }
                    r0.add(k);
                }

                public static N h(String str) {
                    try {
                        return new P(str).g();
                    } catch (IllegalArgumentException e2) {
                        throw new Q(e2.getMessage(), new Object[0]);
                    }
                }

                /* JADX WARN: Code duplicated, block: B:11:0x003a A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:13:0x003f A[LOOP:0: B:7:0x0022->B:13:0x003f, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:21:0x0019 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:22:0x003c A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:9:0x002a  */
                /* JADX WARN: Type inference incomplete: some casts might be missing */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0038 -> B:5:0x0019). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x003c -> B:6:0x001f). Please report as a decompilation issue!!! */
                /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
                    java.lang.StackOverflowError
                    	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
                    	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
                    */
                final com.github.catvod.spider.merge.C0.e0.N g() {
                    /*
                        r3 = this;
                        com.github.catvod.spider.merge.C0.d0.P r0 = r3.a
                        r0.h()
                        com.github.catvod.spider.merge.C0.d0.P r0 = r3.a
                        java.lang.String[] r1 = com.github.catvod.spider.merge.C0.e0.P.d
                        boolean r0 = r0.l(r1)
                        if (r0 == 0) goto L3f
                        java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r3.c
                        com.github.catvod.spider.merge.C0.e0.Y r1 = new com.github.catvod.spider.merge.C0.e0.Y
                        r1.<init>()
                        r0.add(r1)
                    L19:
                        com.github.catvod.spider.merge.C0.d0.P r0 = r3.a
                        char r0 = r0.c()
                    L1f:
                        r3.a(r0)
                    L22:
                        com.github.catvod.spider.merge.C0.d0.P r0 = r3.a
                        boolean r0 = r0.i()
                        if (r0 != 0) goto L43
                        com.github.catvod.spider.merge.C0.d0.P r0 = r3.a
                        boolean r0 = r0.h()
                        com.github.catvod.spider.merge.C0.d0.P r1 = r3.a
                        java.lang.String[] r2 = com.github.catvod.spider.merge.C0.e0.P.d
                        boolean r1 = r1.l(r2)
                        if (r1 != 0) goto L19
                        if (r0 == 0) goto L3f
                        r0 = 32
                        goto L1f
                    L3f:
                        r3.e()
                        goto L22
                    L43:
                        java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r3.c
                        int r0 = r0.size()
                        r1 = 1
                        if (r0 != r1) goto L56
                        java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r3.c
                        r1 = 0
                        java.lang.Object r0 = r0.get(r1)
                        com.github.catvod.spider.merge.C0.e0.N r0 = (com.github.catvod.spider.merge.C0.e0.N) r0
                    L55:
                        return r0
                    L56:
                        com.github.catvod.spider.merge.C0.e0.d r0 = new com.github.catvod.spider.merge.C0.e0.d
                        java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r3.c
                        r0.<init>(r1)
                        goto L55
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.C0.e0.P.g():com.github.catvod.spider.merge.C0.e0.N");
                }

                public final String toString() {
                    return this.b;
                }
            }
