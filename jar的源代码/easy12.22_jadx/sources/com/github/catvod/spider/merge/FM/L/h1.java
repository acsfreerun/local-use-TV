            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum h1 extends j1 {
                h1() {
                    super("TagOpen", 7, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    j1 j1Var;
                    j1 j1Var2;
                    char cU = c0107a.u();
                    if (cU == '!') {
                        j1Var = j1.R;
                    } else {
                        if (cU != '/') {
                            if (cU == '?') {
                                t.f();
                                j1Var2 = j1.Q;
                            } else if (c0107a.H()) {
                                t.h(true);
                                j1Var2 = j1.j;
                            } else {
                                t.r(this);
                                t.j('<');
                                j1Var2 = j1.a;
                            }
                            t.v(j1Var2);
                            return;
                        }
                        j1Var = j1.i;
                    }
                    t.a(j1Var);
                }
            }
