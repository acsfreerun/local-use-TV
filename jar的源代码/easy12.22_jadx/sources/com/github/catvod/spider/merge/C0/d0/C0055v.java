            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.v, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0055v extends A {
                C0055v() {
                    super("AfterHead", 5, null);
                }

                private boolean e(O o, C0016b c0016b) {
                    c0016b.f("body");
                    c0016b.o(true);
                    return c0016b.c(o);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    C0057w c0057w = A.i;
                    if (A.a(o)) {
                        c0016b.E((H) o);
                    } else if (o.b()) {
                        c0016b.F((I) o);
                    } else if (o.c()) {
                        c0016b.n(this);
                    } else {
                        if (o.f()) {
                            M m = (M) o;
                            String str = m.c;
                            if (str.equals("html")) {
                                return c0016b.X(o, c0057w);
                            }
                            if (str.equals("body")) {
                                c0016b.D(m);
                                c0016b.o(false);
                                c0016b.j0(c0057w);
                            } else if (str.equals("frameset")) {
                                c0016b.D(m);
                                c0016b.j0(A.u);
                            } else if (com.github.catvod.spider.merge.C0.b0.b.b(str, C0063z.g)) {
                                c0016b.n(this);
                                com.github.catvod.spider.merge.C0.c0.l lVarU = c0016b.u();
                                c0016b.e.add(lVarU);
                                c0016b.X(o, A.f);
                                c0016b.c0(lVarU);
                            } else if (str.equals("head")) {
                                c0016b.n(this);
                                return false;
                            }
                        } else if (o.e() && !com.github.catvod.spider.merge.C0.b0.b.b(((L) o).c, C0063z.d)) {
                            c0016b.n(this);
                            return false;
                        }
                        e(o, c0016b);
                    }
                    return true;
                }
            }
