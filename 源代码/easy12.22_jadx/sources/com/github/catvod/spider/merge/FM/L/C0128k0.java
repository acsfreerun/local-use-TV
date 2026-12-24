            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.k0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0128k0 extends j1 {
                C0128k0() {
                    super("ScriptDataEscapedLessthanSign", 24, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    j1 j1Var;
                    if (c0107a.H()) {
                        t.i();
                        t.h.append(c0107a.u());
                        t.l("<");
                        t.j(c0107a.u());
                        j1Var = j1.B;
                    } else if (!c0107a.E('/')) {
                        t.j('<');
                        t.v(j1.v);
                        return;
                    } else {
                        t.i();
                        j1Var = j1.z;
                    }
                    t.a(j1Var);
                }
            }
