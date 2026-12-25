            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum k2 extends l3 {
                public k2() {
                    super("CommentEndDash", 48);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    char cD = aVar.d();
                    j2 j2Var = l3.U;
                    if (cD == 0) {
                        t0Var.l(this);
                        j0 j0Var = t0Var.m;
                        j0Var.d.a('-');
                        j0Var.g((char) 65533);
                        t0Var.m(j2Var);
                        return;
                    }
                    if (cD == '-') {
                        t0Var.m(l3.W);
                        return;
                    }
                    if (cD == 65535) {
                        t0Var.k(this);
                        t0Var.h();
                        t0Var.m(l3.a);
                    } else {
                        j0 j0Var2 = t0Var.m;
                        j0Var2.d.a('-');
                        j0Var2.g(cD);
                        t0Var.m(j2Var);
                    }
                }
            }
