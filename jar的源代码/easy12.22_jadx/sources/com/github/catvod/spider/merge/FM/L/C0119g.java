            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.g, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0119g extends B {
                C0119g() {
                    super("InRow", 13, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    C0117f c0117f = B.m;
                    C0156z c0156z = B.i;
                    if (q.g()) {
                        N n = (N) q;
                        String str = n.e;
                        if (com.github.catvod.spider.merge.FM.J.b.c(str, A.v)) {
                            c0109b.r();
                            c0109b.J(n);
                            c0109b.u0(B.o);
                            c0109b.P();
                            return true;
                        }
                        if (!com.github.catvod.spider.merge.FM.J.b.c(str, A.D)) {
                            return c0109b.f0(q, c0156z);
                        }
                        if (c0109b.h("tr")) {
                            return c0109b.g(q);
                        }
                        return false;
                    }
                    if (!q.f()) {
                        return c0109b.f0(q, c0156z);
                    }
                    String str2 = ((M) q).e;
                    if (str2.equals("tr")) {
                        if (!c0109b.I(str2)) {
                            c0109b.t(this);
                            return false;
                        }
                    } else {
                        if (str2.equals("table")) {
                            if (c0109b.h("tr")) {
                                return c0109b.g(q);
                            }
                            return false;
                        }
                        if (!com.github.catvod.spider.merge.FM.J.b.c(str2, A.s)) {
                            if (!com.github.catvod.spider.merge.FM.J.b.c(str2, A.E)) {
                                return c0109b.f0(q, c0156z);
                            }
                            c0109b.t(this);
                            return false;
                        }
                        if (!c0109b.I(str2) || !c0109b.I("tr")) {
                            c0109b.t(this);
                            return false;
                        }
                    }
                    c0109b.r();
                    c0109b.b0();
                    c0109b.u0(c0117f);
                    return true;
                }
            }
