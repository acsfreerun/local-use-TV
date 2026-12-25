            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.e, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0022e extends A {
                C0022e() {
                    super("InColumnGroup", 11, null);
                }

                private boolean e(O o, i1 i1Var) {
                    if (i1Var.d("colgroup")) {
                        return i1Var.c(o);
                    }
                    return true;
                }

                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    if (A.a(o)) {
                        c0016b.E((H) o);
                        return true;
                    }
                    int iA = com.github.catvod.spider.merge.C0.l.a.a(o.a);
                    if (iA == 0) {
                        c0016b.n(this);
                    } else if (iA == 1) {
                        M m = (M) o;
                        String str = m.c;
                        str.getClass();
                        if (!str.equals("col")) {
                            return !str.equals("html") ? e(o, c0016b) : c0016b.X(o, A.i);
                        }
                        c0016b.G(m);
                    } else if (iA != 2) {
                        if (iA != 3) {
                            if (iA == 5 && c0016b.a().d0().equals("html")) {
                                return true;
                            }
                            return e(o, c0016b);
                        }
                        c0016b.F((I) o);
                    } else {
                        if (!((L) o).c.equals("colgroup")) {
                            return e(o, c0016b);
                        }
                        if (c0016b.a().d0().equals("html")) {
                            c0016b.n(this);
                            return false;
                        }
                        c0016b.U();
                        c0016b.j0(A.k);
                    }
                    return true;
                }
            }
