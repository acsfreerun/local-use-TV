            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.c0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0019c0 extends h1 {
                C0019c0() {
                    super("Data", 0, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    h1 h1Var;
                    char cS = c0014a.s();
                    if (cS == 0) {
                        q.q(this);
                        q.i(c0014a.e());
                        return;
                    }
                    if (cS == '&') {
                        h1Var = h1.d;
                    } else {
                        if (cS != '<') {
                            if (cS != 65535) {
                                q.k(c0014a.g());
                                return;
                            } else {
                                q.j(new K());
                                return;
                            }
                        }
                        h1Var = h1.j;
                    }
                    q.a(h1Var);
                }
            }
