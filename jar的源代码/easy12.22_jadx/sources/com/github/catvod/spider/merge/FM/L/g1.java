            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum g1 extends j1 {
                g1() {
                    super("PLAINTEXT", 6, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    char cU = c0107a.u();
                    if (cU == 0) {
                        t.r(this);
                        c0107a.a();
                        t.j((char) 65533);
                    } else if (cU != 65535) {
                        t.l(c0107a.p((char) 0));
                    } else {
                        t.k(new L());
                    }
                }
            }
