            package com.github.catvod.spider.merge.FM.L;

            import com.github.catvod.spider.merge.FM.p023x.C0211g;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.e, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0115e extends B {
                C0115e() {
                    super("InColumnGroup", 11, null);
                }

                private boolean e(Q q, C0109b c0109b) {
                    if (!c0109b.b("colgroup")) {
                        c0109b.t(this);
                        return false;
                    }
                    c0109b.b0();
                    c0109b.u0(B.i);
                    c0109b.g(q);
                    return true;
                }

                /* JADX WARN: Code duplicated, block: B:34:0x006d  */
                /* JADX WARN: Code duplicated, block: B:41:0x008c  */
                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    C0146u c0146u = B.d;
                    if (B.a(q)) {
                        c0109b.K((I) q);
                        return true;
                    }
                    int iA = C0211g.a(q.a);
                    if (iA != 0) {
                        byte b = 0;
                        if (iA == 1) {
                            N n = (N) q;
                            String str = n.e;
                            str.getClass();
                            int iHashCode = str.hashCode();
                            if (iHashCode != -1321546630) {
                                if (iHashCode != 98688) {
                                    if (iHashCode == 3213227 && str.equals("html")) {
                                        b = 2;
                                    } else {
                                        b = -1;
                                    }
                                } else if (str.equals("col")) {
                                    b = 1;
                                } else {
                                    b = -1;
                                }
                            } else if (!str.equals("template")) {
                                b = -1;
                            }
                            if (b == 0) {
                                c0109b.f0(q, c0146u);
                            } else {
                                if (b != 1) {
                                    return b != 2 ? e(q, c0109b) : c0109b.f0(q, B.g);
                                }
                                c0109b.M(n);
                            }
                        } else if (iA == 2) {
                            String str2 = ((M) q).e;
                            str2.getClass();
                            if (str2.equals("template")) {
                                c0109b.f0(q, c0146u);
                            } else {
                                if (!str2.equals("colgroup")) {
                                    return e(q, c0109b);
                                }
                                if (!c0109b.b(str2)) {
                                    c0109b.t(this);
                                    return false;
                                }
                                c0109b.b0();
                                c0109b.u0(B.i);
                            }
                        } else {
                            if (iA != 3) {
                                if (iA == 5 && c0109b.b("html")) {
                                    return true;
                                }
                                return e(q, c0109b);
                            }
                            c0109b.L((J) q);
                        }
                    } else {
                        c0109b.t(this);
                    }
                    return true;
                }
            }
