            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum g extends a0 {
                public g() {
                    super("InRow", 12);
                }

                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(r0 r0Var, c cVar) {
                    boolean zE = r0Var.e();
                    y yVar = a0.h;
                    f fVar = a0.l;
                    if (zE) {
                        n0 n0Var = (n0) r0Var;
                        String strM = n0Var.m();
                        if (com.github.catvod.spider.merge.js.n.j.d(strM, b.D)) {
                            cVar.f();
                            cVar.x(n0Var);
                            cVar.m = a0.n;
                            cVar.r.add(null);
                            return true;
                        }
                        if (!com.github.catvod.spider.merge.js.n.j.d(strM, b.L)) {
                            return yVar.d(r0Var, cVar);
                        }
                        if (!cVar.s("tr", 8)) {
                            cVar.l(this);
                            return false;
                        }
                        cVar.f();
                        cVar.E();
                        cVar.m = fVar;
                        return cVar.H(r0Var);
                    }
                    if (!r0Var.d()) {
                        return yVar.d(r0Var, cVar);
                    }
                    String strM2 = ((m0) r0Var).m();
                    if (strM2.equals("tr")) {
                        if (!cVar.s(strM2, 8)) {
                            cVar.l(this);
                            return false;
                        }
                        cVar.f();
                        cVar.E();
                        cVar.m = fVar;
                        return true;
                    }
                    if (strM2.equals("table")) {
                        if (!cVar.s("tr", 8)) {
                            cVar.l(this);
                            return false;
                        }
                        cVar.f();
                        cVar.E();
                        cVar.m = fVar;
                        return cVar.H(r0Var);
                    }
                    if (!com.github.catvod.spider.merge.js.n.j.d(strM2, b.A)) {
                        if (!com.github.catvod.spider.merge.js.n.j.d(strM2, b.M)) {
                            return yVar.d(r0Var, cVar);
                        }
                        cVar.l(this);
                        return false;
                    }
                    if (!cVar.s(strM2, 8)) {
                        cVar.l(this);
                        return false;
                    }
                    if (!cVar.s("tr", 8)) {
                        return false;
                    }
                    cVar.f();
                    cVar.E();
                    cVar.m = fVar;
                    return cVar.H(r0Var);
                }
            }
