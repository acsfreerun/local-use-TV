            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum o extends a0 {
                public o() {
                    super("AfterFrameset", 19);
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
                    if (r0Var.d() && ((m0) r0Var).m().equals("html")) {
                        cVar.m = a0.v;
                        return true;
                    }
                    if (r0Var.e() && ((n0) r0Var).m().equals("noframes")) {
                        return a0.d.d(r0Var, cVar);
                    }
                    if (r0Var.c()) {
                        return true;
                    }
                    cVar.l(this);
                    return false;
                }
            }
