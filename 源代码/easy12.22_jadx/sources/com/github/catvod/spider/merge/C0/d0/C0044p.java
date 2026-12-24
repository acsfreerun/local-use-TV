            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.p, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0044p extends A {
                C0044p() {
                    super("AfterAfterFrameset", 21, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    if (o.b()) {
                        c0016b.F((I) o);
                    } else {
                        if (o.c() || A.a(o) || (o.f() && ((M) o).c.equals("html"))) {
                            return c0016b.X(o, A.i);
                        }
                        if (!o.d()) {
                            if (o.f() && ((M) o).c.equals("noframes")) {
                                return c0016b.X(o, A.f);
                            }
                            c0016b.n(this);
                            return false;
                        }
                    }
                    return true;
                }
            }
