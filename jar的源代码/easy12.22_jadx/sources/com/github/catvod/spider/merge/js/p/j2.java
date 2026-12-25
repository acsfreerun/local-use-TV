            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum j2 extends l3 {
                public j2() {
                    super("Comment", 47);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    char cJ = aVar.j();
                    if (cJ == 0) {
                        t0Var.l(this);
                        aVar.a();
                        t0Var.m.g((char) 65533);
                        return;
                    }
                    if (cJ == '-') {
                        t0Var.a(l3.V);
                        return;
                    }
                    if (cJ == 65535) {
                        t0Var.k(this);
                        t0Var.h();
                        t0Var.m(l3.a);
                        return;
                    }
                    j0 j0Var = t0Var.m;
                    aVar.b();
                    int i = aVar.d;
                    int i2 = aVar.e;
                    char[] cArr = aVar.c;
                    int i3 = i;
                    while (i3 < i2) {
                        char c = cArr[i3];
                        if (c == '-' || c == 0) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    j0Var.d.b(aVar.f(i, i3));
                }
            }
