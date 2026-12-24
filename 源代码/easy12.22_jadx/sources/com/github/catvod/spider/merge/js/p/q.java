            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum q extends a0 {
                public q() {
                    super("AfterAfterFrameset", 21);
                }

                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(r0 r0Var, c cVar) {
                    if (r0Var.a()) {
                        cVar.w((j0) r0Var, cVar.d);
                        return true;
                    }
                    if (r0Var.b() || a0.b(r0Var) || (r0Var.e() && ((n0) r0Var).m().equals("html"))) {
                        return a0.f.d(r0Var, cVar);
                    }
                    if (r0Var.c()) {
                        return true;
                    }
                    if (r0Var.e() && ((n0) r0Var).m().equals("noframes")) {
                        return a0.d.d(r0Var, cVar);
                    }
                    cVar.l(this);
                    return false;
                }
            }
