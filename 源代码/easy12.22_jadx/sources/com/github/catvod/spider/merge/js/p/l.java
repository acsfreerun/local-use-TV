            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum l extends a0 {
                public l() {
                    super("AfterBody", 17);
                }

                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(r0 r0Var, c cVar) {
                    com.github.catvod.spider.merge.js.o.p pVarP = cVar.p("html");
                    boolean zB = a0.b(r0Var);
                    w wVar = a0.f;
                    if (zB) {
                        if (pVarP != null) {
                            cVar.u((i0) r0Var, pVarP);
                            return true;
                        }
                        wVar.d(r0Var, cVar);
                        return true;
                    }
                    if (r0Var.a()) {
                        if (pVarP != null) {
                            cVar.w((j0) r0Var, pVarP);
                            return true;
                        }
                        cVar.v((j0) r0Var);
                        return true;
                    }
                    if (r0Var.b()) {
                        cVar.l(this);
                        return false;
                    }
                    if (r0Var.e() && ((n0) r0Var).m().equals("html")) {
                        return wVar.d(r0Var, cVar);
                    }
                    if (r0Var.d() && ((m0) r0Var).m().equals("html")) {
                        cVar.m = a0.u;
                        return true;
                    }
                    if (r0Var.c()) {
                        return true;
                    }
                    cVar.l(this);
                    cVar.P();
                    return cVar.H(r0Var);
                }
            }
