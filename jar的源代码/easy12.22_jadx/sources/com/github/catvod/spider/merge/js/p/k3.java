            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum k3 extends l3 {
                public k3() {
                    super("EndTagOpen", 8);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    boolean zK = aVar.k();
                    e1 e1Var = l3.a;
                    if (zK) {
                        t0Var.k(this);
                        t0Var.g("</");
                        t0Var.m(e1Var);
                    } else if (aVar.p()) {
                        t0Var.d(false);
                        t0Var.m(l3.j);
                    } else {
                        if (aVar.n('>')) {
                            t0Var.l(this);
                            t0Var.a(e1Var);
                            return;
                        }
                        t0Var.l(this);
                        j0 j0Var = t0Var.m;
                        j0Var.f();
                        j0Var.g('/');
                        t0Var.m(l3.Q);
                    }
                }
            }
