            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum r2 extends l3 {
                public r2() {
                    super("AfterDoctypeName", 54);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    boolean zK = aVar.k();
                    e1 e1Var = l3.a;
                    if (zK) {
                        t0Var.k(this);
                        t0Var.l.i = true;
                        t0Var.i();
                        t0Var.m(e1Var);
                        return;
                    }
                    if (aVar.o('\t', '\n', '\r', '\f', ' ')) {
                        aVar.a();
                        return;
                    }
                    if (aVar.n('>')) {
                        t0Var.i();
                        t0Var.a(e1Var);
                        return;
                    }
                    t0Var.getClass();
                    k0 k0Var = t0Var.l;
                    if (aVar.m("PUBLIC")) {
                        k0Var.e = "PUBLIC";
                        t0Var.m(l3.c0);
                    } else if (aVar.m("SYSTEM")) {
                        k0Var.e = "SYSTEM";
                        t0Var.m(l3.i0);
                    } else {
                        t0Var.l(this);
                        k0Var.i = true;
                        t0Var.a(l3.n0);
                    }
                }
            }
