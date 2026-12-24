            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum X extends j1 {
                X() {
                    super("RCDATAEndTagName", 12, null);
                }

                private void h(T t, C0107a c0107a) {
                    t.l("</");
                    t.m(t.h);
                    c0107a.P();
                    t.v(j1.c);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    j1 j1Var;
                    if (c0107a.H()) {
                        String strK = c0107a.k();
                        t.k.q(strK);
                        t.h.append(strK);
                        return;
                    }
                    char cF = c0107a.f();
                    if (cF == '\t' || cF == '\n' || cF == '\f' || cF == '\r' || cF == ' ') {
                        if (t.t()) {
                            j1Var = j1.H;
                            t.v(j1Var);
                            return;
                        }
                        h(t, c0107a);
                    }
                    if (cF == '/') {
                        if (t.t()) {
                            j1Var = j1.P;
                            t.v(j1Var);
                            return;
                        }
                        h(t, c0107a);
                    }
                    if (cF == '>' && t.t()) {
                        t.p();
                        j1Var = j1.a;
                        t.v(j1Var);
                        return;
                    }
                    h(t, c0107a);
                }
            }
