            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum p2 extends l3 {
                public p2() {
                    super("BeforeDoctypeName", 52);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    boolean zP = aVar.p();
                    q2 q2Var = l3.a0;
                    if (zP) {
                        t0Var.l.f();
                        t0Var.m(q2Var);
                        return;
                    }
                    char cD = aVar.d();
                    if (cD == 0) {
                        t0Var.l(this);
                        k0 k0Var = t0Var.l;
                        k0Var.f();
                        k0Var.d.a((char) 65533);
                        t0Var.m(q2Var);
                        return;
                    }
                    if (cD != ' ') {
                        if (cD == 65535) {
                            t0Var.k(this);
                            k0 k0Var2 = t0Var.l;
                            k0Var2.f();
                            k0Var2.i = true;
                            t0Var.i();
                            t0Var.m(l3.a);
                            return;
                        }
                        if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r') {
                            return;
                        }
                        t0Var.l.f();
                        t0Var.l.d.a(cD);
                        t0Var.m(q2Var);
                    }
                }
            }
