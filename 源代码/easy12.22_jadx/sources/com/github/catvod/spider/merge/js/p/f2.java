            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum f2 extends l3 {
                public f2() {
                    super("MarkupDeclarationOpen", 43);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    if (aVar.l("--")) {
                        t0Var.m.f();
                        t0Var.m(l3.S);
                        return;
                    }
                    if (aVar.m("DOCTYPE")) {
                        t0Var.m(l3.Y);
                        return;
                    }
                    boolean zL = aVar.l("[CDATA[");
                    e2 e2Var = l3.Q;
                    if (!zL) {
                        t0Var.getClass();
                        t0Var.l(this);
                        t0Var.m.f();
                        t0Var.m(e2Var);
                        return;
                    }
                    c cVar = t0Var.c;
                    j0 j0Var = t0Var.m;
                    if (cVar.q() && !"http://www.w3.org/1999/xhtml".equals(cVar.h().d.a)) {
                        t0Var.g.f();
                        t0Var.m(l3.o0);
                    } else {
                        t0Var.l(this);
                        j0Var.f();
                        j0Var.d.b("[CDATA[");
                        t0Var.m(e2Var);
                    }
                }
            }
