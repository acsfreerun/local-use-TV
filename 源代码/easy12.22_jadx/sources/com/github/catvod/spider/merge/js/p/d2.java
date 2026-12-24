            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum d2 extends l3 {
                public d2() {
                    super("SelfClosingStartTag", 41);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    char cD = aVar.d();
                    e1 e1Var = l3.a;
                    if (cD == '>') {
                        t0Var.j.f = true;
                        t0Var.j();
                        t0Var.m(e1Var);
                    } else if (cD == 65535) {
                        t0Var.k(this);
                        t0Var.m(e1Var);
                    } else {
                        aVar.u();
                        t0Var.l(this);
                        t0Var.m(l3.H);
                    }
                }
            }
