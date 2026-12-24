            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum m extends a0 {
                public m() {
                    super("InFrameset", 18);
                }

                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(r0 r0Var, c cVar) {
                    if (a0.b(r0Var)) {
                        cVar.t((i0) r0Var, false);
                        return true;
                    }
                    if (r0Var.a()) {
                        cVar.v((j0) r0Var);
                        return true;
                    }
                    if (r0Var.b()) {
                        cVar.l(this);
                        return false;
                    }
                    if (!r0Var.e()) {
                        if (r0Var.d() && ((m0) r0Var).m().equals("frameset")) {
                            if (!cVar.i("frameset", "http://www.w3.org/1999/xhtml")) {
                                cVar.l(this);
                                return false;
                            }
                            cVar.E();
                            if (!cVar.i("frameset", "http://www.w3.org/1999/xhtml")) {
                                cVar.m = a0.t;
                                return true;
                            }
                        } else {
                            if (!r0Var.c()) {
                                cVar.l(this);
                                return false;
                            }
                            if (!cVar.i("html", "http://www.w3.org/1999/xhtml")) {
                                cVar.l(this);
                            }
                        }
                        return true;
                    }
                    n0 n0Var = (n0) r0Var;
                    String strM = n0Var.m();
                    strM.getClass();
                    switch (strM) {
                        case "frameset":
                            cVar.x(n0Var);
                            return true;
                        case "html":
                            return a0.f.d(n0Var, cVar);
                        case "frame":
                            cVar.y(n0Var);
                            return true;
                        case "noframes":
                            return a0.d.d(n0Var, cVar);
                        default:
                            cVar.l(this);
                            return false;
                    }
                }
            }
