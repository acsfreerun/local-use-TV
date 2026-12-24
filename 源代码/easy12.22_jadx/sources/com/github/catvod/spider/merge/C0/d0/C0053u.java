            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.u, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0053u extends A {
                C0053u() {
                    super("InHeadNoscript", 4, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    H h;
                    C0051t c0051t = A.f;
                    if (o.c()) {
                        c0016b.n(this);
                    } else {
                        if (o.f() && ((M) o).c.equals("html")) {
                            return c0016b.X(o, A.i);
                        }
                        if (!o.e() || !((L) o).c.equals("noscript")) {
                            if (A.a(o) || o.b() || (o.f() && com.github.catvod.spider.merge.C0.b0.b.b(((M) o).c, C0063z.f))) {
                                return c0016b.X(o, c0051t);
                            }
                            if (o.e() && ((L) o).c.equals("br")) {
                                c0016b.n(this);
                                h = new H();
                            } else {
                                if ((o.f() && com.github.catvod.spider.merge.C0.b0.b.b(((M) o).c, C0063z.K)) || o.e()) {
                                    c0016b.n(this);
                                    return false;
                                }
                                c0016b.n(this);
                                h = new H();
                            }
                            h.i(o.toString());
                            c0016b.E(h);
                            return true;
                        }
                        c0016b.U();
                        c0016b.j0(c0051t);
                    }
                    return true;
                }
            }
