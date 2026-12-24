            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum D0 extends h1 {
                D0() {
                    super("MarkupDeclarationOpen", 43, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    h1 h1Var;
                    if (c0014a.w("--")) {
                        q.n.g();
                        h1Var = h1.U;
                    } else if (c0014a.x("DOCTYPE")) {
                        h1Var = h1.a0;
                    } else {
                        if (!c0014a.w("[CDATA[")) {
                            q.q(this);
                            q.e();
                            q.a(h1.S);
                            return;
                        }
                        q.h();
                        h1Var = h1.q0;
                    }
                    q.u(h1Var);
                }
            }
