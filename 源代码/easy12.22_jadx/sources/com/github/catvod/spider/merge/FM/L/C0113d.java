            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.d, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0113d extends B {
                C0113d() {
                    super("InCaption", 10, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    if (q.f()) {
                        M m = (M) q;
                        if (m.e.equals("caption")) {
                            if (!c0109b.I(m.e)) {
                                c0109b.t(this);
                                return false;
                            }
                            c0109b.x(false);
                            if (!c0109b.b("caption")) {
                                c0109b.t(this);
                            }
                            c0109b.c0("caption");
                            c0109b.n();
                            c0109b.u0(B.i);
                            return true;
                        }
                    }
                    if ((q.g() && com.github.catvod.spider.merge.FM.J.b.c(((N) q).e, A.y)) || (q.f() && ((M) q).e.equals("table"))) {
                        c0109b.t(this);
                        if (c0109b.h("caption")) {
                            return c0109b.g(q);
                        }
                        return true;
                    }
                    if (!q.f() || !com.github.catvod.spider.merge.FM.J.b.c(((M) q).e, A.J)) {
                        return c0109b.f0(q, B.g);
                    }
                    c0109b.t(this);
                    return false;
                }
            }
