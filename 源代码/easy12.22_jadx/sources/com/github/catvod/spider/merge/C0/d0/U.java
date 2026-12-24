            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum U extends h1 {
                U() {
                    super("RCDATAEndTagOpen", 11, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    if (!c0014a.C()) {
                        q.k("</");
                        q.u(h1.e);
                    } else {
                        q.g(false);
                        q.i.n(c0014a.s());
                        q.h.append(c0014a.s());
                        q.a(h1.o);
                    }
                }
            }
