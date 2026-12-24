            package com.github.catvod.spider.merge.C0.d0;

            import java.util.ArrayList;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.c, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0018c extends A {
                C0018c() {
                    super("InTableText", 9, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    A a = A.i;
                    if (o.a == 5) {
                        H h = (H) o;
                        if (h.j().equals(A.z)) {
                            c0016b.n(this);
                            return false;
                        }
                        ((ArrayList) c0016b.v()).add(h.j());
                        return true;
                    }
                    if (((ArrayList) c0016b.v()).size() > 0) {
                        for (String str : (ArrayList) c0016b.v()) {
                            if (com.github.catvod.spider.merge.C0.b0.b.c(str)) {
                                H h2 = new H();
                                h2.i(str);
                                c0016b.E(h2);
                            } else {
                                c0016b.n(this);
                                if (com.github.catvod.spider.merge.C0.b0.b.b(c0016b.a().d0(), C0063z.C)) {
                                    c0016b.g0(true);
                                    H h3 = new H();
                                    h3.i(str);
                                    c0016b.X(h3, a);
                                    c0016b.g0(false);
                                } else {
                                    H h4 = new H();
                                    h4.i(str);
                                    c0016b.X(h4, a);
                                }
                            }
                        }
                        c0016b.R();
                    }
                    c0016b.j0(c0016b.T());
                    return c0016b.c(o);
                }
            }
