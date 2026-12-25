            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.n, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0040n extends A {
                C0040n() {
                    super("AfterFrameset", 19, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    A a;
                    if (A.a(o)) {
                        c0016b.E((H) o);
                    } else {
                        if (!o.b()) {
                            if (o.c()) {
                                c0016b.n(this);
                                return false;
                            }
                            if (o.f() && ((M) o).c.equals("html")) {
                                a = A.i;
                            } else if (o.e() && ((L) o).c.equals("html")) {
                                c0016b.j0(A.x);
                            } else if (o.f() && ((M) o).c.equals("noframes")) {
                                a = A.f;
                            } else if (!o.d()) {
                                c0016b.n(this);
                                return false;
                            }
                            return c0016b.X(o, a);
                        }
                        c0016b.F((I) o);
                    }
                    return true;
                }
            }
