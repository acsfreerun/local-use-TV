            package com.github.catvod.spider.merge.FM.L;

            import com.github.catvod.spider.merge.FM.p023x.C0211g;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.u, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0146u extends B {
                C0146u() {
                    super("InHead", 3, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    B b;
                    C0154y c0154y = B.h;
                    if (B.a(q)) {
                        c0109b.K((I) q);
                        return true;
                    }
                    int iA = C0211g.a(q.a);
                    if (iA == 0) {
                        c0109b.t(this);
                        return false;
                    }
                    if (iA == 1) {
                        N n = (N) q;
                        String str = n.e;
                        if (str.equals("html")) {
                            return B.g.d(q, c0109b);
                        }
                        if (com.github.catvod.spider.merge.FM.J.b.c(str, A.a)) {
                            com.github.catvod.spider.merge.FM.K.m mVarM = c0109b.M(n);
                            if (str.equals("base") && mVarM.n("href")) {
                                c0109b.V(mVarM);
                            }
                        } else if (str.equals("meta")) {
                            c0109b.M(n);
                        } else if (str.equals("title")) {
                            c0109b.c.v(j1.c);
                            c0109b.U();
                            c0109b.u0(c0154y);
                            c0109b.J(n);
                        } else if (com.github.catvod.spider.merge.FM.J.b.c(str, A.b)) {
                            B.b(n, c0109b);
                        } else if (str.equals("noscript")) {
                            c0109b.J(n);
                            b = B.e;
                            c0109b.u0(b);
                        } else if (str.equals("script")) {
                            c0109b.c.v(j1.f);
                            c0109b.U();
                            c0109b.u0(c0154y);
                            c0109b.J(n);
                        } else {
                            if (str.equals("head")) {
                                c0109b.t(this);
                                return false;
                            }
                            if (!str.equals("template")) {
                                c0109b.h("head");
                                return c0109b.g(q);
                            }
                            c0109b.J(n);
                            c0109b.P();
                            c0109b.u(false);
                            C0127k c0127k = B.r;
                            c0109b.u0(c0127k);
                            c0109b.h0(c0127k);
                        }
                    } else if (iA == 2) {
                        String str2 = ((M) q).e;
                        if (str2.equals("head")) {
                            c0109b.b0();
                            b = B.f;
                            c0109b.u0(b);
                        } else {
                            if (com.github.catvod.spider.merge.FM.J.b.c(str2, A.c)) {
                                c0109b.h("head");
                                return c0109b.g(q);
                            }
                            if (!str2.equals("template")) {
                                c0109b.t(this);
                                return false;
                            }
                            if (c0109b.Y(str2)) {
                                c0109b.x(true);
                                if (!str2.equals(c0109b.a().i0())) {
                                    c0109b.t(this);
                                }
                                c0109b.c0(str2);
                                c0109b.n();
                                c0109b.d0();
                                c0109b.o0();
                            } else {
                                c0109b.t(this);
                            }
                        }
                    } else {
                        if (iA != 3) {
                            c0109b.h("head");
                            return c0109b.g(q);
                        }
                        c0109b.L((J) q);
                    }
                    return true;
                }
            }
