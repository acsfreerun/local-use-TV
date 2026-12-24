            package com.github.catvod.spider.merge.FM.L;

            import java.util.ArrayList;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.c, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0111c extends B {
                C0111c() {
                    super("InTableText", 9, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    B b = B.g;
                    if (q.a == 5) {
                        I i = (I) q;
                        if (i.l().equals(B.y)) {
                            c0109b.t(this);
                            return false;
                        }
                        ((ArrayList) c0109b.C()).add(i.l());
                        return true;
                    }
                    if (((ArrayList) c0109b.C()).size() > 0) {
                        for (String str : (ArrayList) c0109b.C()) {
                            if (com.github.catvod.spider.merge.FM.J.b.d(str)) {
                                I i2 = new I();
                                i2.k(str);
                                c0109b.K(i2);
                            } else {
                                c0109b.t(this);
                                if (com.github.catvod.spider.merge.FM.J.b.c(c0109b.a().i0(), A.A)) {
                                    c0109b.q0(true);
                                    I i3 = new I();
                                    i3.k(str);
                                    c0109b.f0(i3, b);
                                    c0109b.q0(false);
                                } else {
                                    I i4 = new I();
                                    i4.k(str);
                                    c0109b.f0(i4, b);
                                }
                            }
                        }
                        c0109b.W();
                    }
                    c0109b.u0(c0109b.a0());
                    return c0109b.g(q);
                }
            }
