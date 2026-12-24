            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum v extends a0 {
                public v() {
                    super("AfterHead", 4);
                }

                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(r0 r0Var, c cVar) {
                    if (a0.b(r0Var)) {
                        cVar.t((i0) r0Var, false);
                    } else if (r0Var.a()) {
                        cVar.v((j0) r0Var);
                    } else if (r0Var.b()) {
                        cVar.l(this);
                    } else {
                        boolean zE = r0Var.e();
                        u uVar = a0.d;
                        if (zE) {
                            n0 n0Var = (n0) r0Var;
                            String strM = n0Var.m();
                            boolean zEquals = strM.equals("html");
                            w wVar = a0.f;
                            if (zEquals) {
                                return wVar.d(r0Var, cVar);
                            }
                            if (strM.equals("body")) {
                                cVar.x(n0Var);
                                cVar.w = false;
                                cVar.m = wVar;
                            } else if (strM.equals("frameset")) {
                                cVar.x(n0Var);
                                cVar.m = a0.s;
                            } else if (com.github.catvod.spider.merge.js.n.j.d(strM, b.p)) {
                                cVar.l(this);
                                com.github.catvod.spider.merge.js.o.p pVar = cVar.p;
                                cVar.e.add(pVar);
                                uVar.d(r0Var, cVar);
                                cVar.O(pVar);
                            } else {
                                if (strM.equals("head")) {
                                    cVar.l(this);
                                    return false;
                                }
                                cVar.J("body");
                                cVar.w = true;
                                cVar.H(r0Var);
                            }
                        } else if (r0Var.d()) {
                            String strM2 = ((m0) r0Var).m();
                            if (com.github.catvod.spider.merge.js.n.j.d(strM2, b.n)) {
                                cVar.J("body");
                                cVar.w = true;
                                cVar.H(r0Var);
                            } else {
                                if (!strM2.equals("template")) {
                                    cVar.l(this);
                                    return false;
                                }
                                uVar.d(r0Var, cVar);
                            }
                        } else {
                            cVar.J("body");
                            cVar.w = true;
                            cVar.H(r0Var);
                        }
                    }
                    return true;
                }
            }
