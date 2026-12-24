            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum M0 extends j1 {
                M0() {
                    super("CommentEndBang", 49, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    C0116e0 c0116e0 = j1.a;
                    I0 i0 = j1.U;
                    char cF = c0107a.f();
                    if (cF != 0) {
                        if (cF == '-') {
                            t.n.l("--!");
                            t.v(j1.V);
                            return;
                        }
                        if (cF != '>') {
                            if (cF != 65535) {
                                J j = t.n;
                                j.l("--!");
                                j.k(cF);
                            } else {
                                t.q(this);
                            }
                        }
                        t.n();
                        t.v(c0116e0);
                        return;
                    }
                    t.r(this);
                    J j2 = t.n;
                    j2.l("--!");
                    j2.k((char) 65533);
                    t.v(i0);
                }
            }
