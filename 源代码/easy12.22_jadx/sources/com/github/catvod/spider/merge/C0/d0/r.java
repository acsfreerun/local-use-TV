            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum r extends A {
                r() {
                    super("BeforeHtml", 1, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    C0049s c0049s = A.e;
                    if (o.c()) {
                        c0016b.n(this);
                        return false;
                    }
                    if (o.b()) {
                        c0016b.F((I) o);
                    } else {
                        if (!A.a(o)) {
                            if (o.f()) {
                                M m = (M) o;
                                if (m.c.equals("html")) {
                                    c0016b.D(m);
                                    c0016b.j0(c0049s);
                                }
                            }
                            if (!(o.e() && com.github.catvod.spider.merge.C0.b0.b.b(((L) o).c, C0063z.e)) && o.e()) {
                                c0016b.n(this);
                                return false;
                            }
                            c0016b.L("html");
                            c0016b.j0(c0049s);
                            return c0016b.c(o);
                        }
                        c0016b.E((H) o);
                    }
                    return true;
                }
            }
