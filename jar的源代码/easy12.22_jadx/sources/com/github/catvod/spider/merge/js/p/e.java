            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum e extends a0 {
                public e() {
                    super("InColumnGroup", 10);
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
                        return true;
                    }
                    u uVar = a0.d;
                    if (iA != 1) {
                        if (iA != 2) {
                            if (iA == 3) {
                                cVar.v((j0) r0Var);
                                return true;
                            }
                            if (iA == 6 && cVar.i("html", "http://www.w3.org/1999/xhtml")) {
                                return true;
                            }
                            return e(r0Var, cVar);
                        }
                        String strM = ((m0) r0Var).m();
                        strM.getClass();
                        if (strM.equals("template")) {
                            uVar.d(r0Var, cVar);
                            return true;
                        }
                        if (!strM.equals("colgroup")) {
                            return e(r0Var, cVar);
                        }
                        if (!cVar.i(strM, "http://www.w3.org/1999/xhtml")) {
                            cVar.l(this);
                            return false;
                        }
                        cVar.E();
                        cVar.m = a0.h;
                        return true;
                    }
                    n0 n0Var = (n0) r0Var;
                    String strM2 = n0Var.m();
                    strM2.getClass();
                    switch (strM2) {
                        case "template":
                            uVar.d(r0Var, cVar);
                            return true;
                        case "col":
                            cVar.y(n0Var);
                            return true;
                        case "html":
                            return a0.f.d(r0Var, cVar);
                        default:
                            return e(r0Var, cVar);
                    }
                }

                public final boolean e(r0 r0Var, c cVar) {
                    if (!cVar.i("colgroup", "http://www.w3.org/1999/xhtml")) {
                        cVar.l(this);
                        return false;
                    }
                    cVar.E();
                    cVar.m = a0.h;
                    cVar.H(r0Var);
                    return true;
                }
            }
