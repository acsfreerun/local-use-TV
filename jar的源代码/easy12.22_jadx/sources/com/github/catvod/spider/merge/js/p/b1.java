            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum b1 extends l3 {
                public b1() {
                    super("ScriptDataLessthanSign", 16);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    char cD = aVar.d();
                    if (cD == '!') {
                        t0Var.g("<!");
                        t0Var.m(l3.t);
                        return;
                    }
                    if (cD == '/') {
                        t0Var.m(l3.r);
                        return;
                    }
                    if (cD != 65535) {
                        t0Var.e('<');
                        aVar.u();
                        t0Var.m(l3.f);
                    } else {
                        t0Var.e('<');
                        t0Var.k(this);
                        t0Var.m(l3.a);
                    }
                }
            }
