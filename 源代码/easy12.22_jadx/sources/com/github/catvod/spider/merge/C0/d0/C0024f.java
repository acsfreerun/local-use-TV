            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.f, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0024f extends A {
                C0024f() {
                    super("InTableBody", 12, null);
                }

                private boolean e(O o, C0016b c0016b) {
                    if (!c0016b.B("tbody") && !c0016b.B("thead") && !c0016b.x("tfoot", null)) {
                        c0016b.n(this);
                        return false;
                    }
                    c0016b.k();
                    c0016b.d(c0016b.a().d0());
                    return c0016b.c(o);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    A a = A.k;
                    int iA = com.github.catvod.spider.merge.C0.l.a.a(o.a);
                    if (iA == 1) {
                        M m = (M) o;
                        String str = m.c;
                        if (str.equals("template")) {
                            c0016b.D(m);
                        } else {
                            if (!str.equals("tr")) {
                                if (!com.github.catvod.spider.merge.C0.b0.b.b(str, C0063z.x)) {
                                    return com.github.catvod.spider.merge.C0.b0.b.b(str, C0063z.D) ? e(o, c0016b) : c0016b.X(o, a);
                                }
                                c0016b.n(this);
                                c0016b.f("tr");
                                return c0016b.c(m);
                            }
                            c0016b.k();
                            c0016b.D(m);
                            c0016b.j0(A.p);
                        }
                    } else {
                        if (iA != 2) {
                            return c0016b.X(o, a);
                        }
                        String str2 = ((L) o).c;
                        if (!com.github.catvod.spider.merge.C0.b0.b.b(str2, C0063z.J)) {
                            if (str2.equals("table")) {
                                return e(o, c0016b);
                            }
                            if (!com.github.catvod.spider.merge.C0.b0.b.b(str2, C0063z.E)) {
                                return c0016b.X(o, a);
                            }
                            c0016b.n(this);
                            return false;
                        }
                        if (!c0016b.B(str2)) {
                            c0016b.n(this);
                            return false;
                        }
                        c0016b.k();
                        c0016b.U();
                        c0016b.j0(a);
                    }
                    return true;
                }
            }
