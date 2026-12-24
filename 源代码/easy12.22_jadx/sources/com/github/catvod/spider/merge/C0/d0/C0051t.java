            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.t, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0051t extends A {
                C0051t() {
                    super("InHead", 3, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    A a;
                    C0059x c0059x = A.j;
                    if (A.a(o)) {
                        c0016b.E((H) o);
                        return true;
                    }
                    int iA = com.github.catvod.spider.merge.C0.l.a.a(o.a);
                    if (iA == 0) {
                        c0016b.n(this);
                        return false;
                    }
                    if (iA == 1) {
                        M m = (M) o;
                        String str = m.c;
                        if (str.equals("html")) {
                            return A.i.d(o, c0016b);
                        }
                        if (com.github.catvod.spider.merge.C0.b0.b.b(str, C0063z.a)) {
                            com.github.catvod.spider.merge.C0.c0.l lVarG = c0016b.G(m);
                            if (str.equals("base") && lVarG.o("href")) {
                                c0016b.Q(lVarG);
                            }
                        } else if (str.equals("meta")) {
                            c0016b.G(m);
                        } else if (str.equals("title")) {
                            c0016b.c.u(h1.e);
                            c0016b.P();
                            c0016b.j0(c0059x);
                            c0016b.D(m);
                        } else if (com.github.catvod.spider.merge.C0.b0.b.b(str, C0063z.b)) {
                            A.b(m, c0016b);
                        } else if (str.equals("noscript")) {
                            c0016b.D(m);
                            a = A.g;
                            c0016b.j0(a);
                        } else {
                            if (!str.equals("script")) {
                                if (str.equals("head")) {
                                    c0016b.n(this);
                                    return false;
                                }
                                c0016b.d("head");
                                return c0016b.c(o);
                            }
                            c0016b.c.u(h1.h);
                            c0016b.P();
                            c0016b.j0(c0059x);
                            c0016b.D(m);
                        }
                    } else if (iA == 2) {
                        String str2 = ((L) o).c;
                        if (!str2.equals("head")) {
                            if (com.github.catvod.spider.merge.C0.b0.b.b(str2, C0063z.c)) {
                                c0016b.d("head");
                                return c0016b.c(o);
                            }
                            c0016b.n(this);
                            return false;
                        }
                        c0016b.U();
                        a = A.h;
                        c0016b.j0(a);
                    } else {
                        if (iA != 3) {
                            c0016b.d("head");
                            return c0016b.c(o);
                        }
                        c0016b.F((I) o);
                    }
                    return true;
                }
            }
