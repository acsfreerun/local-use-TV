            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum h extends a0 {
                public h() {
                    super("InCell", 13);
                }

                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(r0 r0Var, c cVar) {
                    boolean zD = r0Var.d();
                    w wVar = a0.f;
                    if (!zD) {
                        if (!r0Var.e() || !com.github.catvod.spider.merge.js.n.j.d(((n0) r0Var).m(), b.G)) {
                            return wVar.d(r0Var, cVar);
                        }
                        if (!cVar.s("td", 8) && !cVar.s("th", 8)) {
                            cVar.l(this);
                            return false;
                        }
                        if (cVar.s("td", 8)) {
                            cVar.I("td");
                        } else {
                            cVar.I("th");
                        }
                        return cVar.H(r0Var);
                    }
                    String strM = ((m0) r0Var).m();
                    if (!com.github.catvod.spider.merge.js.n.j.d(strM, b.D)) {
                        if (com.github.catvod.spider.merge.js.n.j.d(strM, b.E)) {
                            cVar.l(this);
                            return false;
                        }
                        if (!com.github.catvod.spider.merge.js.n.j.d(strM, b.F)) {
                            return wVar.d(r0Var, cVar);
                        }
                        if (!cVar.s(strM, 8)) {
                            cVar.l(this);
                            return false;
                        }
                        if (cVar.s("td", 8)) {
                            cVar.I("td");
                        } else {
                            cVar.I("th");
                        }
                        return cVar.H(r0Var);
                    }
                    boolean zS = cVar.s(strM, 8);
                    g gVar = a0.m;
                    if (!zS) {
                        cVar.l(this);
                        cVar.m = gVar;
                        return false;
                    }
                    cVar.o(false);
                    if (!cVar.i(strM, "http://www.w3.org/1999/xhtml")) {
                        cVar.l(this);
                    }
                    cVar.F(strM);
                    cVar.c();
                    cVar.m = gVar;
                    return true;
                }
            }
