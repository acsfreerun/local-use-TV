            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.r0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0141r0 extends j1 {
                C0141r0() {
                    super("ScriptDataDoubleEscapedDashDash", 30, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    j1 j1Var;
                    C0136o0 c0136o0 = j1.C;
                    char cF = c0107a.f();
                    if (cF != 0) {
                        if (cF == '-') {
                            t.j(cF);
                            return;
                        }
                        if (cF == '<') {
                            t.j(cF);
                            j1Var = j1.F;
                        } else if (cF == '>') {
                            t.j(cF);
                            j1Var = j1.f;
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
