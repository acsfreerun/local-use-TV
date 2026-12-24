            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum i1 extends l3 {
                public i1() {
                    super("ScriptDataEscapedDash", 22);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    if (aVar.k()) {
                        t0Var.k(this);
                        t0Var.m(l3.a);
                        return;
                    }
                    char cD = aVar.d();
                    h1 h1Var = l3.v;
                    if (cD == 0) {
                        t0Var.l(this);
                        t0Var.e((char) 65533);
                        t0Var.m(h1Var);
                    } else if (cD == '-') {
                        t0Var.e(cD);
                        t0Var.m(l3.x);
                    } else if (cD == '<') {
                        t0Var.m(l3.y);
                    } else {
                        t0Var.e(cD);
                        t0Var.m(h1Var);
                    }
                }
            }
