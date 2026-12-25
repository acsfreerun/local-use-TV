            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum F0 extends j1 {
                F0() {
                    super("MarkupDeclarationOpen", 43, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    j1 j1Var;
                    if (c0107a.C("--")) {
                        t.n.h();
                        j1Var = j1.S;
                    } else if (c0107a.D("DOCTYPE")) {
                        j1Var = j1.Y;
                    } else if (c0107a.C("[CDATA[")) {
                        t.i();
                        j1Var = j1.o0;
                    } else {
                        t.r(this);
                        t.f();
                        j1Var = j1.Q;
                    }
                    t.v(j1Var);
                }
            }
