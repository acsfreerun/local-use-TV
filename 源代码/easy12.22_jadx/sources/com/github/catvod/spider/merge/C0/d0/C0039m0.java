            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.m0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0039m0 extends h1 {
                C0039m0() {
                    super("ScriptDataDoubleEscaped", 28, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    h1 h1Var;
                    char cS = c0014a.s();
                    if (cS == 0) {
                        q.q(this);
                        c0014a.a();
                        q.i((char) 65533);
                        return;
                    }
                    if (cS == '-') {
                        q.i(cS);
                        h1Var = h1.F;
                    } else {
                        if (cS != '<') {
                            if (cS != 65535) {
                                q.k(c0014a.p('-', '<', 0));
                                return;
                            } else {
                                q.p(this);
                                q.u(h1.c);
                                return;
                            }
                        }
                        q.i(cS);
                        h1Var = h1.H;
                    }
                    q.a(h1Var);
                }
            }
