            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.n, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0133n extends B {
                C0133n() {
                    super("InFrameset", 19, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    B b;
                    if (B.a(q)) {
                        c0109b.K((I) q);
                    } else if (q.c()) {
                        c0109b.L((J) q);
                    } else {
                        if (q.d()) {
                            c0109b.t(this);
                            return false;
                        }
                        if (q.g()) {
                            N n = (N) q;
                            String str = n.e;
                            str.getClass();
                            switch (str) {
                                case "frameset":
                                    c0109b.J(n);
                                    break;
                                case "html":
                                    b = B.g;
                                    return c0109b.f0(n, b);
                                case "frame":
                                    c0109b.M(n);
                                    break;
                                case "noframes":
                                    b = B.d;
                                    return c0109b.f0(n, b);
                                default:
                                    c0109b.t(this);
                                    return false;
                            }
                        } else if (q.f() && ((M) q).e.equals("frameset")) {
                            if (c0109b.b("html")) {
                                c0109b.t(this);
                                return false;
                            }
                            c0109b.b0();
                            if (!c0109b.b("frameset")) {
                                c0109b.u0(B.u);
                            }
                        } else {
                            if (!q.e()) {
                                c0109b.t(this);
                                return false;
                            }
                            if (!c0109b.b("html")) {
                                c0109b.t(this);
                            }
                        }
                    }
                    return true;
                }
            }
