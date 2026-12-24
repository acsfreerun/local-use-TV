            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.u0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0147u0 extends j1 {
                C0147u0() {
                    super("BeforeAttributeName", 33, null);
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:29:0x0052  */
                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    C0116e0 c0116e0 = j1.a;
                    C0149v0 c0149v0 = j1.I;
                    char cF = c0107a.f();
                    if (cF == 0) {
                        c0107a.P();
                        t.r(this);
                        t.k.x();
                    } else {
                        if (cF == ' ') {
                            return;
                        }
                        if (cF != '\"' && cF != '\'') {
                            if (cF == '/') {
                                t.v(j1.P);
                                return;
                            }
                            if (cF != 65535) {
                                if (cF == '\t' || cF == '\n' || cF == '\f' || cF == '\r') {
                                    return;
                                }
                                switch (cF) {
                                    case '<':
                                        c0107a.P();
                                        t.r(this);
                                        t.p();
                                        break;
                                    case '=':
                                        t.r(this);
                                        t.k.x();
                                        t.k.k(cF);
                                        break;
                                    case '>':
                                        t.p();
                                        break;
                                    default:
                                        t.k.x();
                                        c0107a.P();
                                        break;
                                }
                            }
                            t.q(this);
                            t.v(c0116e0);
                            return;
                        }
                        t.r(this);
                        t.k.x();
                        t.k.k(cF);
                    }
                    t.v(c0149v0);
                }
            }
