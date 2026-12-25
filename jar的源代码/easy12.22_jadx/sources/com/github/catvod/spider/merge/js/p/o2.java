            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum o2 extends l3 {
                public o2() {
                    super("Doctype", 51);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    char cD = aVar.d();
                    p2 p2Var = l3.Z;
                    if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r' || cD == ' ') {
                        t0Var.m(p2Var);
                        return;
                    }
                    if (cD != '>') {
                        if (cD != 65535) {
                            t0Var.l(this);
                            t0Var.m(p2Var);
                            return;
                        }
                        t0Var.k(this);
                    }
                    t0Var.l(this);
                    k0 k0Var = t0Var.l;
                    k0Var.f();
                    k0Var.i = true;
                    t0Var.i();
                    t0Var.m(l3.a);
                }
            }
