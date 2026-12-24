            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum I0 extends j1 {
                I0() {
                    super("Comment", 46, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    char cU = c0107a.u();
                    if (cU == 0) {
                        t.r(this);
                        c0107a.a();
                        t.n.k((char) 65533);
                    } else if (cU == '-') {
                        t.a(j1.V);
                    } else {
                        if (cU != 65535) {
                            t.n.l(c0107a.q('-', 0));
                            return;
                        }
                        t.q(this);
                        t.n();
                        t.v(j1.a);
                    }
                }
            }
