            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.y, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0061y extends A {
                C0061y() {
                    super("InTable", 8, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    A a;
                    if (o.a()) {
                        c0016b.R();
                        c0016b.P();
                        c0016b.j0(A.l);
                        return c0016b.c(o);
                    }
                    if (o.b()) {
                        c0016b.F((I) o);
                        return true;
                    }
                    if (o.c()) {
                        c0016b.n(this);
                        return false;
                    }
                    if (!o.f()) {
                        if (!o.e()) {
                            if (!o.d()) {
                                return e(o, c0016b);
                            }
                            if (c0016b.a().d0().equals("html")) {
                                c0016b.n(this);
                            }
                            return true;
                        }
                        String str = ((L) o).c;
                        if (!str.equals("table")) {
                            if (!com.github.catvod.spider.merge.C0.b0.b.b(str, C0063z.B)) {
                                return e(o, c0016b);
                            }
                            c0016b.n(this);
                            return false;
                        }
                        if (!c0016b.B(str)) {
                            c0016b.n(this);
                            return false;
                        }
                        c0016b.V("table");
                        c0016b.e0();
                        return true;
                    }
                    M m = (M) o;
                    String str2 = m.c;
                    if (str2.equals("caption")) {
                        c0016b.l();
                        c0016b.J();
                        c0016b.D(m);
                        a = A.m;
                    } else {
                        if (!str2.equals("colgroup")) {
                            if (str2.equals("col")) {
                                c0016b.f("colgroup");
                                return c0016b.c(o);
                            }
                            if (com.github.catvod.spider.merge.C0.b0.b.b(str2, C0063z.u)) {
                                c0016b.l();
                                c0016b.D(m);
                                a = A.o;
                            } else {
                                if (com.github.catvod.spider.merge.C0.b0.b.b(str2, C0063z.v)) {
                                    c0016b.f("tbody");
                                    return c0016b.c(o);
                                }
                                if (str2.equals("table")) {
                                    c0016b.n(this);
                                    if (c0016b.d("table")) {
                                        return c0016b.c(o);
                                    }
                                } else {
                                    if (com.github.catvod.spider.merge.C0.b0.b.b(str2, C0063z.w)) {
                                        return c0016b.X(o, A.f);
                                    }
                                    if (str2.equals("input")) {
                                        if (!m.r() || !m.j.j("type").equalsIgnoreCase("hidden")) {
                                            return e(o, c0016b);
                                        }
                                        c0016b.G(m);
                                    } else {
                                        if (!str2.equals("form")) {
                                            return e(o, c0016b);
                                        }
                                        c0016b.n(this);
                                        if (c0016b.s() != null) {
                                            return false;
                                        }
                                        c0016b.H(m, false);
                                    }
                                }
                            }
                            return true;
                        }
                        c0016b.l();
                        c0016b.D(m);
                        a = A.n;
                    }
                    c0016b.j0(a);
                    return true;
                }

                final boolean e(O o, C0016b c0016b) {
                    C0057w c0057w = A.i;
                    c0016b.n(this);
                    if (!com.github.catvod.spider.merge.C0.b0.b.b(c0016b.a().d0(), C0063z.C)) {
                        return c0016b.X(o, c0057w);
                    }
                    c0016b.g0(true);
                    boolean zX = c0016b.X(o, c0057w);
                    c0016b.g0(false);
                    return zX;
                }
            }
