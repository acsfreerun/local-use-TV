package com.github.catvod.spider.merge.H;

/* JADX INFO: loaded from: classes.dex */
abstract enum c extends java.lang.Enum<com.github.catvod.spider.merge.H.c> {
    public static final com.github.catvod.spider.merge.H.c.k a = null;
    public static final com.github.catvod.spider.merge.H.c.q b = null;
    public static final com.github.catvod.spider.merge.H.c.r c = null;
    public static final com.github.catvod.spider.merge.H.c.s d = null;
    public static final com.github.catvod.spider.merge.H.c.t e = null;
    public static final com.github.catvod.spider.merge.H.c.u f = null;
    public static final com.github.catvod.spider.merge.H.c.v g = null;
    public static final com.github.catvod.spider.merge.H.c.w h = null;
    public static final com.github.catvod.spider.merge.H.c.x i = null;
    public static final com.github.catvod.spider.merge.H.c.a j = null;
    public static final com.github.catvod.spider.merge.H.c.b k = null;
    public static final com.github.catvod.spider.merge.H.c.C0002c l = null;
    public static final com.github.catvod.spider.merge.H.c.d m = null;
    public static final com.github.catvod.spider.merge.H.c.e n = null;
    public static final com.github.catvod.spider.merge.H.c.f o = null;
    public static final com.github.catvod.spider.merge.H.c.g p = null;
    public static final com.github.catvod.spider.merge.H.c.h q = null;
    public static final com.github.catvod.spider.merge.H.c.i r = null;
    public static final com.github.catvod.spider.merge.H.c.j s = null;
    public static final com.github.catvod.spider.merge.H.c.l t = null;
    public static final com.github.catvod.spider.merge.H.c.m u = null;
    public static final com.github.catvod.spider.merge.H.c.n v = null;
    public static final com.github.catvod.spider.merge.H.c.o w = null;
    public static final com.github.catvod.spider.merge.H.c.p x = null;
    private static final java.lang.String y = null;
    private static final /* synthetic */ com.github.catvod.spider.merge.H.c[] z = null;

    final enum a extends com.github.catvod.spider.merge.H.c {
        a() {
                r3 = this;
                java.lang.String r0 = "InTableText"
                r1 = 9
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r8, com.github.catvod.spider.merge.H.b r9) {
                r7 = this;
                com.github.catvod.spider.merge.H.c$v r0 = com.github.catvod.spider.merge.H.c.g
                int r1 = r8.a
                r2 = 5
                r3 = 1
                r4 = 0
                if (r1 != r2) goto L2b
                com.github.catvod.spider.merge.H.i$b r8 = (com.github.catvod.spider.merge.H.i.b) r8
                java.lang.String r0 = r8.l()
                java.lang.String r1 = com.github.catvod.spider.merge.H.c.c()
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L1d
                r9.r(r7)
                return r4
            L1d:
                java.util.List r9 = r9.A()
                java.lang.String r8 = r8.l()
                java.util.ArrayList r9 = (java.util.ArrayList) r9
                r9.add(r8)
                return r3
            L2b:
                java.util.List r1 = r9.A()
                java.util.ArrayList r1 = (java.util.ArrayList) r1
                int r1 = r1.size()
                if (r1 <= 0) goto L93
                java.util.List r1 = r9.A()
                java.util.ArrayList r1 = (java.util.ArrayList) r1
                java.util.Iterator r1 = r1.iterator()
            L41:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L90
                java.lang.Object r2 = r1.next()
                java.lang.String r2 = (java.lang.String) r2
                boolean r5 = com.github.catvod.spider.merge.F.b.d(r2)
                if (r5 != 0) goto L84
                r9.r(r7)
                com.github.catvod.spider.merge.G.i r5 = r9.a()
                java.lang.String r5 = r5.h0()
                java.lang.String[] r6 = com.github.catvod.spider.merge.H.c.y.A
                boolean r5 = com.github.catvod.spider.merge.F.b.c(r5, r6)
                if (r5 == 0) goto L78
                r9.o0(r3)
                com.github.catvod.spider.merge.H.i$b r5 = new com.github.catvod.spider.merge.H.i$b
                r5.<init>()
                r5.k(r2)
                r9.d0(r5, r0)
                r9.o0(r4)
                goto L41
            L78:
                com.github.catvod.spider.merge.H.i$b r5 = new com.github.catvod.spider.merge.H.i$b
                r5.<init>()
                r5.k(r2)
                r9.d0(r5, r0)
                goto L41
            L84:
                com.github.catvod.spider.merge.H.i$b r5 = new com.github.catvod.spider.merge.H.i$b
                r5.<init>()
                r5.k(r2)
                r9.I(r5)
                goto L41
            L90:
                r9.U()
            L93:
                com.github.catvod.spider.merge.H.c r0 = r9.Y()
                r9.s0(r0)
                boolean r8 = r9.e(r8)
                return r8
        }
    }

    final enum b extends com.github.catvod.spider.merge.H.c {
        b() {
                r3 = this;
                java.lang.String r0 = "InCaption"
                r1 = 10
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r5, com.github.catvod.spider.merge.H.b r6) {
                r4 = this;
                boolean r0 = r5.f()
                r1 = 0
                java.lang.String r2 = "caption"
                if (r0 == 0) goto L38
                r0 = r5
                com.github.catvod.spider.merge.H.i$f r0 = (com.github.catvod.spider.merge.H.i.f) r0
                java.lang.String r3 = r0.e
                boolean r3 = r3.equals(r2)
                if (r3 == 0) goto L38
                java.lang.String r5 = r0.e
                boolean r5 = r6.G(r5)
                if (r5 != 0) goto L20
                r6.r(r4)
                return r1
            L20:
                r6.v(r1)
                boolean r5 = r6.b(r2)
                if (r5 != 0) goto L2c
                r6.r(r4)
            L2c:
                r6.a0(r2)
                r6.l()
                com.github.catvod.spider.merge.H.c$x r5 = com.github.catvod.spider.merge.H.c.i
                r6.s0(r5)
                goto L6c
            L38:
                boolean r0 = r5.g()
                if (r0 == 0) goto L4b
                r0 = r5
                com.github.catvod.spider.merge.H.i$g r0 = (com.github.catvod.spider.merge.H.i.g) r0
                java.lang.String r0 = r0.e
                java.lang.String[] r3 = com.github.catvod.spider.merge.H.c.y.y
                boolean r0 = com.github.catvod.spider.merge.F.b.c(r0, r3)
                if (r0 != 0) goto L5e
            L4b:
                boolean r0 = r5.f()
                if (r0 == 0) goto L6e
                r0 = r5
                com.github.catvod.spider.merge.H.i$f r0 = (com.github.catvod.spider.merge.H.i.f) r0
                java.lang.String r0 = r0.e
                java.lang.String r3 = "table"
                boolean r0 = r0.equals(r3)
                if (r0 == 0) goto L6e
            L5e:
                r6.r(r4)
                boolean r0 = r6.f(r2)
                if (r0 == 0) goto L6c
                boolean r5 = r6.e(r5)
                return r5
            L6c:
                r5 = 1
                return r5
            L6e:
                boolean r0 = r5.f()
                if (r0 == 0) goto L85
                r0 = r5
                com.github.catvod.spider.merge.H.i$f r0 = (com.github.catvod.spider.merge.H.i.f) r0
                java.lang.String r0 = r0.e
                java.lang.String[] r2 = com.github.catvod.spider.merge.H.c.y.J
                boolean r0 = com.github.catvod.spider.merge.F.b.c(r0, r2)
                if (r0 == 0) goto L85
                r6.r(r4)
                return r1
            L85:
                com.github.catvod.spider.merge.H.c$v r0 = com.github.catvod.spider.merge.H.c.g
                boolean r5 = r6.d0(r5, r0)
                return r5
        }
    }

    /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.c$c, reason: collision with other inner class name */
    final enum C0002c extends com.github.catvod.spider.merge.H.c {
        C0002c() {
                r3 = this;
                java.lang.String r0 = "InColumnGroup"
                r1 = 11
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        private boolean e(com.github.catvod.spider.merge.H.i r2, com.github.catvod.spider.merge.H.b r3) {
                r1 = this;
                java.lang.String r0 = "colgroup"
                boolean r0 = r3.b(r0)
                if (r0 != 0) goto Ld
                r3.r(r1)
                r2 = 0
                return r2
            Ld:
                r3.Z()
                com.github.catvod.spider.merge.H.c$x r0 = com.github.catvod.spider.merge.H.c.i
                r3.s0(r0)
                r3.e(r2)
                r2 = 1
                return r2
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r12, com.github.catvod.spider.merge.H.b r13) {
                r11 = this;
                com.github.catvod.spider.merge.H.c$s r0 = com.github.catvod.spider.merge.H.c.d
                boolean r1 = com.github.catvod.spider.merge.H.c.a(r12)
                r2 = 1
                if (r1 == 0) goto Lf
                com.github.catvod.spider.merge.H.i$b r12 = (com.github.catvod.spider.merge.H.i.b) r12
                r13.I(r12)
                return r2
            Lf:
                int r1 = r12.a
                int r1 = com.github.catvod.spider.merge.t.g.a(r1)
                if (r1 == 0) goto Lbf
                java.lang.String r3 = "html"
                r4 = 0
                java.lang.String r5 = "template"
                r6 = 2
                if (r1 == r2) goto L71
                if (r1 == r6) goto L3f
                r0 = 3
                if (r1 == r0) goto L38
                r0 = 5
                if (r1 == r0) goto L2c
                boolean r12 = r11.e(r12, r13)
                return r12
            L2c:
                boolean r0 = r13.b(r3)
                if (r0 == 0) goto L33
                return r2
            L33:
                boolean r12 = r11.e(r12, r13)
                return r12
            L38:
                com.github.catvod.spider.merge.H.i$c r12 = (com.github.catvod.spider.merge.H.i.c) r12
                r13.J(r12)
                goto Lc2
            L3f:
                r1 = r12
                com.github.catvod.spider.merge.H.i$f r1 = (com.github.catvod.spider.merge.H.i.f) r1
                java.lang.String r1 = r1.e
                r1.getClass()
                boolean r3 = r1.equals(r5)
                if (r3 != 0) goto L6d
                java.lang.String r0 = "colgroup"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L5a
                boolean r12 = r11.e(r12, r13)
                return r12
            L5a:
                boolean r12 = r13.b(r1)
                if (r12 != 0) goto L64
                r13.r(r11)
                return r4
            L64:
                r13.Z()
                com.github.catvod.spider.merge.H.c$x r12 = com.github.catvod.spider.merge.H.c.i
                r13.s0(r12)
                goto Lc2
            L6d:
                r13.d0(r12, r0)
                goto Lc2
            L71:
                r1 = r12
                com.github.catvod.spider.merge.H.i$g r1 = (com.github.catvod.spider.merge.H.i.g) r1
                java.lang.String r7 = r1.e
                r7.getClass()
                int r8 = r7.hashCode()
                r9 = -1321546630(0xffffffffb13acc7a, float:-2.7182794E-9)
                if (r8 == r9) goto La2
                r4 = 98688(0x18180, float:1.38291E-40)
                if (r8 == r4) goto L97
                r4 = 3213227(0x3107ab, float:4.50269E-39)
                if (r8 == r4) goto L8e
            L8c:
                r4 = -1
                goto La9
            L8e:
                boolean r3 = r7.equals(r3)
                if (r3 != 0) goto L95
                goto L8c
            L95:
                r4 = 2
                goto La9
            L97:
                java.lang.String r3 = "col"
                boolean r3 = r7.equals(r3)
                if (r3 != 0) goto La0
                goto L8c
            La0:
                r4 = 1
                goto La9
            La2:
                boolean r3 = r7.equals(r5)
                if (r3 != 0) goto La9
                goto L8c
            La9:
                if (r4 == 0) goto L6d
                if (r4 == r2) goto Lbb
                if (r4 == r6) goto Lb4
                boolean r12 = r11.e(r12, r13)
                return r12
            Lb4:
                com.github.catvod.spider.merge.H.c$v r0 = com.github.catvod.spider.merge.H.c.g
                boolean r12 = r13.d0(r12, r0)
                return r12
            Lbb:
                r13.K(r1)
                goto Lc2
            Lbf:
                r13.r(r11)
            Lc2:
                return r2
        }
    }

    final enum d extends com.github.catvod.spider.merge.H.c {
        d() {
                r3 = this;
                java.lang.String r0 = "InTableBody"
                r1 = 12
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        private boolean e(com.github.catvod.spider.merge.H.i r3, com.github.catvod.spider.merge.H.b r4) {
                r2 = this;
                java.lang.String r0 = "tbody"
                boolean r0 = r4.G(r0)
                if (r0 != 0) goto L1e
                java.lang.String r0 = "thead"
                boolean r0 = r4.G(r0)
                if (r0 != 0) goto L1e
                r0 = 0
                java.lang.String r1 = "tfoot"
                boolean r0 = r4.C(r1, r0)
                if (r0 != 0) goto L1e
                r4.r(r2)
                r3 = 0
                return r3
            L1e:
                r4.n()
                com.github.catvod.spider.merge.G.i r0 = r4.a()
                java.lang.String r0 = r0.h0()
                r4.f(r0)
                boolean r3 = r4.e(r3)
                return r3
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r7, com.github.catvod.spider.merge.H.b r8) {
                r6 = this;
                com.github.catvod.spider.merge.H.c$x r0 = com.github.catvod.spider.merge.H.c.i
                int r1 = r7.a
                int r1 = com.github.catvod.spider.merge.t.g.a(r1)
                r2 = 1
                if (r1 == r2) goto L53
                r3 = 2
                if (r1 == r3) goto L13
                boolean r7 = r8.d0(r7, r0)
                return r7
            L13:
                r1 = r7
                com.github.catvod.spider.merge.H.i$f r1 = (com.github.catvod.spider.merge.H.i.f) r1
                java.lang.String r1 = r1.e
                java.lang.String[] r3 = com.github.catvod.spider.merge.H.c.y.H
                boolean r3 = com.github.catvod.spider.merge.F.b.c(r1, r3)
                r4 = 0
                if (r3 == 0) goto L35
                boolean r7 = r8.G(r1)
                if (r7 != 0) goto L2b
                r8.r(r6)
                return r4
            L2b:
                r8.n()
                r8.Z()
                r8.s0(r0)
                goto L6b
            L35:
                java.lang.String r2 = "table"
                boolean r2 = r1.equals(r2)
                if (r2 == 0) goto L42
                boolean r7 = r6.e(r7, r8)
                return r7
            L42:
                java.lang.String[] r2 = com.github.catvod.spider.merge.H.c.y.C
                boolean r1 = com.github.catvod.spider.merge.F.b.c(r1, r2)
                if (r1 == 0) goto L4e
                r8.r(r6)
                return r4
            L4e:
                boolean r7 = r8.d0(r7, r0)
                return r7
            L53:
                r1 = r7
                com.github.catvod.spider.merge.H.i$g r1 = (com.github.catvod.spider.merge.H.i.g) r1
                java.lang.String r3 = r1.e
                java.lang.String r4 = "tr"
                boolean r5 = r3.equals(r4)
                if (r5 == 0) goto L6c
                r8.n()
                r8.H(r1)
                com.github.catvod.spider.merge.H.c$e r7 = com.github.catvod.spider.merge.H.c.n
                r8.s0(r7)
            L6b:
                return r2
            L6c:
                java.lang.String[] r2 = com.github.catvod.spider.merge.H.c.y.v
                boolean r2 = com.github.catvod.spider.merge.F.b.c(r3, r2)
                if (r2 == 0) goto L7f
                r8.r(r6)
                r8.h(r4)
                boolean r7 = r8.e(r1)
                return r7
            L7f:
                java.lang.String[] r1 = com.github.catvod.spider.merge.H.c.y.B
                boolean r1 = com.github.catvod.spider.merge.F.b.c(r3, r1)
                if (r1 == 0) goto L8c
                boolean r7 = r6.e(r7, r8)
                return r7
            L8c:
                boolean r7 = r8.d0(r7, r0)
                return r7
        }
    }

    final enum e extends com.github.catvod.spider.merge.H.c {
        e() {
                r3 = this;
                java.lang.String r0 = "InRow"
                r1 = 13
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r7, com.github.catvod.spider.merge.H.b r8) {
                r6 = this;
                com.github.catvod.spider.merge.H.c$d r0 = com.github.catvod.spider.merge.H.c.m
                com.github.catvod.spider.merge.H.c$x r1 = com.github.catvod.spider.merge.H.c.i
                boolean r2 = r7.g()
                java.lang.String r3 = "tr"
                r4 = 0
                if (r2 == 0) goto L41
                r0 = r7
                com.github.catvod.spider.merge.H.i$g r0 = (com.github.catvod.spider.merge.H.i.g) r0
                java.lang.String r2 = r0.e
                java.lang.String[] r5 = com.github.catvod.spider.merge.H.c.y.v
                boolean r5 = com.github.catvod.spider.merge.F.b.c(r2, r5)
                if (r5 == 0) goto L29
                r8.p()
                r8.H(r0)
                com.github.catvod.spider.merge.H.c$f r7 = com.github.catvod.spider.merge.H.c.o
                r8.s0(r7)
                r8.N()
                goto L8d
            L29:
                java.lang.String[] r0 = com.github.catvod.spider.merge.H.c.y.D
                boolean r0 = com.github.catvod.spider.merge.F.b.c(r2, r0)
                if (r0 == 0) goto L3c
                boolean r0 = r8.f(r3)
                if (r0 == 0) goto L3b
                boolean r4 = r8.e(r7)
            L3b:
                return r4
            L3c:
                boolean r7 = r8.d0(r7, r1)
                return r7
            L41:
                boolean r2 = r7.f()
                if (r2 == 0) goto La4
                r2 = r7
                com.github.catvod.spider.merge.H.i$f r2 = (com.github.catvod.spider.merge.H.i.f) r2
                java.lang.String r2 = r2.e
                boolean r5 = r2.equals(r3)
                if (r5 == 0) goto L5c
                boolean r7 = r8.G(r2)
                if (r7 != 0) goto L84
                r8.r(r6)
                return r4
            L5c:
                java.lang.String r5 = "table"
                boolean r5 = r2.equals(r5)
                if (r5 == 0) goto L6f
                boolean r0 = r8.f(r3)
                if (r0 == 0) goto L6e
                boolean r4 = r8.e(r7)
            L6e:
                return r4
            L6f:
                java.lang.String[] r5 = com.github.catvod.spider.merge.H.c.y.s
                boolean r5 = com.github.catvod.spider.merge.F.b.c(r2, r5)
                if (r5 == 0) goto L93
                boolean r7 = r8.G(r2)
                if (r7 == 0) goto L8f
                boolean r7 = r8.G(r3)
                if (r7 != 0) goto L84
                goto L8f
            L84:
                r8.p()
                r8.Z()
                r8.s0(r0)
            L8d:
                r7 = 1
                return r7
            L8f:
                r8.r(r6)
                return r4
            L93:
                java.lang.String[] r0 = com.github.catvod.spider.merge.H.c.y.E
                boolean r0 = com.github.catvod.spider.merge.F.b.c(r2, r0)
                if (r0 == 0) goto L9f
                r8.r(r6)
                return r4
            L9f:
                boolean r7 = r8.d0(r7, r1)
                return r7
            La4:
                boolean r7 = r8.d0(r7, r1)
                return r7
        }
    }

