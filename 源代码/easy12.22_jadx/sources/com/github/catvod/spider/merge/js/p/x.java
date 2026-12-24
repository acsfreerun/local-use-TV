            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum x extends a0 {
                public x() {
                    super("Text", 6);
                }

                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(r0 r0Var, c cVar) {
                    if (r0Var.a == 5) {
                        cVar.t((i0) r0Var, false);
                        return true;
                    }
                    if (!r0Var.c()) {
                        if (!r0Var.d()) {
                            return true;
                        }
                        cVar.E();
                        cVar.m = cVar.n;
                        return true;
                    }
                    cVar.l(this);
                    cVar.E();
                    a0 a0Var = cVar.n;
                    cVar.m = a0Var;
                    if (a0Var == a0.g) {
                        cVar.m = a0.f;
                    }
                    return cVar.H(r0Var);
                }
            }
