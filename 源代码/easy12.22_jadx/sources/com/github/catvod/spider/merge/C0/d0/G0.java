            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum G0 extends h1 {
                G0() {
                    super("Comment", 46, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    char cS = c0014a.s();
                    if (cS == 0) {
                        q.q(this);
                        c0014a.a();
                        q.n.i((char) 65533);
                    } else if (cS == '-') {
                        q.a(h1.X);
                    } else {
                        if (cS != 65535) {
                            q.n.j(c0014a.p('-', 0));
                            return;
                        }
                        q.p(this);
                        q.m();
                        q.u(h1.c);
                    }
                }
            }
