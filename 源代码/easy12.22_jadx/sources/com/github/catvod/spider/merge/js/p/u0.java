            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum u0 extends l3 {
                public u0() {
                    super("TagName", 9);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    String strF;
                    aVar.b();
                    int i = aVar.d;
                    int i2 = aVar.e;
                    char[] cArr = aVar.c;
                    int i3 = i;
                    while (true) {
                        if (i3 >= i2) {
                            strF = aVar.f(i, i3);
                            break;
                        }
                        char c = cArr[i3];
                        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ' || c == '/' || c == '>') {
                            strF = aVar.f(i, i3);
                            break;
                        }
                        i3++;
                    }
                    t0Var.j.i(strF);
                    char cD = aVar.d();
                    if (cD == 0) {
                        t0Var.j.i(l3.r0);
                        return;
                    }
                    if (cD != ' ') {
                        if (cD == '/') {
                            t0Var.m(l3.P);
                            return;
                        }
                        e1 e1Var = l3.a;
                        if (cD == '>') {
                            t0Var.j();
                            t0Var.m(e1Var);
                            return;
                        } else if (cD == 65535) {
                            t0Var.k(this);
                            t0Var.m(e1Var);
                            return;
                        } else if (cD != '\t' && cD != '\n' && cD != '\f' && cD != '\r') {
                            t0Var.j.i(String.valueOf(cD));
                            return;
                        }
                    }
                    t0Var.m(l3.H);
                }
            }
