            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.z0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0157z0 extends j1 {
                C0157z0() {
                    super("AttributeValue_singleQuoted", 38, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    O o;
                    j1 j1Var;
                    String strG = c0107a.g(true);
                    if (strG.length() > 0) {
                        t.k.n(strG);
                    } else {
                        t.k.z();
                    }
                    char cF = c0107a.f();
                    if (cF != 0) {
                        if (cF == 65535) {
                            t.q(this);
                            j1Var = j1.a;
                        } else {
                            if (cF == '&') {
                                int[] iArrE = t.e('\'', true);
                                O o2 = t.k;
                                if (iArrE != null) {
                                    o2.o(iArrE);
                                    return;
                                } else {
                                    o2.m('&');
                                    return;
                                }
                            }
                            if (cF != '\'') {
                                o = t.k;
                            } else {
                                j1Var = j1.O;
                            }
                        }
                        t.v(j1Var);
                        return;
                    }
                    t.r(this);
                    o = t.k;
                    cF = 65533;
                    o.m(cF);
                }
            }
