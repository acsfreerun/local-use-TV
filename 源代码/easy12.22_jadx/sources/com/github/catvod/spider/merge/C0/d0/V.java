            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum V extends h1 {
                V() {
                    super("RCDATAEndTagName", 12, null);
                }

                private void h(Q q, C0014a c0014a) {
                    q.k("</");
                    q.l(q.h);
                    c0014a.G();
                    q.u(h1.e);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    h1 h1Var;
                    if (c0014a.C()) {
                        String strJ = c0014a.j();
                        q.i.o(strJ);
                        q.h.append(strJ);
                        return;
                    }
                    char cE = c0014a.e();
                    if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r' || cE == ' ') {
                        if (q.s()) {
                            h1Var = h1.J;
                            q.u(h1Var);
                            return;
                        }
                        h(q, c0014a);
                    }
                    if (cE == '/') {
                        if (q.s()) {
                            h1Var = h1.R;
                            q.u(h1Var);
                            return;
                        }
                        h(q, c0014a);
                    }
                    if (cE == '>' && q.s()) {
                        q.o();
                        h1Var = h1.c;
                        q.u(h1Var);
                        return;
                    }
                    h(q, c0014a);
                }
            }
