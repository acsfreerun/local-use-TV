            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum c2 extends l3 {
                public c2() {
                    super("AfterAttributeValue_quoted", 40);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    char cD = aVar.d();
                    u1 u1Var = l3.H;
                    if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r' || cD == ' ') {
                        t0Var.m(u1Var);
                        return;
                    }
                    if (cD == '/') {
                        t0Var.m(l3.P);
                        return;
                    }
                    e1 e1Var = l3.a;
                    if (cD == 65535) {
                        t0Var.k(this);
                        t0Var.m(e1Var);
                    } else if (cD == '>') {
                        t0Var.j();
                        t0Var.m(e1Var);
                    } else {
                        if (cD == '?' && (t0Var.j instanceof q0)) {
                            return;
                        }
                        aVar.u();
                        t0Var.l(this);
                        t0Var.m(u1Var);
                    }
                }
            }
