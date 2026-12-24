            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum x1 extends l3 {
                public x1() {
                    super("BeforeAttributeValue", 36);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    char cD = aVar.d();
                    b2 b2Var = l3.N;
                    if (cD == 0) {
                        t0Var.l(this);
                        t0Var.j.g((char) 65533, aVar.r() - 1, aVar.r());
                        t0Var.m(b2Var);
                        return;
                    }
                    if (cD != ' ') {
                        if (cD == '\"') {
                            t0Var.m(l3.L);
                            return;
                        }
                        if (cD != '`') {
                            e1 e1Var = l3.a;
                            if (cD == 65535) {
                                t0Var.k(this);
                                t0Var.j();
                                t0Var.m(e1Var);
                                return;
                            }
                            if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r') {
                                return;
                            }
                            if (cD == '&') {
                                aVar.u();
                                t0Var.m(b2Var);
                                return;
                            }
                            if (cD == '\'') {
                                t0Var.m(l3.M);
                                return;
                            }
                            switch (cD) {
                                case '<':
                                case '=':
                                    break;
                                case '>':
                                    t0Var.l(this);
                                    t0Var.j();
                                    t0Var.m(e1Var);
                                    break;
                                default:
                                    aVar.u();
                                    t0Var.m(b2Var);
                                    break;
                            }
                            return;
                        }
                        t0Var.l(this);
                        t0Var.j.g(cD, aVar.r() - 1, aVar.r());
                        t0Var.m(b2Var);
                    }
                }
            }
