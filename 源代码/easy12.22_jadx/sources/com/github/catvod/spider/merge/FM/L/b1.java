            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum b1 extends j1 {
                b1() {
                    super("DoctypeSystemIdentifier_singleQuoted", 63, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    StringBuilder sb;
                    C0116e0 c0116e0 = j1.a;
                    char cF = c0107a.f();
                    if (cF != 0) {
                        if (cF == '\'') {
                            t.v(j1.m0);
                            return;
                        }
                        if (cF == '>') {
                            t.r(this);
                        } else if (cF != 65535) {
                            sb = t.m.g;
                        } else {
                            t.q(this);
                        }
                        t.m.h = true;
                        t.o();
                        t.v(c0116e0);
                        return;
                    }
                    t.r(this);
                    sb = t.m.g;
                    cF = 65533;
                    sb.append(cF);
                }
            }
