            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum C0 extends j1 {
                C0() {
                    super("AfterAttributeValue_quoted", 40, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    C0116e0 c0116e0 = j1.a;
                    C0147u0 c0147u0 = j1.H;
                    char cF = c0107a.f();
                    if (cF != '\t' && cF != '\n' && cF != '\f' && cF != '\r' && cF != ' ') {
                        if (cF == '/') {
                            t.v(j1.P);
                            return;
                        }
                        if (cF == '>') {
                            t.p();
                        } else if (cF != 65535) {
                            c0107a.P();
                            t.r(this);
                        } else {
                            t.q(this);
                        }
                        t.v(c0116e0);
                        return;
                    }
                    t.v(c0147u0);
                }
            }
