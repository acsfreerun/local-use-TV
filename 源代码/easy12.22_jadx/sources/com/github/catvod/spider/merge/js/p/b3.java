            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum b3 extends l3 {
                public b3() {
                    super("DoctypeSystemIdentifier_doubleQuoted", 63);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    char cD = aVar.d();
                    if (cD == 0) {
                        t0Var.l(this);
                        t0Var.l.g.a((char) 65533);
                        return;
                    }
                    if (cD == '\"') {
                        t0Var.m(l3.m0);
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
                        t0Var.l.g.a(cD);
                        return;
                    }
                    t0Var.k(this);
                    t0Var.l.i = true;
                    t0Var.i();
                    t0Var.m(e1Var);
                }
            }
