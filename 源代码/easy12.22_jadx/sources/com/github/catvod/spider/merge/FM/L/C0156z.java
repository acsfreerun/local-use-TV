            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.z, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0156z extends B {
                C0156z() {
                    super("InTable", 8, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    B b;
                    C0146u c0146u = B.d;
                    if (!q.b() || !com.github.catvod.spider.merge.FM.J.b.c(c0109b.a().i0(), A.A)) {
                        if (q.c()) {
                            c0109b.L((J) q);
                            return true;
                        }
                        if (q.d()) {
                            c0109b.t(this);
                            return false;
                        }
                        if (!q.g()) {
                            if (!q.f()) {
                                if (!q.e()) {
                                    e(q, c0109b);
                                    return true;
                                }
                                if (c0109b.b("html")) {
                                    c0109b.t(this);
                                }
                                return true;
                            }
                            String str = ((M) q).e;
                            if (str.equals("table")) {
                                if (!c0109b.I(str)) {
                                    c0109b.t(this);
                                    return false;
                                }
                                c0109b.c0("table");
                                c0109b.o0();
                            } else {
                                if (com.github.catvod.spider.merge.FM.J.b.c(str, A.z)) {
                                    c0109b.t(this);
                                    return false;
                                }
                                if (!str.equals("template")) {
                                    e(q, c0109b);
                                    return true;
                                }
                                c0109b.f0(q, c0146u);
                            }
                            return true;
                        }
                        N n = (N) q;
                        String str2 = n.e;
                        if (str2.equals("caption")) {
                            c0109b.q();
                            c0109b.P();
                            c0109b.J(n);
                            b = B.k;
                        } else if (str2.equals("colgroup")) {
                            c0109b.q();
                            c0109b.J(n);
                            b = B.l;
                        } else {
                            if (!str2.equals("col")) {
                                if (com.github.catvod.spider.merge.FM.J.b.c(str2, A.s)) {
                                    c0109b.q();
                                    c0109b.J(n);
                                    b = B.m;
                                } else if (com.github.catvod.spider.merge.FM.J.b.c(str2, A.t)) {
                                    c0109b.q();
                                    c0109b.j("tbody");
                                } else {
                                    if (str2.equals("table")) {
                                        c0109b.t(this);
                                        if (!c0109b.I(str2)) {
                                            return false;
                                        }
                                        c0109b.c0(str2);
                                        if (c0109b.o0()) {
                                            return c0109b.g(q);
                                        }
                                        c0109b.J(n);
                                        return true;
                                    }
                                    if (com.github.catvod.spider.merge.FM.J.b.c(str2, A.u)) {
                                        return c0109b.f0(q, c0146u);
                                    }
                                    if (str2.equals("input")) {
                                        if (!n.u() || !n.n.l("type").equalsIgnoreCase("hidden")) {
                                            e(q, c0109b);
                                            return true;
                                        }
                                        c0109b.M(n);
                                    } else {
                                        if (!str2.equals("form")) {
                                            e(q, c0109b);
                                            return true;
                                        }
                                        c0109b.t(this);
                                        if (c0109b.z() != null || c0109b.Y("template")) {
                                            return false;
                                        }
                                        c0109b.N(n, false, false);
                                    }
                                }
                                return true;
                            }
                            c0109b.q();
                            c0109b.j("colgroup");
                        }
                        c0109b.u0(b);
                        return true;
                    }
                    c0109b.W();
                    c0109b.U();
                    c0109b.u0(B.j);
                    return c0109b.g(q);
                }

                final void e(Q q, C0109b c0109b) {
                    c0109b.t(this);
                    c0109b.q0(true);
                    c0109b.f0(q, B.g);
                    c0109b.q0(false);
                }
            }
