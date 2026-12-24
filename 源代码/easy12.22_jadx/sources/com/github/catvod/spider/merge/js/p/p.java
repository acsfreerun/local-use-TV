            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum p extends a0 {
                public p() {
                    super("AfterAfterBody", 20);
                }

                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(r0 r0Var, c cVar) {
                    if (r0Var.a()) {
                        cVar.w((j0) r0Var, cVar.d);
                        return true;
                    }
                    if (r0Var.b() || (r0Var.e() && ((n0) r0Var).m().equals("html"))) {
                        return a0.f.d(r0Var, cVar);
                    }
                    if (a0.b(r0Var)) {
                        cVar.u((i0) r0Var, cVar.d);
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
