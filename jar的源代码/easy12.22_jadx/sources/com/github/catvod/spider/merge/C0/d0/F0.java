            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum F0 extends h1 {
                F0() {
                    super("CommentStartDash", 45, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    C0019c0 c0019c0 = h1.c;
                    G0 g0 = h1.W;
                    char cE = c0014a.e();
                    if (cE != 0) {
                        if (cE == '-') {
                            q.u(h1.V);
                            return;
                        }
                        if (cE == '>') {
                            q.q(this);
                        } else if (cE != 65535) {
                            q.n.i(cE);
                        } else {
                            q.p(this);
                        }
                        q.m();
                        q.u(c0019c0);
                        return;
                    }
                    q.q(this);
                    q.n.i((char) 65533);
                    q.u(g0);
                }
            }
