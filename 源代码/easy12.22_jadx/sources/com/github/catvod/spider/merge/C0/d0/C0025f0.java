            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.f0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0025f0 extends h1 {
                C0025f0() {
                    super("ScriptDataEscaped", 21, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    h1 h1Var;
                    if (c0014a.t()) {
                        q.p(this);
                        q.u(h1.c);
                        return;
                    }
                    char cS = c0014a.s();
                    if (cS == 0) {
                        q.q(this);
                        c0014a.a();
                        q.i((char) 65533);
                        return;
                    }
                    if (cS == '-') {
                        q.i('-');
                        h1Var = h1.y;
                    } else {
                        if (cS != '<') {
                            q.k(c0014a.p('-', '<', 0));
                            return;
                        }
                        h1Var = h1.A;
                    }
                    q.a(h1Var);
                }
            }
