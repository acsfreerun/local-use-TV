            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum f extends a0 {
                public f() {
                    super("InTableBody", 11);
                }

                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(r0 r0Var, c cVar) {
                    int iA = com.github.catvod.spider.merge.js.o.g.a(r0Var.a);
                    y yVar = a0.h;
                    if (iA == 1) {
                        n0 n0Var = (n0) r0Var;
                        String strM = n0Var.m();
                        if (strM.equals("tr")) {
                            cVar.d("tbody", "tfoot", "thead", "template");
                            cVar.x(n0Var);
                            cVar.m = a0.m;
                            return true;
                        }
                        if (!com.github.catvod.spider.merge.js.n.j.d(strM, b.D)) {
                            return com.github.catvod.spider.merge.js.n.j.d(strM, b.J) ? e(r0Var, cVar) : yVar.d(r0Var, cVar);
                        }
                        cVar.l(this);
                        cVar.J("tr");
                        return cVar.H(n0Var);
                    }
                    if (iA != 2) {
                        return yVar.d(r0Var, cVar);
                    }
                    String strM2 = ((m0) r0Var).m();
                    if (!com.github.catvod.spider.merge.js.n.j.d(strM2, b.P)) {
                        if (strM2.equals("table")) {
                            return e(r0Var, cVar);
                        }
                        if (!com.github.catvod.spider.merge.js.n.j.d(strM2, b.K)) {
                            return yVar.d(r0Var, cVar);
                        }
                        cVar.l(this);
                        return false;
                    }
                    if (!cVar.s(strM2, 8)) {
                        cVar.l(this);
                        return false;
                    }
                    cVar.d("tbody", "tfoot", "thead", "template");
                    cVar.E();
                    cVar.m = yVar;
                    return true;
                }

                public final boolean e(r0 r0Var, c cVar) {
                    if (!cVar.s("tbody", 8) && !cVar.s("thead", 8) && !cVar.s("tfoot", 8)) {
                        cVar.l(this);
                        return false;
                    }
                    cVar.d("tbody", "tfoot", "thead", "template");
                    cVar.I(cVar.h().d.c);
                    return cVar.H(r0Var);
                }
            }
