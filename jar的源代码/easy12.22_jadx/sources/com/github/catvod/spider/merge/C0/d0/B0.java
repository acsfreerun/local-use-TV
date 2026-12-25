            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum B0 extends h1 {
                B0() {
                    super("SelfClosingStartTag", 41, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    C0019c0 c0019c0 = h1.c;
                    char cE = c0014a.e();
                    if (cE == '>') {
                        q.i.i = true;
                        q.o();
                    } else {
                        if (cE != 65535) {
                            c0014a.G();
                            q.q(this);
                            q.u(h1.J);
                            return;
                        }
                        q.p(this);
                    }
                    q.u(c0019c0);
                }
            }
