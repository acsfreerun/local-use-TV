            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum u extends a0 {
                public u() {
                    super("InHead", 3);
                }

                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(r0 r0Var, c cVar) {
                    if (a0.b(r0Var)) {
                        cVar.t((i0) r0Var, false);
                        return true;
                    }
                    int iA = com.github.catvod.spider.merge.js.o.g.a(r0Var.a);
                    if (iA == 0) {
                        cVar.l(this);
                        return false;
                    }
                    if (iA != 1) {
                        if (iA != 2) {
                            if (iA != 3) {
                                cVar.I("head");
                                return cVar.H(r0Var);
                            }
                            cVar.v((j0) r0Var);
                            return true;
                        }
                        String strM = ((m0) r0Var).m();
                        if (strM.equals("head")) {
                            cVar.E();
                            cVar.m = a0.e;
                            return true;
                        }
                        if (com.github.catvod.spider.merge.js.n.j.d(strM, b.m)) {
                            cVar.I("head");
                            return cVar.H(r0Var);
                        }
                        if (!strM.equals("template")) {
                            cVar.l(this);
                            return false;
                        }
                        if (cVar.p(strM) == null) {
                            cVar.l(this);
                            return true;
                        }
                        cVar.o(true);
                        if (!cVar.i(strM, "http://www.w3.org/1999/xhtml")) {
                            cVar.l(this);
                        }
                        cVar.F(strM);
                        cVar.c();
                        cVar.G();
                        cVar.Q();
                        return true;
                    }
                    n0 n0Var = (n0) r0Var;
                    String strM2 = n0Var.m();
                    if (strM2.equals("html")) {
                        return a0.f.d(r0Var, cVar);
                    }
                    if (com.github.catvod.spider.merge.js.n.j.d(strM2, b.k)) {
                        com.github.catvod.spider.merge.js.o.p pVarY = cVar.y(n0Var);
                        if (strM2.equals("base") && pVarY.k("href") && !cVar.o) {
                            String strA = pVarY.a("href");
                            if (strA.length() != 0) {
                                cVar.o = true;
                                com.github.catvod.spider.merge.js.o.i iVar = cVar.d;
                                iVar.getClass();
                                iVar.K(strA);
                            }
                        }
                        return true;
                    }
                    if (strM2.equals("meta")) {
                        cVar.y(n0Var);
                        return true;
                    }
                    if (strM2.equals("title")) {
                        a0.a(n0Var, cVar, cVar.T(n0Var).h());
                        return true;
                    }
                    if (com.github.catvod.spider.merge.js.n.j.d(strM2, b.l)) {
                        a0.a(n0Var, cVar, cVar.T(n0Var).h());
                        return true;
                    }
                    if (strM2.equals("noscript")) {
                        cVar.S(n0Var);
                        return true;
                    }
                    if (strM2.equals("script")) {
                        a0.a(n0Var, cVar, l3.f);
                        return true;
                    }
                    if (strM2.equals("head")) {
                        cVar.l(this);
                        return false;
                    }
                    if (!strM2.equals("template")) {
                        cVar.I("head");
                        return cVar.H(r0Var);
                    }
                    cVar.x(n0Var);
                    cVar.r.add(null);
                    cVar.w = false;
                    k kVar = a0.q;
                    cVar.m = kVar;
                    cVar.K(kVar);
                    return true;
                }
            }
