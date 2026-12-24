            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum y extends a0 {
                public y() {
                    super("InTable", 7);
                }

                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(r0 r0Var, c cVar) {
                    if (r0Var.a == 5 && cVar.q() && com.github.catvod.spider.merge.js.n.j.d(cVar.h().d.c, b.I)) {
                        cVar.u.clear();
                        cVar.n = cVar.m;
                        cVar.m = a0.i;
                        return cVar.H(r0Var);
                    }
                    if (r0Var.a()) {
                        cVar.v((j0) r0Var);
                        return true;
                    }
                    if (r0Var.b()) {
                        cVar.l(this);
                        return false;
                    }
                    boolean zE = r0Var.e();
                    u uVar = a0.d;
                    if (!zE) {
                        if (!r0Var.d()) {
                            if (!r0Var.c()) {
                                e(r0Var, cVar);
                                return true;
                            }
                            if (cVar.i("html", "http://www.w3.org/1999/xhtml")) {
                                cVar.l(this);
                            }
                            return true;
                        }
                        String strM = ((m0) r0Var).m();
                        if (strM.equals("table")) {
                            if (!cVar.s(strM, 8)) {
                                cVar.l(this);
                                return false;
                            }
                            cVar.F("table");
                            cVar.Q();
                            return true;
                        }
                        if (com.github.catvod.spider.merge.js.n.j.d(strM, b.H)) {
                            cVar.l(this);
                            return false;
                        }
                        if (strM.equals("template")) {
                            uVar.d(r0Var, cVar);
                            return true;
                        }
                        e(r0Var, cVar);
                        return true;
                    }
                    n0 n0Var = (n0) r0Var;
                    String strM2 = n0Var.m();
                    if (strM2.equals("caption")) {
                        cVar.e();
                        cVar.r.add(null);
                        cVar.x(n0Var);
                        cVar.m = a0.j;
                        return true;
                    }
                    if (strM2.equals("colgroup")) {
                        cVar.e();
                        cVar.x(n0Var);
                        cVar.m = a0.k;
                        return true;
                    }
                    if (strM2.equals("col")) {
                        cVar.e();
                        cVar.J("colgroup");
                        return cVar.H(r0Var);
                    }
                    if (com.github.catvod.spider.merge.js.n.j.d(strM2, b.A)) {
                        cVar.e();
                        cVar.x(n0Var);
                        cVar.m = a0.l;
                        return true;
                    }
                    if (com.github.catvod.spider.merge.js.n.j.d(strM2, b.B)) {
                        cVar.e();
                        cVar.J("tbody");
                        return cVar.H(r0Var);
                    }
                    if (strM2.equals("table")) {
                        cVar.l(this);
                        if (cVar.s(strM2, 8)) {
                            cVar.F(strM2);
                            if (cVar.Q()) {
                                return cVar.H(r0Var);
                            }
                            cVar.x(n0Var);
                            return true;
                        }
                    } else {
                        if (com.github.catvod.spider.merge.js.n.j.d(strM2, b.C)) {
                            return uVar.d(r0Var, cVar);
                        }
                        if (strM2.equals("noscript")) {
                            cVar.S(n0Var);
                            return true;
                        }
                        if (strM2.equals("input")) {
                            com.github.catvod.spider.merge.js.o.c cVar2 = n0Var.g;
                            if (cVar2 == null || !cVar2.d("type").equalsIgnoreCase("hidden")) {
                                e(r0Var, cVar);
                                return true;
                            }
                            cVar.y(n0Var);
                            return true;
                        }
                        if (!strM2.equals("form")) {
                            e(r0Var, cVar);
                            return true;
                        }
                        cVar.l(this);
                        if (cVar.q == null && !cVar.C("template")) {
                            cVar.A(n0Var, false, false);
                            return true;
                        }
                    }
                    return false;
                }

                public final void e(r0 r0Var, c cVar) {
                    cVar.l(this);
                    cVar.x = true;
                    a0.f.d(r0Var, cVar);
                    cVar.x = false;
                }
            }
