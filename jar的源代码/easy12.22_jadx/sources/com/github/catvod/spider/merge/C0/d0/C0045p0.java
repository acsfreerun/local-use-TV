            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.p0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0045p0 extends h1 {
                C0045p0() {
                    super("ScriptDataDoubleEscapedDashDash", 30, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    h1 h1Var;
                    C0039m0 c0039m0 = h1.E;
                    char cE = c0014a.e();
                    if (cE != 0) {
                        if (cE == '-') {
                            q.i(cE);
                            return;
                        }
                        if (cE == '<') {
                            q.i(cE);
                            h1Var = h1.H;
                        } else if (cE == '>') {
                            q.i(cE);
                            h1Var = h1.h;
                        } else if (cE == 65535) {
                            q.p(this);
                            h1Var = h1.c;
                        }
                        q.u(h1Var);
                        return;
                    }
                    q.q(this);
                    cE = 65533;
                    q.i(cE);
                    q.u(c0039m0);
                }
            }
