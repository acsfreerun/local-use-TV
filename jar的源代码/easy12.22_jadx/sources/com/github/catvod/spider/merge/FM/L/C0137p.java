            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.p, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0137p extends B {
                C0137p() {
                    super("AfterAfterBody", 21, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    if (q.c()) {
                        c0109b.L((J) q);
                        return true;
                    }
                    if (q.d() || (q.g() && ((N) q).e.equals("html"))) {
                        return c0109b.f0(q, B.g);
                    }
                    if (B.a(q)) {
                        c0109b.K((I) q);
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
