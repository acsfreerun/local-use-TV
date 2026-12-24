            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.d, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0020d extends A {
                C0020d() {
                    super("InCaption", 10, null);
                }

                /* JADX WARN: Code duplicated, block: B:15:0x0043  */
                /* JADX WARN: Code duplicated, block: B:25:0x0074  */
                /* JADX WARN: Code duplicated, block: B:28:0x007f  */
                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    if (o.e()) {
                        L l = (L) o;
                        if (l.c.equals("caption")) {
                            if (!c0016b.B(l.c)) {
                                c0016b.n(this);
                                return false;
                            }
                            if (!c0016b.a().d0().equals("caption")) {
                                c0016b.n(this);
                            }
                            c0016b.V("caption");
                            c0016b.i();
                            c0016b.j0(A.k);
                        } else {
                            if ((o.f() || !com.github.catvod.spider.merge.C0.b0.b.b(((M) o).c, C0063z.A)) && !(o.e() && ((L) o).c.equals("table"))) {
                                if (o.e() || !com.github.catvod.spider.merge.C0.b0.b.b(((L) o).c, C0063z.L)) {
                                    return c0016b.X(o, A.i);
                                }
                                c0016b.n(this);
                                return false;
                            }
                            c0016b.n(this);
                            if (c0016b.d("caption")) {
                                return c0016b.c(o);
                            }
                        }
                    } else {
                        if (o.f()) {
                            if (o.e()) {
                            }
                            return c0016b.X(o, A.i);
                        }
                        if (o.e()) {
                        }
                        return c0016b.X(o, A.i);
                        c0016b.n(this);
                        if (c0016b.d("caption")) {
                            return c0016b.c(o);
                        }
                    }
                    return true;
                }
            }
