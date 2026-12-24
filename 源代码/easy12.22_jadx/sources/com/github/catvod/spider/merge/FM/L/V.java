            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum V extends j1 {
                V() {
                    super("RcdataLessthanSign", 10, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    j1 j1Var;
                    if (c0107a.E('/')) {
                        t.i();
                        t.a(j1.l);
                        return;
                    }
                    if (!c0107a.H() || t.b() == null || c0107a.t(t.c())) {
                        t.l("<");
                        j1Var = j1.c;
                    } else {
                        O oH = t.h(false);
                        oH.v(t.b());
                        t.k = oH;
                        t.p();
                        j1Var = j1.h;
                    }
                    t.v(j1Var);
                }
            }
