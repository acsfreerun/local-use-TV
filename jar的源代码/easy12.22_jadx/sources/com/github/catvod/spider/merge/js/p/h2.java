            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum h2 extends l3 {
                public h2() {
                    super("CommentStart", 45);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    char cD = aVar.d();
                    j2 j2Var = l3.U;
                    if (cD == 0) {
                        t0Var.l(this);
                        t0Var.m.g((char) 65533);
                        t0Var.m(j2Var);
                        return;
                    }
                    if (cD == '-') {
                        t0Var.m(l3.T);
                        return;
                    }
                    e1 e1Var = l3.a;
                    if (cD == '>') {
                        t0Var.l(this);
                        t0Var.h();
                        t0Var.m(e1Var);
                    } else if (cD != 65535) {
                        aVar.u();
                        t0Var.m(j2Var);
                    } else {
                        t0Var.k(this);
                        t0Var.h();
                        t0Var.m(e1Var);
                    }
                }
            }
