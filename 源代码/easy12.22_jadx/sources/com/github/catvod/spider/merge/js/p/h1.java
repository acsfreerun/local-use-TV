            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum h1 extends l3 {
                public h1() {
                    super("ScriptDataEscaped", 21);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    if (aVar.k()) {
                        t0Var.k(this);
                        t0Var.m(l3.a);
                        return;
                    }
                    char cJ = aVar.j();
                    if (cJ == 0) {
                        t0Var.l(this);
                        aVar.a();
                        t0Var.e((char) 65533);
                    } else if (cJ == '-') {
                        t0Var.e('-');
                        t0Var.a(l3.w);
                    } else if (cJ != '<') {
                        t0Var.g(aVar.h('-', '<', (char) 0));
                    } else {
                        t0Var.a(l3.y);
                    }
                }
            }
