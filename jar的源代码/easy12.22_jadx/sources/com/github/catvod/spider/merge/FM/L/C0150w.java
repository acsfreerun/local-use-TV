            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.w, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0150w extends B {
                C0150w() {
                    super("AfterHead", 5, null);
                }

                private boolean e(Q q, C0109b c0109b) {
                    c0109b.j("body");
                    c0109b.u(true);
                    return c0109b.g(q);
                }

                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    C0146u c0146u = B.d;
                    C0152x c0152x = B.g;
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
                        return true;
                    }
                    if (q.g()) {
                        N n = (N) q;
                        String str = n.e;
                        if (str.equals("html")) {
                            return c0109b.f0(q, c0152x);
                        }
                        if (str.equals("body")) {
                            c0109b.J(n);
                            c0109b.u(false);
                            c0109b.u0(c0152x);
                            return true;
                        }
                        if (str.equals("frameset")) {
                            c0109b.J(n);
                            c0109b.u0(B.t);
                            return true;
                        }
                        if (com.github.catvod.spider.merge.FM.J.b.c(str, A.g)) {
                            c0109b.t(this);
                            com.github.catvod.spider.merge.FM.K.m mVarB = c0109b.B();
                            c0109b.e.add(mVarB);
                            c0109b.f0(q, c0146u);
                            c0109b.l0(mVarB);
                            return true;
                        }
                        if (str.equals("head")) {
                            c0109b.t(this);
                            return false;
                        }
                    } else if (q.f()) {
                        String str2 = ((M) q).e;
                        if (!com.github.catvod.spider.merge.FM.J.b.c(str2, A.d)) {
                            if (str2.equals("template")) {
                                c0109b.f0(q, c0146u);
                                return true;
                            }
                            c0109b.t(this);
                            return false;
                        }
                    }
                    e(q, c0109b);
                    return true;
                }
            }
