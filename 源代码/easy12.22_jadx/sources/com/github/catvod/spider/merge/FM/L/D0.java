            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum D0 extends j1 {
                D0() {
                    super("SelfClosingStartTag", 41, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    C0116e0 c0116e0 = j1.a;
                    char cF = c0107a.f();
                    if (cF == '>') {
                        t.k.m = true;
                        t.p();
                    } else {
                        if (cF != 65535) {
                            c0107a.P();
                            t.r(this);
                            t.v(j1.H);
                            return;
                        }
                        t.q(this);
                    }
                    t.v(c0116e0);
                }
            }