    final enum f extends com.github.catvod.spider.merge.H.c {
        f() {
                r3 = this;
                java.lang.String r0 = "InCell"
                r1 = 14
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r8, com.github.catvod.spider.merge.H.b r9) {
                r7 = this;
                com.github.catvod.spider.merge.H.c$e r0 = com.github.catvod.spider.merge.H.c.n
                com.github.catvod.spider.merge.H.c$v r1 = com.github.catvod.spider.merge.H.c.g
                boolean r2 = r8.f()
                java.lang.String r3 = "th"
                java.lang.String r4 = "td"
                r5 = 0
                if (r2 == 0) goto L72
                r2 = r8
                com.github.catvod.spider.merge.H.i$f r2 = (com.github.catvod.spider.merge.H.i.f) r2
                java.lang.String r2 = r2.e
                java.lang.String[] r6 = com.github.catvod.spider.merge.H.c.y.v
                boolean r6 = com.github.catvod.spider.merge.F.b.c(r2, r6)
                if (r6 == 0) goto L40
                boolean r8 = r9.G(r2)
                if (r8 != 0) goto L29
                r9.r(r7)
                r9.s0(r0)
                return r5
            L29:
                r9.v(r5)
                boolean r8 = r9.b(r2)
                if (r8 != 0) goto L35
                r9.r(r7)
            L35:
                r9.a0(r2)
                r9.l()
                r9.s0(r0)
                r8 = 1
                return r8
            L40:
                java.lang.String[] r0 = com.github.catvod.spider.merge.H.c.y.w
                boolean r0 = com.github.catvod.spider.merge.F.b.c(r2, r0)
                if (r0 == 0) goto L4c
                r9.r(r7)
                return r5
            L4c:
                java.lang.String[] r0 = com.github.catvod.spider.merge.H.c.y.x
                boolean r0 = com.github.catvod.spider.merge.F.b.c(r2, r0)
                if (r0 == 0) goto L6d
                boolean r0 = r9.G(r2)
                if (r0 != 0) goto L5e
                r9.r(r7)
                return r5
            L5e:
                boolean r0 = r9.G(r4)
                if (r0 == 0) goto L65
                r3 = r4
            L65:
                r9.f(r3)
                boolean r8 = r9.e(r8)
                return r8
            L6d:
                boolean r8 = r9.d0(r8, r1)
                return r8
            L72:
                boolean r0 = r8.g()
                if (r0 == 0) goto La4
                r0 = r8
                com.github.catvod.spider.merge.H.i$g r0 = (com.github.catvod.spider.merge.H.i.g) r0
                java.lang.String r0 = r0.e
                java.lang.String[] r2 = com.github.catvod.spider.merge.H.c.y.y
                boolean r0 = com.github.catvod.spider.merge.F.b.c(r0, r2)
                if (r0 == 0) goto La4
                boolean r0 = r9.G(r4)
                if (r0 != 0) goto L95
                boolean r0 = r9.G(r3)
                if (r0 != 0) goto L95
                r9.r(r7)
                return r5
            L95:
                boolean r0 = r9.G(r4)
                if (r0 == 0) goto L9c
                r3 = r4
            L9c:
                r9.f(r3)
                boolean r8 = r9.e(r8)
                return r8
            La4:
                boolean r8 = r9.d0(r8, r1)
                return r8
        }
    }

    final enum g extends com.github.catvod.spider.merge.H.c {
        g() {
                r3 = this;
                java.lang.String r0 = "InSelect"
                r1 = 15
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r13, com.github.catvod.spider.merge.H.b r14) {
                r12 = this;
                com.github.catvod.spider.merge.H.c$s r0 = com.github.catvod.spider.merge.H.c.d
                int r1 = r13.a
                int r1 = com.github.catvod.spider.merge.t.g.a(r1)
                r2 = 0
                if (r1 == 0) goto L15f
                java.lang.String r3 = "template"
                java.lang.String r4 = "html"
                java.lang.String r5 = "select"
                java.lang.String r6 = "optgroup"
                java.lang.String r7 = "option"
                r8 = 1
                if (r1 == r8) goto Le0
                r9 = 3
                r10 = 2
                if (r1 == r10) goto L50
                if (r1 == r9) goto L49
                r0 = 4
                if (r1 == r0) goto L30
                r13 = 5
                if (r1 == r13) goto L28
                r14.r(r12)
                return r2
            L28:
                boolean r13 = r14.b(r4)
                if (r13 != 0) goto L11e
                goto Ld7
            L30:
                com.github.catvod.spider.merge.H.i$b r13 = (com.github.catvod.spider.merge.H.i.b) r13
                java.lang.String r0 = r13.l()
                java.lang.String r1 = com.github.catvod.spider.merge.H.c.c()
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L44
                r14.r(r12)
                return r2
            L44:
                r14.I(r13)
                goto L11e
            L49:
                com.github.catvod.spider.merge.H.i$c r13 = (com.github.catvod.spider.merge.H.i.c) r13
                r14.J(r13)
                goto L11e
            L50:
                r1 = r13
                com.github.catvod.spider.merge.H.i$f r1 = (com.github.catvod.spider.merge.H.i.f) r1
                java.lang.String r1 = r1.e
                r1.getClass()
                int r4 = r1.hashCode()
                r11 = -1
                switch(r4) {
                    case -1321546630: goto L7c;
                    case -1010136971: goto L73;
                    case -906021636: goto L6a;
                    case -80773204: goto L61;
                    default: goto L60;
                }
            L60:
                goto L84
            L61:
                boolean r3 = r1.equals(r6)
                if (r3 != 0) goto L68
                goto L84
            L68:
                r11 = 3
                goto L84
            L6a:
                boolean r3 = r1.equals(r5)
                if (r3 != 0) goto L71
                goto L84
            L71:
                r11 = 2
                goto L84
            L73:
                boolean r3 = r1.equals(r7)
                if (r3 != 0) goto L7a
                goto L84
            L7a:
                r11 = 1
                goto L84
            L7c:
                boolean r3 = r1.equals(r3)
                if (r3 != 0) goto L83
                goto L84
            L83:
                r11 = 0
            L84:
                if (r11 == 0) goto Ldb
                if (r11 == r8) goto Lcd
                if (r11 == r10) goto Lbc
                if (r11 == r9) goto L90
                r14.r(r12)
                return r2
            L90:
                boolean r13 = r14.b(r7)
                if (r13 == 0) goto Lb5
                com.github.catvod.spider.merge.G.i r13 = r14.a()
                com.github.catvod.spider.merge.G.i r13 = r14.j(r13)
                if (r13 == 0) goto Lb5
                com.github.catvod.spider.merge.G.i r13 = r14.a()
                com.github.catvod.spider.merge.G.i r13 = r14.j(r13)
                java.lang.String r13 = r13.h0()
                boolean r13 = r13.equals(r6)
                if (r13 == 0) goto Lb5
                r14.f(r7)
            Lb5:
                boolean r13 = r14.b(r6)
                if (r13 == 0) goto Ld7
                goto Ld3
            Lbc:
                boolean r13 = r14.E(r1)
                if (r13 != 0) goto Lc6
                r14.r(r12)
                return r2
            Lc6:
                r14.a0(r1)
                r14.m0()
                goto L11e
            Lcd:
                boolean r13 = r14.b(r7)
                if (r13 == 0) goto Ld7
            Ld3:
                r14.Z()
                goto L11e
            Ld7:
                r14.r(r12)
                goto L11e
            Ldb:
                boolean r13 = r14.d0(r13, r0)
                return r13
            Le0:
                r1 = r13
                com.github.catvod.spider.merge.H.i$g r1 = (com.github.catvod.spider.merge.H.i.g) r1
                java.lang.String r9 = r1.e
                boolean r4 = r9.equals(r4)
                if (r4 == 0) goto Lf2
                com.github.catvod.spider.merge.H.c$v r13 = com.github.catvod.spider.merge.H.c.g
                boolean r13 = r14.d0(r1, r13)
                return r13
            Lf2:
                boolean r4 = r9.equals(r7)
                if (r4 == 0) goto L105
                boolean r13 = r14.b(r7)
                if (r13 == 0) goto L101
                r14.f(r7)
            L101:
                r14.H(r1)
                goto L11e
            L105:
                boolean r4 = r9.equals(r6)
                if (r4 == 0) goto L11f
                boolean r13 = r14.b(r7)
                if (r13 == 0) goto L114
                r14.f(r7)
            L114:
                boolean r13 = r14.b(r6)
                if (r13 == 0) goto L101
                r14.f(r6)
                goto L101
            L11e:
                return r8
            L11f:
                boolean r4 = r9.equals(r5)
                if (r4 == 0) goto L12d
                r14.r(r12)
                boolean r13 = r14.f(r5)
                return r13
            L12d:
                java.lang.String[] r4 = com.github.catvod.spider.merge.H.c.y.F
                boolean r4 = com.github.catvod.spider.merge.F.b.c(r9, r4)
                if (r4 == 0) goto L147
                r14.r(r12)
                boolean r13 = r14.E(r5)
                if (r13 != 0) goto L13f
                return r2
            L13f:
                r14.f(r5)
                boolean r13 = r14.e(r1)
                return r13
            L147:
                java.lang.String r1 = "script"
                boolean r1 = r9.equals(r1)
                if (r1 != 0) goto L15a
                boolean r1 = r9.equals(r3)
                if (r1 == 0) goto L156
                goto L15a
            L156:
                r14.r(r12)
                return r2
            L15a:
                boolean r13 = r14.d0(r13, r0)
                return r13
            L15f:
                r14.r(r12)
                return r2
        }
    }

    final enum h extends com.github.catvod.spider.merge.H.c {
        h() {
                r3 = this;
                java.lang.String r0 = "InSelectInTable"
                r1 = 16
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r5, com.github.catvod.spider.merge.H.b r6) {
                r4 = this;
                boolean r0 = r5.g()
                java.lang.String r1 = "select"
                if (r0 == 0) goto L23
                r0 = r5
                com.github.catvod.spider.merge.H.i$g r0 = (com.github.catvod.spider.merge.H.i.g) r0
                java.lang.String r0 = r0.e
                java.lang.String[] r2 = com.github.catvod.spider.merge.H.c.y.G
                boolean r0 = com.github.catvod.spider.merge.F.b.c(r0, r2)
                if (r0 == 0) goto L23
                r6.r(r4)
                r6.a0(r1)
                r6.m0()
                boolean r5 = r6.e(r5)
                return r5
            L23:
                boolean r0 = r5.f()
                if (r0 == 0) goto L4e
                r0 = r5
                com.github.catvod.spider.merge.H.i$f r0 = (com.github.catvod.spider.merge.H.i.f) r0
                java.lang.String r2 = r0.e
                java.lang.String[] r3 = com.github.catvod.spider.merge.H.c.y.G
                boolean r2 = com.github.catvod.spider.merge.F.b.c(r2, r3)
                if (r2 == 0) goto L4e
                r6.r(r4)
                java.lang.String r0 = r0.e
                boolean r0 = r6.G(r0)
                if (r0 == 0) goto L4c
                r6.a0(r1)
                r6.m0()
                boolean r5 = r6.e(r5)
                return r5
            L4c:
                r5 = 0
                return r5
            L4e:
                com.github.catvod.spider.merge.H.c$g r0 = com.github.catvod.spider.merge.H.c.p
                boolean r5 = r6.d0(r5, r0)
                return r5
        }
    }

    final enum i extends com.github.catvod.spider.merge.H.c {
        i() {
                r3 = this;
                java.lang.String r0 = "InTemplate"
                r1 = 17
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r7, com.github.catvod.spider.merge.H.b r8) {
                r6 = this;
                com.github.catvod.spider.merge.H.c$s r0 = com.github.catvod.spider.merge.H.c.d
                com.github.catvod.spider.merge.H.c$v r1 = com.github.catvod.spider.merge.H.c.g
                int r2 = r7.a
                int r2 = com.github.catvod.spider.merge.t.g.a(r2)
                r3 = 1
                if (r2 == 0) goto Le5
                if (r2 == r3) goto L5c
                r4 = 2
                java.lang.String r5 = "template"
                if (r2 == r4) goto L4b
                r0 = 3
                if (r2 == r0) goto Le5
                r0 = 4
                if (r2 == r0) goto Le5
                r0 = 5
                if (r2 == r0) goto L1f
                goto Le8
            L1f:
                boolean r0 = r8.W(r5)
                if (r0 != 0) goto L26
                return r3
            L26:
                r8.r(r6)
                r8.a0(r5)
                r8.l()
                r8.b0()
                r8.m0()
                com.github.catvod.spider.merge.H.c r0 = r8.q0()
                com.github.catvod.spider.merge.H.c$i r1 = com.github.catvod.spider.merge.H.c.r
                if (r0 == r1) goto L4a
                int r0 = r8.r0()
                r1 = 12
                if (r0 >= r1) goto L4a
                boolean r7 = r8.e(r7)
                return r7
            L4a:
                return r3
            L4b:
                r1 = r7
                com.github.catvod.spider.merge.H.i$f r1 = (com.github.catvod.spider.merge.H.i.f) r1
                java.lang.String r1 = r1.e
                boolean r1 = r1.equals(r5)
                if (r1 == 0) goto L57
                goto L69
            L57:
                r8.r(r6)
                r7 = 0
                return r7
            L5c:
                r2 = r7
                com.github.catvod.spider.merge.H.i$g r2 = (com.github.catvod.spider.merge.H.i.g) r2
                java.lang.String r2 = r2.e
                java.lang.String[] r4 = com.github.catvod.spider.merge.H.c.y.K
                boolean r4 = com.github.catvod.spider.merge.F.b.c(r2, r4)
                if (r4 == 0) goto L6e
            L69:
                r8.d0(r7, r0)
                goto Le8
            L6e:
                java.lang.String[] r0 = com.github.catvod.spider.merge.H.c.y.L
                boolean r0 = com.github.catvod.spider.merge.F.b.c(r2, r0)
                if (r0 == 0) goto L86
                r8.b0()
                com.github.catvod.spider.merge.H.c$x r0 = com.github.catvod.spider.merge.H.c.i
                r8.f0(r0)
                r8.s0(r0)
                boolean r7 = r8.e(r7)
                return r7
            L86:
                java.lang.String r0 = "col"
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L9e
                r8.b0()
                com.github.catvod.spider.merge.H.c$c r0 = com.github.catvod.spider.merge.H.c.l
                r8.f0(r0)
                r8.s0(r0)
                boolean r7 = r8.e(r7)
                return r7
            L9e:
                java.lang.String r0 = "tr"
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto Lb6
                r8.b0()
                com.github.catvod.spider.merge.H.c$d r0 = com.github.catvod.spider.merge.H.c.m
                r8.f0(r0)
                r8.s0(r0)
                boolean r7 = r8.e(r7)
                return r7
            Lb6:
                java.lang.String r0 = "td"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto Ld5
                java.lang.String r0 = "th"
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto Lc7
                goto Ld5
            Lc7:
                r8.b0()
                r8.f0(r1)
                r8.s0(r1)
                boolean r7 = r8.e(r7)
                return r7
            Ld5:
                r8.b0()
                com.github.catvod.spider.merge.H.c$e r0 = com.github.catvod.spider.merge.H.c.n
                r8.f0(r0)
                r8.s0(r0)
                boolean r7 = r8.e(r7)
                return r7
            Le5:
                r8.d0(r7, r1)
            Le8:
                return r3
        }
    }

    final enum j extends com.github.catvod.spider.merge.H.c {
        j() {
                r3 = this;
                java.lang.String r0 = "AfterBody"
                r1 = 18
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r3, com.github.catvod.spider.merge.H.b r4) {
                r2 = this;
                boolean r0 = com.github.catvod.spider.merge.H.c.a(r3)
                if (r0 == 0) goto Lc
                com.github.catvod.spider.merge.H.i$b r3 = (com.github.catvod.spider.merge.H.i.b) r3
                r4.I(r3)
                goto L66
            Lc:
                boolean r0 = r3.c()
                if (r0 == 0) goto L18
                com.github.catvod.spider.merge.H.i$c r3 = (com.github.catvod.spider.merge.H.i.c) r3
                r4.J(r3)
                goto L66
            L18:
                boolean r0 = r3.d()
                if (r0 == 0) goto L23
                r4.r(r2)
                r3 = 0
                return r3
            L23:
                boolean r0 = r3.g()
                java.lang.String r1 = "html"
                if (r0 == 0) goto L3d
                r0 = r3
                com.github.catvod.spider.merge.H.i$g r0 = (com.github.catvod.spider.merge.H.i.g) r0
                java.lang.String r0 = r0.e
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L3d
                com.github.catvod.spider.merge.H.c$v r0 = com.github.catvod.spider.merge.H.c.g
                boolean r3 = r4.d0(r3, r0)
                return r3
            L3d:
                boolean r0 = r3.f()
                if (r0 == 0) goto L60
                r0 = r3
                com.github.catvod.spider.merge.H.i$f r0 = (com.github.catvod.spider.merge.H.i.f) r0
                java.lang.String r0 = r0.e
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L60
                r4.getClass()
                boolean r3 = r4.W(r1)
                if (r3 == 0) goto L5a
                r4.a0(r1)
            L5a:
                com.github.catvod.spider.merge.H.c$n r3 = com.github.catvod.spider.merge.H.c.v
                r4.s0(r3)
                goto L66
            L60:
                boolean r0 = r3.e()
                if (r0 == 0) goto L68
            L66:
                r3 = 1
                return r3
            L68:
                r4.r(r2)
                r4.l0()
                boolean r3 = r4.e(r3)
                return r3
        }
    }

    final enum k extends com.github.catvod.spider.merge.H.c {
        k() {
                r3 = this;
                java.lang.String r0 = "Initial"
                r1 = 0
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r7, com.github.catvod.spider.merge.H.b r8) {
                r6 = this;
                com.github.catvod.spider.merge.H.c$q r0 = com.github.catvod.spider.merge.H.c.b
                boolean r1 = com.github.catvod.spider.merge.H.c.a(r7)
                r2 = 1
                if (r1 == 0) goto La
                return r2
            La:
                boolean r1 = r7.c()
                if (r1 == 0) goto L16
                com.github.catvod.spider.merge.H.i$c r7 = (com.github.catvod.spider.merge.H.i.c) r7
                r8.J(r7)
                goto L51
            L16:
                boolean r1 = r7.d()
                if (r1 == 0) goto L52
                com.github.catvod.spider.merge.H.i$d r7 = (com.github.catvod.spider.merge.H.i.d) r7
                com.github.catvod.spider.merge.G.g r1 = new com.github.catvod.spider.merge.G.g
                com.github.catvod.spider.merge.H.f r3 = r8.h
                java.lang.StringBuilder r4 = r7.d
                java.lang.String r4 = r4.toString()
                java.lang.String r3 = r3.d(r4)
                java.lang.StringBuilder r4 = r7.f
                java.lang.String r4 = r4.toString()
                java.lang.StringBuilder r5 = r7.g
                java.lang.String r5 = r5.toString()
                r1.<init>(r3, r4, r5)
                java.lang.String r3 = r7.e
                r1.L(r3)
                com.github.catvod.spider.merge.G.f r3 = r8.d
                r3.M(r1)
                boolean r7 = r7.h
                if (r7 == 0) goto L4e
                com.github.catvod.spider.merge.G.f r7 = r8.d
                r7.B0()
            L4e:
                r8.s0(r0)
            L51:
                return r2
            L52:
                r8.s0(r0)
                boolean r7 = r8.e(r7)
                return r7
        }
    }

