            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum s extends a0 {
                public s() {
                    super("BeforeHtml", 1);
                }

                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(r0 r0Var, c cVar) {
                    if (r0Var.b()) {
                        cVar.l(this);
                        return false;
                    }
                    if (r0Var.a()) {
                        cVar.v((j0) r0Var);
                        return true;
                    }
                    if (a0.b(r0Var)) {
                        cVar.t((i0) r0Var, false);
                        return true;
                    }
                    boolean zE = r0Var.e();
                    t tVar = a0.c;
                    if (zE) {
                        n0 n0Var = (n0) r0Var;
                        if (n0Var.m().equals("html")) {
                            cVar.x(n0Var);
                            cVar.m = tVar;
                            return true;
                        }
                    }
                    if (r0Var.d() && com.github.catvod.spider.merge.js.n.j.d(((m0) r0Var).m(), b.o)) {
                        cVar.J("html");
                        cVar.m = tVar;
                        return cVar.H(r0Var);
                    }
                    if (r0Var.d()) {
                        cVar.l(this);
                        return false;
                    }
                    cVar.J("html");
                    cVar.m = tVar;
                    return cVar.H(r0Var);
                }
            }
