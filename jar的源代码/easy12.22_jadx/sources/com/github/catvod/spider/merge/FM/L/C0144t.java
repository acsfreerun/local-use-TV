            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.t, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0144t extends B {
                C0144t() {
                    super("BeforeHead", 2, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    if (B.a(q)) {
                        c0109b.K((I) q);
                        return true;
                    }
                    if (q.c()) {
                        c0109b.L((J) q);
                        return true;
                    }
                    if (q.d()) {
                        c0109b.t(this);
                        return false;
                    }
                    if (q.g() && ((N) q).e.equals("html")) {
                        return B.g.d(q, c0109b);
                    }
                    if (q.g()) {
                        N n = (N) q;
                        if (n.e.equals("head")) {
                            c0109b.r0(c0109b.J(n));
                            c0109b.u0(B.d);
                            return true;
                        }
                    }
                    if (q.f() && com.github.catvod.spider.merge.FM.J.b.c(((M) q).e, A.e)) {
                        c0109b.j("head");
                        return c0109b.g(q);
                    }
                    if (q.f()) {
                        c0109b.t(this);
                        return false;
                    }
                    c0109b.j("head");
                    return c0109b.g(q);
                }
            }
