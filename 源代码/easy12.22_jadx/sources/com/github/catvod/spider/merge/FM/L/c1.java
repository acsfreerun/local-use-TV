            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum c1 extends j1 {
                c1() {
                    super("AfterDoctypeSystemIdentifier", 64, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    C0116e0 c0116e0 = j1.a;
                    char cF = c0107a.f();
                    if (cF == '\t' || cF == '\n' || cF == '\f' || cF == '\r' || cF == ' ') {
                        return;
                    }
                    if (cF != '>') {
                        if (cF != 65535) {
                            t.r(this);
                            t.v(j1.n0);
                            return;
                        } else {
                            t.q(this);
                            t.m.h = true;
                        }
                    }
                    t.o();
                    t.v(c0116e0);
                }
            }