    final enum l extends com.github.catvod.spider.merge.H.c {
        l() {
                r3 = this;
                java.lang.String r0 = "InFrameset"
                r1 = 19
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r8, com.github.catvod.spider.merge.H.b r9) {
                r7 = this;
                boolean r0 = com.github.catvod.spider.merge.H.c.a(r8)
                r1 = 1
                if (r0 == 0) goto Le
                com.github.catvod.spider.merge.H.i$b r8 = (com.github.catvod.spider.merge.H.i.b) r8
                r9.I(r8)
                goto Lb9
            Le:
                boolean r0 = r8.c()
                if (r0 == 0) goto L1b
                com.github.catvod.spider.merge.H.i$c r8 = (com.github.catvod.spider.merge.H.i.c) r8
                r9.J(r8)
                goto Lb9
            L1b:
                boolean r0 = r8.d()
                r2 = 0
                if (r0 == 0) goto L26
                r9.r(r7)
                return r2
            L26:
                boolean r0 = r8.g()
                java.lang.String r3 = "frameset"
                java.lang.String r4 = "html"
                if (r0 == 0) goto L80
                com.github.catvod.spider.merge.H.i$g r8 = (com.github.catvod.spider.merge.H.i.g) r8
                java.lang.String r0 = r8.e
                r0.getClass()
                r5 = -1
                int r6 = r0.hashCode()
                switch(r6) {
                    case -1644953643: goto L5f;
                    case 3213227: goto L56;
                    case 97692013: goto L4b;
                    case 1192721831: goto L40;
                    default: goto L3f;
                }
            L3f:
                goto L67
            L40:
                java.lang.String r3 = "noframes"
                boolean r0 = r0.equals(r3)
                if (r0 != 0) goto L49
                goto L67
            L49:
                r5 = 3
                goto L67
            L4b:
                java.lang.String r3 = "frame"
                boolean r0 = r0.equals(r3)
                if (r0 != 0) goto L54
                goto L67
            L54:
                r5 = 2
                goto L67
            L56:
                boolean r0 = r0.equals(r4)
                if (r0 != 0) goto L5d
                goto L67
            L5d:
                r5 = 1
                goto L67
            L5f:
                boolean r0 = r0.equals(r3)
                if (r0 != 0) goto L66
                goto L67
            L66:
                r5 = 0
            L67:
                switch(r5) {
                    case 0: goto L7c;
                    case 1: goto L75;
                    case 2: goto L71;
                    case 3: goto L6e;
                    default: goto L6a;
                }
            L6a:
                r9.r(r7)
                return r2
            L6e:
                com.github.catvod.spider.merge.H.c$s r0 = com.github.catvod.spider.merge.H.c.d
                goto L77
            L71:
                r9.K(r8)
                goto Lb9
            L75:
                com.github.catvod.spider.merge.H.c$v r0 = com.github.catvod.spider.merge.H.c.g
            L77:
                boolean r8 = r9.d0(r8, r0)
                return r8
            L7c:
                r9.H(r8)
                goto Lb9
            L80:
                boolean r0 = r8.f()
                if (r0 == 0) goto Laa
                r0 = r8
                com.github.catvod.spider.merge.H.i$f r0 = (com.github.catvod.spider.merge.H.i.f) r0
                java.lang.String r0 = r0.e
                boolean r0 = r0.equals(r3)
                if (r0 == 0) goto Laa
                boolean r8 = r9.b(r4)
                if (r8 == 0) goto L9b
                r9.r(r7)
                return r2
            L9b:
                r9.Z()
                boolean r8 = r9.b(r3)
                if (r8 != 0) goto Lb9
                com.github.catvod.spider.merge.H.c$m r8 = com.github.catvod.spider.merge.H.c.u
                r9.s0(r8)
                goto Lb9
            Laa:
                boolean r8 = r8.e()
                if (r8 == 0) goto Lba
                boolean r8 = r9.b(r4)
                if (r8 != 0) goto Lb9
                r9.r(r7)
            Lb9:
                return r1
            Lba:
                r9.r(r7)
                return r2
        }
    }

    final enum m extends com.github.catvod.spider.merge.H.c {
        m() {
                r3 = this;
                java.lang.String r0 = "AfterFrameset"
                r1 = 20
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r4, com.github.catvod.spider.merge.H.b r5) {
                r3 = this;
                boolean r0 = com.github.catvod.spider.merge.H.c.a(r4)
                if (r0 == 0) goto Lc
                com.github.catvod.spider.merge.H.i$b r4 = (com.github.catvod.spider.merge.H.i.b) r4
                r5.I(r4)
                goto L70
            Lc:
                boolean r0 = r4.c()
                if (r0 == 0) goto L18
                com.github.catvod.spider.merge.H.i$c r4 = (com.github.catvod.spider.merge.H.i.c) r4
                r5.J(r4)
                goto L70
            L18:
                boolean r0 = r4.d()
                r1 = 0
                if (r0 == 0) goto L23
                r5.r(r3)
                return r1
            L23:
                boolean r0 = r4.g()
                java.lang.String r2 = "html"
                if (r0 == 0) goto L39
                r0 = r4
                com.github.catvod.spider.merge.H.i$g r0 = (com.github.catvod.spider.merge.H.i.g) r0
                java.lang.String r0 = r0.e
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L39
                com.github.catvod.spider.merge.H.c$v r0 = com.github.catvod.spider.merge.H.c.g
                goto L65
            L39:
                boolean r0 = r4.f()
                if (r0 == 0) goto L50
                r0 = r4
                com.github.catvod.spider.merge.H.i$f r0 = (com.github.catvod.spider.merge.H.i.f) r0
                java.lang.String r0 = r0.e
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L50
                com.github.catvod.spider.merge.H.c$o r4 = com.github.catvod.spider.merge.H.c.w
                r5.s0(r4)
                goto L70
            L50:
                boolean r0 = r4.g()
                if (r0 == 0) goto L6a
                r0 = r4
                com.github.catvod.spider.merge.H.i$g r0 = (com.github.catvod.spider.merge.H.i.g) r0
                java.lang.String r0 = r0.e
                java.lang.String r2 = "noframes"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L6a
                com.github.catvod.spider.merge.H.c$s r0 = com.github.catvod.spider.merge.H.c.d
            L65:
                boolean r4 = r5.d0(r4, r0)
                return r4
            L6a:
                boolean r4 = r4.e()
                if (r4 == 0) goto L72
            L70:
                r4 = 1
                return r4
            L72:
                r5.r(r3)
                return r1
        }
    }

    final enum n extends com.github.catvod.spider.merge.H.c {
        n() {
                r3 = this;
                java.lang.String r0 = "AfterAfterBody"
                r1 = 21
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r3, com.github.catvod.spider.merge.H.b r4) {
                r2 = this;
                boolean r0 = r3.c()
                if (r0 == 0) goto Lc
                com.github.catvod.spider.merge.H.i$c r3 = (com.github.catvod.spider.merge.H.i.c) r3
                r4.J(r3)
                goto L38
            Lc:
                boolean r0 = r3.d()
                if (r0 != 0) goto L45
                boolean r0 = r3.g()
                if (r0 == 0) goto L26
                r0 = r3
                com.github.catvod.spider.merge.H.i$g r0 = (com.github.catvod.spider.merge.H.i.g) r0
                java.lang.String r0 = r0.e
                java.lang.String r1 = "html"
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L26
                goto L45
            L26:
                boolean r0 = com.github.catvod.spider.merge.H.c.a(r3)
                if (r0 == 0) goto L32
                com.github.catvod.spider.merge.H.i$b r3 = (com.github.catvod.spider.merge.H.i.b) r3
                r4.I(r3)
                goto L38
            L32:
                boolean r0 = r3.e()
                if (r0 == 0) goto L3a
            L38:
                r3 = 1
                return r3
            L3a:
                r4.r(r2)
                r4.l0()
                boolean r3 = r4.e(r3)
                return r3
            L45:
                com.github.catvod.spider.merge.H.c$v r0 = com.github.catvod.spider.merge.H.c.g
                boolean r3 = r4.d0(r3, r0)
                return r3
        }
    }

    final enum o extends com.github.catvod.spider.merge.H.c {
        o() {
                r3 = this;
                java.lang.String r0 = "AfterAfterFrameset"
                r1 = 22
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r3, com.github.catvod.spider.merge.H.b r4) {
                r2 = this;
                boolean r0 = r3.c()
                if (r0 == 0) goto Lc
                com.github.catvod.spider.merge.H.i$c r3 = (com.github.catvod.spider.merge.H.i.c) r3
                r4.J(r3)
                goto L32
            Lc:
                boolean r0 = r3.d()
                if (r0 != 0) goto L53
                boolean r0 = com.github.catvod.spider.merge.H.c.a(r3)
                if (r0 != 0) goto L53
                boolean r0 = r3.g()
                if (r0 == 0) goto L2c
                r0 = r3
                com.github.catvod.spider.merge.H.i$g r0 = (com.github.catvod.spider.merge.H.i.g) r0
                java.lang.String r0 = r0.e
                java.lang.String r1 = "html"
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L2c
                goto L53
            L2c:
                boolean r0 = r3.e()
                if (r0 == 0) goto L34
            L32:
                r3 = 1
                return r3
            L34:
                boolean r0 = r3.g()
                if (r0 == 0) goto L4e
                r0 = r3
                com.github.catvod.spider.merge.H.i$g r0 = (com.github.catvod.spider.merge.H.i.g) r0
                java.lang.String r0 = r0.e
                java.lang.String r1 = "noframes"
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L4e
                com.github.catvod.spider.merge.H.c$s r0 = com.github.catvod.spider.merge.H.c.d
                boolean r3 = r4.d0(r3, r0)
                return r3
            L4e:
                r4.r(r2)
                r3 = 0
                return r3
            L53:
                com.github.catvod.spider.merge.H.c$v r0 = com.github.catvod.spider.merge.H.c.g
                boolean r3 = r4.d0(r3, r0)
                return r3
        }
    }


    final enum q extends com.github.catvod.spider.merge.H.c {
        q() {
                r3 = this;
                java.lang.String r0 = "BeforeHtml"
                r1 = 1
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r6, com.github.catvod.spider.merge.H.b r7) {
                r5 = this;
                com.github.catvod.spider.merge.H.c$r r0 = com.github.catvod.spider.merge.H.c.c
                boolean r1 = r6.d()
                r2 = 0
                if (r1 == 0) goto Ld
                r7.r(r5)
                return r2
            Ld:
                boolean r1 = r6.c()
                if (r1 == 0) goto L19
                com.github.catvod.spider.merge.H.i$c r6 = (com.github.catvod.spider.merge.H.i.c) r6
                r7.J(r6)
                goto L3e
            L19:
                boolean r1 = com.github.catvod.spider.merge.H.c.a(r6)
                if (r1 == 0) goto L25
                com.github.catvod.spider.merge.H.i$b r6 = (com.github.catvod.spider.merge.H.i.b) r6
                r7.I(r6)
                goto L3e
            L25:
                boolean r1 = r6.g()
                if (r1 == 0) goto L40
                r1 = r6
                com.github.catvod.spider.merge.H.i$g r1 = (com.github.catvod.spider.merge.H.i.g) r1
                java.lang.String r3 = r1.e
                java.lang.String r4 = "html"
                boolean r3 = r3.equals(r4)
                if (r3 == 0) goto L40
                r7.H(r1)
                r7.s0(r0)
            L3e:
                r6 = 1
                return r6
            L40:
                boolean r1 = r6.f()
                if (r1 == 0) goto L5e
                r1 = r6
                com.github.catvod.spider.merge.H.i$f r1 = (com.github.catvod.spider.merge.H.i.f) r1
                java.lang.String r1 = r1.e
                java.lang.String[] r3 = com.github.catvod.spider.merge.H.c.y.e
                boolean r1 = com.github.catvod.spider.merge.F.b.c(r1, r3)
                if (r1 == 0) goto L5e
            L53:
                r7.P()
                r7.s0(r0)
                boolean r6 = r7.e(r6)
                return r6
            L5e:
                boolean r1 = r6.f()
                if (r1 == 0) goto L53
                r7.r(r5)
                return r2
        }
    }

    final enum r extends com.github.catvod.spider.merge.H.c {
        r() {
                r3 = this;
                java.lang.String r0 = "BeforeHead"
                r1 = 2
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r5, com.github.catvod.spider.merge.H.b r6) {
                r4 = this;
                boolean r0 = com.github.catvod.spider.merge.H.c.a(r5)
                if (r0 == 0) goto Lc
                com.github.catvod.spider.merge.H.i$b r5 = (com.github.catvod.spider.merge.H.i.b) r5
                r6.I(r5)
                goto L5c
            Lc:
                boolean r0 = r5.c()
                if (r0 == 0) goto L18
                com.github.catvod.spider.merge.H.i$c r5 = (com.github.catvod.spider.merge.H.i.c) r5
                r6.J(r5)
                goto L5c
            L18:
                boolean r0 = r5.d()
                r1 = 0
                if (r0 == 0) goto L23
                r6.r(r4)
                return r1
            L23:
                boolean r0 = r5.g()
                if (r0 == 0) goto L3d
                r0 = r5
                com.github.catvod.spider.merge.H.i$g r0 = (com.github.catvod.spider.merge.H.i.g) r0
                java.lang.String r0 = r0.e
                java.lang.String r2 = "html"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L3d
                com.github.catvod.spider.merge.H.c$v r0 = com.github.catvod.spider.merge.H.c.g
                boolean r5 = r0.d(r5, r6)
                return r5
            L3d:
                boolean r0 = r5.g()
                java.lang.String r2 = "head"
                if (r0 == 0) goto L5e
                r0 = r5
                com.github.catvod.spider.merge.H.i$g r0 = (com.github.catvod.spider.merge.H.i.g) r0
                java.lang.String r3 = r0.e
                boolean r3 = r3.equals(r2)
                if (r3 == 0) goto L5e
                com.github.catvod.spider.merge.G.i r5 = r6.H(r0)
                r6.p0(r5)
                com.github.catvod.spider.merge.H.c$s r5 = com.github.catvod.spider.merge.H.c.d
                r6.s0(r5)
            L5c:
                r5 = 1
                return r5
            L5e:
                boolean r0 = r5.f()
                if (r0 == 0) goto L79
                r0 = r5
                com.github.catvod.spider.merge.H.i$f r0 = (com.github.catvod.spider.merge.H.i.f) r0
                java.lang.String r0 = r0.e
                java.lang.String[] r3 = com.github.catvod.spider.merge.H.c.y.e
                boolean r0 = com.github.catvod.spider.merge.F.b.c(r0, r3)
                if (r0 == 0) goto L79
                r6.h(r2)
                boolean r5 = r6.e(r5)
                return r5
            L79:
                boolean r0 = r5.f()
                if (r0 == 0) goto L83
                r6.r(r4)
                return r1
            L83:
                r6.h(r2)
                boolean r5 = r6.e(r5)
                return r5
        }
    }

    final enum s extends com.github.catvod.spider.merge.H.c {
        s() {
                r3 = this;
                java.lang.String r0 = "InHead"
                r1 = 3
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r9, com.github.catvod.spider.merge.H.b r10) {
                r8 = this;
                com.github.catvod.spider.merge.H.c$w r0 = com.github.catvod.spider.merge.H.c.h
                boolean r1 = com.github.catvod.spider.merge.H.c.a(r9)
                r2 = 1
                if (r1 == 0) goto Lf
                com.github.catvod.spider.merge.H.i$b r9 = (com.github.catvod.spider.merge.H.i.b) r9
                r10.I(r9)
                return r2
            Lf:
                int r1 = r9.a
                int r1 = com.github.catvod.spider.merge.t.g.a(r1)
                r3 = 0
                if (r1 == 0) goto L147
                java.lang.String r4 = "template"
                java.lang.String r5 = "head"
                if (r1 == r2) goto L8f
                r0 = 2
                if (r1 == r0) goto L33
                r0 = 3
                if (r1 == r0) goto L2c
                r10.f(r5)
                boolean r9 = r10.e(r9)
                return r9
            L2c:
                com.github.catvod.spider.merge.H.i$c r9 = (com.github.catvod.spider.merge.H.i.c) r9
                r10.J(r9)
                goto L13e
            L33:
                r0 = r9
                com.github.catvod.spider.merge.H.i$f r0 = (com.github.catvod.spider.merge.H.i.f) r0
                java.lang.String r0 = r0.e
                boolean r1 = r0.equals(r5)
                if (r1 == 0) goto L48
                r10.Z()
                com.github.catvod.spider.merge.H.c$u r9 = com.github.catvod.spider.merge.H.c.f
            L43:
                r10.s0(r9)
                goto L13e
            L48:
                java.lang.String[] r1 = com.github.catvod.spider.merge.H.c.y.c
                boolean r1 = com.github.catvod.spider.merge.F.b.c(r0, r1)
                if (r1 == 0) goto L58
                r10.f(r5)
                boolean r9 = r10.e(r9)
                return r9
            L58:
                boolean r9 = r0.equals(r4)
                if (r9 == 0) goto L8b
                boolean r9 = r10.W(r0)
                if (r9 != 0) goto L69
                r10.r(r8)
                goto L13e
            L69:
                r10.v(r2)
                com.github.catvod.spider.merge.G.i r9 = r10.a()
                java.lang.String r9 = r9.h0()
                boolean r9 = r0.equals(r9)
                if (r9 != 0) goto L7d
                r10.r(r8)
            L7d:
                r10.a0(r0)
                r10.l()
                r10.b0()
                r10.m0()
                goto L13e
            L8b:
                r10.r(r8)
                return r3
            L8f:
                r1 = r9
                com.github.catvod.spider.merge.H.i$g r1 = (com.github.catvod.spider.merge.H.i.g) r1
                java.lang.String r6 = r1.e
                java.lang.String r7 = "html"
                boolean r7 = r6.equals(r7)
                if (r7 == 0) goto La3
                com.github.catvod.spider.merge.H.c$v r0 = com.github.catvod.spider.merge.H.c.g
                boolean r9 = r0.d(r9, r10)
                return r9
            La3:
                java.lang.String[] r7 = com.github.catvod.spider.merge.H.c.y.a
                boolean r7 = com.github.catvod.spider.merge.F.b.c(r6, r7)
                if (r7 == 0) goto Lc4
                com.github.catvod.spider.merge.G.i r9 = r10.K(r1)
                java.lang.String r0 = "base"
                boolean r0 = r6.equals(r0)
                if (r0 == 0) goto L13e
                java.lang.String r0 = "href"
                boolean r0 = r9.o(r0)
                if (r0 == 0) goto L13e
                r10.T(r9)
                goto L13e
            Lc4:
                java.lang.String r7 = "meta"
                boolean r7 = r6.equals(r7)
                if (r7 == 0) goto Ld0
                r10.K(r1)
                goto L13e
            Ld0:
                java.lang.String r7 = "title"
                boolean r7 = r6.equals(r7)
                if (r7 == 0) goto Le9
                com.github.catvod.spider.merge.H.k r9 = r10.c
                com.github.catvod.spider.merge.H.l$G r3 = com.github.catvod.spider.merge.H.l.c
                r9.v(r3)
                r10.S()
                r10.s0(r0)
                r10.H(r1)
                goto L13e
            Le9:
                java.lang.String[] r7 = com.github.catvod.spider.merge.H.c.y.b
                boolean r7 = com.github.catvod.spider.merge.F.b.c(r6, r7)
                if (r7 == 0) goto Lf5
                com.github.catvod.spider.merge.H.c.b(r1, r10)
                goto L13e
            Lf5:
                java.lang.String r7 = "noscript"
                boolean r7 = r6.equals(r7)
                if (r7 == 0) goto L104
                r10.H(r1)
                com.github.catvod.spider.merge.H.c$t r9 = com.github.catvod.spider.merge.H.c.e
                goto L43
            L104:
                java.lang.String r7 = "script"
                boolean r7 = r6.equals(r7)
                if (r7 == 0) goto L11d
                com.github.catvod.spider.merge.H.k r9 = r10.c
                com.github.catvod.spider.merge.H.l$l0 r3 = com.github.catvod.spider.merge.H.l.f
                r9.v(r3)
                r10.S()
                r10.s0(r0)
                r10.H(r1)
                goto L13e
            L11d:
                boolean r0 = r6.equals(r5)
                if (r0 == 0) goto L127
                r10.r(r8)
                return r3
            L127:
                boolean r0 = r6.equals(r4)
                if (r0 == 0) goto L13f
                r10.H(r1)
                r10.N()
                r10.s(r3)
                com.github.catvod.spider.merge.H.c$i r9 = com.github.catvod.spider.merge.H.c.r
                r10.s0(r9)
                r10.f0(r9)
            L13e:
                return r2
            L13f:
                r10.f(r5)
                boolean r9 = r10.e(r9)
                return r9
            L147:
                r10.r(r8)
                return r3
        }
    }

