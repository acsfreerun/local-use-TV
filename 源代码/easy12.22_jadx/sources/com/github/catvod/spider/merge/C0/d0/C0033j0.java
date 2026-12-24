            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.j0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0033j0 extends h1 {
                C0033j0() {
                    super("ScriptDataEscapedEndTagOpen", 25, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    if (!c0014a.C()) {
                        q.k("</");
                        q.u(h1.x);
                    } else {
                        q.g(false);
                        q.i.n(c0014a.s());
                        q.h.append(c0014a.s());
                        q.a(h1.C);
                    }
                }
            }
