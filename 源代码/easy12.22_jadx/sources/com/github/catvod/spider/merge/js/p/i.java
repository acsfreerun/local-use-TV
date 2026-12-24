            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum i extends a0 {
                public i() {
                    super("InSelect", 14);
                }

                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(r0 r0Var, c cVar) {
                    int iA = com.github.catvod.spider.merge.js.o.g.a(r0Var.a);
                    if (iA == 0) {
                        cVar.l(this);
                        return false;
                    }
                    u uVar = a0.d;
                    if (iA == 1) {
                        n0 n0Var = (n0) r0Var;
                        String strM = n0Var.m();
                        if (strM.equals("html")) {
                            return a0.f.d(n0Var, cVar);
                        }
                        if (strM.equals("option")) {
                            if (cVar.i("option", "http://www.w3.org/1999/xhtml")) {
                                cVar.I("option");
                            }
                            cVar.x(n0Var);
                            return true;
                        }
                        if (strM.equals("optgroup")) {
                            if (cVar.i("option", "http://www.w3.org/1999/xhtml")) {
                                cVar.I("option");
                            }
                            if (cVar.i("optgroup", "http://www.w3.org/1999/xhtml")) {
                                cVar.I("optgroup");
                            }
                            cVar.x(n0Var);
                            return true;
                        }
                        if (strM.equals("select")) {
                            cVar.l(this);
                            return cVar.I("select");
                        }
                        if (com.github.catvod.spider.merge.js.n.j.d(strM, b.N)) {
                            cVar.l(this);
                            if (!cVar.r("select")) {
                                return false;
                            }
                            do {
                                cVar.F("select");
                                cVar.Q();
                            } while (cVar.r("select"));
                            return cVar.H(n0Var);
                        }
                        if (strM.equals("script") || strM.equals("template")) {
                            return uVar.d(r0Var, cVar);
                        }
                        if (strM.equals("noscript")) {
                            cVar.S(n0Var);
                            return true;
                        }
                        cVar.l(this);
                        return false;
                    }
                    if (iA != 2) {
                        if (iA == 3) {
                            cVar.v((j0) r0Var);
                            return true;
                        }
                        if (iA == 4) {
                            cVar.t((i0) r0Var, false);
                            return true;
                        }
                        if (iA != 6) {
                            cVar.l(this);
                            return false;
                        }
                        if (!cVar.i("html", "http://www.w3.org/1999/xhtml")) {
                            cVar.l(this);
                        }
                        return true;
                    }
                    String strM2 = ((m0) r0Var).m();
                    strM2.getClass();
                    switch (strM2) {
                        case "template":
                            return uVar.d(r0Var, cVar);
                        case "option":
                            if (cVar.i("option", "http://www.w3.org/1999/xhtml")) {
                                cVar.E();
                                return true;
                            }
                            cVar.l(this);
                            return true;
                        case "select":
                            if (!cVar.r(strM2)) {
                                cVar.l(this);
                                return false;
                            }
                            cVar.F(strM2);
                            cVar.Q();
                            return true;
                        case "optgroup":
                            if (cVar.i("option", "http://www.w3.org/1999/xhtml") && cVar.a(cVar.h()) != null && cVar.a(cVar.h()).m("optgroup")) {
                                cVar.I("option");
                            }
                            if (cVar.i("optgroup", "http://www.w3.org/1999/xhtml")) {
                                cVar.E();
                                return true;
                            }
                            cVar.l(this);
                            return true;
                        default:
                            cVar.l(this);
                            return false;
                    }
                }
            }
