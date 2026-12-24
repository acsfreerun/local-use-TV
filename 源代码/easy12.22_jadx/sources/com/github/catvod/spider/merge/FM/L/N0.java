            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum N0 extends j1 {
                N0() {
                    super("Doctype", 50, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    O0 o0 = j1.Z;
                    char cF = c0107a.f();
                    if (cF != '\t' && cF != '\n' && cF != '\f' && cF != '\r' && cF != ' ') {
                        if (cF != '>') {
                            if (cF != 65535) {
                                t.r(this);
                            } else {
                                t.q(this);
                            }
                        }
                        t.r(this);
                        t.g();
                        t.m.h = true;
                        t.o();
                        t.v(j1.a);
                        return;
                    }
                    t.v(o0);
                }
            }
