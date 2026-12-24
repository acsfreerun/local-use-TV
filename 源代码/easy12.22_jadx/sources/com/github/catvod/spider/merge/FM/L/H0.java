            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum H0 extends j1 {
                H0() {
                    super("CommentStartDash", 45, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    C0116e0 c0116e0 = j1.a;
                    I0 i0 = j1.U;
                    char cF = c0107a.f();
                    if (cF != 0) {
                        if (cF == '-') {
                            t.v(j1.W);
                            return;
                        }
                        if (cF == '>') {
                            t.r(this);
                        } else if (cF != 65535) {
                            t.n.k(cF);
                        } else {
                            t.q(this);
                        }
                        t.n();
                        t.v(c0116e0);
                        return;
                    }
                    t.r(this);
                    t.n.k((char) 65533);
                    t.v(i0);
                }
            }
