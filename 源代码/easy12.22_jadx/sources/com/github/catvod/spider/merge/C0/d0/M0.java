            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum M0 extends h1 {
                M0() {
                    super("BeforeDoctypeName", 51, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    N0 n0 = h1.c0;
                    if (c0014a.C()) {
                        q.f();
                        q.u(n0);
                        return;
                    }
                    char cE = c0014a.e();
                    if (cE == 0) {
                        q.q(this);
                        q.f();
                        q.m.b.append((char) 65533);
                    } else {
                        if (cE == ' ') {
                            return;
                        }
                        if (cE == 65535) {
                            q.p(this);
                            q.f();
                            q.m.f = true;
                            q.n();
                            q.u(h1.c);
                            return;
                        }
                        if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r') {
                            return;
                        }
                        q.f();
                        q.m.b.append(cE);
                    }
                    q.u(n0);
                }
            }
