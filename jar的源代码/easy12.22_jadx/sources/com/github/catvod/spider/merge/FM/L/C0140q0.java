            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.q0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0140q0 extends j1 {
                C0140q0() {
                    super("ScriptDataDoubleEscapedDash", 29, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    j1 j1Var;
                    C0136o0 c0136o0 = j1.C;
                    char cF = c0107a.f();
                    if (cF != 0) {
                        if (cF == '-') {
                            t.j(cF);
                            j1Var = j1.E;
                        } else if (cF == '<') {
                            t.j(cF);
                            j1Var = j1.F;
                        } else if (cF == 65535) {
                            t.q(this);
                            j1Var = j1.a;
                        }
                        t.v(j1Var);
                        return;
                    }
                    t.r(this);
                    cF = 65533;
                    t.j(cF);
                    t.v(c0136o0);
                }
            }
