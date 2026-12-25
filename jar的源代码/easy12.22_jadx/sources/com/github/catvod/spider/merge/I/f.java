            package com.github.catvod.spider.merge.I;

            import com.github.catvod.spider.merge.H.j;
            import java.util.ArrayList;
            import java.util.List;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class f {
                private static final String[] d = {",", ">", "+", "~", " "};
                private static final String[] e = {"=", "!=", "^=", "$=", "*=", "~="};
                private static final Pattern f = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);
                private static final Pattern g = Pattern.compile("([+-])?(\\d+)");
                private final j a;
                private final String b;
                private final List<d> c = new ArrayList();

                private f(String str) {
                    com.github.catvod.spider.merge.E.c.e(str);
                    String strTrim = str.trim();
                    this.b = strTrim;
                    this.a = new j(strTrim);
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
                /* JADX WARN: Type inference failed for: r10v3, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.I.d>] */
                /* JADX WARN: Type inference failed for: r1v10, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.I.d>] */
                /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.I.d>] */
                /* JADX WARN: Type inference failed for: r7v0, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.I.d>] */
                private void a(char c) {
                    d aVar;
                    d dVar;
                    boolean z;
                    b.a aVar2;
                    b bVar;
                    String str;
                    this.a.h();
                    StringBuilder sbB = com.github.catvod.spider.merge.F.b.b();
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
                    d dVarJ = j(com.github.catvod.spider.merge.F.b.h(sbB));
                    if (this.c.size() == 1) {
                        aVar = (d) this.c.get(0);
                        if ((aVar instanceof b.C0005b) && c != ',') {
                            b.C0005b c0005b = (b.C0005b) aVar;
                            int i = c0005b.b;
                            dVar = i > 0 ? c0005b.a.get(i - 1) : null;
                            z = true;
                        }
                        this.c.clear();
                        if (c != ' ') {
                            aVar2 = new b.a(new h.e(dVar), dVarJ);
                        } else if (c != '>') {
                            aVar2 = new b.a(new h.b(dVar), dVarJ);
                        } else {
                            if (c != '~') {
                                if (c != '+') {
                                    aVar2 = new b.a(new h.c(dVar), dVarJ);
                                } else {
                                    if (c == ',') {
                                        throw new g("Unknown combinator '%s'", Character.valueOf(c));
                                    }
                                    if (dVar instanceof b.C0005b) {
                                        bVar = (b.C0005b) dVar;
                                    } else {
                                        b.C0005b c0005b2 = new b.C0005b();
                                        c0005b2.a.add(dVar);
                                        c0005b2.b();
                                        bVar = c0005b2;
                                    }
                                    bVar.a.add(dVarJ);
                                    bVar.b();
                                }
                                if (z) {
                                    b.C0005b c0005b3 = (b.C0005b) aVar;
                                    c0005b3.a.set(c0005b3.b - 1, bVar);
                                } else {
                                    aVar = bVar;
                                }
                                this.c.add(aVar);
                            }
                            aVar2 = new b.a(new h.f(dVar), dVarJ);
                        }
                        bVar = aVar2;
                        if (z) {
                            b.C0005b c0005b4 = (b.C0005b) aVar;
                            c0005b4.a.set(c0005b4.b - 1, bVar);
                        } else {
                            aVar = bVar;
                        }
                        this.c.add(aVar);
                    }
                    aVar = new b.a(this.c);
                    dVar = aVar;
                    z = false;
                    this.c.clear();
                    if (c != ' ') {
                        aVar2 = new b.a(new h.e(dVar), dVarJ);
                    } else if (c != '>') {
                        aVar2 = new b.a(new h.b(dVar), dVarJ);
                    } else {
                        if (c != '~') {
                            if (c != '+') {
                                aVar2 = new b.a(new h.c(dVar), dVarJ);
                            } else {
                                if (c == ',') {
                                    throw new g("Unknown combinator '%s'", Character.valueOf(c));
                                }
                                if (dVar instanceof b.C0005b) {
                                    bVar = (b.C0005b) dVar;
                                } else {
                                    b.C0005b c0005b5 = new b.C0005b();
                                    c0005b5.a.add(dVar);
                                    c0005b5.b();
                                    bVar = c0005b5;
                                }
                                bVar.a.add(dVarJ);
                                bVar.b();
                            }
                            if (z) {
                                b.C0005b c0005b6 = (b.C0005b) aVar;
                                c0005b6.a.set(c0005b6.b - 1, bVar);
                            } else {
                                aVar = bVar;
                            }
                            this.c.add(aVar);
                        }
                        aVar2 = new b.a(new h.f(dVar), dVarJ);
                    }
                    bVar = aVar2;
                    if (z) {
                        b.C0005b c0005b7 = (b.C0005b) aVar;
                        c0005b7.a.set(c0005b7.b - 1, bVar);
                    } else {
                        aVar = bVar;
                    }
                    this.c.add(aVar);
                }

                private int b() {
                    String strTrim = this.a.b().trim();
                    int i = com.github.catvod.spider.merge.F.b.f;
                    boolean z = false;
                    if (strTrim != null && strTrim.length() != 0) {
                        int length = strTrim.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            if (Character.isDigit(strTrim.codePointAt(i2))) {
                            }
                        }
                        z = true;
                    }
                    com.github.catvod.spider.merge.E.c.d(z, "Index must be numeric");
                    return Integer.parseInt(strTrim);
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                private void c(boolean z) {
                    String str = z ? ":containsOwn" : ":contains";
                    this.a.d(str);
                    String strO = j.o(this.a.a('(', ')'));
                    com.github.catvod.spider.merge.E.c.f(strO, str + "(text) query must not be empty");
                    this.c.add(z ? new d.C0277m(strO) : new d.C0278n(strO));
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                private void d(boolean z) {
                    String str = z ? ":containsWholeOwnText" : ":containsWholeText";
                    this.a.d(str);
                    String strO = j.o(this.a.a('(', ')'));
                    com.github.catvod.spider.merge.E.c.f(strO, str + "(text) query must not be empty");
                    this.c.add(z ? new d.C0279o(strO) : new d.p(strO));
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
                    d.q b;
                    ?? r9;
                    String strF = com.github.catvod.spider.merge.F.a.f(this.a.b());
                    Matcher matcher = f.matcher(strF);
                    Matcher matcher2 = g.matcher(strF);
                    int i2 = 0;
                    if (!"odd".equals(strF)) {
                        if ("even".equals(strF)) {
                            i = 0;
                        } else if (matcher.matches()) {
                            int i3 = matcher.group(3) != null ? Integer.parseInt(matcher.group(1).replaceFirst("^\\+", "")) : 1;
                            i = matcher.group(4) != null ? Integer.parseInt(matcher.group(4).replaceFirst("^\\+", "")) : 0;
                            i2 = i3;
                        } else {
                            if (!matcher2.matches()) {
                                throw new g("Could not parse nth-index '%s': unexpected format", strF);
                            }
                            i = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                        }
                        if (z2) {
                            if (z) {
                                List<d> list = this.c;
                                b = new d.D(i2, i);
                                r9 = list;
                            } else {
                                List<d> list2 = this.c;
                                b = new d.E(i2, i);
                                r9 = list2;
                            }
                        } else if (z) {
                            List<d> list3 = this.c;
                            b = new d.C(i2, i);
                            r9 = list3;
                        } else {
                            List<d> list4 = this.c;
                            b = new d.B(i2, i);
                            r9 = list4;
                        }
                        r9.add(b);
                    }
                    i = 1;
                    i2 = 2;
                    if (z2) {
                        if (z) {
                            List<d> list5 = this.c;
                            b = new d.D(i2, i);
                            r9 = list5;
                        } else {
                            List<d> list6 = this.c;
                            b = new d.E(i2, i);
                            r9 = list6;
                        }
                    } else if (z) {
                        List<d> list7 = this.c;
                        b = new d.C(i2, i);
                        r9 = list7;
                    } else {
                        List<d> list8 = this.c;
                        b = new d.B(i2, i);
                        r9 = list8;
                    }
                    r9.add(b);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v112, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r0v81, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r2v23, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference incomplete: some casts might be missing */
                private void f() {
                    List<d> list;
                    Object i;
                    List<d> list2;
                    Object c0272h;
                    List<d> list3;
                    Object c0267b;
                    if (this.a.j("#")) {
                        String strE = this.a.e();
                        com.github.catvod.spider.merge.E.c.e(strE);
                        this.c.add(new d.r(strE));
                        return;
                    }
                    if (this.a.j(".")) {
                        String strE2 = this.a.e();
                        com.github.catvod.spider.merge.E.c.e(strE2);
                        this.c.add(new d.C0275k(strE2.trim()));
                        return;
                    }
                    if (this.a.m() || this.a.k("*|")) {
                        String strF = com.github.catvod.spider.merge.F.a.f(this.a.f());
                        com.github.catvod.spider.merge.E.c.e(strF);
                        if (strF.startsWith("*|")) {
                            this.c.add(new b.C0005b(new d.N(strF.substring(2)), new d.O(strF.replace("*|", ":"))));
                            return;
                        } else {
                            if (strF.contains("|")) {
                                strF = strF.replace("|", ":");
                            }
                            this.c.add(new d.N(strF));
                            return;
                        }
                    }
                    if (this.a.k("[")) {
                        j jVar = new j(this.a.a('[', ']'));
                        String strG = jVar.g(e);
                        com.github.catvod.spider.merge.E.c.e(strG);
                        jVar.h();
                        if (jVar.i()) {
                            if (strG.startsWith("^")) {
                                list3 = this.c;
                                c0267b = new d.C0006d(strG.substring(1));
                            } else {
                                list3 = this.c;
                                c0267b = new d.C0267b(strG);
                            }
                            list3.add(c0267b);
                            return;
                        }
                        if (jVar.j("=")) {
                            list2 = this.c;
                            c0272h = new d.C0269e(strG, jVar.n());
                        } else if (jVar.j("!=")) {
                            list2 = this.c;
                            c0272h = new d.C0273i(strG, jVar.n());
                        } else if (jVar.j("^=")) {
                            list2 = this.c;
                            c0272h = new d.C0274j(strG, jVar.n());
                        } else if (jVar.j("$=")) {
                            list2 = this.c;
                            c0272h = new d.C0271g(strG, jVar.n());
                        } else if (jVar.j("*=")) {
                            list2 = this.c;
                            c0272h = new d.C0270f(strG, jVar.n());
                        } else {
                            if (!jVar.j("~=")) {
                                throw new g("Could not parse attribute query '%s': unexpected token at '%s'", this.b, jVar.n());
                            }
                            list2 = this.c;
                            c0272h = new d.C0272h(strG, Pattern.compile(jVar.n()));
                        }
                        list2.add(c0272h);
                        return;
                    }
                    if (this.a.j("*")) {
                        this.c.add(new d.C0266a());
                        return;
                    }
                    if (this.a.j(":lt(")) {
                        this.c.add(new d.v(b()));
                        return;
                    }
                    if (this.a.j(":gt(")) {
                        this.c.add(new d.u(b()));
                        return;
                    }
                    if (this.a.j(":eq(")) {
                        this.c.add(new d.s(b()));
                        return;
                    }
                    if (this.a.k(":has(")) {
                        this.a.d(":has");
                        String strA = this.a.a('(', ')');
                        com.github.catvod.spider.merge.E.c.f(strA, ":has(selector) sub-select must not be empty");
                        this.c.add(new h.a(j(strA)));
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
                        String strO = j.o(this.a.a('(', ')'));
                        com.github.catvod.spider.merge.E.c.f(strO, ":containsData(text) query must not be empty");
                        this.c.add(new d.C0276l(strO));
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
                        com.github.catvod.spider.merge.E.c.f(strA2, ":not(selector) subselect must not be empty");
                        this.c.add(new h.d(j(strA2)));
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
                        i = new d.x();
                    } else if (this.a.j(":last-child")) {
                        list = this.c;
                        i = new d.z();
                    } else if (this.a.j(":first-of-type")) {
                        list = this.c;
                        i = new d.y();
                    } else if (this.a.j(":last-of-type")) {
                        list = this.c;
                        i = new d.A();
                    } else if (this.a.j(":only-child")) {
                        list = this.c;
                        i = new d.F();
                    } else if (this.a.j(":only-of-type")) {
                        list = this.c;
                        i = new d.G();
                    } else if (this.a.j(":empty")) {
                        list = this.c;
                        i = new d.w();
                    } else if (this.a.j(":root")) {
                        list = this.c;
                        i = new d.H();
                    } else {
                        if (!this.a.j(":matchText")) {
                            throw new g("Could not parse query '%s': unexpected token at '%s'", this.b, this.a.n());
                        }
                        list = this.c;
                        i = new d.I();
                    }
                    list.add(i);
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                private void g(boolean z) {
                    String str = z ? ":matchesOwn" : ":matches";
                    this.a.d(str);
                    String strA = this.a.a('(', ')');
                    com.github.catvod.spider.merge.E.c.f(strA, str + "(regex) query must not be empty");
                    this.c.add(z ? new d.K(Pattern.compile(strA)) : new d.J(Pattern.compile(strA)));
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                private void h(boolean z) {
                    String str = z ? ":matchesWholeOwnText" : ":matchesWholeText";
                    this.a.d(str);
                    String strA = this.a.a('(', ')');
                    com.github.catvod.spider.merge.E.c.f(strA, str + "(regex) query must not be empty");
                    this.c.add(z ? new d.L(Pattern.compile(strA)) : new d.M(Pattern.compile(strA)));
                }

                public static d j(String str) {
                    try {
                        return new f(str).i();
                    } catch (IllegalArgumentException e2) {
                        throw new g(e2.getMessage());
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
                final com.github.catvod.spider.merge.I.d i() {
                    /*
                        r4 = this;
                        com.github.catvod.spider.merge.H.j r0 = r4.a
                        r0.h()
                        com.github.catvod.spider.merge.H.j r0 = r4.a
                        java.lang.String[] r1 = com.github.catvod.spider.merge.I.f.d
                        boolean r0 = r0.l(r1)
                        if (r0 == 0) goto L1b
                        java.util.List<com.github.catvod.spider.merge.I.d> r0 = r4.c
                        com.github.catvod.spider.merge.I.h$g r1 = new com.github.catvod.spider.merge.I.h$g
                        r1.<init>()
                        r0.add(r1)
                        r0 = r4
                        goto L37
                    L1b:
                        r0 = r4
                    L1c:
                        r0.f()
                    L1f:
                        com.github.catvod.spider.merge.H.j r1 = r0.a
                        boolean r1 = r1.i()
                        if (r1 != 0) goto L46
                        com.github.catvod.spider.merge.H.j r1 = r0.a
                        boolean r1 = r1.h()
                        com.github.catvod.spider.merge.H.j r2 = r0.a
                        java.lang.String[] r3 = com.github.catvod.spider.merge.I.f.d
                        boolean r2 = r2.l(r3)
                        if (r2 == 0) goto L3e
                    L37:
                        com.github.catvod.spider.merge.H.j r1 = r0.a
                        char r1 = r1.c()
                        goto L42
                    L3e:
                        if (r1 == 0) goto L1c
                        r1 = 32
                    L42:
                        r0.a(r1)
                        goto L1f
                    L46:
                        java.util.List<com.github.catvod.spider.merge.I.d> r1 = r0.c
                        int r1 = r1.size()
                        r2 = 1
                        if (r1 != r2) goto L59
                        java.util.List<com.github.catvod.spider.merge.I.d> r0 = r0.c
                        r1 = 0
                        java.lang.Object r0 = r0.get(r1)
                        com.github.catvod.spider.merge.I.d r0 = (com.github.catvod.spider.merge.I.d) r0
                        return r0
                    L59:
                        com.github.catvod.spider.merge.I.b$a r1 = new com.github.catvod.spider.merge.I.b$a
                        java.util.List<com.github.catvod.spider.merge.I.d> r0 = r0.c
                        r1.<init>(r0)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.I.f.i():com.github.catvod.spider.merge.I.d");
                }

                public final String toString() {
                    return this.b;
                }
            }
