            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum W extends j1 {
                W() {
                    super("RCDATAEndTagOpen", 11, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    if (!c0107a.H()) {
                        t.l("</");
                        t.v(j1.c);
                    } else {
                        t.h(false);
                        t.k.p(c0107a.u());
                        t.h.append(c0107a.u());
                        t.a(j1.m);
                    }
                }
            }
