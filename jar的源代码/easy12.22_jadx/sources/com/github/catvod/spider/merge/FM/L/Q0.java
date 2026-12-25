            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum Q0 extends j1 {
                Q0() {
                    super("AfterDoctypeName", 53, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    j1 j1Var;
                    C0116e0 c0116e0 = j1.a;
                    if (c0107a.w()) {
                        t.q(this);
                        t.m.h = true;
                        t.o();
                        t.v(c0116e0);
                        return;
                    }
                    if (c0107a.F('\t', '\n', '\r', '\f', ' ')) {
                        c0107a.a();
                        return;
                    }
                    if (c0107a.E('>')) {
                        t.o();
                        t.a(c0116e0);
                        return;
                    }
                    if (c0107a.D("PUBLIC")) {
                        t.m.e = "PUBLIC";
                        j1Var = j1.c0;
                    } else {
                        if (!c0107a.D("SYSTEM")) {
                            t.r(this);
                            t.m.h = true;
                            t.a(j1.n0);
                            return;
                        }
                        t.m.e = "SYSTEM";
                        j1Var = j1.i0;
                    }
                    t.v(j1Var);
                }
            }
