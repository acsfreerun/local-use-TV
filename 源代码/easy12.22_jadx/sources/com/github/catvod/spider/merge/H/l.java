            package com.github.catvod.spider.merge.H;
            
            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* JADX INFO: loaded from: classes.dex */
            abstract class l {
                public static final C0258s A;
                public static final C0259t B;
                public static final C0260u C;
                public static final C0262w D;
                public static final C0263x E;
                public static final C0264y F;
                public static final C0265z G;
                public static final A H;
                public static final B I;
                public static final C J;
                public static final D K;
                public static final E L;
                public static final F M;
                public static final H N;
                public static final I O;
                public static final J P;
                public static final K Q;
                public static final L R;
                public static final M S;
                public static final N T;
                public static final O U;
                public static final P V;
                public static final Q W;
                public static final S X;
                public static final T Y;
                public static final U Z;
                public static final C0251k a;
                public static final V a0;
                public static final C0261v b;
                public static final W b0;
                public static final G c;
                public static final X c0;
                public static final R d;
                public static final Y d0;
                public static final c0 e;
                public static final Z e0;
                public static final l0 f;
                public static final a0 f0;
                public static final m0 g;
                public static final b0 g0;
                public static final n0 h;
                public static final d0 h0;
                public static final o0 i;
                public static final e0 i0;
                public static final C0241a j;
                public static final f0 j0;
                public static final C0242b k;
                public static final g0 k0;
                public static final C0243c l;
                public static final h0 l0;
                public static final C0244d m;
                public static final i0 m0;
                public static final C0245e n;
                public static final j0 n0;
                public static final C0246f o;
                public static final k0 o0;
                public static final C0247g p;
                static final char[] p0;
                public static final C0248h q;
                static final char[] q0;
                public static final C0249i r;
                private static final String r0;
                public static final C0250j s;
                private static final /* synthetic */ l[] s0;
                public static final C0003l t;
                public static final C0252m u;
                public static final C0253n v;
                public static final C0254o w;
                public static final C0255p x;
                public static final C0256q y;
                public static final C0257r z;

                final enum A extends l {
                    A() {
                        super("BeforeAttributeName", 33, null);
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        C0251k c0251k = l.a;
                        B b = l.I;
                        char cF = aVar.f();
                        if (cF == 0) {
                            aVar.P();
                            kVar.r(this);
                            kVar.k.x();
                        } else {
                            if (cF == ' ') {
                                return;
                            }
                            if (cF != '\"' && cF != '\'') {
                                if (cF == '/') {
                                    kVar.v(l.P);
                                    return;
                                }
                                if (cF != 65535) {
                                    if (cF == '\t' || cF == '\n' || cF == '\f' || cF == '\r') {
                                        return;
                                    }
                                    switch (cF) {
                                        case '<':
                                            aVar.P();
                                            kVar.r(this);
                                            kVar.p();
                                            break;
                                        case '=':
                                            kVar.r(this);
                                            kVar.k.x();
                                            kVar.k.k(cF);
                                            break;
                                        case '>':
                                            kVar.p();
                                            break;
                                        default:
                                            kVar.k.x();
                                            aVar.P();
                                            break;
                                    }
                                }
                                kVar.q(this);
                                kVar.v(c0251k);
                                return;
                            }
                            kVar.r(this);
                            kVar.k.x();
                            kVar.k.k(cF);
                        }
                        kVar.v(b);
                    }
                }

                final enum B extends l {
                    B() {
                        super("AttributeName", 34, null);
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        C0251k c0251k = l.a;
                        kVar.k.l(aVar.r(l.p0));
                        char cF = aVar.f();
                        if (cF != '\t' && cF != '\n' && cF != '\f' && cF != '\r' && cF != ' ') {
                            if (cF == '\"' || cF == '\'') {
                                kVar.r(this);
                            } else {
                                if (cF != '/') {
                                    if (cF != 65535) {
                                        switch (cF) {
                                            case '<':
                                                kVar.r(this);
                                                break;
                                            case '=':
                                                lVar = l.K;
                                                break;
                                            case '>':
                                                kVar.p();
                                                break;
                                        }
                                    }
                                    kVar.q(this);
                                    kVar.v(c0251k);
                                    return;
                                }
                                lVar = l.P;
                            }
                            kVar.k.k(cF);
                            return;
                        }
                        lVar = l.J;
                        kVar.v(lVar);
                    }
                }

                final enum C extends l {
                    C() {
                        super("AfterAttributeName", 35, null);
                    }

                    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        C0251k c0251k = l.a;
                        B b = l.I;
                        char cF = aVar.f();
                        if (cF == 0) {
                            kVar.r(this);
                            kVar.k.k((char) 65533);
                        } else {
                            if (cF == ' ') {
                                return;
                            }
                            if (cF != '\"' && cF != '\'') {
                                if (cF != '/') {
                                    if (cF != 65535) {
                                        if (cF == '\t' || cF == '\n' || cF == '\f' || cF == '\r') {
                                            return;
                                        }
                                        switch (cF) {
                                            case '<':
                                                kVar.r(this);
                                                kVar.k.x();
                                                kVar.k.k(cF);
                                                break;
                                            case '=':
                                                lVar = l.K;
                                                break;
                                            case '>':
                                                kVar.p();
                                                break;
                                            default:
                                                kVar.k.x();
                                                aVar.P();
                                                break;
                                        }
                                    }
                                    kVar.q(this);
                                    kVar.v(c0251k);
                                    return;
                                }
                                lVar = l.P;
                                kVar.v(lVar);
                                return;
                            }
                            kVar.r(this);
                            kVar.k.x();
                            kVar.k.k(cF);
                        }
                        kVar.v(b);
                    }
                }

                final enum D extends l {
                    D() {
                        super("BeforeAttributeValue", 36, null);
                    }

                    /* JADX WARN: Code duplicated, block: B:31:0x004c  */
                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        C0251k c0251k = l.a;
                        H h = l.N;
                        char cF = aVar.f();
                        if (cF != 0) {
                            if (cF != ' ') {
                                if (cF == '\"') {
                                    lVar = l.L;
                                } else {
                                    if (cF != '`') {
                                        if (cF == 65535) {
                                            kVar.q(this);
                                        } else {
                                            if (cF == '\t' || cF == '\n' || cF == '\f' || cF == '\r') {
                                                return;
                                            }
                                            if (cF != '&') {
                                                if (cF != '\'') {
                                                    switch (cF) {
                                                        case '<':
                                                        case '=':
                                                            kVar.r(this);
                                                            kVar.k.m(cF);
                                                            break;
                                                        case '>':
                                                            kVar.r(this);
                                                            break;
                                                    }
                                                } else {
                                                    lVar = l.M;
                                                }
                                            }
                                            aVar.P();
                                        }
                                        kVar.p();
                                        kVar.v(c0251k);
                                        return;
                                    }
                                    kVar.r(this);
                                    kVar.k.m(cF);
                                }
                                kVar.v(lVar);
                                return;
                            }
                            return;
                        }
                        kVar.r(this);
                        kVar.k.m((char) 65533);
                        kVar.v(h);
                    }
                }

                final enum E extends l {
                    E() {
                        super("AttributeValue_doubleQuoted", 37, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        i.h hVar;
                        l lVar;
                        String strG = aVar.g(false);
                        if (strG.length() > 0) {
                            kVar.k.n(strG);
                        } else {
                            kVar.k.z();
                        }
                        char cF = aVar.f();
                        if (cF != 0) {
                            if (cF == '\"') {
                                lVar = l.O;
                            } else {
                                if (cF == '&') {
                                    int[] iArrE = kVar.e('\"', true);
                                    i.h hVar2 = kVar.k;
                                    if (iArrE != null) {
                                        hVar2.o(iArrE);
                                        return;
                                    } else {
                                        hVar2.m('&');
                                        return;
                                    }
                                }
                                if (cF != 65535) {
                                    hVar = kVar.k;
                                } else {
                                    kVar.q(this);
                                    lVar = l.a;
                                }
                            }
                            kVar.v(lVar);
                            return;
                        }
                        kVar.r(this);
                        hVar = kVar.k;
                        cF = 65533;
                        hVar.m(cF);
                    }
                }

                final enum F extends l {
                    F() {
                        super("AttributeValue_singleQuoted", 38, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        i.h hVar;
                        l lVar;
                        String strG = aVar.g(true);
                        if (strG.length() > 0) {
                            kVar.k.n(strG);
                        } else {
                            kVar.k.z();
                        }
                        char cF = aVar.f();
                        if (cF != 0) {
                            if (cF == 65535) {
                                kVar.q(this);
                                lVar = l.a;
                            } else {
                                if (cF == '&') {
                                    int[] iArrE = kVar.e('\'', true);
                                    i.h hVar2 = kVar.k;
                                    if (iArrE != null) {
                                        hVar2.o(iArrE);
                                        return;
                                    } else {
                                        hVar2.m('&');
                                        return;
                                    }
                                }
                                if (cF != '\'') {
                                    hVar = kVar.k;
                                } else {
                                    lVar = l.O;
                                }
                            }
                            kVar.v(lVar);
                            return;
                        }
                        kVar.r(this);
                        hVar = kVar.k;
                        cF = 65533;
                        hVar.m(cF);
                    }
                }

                final enum G extends l {
                    G() {
                        super("Rcdata", 2, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        char cU = aVar.u();
                        if (cU == 0) {
                            kVar.r(this);
                            aVar.a();
                            kVar.j((char) 65533);
                            return;
                        }
                        if (cU == '&') {
                            lVar = l.d;
                        } else {
                            if (cU != '<') {
                                if (cU != 65535) {
                                    kVar.l(aVar.h());
                                    return;
                                } else {
                                    kVar.k(new i.e());
                                    return;
                                }
                            }
                            lVar = l.k;
                        }
                        kVar.a(lVar);
                    }
                }

                final enum H extends l {
                    H() {
                        super("AttributeValue_unquoted", 39, null);
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        i.h hVar;
                        C0251k c0251k = l.a;
                        String strR = aVar.r(l.q0);
                        if (strR.length() > 0) {
                            kVar.k.n(strR);
                        }
                        char cF = aVar.f();
                        if (cF != 0) {
                            if (cF != ' ') {
                                if (cF != '\"' && cF != '`') {
                                    if (cF == 65535) {
                                        kVar.q(this);
                                    } else if (cF != '\t' && cF != '\n' && cF != '\f' && cF != '\r') {
                                        if (cF == '&') {
                                            int[] iArrE = kVar.e('>', true);
                                            i.h hVar2 = kVar.k;
                                            if (iArrE != null) {
                                                hVar2.o(iArrE);
                                                return;
                                            } else {
                                                hVar2.m('&');
                                                return;
                                            }
                                        }
                                        if (cF != '\'') {
                                            switch (cF) {
                                                case '<':
                                                case '=':
                                                    kVar.r(this);
                                                    break;
                                                case '>':
                                                    kVar.p();
                                                    break;
                                            }
                                        }
                                        kVar.r(this);
                                    }
                                    kVar.v(c0251k);
                                    return;
                                }
                                kVar.r(this);
                                hVar = kVar.k;
                            }
                            kVar.v(l.H);
                            return;
                        }
                        kVar.r(this);
                        hVar = kVar.k;
                        cF = 65533;
                        hVar.m(cF);
                    }
                }

                final enum I extends l {
                    I() {
                        super("AfterAttributeValue_quoted", 40, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        C0251k c0251k = l.a;
                        A a = l.H;
                        char cF = aVar.f();
                        if (cF != '\t' && cF != '\n' && cF != '\f' && cF != '\r' && cF != ' ') {
                            if (cF == '/') {
                                kVar.v(l.P);
                                return;
                            }
                            if (cF == '>') {
                                kVar.p();
                            } else if (cF != 65535) {
                                aVar.P();
                                kVar.r(this);
                            } else {
                                kVar.q(this);
                            }
                            kVar.v(c0251k);
                            return;
                        }
                        kVar.v(a);
                    }
                }

                final enum J extends l {
                    J() {
                        super("SelfClosingStartTag", 41, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        C0251k c0251k = l.a;
                        char cF = aVar.f();
                        if (cF == '>') {
                            kVar.k.m = true;
                            kVar.p();
                        } else {
                            if (cF != 65535) {
                                aVar.P();
                                kVar.r(this);
                                kVar.v(l.H);
                                return;
                            }
                            kVar.q(this);
                        }
                        kVar.v(c0251k);
                    }
                }

                final enum K extends l {
                    K() {
                        super("BogusComment", 42, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        kVar.n.l(aVar.p('>'));
                        char cU = aVar.u();
                        if (cU == '>' || cU == 65535) {
                            aVar.f();
                            kVar.n();
                            kVar.v(l.a);
                        }
                    }
                }

                final enum L extends l {
                    L() {
                        super("MarkupDeclarationOpen", 43, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        if (aVar.C("--")) {
                            kVar.n.h();
                            lVar = l.S;
                        } else if (aVar.D("DOCTYPE")) {
                            lVar = l.Y;
                        } else if (aVar.C("[CDATA[")) {
                            kVar.i();
                            lVar = l.o0;
                        } else {
                            kVar.r(this);
                            kVar.f();
                            lVar = l.Q;
                        }
                        kVar.v(lVar);
                    }
                }

                final enum M extends l {
                    M() {
                        super("CommentStart", 44, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        C0251k c0251k = l.a;
                        O o = l.U;
                        char cF = aVar.f();
                        if (cF != 0) {
                            if (cF == '-') {
                                kVar.v(l.T);
                                return;
                            }
                            if (cF == '>') {
                                kVar.r(this);
                            } else if (cF != 65535) {
                                aVar.P();
                            } else {
                                kVar.q(this);
                            }
                            kVar.n();
                            kVar.v(c0251k);
                            return;
                        }
                        kVar.r(this);
                        kVar.n.k((char) 65533);
                        kVar.v(o);
                    }
                }

                final enum N extends l {
                    N() {
                        super("CommentStartDash", 45, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        C0251k c0251k = l.a;
                        O o = l.U;
                        char cF = aVar.f();
                        if (cF != 0) {
                            if (cF == '-') {
                                kVar.v(l.W);
                                return;
                            }
                            if (cF == '>') {
                                kVar.r(this);
                            } else if (cF != 65535) {
                                kVar.n.k(cF);
                            } else {
                                kVar.q(this);
                            }
                            kVar.n();
                            kVar.v(c0251k);
                            return;
                        }
                        kVar.r(this);
                        kVar.n.k((char) 65533);
                        kVar.v(o);
                    }
                }

                final enum O extends l {
                    O() {
                        super("Comment", 46, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        char cU = aVar.u();
                        if (cU == 0) {
                            kVar.r(this);
                            aVar.a();
                            kVar.n.k((char) 65533);
                        } else if (cU == '-') {
                            kVar.a(l.V);
                        } else {
                            if (cU != 65535) {
                                kVar.n.l(aVar.q('-', 0));
                                return;
                            }
                            kVar.q(this);
                            kVar.n();
                            kVar.v(l.a);
                        }
                    }
                }

                final enum P extends l {
                    P() {
                        super("CommentEndDash", 47, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        O o = l.U;
                        char cF = aVar.f();
                        if (cF != 0) {
                            if (cF == '-') {
                                lVar = l.W;
                            } else if (cF != 65535) {
                                i.c cVar = kVar.n;
                                cVar.k('-');
                                cVar.k(cF);
                            } else {
                                kVar.q(this);
                                kVar.n();
                                lVar = l.a;
                            }
                            kVar.v(lVar);
                            return;
                        }
                        kVar.r(this);
                        i.c cVar2 = kVar.n;
                        cVar2.k('-');
                        cVar2.k((char) 65533);
                        kVar.v(o);
                    }
                }

                final enum Q extends l {
                    Q() {
                        super("CommentEnd", 48, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        C0251k c0251k = l.a;
                        O o = l.U;
                        char cF = aVar.f();
                        if (cF != 0) {
                            if (cF == '!') {
                                kVar.v(l.X);
                                return;
                            }
                            if (cF == '-') {
                                kVar.n.k('-');
                                return;
                            }
                            if (cF != '>') {
                                if (cF != 65535) {
                                    i.c cVar = kVar.n;
                                    cVar.l("--");
                                    cVar.k(cF);
                                } else {
                                    kVar.q(this);
                                }
                            }
                            kVar.n();
                            kVar.v(c0251k);
                            return;
                        }
                        kVar.r(this);
                        i.c cVar2 = kVar.n;
                        cVar2.l("--");
                        cVar2.k((char) 65533);
                        kVar.v(o);
                    }
                }

                final enum R extends l {
                    R() {
                        super("CharacterReferenceInRcdata", 3, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l.a(kVar, l.c);
                    }
                }

                final enum S extends l {
                    S() {
                        super("CommentEndBang", 49, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        C0251k c0251k = l.a;
                        O o = l.U;
                        char cF = aVar.f();
                        if (cF != 0) {
                            if (cF == '-') {
                                kVar.n.l("--!");
                                kVar.v(l.V);
                                return;
                            }
                            if (cF != '>') {
                                if (cF != 65535) {
                                    i.c cVar = kVar.n;
                                    cVar.l("--!");
                                    cVar.k(cF);
                                } else {
                                    kVar.q(this);
                                }
                            }
                            kVar.n();
                            kVar.v(c0251k);
                            return;
                        }
                        kVar.r(this);
                        i.c cVar2 = kVar.n;
                        cVar2.l("--!");
                        cVar2.k((char) 65533);
                        kVar.v(o);
                    }
                }

                final enum T extends l {
                    T() {
                        super("Doctype", 50, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        U u = l.Z;
                        char cF = aVar.f();
                        if (cF != '\t' && cF != '\n' && cF != '\f' && cF != '\r' && cF != ' ') {
                            if (cF != '>') {
                                if (cF != 65535) {
                                    kVar.r(this);
                                } else {
                                    kVar.q(this);
                                }
                            }
                            kVar.r(this);
                            kVar.g();
                            kVar.m.h = true;
                            kVar.o();
                            kVar.v(l.a);
                            return;
                        }
                        kVar.v(u);
                    }
                }

                final enum U extends l {
                    U() {
                        super("BeforeDoctypeName", 51, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        V v = l.a0;
                        if (aVar.H()) {
                            kVar.g();
                            kVar.v(v);
                            return;
                        }
                        char cF = aVar.f();
                        if (cF == 0) {
                            kVar.r(this);
                            kVar.g();
                            kVar.m.d.append((char) 65533);
                        } else {
                            if (cF == ' ') {
                                return;
                            }
                            if (cF == 65535) {
                                kVar.q(this);
                                kVar.g();
                                kVar.m.h = true;
                                kVar.o();
                                kVar.v(l.a);
                                return;
                            }
                            if (cF == '\t' || cF == '\n' || cF == '\f' || cF == '\r') {
                                return;
                            }
                            kVar.g();
                            kVar.m.d.append(cF);
                        }
                        kVar.v(v);
                    }
                }

                final enum V extends l {
                    V() {
                        super("DoctypeName", 52, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        StringBuilder sb;
                        C0251k c0251k = l.a;
                        if (aVar.J()) {
                            kVar.m.d.append(aVar.k());
                            return;
                        }
                        char cF = aVar.f();
                        if (cF != 0) {
                            if (cF != ' ') {
                                if (cF != '>') {
                                    if (cF == 65535) {
                                        kVar.q(this);
                                        kVar.m.h = true;
                                    } else if (cF != '\t' && cF != '\n' && cF != '\f' && cF != '\r') {
                                        sb = kVar.m.d;
                                    }
                                }
                                kVar.o();
                                kVar.v(c0251k);
                                return;
                            }
                            kVar.v(l.b0);
                            return;
                        }
                        kVar.r(this);
                        sb = kVar.m.d;
                        cF = 65533;
                        sb.append(cF);
                    }
                }

                final enum W extends l {
                    W() {
                        super("AfterDoctypeName", 53, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        C0251k c0251k = l.a;
                        if (aVar.w()) {
                            kVar.q(this);
                            kVar.m.h = true;
                            kVar.o();
                            kVar.v(c0251k);
                            return;
                        }
                        if (aVar.F('\t', '\n', '\r', '\f', ' ')) {
                            aVar.a();
                            return;
                        }
                        if (aVar.E('>')) {
                            kVar.o();
                            kVar.a(c0251k);
                            return;
                        }
                        if (aVar.D("PUBLIC")) {
                            kVar.m.e = "PUBLIC";
                            lVar = l.c0;
                        } else {
                            if (!aVar.D("SYSTEM")) {
                                kVar.r(this);
                                kVar.m.h = true;
                                kVar.a(l.n0);
                                return;
                            }
                            kVar.m.e = "SYSTEM";
                            lVar = l.i0;
                        }
                        kVar.v(lVar);
                    }
                }

                final enum X extends l {
                    X() {
                        super("AfterDoctypePublicKeyword", 54, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        C0251k c0251k = l.a;
                        char cF = aVar.f();
                        if (cF == '\t' || cF == '\n' || cF == '\f' || cF == '\r' || cF == ' ') {
                            lVar = l.d0;
                        } else if (cF == '\"') {
                            kVar.r(this);
                            lVar = l.e0;
                        } else {
                            if (cF != '\'') {
                                if (cF == '>') {
                                    kVar.r(this);
                                } else if (cF != 65535) {
                                    kVar.r(this);
                                    kVar.m.h = true;
                                    lVar = l.n0;
                                } else {
                                    kVar.q(this);
                                }
                                kVar.m.h = true;
                                kVar.o();
                                kVar.v(c0251k);
                                return;
                            }
                            kVar.r(this);
                            lVar = l.f0;
                        }
                        kVar.v(lVar);
                    }
                }

                final enum Y extends l {
                    Y() {
                        super("BeforeDoctypePublicIdentifier", 55, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        C0251k c0251k = l.a;
                        char cF = aVar.f();
                        if (cF == '\t' || cF == '\n' || cF == '\f' || cF == '\r' || cF == ' ') {
                            return;
                        }
                        if (cF == '\"') {
                            lVar = l.e0;
                        } else {
                            if (cF != '\'') {
                                if (cF == '>') {
                                    kVar.r(this);
                                } else if (cF != 65535) {
                                    kVar.r(this);
                                    kVar.m.h = true;
                                    lVar = l.n0;
                                } else {
                                    kVar.q(this);
                                }
                                kVar.m.h = true;
                                kVar.o();
                                kVar.v(c0251k);
                                return;
                            }
                            lVar = l.f0;
                        }
                        kVar.v(lVar);
                    }
                }

                final enum Z extends l {
                    Z() {
                        super("DoctypePublicIdentifier_doubleQuoted", 56, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        StringBuilder sb;
                        C0251k c0251k = l.a;
                        char cF = aVar.f();
                        if (cF != 0) {
                            if (cF == '\"') {
                                kVar.v(l.g0);
                                return;
                            }
                            if (cF == '>') {
                                kVar.r(this);
                            } else if (cF != 65535) {
                                sb = kVar.m.f;
                            } else {
                                kVar.q(this);
                            }
                            kVar.m.h = true;
                            kVar.o();
                            kVar.v(c0251k);
                            return;
                        }
                        kVar.r(this);
                        sb = kVar.m.f;
                        cF = 65533;
                        sb.append(cF);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$a, reason: case insensitive filesystem */
                final enum C0241a extends l {
                    C0241a() {
                        super("TagName", 9, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        C0251k c0251k = l.a;
                        kVar.k.q(aVar.n());
                        char cF = aVar.f();
                        if (cF == 0) {
                            kVar.k.q(l.r0);
                            return;
                        }
                        if (cF == ' ') {
                            lVar = l.H;
                        } else {
                            if (cF != '/') {
                                if (cF != '<') {
                                    if (cF != '>') {
                                        if (cF != 65535) {
                                            if (cF != '\t' && cF != '\n' && cF != '\f' && cF != '\r') {
                                                kVar.k.p(cF);
                                                return;
                                            }
                                            lVar = l.H;
                                        } else {
                                            kVar.q(this);
                                        }
                                    }
                                    kVar.v(c0251k);
                                    return;
                                }
                                aVar.P();
                                kVar.r(this);
                                kVar.p();
                                kVar.v(c0251k);
                                return;
                            }
                            lVar = l.P;
                        }
                        kVar.v(lVar);
                    }
                }

                final enum a0 extends l {
                    a0() {
                        super("DoctypePublicIdentifier_singleQuoted", 57, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        StringBuilder sb;
                        C0251k c0251k = l.a;
                        char cF = aVar.f();
                        if (cF != 0) {
                            if (cF == '\'') {
                                kVar.v(l.g0);
                                return;
                            }
                            if (cF == '>') {
                                kVar.r(this);
                            } else if (cF != 65535) {
                                sb = kVar.m.f;
                            } else {
                                kVar.q(this);
                            }
                            kVar.m.h = true;
                            kVar.o();
                            kVar.v(c0251k);
                            return;
                        }
                        kVar.r(this);
                        sb = kVar.m.f;
                        cF = 65533;
                        sb.append(cF);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$b, reason: case insensitive filesystem */
                final enum C0242b extends l {
                    C0242b() {
                        super("RcdataLessthanSign", 10, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        if (aVar.E('/')) {
                            kVar.i();
                            kVar.a(l.l);
                            return;
                        }
                        if (!aVar.H() || kVar.b() == null || aVar.t(kVar.c())) {
                            kVar.l("<");
                            lVar = l.c;
                        } else {
                            i.h hVarH = kVar.h(false);
                            hVarH.v(kVar.b());
                            kVar.k = hVarH;
                            kVar.p();
                            lVar = l.h;
                        }
                        kVar.v(lVar);
                    }
                }

                final enum b0 extends l {
                    b0() {
                        super("AfterDoctypePublicIdentifier", 58, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        C0251k c0251k = l.a;
                        char cF = aVar.f();
                        if (cF == '\t' || cF == '\n' || cF == '\f' || cF == '\r' || cF == ' ') {
                            lVar = l.h0;
                        } else if (cF == '\"') {
                            kVar.r(this);
                            lVar = l.k0;
                        } else {
                            if (cF != '\'') {
                                if (cF != '>') {
                                    if (cF != 65535) {
                                        kVar.r(this);
                                        kVar.m.h = true;
                                        lVar = l.n0;
                                    } else {
                                        kVar.q(this);
                                        kVar.m.h = true;
                                    }
                                }
                                kVar.o();
                                kVar.v(c0251k);
                                return;
                            }
                            kVar.r(this);
                            lVar = l.l0;
                        }
                        kVar.v(lVar);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$c, reason: case insensitive filesystem */
                final enum C0243c extends l {
                    C0243c() {
                        super("RCDATAEndTagOpen", 11, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        if (!aVar.H()) {
                            kVar.l("</");
                            kVar.v(l.c);
                        } else {
                            kVar.h(false);
                            kVar.k.p(aVar.u());
                            kVar.h.append(aVar.u());
                            kVar.a(l.m);
                        }
                    }
                }

                final enum c0 extends l {
                    c0() {
                        super("Rawtext", 4, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l.b(kVar, aVar, this, l.n);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$d, reason: case insensitive filesystem */
                final enum C0244d extends l {
                    C0244d() {
                        super("RCDATAEndTagName", 12, null);
                    }

                    private void h(k kVar, a aVar) {
                        kVar.l("</");
                        kVar.m(kVar.h);
                        aVar.P();
                        kVar.v(l.c);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        if (aVar.H()) {
                            String strK = aVar.k();
                            kVar.k.q(strK);
                            kVar.h.append(strK);
                            return;
                        }
                        char cF = aVar.f();
                        if (cF == '\t' || cF == '\n' || cF == '\f' || cF == '\r' || cF == ' ') {
                            if (kVar.t()) {
                                lVar = l.H;
                                kVar.v(lVar);
                                return;
                            }
                            h(kVar, aVar);
                        }
                        if (cF == '/') {
                            if (kVar.t()) {
                                lVar = l.P;
                                kVar.v(lVar);
                                return;
                            }
                            h(kVar, aVar);
                        }
                        if (cF == '>' && kVar.t()) {
                            kVar.p();
                            lVar = l.a;
                            kVar.v(lVar);
                            return;
                        }
                        h(kVar, aVar);
                    }
                }

                final enum d0 extends l {
                    d0() {
                        super("BetweenDoctypePublicAndSystemIdentifiers", 59, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        C0251k c0251k = l.a;
                        char cF = aVar.f();
                        if (cF == '\t' || cF == '\n' || cF == '\f' || cF == '\r' || cF == ' ') {
                            return;
                        }
                        if (cF == '\"') {
                            kVar.r(this);
                            lVar = l.k0;
                        } else {
                            if (cF != '\'') {
                                if (cF != '>') {
                                    if (cF != 65535) {
                                        kVar.r(this);
                                        kVar.m.h = true;
                                        lVar = l.n0;
                                    } else {
                                        kVar.q(this);
                                        kVar.m.h = true;
                                    }
                                }
                                kVar.o();
                                kVar.v(c0251k);
                                return;
                            }
                            kVar.r(this);
                            lVar = l.l0;
                        }
                        kVar.v(lVar);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$e, reason: case insensitive filesystem */
                final enum C0245e extends l {
                    C0245e() {
                        super("RawtextLessthanSign", 13, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        if (aVar.E('/')) {
                            kVar.i();
                            kVar.a(l.o);
                        } else {
                            kVar.j('<');
                            kVar.v(l.e);
                        }
                    }
                }

                final enum e0 extends l {
                    e0() {
                        super("AfterDoctypeSystemKeyword", 60, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        C0251k c0251k = l.a;
                        char cF = aVar.f();
                        if (cF == '\t' || cF == '\n' || cF == '\f' || cF == '\r' || cF == ' ') {
                            lVar = l.j0;
                        } else if (cF == '\"') {
                            kVar.r(this);
                            lVar = l.k0;
                        } else {
                            if (cF != '\'') {
                                if (cF == '>') {
                                    kVar.r(this);
                                } else {
                                    if (cF != 65535) {
                                        kVar.r(this);
                                        kVar.m.h = true;
                                        kVar.o();
                                        return;
                                    }
                                    kVar.q(this);
                                }
                                kVar.m.h = true;
                                kVar.o();
                                kVar.v(c0251k);
                                return;
                            }
                            kVar.r(this);
                            lVar = l.l0;
                        }
                        kVar.v(lVar);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$f, reason: case insensitive filesystem */
                final enum C0246f extends l {
                    C0246f() {
                        super("RawtextEndTagOpen", 14, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l.d(kVar, aVar, l.p, l.e);
                    }
                }

                final enum f0 extends l {
                    f0() {
                        super("BeforeDoctypeSystemIdentifier", 61, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        C0251k c0251k = l.a;
                        char cF = aVar.f();
                        if (cF == '\t' || cF == '\n' || cF == '\f' || cF == '\r' || cF == ' ') {
                            return;
                        }
                        if (cF == '\"') {
                            lVar = l.k0;
                        } else {
                            if (cF != '\'') {
                                if (cF == '>') {
                                    kVar.r(this);
                                } else if (cF != 65535) {
                                    kVar.r(this);
                                    kVar.m.h = true;
                                    lVar = l.n0;
                                } else {
                                    kVar.q(this);
                                }
                                kVar.m.h = true;
                                kVar.o();
                                kVar.v(c0251k);
                                return;
                            }
                            lVar = l.l0;
                        }
                        kVar.v(lVar);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$g, reason: case insensitive filesystem */
                final enum C0247g extends l {
                    C0247g() {
                        super("RawtextEndTagName", 15, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l.e(kVar, aVar, l.e);
                    }
                }

                final enum g0 extends l {
                    g0() {
                        super("DoctypeSystemIdentifier_doubleQuoted", 62, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        StringBuilder sb;
                        C0251k c0251k = l.a;
                        char cF = aVar.f();
                        if (cF != 0) {
                            if (cF == '\"') {
                                kVar.v(l.m0);
                                return;
                            }
                            if (cF == '>') {
                                kVar.r(this);
                            } else if (cF != 65535) {
                                sb = kVar.m.g;
                            } else {
                                kVar.q(this);
                            }
                            kVar.m.h = true;
                            kVar.o();
                            kVar.v(c0251k);
                            return;
                        }
                        kVar.r(this);
                        sb = kVar.m.g;
                        cF = 65533;
                        sb.append(cF);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$h, reason: case insensitive filesystem */
                final enum C0248h extends l {
                    C0248h() {
                        super("ScriptDataLessthanSign", 16, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        char cF = aVar.f();
                        if (cF == '!') {
                            kVar.l("<!");
                            lVar = l.t;
                        } else if (cF != '/') {
                            kVar.l("<");
                            if (cF != 65535) {
                                aVar.P();
                                lVar = l.f;
                            } else {
                                kVar.q(this);
                                lVar = l.a;
                            }
                        } else {
                            kVar.i();
                            lVar = l.r;
                        }
                        kVar.v(lVar);
                    }
                }

                final enum h0 extends l {
                    h0() {
                        super("DoctypeSystemIdentifier_singleQuoted", 63, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        StringBuilder sb;
                        C0251k c0251k = l.a;
                        char cF = aVar.f();
                        if (cF != 0) {
                            if (cF == '\'') {
                                kVar.v(l.m0);
                                return;
                            }
                            if (cF == '>') {
                                kVar.r(this);
                            } else if (cF != 65535) {
                                sb = kVar.m.g;
                            } else {
                                kVar.q(this);
                            }
                            kVar.m.h = true;
                            kVar.o();
                            kVar.v(c0251k);
                            return;
                        }
                        kVar.r(this);
                        sb = kVar.m.g;
                        cF = 65533;
                        sb.append(cF);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$i, reason: case insensitive filesystem */
                final enum C0249i extends l {
                    C0249i() {
                        super("ScriptDataEndTagOpen", 17, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l.d(kVar, aVar, l.s, l.f);
                    }
                }

                final enum i0 extends l {
                    i0() {
                        super("AfterDoctypeSystemIdentifier", 64, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        C0251k c0251k = l.a;
                        char cF = aVar.f();
                        if (cF == '\t' || cF == '\n' || cF == '\f' || cF == '\r' || cF == ' ') {
                            return;
                        }
                        if (cF != '>') {
                            if (cF != 65535) {
                                kVar.r(this);
                                kVar.v(l.n0);
                                return;
                            } else {
                                kVar.q(this);
                                kVar.m.h = true;
                            }
                        }
                        kVar.o();
                        kVar.v(c0251k);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$j, reason: case insensitive filesystem */
                final enum C0250j extends l {
                    C0250j() {
                        super("ScriptDataEndTagName", 18, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l.e(kVar, aVar, l.f);
                    }
                }

                final enum j0 extends l {
                    j0() {
                        super("BogusDoctype", 65, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        C0251k c0251k = l.a;
                        char cF = aVar.f();
                        if (cF == '>' || cF == 65535) {
                            kVar.o();
                            kVar.v(c0251k);
                        }
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$k, reason: case insensitive filesystem */
                final enum C0251k extends l {
                    C0251k() {
                        super("Data", 0, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        char cU = aVar.u();
                        if (cU == 0) {
                            kVar.r(this);
                            kVar.j(aVar.f());
                            return;
                        }
                        if (cU == '&') {
                            lVar = l.b;
                        } else {
                            if (cU != '<') {
                                if (cU != 65535) {
                                    kVar.l(aVar.h());
                                    return;
                                } else {
                                    kVar.k(new i.e());
                                    return;
                                }
                            }
                            lVar = l.h;
                        }
                        kVar.a(lVar);
                    }
                }

                final enum k0 extends l {
                    k0() {
                        super("CdataSection", 66, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        kVar.h.append(aVar.o());
                        if (aVar.C("]]>") || aVar.w()) {
                            kVar.k(new i.a(kVar.h.toString()));
                            kVar.v(l.a);
                        }
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$l, reason: collision with other inner class name */
                final enum C0003l extends l {
                    C0003l() {
                        super("ScriptDataEscapeStart", 19, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        if (!aVar.E('-')) {
                            kVar.v(l.f);
                        } else {
                            kVar.j('-');
                            kVar.a(l.u);
                        }
                    }
                }

                final enum l0 extends l {
                    l0() {
                        super("ScriptData", 5, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l.b(kVar, aVar, this, l.q);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$m, reason: case insensitive filesystem */
                final enum C0252m extends l {
                    C0252m() {
                        super("ScriptDataEscapeStartDash", 20, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        if (!aVar.E('-')) {
                            kVar.v(l.f);
                        } else {
                            kVar.j('-');
                            kVar.a(l.x);
                        }
                    }
                }

                final enum m0 extends l {
                    m0() {
                        super("PLAINTEXT", 6, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        char cU = aVar.u();
                        if (cU == 0) {
                            kVar.r(this);
                            aVar.a();
                            kVar.j((char) 65533);
                        } else if (cU != 65535) {
                            kVar.l(aVar.p((char) 0));
                        } else {
                            kVar.k(new i.e());
                        }
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$n, reason: case insensitive filesystem */
                final enum C0253n extends l {
                    C0253n() {
                        super("ScriptDataEscaped", 21, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        if (aVar.w()) {
                            kVar.q(this);
                            kVar.v(l.a);
                            return;
                        }
                        char cU = aVar.u();
                        if (cU == 0) {
                            kVar.r(this);
                            aVar.a();
                            kVar.j((char) 65533);
                            return;
                        }
                        if (cU == '-') {
                            kVar.j('-');
                            lVar = l.w;
                        } else {
                            if (cU != '<') {
                                kVar.l(aVar.q('-', '<', 0));
                                return;
                            }
                            lVar = l.y;
                        }
                        kVar.a(lVar);
                    }
                }

                final enum n0 extends l {
                    n0() {
                        super("TagOpen", 7, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        l lVar2;
                        char cU = aVar.u();
                        if (cU == '!') {
                            lVar = l.R;
                        } else {
                            if (cU != '/') {
                                if (cU == '?') {
                                    kVar.f();
                                    lVar2 = l.Q;
                                } else if (aVar.H()) {
                                    kVar.h(true);
                                    lVar2 = l.j;
                                } else {
                                    kVar.r(this);
                                    kVar.j('<');
                                    lVar2 = l.a;
                                }
                                kVar.v(lVar2);
                                return;
                            }
                            lVar = l.i;
                        }
                        kVar.a(lVar);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$o, reason: case insensitive filesystem */
                final enum C0254o extends l {
                    C0254o() {
                        super("ScriptDataEscapedDash", 22, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        C0253n c0253n = l.v;
                        if (aVar.w()) {
                            kVar.q(this);
                            kVar.v(l.a);
                            return;
                        }
                        char cF = aVar.f();
                        if (cF != 0) {
                            if (cF == '-') {
                                kVar.j(cF);
                                lVar = l.x;
                            } else if (cF == '<') {
                                lVar = l.y;
                            }
                            kVar.v(lVar);
                            return;
                        }
                        kVar.r(this);
                        cF = 65533;
                        kVar.j(cF);
                        kVar.v(c0253n);
                    }
                }

                final enum o0 extends l {
                    o0() {
                        super("EndTagOpen", 8, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        C0251k c0251k = l.a;
                        if (aVar.w()) {
                            kVar.q(this);
                            kVar.l("</");
                            kVar.v(c0251k);
                            return;
                        }
                        if (aVar.H()) {
                            kVar.h(false);
                            lVar = l.j;
                        } else {
                            boolean zE = aVar.E('>');
                            kVar.r(this);
                            if (zE) {
                                kVar.a(c0251k);
                                return;
                            } else {
                                kVar.f();
                                kVar.n.k('/');
                                lVar = l.Q;
                            }
                        }
                        kVar.v(lVar);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$p, reason: case insensitive filesystem */
                final enum C0255p extends l {
                    C0255p() {
                        super("ScriptDataEscapedDashDash", 23, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        C0253n c0253n = l.v;
                        if (aVar.w()) {
                            kVar.q(this);
                            kVar.v(l.a);
                            return;
                        }
                        char cF = aVar.f();
                        if (cF != 0) {
                            if (cF == '-') {
                                kVar.j(cF);
                                return;
                            }
                            if (cF != '<') {
                                kVar.j(cF);
                                if (cF == '>') {
                                    lVar = l.f;
                                }
                            } else {
                                lVar = l.y;
                            }
                            kVar.v(lVar);
                            return;
                        }
                        kVar.r(this);
                        kVar.j((char) 65533);
                        kVar.v(c0253n);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$q, reason: case insensitive filesystem */
                final enum C0256q extends l {
                    C0256q() {
                        super("ScriptDataEscapedLessthanSign", 24, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        if (aVar.H()) {
                            kVar.i();
                            kVar.h.append(aVar.u());
                            kVar.l("<");
                            kVar.j(aVar.u());
                            lVar = l.B;
                        } else if (!aVar.E('/')) {
                            kVar.j('<');
                            kVar.v(l.v);
                            return;
                        } else {
                            kVar.i();
                            lVar = l.z;
                        }
                        kVar.a(lVar);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$r, reason: case insensitive filesystem */
                final enum C0257r extends l {
                    C0257r() {
                        super("ScriptDataEscapedEndTagOpen", 25, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        if (!aVar.H()) {
                            kVar.l("</");
                            kVar.v(l.v);
                        } else {
                            kVar.h(false);
                            kVar.k.p(aVar.u());
                            kVar.h.append(aVar.u());
                            kVar.a(l.A);
                        }
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$s, reason: case insensitive filesystem */
                final enum C0258s extends l {
                    C0258s() {
                        super("ScriptDataEscapedEndTagName", 26, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l.e(kVar, aVar, l.v);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$t, reason: case insensitive filesystem */
                final enum C0259t extends l {
                    C0259t() {
                        super("ScriptDataDoubleEscapeStart", 27, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l.f(kVar, aVar, l.C, l.v);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$u, reason: case insensitive filesystem */
                final enum C0260u extends l {
                    C0260u() {
                        super("ScriptDataDoubleEscaped", 28, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        char cU = aVar.u();
                        if (cU == 0) {
                            kVar.r(this);
                            aVar.a();
                            kVar.j((char) 65533);
                            return;
                        }
                        if (cU == '-') {
                            kVar.j(cU);
                            lVar = l.D;
                        } else {
                            if (cU != '<') {
                                if (cU != 65535) {
                                    kVar.l(aVar.q('-', '<', 0));
                                    return;
                                } else {
                                    kVar.q(this);
                                    kVar.v(l.a);
                                    return;
                                }
                            }
                            kVar.j(cU);
                            lVar = l.F;
                        }
                        kVar.a(lVar);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$v, reason: case insensitive filesystem */
                final enum C0261v extends l {
                    C0261v() {
                        super("CharacterReferenceInData", 1, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l.a(kVar, l.a);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$w, reason: case insensitive filesystem */
                final enum C0262w extends l {
                    C0262w() {
                        super("ScriptDataDoubleEscapedDash", 29, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        C0260u c0260u = l.C;
                        char cF = aVar.f();
                        if (cF != 0) {
                            if (cF == '-') {
                                kVar.j(cF);
                                lVar = l.E;
                            } else if (cF == '<') {
                                kVar.j(cF);
                                lVar = l.F;
                            } else if (cF == 65535) {
                                kVar.q(this);
                                lVar = l.a;
                            }
                            kVar.v(lVar);
                            return;
                        }
                        kVar.r(this);
                        cF = 65533;
                        kVar.j(cF);
                        kVar.v(c0260u);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$x, reason: case insensitive filesystem */
                final enum C0263x extends l {
                    C0263x() {
                        super("ScriptDataDoubleEscapedDashDash", 30, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l lVar;
                        C0260u c0260u = l.C;
                        char cF = aVar.f();
                        if (cF != 0) {
                            if (cF == '-') {
                                kVar.j(cF);
                                return;
                            }
                            if (cF == '<') {
                                kVar.j(cF);
                                lVar = l.F;
                            } else if (cF == '>') {
                                kVar.j(cF);
                                lVar = l.f;
                            } else if (cF == 65535) {
                                kVar.q(this);
                                lVar = l.a;
                            }
                            kVar.v(lVar);
                            return;
                        }
                        kVar.r(this);
                        cF = 65533;
                        kVar.j(cF);
                        kVar.v(c0260u);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$y, reason: case insensitive filesystem */
                final enum C0264y extends l {
                    C0264y() {
                        super("ScriptDataDoubleEscapedLessthanSign", 31, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        if (!aVar.E('/')) {
                            kVar.v(l.C);
                            return;
                        }
                        kVar.j('/');
                        kVar.i();
                        kVar.a(l.G);
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.l$z, reason: case insensitive filesystem */
                final enum C0265z extends l {
                    C0265z() {
                        super("ScriptDataDoubleEscapeEnd", 32, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.l
                    final void g(k kVar, a aVar) {
                        l.f(kVar, aVar, l.v, l.C);
                    }
                }

                static {
                    C0251k c0251k = new C0251k();
                    a = c0251k;
                    C0261v c0261v = new C0261v();
                    b = c0261v;
                    G g2 = new G();
                    c = g2;
                    R r2 = new R();
                    d = r2;
                    c0 c0Var = new c0();
                    e = c0Var;
                    l0 l0Var = new l0();
                    f = l0Var;
                    m0 m0Var = new m0();
                    g = m0Var;
                    n0 n0Var = new n0();
                    h = n0Var;
                    o0 o0Var = new o0();
                    i = o0Var;
                    C0241a c0241a = new C0241a();
                    j = c0241a;
                    C0242b c0242b = new C0242b();
                    k = c0242b;
                    C0243c c0243c = new C0243c();
                    l = c0243c;
                    C0244d c0244d = new C0244d();
                    m = c0244d;
                    C0245e c0245e = new C0245e();
                    n = c0245e;
                    C0246f c0246f = new C0246f();
                    o = c0246f;
                    C0247g c0247g = new C0247g();
                    p = c0247g;
                    C0248h c0248h = new C0248h();
                    q = c0248h;
                    C0249i c0249i = new C0249i();
                    r = c0249i;
                    C0250j c0250j = new C0250j();
                    s = c0250j;
                    C0003l c0003l = new C0003l();
                    t = c0003l;
                    C0252m c0252m = new C0252m();
                    u = c0252m;
                    C0253n c0253n = new C0253n();
                    v = c0253n;
                    C0254o c0254o = new C0254o();
                    w = c0254o;
                    C0255p c0255p = new C0255p();
                    x = c0255p;
                    C0256q c0256q = new C0256q();
                    y = c0256q;
                    C0257r c0257r = new C0257r();
                    z = c0257r;
                    C0258s c0258s = new C0258s();
                    A = c0258s;
                    C0259t c0259t = new C0259t();
                    B = c0259t;
                    C0260u c0260u = new C0260u();
                    C = c0260u;
                    C0262w c0262w = new C0262w();
                    D = c0262w;
                    C0263x c0263x = new C0263x();
                    E = c0263x;
                    C0264y c0264y = new C0264y();
                    F = c0264y;
                    C0265z c0265z = new C0265z();
                    G = c0265z;
                    A a2 = new A();
                    H = a2;
                    B b2 = new B();
                    I = b2;
                    C c2 = new C();
                    J = c2;
                    D d2 = new D();
                    K = d2;
                    E e2 = new E();
                    L = e2;
                    F f2 = new F();
                    M = f2;
                    H h2 = new H();
                    N = h2;
                    I i2 = new I();
                    O = i2;
                    J j2 = new J();
                    P = j2;
                    K k2 = new K();
                    Q = k2;
                    L l2 = new L();
                    R = l2;
                    M m2 = new M();
                    S = m2;
                    N n2 = new N();
                    T = n2;
                    O o2 = new O();
                    U = o2;
                    P p2 = new P();
                    V = p2;
                    Q q2 = new Q();
                    W = q2;
                    S s2 = new S();
                    X = s2;
                    T t2 = new T();
                    Y = t2;
                    U u2 = new U();
                    Z = u2;
                    V v2 = new V();
                    a0 = v2;
                    W w2 = new W();
                    b0 = w2;
                    X x2 = new X();
                    c0 = x2;
                    Y y2 = new Y();
                    d0 = y2;
                    Z z2 = new Z();
                    e0 = z2;
                    a0 a0Var = new a0();
                    f0 = a0Var;
                    b0 b0Var = new b0();
                    g0 = b0Var;
                    d0 d0Var = new d0();
                    h0 = d0Var;
                    e0 e0Var = new e0();
                    i0 = e0Var;
                    f0 f0Var = new f0();
                    j0 = f0Var;
                    g0 g0Var = new g0();
                    k0 = g0Var;
                    h0 h0Var = new h0();
                    l0 = h0Var;
                    i0 i0Var = new i0();
                    m0 = i0Var;
                    j0 j0Var = new j0();
                    n0 = j0Var;
                    k0 k0Var = new k0();
                    o0 = k0Var;
                    s0 = new l[]{c0251k, c0261v, g2, r2, c0Var, l0Var, m0Var, n0Var, o0Var, c0241a, c0242b, c0243c, c0244d, c0245e, c0246f, c0247g, c0248h, c0249i, c0250j, c0003l, c0252m, c0253n, c0254o, c0255p, c0256q, c0257r, c0258s, c0259t, c0260u, c0262w, c0263x, c0264y, c0265z, a2, b2, c2, d2, e2, f2, h2, i2, j2, k2, l2, m2, n2, o2, p2, q2, s2, t2, u2, v2, w2, x2, y2, z2, a0Var, b0Var, d0Var, e0Var, f0Var, g0Var, h0Var, i0Var, j0Var, k0Var};
                    p0 = new char[]{'\t', '\n', '\f', '\r', ' ', '\"', '\'', '/', '<', '=', '>'};
                    q0 = new char[]{0, '\t', '\n', '\f', '\r', ' ', '\"', '&', '\'', '<', '=', '>', '`'};
                    r0 = String.valueOf((char) 65533);
                }

                l(String str, int i2, C0251k c0251k) {
                    super(str, i2);
                }

                static void a(k kVar, l lVar) {
                    int[] iArrE = kVar.e(null, false);
                    if (iArrE == null) {
                        kVar.j('&');
                    } else {
                        kVar.l(new String(iArrE, 0, iArrE.length));
                    }
                    kVar.v(lVar);
                }

                static void b(k kVar, a aVar, l lVar, l lVar2) {
                    char cU = aVar.u();
                    if (cU == 0) {
                        kVar.r(lVar);
                        aVar.a();
                        kVar.j((char) 65533);
                    } else if (cU == '<') {
                        kVar.a(lVar2);
                    } else if (cU != 65535) {
                        kVar.l(aVar.m());
                    } else {
                        kVar.k(new i.e());
                    }
                }

                static void d(k kVar, a aVar, l lVar, l lVar2) {
                    if (aVar.H()) {
                        kVar.h(false);
                        kVar.v(lVar);
                    } else {
                        kVar.l("</");
                        kVar.v(lVar2);
                    }
                }

                static void e(k kVar, a aVar, l lVar) {
                    l lVar2;
                    if (aVar.J()) {
                        String strK = aVar.k();
                        kVar.k.q(strK);
                        kVar.h.append(strK);
                        return;
                    }
                    boolean z2 = false;
                    boolean z3 = true;
                    if (kVar.t() && !aVar.w()) {
                        char cF = aVar.f();
                        if (cF == '\t' || cF == '\n' || cF == '\f' || cF == '\r' || cF == ' ') {
                            lVar2 = H;
                        } else if (cF != '/') {
                            if (cF != '>') {
                                kVar.h.append(cF);
                                z2 = true;
                            } else {
                                kVar.p();
                                lVar2 = a;
                            }
                            z3 = z2;
                        } else {
                            lVar2 = P;
                        }
                        kVar.v(lVar2);
                        z3 = z2;
                    }
                    if (z3) {
                        kVar.l("</");
                        kVar.m(kVar.h);
                        kVar.v(lVar);
                    }
                }

                static void f(k kVar, a aVar, l lVar, l lVar2) {
                    if (aVar.J()) {
                        String strK = aVar.k();
                        kVar.h.append(strK);
                        kVar.l(strK);
                        return;
                    }
                    char cF = aVar.f();
                    if (cF != '\t' && cF != '\n' && cF != '\f' && cF != '\r' && cF != ' ' && cF != '/' && cF != '>') {
                        aVar.P();
                        kVar.v(lVar2);
                    } else {
                        if (kVar.h.toString().equals("script")) {
                            kVar.v(lVar);
                        } else {
                            kVar.v(lVar2);
                        }
                        kVar.j(cF);
                    }
                }

                public static l valueOf(String str) {
                    return (l) Enum.valueOf(l.class, str);
                }

                public static l[] values() {
                    return (l[]) s0.clone();
                }

                abstract void g(k kVar, a aVar);
            }
