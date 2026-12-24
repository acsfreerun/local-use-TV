            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.h0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0122h0 extends j1 {
                C0122h0() {
                    super("ScriptDataEscaped", 21, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    j1 j1Var;
                    if (c0107a.w()) {
                        t.q(this);
                        t.v(j1.a);
                        return;
                    }
                    char cU = c0107a.u();
                    if (cU == 0) {
                        t.r(this);
                        c0107a.a();
                        t.j((char) 65533);
                        return;
                    }
                    if (cU == '-') {
                        t.j('-');
                        j1Var = j1.w;
                    } else {
                        if (cU != '<') {
                            t.l(c0107a.q('-', '<', 0));
                            return;
                        }
                        j1Var = j1.y;
                    }
                    t.a(j1Var);
                }
            }
