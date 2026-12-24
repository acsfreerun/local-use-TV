            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum W0 extends h1 {
                W0() {
                    super("AfterDoctypeSystemKeyword", 60, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    h1 h1Var;
                    C0019c0 c0019c0 = h1.c;
                    char cE = c0014a.e();
                    if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r' || cE == ' ') {
                        h1Var = h1.l0;
                    } else if (cE == '\"') {
                        q.q(this);
                        h1Var = h1.m0;
                    } else {
                        if (cE != '\'') {
                            if (cE == '>') {
                                q.q(this);
                            } else {
                                if (cE != 65535) {
                                    q.q(this);
                                    q.m.f = true;
                                    q.n();
                                    return;
                                }
                                q.p(this);
                            }
                            q.m.f = true;
                            q.n();
                            q.u(c0019c0);
                            return;
                        }
                        q.q(this);
                        h1Var = h1.n0;
                    }
                    q.u(h1Var);
                }
            }
