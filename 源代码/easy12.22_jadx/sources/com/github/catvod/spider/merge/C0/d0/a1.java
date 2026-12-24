            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum a1 extends h1 {
                a1() {
                    super("AfterDoctypeSystemIdentifier", 64, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    C0019c0 c0019c0 = h1.c;
                    char cE = c0014a.e();
                    if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r' || cE == ' ') {
                        return;
                    }
                    if (cE != '>') {
                        if (cE != 65535) {
                            q.q(this);
                            q.u(h1.p0);
                            return;
                        } else {
                            q.p(this);
                            q.m.f = true;
                        }
                    }
                    q.n();
                    q.u(c0019c0);
                }
            }
