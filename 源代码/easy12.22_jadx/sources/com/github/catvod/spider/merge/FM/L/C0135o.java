            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.o, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0135o extends B {
                C0135o() {
                    super("AfterFrameset", 20, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    B b;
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
                        b = B.g;
                    } else {
                        if (q.f() && ((M) q).e.equals("html")) {
                            c0109b.u0(B.w);
                            return true;
                        }
                        if (!q.g() || !((N) q).e.equals("noframes")) {
                            if (q.e()) {
                                return true;
                            }
                            c0109b.t(this);
                            return false;
                        }
                        b = B.d;
                    }
                    return c0109b.f0(q, b);
                }
            }
