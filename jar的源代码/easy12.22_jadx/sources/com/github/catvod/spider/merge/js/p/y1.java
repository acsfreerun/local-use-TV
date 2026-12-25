            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum y1 extends l3 {
                public y1() {
                    super("AttributeValue_doubleQuoted", 37);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    aVar.r();
                    String strH = aVar.h((char) 0, '&', '\"');
                    if (strH.length() > 0) {
                        t0Var.j.i.b(strH);
                    } else {
                        t0Var.j.j = true;
                    }
                    int iR = aVar.r();
                    char cD = aVar.d();
                    if (cD == 0) {
                        t0Var.l(this);
                        t0Var.j.g((char) 65533, iR, aVar.r());
                        return;
                    }
                    if (cD == '\"') {
                        t0Var.m(l3.O);
                        return;
                    }
                    if (cD != '&') {
                        if (cD != 65535) {
                            t0Var.j.g(cD, iR, aVar.r());
                            return;
                        } else {
                            t0Var.k(this);
                            t0Var.m(l3.a);
                            return;
                        }
                    }
                    int[] iArrC = t0Var.c('\"', true);
                    o0 o0Var = t0Var.j;
                    if (iArrC != null) {
                        o0Var.h(iArrC, iR, aVar.r());
                    } else {
                        o0Var.g('&', iR, aVar.r());
                    }
                }
            }
