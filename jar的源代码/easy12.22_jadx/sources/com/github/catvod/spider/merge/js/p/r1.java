            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum r1 extends l3 {
                public r1() {
                    super("ScriptDataDoubleEscapedDashDash", 30);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    char cD = aVar.d();
                    o1 o1Var = l3.C;
                    if (cD == 0) {
                        t0Var.l(this);
                        t0Var.e((char) 65533);
                        t0Var.m(o1Var);
                        return;
                    }
                    if (cD == '-') {
                        t0Var.e(cD);
                        return;
                    }
                    if (cD == '<') {
                        t0Var.e(cD);
                        t0Var.m(l3.F);
                    } else if (cD == '>') {
                        t0Var.e(cD);
                        t0Var.m(l3.f);
                    } else if (cD != 65535) {
                        t0Var.e(cD);
                        t0Var.m(o1Var);
                    } else {
                        t0Var.k(this);
                        t0Var.m(l3.a);
                    }
                }
            }
