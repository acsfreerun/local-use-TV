            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.i0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0031i0 extends h1 {
                C0031i0() {
                    super("ScriptDataEscapedLessthanSign", 24, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    h1 h1Var;
                    if (c0014a.C()) {
                        q.h();
                        q.h.append(c0014a.s());
                        q.k("<");
                        q.i(c0014a.s());
                        h1Var = h1.D;
                    } else if (!c0014a.y('/')) {
                        q.i('<');
                        q.u(h1.x);
                        return;
                    } else {
                        q.h();
                        h1Var = h1.B;
                    }
                    q.a(h1Var);
                }
            }
