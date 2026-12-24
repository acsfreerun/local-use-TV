            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.j, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0032j extends A {
                C0032j() {
                    super("InSelectInTable", 16, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    if (o.f() && com.github.catvod.spider.merge.C0.b0.b.b(((M) o).c, C0063z.I)) {
                        c0016b.n(this);
                        c0016b.d("select");
                        return c0016b.c(o);
                    }
                    if (o.e()) {
                        L l = (L) o;
                        if (com.github.catvod.spider.merge.C0.b0.b.b(l.c, C0063z.I)) {
                            c0016b.n(this);
                            if (!c0016b.B(l.c)) {
                                return false;
                            }
                            c0016b.d("select");
                            return c0016b.c(o);
                        }
                    }
                    return c0016b.X(o, A.r);
                }
            }