    final enum t extends com.github.catvod.spider.merge.H.c {
        t() {
                r3 = this;
                java.lang.String r0 = "InHeadNoscript"
                r1 = 4
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r5, com.github.catvod.spider.merge.H.b r6) {
                r4 = this;
                com.github.catvod.spider.merge.H.c$s r0 = com.github.catvod.spider.merge.H.c.d
                boolean r1 = r5.d()
                r2 = 1
                if (r1 == 0) goto Ld
                r6.r(r4)
                goto L40
            Ld:
                boolean r1 = r5.g()
                if (r1 == 0) goto L27
                r1 = r5
                com.github.catvod.spider.merge.H.i$g r1 = (com.github.catvod.spider.merge.H.i.g) r1
                java.lang.String r1 = r1.e
                java.lang.String r3 = "html"
                boolean r1 = r1.equals(r3)
                if (r1 == 0) goto L27
                com.github.catvod.spider.merge.H.c$v r0 = com.github.catvod.spider.merge.H.c.g
                boolean r5 = r6.d0(r5, r0)
                return r5
            L27:
                boolean r1 = r5.f()
                if (r1 == 0) goto L41
                r1 = r5
                com.github.catvod.spider.merge.H.i$f r1 = (com.github.catvod.spider.merge.H.i.f) r1
                java.lang.String r1 = r1.e
                java.lang.String r3 = "noscript"
                boolean r1 = r1.equals(r3)
                if (r1 == 0) goto L41
                r6.Z()
                r6.s0(r0)
            L40:
                return r2
            L41:
                boolean r1 = com.github.catvod.spider.merge.H.c.a(r5)
                if (r1 != 0) goto Lae
                boolean r1 = r5.c()
                if (r1 != 0) goto Lae
                boolean r1 = r5.g()
                if (r1 == 0) goto L61
                r1 = r5
                com.github.catvod.spider.merge.H.i$g r1 = (com.github.catvod.spider.merge.H.i.g) r1
                java.lang.String r1 = r1.e
                java.lang.String[] r3 = com.github.catvod.spider.merge.H.c.y.f
                boolean r1 = com.github.catvod.spider.merge.F.b.c(r1, r3)
                if (r1 == 0) goto L61
                goto Lae
            L61:
                boolean r0 = r5.f()
                if (r0 == 0) goto L87
                r0 = r5
                com.github.catvod.spider.merge.H.i$f r0 = (com.github.catvod.spider.merge.H.i.f) r0
                java.lang.String r0 = r0.e
                java.lang.String r1 = "br"
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L87
                r6.r(r4)
                com.github.catvod.spider.merge.H.i$b r0 = new com.github.catvod.spider.merge.H.i$b
                r0.<init>()
            L7c:
                java.lang.String r5 = r5.toString()
                r0.k(r5)
                r6.I(r0)
                return r2
            L87:
                boolean r0 = r5.g()
                if (r0 == 0) goto L9a
                r0 = r5
                com.github.catvod.spider.merge.H.i$g r0 = (com.github.catvod.spider.merge.H.i.g) r0
                java.lang.String r0 = r0.e
                java.lang.String[] r1 = com.github.catvod.spider.merge.H.c.y.I
                boolean r0 = com.github.catvod.spider.merge.F.b.c(r0, r1)
                if (r0 != 0) goto La0
            L9a:
                boolean r0 = r5.f()
                if (r0 == 0) goto La5
            La0:
                r6.r(r4)
                r5 = 0
                return r5
            La5:
                r6.r(r4)
                com.github.catvod.spider.merge.H.i$b r0 = new com.github.catvod.spider.merge.H.i$b
                r0.<init>()
                goto L7c
            Lae:
                boolean r5 = r6.d0(r5, r0)
                return r5
        }
    }

    final enum u extends com.github.catvod.spider.merge.H.c {
        u() {
                r3 = this;
                java.lang.String r0 = "AfterHead"
                r1 = 5
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        private boolean e(com.github.catvod.spider.merge.H.i r2, com.github.catvod.spider.merge.H.b r3) {
                r1 = this;
                java.lang.String r0 = "body"
                r3.h(r0)
                r0 = 1
                r3.s(r0)
                boolean r2 = r3.e(r2)
                return r2
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r7, com.github.catvod.spider.merge.H.b r8) {
                r6 = this;
                com.github.catvod.spider.merge.H.c$s r0 = com.github.catvod.spider.merge.H.c.d
                com.github.catvod.spider.merge.H.c$v r1 = com.github.catvod.spider.merge.H.c.g
                boolean r2 = com.github.catvod.spider.merge.H.c.a(r7)
                if (r2 == 0) goto L11
                com.github.catvod.spider.merge.H.i$b r7 = (com.github.catvod.spider.merge.H.i.b) r7
                r8.I(r7)
                goto Lb3
            L11:
                boolean r2 = r7.c()
                if (r2 == 0) goto L1e
                com.github.catvod.spider.merge.H.i$c r7 = (com.github.catvod.spider.merge.H.i.c) r7
                r8.J(r7)
                goto Lb3
            L1e:
                boolean r2 = r7.d()
                if (r2 == 0) goto L29
                r8.r(r6)
                goto Lb3
            L29:
                boolean r2 = r7.g()
                r3 = 0
                if (r2 == 0) goto L8c
                r2 = r7
                com.github.catvod.spider.merge.H.i$g r2 = (com.github.catvod.spider.merge.H.i.g) r2
                java.lang.String r4 = r2.e
                java.lang.String r5 = "html"
                boolean r5 = r4.equals(r5)
                if (r5 == 0) goto L42
                boolean r7 = r8.d0(r7, r1)
                return r7
            L42:
                java.lang.String r5 = "body"
                boolean r5 = r4.equals(r5)
                if (r5 == 0) goto L54
                r8.H(r2)
                r8.s(r3)
                r8.s0(r1)
                goto Lb3
            L54:
                java.lang.String r1 = "frameset"
                boolean r1 = r4.equals(r1)
                if (r1 == 0) goto L65
                r8.H(r2)
                com.github.catvod.spider.merge.H.c$l r7 = com.github.catvod.spider.merge.H.c.t
                r8.s0(r7)
                goto Lb3
            L65:
                java.lang.String[] r1 = com.github.catvod.spider.merge.H.c.y.g
                boolean r1 = com.github.catvod.spider.merge.F.b.c(r4, r1)
                if (r1 == 0) goto L80
                r8.r(r6)
                com.github.catvod.spider.merge.G.i r1 = r8.z()
                java.util.ArrayList<com.github.catvod.spider.merge.G.i> r2 = r8.e
                r2.add(r1)
                r8.d0(r7, r0)
                r8.j0(r1)
                goto Lb3
            L80:
                java.lang.String r0 = "head"
                boolean r0 = r4.equals(r0)
                if (r0 == 0) goto Lb0
                r8.r(r6)
                return r3
            L8c:
                boolean r1 = r7.f()
                if (r1 == 0) goto Lb0
                r1 = r7
                com.github.catvod.spider.merge.H.i$f r1 = (com.github.catvod.spider.merge.H.i.f) r1
                java.lang.String r1 = r1.e
                java.lang.String[] r2 = com.github.catvod.spider.merge.H.c.y.d
                boolean r2 = com.github.catvod.spider.merge.F.b.c(r1, r2)
                if (r2 == 0) goto La0
                goto Lb0
            La0:
                java.lang.String r2 = "template"
                boolean r1 = r1.equals(r2)
                if (r1 == 0) goto Lac
                r8.d0(r7, r0)
                goto Lb3
            Lac:
                r8.r(r6)
                return r3
            Lb0:
                r6.e(r7, r8)
            Lb3:
                r7 = 1
                return r7
        }
    }

