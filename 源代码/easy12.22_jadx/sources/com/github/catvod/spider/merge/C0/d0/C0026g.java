            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.g, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0026g extends A {
                C0026g() {
                    super("InRow", 13, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    C0024f c0024f = A.o;
                    C0061y c0061y = A.k;
                    if (o.f()) {
                        M m = (M) o;
                        String str = m.c;
                        if (str.equals("template")) {
                            c0016b.D(m);
                        } else {
                            if (!com.github.catvod.spider.merge.C0.b0.b.b(str, C0063z.x)) {
                                if (com.github.catvod.spider.merge.C0.b0.b.b(str, C0063z.F)) {
                                    return c0016b.d("tr") ? c0016b.c(o) : false;
                                }
                                return c0016b.X(o, c0061y);
                            }
                            c0016b.m();
                            c0016b.D(m);
                            c0016b.j0(A.q);
                            c0016b.J();
                        }
                    } else {
                        if (!o.e()) {
                            return c0016b.X(o, c0061y);
                        }
                        String str2 = ((L) o).c;
                        if (str2.equals("tr")) {
                            if (!c0016b.B(str2)) {
                                c0016b.n(this);
                                return false;
                            }
                        } else {
                            if (str2.equals("table")) {
                                if (c0016b.d("tr")) {
                                    return c0016b.c(o);
                                }
                                return false;
                            }
                            if (!com.github.catvod.spider.merge.C0.b0.b.b(str2, C0063z.u)) {
                                if (!com.github.catvod.spider.merge.C0.b0.b.b(str2, C0063z.G)) {
                                    return c0016b.X(o, c0061y);
                                }
                                c0016b.n(this);
                                return false;
                            }
                            if (!c0016b.B(str2) || !c0016b.B("tr")) {
                                c0016b.n(this);
                                return false;
                            }
                        }
                        c0016b.m();
                        c0016b.U();
                        c0016b.j0(c0024f);
                    }
                    return true;
                }
            }
