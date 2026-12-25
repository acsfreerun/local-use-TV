            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum Y0 extends h1 {
                Y0() {
                    super("DoctypeSystemIdentifier_doubleQuoted", 62, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    StringBuilder sb;
                    C0019c0 c0019c0 = h1.c;
                    char cE = c0014a.e();
                    if (cE != 0) {
                        if (cE == '\"') {
                            q.u(h1.o0);
                            return;
                        }
                        if (cE == '>') {
                            q.q(this);
                        } else if (cE != 65535) {
                            sb = q.m.e;
                        } else {
                            q.p(this);
                        }
                        q.m.f = true;
                        q.n();
                        q.u(c0019c0);
                        return;
                    }
                    q.q(this);
                    sb = q.m.e;
                    cE = 65533;
                    sb.append(cE);
                }
            }
