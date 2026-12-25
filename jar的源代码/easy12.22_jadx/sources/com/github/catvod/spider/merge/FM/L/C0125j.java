            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.j, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0125j extends B {
                C0125j() {
                    super("InSelectInTable", 16, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    if (q.g() && com.github.catvod.spider.merge.FM.J.b.c(((N) q).e, A.G)) {
                        c0109b.t(this);
                        c0109b.c0("select");
                        c0109b.o0();
                        return c0109b.g(q);
                    }
                    if (q.f()) {
                        M m = (M) q;
                        if (com.github.catvod.spider.merge.FM.J.b.c(m.e, A.G)) {
                            c0109b.t(this);
                            if (!c0109b.I(m.e)) {
                                return false;
                            }
                            c0109b.c0("select");
                            c0109b.o0();
                            return c0109b.g(q);
                        }
                    }
                    return c0109b.f0(q, B.p);
                }
            }
