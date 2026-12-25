            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum j extends a0 {
                public j() {
                    super("InSelectInTable", 15);
                }

                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(r0 r0Var, c cVar) {
                    String[] strArr = b.O;
                    if (r0Var.e() && com.github.catvod.spider.merge.js.n.j.d(((n0) r0Var).m(), strArr)) {
                        cVar.l(this);
                        cVar.F("select");
                        cVar.Q();
                        return cVar.H(r0Var);
                    }
                    if (r0Var.d()) {
                        m0 m0Var = (m0) r0Var;
                        if (com.github.catvod.spider.merge.js.n.j.d(m0Var.m(), strArr)) {
                            cVar.l(this);
                            if (!cVar.s(m0Var.m(), 8)) {
                                return false;
                            }
                            cVar.F("select");
                            cVar.Q();
                            return cVar.H(r0Var);
                        }
                    }
                    return a0.o.d(r0Var, cVar);
                }
            }
