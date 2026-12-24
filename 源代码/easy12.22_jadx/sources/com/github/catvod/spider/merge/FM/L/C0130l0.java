            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.l0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0130l0 extends j1 {
                C0130l0() {
                    super("ScriptDataEscapedEndTagOpen", 25, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    if (!c0107a.H()) {
                        t.l("</");
                        t.v(j1.v);
                    } else {
                        t.h(false);
                        t.k.p(c0107a.u());
                        t.h.append(c0107a.u());
                        t.a(j1.A);
                    }
                }
            }
