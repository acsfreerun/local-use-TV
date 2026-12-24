            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum P0 extends j1 {
                P0() {
                    super("DoctypeName", 52, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    StringBuilder sb;
                    C0116e0 c0116e0 = j1.a;
                    if (c0107a.J()) {
                        t.m.d.append(c0107a.k());
                        return;
                    }
                    char cF = c0107a.f();
                    if (cF != 0) {
                        if (cF != ' ') {
                            if (cF != '>') {
                                if (cF == 65535) {
                                    t.q(this);
                                    t.m.h = true;
                                } else if (cF != '\t' && cF != '\n' && cF != '\f' && cF != '\r') {
                                    sb = t.m.d;
                                }
                            }
                            t.o();
                            t.v(c0116e0);
                            return;
                        }
                        t.v(j1.b0);
                        return;
                    }
                    t.r(this);
                    sb = t.m.d;
                    cF = 65533;
                    sb.append(cF);
                }
            }
