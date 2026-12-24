            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum N0 extends h1 {
                N0() {
                    super("DoctypeName", 52, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    StringBuilder sb;
                    C0019c0 c0019c0 = h1.c;
                    if (c0014a.C()) {
                        q.m.b.append(c0014a.j());
                        return;
                    }
                    char cE = c0014a.e();
                    if (cE != 0) {
                        if (cE != ' ') {
                            if (cE != '>') {
                                if (cE == 65535) {
                                    q.p(this);
                                    q.m.f = true;
                                } else if (cE != '\t' && cE != '\n' && cE != '\f' && cE != '\r') {
                                    sb = q.m.b;
                                }
                            }
                            q.n();
                            q.u(c0019c0);
                            return;
                        }
                        q.u(h1.d0);
                        return;
                    }
                    q.q(this);
                    sb = q.m.b;
                    cE = 65533;
                    sb.append(cE);
                }
            }
