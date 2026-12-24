            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.s, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0049s extends A {
                C0049s() {
                    super("BeforeHead", 2, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    if (A.a(o)) {
                        c0016b.E((H) o);
                    } else {
                        if (!o.b()) {
                            if (o.c()) {
                                c0016b.n(this);
                                return false;
                            }
                            if (o.f() && ((M) o).c.equals("html")) {
                                return A.i.d(o, c0016b);
                            }
                            if (o.f()) {
                                M m = (M) o;
                                if (m.c.equals("head")) {
                                    c0016b.h0(c0016b.D(m));
                                    c0016b.j0(A.f);
                                }
                            }
                            if (o.e() && com.github.catvod.spider.merge.C0.b0.b.b(((L) o).c, C0063z.e)) {
                                c0016b.f("head");
                                return c0016b.c(o);
                            }
                            if (o.e()) {
                                c0016b.n(this);
                                return false;
                            }
                            c0016b.f("head");
                            return c0016b.c(o);
                        }
                        c0016b.F((I) o);
                    }
                    return true;
                }
            }
