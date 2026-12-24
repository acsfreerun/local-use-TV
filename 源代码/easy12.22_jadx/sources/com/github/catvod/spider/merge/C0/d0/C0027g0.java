            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.g0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0027g0 extends h1 {
                C0027g0() {
                    super("ScriptDataEscapedDash", 22, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    h1 h1Var;
                    C0025f0 c0025f0 = h1.x;
                    if (c0014a.t()) {
                        q.p(this);
                        q.u(h1.c);
                        return;
                    }
                    char cE = c0014a.e();
                    if (cE != 0) {
                        if (cE == '-') {
                            q.i(cE);
                            h1Var = h1.z;
                        } else if (cE == '<') {
                            h1Var = h1.A;
                        }
                        q.u(h1Var);
                        return;
                    }
                    q.q(this);
                    cE = 65533;
                    q.i(cE);
                    q.u(c0025f0);
                }
            }
