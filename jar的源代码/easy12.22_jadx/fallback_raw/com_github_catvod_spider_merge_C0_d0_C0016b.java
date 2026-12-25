package com.github.catvod.spider.merge.C0.d0;

/* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0016b extends com.github.catvod.spider.merge.C0.d0.i1 {
    static final java.lang.String[] A = null;
    static final java.lang.String[] B = null;
    static final java.lang.String[] v = null;
    static final java.lang.String[] w = null;
    static final java.lang.String[] x = null;
    static final java.lang.String[] y = null;
    static final java.lang.String[] z = null;
    private com.github.catvod.spider.merge.C0.d0.A k;
    private com.github.catvod.spider.merge.C0.d0.A l;
    private boolean m;
    private com.github.catvod.spider.merge.C0.c0.l n;
    private com.github.catvod.spider.merge.C0.c0.o o;
    private java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> p;
    private java.util.List<java.lang.String> q;
    private com.github.catvod.spider.merge.C0.d0.L r;
    private boolean s;
    private boolean t;
    private java.lang.String[] u;

    static {
            r7 = 4
            r6 = 3
            r5 = 2
            r4 = 1
            r3 = 0
            r0 = 8
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.String r1 = "applet"
            r0[r3] = r1
            java.lang.String r1 = "caption"
            r0[r4] = r1
            java.lang.String r1 = "html"
            r0[r5] = r1
            java.lang.String r1 = "marquee"
            r0[r6] = r1
            java.lang.String r1 = "object"
            r0[r7] = r1
            r1 = 5
            java.lang.String r2 = "table"
            r0[r1] = r2
            r1 = 6
            java.lang.String r2 = "td"
            r0[r1] = r2
            r1 = 7
            java.lang.String r2 = "th"
            r0[r1] = r2
            com.github.catvod.spider.merge.C0.d0.C0016b.v = r0
            java.lang.String[] r0 = new java.lang.String[r5]
            java.lang.String r1 = "ol"
            r0[r3] = r1
            java.lang.String r1 = "ul"
            r0[r4] = r1
            com.github.catvod.spider.merge.C0.d0.C0016b.w = r0
            java.lang.String[] r0 = new java.lang.String[r4]
            java.lang.String r1 = "button"
            r0[r3] = r1
            com.github.catvod.spider.merge.C0.d0.C0016b.x = r0
            java.lang.String[] r0 = new java.lang.String[r5]
            java.lang.String r1 = "html"
            r0[r3] = r1
            java.lang.String r1 = "table"
            r0[r4] = r1
            com.github.catvod.spider.merge.C0.d0.C0016b.y = r0
            java.lang.String[] r0 = new java.lang.String[r5]
            java.lang.String r1 = "optgroup"
            r0[r3] = r1
            java.lang.String r1 = "option"
            r0[r4] = r1
            com.github.catvod.spider.merge.C0.d0.C0016b.z = r0
            r0 = 8
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.String r1 = "dd"
            r0[r3] = r1
            java.lang.String r1 = "dt"
            r0[r4] = r1
            java.lang.String r1 = "li"
            r0[r5] = r1
            java.lang.String r1 = "optgroup"
            r0[r6] = r1
            java.lang.String r1 = "option"
            r0[r7] = r1
            r1 = 5
            java.lang.String r2 = "p"
            r0[r1] = r2
            r1 = 6
            java.lang.String r2 = "rp"
            r0[r1] = r2
            r1 = 7
            java.lang.String r2 = "rt"
            r0[r1] = r2
            com.github.catvod.spider.merge.C0.d0.C0016b.A = r0
            r0 = 79
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.String r1 = "address"
            r0[r3] = r1
            java.lang.String r1 = "applet"
            r0[r4] = r1
            java.lang.String r1 = "area"
            r0[r5] = r1
            java.lang.String r1 = "article"
            r0[r6] = r1
            java.lang.String r1 = "aside"
            r0[r7] = r1
            r1 = 5
            java.lang.String r2 = "base"
            r0[r1] = r2
            r1 = 6
            java.lang.String r2 = "basefont"
            r0[r1] = r2
            r1 = 7
            java.lang.String r2 = "bgsound"
            r0[r1] = r2
            r1 = 8
            java.lang.String r2 = "blockquote"
            r0[r1] = r2
            r1 = 9
            java.lang.String r2 = "body"
            r0[r1] = r2
            r1 = 10
            java.lang.String r2 = "br"
            r0[r1] = r2
            r1 = 11
            java.lang.String r2 = "button"
            r0[r1] = r2
            r1 = 12
            java.lang.String r2 = "caption"
            r0[r1] = r2
            r1 = 13
            java.lang.String r2 = "center"
            r0[r1] = r2
            r1 = 14
            java.lang.String r2 = "col"
            r0[r1] = r2
            r1 = 15
            java.lang.String r2 = "colgroup"
            r0[r1] = r2
            r1 = 16
            java.lang.String r2 = "command"
            r0[r1] = r2
            r1 = 17
            java.lang.String r2 = "dd"
            r0[r1] = r2
            r1 = 18
            java.lang.String r2 = "details"
            r0[r1] = r2
            r1 = 19
            java.lang.String r2 = "dir"
            r0[r1] = r2
            r1 = 20
            java.lang.String r2 = "div"
            r0[r1] = r2
            r1 = 21
            java.lang.String r2 = "dl"
            r0[r1] = r2
            r1 = 22
            java.lang.String r2 = "dt"
            r0[r1] = r2
            r1 = 23
            java.lang.String r2 = "embed"
            r0[r1] = r2
            r1 = 24
            java.lang.String r2 = "fieldset"
            r0[r1] = r2
            r1 = 25
            java.lang.String r2 = "figcaption"
            r0[r1] = r2
            r1 = 26
            java.lang.String r2 = "figure"
            r0[r1] = r2
            r1 = 27
            java.lang.String r2 = "footer"
            r0[r1] = r2
            r1 = 28
            java.lang.String r2 = "form"
            r0[r1] = r2
            r1 = 29
            java.lang.String r2 = "frame"
            r0[r1] = r2
            r1 = 30
            java.lang.String r2 = "frameset"
            r0[r1] = r2
            r1 = 31
            java.lang.String r2 = "h1"
            r0[r1] = r2
            r1 = 32
            java.lang.String r2 = "h2"
            r0[r1] = r2
            r1 = 33
            java.lang.String r2 = "h3"
            r0[r1] = r2
            r1 = 34
            java.lang.String r2 = "h4"
            r0[r1] = r2
            r1 = 35
            java.lang.String r2 = "h5"
            r0[r1] = r2
            r1 = 36
            java.lang.String r2 = "h6"
            r0[r1] = r2
            r1 = 37
            java.lang.String r2 = "head"
            r0[r1] = r2
            r1 = 38
            java.lang.String r2 = "header"
            r0[r1] = r2
            r1 = 39
            java.lang.String r2 = "hgroup"
            r0[r1] = r2
            r1 = 40
            java.lang.String r2 = "hr"
            r0[r1] = r2
            r1 = 41
            java.lang.String r2 = "html"
            r0[r1] = r2
            r1 = 42
            java.lang.String r2 = "iframe"
            r0[r1] = r2
            r1 = 43
            java.lang.String r2 = "img"
            r0[r1] = r2
            r1 = 44
            java.lang.String r2 = "input"
            r0[r1] = r2
            r1 = 45
            java.lang.String r2 = "isindex"
            r0[r1] = r2
            r1 = 46
            java.lang.String r2 = "li"
            r0[r1] = r2
            r1 = 47
            java.lang.String r2 = "link"
            r0[r1] = r2
            r1 = 48
            java.lang.String r2 = "listing"
            r0[r1] = r2
            r1 = 49
            java.lang.String r2 = "marquee"
            r0[r1] = r2
            r1 = 50
            java.lang.String r2 = "menu"
            r0[r1] = r2
            r1 = 51
            java.lang.String r2 = "meta"
            r0[r1] = r2
            r1 = 52
            java.lang.String r2 = "nav"
            r0[r1] = r2
            r1 = 53
            java.lang.String r2 = "noembed"
            r0[r1] = r2
            r1 = 54
            java.lang.String r2 = "noframes"
            r0[r1] = r2
            r1 = 55
            java.lang.String r2 = "noscript"
            r0[r1] = r2
            r1 = 56
            java.lang.String r2 = "object"
            r0[r1] = r2
            r1 = 57
            java.lang.String r2 = "ol"
            r0[r1] = r2
            r1 = 58
            java.lang.String r2 = "p"
            r0[r1] = r2
            r1 = 59
            java.lang.String r2 = "param"
            r0[r1] = r2
            r1 = 60
            java.lang.String r2 = "plaintext"
            r0[r1] = r2
            r1 = 61
            java.lang.String r2 = "pre"
            r0[r1] = r2
            r1 = 62
            java.lang.String r2 = "script"
            r0[r1] = r2
            r1 = 63
            java.lang.String r2 = "section"
            r0[r1] = r2
            r1 = 64
            java.lang.String r2 = "select"
            r0[r1] = r2
            r1 = 65
            java.lang.String r2 = "style"
            r0[r1] = r2
            r1 = 66
            java.lang.String r2 = "summary"
            r0[r1] = r2
            r1 = 67
            java.lang.String r2 = "table"
            r0[r1] = r2
            r1 = 68
            java.lang.String r2 = "tbody"
            r0[r1] = r2
            r1 = 69
            java.lang.String r2 = "td"
            r0[r1] = r2
            r1 = 70
            java.lang.String r2 = "textarea"
            r0[r1] = r2
            r1 = 71
            java.lang.String r2 = "tfoot"
            r0[r1] = r2
            r1 = 72
            java.lang.String r2 = "th"
            r0[r1] = r2
            r1 = 73
            java.lang.String r2 = "thead"
            r0[r1] = r2
            r1 = 74
            java.lang.String r2 = "title"
            r0[r1] = r2
            r1 = 75
            java.lang.String r2 = "tr"
            r0[r1] = r2
            r1 = 76
            java.lang.String r2 = "ul"
            r0[r1] = r2
            r1 = 77
            java.lang.String r2 = "wbr"
            r0[r1] = r2
            r1 = 78
            java.lang.String r2 = "xmp"
            r0[r1] = r2
            com.github.catvod.spider.merge.C0.d0.C0016b.B = r0
            return
    }

    public C0016b() {
            r3 = this;
            r3.<init>()
            r0 = 1
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 0
            r2 = 0
            r0[r1] = r2
            r3.u = r0
            return
    }

    private boolean A(java.lang.String[] r6, java.lang.String[] r7, java.lang.String[] r8) {
            r5 = this;
            r1 = 0
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r5.e
            int r0 = r0.size()
            int r0 = r0 + (-1)
            r2 = 100
            if (r0 <= r2) goto L26
            int r3 = r0 + (-100)
            r2 = r0
        L10:
            if (r2 < r3) goto L3f
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r5.e
            java.lang.Object r0 = r0.get(r2)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
            java.lang.String r0 = r0.d0()
            boolean r4 = com.github.catvod.spider.merge.C0.b0.b.b(r0, r6)
            if (r4 == 0) goto L29
            r0 = 1
        L25:
            return r0
        L26:
            r2 = r0
            r3 = r1
            goto L10
        L29:
            boolean r4 = com.github.catvod.spider.merge.C0.b0.b.b(r0, r7)
            if (r4 == 0) goto L31
            r0 = r1
            goto L25
        L31:
            if (r8 == 0) goto L3b
            boolean r0 = com.github.catvod.spider.merge.C0.b0.b.b(r0, r8)
            if (r0 == 0) goto L3b
            r0 = r1
            goto L25
        L3b:
            int r0 = r2 + (-1)
            r2 = r0
            goto L10
        L3f:
            r0 = r1
            goto L25
    }

    private void K(com.github.catvod.spider.merge.C0.c0.r r2) {
            r1 = this;
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r1.e
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L25
            com.github.catvod.spider.merge.C0.c0.h r0 = r1.d
        La:
            r0.L(r2)
        Ld:
            boolean r0 = r2 instanceof com.github.catvod.spider.merge.C0.c0.l
            if (r0 == 0) goto L24
            com.github.catvod.spider.merge.C0.c0.l r2 = (com.github.catvod.spider.merge.C0.c0.l) r2
            com.github.catvod.spider.merge.C0.d0.F r0 = r2.m0()
            boolean r0 = r0.e()
            if (r0 == 0) goto L24
            com.github.catvod.spider.merge.C0.c0.o r0 = r1.o
            if (r0 == 0) goto L24
            r0.r0(r2)
        L24:
            return
        L25:
            boolean r0 = r1.t
            if (r0 == 0) goto L2d
            r1.I(r2)
            goto Ld
        L2d:
            com.github.catvod.spider.merge.C0.c0.l r0 = r1.a()
            goto La
    }

    private boolean M(java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r5, com.github.catvod.spider.merge.C0.c0.l r6) {
            r4 = this;
            r1 = 0
            int r0 = r5.size()
            int r0 = r0 + (-1)
            r2 = 256(0x100, float:3.59E-43)
            if (r0 < r2) goto L1a
            int r3 = r0 + (-256)
            r2 = r0
        Le:
            if (r2 < r3) goto L21
            java.lang.Object r0 = r5.get(r2)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
            if (r0 != r6) goto L1d
            r0 = 1
        L19:
            return r0
        L1a:
            r2 = r0
            r3 = r1
            goto Le
        L1d:
            int r0 = r2 + (-1)
            r2 = r0
            goto Le
        L21:
            r0 = r1
            goto L19
    }

    private void j(java.lang.String... r8) {
            r7 = this;
            r2 = 0
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r7.e
            int r0 = r0.size()
            int r0 = r0 + (-1)
            r3 = r0
        La:
            if (r3 < 0) goto L35
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r7.e
            java.lang.Object r0 = r0.get(r3)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
            java.lang.String r4 = r0.d0()
            int r1 = com.github.catvod.spider.merge.C0.b0.b.d
            int r5 = r8.length
            r1 = r2
        L1c:
            if (r1 >= r5) goto L42
            r6 = r8[r1]
            boolean r6 = r6.equals(r4)
            if (r6 == 0) goto L36
            r1 = 1
        L27:
            if (r1 != 0) goto L35
            java.lang.String r0 = r0.d0()
            java.lang.String r1 = "html"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L39
        L35:
            return
        L36:
            int r1 = r1 + 1
            goto L1c
        L39:
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r7.e
            r0.remove(r3)
            int r0 = r3 + (-1)
            r3 = r0
            goto La
        L42:
            r1 = r2
            goto L27
    }

    final boolean B(java.lang.String r4) {
            r3 = this;
            java.lang.String[] r0 = com.github.catvod.spider.merge.C0.d0.C0016b.y
            java.lang.String[] r1 = r3.u
            r2 = 0
            r1[r2] = r4
            r2 = 0
            boolean r0 = r3.A(r1, r0, r2)
            return r0
    }

    protected final void C(java.io.Reader r6, com.github.catvod.spider.merge.C0.d0.E r7) {
            r5 = this;
            r4 = 0
            r3 = 0
            com.github.catvod.spider.merge.C0.c0.h r0 = new com.github.catvod.spider.merge.C0.c0.h
            r0.<init>()
            r5.d = r0
            r0.t0(r7)
            r5.a = r7
            com.github.catvod.spider.merge.C0.d0.D r0 = com.github.catvod.spider.merge.C0.d0.D.c
            r5.h = r0
            com.github.catvod.spider.merge.C0.d0.a r0 = new com.github.catvod.spider.merge.C0.d0.a
            r1 = 32768(0x8000, float:4.5918E-41)
            r0.<init>(r6, r1)
            r5.b = r0
            r5.g = r3
            com.github.catvod.spider.merge.C0.d0.Q r0 = new com.github.catvod.spider.merge.C0.d0.Q
            com.github.catvod.spider.merge.C0.d0.a r1 = r5.b
            com.github.catvod.spider.merge.C0.d0.C r2 = r7.a()
            r0.<init>(r1, r2)
            r5.c = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 32
            r0.<init>(r1)
            r5.e = r0
            java.lang.String r0 = ""
            r5.f = r0
            com.github.catvod.spider.merge.C0.d0.m r0 = com.github.catvod.spider.merge.C0.d0.A.c
            r5.k = r0
            r5.l = r3
            r5.m = r4
            r5.n = r3
            r5.o = r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.p = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.q = r0
            com.github.catvod.spider.merge.C0.d0.L r0 = new com.github.catvod.spider.merge.C0.d0.L
            r0.<init>()
            r5.r = r0
            r0 = 1
            r5.s = r0
            r5.t = r4
            return
    }

    final com.github.catvod.spider.merge.C0.c0.l D(com.github.catvod.spider.merge.C0.d0.M r5) {
            r4 = this;
            boolean r0 = r5.r()
            if (r0 == 0) goto L34
            com.github.catvod.spider.merge.C0.c0.c r0 = r5.j
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L34
            com.github.catvod.spider.merge.C0.c0.c r0 = r5.j
            com.github.catvod.spider.merge.C0.d0.D r1 = r4.h
            int r0 = r0.i(r1)
            if (r0 <= 0) goto L34
            com.github.catvod.spider.merge.C0.d0.E r0 = r4.a
            com.github.catvod.spider.merge.C0.d0.C r0 = r0.a()
            boolean r1 = r0.a()
            if (r1 == 0) goto L34
            com.github.catvod.spider.merge.C0.d0.B r1 = new com.github.catvod.spider.merge.C0.d0.B
            com.github.catvod.spider.merge.C0.d0.a r2 = r4.b
            int r2 = r2.E()
            java.lang.String r3 = "Duplicate attribute"
            r1.<init>(r2, r3)
            r0.add(r1)
        L34:
            boolean r0 = r5.i
            if (r0 == 0) goto L5a
            com.github.catvod.spider.merge.C0.c0.l r0 = r4.G(r5)
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r1 = r4.e
            r1.add(r0)
            com.github.catvod.spider.merge.C0.d0.Q r1 = r4.c
            com.github.catvod.spider.merge.C0.d0.c0 r2 = com.github.catvod.spider.merge.C0.d0.h1.c
            r1.u(r2)
            com.github.catvod.spider.merge.C0.d0.Q r1 = r4.c
            com.github.catvod.spider.merge.C0.d0.L r2 = r4.r
            r2.v()
            java.lang.String r3 = r0.n0()
            r2.s(r3)
            r1.j(r2)
        L59:
            return r0
        L5a:
            java.lang.String r0 = r5.t()
            com.github.catvod.spider.merge.C0.d0.D r1 = r4.h
            com.github.catvod.spider.merge.C0.d0.F r1 = com.github.catvod.spider.merge.C0.d0.F.l(r0, r1)
            com.github.catvod.spider.merge.C0.d0.D r0 = r4.h
            com.github.catvod.spider.merge.C0.c0.c r2 = r5.j
            r0.b(r2)
            com.github.catvod.spider.merge.C0.c0.l r0 = new com.github.catvod.spider.merge.C0.c0.l
            r3 = 0
            r0.<init>(r1, r3, r2)
            r4.K(r0)
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r1 = r4.e
            r1.add(r0)
            goto L59
    }

    final void E(com.github.catvod.spider.merge.C0.d0.H r5) {
            r4 = this;
            com.github.catvod.spider.merge.C0.c0.l r0 = r4.a()
            if (r0 != 0) goto L8
            com.github.catvod.spider.merge.C0.c0.h r0 = r4.d
        L8:
            java.lang.String r1 = r0.d0()
            java.lang.String r2 = r5.j()
            boolean r3 = r5 instanceof com.github.catvod.spider.merge.C0.d0.G
            if (r3 == 0) goto L1d
            com.github.catvod.spider.merge.C0.c0.d r1 = new com.github.catvod.spider.merge.C0.c0.d
            r1.<init>(r2)
        L19:
            r0.L(r1)
            return
        L1d:
            boolean r1 = r4.b(r1)
            if (r1 == 0) goto L29
            com.github.catvod.spider.merge.C0.c0.f r1 = new com.github.catvod.spider.merge.C0.c0.f
            r1.<init>(r2)
            goto L19
        L29:
            com.github.catvod.spider.merge.C0.c0.u r1 = new com.github.catvod.spider.merge.C0.c0.u
            r1.<init>(r2)
            goto L19
    }

    final void F(com.github.catvod.spider.merge.C0.d0.I r3) {
            r2 = this;
            com.github.catvod.spider.merge.C0.c0.e r0 = new com.github.catvod.spider.merge.C0.c0.e
            java.lang.String r1 = r3.k()
            r0.<init>(r1)
            r2.K(r0)
            return
    }

    final com.github.catvod.spider.merge.C0.c0.l G(com.github.catvod.spider.merge.C0.d0.M r5) {
            r4 = this;
            java.lang.String r0 = r5.t()
            com.github.catvod.spider.merge.C0.d0.D r1 = r4.h
            com.github.catvod.spider.merge.C0.d0.F r0 = com.github.catvod.spider.merge.C0.d0.F.l(r0, r1)
            com.github.catvod.spider.merge.C0.d0.D r1 = r4.h
            com.github.catvod.spider.merge.C0.c0.c r2 = r5.j
            r1.b(r2)
            com.github.catvod.spider.merge.C0.c0.l r1 = new com.github.catvod.spider.merge.C0.c0.l
            r3 = 0
            r1.<init>(r0, r3, r2)
            r4.K(r1)
            boolean r2 = r5.i
            if (r2 == 0) goto L31
            boolean r2 = r0.g()
            if (r2 == 0) goto L32
            boolean r0 = r0.d()
            if (r0 != 0) goto L31
            com.github.catvod.spider.merge.C0.d0.Q r0 = r4.c
            java.lang.String r2 = "Tag cannot be self closing; not a void tag"
            r0.r(r2)
        L31:
            return r1
        L32:
            r0.k()
            goto L31
    }

    final com.github.catvod.spider.merge.C0.c0.o H(com.github.catvod.spider.merge.C0.d0.M r4, boolean r5) {
            r3 = this;
            java.lang.String r0 = r4.t()
            com.github.catvod.spider.merge.C0.d0.D r1 = r3.h
            com.github.catvod.spider.merge.C0.d0.F r0 = com.github.catvod.spider.merge.C0.d0.F.l(r0, r1)
            com.github.catvod.spider.merge.C0.d0.D r1 = r3.h
            com.github.catvod.spider.merge.C0.c0.c r2 = r4.j
            r1.b(r2)
            com.github.catvod.spider.merge.C0.c0.o r1 = new com.github.catvod.spider.merge.C0.c0.o
            r1.<init>(r0, r2)
            r3.o = r1
            r3.K(r1)
            if (r5 == 0) goto L22
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r3.e
            r0.add(r1)
        L22:
            return r1
    }

    final void I(com.github.catvod.spider.merge.C0.c0.r r4) {
            r3 = this;
            r1 = 0
            java.lang.String r0 = "table"
            com.github.catvod.spider.merge.C0.c0.l r2 = r3.t(r0)
            if (r2 == 0) goto L22
            com.github.catvod.spider.merge.C0.c0.l r0 = r2.f0()
            if (r0 == 0) goto L1d
            com.github.catvod.spider.merge.C0.c0.l r0 = r2.f0()
            r1 = 1
        L14:
            if (r1 == 0) goto L2b
            com.github.catvod.spider.merge.C0.N.a.k(r2)
            r2.f(r4)
        L1c:
            return
        L1d:
            com.github.catvod.spider.merge.C0.c0.l r0 = r3.g(r2)
            goto L14
        L22:
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r3.e
            java.lang.Object r0 = r0.get(r1)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
            goto L14
        L2b:
            r0.L(r4)
            goto L1c
    }

    final void J() {
            r2 = this;
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r2.p
            r1 = 0
            r0.add(r1)
            return
    }

    final com.github.catvod.spider.merge.C0.c0.l L(java.lang.String r4) {
            r3 = this;
            r2 = 0
            com.github.catvod.spider.merge.C0.d0.D r0 = r3.h
            com.github.catvod.spider.merge.C0.d0.F r0 = com.github.catvod.spider.merge.C0.d0.F.l(r4, r0)
            com.github.catvod.spider.merge.C0.c0.l r1 = new com.github.catvod.spider.merge.C0.c0.l
            r1.<init>(r0, r2, r2)
            r3.K(r1)
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r3.e
            r0.add(r1)
            return r1
    }

    final boolean N(com.github.catvod.spider.merge.C0.c0.l r2) {
            r1 = this;
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r1.p
            boolean r0 = r1.M(r0, r2)
            return r0
    }

    final boolean O(com.github.catvod.spider.merge.C0.c0.l r3) {
            r2 = this;
            java.lang.String r0 = r3.d0()
            java.lang.String[] r1 = com.github.catvod.spider.merge.C0.d0.C0016b.B
            boolean r0 = com.github.catvod.spider.merge.C0.b0.b.b(r0, r1)
            return r0
    }

    final void P() {
            r1 = this;
            com.github.catvod.spider.merge.C0.d0.A r0 = r1.k
            r1.l = r0
            return
    }

    final void Q(com.github.catvod.spider.merge.C0.c0.l r3) {
            r2 = this;
            boolean r0 = r2.m
            if (r0 == 0) goto L5
        L4:
            return
        L5:
            java.lang.String r0 = "href"
            java.lang.String r0 = r3.a(r0)
            int r1 = r0.length()
            if (r1 == 0) goto L4
            r2.f = r0
            r1 = 1
            r2.m = r1
            com.github.catvod.spider.merge.C0.c0.h r1 = r2.d
            r1.G(r0)
            goto L4
    }

    final void R() {
            r1 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.q = r0
            return
    }

    final boolean S(com.github.catvod.spider.merge.C0.c0.l r2) {
            r1 = this;
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r1.e
            boolean r0 = r1.M(r0, r2)
            return r0
    }

    final com.github.catvod.spider.merge.C0.d0.A T() {
            r1 = this;
            com.github.catvod.spider.merge.C0.d0.A r0 = r1.l
            return r0
    }

    final com.github.catvod.spider.merge.C0.c0.l U() {
            r2 = this;
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r2.e
            int r0 = r0.size()
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r1 = r2.e
            int r0 = r0 + (-1)
            java.lang.Object r0 = r1.remove(r0)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
            return r0
    }

    final com.github.catvod.spider.merge.C0.c0.l V(java.lang.String r4) {
            r3 = this;
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r3.e
            int r0 = r0.size()
            int r0 = r0 + (-1)
            r1 = r0
        L9:
            if (r1 < 0) goto L27
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r3.e
            java.lang.Object r0 = r0.get(r1)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r2 = r3.e
            r2.remove(r1)
            java.lang.String r2 = r0.d0()
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L23
        L22:
            return r0
        L23:
            int r0 = r1 + (-1)
            r1 = r0
            goto L9
        L27:
            r0 = 0
            goto L22
    }

    final int W(com.github.catvod.spider.merge.C0.c0.l r3) {
            r2 = this;
            r0 = 0
        L1:
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r1 = r2.p
            int r1 = r1.size()
            if (r0 >= r1) goto L15
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r1 = r2.p
            java.lang.Object r1 = r1.get(r0)
            if (r3 != r1) goto L12
        L11:
            return r0
        L12:
            int r0 = r0 + 1
            goto L1
        L15:
            r0 = -1
            goto L11
    }

    final boolean X(com.github.catvod.spider.merge.C0.d0.O r2, com.github.catvod.spider.merge.C0.d0.A r3) {
            r1 = this;
            r1.g = r2
            boolean r0 = r3.d(r2, r1)
            return r0
    }

    final void Y(com.github.catvod.spider.merge.C0.c0.l r2) {
            r1 = this;
            r1.h(r2)
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r1.p
            r0.add(r2)
            return
    }

    final void Z(com.github.catvod.spider.merge.C0.c0.l r2, int r3) {
            r1 = this;
            r1.h(r2)
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r1.p
            r0.add(r3, r2)
            return
    }

    final void a0() {
            r6 = this;
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r6.p
            int r0 = r0.size()
            if (r0 <= 0) goto L1f
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r6.p
            int r1 = r0.size()
            int r1 = r1 + (-1)
            java.lang.Object r0 = r0.get(r1)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
        L16:
            if (r0 == 0) goto L1e
            boolean r1 = r6.S(r0)
            if (r1 == 0) goto L21
        L1e:
            return
        L1f:
            r0 = 0
            goto L16
        L21:
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r1 = r6.p
            int r1 = r1.size()
            r2 = 1
            int r3 = r1 + (-1)
            r1 = r3
        L2b:
            if (r1 != 0) goto L58
        L2d:
            if (r2 != 0) goto L39
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r6.p
            int r1 = r1 + 1
            java.lang.Object r0 = r0.get(r1)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
        L39:
            com.github.catvod.spider.merge.C0.N.a.k(r0)
            java.lang.String r2 = r0.d0()
            com.github.catvod.spider.merge.C0.c0.l r2 = r6.L(r2)
            com.github.catvod.spider.merge.C0.c0.c r4 = r2.d()
            com.github.catvod.spider.merge.C0.c0.c r5 = r0.d()
            r4.e(r5)
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r4 = r6.p
            r4.set(r1, r2)
            if (r1 == r3) goto L1e
        L56:
            r2 = 0
            goto L2d
        L58:
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r6.p
            int r1 = r1 + (-1)
            java.lang.Object r0 = r0.get(r1)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
            if (r0 == 0) goto L56
            boolean r4 = r6.S(r0)
            if (r4 == 0) goto L2b
            goto L56
    }

    @Override // com.github.catvod.spider.merge.C0.d0.i1
    protected final boolean b(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "script"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L10
            java.lang.String r0 = "style"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L12
        L10:
            r0 = 1
        L11:
            return r0
        L12:
            r0 = 0
            goto L11
    }

    final void b0(com.github.catvod.spider.merge.C0.c0.l r3) {
            r2 = this;
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r2.p
            int r0 = r0.size()
        L6:
            int r1 = r0 + (-1)
            if (r1 < 0) goto L19
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r2.p
            java.lang.Object r0 = r0.get(r1)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
            if (r0 != r3) goto L1a
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r2.p
            r0.remove(r1)
        L19:
            return
        L1a:
            r0 = r1
            goto L6
    }

    @Override // com.github.catvod.spider.merge.C0.d0.i1
    protected final boolean c(com.github.catvod.spider.merge.C0.d0.O r2) {
            r1 = this;
            r1.g = r2
            com.github.catvod.spider.merge.C0.d0.A r0 = r1.k
            boolean r0 = r0.d(r2, r1)
            return r0
    }

    final boolean c0(com.github.catvod.spider.merge.C0.c0.l r3) {
            r2 = this;
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r2.e
            int r0 = r0.size()
            int r0 = r0 + (-1)
            r1 = r0
        L9:
            if (r1 < 0) goto L20
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r2.e
            java.lang.Object r0 = r0.get(r1)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
            if (r0 != r3) goto L1c
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r2.e
            r0.remove(r1)
            r0 = 1
        L1b:
            return r0
        L1c:
            int r0 = r1 + (-1)
            r1 = r0
            goto L9
        L20:
            r0 = 0
            goto L1b
    }

    final void d0(com.github.catvod.spider.merge.C0.c0.l r4, com.github.catvod.spider.merge.C0.c0.l r5) {
            r3 = this;
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r1 = r3.p
            int r2 = r1.lastIndexOf(r4)
            r0 = -1
            if (r2 == r0) goto L11
            r0 = 1
        La:
            com.github.catvod.spider.merge.C0.N.a.f(r0)
            r1.set(r2, r5)
            return
        L11:
            r0 = 0
            goto La
    }

    final void e0() {
            r4 = this;
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r4.e
            int r0 = r0.size()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r0
        La:
            if (r2 < 0) goto L2a
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r4.e
            java.lang.Object r0 = r0.get(r2)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
            if (r2 != 0) goto L18
            r0 = 0
            r1 = 1
        L18:
            if (r0 == 0) goto L2b
            java.lang.String r0 = r0.d0()
        L1e:
            java.lang.String r3 = "select"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L2e
            com.github.catvod.spider.merge.C0.d0.i r0 = com.github.catvod.spider.merge.C0.d0.A.r
        L28:
            r4.k = r0
        L2a:
            return
        L2b:
            java.lang.String r0 = ""
            goto L1e
        L2e:
            java.lang.String r3 = "td"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L40
            java.lang.String r3 = "th"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L43
            if (r1 != 0) goto L43
        L40:
            com.github.catvod.spider.merge.C0.d0.h r0 = com.github.catvod.spider.merge.C0.d0.A.q
            goto L28
        L43:
            java.lang.String r3 = "tr"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L4e
            com.github.catvod.spider.merge.C0.d0.g r0 = com.github.catvod.spider.merge.C0.d0.A.p
            goto L28
        L4e:
            java.lang.String r3 = "tbody"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L66
            java.lang.String r3 = "thead"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L66
            java.lang.String r3 = "tfoot"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L69
        L66:
            com.github.catvod.spider.merge.C0.d0.f r0 = com.github.catvod.spider.merge.C0.d0.A.o
            goto L28
        L69:
            java.lang.String r3 = "caption"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L74
            com.github.catvod.spider.merge.C0.d0.d r0 = com.github.catvod.spider.merge.C0.d0.A.m
            goto L28
        L74:
            java.lang.String r3 = "colgroup"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L7f
            com.github.catvod.spider.merge.C0.d0.e r0 = com.github.catvod.spider.merge.C0.d0.A.n
            goto L28
        L7f:
            java.lang.String r3 = "table"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L8a
            com.github.catvod.spider.merge.C0.d0.y r0 = com.github.catvod.spider.merge.C0.d0.A.k
            goto L28
        L8a:
            java.lang.String r3 = "head"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L95
        L92:
            com.github.catvod.spider.merge.C0.d0.w r0 = com.github.catvod.spider.merge.C0.d0.A.i
            goto L28
        L95:
            java.lang.String r3 = "body"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L92
            java.lang.String r3 = "frameset"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto La8
            com.github.catvod.spider.merge.C0.d0.l r0 = com.github.catvod.spider.merge.C0.d0.A.u
            goto L28
        La8:
            java.lang.String r3 = "html"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lb4
            com.github.catvod.spider.merge.C0.d0.s r0 = com.github.catvod.spider.merge.C0.d0.A.e
            goto L28
        Lb4:
            if (r1 != 0) goto L92
            int r0 = r2 + (-1)
            r2 = r0
            goto La
    }

    final void f0() {
            r1 = this;
            r0 = 0
            r1.o = r0
            return
    }

    final com.github.catvod.spider.merge.C0.c0.l g(com.github.catvod.spider.merge.C0.c0.l r3) {
            r2 = this;
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r2.e
            int r0 = r0.size()
            int r0 = r0 + (-1)
            r1 = r0
        L9:
            if (r1 < 0) goto L24
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r2.e
            java.lang.Object r0 = r0.get(r1)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
            if (r0 != r3) goto L20
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r2.e
            int r1 = r1 + (-1)
            java.lang.Object r0 = r0.get(r1)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
        L1f:
            return r0
        L20:
            int r0 = r1 + (-1)
            r1 = r0
            goto L9
        L24:
            r0 = 0
            goto L1f
    }

    final void g0(boolean r1) {
            r0 = this;
            r0.t = r1
            return
    }

    final void h(com.github.catvod.spider.merge.C0.c0.l r7) {
            r6 = this;
            r2 = 0
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r6.p
            int r0 = r0.size()
            int r0 = r0 + (-1)
            r1 = r2
            r3 = r0
        Lb:
            if (r3 < 0) goto L17
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r6.p
            java.lang.Object r0 = r0.get(r3)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
            if (r0 != 0) goto L18
        L17:
            return
        L18:
            java.lang.String r4 = r7.d0()
            java.lang.String r5 = r0.d0()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L42
            com.github.catvod.spider.merge.C0.c0.c r4 = r7.d()
            com.github.catvod.spider.merge.C0.c0.c r0 = r0.d()
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L42
            r0 = 1
        L35:
            if (r0 == 0) goto L48
            int r0 = r1 + 1
        L39:
            r1 = 3
            if (r0 != r1) goto L44
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r6.p
            r0.remove(r3)
            goto L17
        L42:
            r0 = r2
            goto L35
        L44:
            int r3 = r3 + (-1)
            r1 = r0
            goto Lb
        L48:
            r0 = r1
            goto L39
    }

    final void h0(com.github.catvod.spider.merge.C0.c0.l r1) {
            r0 = this;
            r0.n = r1
            return
    }

    final void i() {
            r2 = this;
        L0:
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r2.p
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L1c
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r2.p
            int r0 = r0.size()
            if (r0 <= 0) goto L1d
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r1 = r2.p
            int r0 = r0 + (-1)
            java.lang.Object r0 = r1.remove(r0)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
        L1a:
            if (r0 != 0) goto L0
        L1c:
            return
        L1d:
            r0 = 0
            goto L1a
    }

    final com.github.catvod.spider.merge.C0.d0.A i0() {
            r1 = this;
            com.github.catvod.spider.merge.C0.d0.A r0 = r1.k
            return r0
    }

    final void j0(com.github.catvod.spider.merge.C0.d0.A r1) {
            r0 = this;
            r0.k = r1
            return
    }

    final void k() {
            r3 = this;
            r0 = 4
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 0
            java.lang.String r2 = "tbody"
            r0[r1] = r2
            r1 = 1
            java.lang.String r2 = "tfoot"
            r0[r1] = r2
            r1 = 2
            java.lang.String r2 = "thead"
            r0[r1] = r2
            r1 = 3
            java.lang.String r2 = "template"
            r0[r1] = r2
            r3.j(r0)
            return
    }

    final void l() {
            r3 = this;
            r0 = 1
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 0
            java.lang.String r2 = "table"
            r0[r1] = r2
            r3.j(r0)
            return
    }

    final void m() {
            r3 = this;
            r0 = 2
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 0
            java.lang.String r2 = "tr"
            r0[r1] = r2
            r1 = 1
            java.lang.String r2 = "template"
            r0[r1] = r2
            r3.j(r0)
            return
    }

    final void n(com.github.catvod.spider.merge.C0.d0.A r8) {
            r7 = this;
            com.github.catvod.spider.merge.C0.d0.E r0 = r7.a
            com.github.catvod.spider.merge.C0.d0.C r0 = r0.a()
            boolean r0 = r0.a()
            if (r0 == 0) goto L35
            com.github.catvod.spider.merge.C0.d0.E r0 = r7.a
            com.github.catvod.spider.merge.C0.d0.C r0 = r0.a()
            com.github.catvod.spider.merge.C0.d0.a r1 = r7.b
            int r1 = r1.E()
            com.github.catvod.spider.merge.C0.d0.O r2 = r7.g
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getSimpleName()
            com.github.catvod.spider.merge.C0.d0.B r3 = new com.github.catvod.spider.merge.C0.d0.B
            java.lang.String r4 = "Unexpected token [%s] when in state [%s]"
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r6 = 0
            r5[r6] = r2
            r2 = 1
            r5[r2] = r8
            r3.<init>(r1, r4, r5)
            r0.add(r3)
        L35:
            return
    }

    final void o(boolean r1) {
            r0 = this;
            r0.s = r1
            return
    }

    final boolean p() {
            r1 = this;
            boolean r0 = r1.s
            return r0
    }

    final void q(java.lang.String r3) {
            r2 = this;
        L0:
            if (r3 == 0) goto L24
            com.github.catvod.spider.merge.C0.c0.l r0 = r2.a()
            java.lang.String r0 = r0.d0()
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L24
            com.github.catvod.spider.merge.C0.c0.l r0 = r2.a()
            java.lang.String r0 = r0.d0()
            java.lang.String[] r1 = com.github.catvod.spider.merge.C0.d0.C0016b.A
            boolean r0 = com.github.catvod.spider.merge.C0.b0.b.b(r0, r1)
            if (r0 == 0) goto L24
            r2.U()
            goto L0
        L24:
            return
    }

    final com.github.catvod.spider.merge.C0.c0.l r(java.lang.String r4) {
            r3 = this;
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r3.p
            int r0 = r0.size()
            int r0 = r0 + (-1)
            r1 = r0
        L9:
            if (r1 < 0) goto L15
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r3.p
            java.lang.Object r0 = r0.get(r1)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
            if (r0 != 0) goto L17
        L15:
            r0 = 0
        L16:
            return r0
        L17:
            java.lang.String r2 = r0.d0()
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L16
            int r0 = r1 + (-1)
            r1 = r0
            goto L9
    }

    final com.github.catvod.spider.merge.C0.c0.o s() {
            r1 = this;
            com.github.catvod.spider.merge.C0.c0.o r0 = r1.o
            return r0
    }

    final com.github.catvod.spider.merge.C0.c0.l t(java.lang.String r4) {
            r3 = this;
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r3.e
            int r0 = r0.size()
        L6:
            int r1 = r0 + (-1)
            if (r1 < 0) goto L1d
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r3.e
            java.lang.Object r0 = r0.get(r1)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
            java.lang.String r2 = r0.d0()
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L1f
        L1c:
            return r0
        L1d:
            r0 = 0
            goto L1c
        L1f:
            r0 = r1
            goto L6
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.String r0 = "TreeBuilder{currentToken="
            java.lang.StringBuilder r0 = com.github.catvod.spider.merge.C0.d.d.b(r0)
            com.github.catvod.spider.merge.C0.d0.O r1 = r2.g
            r0.append(r1)
            java.lang.String r1 = ", state="
            r0.append(r1)
            com.github.catvod.spider.merge.C0.d0.A r1 = r2.k
            r0.append(r1)
            java.lang.String r1 = ", currentElement="
            r0.append(r1)
            com.github.catvod.spider.merge.C0.c0.l r1 = r2.a()
            r0.append(r1)
            r1 = 125(0x7d, float:1.75E-43)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    final com.github.catvod.spider.merge.C0.c0.l u() {
            r1 = this;
            com.github.catvod.spider.merge.C0.c0.l r0 = r1.n
            return r0
    }

    final java.util.List<java.lang.String> v() {
            r1 = this;
            java.util.List<java.lang.String> r0 = r1.q
            return r0
    }

    final boolean w(java.lang.String r2) {
            r1 = this;
            java.lang.String[] r0 = com.github.catvod.spider.merge.C0.d0.C0016b.x
            boolean r0 = r1.x(r2, r0)
            return r0
    }

    final boolean x(java.lang.String r4, java.lang.String[] r5) {
            r3 = this;
            java.lang.String[] r0 = com.github.catvod.spider.merge.C0.d0.C0016b.v
            java.lang.String[] r1 = r3.u
            r2 = 0
            r1[r2] = r4
            boolean r0 = r3.A(r1, r0, r5)
            return r0
    }

    final boolean y(java.lang.String[] r3) {
            r2 = this;
            java.lang.String[] r0 = com.github.catvod.spider.merge.C0.d0.C0016b.v
            r1 = 0
            boolean r0 = r2.A(r3, r0, r1)
            return r0
    }

    final boolean z(java.lang.String r4) {
            r3 = this;
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r3.e
            int r0 = r0.size()
            int r0 = r0 + (-1)
            r1 = r0
        L9:
            if (r1 < 0) goto L2d
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r0 = r3.e
            java.lang.Object r0 = r0.get(r1)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
            java.lang.String r0 = r0.d0()
            boolean r2 = r0.equals(r4)
            if (r2 == 0) goto L1f
            r0 = 1
        L1e:
            return r0
        L1f:
            java.lang.String[] r2 = com.github.catvod.spider.merge.C0.d0.C0016b.z
            boolean r0 = com.github.catvod.spider.merge.C0.b0.b.b(r0, r2)
            if (r0 != 0) goto L29
            r0 = 0
            goto L1e
        L29:
            int r0 = r1 + (-1)
            r1 = r0
            goto L9
        L2d:
            java.lang.String r0 = "Should not be reachable"
            com.github.catvod.spider.merge.C0.N.a.a(r0)
            r0 = 0
            throw r0
    }
}
