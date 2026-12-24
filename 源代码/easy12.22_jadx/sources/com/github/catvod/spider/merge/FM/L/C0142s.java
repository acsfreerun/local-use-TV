            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.s, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0142s extends B {
                C0142s() {
                    super("BeforeHtml", 1, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    C0144t c0144t = B.c;
                    if (q.d()) {
                        c0109b.t(this);
                        return false;
                    }
                    if (q.c()) {
                        c0109b.L((J) q);
                        return true;
                    }
                    if (B.a(q)) {
                        c0109b.K((I) q);
                        return true;
                    }
                    if (q.g()) {
                        N n = (N) q;
                        if (n.e.equals("html")) {
                            c0109b.J(n);
                            c0109b.u0(c0144t);
                            return true;
                        }
                    }
                    if (!(q.f() && com.github.catvod.spider.merge.FM.J.b.c(((M) q).e, A.e)) && q.f()) {
                        c0109b.t(this);
                        return false;
                    }
                    c0109b.R();
                    c0109b.u0(c0144t);
                    return c0109b.g(q);
                }
            }
