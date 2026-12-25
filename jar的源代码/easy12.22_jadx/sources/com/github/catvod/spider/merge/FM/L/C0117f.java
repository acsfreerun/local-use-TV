            package com.github.catvod.spider.merge.FM.L;

            import com.github.catvod.spider.merge.FM.p023x.C0211g;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.f, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0117f extends B {
                C0117f() {
                    super("InTableBody", 12, null);
                }

                private boolean e(Q q, C0109b c0109b) {
                    if (!c0109b.I("tbody") && !c0109b.I("thead") && !c0109b.E("tfoot", null)) {
                        c0109b.t(this);
                        return false;
                    }
                    c0109b.p();
                    c0109b.h(c0109b.a().i0());
                    return c0109b.g(q);
                }

                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    B b = B.i;
                    int iA = C0211g.a(q.a);
                    if (iA == 1) {
                        N n = (N) q;
                        String str = n.e;
                        if (!str.equals("tr")) {
                            if (!com.github.catvod.spider.merge.FM.J.b.c(str, A.v)) {
                                return com.github.catvod.spider.merge.FM.J.b.c(str, A.B) ? e(q, c0109b) : c0109b.f0(q, b);
                            }
                            c0109b.t(this);
                            c0109b.j("tr");
                            return c0109b.g(n);
                        }
                        c0109b.p();
                        c0109b.J(n);
                        c0109b.u0(B.n);
                    } else {
                        if (iA != 2) {
                            return c0109b.f0(q, b);
                        }
                        String str2 = ((M) q).e;
                        if (!com.github.catvod.spider.merge.FM.J.b.c(str2, A.H)) {
                            if (str2.equals("table")) {
                                return e(q, c0109b);
                            }
                            if (!com.github.catvod.spider.merge.FM.J.b.c(str2, A.C)) {
                                return c0109b.f0(q, b);
                            }
                            c0109b.t(this);
                            return false;
                        }
                        if (!c0109b.I(str2)) {
                            c0109b.t(this);
                            return false;
                        }
                        c0109b.p();
                        c0109b.b0();
                        c0109b.u0(b);
                    }
                    return true;
                }
            }
