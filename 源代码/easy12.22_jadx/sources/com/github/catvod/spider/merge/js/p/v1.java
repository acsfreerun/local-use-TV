            package com.github.catvod.spider.merge.js.p;

            import java.util.Arrays;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum v1 extends l3 {
                public v1() {
                    super("AttributeName", 34);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    aVar.r();
                    aVar.b();
                    int i = aVar.d;
                    int i2 = aVar.e;
                    char[] cArr = aVar.c;
                    int i3 = i;
                    while (i3 < i2) {
                        if (Arrays.binarySearch(l3.p0, cArr[i3]) >= 0) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    String strF = aVar.f(i, i3);
                    o0 o0Var = t0Var.j;
                    o0Var.h.b(strF.replace((char) 0, (char) 65533));
                    char cD = aVar.d();
                    if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r' || cD == ' ') {
                        t0Var.m(l3.J);
                        return;
                    }
                    if (cD != '\"' && cD != '\'') {
                        if (cD == '/') {
                            t0Var.m(l3.P);
                            return;
                        }
                        e1 e1Var = l3.a;
                        if (cD == 65535) {
                            t0Var.k(this);
                            t0Var.m(e1Var);
                            return;
                        }
                        switch (cD) {
                            case '<':
                                break;
                            case '=':
                                t0Var.m(l3.K);
                                break;
                            case '>':
                                t0Var.j();
                                t0Var.m(e1Var);
                                break;
                            case '?':
                            default:
                                t0Var.j.h.a(cD);
                                break;
                        }
                        return;
                    }
                    t0Var.l(this);
                    t0Var.j.h.a(cD);
                }
            }
