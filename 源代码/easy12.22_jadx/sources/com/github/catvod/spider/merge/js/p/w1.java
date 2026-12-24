            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum w1 extends l3 {
                public w1() {
                    super("AfterAttributeName", 35);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    char cD = aVar.d();
                    v1 v1Var = l3.I;
                    if (cD == 0) {
                        t0Var.l(this);
                        t0Var.j.h.a((char) 65533);
                        t0Var.m(v1Var);
                        return;
                    }
                    if (cD != ' ') {
                        if (cD != '\"' && cD != '\'') {
                            if (cD == '/') {
                                t0Var.m(l3.P);
                                return;
                            }
                            e1 e1Var = l3.a;
                            if (cD == 65535) {
                                t0Var.k(this);
                                t0Var.m(e1Var);
                                return;
                            }
                            if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r') {
                                return;
                            }
                            switch (cD) {
                                case '<':
                                    break;
                                case '=':
                                    t0Var.m(l3.K);
                                    break;
                                case '>':
                                    t0Var.j();
                                    t0Var.m(e1Var);
                                    break;
                                default:
                                    t0Var.j.l();
                                    aVar.u();
                                    t0Var.m(v1Var);
                                    break;
                            }
                            return;
                        }
                        t0Var.l(this);
                        t0Var.j.l();
                        t0Var.j.h.a(cD);
                        t0Var.m(v1Var);
                    }
                }
            }
