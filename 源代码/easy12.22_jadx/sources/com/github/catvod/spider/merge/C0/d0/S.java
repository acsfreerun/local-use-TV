            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum S extends h1 {
                S() {
                    super("TagName", 9, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    h1 h1Var;
                    C0019c0 c0019c0 = h1.c;
                    q.i.o(c0014a.m());
                    char cE = c0014a.e();
                    if (cE == 0) {
                        q.i.o(h1.t0);
                        return;
                    }
                    if (cE == ' ') {
                        h1Var = h1.J;
                    } else {
                        if (cE != '/') {
                            if (cE != '<') {
                                if (cE != '>') {
                                    if (cE != 65535) {
                                        if (cE != '\t' && cE != '\n' && cE != '\f' && cE != '\r') {
                                            q.i.n(cE);
                                            return;
                                        }
                                        h1Var = h1.J;
                                    } else {
                                        q.p(this);
                                    }
                                }
                                q.u(c0019c0);
                                return;
                            }
                            c0014a.G();
                            q.q(this);
                            q.o();
                            q.u(c0019c0);
                            return;
                        }
                        h1Var = h1.R;
                    }
                    q.u(h1Var);
                }
            }
