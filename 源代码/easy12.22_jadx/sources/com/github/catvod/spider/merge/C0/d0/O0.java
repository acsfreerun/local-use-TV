            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum O0 extends h1 {
                O0() {
                    super("AfterDoctypeName", 53, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    h1 h1Var;
                    C0019c0 c0019c0 = h1.c;
                    if (c0014a.t()) {
                        q.p(this);
                        q.m.f = true;
                        q.n();
                        q.u(c0019c0);
                        return;
                    }
                    if (c0014a.z('\t', '\n', '\r', '\f', ' ')) {
                        c0014a.a();
                        return;
                    }
                    if (c0014a.y('>')) {
                        q.n();
                        q.a(c0019c0);
                        return;
                    }
                    if (c0014a.x("PUBLIC")) {
                        q.m.c = "PUBLIC";
                        h1Var = h1.e0;
                    } else {
                        if (!c0014a.x("SYSTEM")) {
                            q.q(this);
                            q.m.f = true;
                            q.a(h1.p0);
                            return;
                        }
                        q.m.c = "SYSTEM";
                        h1Var = h1.k0;
                    }
                    q.u(h1Var);
                }
            }
