            package com.github.catvod.spider.merge.js.p;

            import java.util.Arrays;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum b2 extends l3 {
                public b2() {
                    super("AttributeValue_unquoted", 39);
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
                        if (Arrays.binarySearch(l3.q0, cArr[i3]) >= 0) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    String strF = aVar.f(i, i3);
                    if (strF.length() > 0) {
                        t0Var.j.i.b(strF);
                    }
                    int iR = aVar.r();
                    char cD = aVar.d();
                    if (cD == 0) {
                        t0Var.l(this);
                        t0Var.j.g((char) 65533, iR, aVar.r());
                        return;
                    }
                    if (cD != ' ') {
                        if (cD != '\"' && cD != '`') {
                            e1 e1Var = l3.a;
                            if (cD == 65535) {
                                t0Var.k(this);
                                t0Var.m(e1Var);
                                return;
                            }
                            if (cD != '\t' && cD != '\n' && cD != '\f' && cD != '\r') {
                                if (cD == '&') {
                                    int[] iArrC = t0Var.c('>', true);
                                    o0 o0Var = t0Var.j;
                                    if (iArrC != null) {
                                        o0Var.h(iArrC, iR, aVar.r());
                                        return;
                                    } else {
                                        o0Var.g('&', iR, aVar.r());
                                        return;
                                    }
                                }
                                if (cD != '\'') {
                                    switch (cD) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            t0Var.j();
                                            t0Var.m(e1Var);
                                            break;
                                        default:
                                            t0Var.j.g(cD, iR, aVar.r());
                                            break;
                                    }
                                    return;
                                }
                            }
                        }
                        t0Var.l(this);
                        t0Var.j.g(cD, iR, aVar.r());
                        return;
                    }
                    t0Var.m(l3.H);
                }
            }
