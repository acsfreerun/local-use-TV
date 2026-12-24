            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum t extends a0 {
                public t() {
                    super("BeforeHead", 2);
                }

                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(r0 r0Var, c cVar) {
                    if (a0.b(r0Var)) {
                        cVar.t((i0) r0Var, false);
                        return true;
                    }
                    if (r0Var.a()) {
                        cVar.v((j0) r0Var);
                        return true;
                    }
                    if (r0Var.b()) {
                        cVar.l(this);
                        return false;
                    }
                    if (r0Var.e() && ((n0) r0Var).m().equals("html")) {
                        return a0.f.d(r0Var, cVar);
                    }
                    if (r0Var.e()) {
                        n0 n0Var = (n0) r0Var;
                        if (n0Var.m().equals("head")) {
                            cVar.p = cVar.x(n0Var);
                            cVar.m = a0.d;
                            return true;
                        }
                    }
                    if (r0Var.d() && com.github.catvod.spider.merge.js.n.j.d(((m0) r0Var).m(), b.o)) {
                        cVar.J("head");
                        return cVar.H(r0Var);
                    }
                    if (r0Var.d()) {
                        cVar.l(this);
                        return false;
                    }
                    cVar.J("head");
                    return cVar.H(r0Var);
                }
            }
