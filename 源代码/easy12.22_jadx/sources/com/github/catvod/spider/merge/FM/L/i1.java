            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum i1 extends j1 {
                i1() {
                    super("EndTagOpen", 8, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    j1 j1Var;
                    C0116e0 c0116e0 = j1.a;
                    if (c0107a.w()) {
                        t.q(this);
                        t.l("</");
                        t.v(c0116e0);
                        return;
                    }
                    if (c0107a.H()) {
                        t.h(false);
                        j1Var = j1.j;
                    } else {
                        boolean zE = c0107a.E('>');
                        t.r(this);
                        if (zE) {
                            t.a(c0116e0);
                            return;
                        } else {
                            t.f();
                            t.n.k('/');
                            j1Var = j1.Q;
                        }
                    }
                    t.v(j1Var);
                }
            }
