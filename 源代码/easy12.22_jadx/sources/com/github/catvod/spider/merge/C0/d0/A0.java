            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum A0 extends h1 {
                A0() {
                    super("AfterAttributeValue_quoted", 40, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    C0019c0 c0019c0 = h1.c;
                    C0050s0 c0050s0 = h1.J;
                    char cE = c0014a.e();
                    if (cE != '\t' && cE != '\n' && cE != '\f' && cE != '\r' && cE != ' ') {
                        if (cE == '/') {
                            q.u(h1.R);
                            return;
                        }
                        if (cE == '>') {
                            q.o();
                        } else if (cE != 65535) {
                            c0014a.G();
                            q.q(this);
                        } else {
                            q.p(this);
                        }
                        q.u(c0019c0);
                        return;
                    }
                    q.u(c0050s0);
                }
            }
