            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.q, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0139q extends B {
                C0139q() {
                    super("AfterAfterFrameset", 22, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    if (q.c()) {
                        c0109b.L((J) q);
                        return true;
                    }
                    if (q.d() || B.a(q) || (q.g() && ((N) q).e.equals("html"))) {
                        return c0109b.f0(q, B.g);
                    }
                    if (q.e()) {
                        return true;
                    }
                    if (q.g() && ((N) q).e.equals("noframes")) {
                        return c0109b.f0(q, B.d);
                    }
                    c0109b.t(this);
                    return false;
                }
            }