    final enum v extends com.github.catvod.spider.merge.H.c {
        v() {
                r3 = this;
                java.lang.String r0 = "InBody"
                r1 = 6
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r43, com.github.catvod.spider.merge.H.b r44) {
                r42 = this;
                r0 = r42
                r1 = r43
                r2 = r44
                int r3 = r1.a
                int r3 = com.github.catvod.spider.merge.t.g.a(r3)
                if (r3 == 0) goto Lcfc
                java.lang.String r5 = "html"
                java.lang.String r6 = "h6"
                java.lang.String r7 = "h5"
                java.lang.String r8 = "h4"
                java.lang.String r9 = "h3"
                java.lang.String r10 = "h2"
                java.lang.String r11 = "h1"
                java.lang.String r12 = "dt"
                java.lang.String r13 = "dd"
                java.lang.String r14 = "br"
                java.lang.String r15 = "body"
                java.lang.String r4 = "li"
                r16 = r11
                java.lang.String r11 = "form"
                r25 = r10
                java.lang.String r10 = "span"
                r26 = r9
                java.lang.String r9 = "p"
                r28 = r8
                java.lang.String r8 = "template"
                r29 = r7
                r7 = 1
                if (r3 == r7) goto L405
                r7 = 2
                if (r3 == r7) goto L8f
                r7 = 3
                if (r3 == r7) goto L88
                r7 = 4
                if (r3 == r7) goto L55
                r4 = 5
                if (r3 == r4) goto L48
                goto L8d
            L48:
                int r3 = r44.r0()
                if (r3 <= 0) goto L8d
                com.github.catvod.spider.merge.H.c$i r3 = com.github.catvod.spider.merge.H.c.r
                boolean r1 = r2.d0(r1, r3)
                return r1
            L55:
                com.github.catvod.spider.merge.H.i$b r1 = (com.github.catvod.spider.merge.H.i.b) r1
                java.lang.String r3 = r1.l()
                java.lang.String r4 = com.github.catvod.spider.merge.H.c.c()
                boolean r3 = r3.equals(r4)
                if (r3 == 0) goto L6a
                r2.r(r0)
                r1 = 0
                return r1
            L6a:
                boolean r3 = r44.t()
                if (r3 == 0) goto L7d
                boolean r3 = com.github.catvod.spider.merge.H.c.a(r1)
                if (r3 == 0) goto L7d
                r44.h0()
                r2.I(r1)
                goto L8d
            L7d:
                r44.h0()
                r2.I(r1)
                r1 = 0
                r2.s(r1)
                goto L8d
            L88:
                com.github.catvod.spider.merge.H.i$c r1 = (com.github.catvod.spider.merge.H.i.c) r1
                r2.J(r1)
            L8d:
                r1 = 1
                return r1
            L8f:
                r3 = r1
                com.github.catvod.spider.merge.H.i$f r3 = (com.github.catvod.spider.merge.H.i.f) r3
                java.lang.String r7 = r3.e
                r7.getClass()
                int r33 = r7.hashCode()
                switch(r33) {
                    case -1321546630: goto L11c;
                    case 112: goto L111;
                    case 3152: goto L105;
                    case 3200: goto Lf9;
                    case 3216: goto Led;
                    case 3453: goto Le1;
                    case 3029410: goto Ld5;
                    case 3148996: goto Lc9;
                    case 3213227: goto Lbd;
                    case 3536714: goto Lb1;
                    case 1869063452: goto La3;
                    default: goto L9e;
                }
            L9e:
                switch(r33) {
                    case 3273: goto L160;
                    case 3274: goto L154;
                    case 3275: goto L148;
                    case 3276: goto L13c;
                    case 3277: goto L130;
                    case 3278: goto L126;
                    default: goto La1;
                }
            La1:
                goto L16c
            La3:
                java.lang.String r4 = "sarcasm"
                boolean r4 = r7.equals(r4)
                if (r4 != 0) goto Lad
                goto L16c
            Lad:
                r31 = 16
                goto L16e
            Lb1:
                boolean r4 = r7.equals(r10)
                if (r4 != 0) goto Lb9
                goto L16c
            Lb9:
                r31 = 15
                goto L16e
            Lbd:
                boolean r4 = r7.equals(r5)
                if (r4 != 0) goto Lc5
                goto L16c
            Lc5:
                r31 = 14
                goto L16e
            Lc9:
                boolean r4 = r7.equals(r11)
                if (r4 != 0) goto Ld1
                goto L16c
            Ld1:
                r31 = 13
                goto L16e
            Ld5:
                boolean r4 = r7.equals(r15)
                if (r4 != 0) goto Ldd
                goto L16c
            Ldd:
                r31 = 12
                goto L16e
            Le1:
                boolean r4 = r7.equals(r4)
                if (r4 != 0) goto Le9
                goto L16c
            Le9:
                r31 = 11
                goto L16e
            Led:
                boolean r4 = r7.equals(r12)
                if (r4 != 0) goto Lf5
                goto L16c
            Lf5:
                r31 = 4
                goto L16e
            Lf9:
                boolean r4 = r7.equals(r13)
                if (r4 != 0) goto L101
                goto L16c
            L101:
                r31 = 3
                goto L16e
            L105:
                boolean r4 = r7.equals(r14)
                if (r4 != 0) goto L10d
                goto L16c
            L10d:
                r31 = 2
                goto L16e
            L111:
                boolean r4 = r7.equals(r9)
                if (r4 != 0) goto L119
                goto L16c
            L119:
                r31 = 1
                goto L16e
            L11c:
                boolean r4 = r7.equals(r8)
                if (r4 != 0) goto L123
                goto L16c
            L123:
                r31 = 0
                goto L16e
            L126:
                boolean r4 = r7.equals(r6)
                if (r4 != 0) goto L12d
                goto L16c
            L12d:
                r31 = 10
                goto L16e
            L130:
                r4 = r29
                boolean r4 = r7.equals(r4)
                if (r4 != 0) goto L139
                goto L16c
            L139:
                r31 = 9
                goto L16e
            L13c:
                r4 = r28
                boolean r4 = r7.equals(r4)
                if (r4 != 0) goto L145
                goto L16c
            L145:
                r31 = 8
                goto L16e
            L148:
                r4 = r26
                boolean r4 = r7.equals(r4)
                if (r4 != 0) goto L151
                goto L16c
            L151:
                r31 = 7
                goto L16e
            L154:
                r4 = r25
                boolean r4 = r7.equals(r4)
                if (r4 != 0) goto L15d
                goto L16c
            L15d:
                r31 = 6
                goto L16e
            L160:
                r4 = r16
                boolean r4 = r7.equals(r4)
                if (r4 != 0) goto L169
                goto L16c
            L169:
                r31 = 5
                goto L16e
            L16c:
                r31 = -1
            L16e:
                switch(r31) {
                    case 0: goto L26c;
                    case 1: goto L24f;
                    case 2: goto L246;
                    case 3: goto L230;
                    case 4: goto L230;
                    case 5: goto L1f5;
                    case 6: goto L1f5;
                    case 7: goto L1f5;
                    case 8: goto L1f5;
                    case 9: goto L1f5;
                    case 10: goto L1f5;
                    case 11: goto L1e1;
                    case 12: goto L1cf;
                    case 13: goto L190;
                    case 14: goto L188;
                    case 15: goto L182;
                    case 16: goto L182;
                    default: goto L171;
                }
            L171:
                java.lang.String[] r4 = com.github.catvod.spider.merge.H.c.y.q
                boolean r4 = com.github.catvod.spider.merge.F.b.c(r7, r4)
                if (r4 == 0) goto L3b5
                java.lang.String r3 = r3.e
                java.util.ArrayList<com.github.catvod.spider.merge.G.i> r4 = r2.e
                r5 = 0
            L17e:
                r7 = 8
                goto L273
            L182:
                boolean r4 = r42.e(r43, r44)
                goto L404
            L188:
                boolean r1 = r2.f(r15)
                if (r1 == 0) goto L403
                goto L25b
            L190:
                boolean r1 = r2.W(r8)
                if (r1 != 0) goto L1ba
                com.github.catvod.spider.merge.G.k r1 = r44.x()
                r44.n0()
                if (r1 == 0) goto L237
                r3 = 0
                boolean r3 = r2.C(r7, r3)
                if (r3 != 0) goto L1a8
                goto L237
            L1a8:
                r3 = 0
                r2.v(r3)
                boolean r3 = r2.b(r7)
                if (r3 != 0) goto L1b5
                r2.r(r0)
            L1b5:
                r2.j0(r1)
                goto L403
            L1ba:
                r3 = 0
                boolean r1 = r2.C(r7, r3)
                if (r1 != 0) goto L1c3
                goto L237
            L1c3:
                r1 = 0
                r2.v(r1)
                boolean r1 = r2.b(r7)
                if (r1 != 0) goto L3d3
                goto L3d0
            L1cf:
                r3 = 0
                boolean r3 = r2.C(r15, r3)
                if (r3 != 0) goto L1d7
                goto L237
            L1d7:
                r42.e(r43, r44)
                com.github.catvod.spider.merge.H.c$j r1 = com.github.catvod.spider.merge.H.c.s
                r2.s0(r1)
                goto L403
            L1e1:
                java.lang.String[] r1 = com.github.catvod.spider.merge.H.b.y
                boolean r1 = r2.C(r7, r1)
                if (r1 != 0) goto L1ea
                goto L237
            L1ea:
                r2.u(r7)
                boolean r1 = r2.b(r7)
                if (r1 != 0) goto L3d3
                goto L3d0
            L1f5:
                java.lang.String[] r1 = com.github.catvod.spider.merge.H.c.y.i
                boolean r3 = r2.D(r1)
                if (r3 != 0) goto L1fe
                goto L237
            L1fe:
                r2.u(r7)
                boolean r3 = r2.b(r7)
                if (r3 != 0) goto L20a
                r2.r(r0)
            L20a:
                java.util.ArrayList<com.github.catvod.spider.merge.G.i> r3 = r2.e
                int r3 = r3.size()
                r4 = -1
                int r3 = r3 + r4
            L212:
                if (r3 < 0) goto L403
                java.util.ArrayList<com.github.catvod.spider.merge.G.i> r4 = r2.e
                java.lang.Object r4 = r4.get(r3)
                com.github.catvod.spider.merge.G.i r4 = (com.github.catvod.spider.merge.G.i) r4
                java.util.ArrayList<com.github.catvod.spider.merge.G.i> r5 = r2.e
                r5.remove(r3)
                java.lang.String r4 = r4.h0()
                boolean r4 = com.github.catvod.spider.merge.F.b.c(r4, r1)
                if (r4 == 0) goto L22d
                goto L403
            L22d:
                int r3 = r3 + (-1)
                goto L212
            L230:
                r1 = 0
                boolean r1 = r2.C(r7, r1)
                if (r1 != 0) goto L23b
            L237:
                r2.r(r0)
                goto L24c
            L23b:
                r2.u(r7)
                boolean r1 = r2.b(r7)
                if (r1 != 0) goto L3d3
                goto L3d0
            L246:
                r2.r(r0)
                r2.h(r14)
            L24c:
                r4 = 0
                goto L404
            L24f:
                boolean r1 = r2.B(r7)
                if (r1 != 0) goto L261
                r2.r(r0)
                r2.h(r7)
            L25b:
                boolean r4 = r2.e(r3)
                goto L404
            L261:
                r2.u(r7)
                boolean r1 = r2.b(r7)
                if (r1 != 0) goto L3d3
                goto L3d0
            L26c:
                com.github.catvod.spider.merge.H.c$s r3 = com.github.catvod.spider.merge.H.c.d
                r2.d0(r1, r3)
                goto L403
            L273:
                if (r5 >= r7) goto L403
                com.github.catvod.spider.merge.G.i r6 = r2.w(r3)
                if (r6 != 0) goto L281
                boolean r4 = r42.e(r43, r44)
                goto L404
            L281:
                boolean r8 = r2.V(r6)
                if (r8 != 0) goto L28b
                r2.r(r0)
                goto L2de
            L28b:
                java.lang.String r8 = r6.h0()
                r9 = 0
                boolean r8 = r2.C(r8, r9)
                if (r8 != 0) goto L29a
                r2.r(r0)
                goto L24c
            L29a:
                com.github.catvod.spider.merge.G.i r8 = r44.a()
                if (r8 == r6) goto L2a3
                r2.r(r0)
            L2a3:
                int r8 = r4.size()
                r9 = 0
                r10 = -1
                r11 = 0
                r12 = 1
            L2ab:
                if (r12 >= r8) goto L2d4
                r13 = 64
                if (r12 >= r13) goto L2d4
                java.lang.Object r13 = r4.get(r12)
                com.github.catvod.spider.merge.G.i r13 = (com.github.catvod.spider.merge.G.i) r13
                if (r13 != r6) goto L2c8
                int r9 = r12 + (-1)
                java.lang.Object r9 = r4.get(r9)
                com.github.catvod.spider.merge.G.i r9 = (com.github.catvod.spider.merge.G.i) r9
                int r10 = r2.c0(r13)
                r11 = r9
                r9 = 1
                goto L2d1
            L2c8:
                if (r9 == 0) goto L2d1
                boolean r14 = r2.R(r13)
                if (r14 == 0) goto L2d1
                goto L2d5
            L2d1:
                int r12 = r12 + 1
                goto L2ab
            L2d4:
                r13 = 0
            L2d5:
                if (r13 != 0) goto L2e3
                java.lang.String r1 = r6.h0()
                r2.a0(r1)
            L2de:
                r2.i0(r6)
                goto L403
            L2e3:
                r9 = r13
                r12 = r9
                r8 = 0
            L2e6:
                r14 = 3
                if (r8 >= r14) goto L346
                boolean r15 = r2.V(r9)
                if (r15 == 0) goto L2f3
                com.github.catvod.spider.merge.G.i r9 = r2.j(r9)
            L2f3:
                boolean r15 = r2.Q(r9)
                if (r15 != 0) goto L2ff
                r2.j0(r9)
                r16 = r3
                goto L341
            L2ff:
                if (r9 != r6) goto L302
                goto L346
            L302:
                com.github.catvod.spider.merge.G.i r15 = new com.github.catvod.spider.merge.G.i
                java.lang.String r7 = r9.t()
                com.github.catvod.spider.merge.H.f r14 = com.github.catvod.spider.merge.H.f.d
                com.github.catvod.spider.merge.H.h r7 = r2.i(r7, r14)
                java.lang.String r14 = r2.f
                r16 = r3
                r3 = 0
                r15.<init>(r7, r14, r3)
                r2.k0(r9, r15)
                java.util.ArrayList<com.github.catvod.spider.merge.G.i> r3 = r2.e
                int r7 = r3.lastIndexOf(r9)
                r9 = -1
                if (r7 == r9) goto L324
                r9 = 1
                goto L325
            L324:
                r9 = 0
            L325:
                com.github.catvod.spider.merge.E.c.c(r9)
                r3.set(r7, r15)
                if (r12 != r13) goto L333
                int r3 = r2.c0(r15)
                int r10 = r3 + 1
            L333:
                com.github.catvod.spider.merge.G.i r3 = r12.j0()
                if (r3 == 0) goto L33c
                r12.C()
            L33c:
                r15.M(r12)
                r9 = r15
                r12 = r9
            L341:
                int r8 = r8 + 1
                r3 = r16
                goto L2e6
            L346:
                r16 = r3
                if (r11 == 0) goto L36f
                java.lang.String r3 = r11.h0()
                java.lang.String[] r7 = com.github.catvod.spider.merge.H.c.y.r
                boolean r3 = com.github.catvod.spider.merge.F.b.c(r3, r7)
                if (r3 == 0) goto L363
                com.github.catvod.spider.merge.G.i r3 = r12.j0()
                if (r3 == 0) goto L35f
                r12.C()
            L35f:
                r2.M(r12)
                goto L36f
            L363:
                com.github.catvod.spider.merge.G.i r3 = r12.j0()
                if (r3 == 0) goto L36c
                r12.C()
            L36c:
                r11.M(r12)
            L36f:
                com.github.catvod.spider.merge.G.i r3 = new com.github.catvod.spider.merge.G.i
                com.github.catvod.spider.merge.H.h r7 = r6.q0()
                java.lang.String r8 = r2.f
                r9 = 0
                r3.<init>(r7, r8, r9)
                com.github.catvod.spider.merge.G.b r7 = r3.e()
                com.github.catvod.spider.merge.G.b r8 = r6.e()
                r7.e(r8)
                java.util.List r7 = r13.i()
                r3.N(r7)
                r13.M(r3)
                r2.i0(r6)
                r2.g0(r3, r10)
                r2.j0(r6)
                java.util.ArrayList<com.github.catvod.spider.merge.G.i> r6 = r2.e
                int r6 = r6.lastIndexOf(r13)
                r7 = -1
                if (r6 == r7) goto L3a4
                r7 = 1
                goto L3a5
            L3a4:
                r7 = 0
            L3a5:
                com.github.catvod.spider.merge.E.c.c(r7)
                java.util.ArrayList<com.github.catvod.spider.merge.G.i> r7 = r2.e
                int r6 = r6 + 1
                r7.add(r6, r3)
                int r5 = r5 + 1
                r3 = r16
                goto L17e
            L3b5:
                java.lang.String[] r3 = com.github.catvod.spider.merge.H.c.y.p
                boolean r3 = com.github.catvod.spider.merge.F.b.c(r7, r3)
                if (r3 == 0) goto L3d7
                r3 = 0
                boolean r1 = r2.C(r7, r3)
                if (r1 != 0) goto L3c6
                goto L237
            L3c6:
                r1 = 0
                r2.v(r1)
                boolean r1 = r2.b(r7)
                if (r1 != 0) goto L3d3
            L3d0:
                r2.r(r0)
            L3d3:
                r2.a0(r7)
                goto L403
            L3d7:
                java.lang.String[] r3 = com.github.catvod.spider.merge.H.c.y.l
                boolean r3 = com.github.catvod.spider.merge.F.b.c(r7, r3)
                if (r3 == 0) goto L182
                java.lang.String r1 = "name"
                r3 = 0
                boolean r1 = r2.C(r1, r3)
                if (r1 != 0) goto L403
                boolean r1 = r2.C(r7, r3)
                if (r1 != 0) goto L3f0
                goto L237
            L3f0:
                r1 = 0
                r2.v(r1)
                boolean r1 = r2.b(r7)
                if (r1 != 0) goto L3fd
                r2.r(r0)
            L3fd:
                r2.a0(r7)
                r44.l()
            L403:
                r4 = 1
            L404:
                return r4
            L405:
                r0 = r16
                r7 = r28
                r3 = r29
                r16 = r8
                r8 = r26
                r41 = r25
                r25 = r9
                r9 = r41
                r2 = r1
                com.github.catvod.spider.merge.H.i$g r2 = (com.github.catvod.spider.merge.H.i.g) r2
                java.lang.String r1 = r2.e
                r1.getClass()
                r28 = r2
                int r2 = r1.hashCode()
                r29 = r0
                java.lang.String r0 = "isindex"
                r32 = r9
                java.lang.String r9 = "svg"
                r33 = r8
                java.lang.String r8 = "img"
                r34 = r7
                java.lang.String r7 = "nobr"
                r35 = r3
                java.lang.String r3 = "hr"
                r36 = r6
                java.lang.String r6 = "option"
                r37 = r6
                java.lang.String r6 = "button"
                r38 = r6
                java.lang.String r6 = "a"
                r39 = r6
                r6 = 97
                r40 = r14
                r14 = 24
                if (r2 == r6) goto L840
                r6 = 98
                if (r2 == r6) goto L82c
                switch(r2) {
                    case -1644953643: goto L7c1;
                    case -1377687758: goto L7af;
                    case -1191214428: goto L799;
                    case -1134665583: goto L786;
                    case -1010136971: goto L775;
                    case -1003243718: goto L760;
                    case -906021636: goto L74d;
                    case -891985998: goto L73a;
                    case -891980137: goto L727;
                    case -80773204: goto L714;
                    case 105: goto L700;
                    case 115: goto L6ec;
                    case 117: goto L6d8;
                    case 3152: goto L6c5;
                    case 3200: goto L6b3;
                    case 3216: goto L6a1;
                    case 3240: goto L68d;
                    case 3338: goto L67b;
                    case 3453: goto L669;
                    case 3646: goto L655;
                    case 3650: goto L641;
                    case 3712: goto L62d;
                    case 97536: goto L619;
                    case 104387: goto L607;
                    case 111267: goto L5f3;
                    case 114276: goto L5e1;
                    case 117511: goto L5cd;
                    case 118811: goto L5b9;
                    case 3002509: goto L5a5;
                    case 3029410: goto L593;
                    case 3059181: goto L57f;
                    case 3148879: goto L56b;
                    case 3148996: goto L559;
                    case 3213227: goto L547;
                    case 3344136: goto L533;
                    case 3386833: goto L521;
                    case 3536714: goto L50f;
                    case 96620249: goto L4fb;
                    case 100313435: goto L4e7;
                    case 100358090: goto L4d3;
                    case 109548807: goto L4bf;
                    case 110115790: goto L4ab;
                    case 181975684: goto L497;
                    case 1973234167: goto L483;
                    case 2091304424: goto L471;
                    case 2115613112: goto L45d;
                    default: goto L454;
                }
            L454:
                r5 = r37
                r6 = r38
                switch(r2) {
                    case 3273: goto L81e;
                    case 3274: goto L810;
                    case 3275: goto L802;
                    case 3276: goto L7f4;
                    case 3277: goto L7e5;
                    case 3278: goto L7d5;
                    default: goto L45b;
                }
            L45b:
                goto L838
            L45d:
                java.lang.String r2 = "noembed"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L467
                goto L71c
            L467:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 53
                goto L851
            L471:
                boolean r2 = r1.equals(r0)
                if (r2 != 0) goto L479
                goto L768
            L479:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 52
                goto L851
            L483:
                java.lang.String r2 = "plaintext"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L48d
                goto L768
            L48d:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 51
                goto L851
            L497:
                java.lang.String r2 = "listing"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L4a1
                goto L768
            L4a1:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 50
                goto L851
            L4ab:
                java.lang.String r2 = "table"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L4b5
                goto L768
            L4b5:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 49
                goto L851
            L4bf:
                java.lang.String r2 = "small"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L4c9
                goto L768
            L4c9:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 48
                goto L851
            L4d3:
                java.lang.String r2 = "input"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L4dd
                goto L768
            L4dd:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 47
                goto L851
            L4e7:
                java.lang.String r2 = "image"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L4f1
                goto L768
            L4f1:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 46
                goto L851
            L4fb:
                java.lang.String r2 = "embed"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L505
                goto L71c
            L505:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 45
                goto L851
            L50f:
                boolean r2 = r1.equals(r10)
                if (r2 != 0) goto L517
                goto L768
            L517:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 44
                goto L851
            L521:
                boolean r2 = r1.equals(r7)
                if (r2 != 0) goto L529
                goto L768
            L529:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 43
                goto L851
            L533:
                java.lang.String r2 = "math"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L53d
                goto L768
            L53d:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 42
                goto L851
            L547:
                boolean r2 = r1.equals(r5)
                if (r2 != 0) goto L54f
                goto L768
            L54f:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 41
                goto L851
            L559:
                boolean r2 = r1.equals(r11)
                if (r2 != 0) goto L561
                goto L768
            L561:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 40
                goto L851
            L56b:
                java.lang.String r2 = "font"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L575
                goto L768
            L575:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 39
                goto L851
            L57f:
                java.lang.String r2 = "code"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L589
                goto L768
            L589:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 38
                goto L851
            L593:
                boolean r2 = r1.equals(r15)
                if (r2 != 0) goto L59b
                goto L71c
            L59b:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 37
                goto L851
            L5a5:
                java.lang.String r2 = "area"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L5af
                goto L768
            L5af:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 36
                goto L851
            L5b9:
                java.lang.String r2 = "xmp"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L5c3
                goto L768
            L5c3:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 35
                goto L851
            L5cd:
                java.lang.String r2 = "wbr"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L5d7
                goto L768
            L5d7:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 34
                goto L851
            L5e1:
                boolean r2 = r1.equals(r9)
                if (r2 != 0) goto L5e9
                goto L768
            L5e9:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 33
                goto L851
            L5f3:
                java.lang.String r2 = "pre"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L5fd
                goto L768
            L5fd:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 32
                goto L851
            L607:
                boolean r2 = r1.equals(r8)
                if (r2 != 0) goto L60f
                goto L768
            L60f:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 31
                goto L851
            L619:
                java.lang.String r2 = "big"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L623
                goto L768
            L623:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 30
                goto L851
            L62d:
                java.lang.String r2 = "tt"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L637
                goto L71c
            L637:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 29
                goto L851
            L641:
                java.lang.String r2 = "rt"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L64b
                goto L768
            L64b:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 28
                goto L851
            L655:
                java.lang.String r2 = "rp"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L65f
                goto L768
            L65f:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 27
                goto L851
            L669:
                boolean r2 = r1.equals(r4)
                if (r2 != 0) goto L671
                goto L768
            L671:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 26
                goto L851
            L67b:
                boolean r2 = r1.equals(r3)
                if (r2 != 0) goto L683
                goto L768
            L683:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 25
                goto L851
            L68d:
                java.lang.String r2 = "em"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L697
                goto L768
            L697:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 18
                goto L851
            L6a1:
                boolean r2 = r1.equals(r12)
                if (r2 != 0) goto L6a9
                goto L768
            L6a9:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 17
                goto L851
            L6b3:
                boolean r2 = r1.equals(r13)
                if (r2 != 0) goto L6bb
                goto L768
            L6bb:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 16
                goto L851
            L6c5:
                r2 = r40
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L6ce
                goto L71c
            L6ce:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 15
                goto L851
            L6d8:
                java.lang.String r2 = "u"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L6e2
                goto L768
            L6e2:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 14
                goto L851
            L6ec:
                java.lang.String r2 = "s"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L6f6
                goto L768
            L6f6:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 13
                goto L851
            L700:
                java.lang.String r2 = "i"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L70a
                goto L768
            L70a:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 12
                goto L851
            L714:
                java.lang.String r2 = "optgroup"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L71d
            L71c:
                goto L768
            L71d:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 9
                goto L851
            L727:
                java.lang.String r2 = "strong"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L730
                goto L768
            L730:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 8
                goto L851
            L73a:
                java.lang.String r2 = "strike"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L743
                goto L768
            L743:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 7
                goto L851
            L74d:
                java.lang.String r2 = "select"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L756
                goto L768
            L756:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 6
                goto L851
            L760:
                java.lang.String r2 = "textarea"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L76b
            L768:
                r5 = r37
                goto L7a3
            L76b:
                r5 = r37
                r6 = r38
                r2 = r39
                r30 = 5
                goto L851
            L775:
                r5 = r37
                boolean r2 = r1.equals(r5)
                if (r2 != 0) goto L77e
                goto L7a3
            L77e:
                r6 = r38
                r2 = r39
                r30 = 4
                goto L851
            L786:
                r5 = r37
                java.lang.String r2 = "keygen"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L791
                goto L7a3
            L791:
                r6 = r38
                r2 = r39
                r30 = 3
                goto L851
            L799:
                r5 = r37
                java.lang.String r2 = "iframe"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L7a7
            L7a3:
                r6 = r38
                goto L838
            L7a7:
                r6 = r38
                r2 = r39
                r30 = 2
                goto L851
            L7af:
                r5 = r37
                r6 = r38
                boolean r2 = r1.equals(r6)
                if (r2 != 0) goto L7bb
                goto L838
            L7bb:
                r2 = r39
                r30 = 1
                goto L851
            L7c1:
                r5 = r37
                r6 = r38
                java.lang.String r2 = "frameset"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L7cf
                goto L838
            L7cf:
                r2 = r39
                r30 = 0
                goto L851
            L7d5:
                r2 = r36
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L7df
                goto L838
            L7df:
                r2 = r39
                r30 = 24
                goto L851
            L7e5:
                r2 = r35
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L7ee
                goto L838
            L7ee:
                r2 = r39
                r30 = 23
                goto L851
            L7f4:
                r2 = r34
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L7fd
                goto L838
            L7fd:
                r2 = r39
                r30 = 22
                goto L851
            L802:
                r2 = r33
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L80b
                goto L838
            L80b:
                r2 = r39
                r30 = 21
                goto L851
            L810:
                r2 = r32
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L819
                goto L838
            L819:
                r2 = r39
                r30 = 20
                goto L851
            L81e:
                r2 = r29
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L827
                goto L838
            L827:
                r2 = r39
                r30 = 19
                goto L851
            L82c:
                r5 = r37
                r6 = r38
                java.lang.String r2 = "b"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L83b
            L838:
                r2 = r39
                goto L84c
            L83b:
                r2 = r39
                r30 = 11
                goto L851
            L840:
                r5 = r37
                r6 = r38
                r2 = r39
                boolean r10 = r1.equals(r2)
                if (r10 != 0) goto L84f
            L84c:
                r30 = -1
                goto L851
            L84f:
                r30 = 10
            L851:
                r10 = r42
                r12 = r44
                switch(r30) {
                    case 0: goto Lc4e;
                    case 1: goto Lc2f;
                    case 2: goto Lc25;
                    case 3: goto Lc1c;
                    case 4: goto Lc0f;
                    case 5: goto Lbf4;
                    case 6: goto Lbaf;
                    case 7: goto Lba1;
                    case 8: goto Lba1;
                    case 9: goto Lc0f;
                    case 10: goto Lb86;
                    case 11: goto Lba1;
                    case 12: goto Lba1;
                    case 13: goto Lba1;
                    case 14: goto Lba1;
                    case 15: goto Lc1c;
                    case 16: goto Lb33;
                    case 17: goto Lb33;
                    case 18: goto Lba1;
                    case 19: goto Lb0e;
                    case 20: goto Lb0e;
                    case 21: goto Lb0e;
                    case 22: goto Lb0e;
                    case 23: goto Lb0e;
                    case 24: goto Lb0e;
                    case 25: goto Laff;
                    case 26: goto Labb;
                    case 27: goto La7d;
                    case 28: goto La7d;
                    case 29: goto Lba1;
                    case 30: goto Lba1;
                    case 31: goto Lc1c;
                    case 32: goto La64;
                    case 33: goto La60;
                    case 34: goto Lc1c;
                    case 35: goto La4e;
                    case 36: goto Lc1c;
                    case 37: goto L9eb;
                    case 38: goto Lba1;
                    case 39: goto Lba1;
                    case 40: goto L9c5;
                    case 41: goto L97b;
                    case 42: goto La60;
                    case 43: goto L967;
                    case 44: goto La60;
                    case 45: goto Lc1c;
                    case 46: goto L954;
                    case 47: goto L93b;
                    case 48: goto Lba1;
                    case 49: goto L91a;
                    case 50: goto La64;
                    case 51: goto L901;
                    case 52: goto L868;
                    case 53: goto L864;
                    default: goto L858;
                }
            L858:
                r0 = r25
                r13 = r28
                boolean r3 = com.github.catvod.spider.merge.H.h.h(r1)
                if (r3 != 0) goto Lca4
                goto Lcf6
            L864:
                r13 = r28
                goto Lc2b
            L868:
                r13 = r28
                r12.r(r10)
                com.github.catvod.spider.merge.G.k r1 = r44.x()
                if (r1 == 0) goto L875
                goto Lca2
            L875:
                r12.h(r11)
                java.lang.String r1 = "action"
                boolean r2 = r13.t(r1)
                if (r2 == 0) goto L899
                com.github.catvod.spider.merge.G.k r2 = r44.x()
                if (r2 == 0) goto L899
                boolean r4 = r13.t(r1)
                if (r4 == 0) goto L899
                com.github.catvod.spider.merge.G.b r4 = r13.n
                java.lang.String r4 = r4.l(r1)
                com.github.catvod.spider.merge.G.b r2 = r2.e()
                r2.w(r1, r4)
            L899:
                r12.h(r3)
                java.lang.String r1 = "label"
                r12.h(r1)
                java.lang.String r1 = "prompt"
                boolean r1 = r13.t(r1)
                if (r1 == 0) goto L8b2
                com.github.catvod.spider.merge.G.b r1 = r13.n
                java.lang.String r2 = "prompt"
                java.lang.String r1 = r1.l(r2)
                goto L8b4
            L8b2:
                java.lang.String r1 = "This is a searchable index. Enter search keywords: "
            L8b4:
                com.github.catvod.spider.merge.H.i$b r2 = new com.github.catvod.spider.merge.H.i$b
                r2.<init>()
                r2.k(r1)
                r12.e(r2)
                com.github.catvod.spider.merge.G.b r1 = new com.github.catvod.spider.merge.G.b
                r1.<init>()
                boolean r2 = r13.u()
                if (r2 == 0) goto L8ec
                com.github.catvod.spider.merge.G.b r2 = r13.n
                java.util.Iterator r2 = r2.iterator()
            L8d0:
                boolean r4 = r2.hasNext()
                if (r4 == 0) goto L8ec
                java.lang.Object r4 = r2.next()
                com.github.catvod.spider.merge.G.a r4 = (com.github.catvod.spider.merge.G.a) r4
                java.lang.String r5 = r4.a()
                java.lang.String[] r6 = com.github.catvod.spider.merge.H.c.y.n
                boolean r5 = com.github.catvod.spider.merge.F.b.c(r5, r6)
                if (r5 != 0) goto L8d0
                r1.v(r4)
                goto L8d0
            L8ec:
                java.lang.String r2 = "name"
                r1.w(r2, r0)
                r12.g(r1)
                java.lang.String r0 = "label"
                r12.f(r0)
                r12.h(r3)
                r12.f(r11)
                goto Lc40
            L901:
                r0 = r25
                r13 = r28
                boolean r1 = r12.B(r0)
                if (r1 == 0) goto L90e
                r12.f(r0)
            L90e:
                r12.H(r13)
                com.github.catvod.spider.merge.H.k r0 = r12.c
                com.github.catvod.spider.merge.H.l$m0 r1 = com.github.catvod.spider.merge.H.l.g
                r0.v(r1)
                goto Lc40
            L91a:
                r0 = r25
                r13 = r28
                com.github.catvod.spider.merge.G.f r1 = r12.d
                int r1 = r1.C0()
                r2 = 2
                if (r1 == r2) goto L930
                boolean r1 = r12.B(r0)
                if (r1 == 0) goto L930
                r12.f(r0)
            L930:
                r12.H(r13)
                r0 = 0
                r12.s(r0)
                com.github.catvod.spider.merge.H.c$x r0 = com.github.catvod.spider.merge.H.c.i
                goto Lc0d
            L93b:
                r13 = r28
                r44.h0()
                com.github.catvod.spider.merge.G.i r0 = r12.K(r13)
                java.lang.String r1 = "type"
                java.lang.String r0 = r0.d(r1)
                java.lang.String r1 = "hidden"
                boolean r0 = r0.equalsIgnoreCase(r1)
                if (r0 != 0) goto Lc40
                goto Lc49
            L954:
                r13 = r28
                com.github.catvod.spider.merge.G.i r0 = r12.y(r9)
                if (r0 != 0) goto L965
                r13.v(r8)
                boolean r4 = r12.e(r13)
                goto Lcfb
            L965:
                goto Lcf6
            L967:
                r13 = r28
                r44.h0()
                r0 = 0
                boolean r0 = r12.C(r7, r0)
                if (r0 == 0) goto Lba6
                r12.r(r10)
                r12.f(r7)
                goto Lba3
            L97b:
                r13 = r28
                r12.r(r10)
                r1 = r16
                boolean r0 = r12.W(r1)
                if (r0 == 0) goto L98a
                goto Lca2
            L98a:
                java.util.ArrayList<com.github.catvod.spider.merge.G.i> r0 = r12.e
                int r0 = r0.size()
                if (r0 <= 0) goto Lc40
                java.util.ArrayList<com.github.catvod.spider.merge.G.i> r0 = r12.e
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.github.catvod.spider.merge.G.i r0 = (com.github.catvod.spider.merge.G.i) r0
                boolean r1 = r13.u()
                if (r1 == 0) goto Lc40
                com.github.catvod.spider.merge.G.b r1 = r13.n
                java.util.Iterator r1 = r1.iterator()
            L9a7:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto Lc40
                java.lang.Object r2 = r1.next()
                com.github.catvod.spider.merge.G.a r2 = (com.github.catvod.spider.merge.G.a) r2
                java.lang.String r3 = r2.a()
                boolean r3 = r0.o(r3)
                if (r3 != 0) goto L9a7
                com.github.catvod.spider.merge.G.b r3 = r0.e()
                r3.v(r2)
                goto L9a7
            L9c5:
                r1 = r16
                r0 = r25
                r13 = r28
                com.github.catvod.spider.merge.G.k r2 = r44.x()
                if (r2 == 0) goto L9dc
                boolean r1 = r12.W(r1)
                if (r1 != 0) goto L9dc
            L9d7:
                r12.r(r10)
                goto Lca2
            L9dc:
                boolean r0 = r12.B(r0)
                if (r0 == 0) goto L9e5
                r44.q()
            L9e5:
                r0 = 1
                r12.L(r13, r0, r0)
                goto Lc40
            L9eb:
                r1 = r16
                r13 = r28
                r0 = 1
                r12.r(r10)
                java.util.ArrayList<com.github.catvod.spider.merge.G.i> r2 = r12.e
                int r3 = r2.size()
                if (r3 == r0) goto Lca2
                int r3 = r2.size()
                r4 = 2
                if (r3 <= r4) goto La12
                java.lang.Object r2 = r2.get(r0)
                com.github.catvod.spider.merge.G.i r2 = (com.github.catvod.spider.merge.G.i) r2
                java.lang.String r0 = r2.h0()
                boolean r0 = r0.equals(r15)
                if (r0 == 0) goto Lca2
            La12:
                boolean r0 = r12.W(r1)
                if (r0 == 0) goto La1a
                goto Lca2
            La1a:
                r0 = 0
                r12.s(r0)
                boolean r0 = r13.u()
                if (r0 == 0) goto Lc40
                com.github.catvod.spider.merge.G.i r0 = r12.y(r15)
                if (r0 == 0) goto Lc40
                com.github.catvod.spider.merge.G.b r1 = r13.n
                java.util.Iterator r1 = r1.iterator()
            La30:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto Lc40
                java.lang.Object r2 = r1.next()
                com.github.catvod.spider.merge.G.a r2 = (com.github.catvod.spider.merge.G.a) r2
                java.lang.String r3 = r2.a()
                boolean r3 = r0.o(r3)
                if (r3 != 0) goto La30
                com.github.catvod.spider.merge.G.b r3 = r0.e()
                r3.v(r2)
                goto La30
            La4e:
                r0 = r25
                r13 = r28
                boolean r1 = r12.B(r0)
                if (r1 == 0) goto La5b
                r12.f(r0)
            La5b:
                r44.h0()
                goto Lc27
            La60:
                r13 = r28
            La62:
                goto Lcf3
            La64:
                r0 = r25
                r13 = r28
                boolean r1 = r12.B(r0)
                if (r1 == 0) goto La71
                r12.f(r0)
            La71:
                r12.H(r13)
                com.github.catvod.spider.merge.H.a r0 = r12.b
                java.lang.String r1 = "\n"
                r0.C(r1)
                goto Lc49
            La7d:
                r13 = r28
                java.lang.String r0 = "ruby"
                r1 = 0
                boolean r1 = r12.C(r0, r1)
                if (r1 == 0) goto Lc40
                r1 = 0
                r12.v(r1)
                boolean r1 = r12.b(r0)
                if (r1 != 0) goto L965
                r12.r(r10)
                java.util.ArrayList<com.github.catvod.spider.merge.G.i> r1 = r12.e
                int r1 = r1.size()
                r2 = -1
                int r1 = r1 + r2
            La9d:
                if (r1 < 0) goto L965
                java.util.ArrayList<com.github.catvod.spider.merge.G.i> r2 = r12.e
                java.lang.Object r2 = r2.get(r1)
                com.github.catvod.spider.merge.G.i r2 = (com.github.catvod.spider.merge.G.i) r2
                java.lang.String r2 = r2.h0()
                boolean r2 = r2.equals(r0)
                if (r2 == 0) goto Lab3
                goto L965
            Lab3:
                java.util.ArrayList<com.github.catvod.spider.merge.G.i> r2 = r12.e
                r2.remove(r1)
                int r1 = r1 + (-1)
                goto La9d
            Labb:
                r0 = r25
                r13 = r28
                r1 = 0
                r12.s(r1)
                java.util.ArrayList<com.github.catvod.spider.merge.G.i> r1 = r12.e
                int r2 = r1.size()
                r3 = 1
                int r2 = r2 - r3
            Lacb:
                if (r2 <= 0) goto Laf7
                java.lang.Object r3 = r1.get(r2)
                com.github.catvod.spider.merge.G.i r3 = (com.github.catvod.spider.merge.G.i) r3
                java.lang.String r5 = r3.h0()
                boolean r5 = r5.equals(r4)
                if (r5 == 0) goto Lae1
                r12.f(r4)
                goto Laf7
            Lae1:
                boolean r5 = r12.R(r3)
                if (r5 == 0) goto Laf4
                java.lang.String r3 = r3.h0()
                java.lang.String[] r5 = com.github.catvod.spider.merge.H.c.y.j
                boolean r3 = com.github.catvod.spider.merge.F.b.c(r3, r5)
                if (r3 != 0) goto Laf4
                goto Laf7
            Laf4:
                int r2 = r2 + (-1)
                goto Lacb
            Laf7:
                boolean r1 = r12.B(r0)
                if (r1 == 0) goto L965
                goto Lb81
            Laff:
                r0 = r25
                r13 = r28
                boolean r1 = r12.B(r0)
                if (r1 == 0) goto Lc21
                r12.f(r0)
                goto Lc21
            Lb0e:
                r0 = r25
                r13 = r28
                boolean r1 = r12.B(r0)
                if (r1 == 0) goto Lb1b
                r12.f(r0)
            Lb1b:
                com.github.catvod.spider.merge.G.i r0 = r44.a()
                java.lang.String r0 = r0.h0()
                java.lang.String[] r1 = com.github.catvod.spider.merge.H.c.y.i
                boolean r0 = com.github.catvod.spider.merge.F.b.c(r0, r1)
                if (r0 == 0) goto L965
                r12.r(r10)
                r44.Z()
                goto L965
            Lb33:
                r0 = r25
                r13 = r28
                r1 = 0
                r12.s(r1)
                java.util.ArrayList<com.github.catvod.spider.merge.G.i> r1 = r12.e
                int r2 = r1.size()
                r3 = 1
                int r2 = r2 - r3
                if (r2 < r14) goto Lb48
                int r4 = r2 + (-24)
                goto Lb49
            Lb48:
                r4 = 0
            Lb49:
                if (r2 < r4) goto Lb7b
                java.lang.Object r3 = r1.get(r2)
                com.github.catvod.spider.merge.G.i r3 = (com.github.catvod.spider.merge.G.i) r3
                java.lang.String r5 = r3.h0()
                java.lang.String[] r6 = com.github.catvod.spider.merge.H.c.y.k
                boolean r5 = com.github.catvod.spider.merge.F.b.c(r5, r6)
                if (r5 == 0) goto Lb65
                java.lang.String r1 = r3.h0()
                r12.f(r1)
                goto Lb7b
            Lb65:
                boolean r5 = r12.R(r3)
                if (r5 == 0) goto Lb78
                java.lang.String r3 = r3.h0()
                java.lang.String[] r5 = com.github.catvod.spider.merge.H.c.y.j
                boolean r3 = com.github.catvod.spider.merge.F.b.c(r3, r5)
                if (r3 != 0) goto Lb78
                goto Lb7b
            Lb78:
                int r2 = r2 + (-1)
                goto Lb49
            Lb7b:
                boolean r1 = r12.B(r0)
                if (r1 == 0) goto L965
            Lb81:
                r12.f(r0)
                goto L965
            Lb86:
                r13 = r28
                com.github.catvod.spider.merge.G.i r0 = r12.w(r2)
                if (r0 == 0) goto Lba3
                r12.r(r10)
                r12.f(r2)
                com.github.catvod.spider.merge.G.i r0 = r12.y(r2)
                if (r0 == 0) goto Lba3
                r12.i0(r0)
                r12.j0(r0)
                goto Lba3
            Lba1:
                r13 = r28
            Lba3:
                r44.h0()
            Lba6:
                com.github.catvod.spider.merge.G.i r0 = r12.H(r13)
                r12.e0(r0)
                goto Lc40
            Lbaf:
                r13 = r28
                r44.h0()
                r12.H(r13)
                r0 = 0
                r12.s(r0)
                boolean r0 = r13.m
                if (r0 == 0) goto Lbc1
                goto Lc40
            Lbc1:
                com.github.catvod.spider.merge.H.c r0 = r44.q0()
                com.github.catvod.spider.merge.H.c$x r1 = com.github.catvod.spider.merge.H.c.i
                boolean r1 = r0.equals(r1)
                if (r1 != 0) goto Lbf1
                com.github.catvod.spider.merge.H.c$b r1 = com.github.catvod.spider.merge.H.c.k
                boolean r1 = r0.equals(r1)
                if (r1 != 0) goto Lbf1
                com.github.catvod.spider.merge.H.c$d r1 = com.github.catvod.spider.merge.H.c.m
                boolean r1 = r0.equals(r1)
                if (r1 != 0) goto Lbf1
                com.github.catvod.spider.merge.H.c$e r1 = com.github.catvod.spider.merge.H.c.n
                boolean r1 = r0.equals(r1)
                if (r1 != 0) goto Lbf1
                com.github.catvod.spider.merge.H.c$f r1 = com.github.catvod.spider.merge.H.c.o
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto Lbee
                goto Lbf1
            Lbee:
                com.github.catvod.spider.merge.H.c$g r0 = com.github.catvod.spider.merge.H.c.p
                goto Lc0d
            Lbf1:
                com.github.catvod.spider.merge.H.c$h r0 = com.github.catvod.spider.merge.H.c.q
                goto Lc0d
            Lbf4:
                r13 = r28
                r12.H(r13)
                boolean r0 = r13.m
                if (r0 != 0) goto Lc40
                com.github.catvod.spider.merge.H.k r0 = r12.c
                com.github.catvod.spider.merge.H.l$G r1 = com.github.catvod.spider.merge.H.l.c
                r0.v(r1)
                r44.S()
                r0 = 0
                r12.s(r0)
                com.github.catvod.spider.merge.H.c$w r0 = com.github.catvod.spider.merge.H.c.h
            Lc0d:
                goto Lc9e
            Lc0f:
                r13 = r28
                boolean r0 = r12.b(r5)
                if (r0 == 0) goto La62
                r12.f(r5)
                goto La62
            Lc1c:
                r13 = r28
                r44.h0()
            Lc21:
                r12.K(r13)
                goto Lc49
            Lc25:
                r13 = r28
            Lc27:
                r0 = 0
                r12.s(r0)
            Lc2b:
                com.github.catvod.spider.merge.H.c.b(r13, r12)
                goto Lc40
            Lc2f:
                r13 = r28
                boolean r0 = r12.B(r6)
                if (r0 == 0) goto Lc43
                r12.r(r10)
                r12.f(r6)
                r12.e(r13)
            Lc40:
                r4 = 1
                goto Lcfb
            Lc43:
                r44.h0()
                r12.H(r13)
            Lc49:
                r0 = 0
            Lc4a:
                r12.s(r0)
                goto Lc40
            Lc4e:
                r13 = r28
                r12.r(r10)
                java.util.ArrayList<com.github.catvod.spider.merge.G.i> r0 = r12.e
                int r1 = r0.size()
                r2 = 1
                if (r1 == r2) goto Lca2
                int r1 = r0.size()
                r3 = 2
                if (r1 <= r3) goto Lc74
                java.lang.Object r1 = r0.get(r2)
                com.github.catvod.spider.merge.G.i r1 = (com.github.catvod.spider.merge.G.i) r1
                java.lang.String r1 = r1.h0()
                boolean r1 = r1.equals(r15)
                if (r1 != 0) goto Lc74
                goto Lca2
            Lc74:
                boolean r1 = r44.t()
                if (r1 != 0) goto Lc7b
                goto Lca2
            Lc7b:
                java.lang.Object r1 = r0.get(r2)
                com.github.catvod.spider.merge.G.i r1 = (com.github.catvod.spider.merge.G.i) r1
                com.github.catvod.spider.merge.G.i r3 = r1.j0()
                if (r3 == 0) goto Lc8a
                r1.C()
            Lc8a:
                int r1 = r0.size()
                if (r1 <= r2) goto Lc99
                int r1 = r0.size()
                int r1 = r1 - r2
                r0.remove(r1)
                goto Lc8a
            Lc99:
                r12.H(r13)
                com.github.catvod.spider.merge.H.c$l r0 = com.github.catvod.spider.merge.H.c.t
            Lc9e:
                r12.s0(r0)
                goto Lc40
            Lca2:
                r4 = 0
                goto Lcfb
            Lca4:
                java.lang.String[] r3 = com.github.catvod.spider.merge.H.c.y.h
                boolean r3 = com.github.catvod.spider.merge.F.b.c(r1, r3)
                if (r3 == 0) goto Lcb6
                boolean r1 = r12.B(r0)
                if (r1 == 0) goto Lcf6
                r12.f(r0)
                goto Lcf6
            Lcb6:
                java.lang.String[] r0 = com.github.catvod.spider.merge.H.c.y.g
                boolean r0 = com.github.catvod.spider.merge.F.b.c(r1, r0)
                if (r0 == 0) goto Lcc7
                com.github.catvod.spider.merge.H.c$s r0 = com.github.catvod.spider.merge.H.c.d
                r1 = r43
                boolean r4 = r12.d0(r1, r0)
                goto Lcfb
            Lcc7:
                r0 = r1
                java.lang.String[] r1 = com.github.catvod.spider.merge.H.c.y.l
                boolean r1 = com.github.catvod.spider.merge.F.b.c(r0, r1)
                if (r1 == 0) goto Lcdc
                r44.h0()
                r12.H(r13)
                r44.N()
                r0 = 0
                goto Lc4a
            Lcdc:
                java.lang.String[] r1 = com.github.catvod.spider.merge.H.c.y.m
                boolean r1 = com.github.catvod.spider.merge.F.b.c(r0, r1)
                if (r1 == 0) goto Lce9
                r12.K(r13)
                goto Lc40
            Lce9:
                java.lang.String[] r1 = com.github.catvod.spider.merge.H.c.y.o
                boolean r0 = com.github.catvod.spider.merge.F.b.c(r0, r1)
                if (r0 == 0) goto Lcf3
                goto L9d7
            Lcf3:
                r44.h0()
            Lcf6:
                r12.H(r13)
                goto Lc40
            Lcfb:
                return r4
            Lcfc:
                r10 = r0
                r12 = r2
                r12.r(r10)
                r0 = 0
                return r0
        }

