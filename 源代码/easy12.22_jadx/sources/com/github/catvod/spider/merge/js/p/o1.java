            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum o1 extends l3 {
                public o1() {
                    super("ScriptDataDoubleEscaped", 28);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    char cJ = aVar.j();
                    if (cJ == 0) {
                        t0Var.l(this);
                        aVar.a();
                        t0Var.e((char) 65533);
                    } else if (cJ == '-') {
                        t0Var.e(cJ);
                        t0Var.a(l3.D);
                    } else if (cJ == '<') {
                        t0Var.e(cJ);
                        t0Var.a(l3.F);
                    } else if (cJ != 65535) {
                        t0Var.g(aVar.h('-', '<', (char) 0));
                    } else {
                        t0Var.k(this);
                        t0Var.m(l3.a);
                    }
                }
            }
