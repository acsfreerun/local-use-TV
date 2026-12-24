            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.l, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0036l extends A {
                C0036l() {
                    super("InFrameset", 18, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    A a;
                    if (A.a(o)) {
                        c0016b.E((H) o);
                    } else if (o.b()) {
                        c0016b.F((I) o);
                    } else {
                        if (o.c()) {
                            c0016b.n(this);
                            return false;
                        }
                        if (o.f()) {
                            M m = (M) o;
                            String str = m.c;
                            str.getClass();
                            switch (str) {
                                case "frameset":
                                    c0016b.D(m);
                                    break;
                                case "html":
                                    a = A.i;
                                    break;
                                case "frame":
                                    c0016b.G(m);
                                    break;
                                case "noframes":
                                    a = A.f;
                                    break;
                                default:
                                    c0016b.n(this);
                                    return false;
                            }
                            return c0016b.X(m, a);
                        }
                        if (o.e() && ((L) o).c.equals("frameset")) {
                            if (c0016b.a().d0().equals("html")) {
                                c0016b.n(this);
                                return false;
                            }
                            c0016b.U();
                            if (!c0016b.a().d0().equals("frameset")) {
                                c0016b.j0(A.v);
                            }
                        } else {
                            if (!o.d()) {
                                c0016b.n(this);
                                return false;
                            }
                            if (!c0016b.a().d0().equals("html")) {
                                c0016b.n(this);
                            }
                        }
                    }
                    return true;
                }
            }