        final boolean e(com.github.catvod.spider.merge.H.i r7, com.github.catvod.spider.merge.H.b r8) {
                r6 = this;
                r7.getClass()
                com.github.catvod.spider.merge.H.i$f r7 = (com.github.catvod.spider.merge.H.i.f) r7
                java.lang.String r7 = r7.e
                java.util.ArrayList<com.github.catvod.spider.merge.G.i> r0 = r8.e
                com.github.catvod.spider.merge.G.i r1 = r8.y(r7)
                r2 = 0
                if (r1 != 0) goto L14
                r8.r(r6)
                return r2
            L14:
                int r1 = r0.size()
                r3 = 1
                int r1 = r1 - r3
            L1a:
                if (r1 < 0) goto L49
                java.lang.Object r4 = r0.get(r1)
                com.github.catvod.spider.merge.G.i r4 = (com.github.catvod.spider.merge.G.i) r4
                java.lang.String r5 = r4.h0()
                boolean r5 = r5.equals(r7)
                if (r5 == 0) goto L3c
                r8.u(r7)
                boolean r0 = r8.b(r7)
                if (r0 != 0) goto L38
                r8.r(r6)
            L38:
                r8.a0(r7)
                goto L49
            L3c:
                boolean r4 = r8.R(r4)
                if (r4 == 0) goto L46
                r8.r(r6)
                return r2
            L46:
                int r1 = r1 + (-1)
                goto L1a
            L49:
                return r3
        }
    }

