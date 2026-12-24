            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.v, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0148v extends B {
                C0148v() {
                    super("InHeadNoscript", 4, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    I i;
                    C0146u c0146u = B.d;
                    if (q.d()) {
                        c0109b.t(this);
                    } else {
                        if (q.g() && ((N) q).e.equals("html")) {
                            return c0109b.f0(q, B.g);
                        }
                        if (!q.f() || !((M) q).e.equals("noscript")) {
                            if (B.a(q) || q.c() || (q.g() && com.github.catvod.spider.merge.FM.J.b.c(((N) q).e, A.f))) {
                                return c0109b.f0(q, c0146u);
                            }
                            if (q.f() && ((M) q).e.equals("br")) {
                                c0109b.t(this);
                                i = new I();
                            } else {
                                if ((q.g() && com.github.catvod.spider.merge.FM.J.b.c(((N) q).e, A.I)) || q.f()) {
                                    c0109b.t(this);
                                    return false;
                                }
                                c0109b.t(this);
                                i = new I();
                            }
                            i.k(q.toString());
                            c0109b.K(i);
                            return true;
                        }
                        c0109b.b0();
                        c0109b.u0(c0146u);
                    }
                    return true;
                }
            }
