            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum g1 extends h1 {
                g1() {
                    super("EndTagOpen", 8, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    C0019c0 c0019c0 = h1.c;
                    if (c0014a.t()) {
                        q.p(this);
                        q.k("</");
                        q.u(c0019c0);
                    } else {
                        if (c0014a.C()) {
                            q.g(false);
                            q.u(h1.l);
                            return;
                        }
                        boolean zY = c0014a.y('>');
                        q.q(this);
                        if (zY) {
                            q.a(c0019c0);
                        } else {
                            q.e();
                            q.a(h1.S);
                        }
                    }
                }
            }
