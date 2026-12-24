            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum e1 extends l3 {
                public e1() {
                    super("Data", 0);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    char cJ = aVar.j();
                    if (cJ == 0) {
                        t0Var.l(this);
                        t0Var.e(aVar.d());
                    } else {
                        if (cJ == '&') {
                            t0Var.a(l3.b);
                            return;
                        }
                        if (cJ == '<') {
                            t0Var.a(l3.h);
                        } else if (cJ != 65535) {
                            t0Var.g(aVar.h('&', '<', (char) 0));
                        } else {
                            t0Var.f(new l0());
                        }
                    }
                }
            }
