            package com.github.catvod.spider.merge.FM.L;

            import java.io.Reader;
            import java.util.ArrayList;
            import java.util.List;
            import javax.annotation.Nullable;
            import javax.annotation.ParametersAreNonnullByDefault;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.b, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0109b extends k1 {
                private B l;
                private B m;
                private boolean n;

                @Nullable
                private com.github.catvod.spider.merge.FM.K.m o;

                @Nullable
                private com.github.catvod.spider.merge.FM.K.p p;
                private ArrayList<com.github.catvod.spider.merge.FM.K.m> q;
                private ArrayList<B> r;
                private List<String> s;
                private M t;
                private boolean u;
                private boolean v;
                private String[] w = {null};
                static final String[] x = {"applet", "caption", "html", "marquee", "object", "table", "td", "th"};
                static final String[] y = {"ol", "ul"};
                static final String[] z = {"button"};
                static final String[] A = {"html", "table"};
                static final String[] B = {"optgroup", "option"};
                static final String[] C = {"dd", "dt", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc"};
                static final String[] D = {"caption", "colgroup", "dd", "dt", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc", "tbody", "td", "tfoot", "th", "thead", "tr"};
                static final String[] E = {"address", "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", "body", "br", "button", "caption", "center", "col", "colgroup", "command", "dd", "details", "dir", "div", "dl", "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", "frame", "frameset", "h1", "h2", "h3", "h4", "h5", "h6", "head", "header", "hgroup", "hr", "html", "iframe", "img", "input", "isindex", "li", "link", "listing", "marquee", "menu", "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", "p", "param", "plaintext", "pre", "script", "section", "select", "style", "summary", "table", "tbody", "td", "textarea", "tfoot", "th", "thead", "title", "tr", "ul", "wbr", "xmp"};

                private boolean H(String[] strArr, String[] strArr2, String[] strArr3) {
                    int size = this.e.size() - 1;
                    int i = size > 100 ? size - 100 : 0;
                    while (size >= i) {
                        String strI0 = this.e.get(size).i0();
                        if (com.github.catvod.spider.merge.FM.J.b.c(strI0, strArr)) {
                            return true;
                        }
                        if (com.github.catvod.spider.merge.FM.J.b.c(strI0, strArr2)) {
                            return false;
                        }
                        if (strArr3 != null && com.github.catvod.spider.merge.FM.J.b.c(strI0, strArr3)) {
                            return false;
                        }
                        size--;
                    }
                    return false;
                }

                /* JADX WARN: Code duplicated, block: B:14:0x002e  */
                /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
                private void Q(com.github.catvod.spider.merge.FM.K.s sVar) {
                    com.github.catvod.spider.merge.FM.K.m mVarA;
                    com.github.catvod.spider.merge.FM.K.m mVar;
                    com.github.catvod.spider.merge.FM.K.p pVar;
                    if (!this.e.isEmpty()) {
                        if (this.v && com.github.catvod.spider.merge.FM.J.b.c(a().i0(), A.A)) {
                            O(sVar);
                        } else {
                            mVarA = a();
                        }
                        if (sVar instanceof com.github.catvod.spider.merge.FM.K.m) {
                            mVar = (com.github.catvod.spider.merge.FM.K.m) sVar;
                            if (mVar.s0().e() || (pVar = this.p) == null) {
                            }
                            pVar.y0(mVar);
                            return;
                        }
                    }
                    mVarA = this.d;
                    mVarA.L(sVar);
                    if (sVar instanceof com.github.catvod.spider.merge.FM.K.m) {
                        mVar = (com.github.catvod.spider.merge.FM.K.m) sVar;
                        if (mVar.s0().e()) {
                        }
                    }
                }

                private static boolean Z(ArrayList<com.github.catvod.spider.merge.FM.K.m> arrayList, com.github.catvod.spider.merge.FM.K.m mVar) {
                    int size = arrayList.size() - 1;
                    int i = size >= 256 ? size - 256 : 0;
                    while (size >= i) {
                        if (arrayList.get(size) == mVar) {
                            return true;
                        }
                        size--;
                    }
                    return false;
                }

                private void o(String... strArr) {
                    for (int size = this.e.size() - 1; size >= 0; size--) {
                        com.github.catvod.spider.merge.FM.K.m mVar = this.e.get(size);
                        String strI0 = mVar.i0();
                        int i = com.github.catvod.spider.merge.FM.J.b.f;
                        boolean z2 = false;
                        for (String str : strArr) {
                            if (str.equals(strI0)) {
                                z2 = true;
                                break;
                            }
                        }
                        if (z2 || mVar.i0().equals("html")) {
                            return;
                        }
                        this.e.remove(size);
                    }
                }

                @Nullable
                final com.github.catvod.spider.merge.FM.K.m A(String str) {
                    int size = this.e.size() - 1;
                    int i = size >= 256 ? size - 256 : 0;
                    while (size >= i) {
                        com.github.catvod.spider.merge.FM.K.m mVar = this.e.get(size);
                        if (mVar.i0().equals(str)) {
                            return mVar;
                        }
                        size--;
                    }
                    return null;
                }

                final com.github.catvod.spider.merge.FM.K.m B() {
                    return this.o;
                }

                final List<String> C() {
                    return this.s;
                }

                final boolean D(String str) {
                    return E(str, z);
                }

                final boolean E(String str, String[] strArr) {
                    String[] strArr2 = x;
                    String[] strArr3 = this.w;
                    strArr3[0] = str;
                    return H(strArr3, strArr2, strArr);
                }

                final boolean F(String[] strArr) {
                    return H(strArr, x, null);
                }

                final boolean G(String str) {
                    for (int size = this.e.size() - 1; size >= 0; size--) {
                        String strI0 = this.e.get(size).i0();
                        if (strI0.equals(str)) {
                            return true;
                        }
                        if (!com.github.catvod.spider.merge.FM.J.b.c(strI0, B)) {
                            return false;
                        }
                    }
                    com.github.catvod.spider.merge.FM.I.c.a("Should not be reachable");
                    throw null;
                }

                final boolean I(String str) {
                    String[] strArr = A;
                    String[] strArr2 = this.w;
                    strArr2[0] = str;
                    return H(strArr2, strArr, null);
                }

                final com.github.catvod.spider.merge.FM.K.m J(N n) {
                    if (n.u() && !n.n.isEmpty() && n.n.k(this.h) > 0) {
                        Object[] objArr = {n.e};
                        D dA = this.a.a();
                        if (dA.a()) {
                            dA.add(new C(this.b, "Dropped duplicate attribute(s) in tag [%s]", objArr));
                        }
                    }
                    if (!n.m) {
                        G gK = k(n.w(), this.h);
                        E e = this.h;
                        com.github.catvod.spider.merge.FM.K.c cVar = n.n;
                        e.c(cVar);
                        com.github.catvod.spider.merge.FM.K.m mVar = new com.github.catvod.spider.merge.FM.K.m(gK, null, cVar);
                        Q(mVar);
                        this.e.add(mVar);
                        return mVar;
                    }
                    com.github.catvod.spider.merge.FM.K.m mVarM = M(n);
                    this.e.add(mVarM);
                    this.c.v(j1.a);
                    T t = this.c;
                    M m = this.t;
                    m.h();
                    m.v(mVarM.t0());
                    t.k(m);
                    return mVarM;
                }

                final void K(I i) {
                    com.github.catvod.spider.merge.FM.K.s fVar;
                    com.github.catvod.spider.merge.FM.K.m mVarA = a();
                    String strI0 = mVarA.i0();
                    String strL = i.l();
                    if (i instanceof H) {
                        fVar = new com.github.catvod.spider.merge.FM.K.d(strL);
                    } else {
                        fVar = e(strI0) ? new com.github.catvod.spider.merge.FM.K.f(strL) : new com.github.catvod.spider.merge.FM.K.v(strL);
                    }
                    mVarA.L(fVar);
                }

                final void L(J j) {
                    Q(new com.github.catvod.spider.merge.FM.K.e(j.m()));
                }

                final com.github.catvod.spider.merge.FM.K.m M(N n) {
                    G gK = k(n.w(), this.h);
                    E e = this.h;
                    com.github.catvod.spider.merge.FM.K.c cVar = n.n;
                    e.c(cVar);
                    com.github.catvod.spider.merge.FM.K.m mVar = new com.github.catvod.spider.merge.FM.K.m(gK, null, cVar);
                    Q(mVar);
                    if (n.m) {
                        if (!gK.g()) {
                            gK.l();
                        } else if (!gK.d()) {
                            this.c.s("Tag [%s] cannot be self closing; not a void tag", gK.j());
                        }
                    }
                    return mVar;
                }

                final com.github.catvod.spider.merge.FM.K.p N(N n, boolean z2, boolean z3) {
                    G gK = k(n.w(), this.h);
                    E e = this.h;
                    com.github.catvod.spider.merge.FM.K.c cVar = n.n;
                    e.c(cVar);
                    com.github.catvod.spider.merge.FM.K.p pVar = new com.github.catvod.spider.merge.FM.K.p(gK, cVar);
                    if (!z3 || !Y("template")) {
                        this.p = pVar;
                    }
                    Q(pVar);
                    if (z2) {
                        this.e.add(pVar);
                    }
                    return pVar;
                }

                final void O(com.github.catvod.spider.merge.FM.K.s sVar) {
                    com.github.catvod.spider.merge.FM.K.m mVarL;
                    com.github.catvod.spider.merge.FM.K.m mVarA = A("table");
                    boolean z2 = false;
                    if (mVarA == null) {
                        mVarL = this.e.get(0);
                    } else if (mVarA.k0() != null) {
                        mVarL = mVarA.k0();
                        z2 = true;
                    } else {
                        mVarL = l(mVarA);
                    }
                    if (!z2) {
                        mVarL.L(sVar);
                    } else {
                        com.github.catvod.spider.merge.FM.I.c.g(mVarA);
                        mVarA.S(sVar);
                    }
                }

                final void P() {
                    this.q.add(null);
                }

                final com.github.catvod.spider.merge.FM.K.m R() {
                    com.github.catvod.spider.merge.FM.K.m mVar = new com.github.catvod.spider.merge.FM.K.m(k("html", this.h), null, null);
                    Q(mVar);
                    this.e.add(mVar);
                    return mVar;
                }

                final boolean S(com.github.catvod.spider.merge.FM.K.m mVar) {
                    return Z(this.q, mVar);
                }

                final boolean T(com.github.catvod.spider.merge.FM.K.m mVar) {
                    return com.github.catvod.spider.merge.FM.J.b.c(mVar.i0(), E);
                }

                final void U() {
                    this.m = this.l;
                }

                final void V(com.github.catvod.spider.merge.FM.K.m mVar) {
                    if (this.n) {
                        return;
                    }
                    String strA = mVar.a("href");
                    if (strA.length() != 0) {
                        this.f = strA;
                        this.n = true;
                        this.d.F(strA);
                    }
                }

                final void W() {
                    this.s = new ArrayList();
                }

                final boolean X(com.github.catvod.spider.merge.FM.K.m mVar) {
                    return Z(this.e, mVar);
                }

                final boolean Y(String str) {
                    return A(str) != null;
                }

                final B a0() {
                    return this.m;
                }

                final com.github.catvod.spider.merge.FM.K.m b0() {
                    return this.e.remove(this.e.size() - 1);
                }

                @Override // com.github.catvod.spider.merge.FM.L.k1
                final E c() {
                    return E.c;
                }

                @Nullable
                final com.github.catvod.spider.merge.FM.K.m c0(String str) {
                    for (int size = this.e.size() - 1; size >= 0; size--) {
                        com.github.catvod.spider.merge.FM.K.m mVar = this.e.get(size);
                        this.e.remove(size);
                        if (mVar.i0().equals(str)) {
                            boolean z2 = this.g instanceof M;
                            return mVar;
                        }
                    }
                    return null;
                }

                @Override // com.github.catvod.spider.merge.FM.L.k1
                @ParametersAreNonnullByDefault
                protected final void d(Reader reader, String str, F f) {
                    super.d(reader, str, f);
                    this.l = B.a;
                    this.m = null;
                    this.n = false;
                    this.o = null;
                    this.p = null;
                    this.q = new ArrayList<>();
                    this.r = new ArrayList<>();
                    this.s = new ArrayList();
                    this.t = new M();
                    this.u = true;
                    this.v = false;
                }

                @Nullable
                final B d0() {
                    if (this.r.size() <= 0) {
                        return null;
                    }
                    ArrayList<B> arrayList = this.r;
                    return arrayList.remove(arrayList.size() - 1);
                }

                @Override // com.github.catvod.spider.merge.FM.L.k1
                protected final boolean e(String str) {
                    return str.equals("script") || str.equals("style");
                }

                final int e0(com.github.catvod.spider.merge.FM.K.m mVar) {
                    for (int i = 0; i < this.q.size(); i++) {
                        if (mVar == this.q.get(i)) {
                            return i;
                        }
                    }
                    return -1;
                }

                final boolean f0(Q q, B b) {
                    this.g = q;
                    return b.d(q, this);
                }

                @Override // com.github.catvod.spider.merge.FM.L.k1
                protected final boolean g(Q q) {
                    this.g = q;
                    return this.l.d(q, this);
                }

                final void g0(com.github.catvod.spider.merge.FM.K.m mVar) {
                    m(mVar);
                    this.q.add(mVar);
                }

                final void h0(B b) {
                    this.r.add(b);
                }

                final void i0(com.github.catvod.spider.merge.FM.K.m mVar, int i) {
                    m(mVar);
                    try {
                        this.q.add(i, mVar);
                    } catch (IndexOutOfBoundsException unused) {
                        this.q.add(mVar);
                    }
                }

                final void j0() {
                    com.github.catvod.spider.merge.FM.K.m mVar;
                    if (this.e.size() > 256) {
                        return;
                    }
                    if (this.q.size() > 0) {
                        ArrayList<com.github.catvod.spider.merge.FM.K.m> arrayList = this.q;
                        mVar = arrayList.get(arrayList.size() - 1);
                    } else {
                        mVar = null;
                    }
                    if (mVar == null || X(mVar)) {
                        return;
                    }
                    int size = this.q.size();
                    int i = size - 12;
                    if (i < 0) {
                        i = 0;
                    }
                    boolean z2 = true;
                    int i2 = size - 1;
                    int i3 = i2;
                    while (i3 != i) {
                        i3--;
                        mVar = this.q.get(i3);
                        if (mVar == null || X(mVar)) {
                            z2 = false;
                            break;
                        }
                    }
                    while (true) {
                        if (!z2) {
                            i3++;
                            mVar = this.q.get(i3);
                        }
                        com.github.catvod.spider.merge.FM.I.c.g(mVar);
                        com.github.catvod.spider.merge.FM.K.m mVar2 = new com.github.catvod.spider.merge.FM.K.m(k(mVar.i0(), this.h), null, mVar.d().clone());
                        Q(mVar2);
                        this.e.add(mVar2);
                        this.q.set(i3, mVar2);
                        if (i3 == i2) {
                            return;
                        } else {
                            z2 = false;
                        }
                    }
                }

                final void k0(com.github.catvod.spider.merge.FM.K.m mVar) {
                    int size = this.q.size();
                    do {
                        size--;
                        if (size < 0) {
                            return;
                        }
                    } while (this.q.get(size) != mVar);
                    this.q.remove(size);
                }

                @Nullable
                final com.github.catvod.spider.merge.FM.K.m l(com.github.catvod.spider.merge.FM.K.m mVar) {
                    for (int size = this.e.size() - 1; size >= 0; size--) {
                        if (this.e.get(size) == mVar) {
                            return this.e.get(size - 1);
                        }
                    }
                    return null;
                }

                final boolean l0(com.github.catvod.spider.merge.FM.K.m mVar) {
                    for (int size = this.e.size() - 1; size >= 0; size--) {
                        if (this.e.get(size) == mVar) {
                            this.e.remove(size);
                            return true;
                        }
                    }
                    return false;
                }

                final void m(com.github.catvod.spider.merge.FM.K.m mVar) {
                    int size = this.q.size() - 1;
                    int i = size - 12;
                    if (i < 0) {
                        i = 0;
                    }
                    int i2 = 0;
                    while (size >= i) {
                        com.github.catvod.spider.merge.FM.K.m mVar2 = this.q.get(size);
                        if (mVar2 == null) {
                            return;
                        }
                        if (mVar.i0().equals(mVar2.i0()) && mVar.d().equals(mVar2.d())) {
                            i2++;
                        }
                        if (i2 == 3) {
                            this.q.remove(size);
                            return;
                        }
                        size--;
                    }
                }

                final void m0(com.github.catvod.spider.merge.FM.K.m mVar, com.github.catvod.spider.merge.FM.K.m mVar2) {
                    ArrayList<com.github.catvod.spider.merge.FM.K.m> arrayList = this.q;
                    int iLastIndexOf = arrayList.lastIndexOf(mVar);
                    com.github.catvod.spider.merge.FM.I.c.c(iLastIndexOf != -1);
                    arrayList.set(iLastIndexOf, mVar2);
                }

                final void n() {
                    while (!this.q.isEmpty()) {
                        int size = this.q.size();
                        if ((size > 0 ? this.q.remove(size - 1) : null) == null) {
                            return;
                        }
                    }
                }

                final void n0() {
                    if (!Y("body")) {
                        this.e.add(this.d.y0());
                    }
                    this.l = B.g;
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:106:0x014c A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:109:0x0153 A[LOOP:0: B:10:0x001f->B:109:0x0153, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:128:0x014e A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:80:0x00fc  */
                /* JADX WARN: Failed to find 'out' block for switch in B:18:0x003d. Please report as an issue. */
                final boolean o0() {
                    B b;
                    int size = this.e.size() - 1;
                    int i = size >= 256 ? size - 256 : 0;
                    B b2 = this.l;
                    if (this.e.size() == 0) {
                        this.l = B.g;
                    }
                    boolean z2 = false;
                    while (true) {
                        if (size >= i) {
                            com.github.catvod.spider.merge.FM.K.m mVar = this.e.get(size);
                            if (size == i) {
                                z2 = true;
                            }
                            String strI0 = mVar != null ? mVar.i0() : "";
                            strI0.getClass();
                            switch (strI0) {
                                case "frameset":
                                    b = B.t;
                                    this.l = b;
                                    break;
                                case "template":
                                    if (this.r.size() > 0) {
                                        ArrayList<B> arrayList = this.r;
                                        b = arrayList.get(arrayList.size() - 1);
                                    } else {
                                        b = null;
                                    }
                                    if (b == null) {
                                        throw new com.github.catvod.spider.merge.FM.I.d("Bug: no template insertion mode on stack!");
                                    }
                                    this.l = b;
                                    break;
                                case "select":
                                    b = B.p;
                                    this.l = b;
                                    break;
                                case "colgroup":
                                    b = B.l;
                                    this.l = b;
                                    break;
                                case "td":
                                case "th":
                                    if (z2) {
                                        if (z2) {
                                            size--;
                                        } else {
                                            b = B.g;
                                        }
                                        break;
                                    } else {
                                        b = B.o;
                                    }
                                    this.l = b;
                                    break;
                                case "tr":
                                    b = B.n;
                                    this.l = b;
                                    break;
                                case "body":
                                    b = B.g;
                                    this.l = b;
                                    break;
                                case "head":
                                    if (z2) {
                                        if (z2) {
                                            size--;
                                        } else {
                                            b = B.g;
                                        }
                                        break;
                                    } else {
                                        b = B.d;
                                    }
                                    this.l = b;
                                    break;
                                case "html":
                                    b = this.o == null ? B.c : B.f;
                                    this.l = b;
                                    break;
                                case "table":
                                    b = B.i;
                                    this.l = b;
                                    break;
                                case "tbody":
                                case "tfoot":
                                case "thead":
                                    b = B.m;
                                    this.l = b;
                                    break;
                                case "caption":
                                    b = B.k;
                                    this.l = b;
                                    break;
                                default:
                                    if (z2) {
                                        b = B.g;
                                        this.l = b;
                                        break;
                                    } else {
                                        size--;
                                        break;
                                    }
                                    break;
                            }
                        }
                        return this.l != b2;
                    }
                }

                final void p() {
                    o("tbody", "tfoot", "thead", "template");
                }

                final void p0() {
                    this.p = null;
                }

                final void q() {
                    o("table", "template");
                }

                final void q0(boolean z2) {
                    this.v = z2;
                }

                final void r() {
                    o("tr", "template");
                }

                final void r0(com.github.catvod.spider.merge.FM.K.m mVar) {
                    this.o = mVar;
                }

                final void s() {
                    w("p");
                    if (!"p".equals(a().i0())) {
                        t(this.l);
                    }
                    c0("p");
                }

                final B s0() {
                    return this.l;
                }

                final void t(B b) {
                    if (this.a.a().a()) {
                        this.a.a().add(new C(this.b, "Unexpected %s token [%s] when in state [%s]", this.g.getClass().getSimpleName(), this.g, b));
                    }
                }

                final int t0() {
                    return this.r.size();
                }

                public final String toString() {
                    StringBuilder sbB = P.b("TreeBuilder{currentToken=");
                    sbB.append(this.g);
                    sbB.append(", state=");
                    sbB.append(this.l);
                    sbB.append(", currentElement=");
                    sbB.append(a());
                    sbB.append('}');
                    return sbB.toString();
                }

                final void u(boolean z2) {
                    this.u = z2;
                }

                final void u0(B b) {
                    this.l = b;
                }

                final boolean v() {
                    return this.u;
                }

                final void w(String str) {
                    while (com.github.catvod.spider.merge.FM.J.b.c(a().i0(), C)) {
                        if (str != null && b(str)) {
                            return;
                        } else {
                            b0();
                        }
                    }
                }

                final void x(boolean z2) {
                    String[] strArr = z2 ? D : C;
                    while (com.github.catvod.spider.merge.FM.J.b.c(a().i0(), strArr)) {
                        b0();
                    }
                }

                final com.github.catvod.spider.merge.FM.K.m y(String str) {
                    for (int size = this.q.size() - 1; size >= 0; size--) {
                        com.github.catvod.spider.merge.FM.K.m mVar = this.q.get(size);
                        if (mVar == null) {
                            return null;
                        }
                        if (mVar.i0().equals(str)) {
                            return mVar;
                        }
                    }
                    return null;
                }

                @Nullable
                final com.github.catvod.spider.merge.FM.K.p z() {
                    return this.p;
                }
            }
