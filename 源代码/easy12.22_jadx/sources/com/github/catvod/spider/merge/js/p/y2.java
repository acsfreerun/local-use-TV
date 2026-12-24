            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum y2 extends l3 {
                public y2() {
                    super("BetweenDoctypePublicAndSystemIdentifiers", 60);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    char cD = aVar.d();
                    if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r' || cD == ' ') {
                        return;
                    }
                    if (cD == '\"') {
                        t0Var.l(this);
                        t0Var.m(l3.k0);
                        return;
                    }
                    if (cD == '\'') {
                        t0Var.l(this);
                        t0Var.m(l3.l0);
                        return;
                    }
                    e1 e1Var = l3.a;
                    if (cD == '>') {
                        t0Var.i();
                        t0Var.m(e1Var);
                        return;
                    }
                    e3 e3Var = l3.n0;
                    if (cD == '[') {
                        t0Var.getClass();
                        k0 k0Var = t0Var.l;
                        t0Var.l(this);
                        k0Var.i = true;
                        t0Var.m(e3Var);
                        return;
                    }
                    if (cD != 65535) {
                        t0Var.l(this);
                        t0Var.l.i = true;
                        t0Var.m(e3Var);
                    } else {
                        t0Var.k(this);
                        t0Var.l.i = true;
                        t0Var.i();
                        t0Var.m(e1Var);
                    }
                }
            }