    final enum w extends com.github.catvod.spider.merge.H.c {
        w() {
                r3 = this;
                java.lang.String r0 = "Text"
                r1 = 7
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r2, com.github.catvod.spider.merge.H.b r3) {
                r1 = this;
                boolean r0 = r2.b()
                if (r0 == 0) goto Lc
                com.github.catvod.spider.merge.H.i$b r2 = (com.github.catvod.spider.merge.H.i.b) r2
                r3.I(r2)
                goto L34
            Lc:
                boolean r0 = r2.e()
                if (r0 == 0) goto L24
                r3.r(r1)
                r3.Z()
                com.github.catvod.spider.merge.H.c r0 = r3.Y()
                r3.s0(r0)
                boolean r2 = r3.e(r2)
                return r2
            L24:
                boolean r2 = r2.f()
                if (r2 == 0) goto L34
                r3.Z()
                com.github.catvod.spider.merge.H.c r2 = r3.Y()
                r3.s0(r2)
            L34:
                r2 = 1
                return r2
        }
    }

    final enum x extends com.github.catvod.spider.merge.H.c {
        x() {
                r3 = this;
                java.lang.String r0 = "InTable"
                r1 = 8
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        @Override // com.github.catvod.spider.merge.H.c
        final boolean d(com.github.catvod.spider.merge.H.i r10, com.github.catvod.spider.merge.H.b r11) {
                r9 = this;
                com.github.catvod.spider.merge.H.c$s r0 = com.github.catvod.spider.merge.H.c.d
                boolean r1 = r10.b()
                if (r1 == 0) goto L25
                com.github.catvod.spider.merge.G.i r1 = r11.a()
                java.lang.String r1 = r1.h0()
                java.lang.String[] r2 = com.github.catvod.spider.merge.H.c.y.A
                boolean r1 = com.github.catvod.spider.merge.F.b.c(r1, r2)
                if (r1 == 0) goto L25
                r11.U()
                r11.S()
                com.github.catvod.spider.merge.H.c$a r0 = com.github.catvod.spider.merge.H.c.j
                r11.s0(r0)
                goto La5
            L25:
                boolean r1 = r10.c()
                r2 = 1
                if (r1 == 0) goto L32
                com.github.catvod.spider.merge.H.i$c r10 = (com.github.catvod.spider.merge.H.i.c) r10
                r11.J(r10)
                return r2
            L32:
                boolean r1 = r10.d()
                r3 = 0
                if (r1 == 0) goto L3d
                r11.r(r9)
                return r3
            L3d:
                boolean r1 = r10.g()
                java.lang.String r4 = "template"
                java.lang.String r5 = "table"
                if (r1 == 0) goto L121
                r1 = r10
                com.github.catvod.spider.merge.H.i$g r1 = (com.github.catvod.spider.merge.H.i.g) r1
                java.lang.String r6 = r1.e
                java.lang.String r7 = "caption"
                boolean r7 = r6.equals(r7)
                if (r7 == 0) goto L60
                r11.o()
                r11.N()
                r11.H(r1)
                com.github.catvod.spider.merge.H.c$b r10 = com.github.catvod.spider.merge.H.c.k
                goto L90
            L60:
                java.lang.String r7 = "colgroup"
                boolean r8 = r6.equals(r7)
                if (r8 == 0) goto L71
                r11.o()
                r11.H(r1)
                com.github.catvod.spider.merge.H.c$c r10 = com.github.catvod.spider.merge.H.c.l
                goto L90
            L71:
                java.lang.String r8 = "col"
                boolean r8 = r6.equals(r8)
                if (r8 == 0) goto L80
                r11.o()
                r11.h(r7)
                goto La5
            L80:
                java.lang.String[] r7 = com.github.catvod.spider.merge.H.c.y.s
                boolean r7 = com.github.catvod.spider.merge.F.b.c(r6, r7)
                if (r7 == 0) goto L95
                r11.o()
                r11.H(r1)
                com.github.catvod.spider.merge.H.c$d r10 = com.github.catvod.spider.merge.H.c.m
            L90:
                r11.s0(r10)
                goto L11b
            L95:
                java.lang.String[] r7 = com.github.catvod.spider.merge.H.c.y.t
                boolean r7 = com.github.catvod.spider.merge.F.b.c(r6, r7)
                if (r7 == 0) goto Laa
                r11.o()
                java.lang.String r0 = "tbody"
                r11.h(r0)
            La5:
                boolean r10 = r11.e(r10)
                return r10
            Laa:
                boolean r5 = r6.equals(r5)
                if (r5 == 0) goto Lcc
                r11.r(r9)
                boolean r0 = r11.G(r6)
                if (r0 != 0) goto Lba
                return r3
            Lba:
                r11.a0(r6)
                boolean r0 = r11.m0()
                if (r0 != 0) goto Lc7
                r11.H(r1)
                return r2
            Lc7:
                boolean r10 = r11.e(r10)
                return r10
            Lcc:
                java.lang.String[] r5 = com.github.catvod.spider.merge.H.c.y.u
                boolean r5 = com.github.catvod.spider.merge.F.b.c(r6, r5)
                if (r5 == 0) goto Ld9
                boolean r10 = r11.d0(r10, r0)
                return r10
            Ld9:
                java.lang.String r0 = "input"
                boolean r0 = r6.equals(r0)
                if (r0 == 0) goto L100
                boolean r0 = r1.u()
                if (r0 == 0) goto Lfc
                com.github.catvod.spider.merge.G.b r0 = r1.n
                java.lang.String r3 = "type"
                java.lang.String r0 = r0.l(r3)
                java.lang.String r3 = "hidden"
                boolean r0 = r0.equalsIgnoreCase(r3)
                if (r0 != 0) goto Lf8
                goto Lfc
            Lf8:
                r11.K(r1)
                goto L11b
            Lfc:
                r9.e(r10, r11)
                return r2
            L100:
                java.lang.String r0 = "form"
                boolean r0 = r6.equals(r0)
                if (r0 == 0) goto L11d
                r11.r(r9)
                com.github.catvod.spider.merge.G.k r10 = r11.x()
                if (r10 != 0) goto L11c
                boolean r10 = r11.W(r4)
                if (r10 == 0) goto L118
                goto L11c
            L118:
                r11.L(r1, r3, r3)
            L11b:
                return r2
            L11c:
                return r3
            L11d:
                r9.e(r10, r11)
                return r2
            L121:
                boolean r1 = r10.f()
                if (r1 == 0) goto L15d
                r1 = r10
                com.github.catvod.spider.merge.H.i$f r1 = (com.github.catvod.spider.merge.H.i.f) r1
                java.lang.String r1 = r1.e
                boolean r6 = r1.equals(r5)
                if (r6 == 0) goto L143
                boolean r10 = r11.G(r1)
                if (r10 != 0) goto L13c
                r11.r(r9)
                return r3
            L13c:
                r11.a0(r5)
                r11.m0()
                goto L158
            L143:
                java.lang.String[] r5 = com.github.catvod.spider.merge.H.c.y.z
                boolean r5 = com.github.catvod.spider.merge.F.b.c(r1, r5)
                if (r5 == 0) goto L14f
                r11.r(r9)
                return r3
            L14f:
                boolean r1 = r1.equals(r4)
                if (r1 == 0) goto L159
                r11.d0(r10, r0)
            L158:
                return r2
            L159:
                r9.e(r10, r11)
                return r2
            L15d:
                boolean r0 = r10.e()
                if (r0 == 0) goto L16f
                java.lang.String r10 = "html"
                boolean r10 = r11.b(r10)
                if (r10 == 0) goto L16e
                r11.r(r9)
            L16e:
                return r2
            L16f:
                r9.e(r10, r11)
                return r2
        }

        final void e(com.github.catvod.spider.merge.H.i r2, com.github.catvod.spider.merge.H.b r3) {
                r1 = this;
                r3.r(r1)
                r0 = 1
                r3.o0(r0)
                com.github.catvod.spider.merge.H.c$v r0 = com.github.catvod.spider.merge.H.c.g
                r3.d0(r2, r0)
                r2 = 0
                r3.o0(r2)
                return
        }
    }

    static final class y {
        static final java.lang.String[] A = null;
        static final java.lang.String[] B = null;
        static final java.lang.String[] C = null;
        static final java.lang.String[] D = null;
        static final java.lang.String[] E = null;
        static final java.lang.String[] F = null;
        static final java.lang.String[] G = null;
        static final java.lang.String[] H = null;
        static final java.lang.String[] I = null;
        static final java.lang.String[] J = null;
        static final java.lang.String[] K = null;
        static final java.lang.String[] L = null;
        static final java.lang.String[] a = null;
        static final java.lang.String[] b = null;
        static final java.lang.String[] c = null;
        static final java.lang.String[] d = null;
        static final java.lang.String[] e = null;
        static final java.lang.String[] f = null;
        static final java.lang.String[] g = null;
        static final java.lang.String[] h = null;
        static final java.lang.String[] i = null;
        static final java.lang.String[] j = null;
        static final java.lang.String[] k = null;
        static final java.lang.String[] l = null;
        static final java.lang.String[] m = null;
        static final java.lang.String[] n = null;
        static final java.lang.String[] o = null;
        static final java.lang.String[] p = null;
        static final java.lang.String[] q = null;
        static final java.lang.String[] r = null;
        static final java.lang.String[] s = null;
        static final java.lang.String[] t = null;
        static final java.lang.String[] u = null;
        static final java.lang.String[] v = null;
        static final java.lang.String[] w = null;
        static final java.lang.String[] x = null;
        static final java.lang.String[] y = null;
        static final java.lang.String[] z = null;

