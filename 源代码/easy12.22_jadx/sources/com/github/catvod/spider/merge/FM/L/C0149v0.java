            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.v0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0149v0 extends j1 {
                C0149v0() {
                    super("AttributeName", 34, null);
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:27:0x004b  */
                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    j1 j1Var;
                    C0116e0 c0116e0 = j1.a;
                    t.k.l(c0107a.r(j1.p0));
                    char cF = c0107a.f();
                    if (cF != '\t' && cF != '\n' && cF != '\f' && cF != '\r' && cF != ' ') {
                        if (cF == '\"' || cF == '\'') {
                            t.r(this);
                        } else {
                            if (cF != '/') {
                                if (cF != 65535) {
                                    switch (cF) {
                                        case '<':
                                            t.r(this);
                                            break;
                                        case '=':
                                            j1Var = j1.K;
                                            break;
                                        case '>':
                                            t.p();
                                            break;
                                    }
                                }
                                t.q(this);
                                t.v(c0116e0);
                                return;
                            }
                            j1Var = j1.P;
                        }
                        t.k.k(cF);
                        return;
                    }
                    j1Var = j1.J;
                    t.v(j1Var);
                }
            }
