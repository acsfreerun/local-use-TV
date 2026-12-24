            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.w0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0151w0 extends j1 {
                C0151w0() {
                    super("AfterAttributeName", 35, null);
                }

                /* JADX WARN: Code duplicated, block: B:30:0x004f  */
                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    j1 j1Var;
                    C0116e0 c0116e0 = j1.a;
                    C0149v0 c0149v0 = j1.I;
                    char cF = c0107a.f();
                    if (cF == 0) {
                        t.r(this);
                        t.k.k((char) 65533);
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
                                            t.r(this);
                                            t.k.x();
                                            t.k.k(cF);
                                            break;
                                        case '=':
                                            j1Var = j1.K;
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
                            j1Var = j1.P;
                            t.v(j1Var);
                            return;
                        }
                        t.r(this);
                        t.k.x();
                        t.k.k(cF);
                    }
                    t.v(c0149v0);
                }
            }
