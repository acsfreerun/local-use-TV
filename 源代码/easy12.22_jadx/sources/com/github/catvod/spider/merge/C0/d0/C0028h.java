            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.h, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0028h extends A {
                C0028h() {
                    super("InCell", 14, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    C0026g c0026g = A.p;
                    C0057w c0057w = A.i;
                    if (!o.e()) {
                        if (!o.f() || !com.github.catvod.spider.merge.C0.b0.b.b(((M) o).c, C0063z.A)) {
                            return c0016b.X(o, c0057w);
                        }
                        if (c0016b.B("td") || c0016b.B("th")) {
                            c0016b.d(c0016b.B("td") ? "td" : "th");
                            return c0016b.c(o);
                        }
                        c0016b.n(this);
                        return false;
                    }
                    String str = ((L) o).c;
                    if (com.github.catvod.spider.merge.C0.b0.b.b(str, C0063z.x)) {
                        if (!c0016b.B(str)) {
                            c0016b.n(this);
                            c0016b.j0(c0026g);
                            return false;
                        }
                        if (!c0016b.a().d0().equals(str)) {
                            c0016b.n(this);
                        }
                        c0016b.V(str);
                        c0016b.i();
                        c0016b.j0(c0026g);
                        return true;
                    }
                    if (com.github.catvod.spider.merge.C0.b0.b.b(str, C0063z.y)) {
                        c0016b.n(this);
                        return false;
                    }
                    if (!com.github.catvod.spider.merge.C0.b0.b.b(str, C0063z.z)) {
                        return c0016b.X(o, c0057w);
                    }
                    if (c0016b.B(str)) {
                        c0016b.d(c0016b.B("td") ? "td" : "th");
                        return c0016b.c(o);
                    }
                    c0016b.n(this);
                    return false;
                }
            }
