            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum a3 extends l3 {
                public a3() {
                    super("BeforeDoctypeSystemIdentifier", 62);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    char cD = aVar.d();
                    if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r' || cD == ' ') {
                        return;
                    }
                    if (cD == '\"') {
                        t0Var.m(l3.k0);
                        return;
                    }
                    if (cD == '\'') {
                        t0Var.m(l3.l0);
                        return;
                    }
                    e1 e1Var = l3.a;
                    if (cD == '>') {
                        t0Var.l(this);
                        t0Var.l.i = true;
                        t0Var.i();
                        t0Var.m(e1Var);
                        return;
                    }
                    if (cD != 65535) {
                        t0Var.l(this);
                        t0Var.l.i = true;
                        t0Var.m(l3.n0);
                    } else {
                        t0Var.k(this);
                        t0Var.l.i = true;
                        t0Var.i();
                        t0Var.m(e1Var);
                    }
                }
            }
