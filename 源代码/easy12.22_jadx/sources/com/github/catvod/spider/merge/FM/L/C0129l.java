            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.l, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0129l extends B {
                C0129l() {
                    super("AfterBody", 18, null);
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
                        return c0109b.f0(q, B.g);
                    }
                    if (q.f() && ((M) q).e.equals("html")) {
                        c0109b.getClass();
                        if (c0109b.Y("html")) {
                            c0109b.c0("html");
                        }
                        c0109b.u0(B.v);
                        return true;
                    }
                    if (q.e()) {
                        return true;
                    }
                    c0109b.t(this);
                    c0109b.n0();
                    return c0109b.g(q);
                }
            }
