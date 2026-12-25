            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum k extends a0 {
                public k() {
                    super("InTemplate", 16);
                }

                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(r0 r0Var, c cVar) {
                    int iA = com.github.catvod.spider.merge.js.o.g.a(r0Var.a);
                    w wVar = a0.f;
                    if (iA != 0) {
                        u uVar = a0.d;
                        if (iA == 1) {
                            String strM = ((n0) r0Var).m();
                            if (com.github.catvod.spider.merge.js.n.j.d(strM, b.R)) {
                                cVar.getClass();
                                uVar.d(r0Var, cVar);
                                return true;
                            }
                            if (com.github.catvod.spider.merge.js.n.j.d(strM, b.S)) {
                                cVar.G();
                                y yVar = a0.h;
                                cVar.K(yVar);
                                cVar.m = yVar;
                                return cVar.H(r0Var);
                            }
                            if (strM.equals("col")) {
                                cVar.G();
                                e eVar = a0.k;
                                cVar.K(eVar);
                                cVar.m = eVar;
                                return cVar.H(r0Var);
                            }
                            if (strM.equals("tr")) {
                                cVar.G();
                                f fVar = a0.l;
                                cVar.K(fVar);
                                cVar.m = fVar;
                                return cVar.H(r0Var);
                            }
                            if (!strM.equals("td") && !strM.equals("th")) {
                                cVar.G();
                                cVar.K(wVar);
                                cVar.m = wVar;
                                return cVar.H(r0Var);
                            }
                            cVar.G();
                            g gVar = a0.m;
                            cVar.K(gVar);
                            cVar.m = gVar;
                            return cVar.H(r0Var);
                        }
                        if (iA == 2) {
                            if (!((m0) r0Var).m().equals("template")) {
                                cVar.l(this);
                                return false;
                            }
                            cVar.getClass();
                            uVar.d(r0Var, cVar);
                            return true;
                        }
                        if (iA != 3 && iA != 4) {
                            if (iA != 6) {
                                throw new IllegalStateException("Unexpected state: ".concat(p0.a(r0Var.a)));
                            }
                            if (cVar.p("template") != null) {
                                cVar.l(this);
                                cVar.F("template");
                                cVar.c();
                                cVar.G();
                                cVar.Q();
                                if (cVar.m != a0.q && cVar.s.size() < 12) {
                                    return cVar.H(r0Var);
                                }
                            }
                            return true;
                        }
                    }
                    cVar.getClass();
                    wVar.d(r0Var, cVar);
                    return true;
                }
            }
