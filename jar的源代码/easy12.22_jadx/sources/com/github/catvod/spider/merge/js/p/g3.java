            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum g3 extends l3 {
                public g3() {
                    super("CdataSection", 68);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    int i;
                    String strI;
                    aVar.b();
                    char cCharAt = "]]>".charAt(0);
                    int i2 = aVar.d;
                    while (true) {
                        int i3 = aVar.e;
                        if (i2 >= i3) {
                            i = -1;
                            break;
                        }
                        if (cCharAt != aVar.c[i2]) {
                            do {
                                i2++;
                                i3 = aVar.e;
                                if (i2 >= i3) {
                                    break;
                                }
                            } while (cCharAt != aVar.c[i2]);
                        }
                        int i4 = i2 + 1;
                        int i5 = i2 + 3;
                        if (i2 < i3 && i5 <= i3) {
                            int i6 = i4;
                            for (int i7 = 1; i6 < i5 && "]]>".charAt(i7) == aVar.c[i6]; i7++) {
                                i6++;
                            }
                            if (i6 == i5) {
                                i = i2 - aVar.d;
                                break;
                            }
                        }
                        i2 = i4;
                    }
                    if (i != -1) {
                        strI = a.c(aVar.c, aVar.a, aVar.d, i);
                        aVar.d += i;
                    } else {
                        int i8 = aVar.e;
                        int i9 = aVar.d;
                        if (i8 - i9 < 3) {
                            strI = aVar.i();
                        } else {
                            int i10 = i8 - 2;
                            String strC = a.c(aVar.c, aVar.a, i9, i10 - i9);
                            aVar.d = i10;
                            strI = strC;
                        }
                    }
                    t0Var.g.b(strI);
                    if (aVar.l("]]>") || aVar.k()) {
                        String strG = t0Var.g.g();
                        h0 h0Var = new h0();
                        com.github.catvod.spider.merge.js.n.e eVar = h0Var.d;
                        eVar.f();
                        eVar.b = strG;
                        t0Var.f(h0Var);
                        t0Var.m(l3.a);
                    }
                }
            }