        static {
                r0 = 5
                java.lang.String[] r1 = new java.lang.String[r0]
                java.lang.String r2 = "base"
                r3 = 0
                r1[r3] = r2
                java.lang.String r2 = "basefont"
                r4 = 1
                r1[r4] = r2
                java.lang.String r2 = "bgsound"
                r5 = 2
                r1[r5] = r2
                java.lang.String r2 = "command"
                r6 = 3
                r1[r6] = r2
                java.lang.String r2 = "link"
                r7 = 4
                r1[r7] = r2
                com.github.catvod.spider.merge.H.c.y.a = r1
                java.lang.String[] r1 = new java.lang.String[r5]
                java.lang.String r2 = "noframes"
                r1[r3] = r2
                java.lang.String r2 = "style"
                r1[r4] = r2
                com.github.catvod.spider.merge.H.c.y.b = r1
                java.lang.String[] r1 = new java.lang.String[r6]
                java.lang.String r2 = "body"
                r1[r3] = r2
                java.lang.String r8 = "br"
                r1[r4] = r8
                java.lang.String r8 = "html"
                r1[r5] = r8
                com.github.catvod.spider.merge.H.c.y.c = r1
                java.lang.String[] r1 = new java.lang.String[r6]
                r1[r3] = r2
                java.lang.String r9 = "br"
                r1[r4] = r9
                r1[r5] = r8
                com.github.catvod.spider.merge.H.c.y.d = r1
                java.lang.String[] r1 = new java.lang.String[r7]
                r1[r3] = r2
                java.lang.String r9 = "br"
                r1[r4] = r9
                java.lang.String r9 = "head"
                r1[r5] = r9
                r1[r6] = r8
                com.github.catvod.spider.merge.H.c.y.e = r1
                r1 = 6
                java.lang.String[] r9 = new java.lang.String[r1]
                java.lang.String r10 = "basefont"
                r9[r3] = r10
                java.lang.String r10 = "bgsound"
                r9[r4] = r10
                java.lang.String r10 = "link"
                r9[r5] = r10
                java.lang.String r10 = "meta"
                r9[r6] = r10
                java.lang.String r10 = "noframes"
                r9[r7] = r10
                java.lang.String r10 = "style"
                r9[r0] = r10
                com.github.catvod.spider.merge.H.c.y.f = r9
                r9 = 11
                java.lang.String[] r9 = new java.lang.String[r9]
                java.lang.String r10 = "base"
                r9[r3] = r10
                java.lang.String r10 = "basefont"
                r9[r4] = r10
                java.lang.String r10 = "bgsound"
                r9[r5] = r10
                java.lang.String r10 = "command"
                r9[r6] = r10
                java.lang.String r10 = "link"
                r9[r7] = r10
                java.lang.String r10 = "meta"
                r9[r0] = r10
                java.lang.String r10 = "noframes"
                r9[r1] = r10
                java.lang.String r10 = "script"
                r11 = 7
                r9[r11] = r10
                java.lang.String r10 = "style"
                r12 = 8
                r9[r12] = r10
                java.lang.String r10 = "template"
                r13 = 9
                r9[r13] = r10
                java.lang.String r10 = "title"
                r14 = 10
                r9[r14] = r10
                com.github.catvod.spider.merge.H.c.y.g = r9
                r9 = 22
                java.lang.String[] r9 = new java.lang.String[r9]
                java.lang.String r10 = "address"
                r9[r3] = r10
                java.lang.String r10 = "article"
                r9[r4] = r10
                java.lang.String r10 = "aside"
                r9[r5] = r10
                java.lang.String r10 = "blockquote"
                r9[r6] = r10
                java.lang.String r10 = "center"
                r9[r7] = r10
                java.lang.String r10 = "details"
                r9[r0] = r10
                java.lang.String r10 = "dir"
                r9[r1] = r10
                java.lang.String r10 = "div"
                r9[r11] = r10
                java.lang.String r10 = "dl"
                r9[r12] = r10
                java.lang.String r10 = "fieldset"
                r9[r13] = r10
                java.lang.String r10 = "figcaption"
                r9[r14] = r10
                r10 = 11
                java.lang.String r15 = "figure"
                r9[r10] = r15
                r10 = 12
                java.lang.String r15 = "footer"
                r9[r10] = r15
                r10 = 13
                java.lang.String r15 = "header"
                r9[r10] = r15
                r10 = 14
                java.lang.String r15 = "hgroup"
                r9[r10] = r15
                r10 = 15
                java.lang.String r15 = "menu"
                r9[r10] = r15
                r10 = 16
                java.lang.String r15 = "nav"
                r9[r10] = r15
                r10 = 17
                java.lang.String r15 = "ol"
                r9[r10] = r15
                r10 = 18
                java.lang.String r15 = "p"
                r9[r10] = r15
                r10 = 19
                java.lang.String r15 = "section"
                r9[r10] = r15
                r10 = 20
                java.lang.String r15 = "summary"
                r9[r10] = r15
                r10 = 21
                java.lang.String r15 = "ul"
                r9[r10] = r15
                com.github.catvod.spider.merge.H.c.y.h = r9
                java.lang.String[] r9 = new java.lang.String[r1]
                java.lang.String r10 = "h1"
                r9[r3] = r10
                java.lang.String r10 = "h2"
                r9[r4] = r10
                java.lang.String r10 = "h3"
                r9[r5] = r10
                java.lang.String r10 = "h4"
                r9[r6] = r10
                java.lang.String r10 = "h5"
                r9[r7] = r10
                java.lang.String r10 = "h6"
                r9[r0] = r10
                com.github.catvod.spider.merge.H.c.y.i = r9
                java.lang.String[] r9 = new java.lang.String[r6]
                java.lang.String r10 = "address"
                r9[r3] = r10
                java.lang.String r10 = "div"
                r9[r4] = r10
                java.lang.String r10 = "p"
                r9[r5] = r10
                com.github.catvod.spider.merge.H.c.y.j = r9
                java.lang.String[] r9 = new java.lang.String[r5]
                java.lang.String r10 = "dd"
                r9[r3] = r10
                java.lang.String r10 = "dt"
                r9[r4] = r10
                com.github.catvod.spider.merge.H.c.y.k = r9
                java.lang.String[] r9 = new java.lang.String[r6]
                java.lang.String r10 = "applet"
                r9[r3] = r10
                java.lang.String r10 = "marquee"
                r9[r4] = r10
                java.lang.String r10 = "object"
                r9[r5] = r10
                com.github.catvod.spider.merge.H.c.y.l = r9
                java.lang.String[] r9 = new java.lang.String[r6]
                java.lang.String r10 = "param"
                r9[r3] = r10
                java.lang.String r10 = "source"
                r9[r4] = r10
                java.lang.String r10 = "track"
                r9[r5] = r10
                com.github.catvod.spider.merge.H.c.y.m = r9
                java.lang.String[] r9 = new java.lang.String[r6]
                java.lang.String r10 = "action"
                r9[r3] = r10
                java.lang.String r10 = "name"
                r9[r4] = r10
                java.lang.String r10 = "prompt"
                r9[r5] = r10
                com.github.catvod.spider.merge.H.c.y.n = r9
                r9 = 11
                java.lang.String[] r9 = new java.lang.String[r9]
                java.lang.String r10 = "caption"
                r9[r3] = r10
                java.lang.String r15 = "col"
                r9[r4] = r15
                java.lang.String r16 = "colgroup"
                r9[r5] = r16
                java.lang.String r17 = "frame"
                r9[r6] = r17
                java.lang.String r17 = "head"
                r9[r7] = r17
                java.lang.String r17 = "tbody"
                r9[r0] = r17
                java.lang.String r18 = "td"
                r9[r1] = r18
                java.lang.String r19 = "tfoot"
                r9[r11] = r19
                java.lang.String r20 = "th"
                r9[r12] = r20
                java.lang.String r21 = "thead"
                r9[r13] = r21
                java.lang.String r22 = "tr"
                r9[r14] = r22
                com.github.catvod.spider.merge.H.c.y.o = r9
                r9 = 24
                java.lang.String[] r9 = new java.lang.String[r9]
                java.lang.String r23 = "address"
                r9[r3] = r23
                java.lang.String r23 = "article"
                r9[r4] = r23
                java.lang.String r23 = "aside"
                r9[r5] = r23
                java.lang.String r23 = "blockquote"
                r9[r6] = r23
                java.lang.String r23 = "button"
                r9[r7] = r23
                java.lang.String r23 = "center"
                r9[r0] = r23
                java.lang.String r23 = "details"
                r9[r1] = r23
                java.lang.String r23 = "dir"
                r9[r11] = r23
                java.lang.String r23 = "div"
                r9[r12] = r23
                java.lang.String r23 = "dl"
                r9[r13] = r23
                java.lang.String r23 = "fieldset"
                r9[r14] = r23
                r23 = 11
                java.lang.String r24 = "figcaption"
                r9[r23] = r24
                r23 = 12
                java.lang.String r24 = "figure"
                r9[r23] = r24
                r23 = 13
                java.lang.String r24 = "footer"
                r9[r23] = r24
                r23 = 14
                java.lang.String r24 = "header"
                r9[r23] = r24
                r23 = 15
                java.lang.String r24 = "hgroup"
                r9[r23] = r24
                r23 = 16
                java.lang.String r24 = "listing"
                r9[r23] = r24
                r23 = 17
                java.lang.String r24 = "menu"
                r9[r23] = r24
                r23 = 18
                java.lang.String r24 = "nav"
                r9[r23] = r24
                r23 = 19
                java.lang.String r24 = "ol"
                r9[r23] = r24
                r23 = 20
                java.lang.String r24 = "pre"
                r9[r23] = r24
                r23 = 21
                java.lang.String r24 = "section"
                r9[r23] = r24
                r23 = 22
                java.lang.String r24 = "summary"
                r9[r23] = r24
                r23 = 23
                java.lang.String r24 = "ul"
                r9[r23] = r24
                com.github.catvod.spider.merge.H.c.y.p = r9
                r9 = 14
                java.lang.String[] r9 = new java.lang.String[r9]
                java.lang.String r23 = "a"
                r9[r3] = r23
                java.lang.String r23 = "b"
                r9[r4] = r23
                java.lang.String r23 = "big"
                r9[r5] = r23
                java.lang.String r23 = "code"
                r9[r6] = r23
                java.lang.String r23 = "em"
                r9[r7] = r23
                java.lang.String r23 = "font"
                r9[r0] = r23
                java.lang.String r23 = "i"
                r9[r1] = r23
                java.lang.String r23 = "nobr"
                r9[r11] = r23
                java.lang.String r23 = "s"
                r9[r12] = r23
                java.lang.String r23 = "small"
                r9[r13] = r23
                java.lang.String r23 = "strike"
                r9[r14] = r23
                r23 = 11
                java.lang.String r24 = "strong"
                r9[r23] = r24
                r23 = 12
                java.lang.String r24 = "tt"
                r9[r23] = r24
                r23 = 13
                java.lang.String r24 = "u"
                r9[r23] = r24
                com.github.catvod.spider.merge.H.c.y.q = r9
                java.lang.String[] r9 = new java.lang.String[r0]
                java.lang.String r23 = "table"
                r9[r3] = r23
                r9[r4] = r17
                r9[r5] = r19
                r9[r6] = r21
                r9[r7] = r22
                com.github.catvod.spider.merge.H.c.y.r = r9
                java.lang.String[] r9 = new java.lang.String[r6]
                r9[r3] = r17
                r9[r4] = r19
                r9[r5] = r21
                com.github.catvod.spider.merge.H.c.y.s = r9
                java.lang.String[] r9 = new java.lang.String[r6]
                r9[r3] = r18
                r9[r4] = r20
                r9[r5] = r22
                com.github.catvod.spider.merge.H.c.y.t = r9
                java.lang.String[] r9 = new java.lang.String[r6]
                java.lang.String r23 = "script"
                r9[r3] = r23
                java.lang.String r23 = "style"
                r9[r4] = r23
                java.lang.String r23 = "template"
                r9[r5] = r23
                com.github.catvod.spider.merge.H.c.y.u = r9
                java.lang.String[] r9 = new java.lang.String[r5]
                r9[r3] = r18
                r9[r4] = r20
                com.github.catvod.spider.merge.H.c.y.v = r9
                java.lang.String[] r9 = new java.lang.String[r0]
                r9[r3] = r2
                r9[r4] = r10
                r9[r5] = r15
                r9[r6] = r16
                r9[r7] = r8
                com.github.catvod.spider.merge.H.c.y.w = r9
                java.lang.String[] r9 = new java.lang.String[r0]
                java.lang.String r23 = "table"
                r9[r3] = r23
                r9[r4] = r17
                r9[r5] = r19
                r9[r6] = r21
                r9[r7] = r22
                com.github.catvod.spider.merge.H.c.y.x = r9
                java.lang.String[] r9 = new java.lang.String[r13]
                r9[r3] = r10
                r9[r4] = r15
                r9[r5] = r16
                r9[r6] = r17
                r9[r7] = r18
                r9[r0] = r19
                r9[r1] = r20
                r9[r11] = r21
                r9[r12] = r22
                com.github.catvod.spider.merge.H.c.y.y = r9
                r9 = 11
                java.lang.String[] r9 = new java.lang.String[r9]
                r9[r3] = r2
                r9[r4] = r10
                r9[r5] = r15
                r9[r6] = r16
                r9[r7] = r8
                r9[r0] = r17
                r9[r1] = r18
                r9[r11] = r19
                r9[r12] = r20
                r9[r13] = r21
                r9[r14] = r22
                com.github.catvod.spider.merge.H.c.y.z = r9
                java.lang.String[] r9 = new java.lang.String[r0]
                java.lang.String r23 = "table"
                r9[r3] = r23
                r9[r4] = r17
                r9[r5] = r19
                r9[r6] = r21
                r9[r7] = r22
                com.github.catvod.spider.merge.H.c.y.A = r9
                java.lang.String[] r9 = new java.lang.String[r1]
                r9[r3] = r10
                r9[r4] = r15
                r9[r5] = r16
                r9[r6] = r17
                r9[r7] = r19
                r9[r0] = r21
                com.github.catvod.spider.merge.H.c.y.B = r9
                java.lang.String[] r9 = new java.lang.String[r12]
                r9[r3] = r2
                r9[r4] = r10
                r9[r5] = r15
                r9[r6] = r16
                r9[r7] = r8
                r9[r0] = r18
                r9[r1] = r20
                r9[r11] = r22
                com.github.catvod.spider.merge.H.c.y.C = r9
                java.lang.String[] r9 = new java.lang.String[r11]
                r9[r3] = r10
                r9[r4] = r15
                r9[r5] = r16
                r9[r6] = r17
                r9[r7] = r19
                r9[r0] = r21
                r9[r1] = r22
                com.github.catvod.spider.merge.H.c.y.D = r9
                java.lang.String[] r9 = new java.lang.String[r11]
                r9[r3] = r2
                r9[r4] = r10
                r9[r5] = r15
                r9[r6] = r16
                r9[r7] = r8
                r9[r0] = r18
                r9[r1] = r20
                com.github.catvod.spider.merge.H.c.y.E = r9
                java.lang.String[] r9 = new java.lang.String[r6]
                java.lang.String r23 = "input"
                r9[r3] = r23
                java.lang.String r23 = "keygen"
                r9[r4] = r23
                java.lang.String r23 = "textarea"
                r9[r5] = r23
                com.github.catvod.spider.merge.H.c.y.F = r9
                java.lang.String[] r9 = new java.lang.String[r12]
                r9[r3] = r10
                java.lang.String r23 = "table"
                r9[r4] = r23
                r9[r5] = r17
                r9[r6] = r18
                r9[r7] = r19
                r9[r0] = r20
                r9[r1] = r21
                r9[r11] = r22
                com.github.catvod.spider.merge.H.c.y.G = r9
                java.lang.String[] r9 = new java.lang.String[r6]
                r9[r3] = r17
                r9[r4] = r19
                r9[r5] = r21
                com.github.catvod.spider.merge.H.c.y.H = r9
                java.lang.String[] r9 = new java.lang.String[r5]
                java.lang.String r23 = "head"
                r9[r3] = r23
                java.lang.String r23 = "noscript"
                r9[r4] = r23
                com.github.catvod.spider.merge.H.c.y.I = r9
                java.lang.String[] r9 = new java.lang.String[r14]
                r9[r3] = r2
                r9[r4] = r15
                r9[r5] = r16
                r9[r6] = r8
                r9[r7] = r17
                r9[r0] = r18
                r9[r1] = r19
                r9[r11] = r20
                r9[r12] = r21
                r9[r13] = r22
                com.github.catvod.spider.merge.H.c.y.J = r9
                java.lang.String[] r2 = new java.lang.String[r14]
                java.lang.String r8 = "base"
                r2[r3] = r8
                java.lang.String r8 = "basefont"
                r2[r4] = r8
                java.lang.String r8 = "bgsound"
                r2[r5] = r8
                java.lang.String r8 = "link"
                r2[r6] = r8
                java.lang.String r8 = "meta"
                r2[r7] = r8
                java.lang.String r8 = "noframes"
                r2[r0] = r8
                java.lang.String r8 = "script"
                r2[r1] = r8
                java.lang.String r1 = "style"
                r2[r11] = r1
                java.lang.String r1 = "template"
                r2[r12] = r1
                java.lang.String r1 = "title"
                r2[r13] = r1
                com.github.catvod.spider.merge.H.c.y.K = r2
                java.lang.String[] r0 = new java.lang.String[r0]
                r0[r3] = r10
                r0[r4] = r16
                r0[r5] = r17
                r0[r6] = r19
                r0[r7] = r21
                com.github.catvod.spider.merge.H.c.y.L = r0
                return
        }
    }

    static {
            com.github.catvod.spider.merge.H.c$k r0 = new com.github.catvod.spider.merge.H.c$k
            r0.<init>()
            com.github.catvod.spider.merge.H.c.a = r0
            com.github.catvod.spider.merge.H.c$q r1 = new com.github.catvod.spider.merge.H.c$q
            r1.<init>()
            com.github.catvod.spider.merge.H.c.b = r1
            com.github.catvod.spider.merge.H.c$r r2 = new com.github.catvod.spider.merge.H.c$r
            r2.<init>()
            com.github.catvod.spider.merge.H.c.c = r2
            com.github.catvod.spider.merge.H.c$s r3 = new com.github.catvod.spider.merge.H.c$s
            r3.<init>()
            com.github.catvod.spider.merge.H.c.d = r3
            com.github.catvod.spider.merge.H.c$t r4 = new com.github.catvod.spider.merge.H.c$t
            r4.<init>()
            com.github.catvod.spider.merge.H.c.e = r4
            com.github.catvod.spider.merge.H.c$u r5 = new com.github.catvod.spider.merge.H.c$u
            r5.<init>()
            com.github.catvod.spider.merge.H.c.f = r5
            com.github.catvod.spider.merge.H.c$v r6 = new com.github.catvod.spider.merge.H.c$v
            r6.<init>()
            com.github.catvod.spider.merge.H.c.g = r6
            com.github.catvod.spider.merge.H.c$w r7 = new com.github.catvod.spider.merge.H.c$w
            r7.<init>()
            com.github.catvod.spider.merge.H.c.h = r7
            com.github.catvod.spider.merge.H.c$x r8 = new com.github.catvod.spider.merge.H.c$x
            r8.<init>()
            com.github.catvod.spider.merge.H.c.i = r8
            com.github.catvod.spider.merge.H.c$a r9 = new com.github.catvod.spider.merge.H.c$a
            r9.<init>()
            com.github.catvod.spider.merge.H.c.j = r9
            com.github.catvod.spider.merge.H.c$b r10 = new com.github.catvod.spider.merge.H.c$b
            r10.<init>()
            com.github.catvod.spider.merge.H.c.k = r10
            com.github.catvod.spider.merge.H.c$c r11 = new com.github.catvod.spider.merge.H.c$c
            r11.<init>()
            com.github.catvod.spider.merge.H.c.l = r11
            com.github.catvod.spider.merge.H.c$d r12 = new com.github.catvod.spider.merge.H.c$d
            r12.<init>()
            com.github.catvod.spider.merge.H.c.m = r12
            com.github.catvod.spider.merge.H.c$e r13 = new com.github.catvod.spider.merge.H.c$e
            r13.<init>()
            com.github.catvod.spider.merge.H.c.n = r13
            com.github.catvod.spider.merge.H.c$f r14 = new com.github.catvod.spider.merge.H.c$f
            r14.<init>()
            com.github.catvod.spider.merge.H.c.o = r14
            com.github.catvod.spider.merge.H.c$g r15 = new com.github.catvod.spider.merge.H.c$g
            r15.<init>()
            com.github.catvod.spider.merge.H.c.p = r15
            com.github.catvod.spider.merge.H.c$h r16 = new com.github.catvod.spider.merge.H.c$h
            r16.<init>()
            com.github.catvod.spider.merge.H.c.q = r16
            com.github.catvod.spider.merge.H.c$i r17 = new com.github.catvod.spider.merge.H.c$i
            r17.<init>()
            com.github.catvod.spider.merge.H.c.r = r17
            com.github.catvod.spider.merge.H.c$j r18 = new com.github.catvod.spider.merge.H.c$j
            r18.<init>()
            com.github.catvod.spider.merge.H.c.s = r18
            com.github.catvod.spider.merge.H.c$l r19 = new com.github.catvod.spider.merge.H.c$l
            r19.<init>()
            com.github.catvod.spider.merge.H.c.t = r19
            com.github.catvod.spider.merge.H.c$m r20 = new com.github.catvod.spider.merge.H.c$m
            r20.<init>()
            com.github.catvod.spider.merge.H.c.u = r20
            com.github.catvod.spider.merge.H.c$n r21 = new com.github.catvod.spider.merge.H.c$n
            r21.<init>()
            com.github.catvod.spider.merge.H.c.v = r21
            com.github.catvod.spider.merge.H.c$o r22 = new com.github.catvod.spider.merge.H.c$o
            r22.<init>()
            com.github.catvod.spider.merge.H.c.w = r22
            com.github.catvod.spider.merge.H.c$p r23 = new com.github.catvod.spider.merge.H.c$p
            r23.<init>()
            com.github.catvod.spider.merge.H.c.x = r23
            r24 = r15
            r15 = 24
            com.github.catvod.spider.merge.H.c[] r15 = new com.github.catvod.spider.merge.H.c[r15]
            r25 = 0
            r15[r25] = r0
            r0 = 1
            r15[r0] = r1
            r0 = 2
            r15[r0] = r2
            r0 = 3
            r15[r0] = r3
            r0 = 4
            r15[r0] = r4
            r0 = 5
            r15[r0] = r5
            r0 = 6
            r15[r0] = r6
            r0 = 7
            r15[r0] = r7
            r0 = 8
            r15[r0] = r8
            r0 = 9
            r15[r0] = r9
            r0 = 10
            r15[r0] = r10
            r0 = 11
            r15[r0] = r11
            r0 = 12
            r15[r0] = r12
            r0 = 13
            r15[r0] = r13
            r0 = 14
            r15[r0] = r14
            r0 = 15
            r15[r0] = r24
            r0 = 16
            r15[r0] = r16
            r0 = 17
            r15[r0] = r17
            r0 = 18
            r15[r0] = r18
            r0 = 19
            r15[r0] = r19
            r0 = 20
            r15[r0] = r20
            r0 = 21
            r15[r0] = r21
            r0 = 22
            r15[r0] = r22
            r0 = 23
            r15[r0] = r23
            com.github.catvod.spider.merge.H.c.z = r15
            java.lang.String r0 = java.lang.String.valueOf(r25)
            com.github.catvod.spider.merge.H.c.y = r0
            return
    }

    c(java.lang.String r1, int r2, com.github.catvod.spider.merge.H.c.k r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    static boolean a(com.github.catvod.spider.merge.H.i r1) {
            boolean r0 = r1.b()
            if (r0 == 0) goto L11
            com.github.catvod.spider.merge.H.i$b r1 = (com.github.catvod.spider.merge.H.i.b) r1
            java.lang.String r1 = r1.l()
            boolean r1 = com.github.catvod.spider.merge.F.b.d(r1)
            goto L12
        L11:
            r1 = 0
        L12:
            return r1
    }

    static void b(com.github.catvod.spider.merge.H.i.g r2, com.github.catvod.spider.merge.H.b r3) {
            com.github.catvod.spider.merge.H.k r0 = r3.c
            com.github.catvod.spider.merge.H.l$c0 r1 = com.github.catvod.spider.merge.H.l.e
            r0.v(r1)
            r3.S()
            com.github.catvod.spider.merge.H.c$w r0 = com.github.catvod.spider.merge.H.c.h
            r3.s0(r0)
            r3.H(r2)
            return
    }

    static /* synthetic */ java.lang.String c() {
            java.lang.String r0 = com.github.catvod.spider.merge.H.c.y
            return r0
    }

    public static com.github.catvod.spider.merge.H.c valueOf(java.lang.String r1) {
            java.lang.Class<com.github.catvod.spider.merge.H.c> r0 = com.github.catvod.spider.merge.H.c.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.github.catvod.spider.merge.H.c r1 = (com.github.catvod.spider.merge.H.c) r1
            return r1
    }

    public static com.github.catvod.spider.merge.H.c[] values() {
            com.github.catvod.spider.merge.H.c[] r0 = com.github.catvod.spider.merge.H.c.z
            java.lang.Object r0 = r0.clone()
            com.github.catvod.spider.merge.H.c[] r0 = (com.github.catvod.spider.merge.H.c[]) r0
            return r0
    }

    abstract boolean d(com.github.catvod.spider.merge.H.i r1, com.github.catvod.spider.merge.H.b r2);
}
