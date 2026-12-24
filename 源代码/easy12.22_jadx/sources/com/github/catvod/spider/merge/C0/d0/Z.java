            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum Z extends h1 {
                Z() {
                    super("ScriptDataLessthanSign", 16, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    h1 h1Var;
                    char cE = c0014a.e();
                    if (cE == '!') {
                        q.k("<!");
                        h1Var = h1.v;
                    } else if (cE != '/') {
                        q.k("<");
                        if (cE != 65535) {
                            c0014a.G();
                            h1Var = h1.h;
                        } else {
                            q.p(this);
                            h1Var = h1.c;
                        }
                    } else {
                        q.h();
                        h1Var = h1.t;
                    }
                    q.u(h1Var);
                }
            }
