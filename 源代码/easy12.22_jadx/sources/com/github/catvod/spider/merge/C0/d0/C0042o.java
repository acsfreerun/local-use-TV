            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.o, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0042o extends A {
                C0042o() {
                    super("AfterAfterBody", 20, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    C0057w c0057w = A.i;
                    if (o.b()) {
                        c0016b.F((I) o);
                    } else {
                        if (o.c() || (o.f() && ((M) o).c.equals("html"))) {
                            return c0016b.X(o, c0057w);
                        }
                        if (A.a(o)) {
                            com.github.catvod.spider.merge.C0.c0.l lVarV = c0016b.V("html");
                            c0016b.E((H) o);
                            c0016b.e.add(lVarV);
                            c0016b.e.add(lVarV.k0("body"));
                        } else if (!o.d()) {
                            c0016b.n(this);
                            c0016b.j0(c0057w);
                            return c0016b.c(o);
                        }
                    }
                    return true;
                }
            }
