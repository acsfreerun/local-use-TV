            package com.github.catvod.spider.merge.FM.L;

            import com.github.catvod.spider.merge.FM.p023x.C0211g;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.i, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0123i extends B {
                C0123i() {
                    super("InSelect", 15, null);
                }

                /* JADX WARN: Code duplicated, block: B:66:0x00d3  */
                /* JADX WARN: Code duplicated, block: B:67:0x00d7  */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    B b = B.d;
                    int iA = C0211g.a(q.a);
                    if (iA == 0) {
                        c0109b.t(this);
                        return false;
                    }
                    if (iA == 1) {
                        N n = (N) q;
                        String str = n.e;
                        if (str.equals("html")) {
                            return c0109b.f0(n, B.g);
                        }
                        if (!str.equals("option")) {
                            if (!str.equals("optgroup")) {
                                if (str.equals("select")) {
                                    c0109b.t(this);
                                    return c0109b.h("select");
                                }
                                if (com.github.catvod.spider.merge.FM.J.b.c(str, A.F)) {
                                    c0109b.t(this);
                                    if (!c0109b.G("select")) {
                                        return false;
                                    }
                                    c0109b.h("select");
                                    return c0109b.g(n);
                                }
                                if (str.equals("script") || str.equals("template")) {
                                    return c0109b.f0(q, b);
                                }
                                c0109b.t(this);
                                return false;
                            }
                            if (c0109b.b("option")) {
                                c0109b.h("option");
                            }
                            if (c0109b.b("optgroup")) {
                                c0109b.h("optgroup");
                            }
                        } else if (c0109b.b("option")) {
                            c0109b.h("option");
                        }
                        c0109b.J(n);
                    } else if (iA == 2) {
                        String str2 = ((M) q).e;
                        str2.getClass();
                        byte b2 = -1;
                        switch (str2.hashCode()) {
                            case -1321546630:
                                if (str2.equals("template")) {
                                    b2 = 0;
                                }
                                break;
                            case -1010136971:
                                if (str2.equals("option")) {
                                    b2 = 1;
                                }
                                break;
                            case -906021636:
                                if (str2.equals("select")) {
                                    b2 = 2;
                                }
                                break;
                            case -80773204:
                                if (str2.equals("optgroup")) {
                                    b2 = 3;
                                }
                                break;
                        }
                        if (b2 == 0) {
                            return c0109b.f0(q, b);
                        }
                        if (b2 != 1) {
                            if (b2 != 2) {
                                if (b2 != 3) {
                                    c0109b.t(this);
                                    return false;
                                }
                                if (c0109b.b("option") && c0109b.l(c0109b.a()) != null && c0109b.l(c0109b.a()).i0().equals("optgroup")) {
                                    c0109b.h("option");
                                }
                                if (c0109b.b("optgroup")) {
                                    c0109b.b0();
                                } else {
                                    c0109b.t(this);
                                }
                            } else {
                                if (!c0109b.G(str2)) {
                                    c0109b.t(this);
                                    return false;
                                }
                                c0109b.c0(str2);
                                c0109b.o0();
                            }
                        } else if (c0109b.b("option")) {
                            c0109b.b0();
                        } else {
                            c0109b.t(this);
                        }
                    } else if (iA == 3) {
                        c0109b.L((J) q);
                    } else if (iA == 4) {
                        I i = (I) q;
                        if (i.l().equals(B.y)) {
                            c0109b.t(this);
                            return false;
                        }
                        c0109b.K(i);
                    } else {
                        if (iA != 5) {
                            c0109b.t(this);
                            return false;
                        }
                        if (!c0109b.b("html")) {
                            c0109b.t(this);
                        }
                    }
                    return true;
                }
            }
