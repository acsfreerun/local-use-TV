            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.k, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0034k extends A {
                C0034k() {
                    super("AfterBody", 17, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    C0057w c0057w = A.i;
                    if (A.a(o)) {
                        c0016b.E((H) o);
                    } else if (o.b()) {
                        c0016b.F((I) o);
                    } else {
                        if (o.c()) {
                            c0016b.n(this);
                            return false;
                        }
                        if (o.f() && ((M) o).c.equals("html")) {
                            return c0016b.X(o, c0057w);
                        }
                        if (o.e() && ((L) o).c.equals("html")) {
                            c0016b.getClass();
                            c0016b.j0(A.w);
                        } else if (!o.d()) {
                            c0016b.n(this);
                            c0016b.j0(c0057w);
                            return c0016b.c(o);
                        }
                    }
                    return true;
                }
            }
