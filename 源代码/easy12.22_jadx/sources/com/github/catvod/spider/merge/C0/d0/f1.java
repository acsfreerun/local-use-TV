            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum f1 extends h1 {
                f1() {
                    super("TagOpen", 7, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    h1 h1Var;
                    h1 h1Var2;
                    char cS = c0014a.s();
                    if (cS == '!') {
                        h1Var = h1.T;
                    } else if (cS == '/') {
                        h1Var = h1.k;
                    } else {
                        if (cS != '?') {
                            if (c0014a.C()) {
                                q.g(true);
                                h1Var2 = h1.l;
                            } else {
                                q.q(this);
                                q.i('<');
                                h1Var2 = h1.c;
                            }
                            q.u(h1Var2);
                            return;
                        }
                        q.e();
                        h1Var = h1.S;
                    }
                    q.a(h1Var);
                }
            }
