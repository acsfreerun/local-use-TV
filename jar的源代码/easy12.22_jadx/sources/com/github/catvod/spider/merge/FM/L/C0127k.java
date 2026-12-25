            package com.github.catvod.spider.merge.FM.L;

            import com.github.catvod.spider.merge.FM.p023x.C0211g;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.k, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0127k extends B {
                C0127k() {
                    super("InTemplate", 17, null);
                }

                /* JADX WARN: Code duplicated, block: B:53:0x00e5  */
                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    C0146u c0146u = B.d;
                    C0152x c0152x = B.g;
                    int iA = C0211g.a(q.a);
                    if (iA == 0) {
                        c0109b.f0(q, c0152x);
                    } else {
                        if (iA == 1) {
                            String str = ((N) q).e;
                            if (!com.github.catvod.spider.merge.FM.J.b.c(str, A.K)) {
                                if (com.github.catvod.spider.merge.FM.J.b.c(str, A.L)) {
                                    c0109b.d0();
                                    C0156z c0156z = B.i;
                                    c0109b.h0(c0156z);
                                    c0109b.u0(c0156z);
                                    return c0109b.g(q);
                                }
                                if (str.equals("col")) {
                                    c0109b.d0();
                                    C0115e c0115e = B.l;
                                    c0109b.h0(c0115e);
                                    c0109b.u0(c0115e);
                                    return c0109b.g(q);
                                }
                                if (str.equals("tr")) {
                                    c0109b.d0();
                                    C0117f c0117f = B.m;
                                    c0109b.h0(c0117f);
                                    c0109b.u0(c0117f);
                                    return c0109b.g(q);
                                }
                                if (!str.equals("td") && !str.equals("th")) {
                                    c0109b.d0();
                                    c0109b.h0(c0152x);
                                    c0109b.u0(c0152x);
                                    return c0109b.g(q);
                                }
                                c0109b.d0();
                                C0119g c0119g = B.n;
                                c0109b.h0(c0119g);
                                c0109b.u0(c0119g);
                                return c0109b.g(q);
                            }
                        } else if (iA != 2) {
                            if (iA != 3 && iA != 4) {
                                if (iA != 5 || !c0109b.Y("template")) {
                                    return true;
                                }
                                c0109b.t(this);
                                c0109b.c0("template");
                                c0109b.n();
                                c0109b.d0();
                                c0109b.o0();
                                if (c0109b.s0() == B.r || c0109b.t0() >= 12) {
                                    return true;
                                }
                                return c0109b.g(q);
                            }
                            c0109b.f0(q, c0152x);
                        } else if (!((M) q).e.equals("template")) {
                            c0109b.t(this);
                            return false;
                        }
                        c0109b.f0(q, c0146u);
                    }
                    return true;
                }
            }
