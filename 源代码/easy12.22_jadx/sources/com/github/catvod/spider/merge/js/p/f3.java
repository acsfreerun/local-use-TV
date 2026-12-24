            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum f3 extends l3 {
                public f3() {
                    super("DoctypeInternalSubset", 67);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    char c;
                    com.github.catvod.spider.merge.js.n.e eVar = t0Var.l.h;
                    while (true) {
                        char c2 = 0;
                        while (true) {
                            char cD = aVar.d();
                            if (cD == 0) {
                                t0Var.l(this);
                                eVar.a((char) 65533);
                            } else if (cD == '\"') {
                                eVar.a(cD);
                                c = 2;
                                if (c2 == 0) {
                                    c2 = c;
                                } else if (c2 == 2) {
                                    break;
                                }
                            } else if (cD == '\'') {
                                eVar.a(cD);
                                c = 1;
                                if (c2 == 0) {
                                    c2 = c;
                                } else if (c2 == 1) {
                                    break;
                                }
                            } else if (cD == '-') {
                                eVar.a(cD);
                                if (c2 == 3 && aVar.l("->")) {
                                    eVar.b("->");
                                    break;
                                }
                            } else if (cD == '<') {
                                eVar.a(cD);
                                if (c2 == 0) {
                                    if (aVar.l("!--")) {
                                        eVar.b("!--");
                                        c2 = 3;
                                    } else if (aVar.l("?")) {
                                        eVar.a('?');
                                        c2 = 4;
                                    }
                                }
                            } else if (cD == '?') {
                                eVar.a(cD);
                                if (c2 == 4 && aVar.n('>')) {
                                    aVar.a();
                                    eVar.a('>');
                                    break;
                                }
                            } else {
                                e1 e1Var = l3.a;
                                if (cD != ']') {
                                    if (cD == 65535) {
                                        t0Var.k(this);
                                        t0Var.i();
                                        t0Var.m(e1Var);
                                        return;
                                    }
                                    eVar.a(cD);
                                } else if (c2 == 0) {
                                    aVar.b();
                                    int i = aVar.d;
                                    int i2 = aVar.e;
                                    char[] cArr = aVar.c;
                                    int i3 = i;
                                    while (i3 < i2 && com.github.catvod.spider.merge.js.n.j.i(cArr[i3])) {
                                        i3++;
                                    }
                                    aVar.d = i3;
                                    String strC = i3 > i ? a.c(aVar.c, aVar.a, i, i3 - i) : "";
                                    if (aVar.n('>')) {
                                        aVar.a();
                                        t0Var.i();
                                        t0Var.m(e1Var);
                                        return;
                                    }
                                    eVar.a(cD);
                                    eVar.b(strC);
                                } else {
                                    eVar.a(cD);
                                }
                            }
                        }
                    }
                }
            }
