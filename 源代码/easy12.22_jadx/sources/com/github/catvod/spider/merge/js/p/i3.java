            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum i3 extends l3 {
                public i3() {
                    super("PLAINTEXT", 6);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    char cJ = aVar.j();
                    if (cJ == 0) {
                        t0Var.l(this);
                        aVar.a();
                        t0Var.e((char) 65533);
                    } else if (cJ != 65535) {
                        t0Var.g(aVar.g((char) 0));
                    } else {
                        t0Var.f(new l0());
                    }
                }
            }
