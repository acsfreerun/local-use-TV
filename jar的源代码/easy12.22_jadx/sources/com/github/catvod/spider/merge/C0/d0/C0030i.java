            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.i, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0030i extends A {
                C0030i() {
                    super("InSelect", 15, null);
                }

                /* JADX WARN: Code duplicated, block: B:16:0x002d  */
                /* JADX WARN: Code duplicated, block: B:51:0x00d8  */
                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    int iA = com.github.catvod.spider.merge.C0.l.a.a(o.a);
                    if (iA == 0) {
                        c0016b.n(this);
                        return false;
                    }
                    if (iA == 1) {
                        M m = (M) o;
                        String str = m.c;
                        if (str.equals("html")) {
                            return c0016b.X(m, A.i);
                        }
                        if (str.equals("option")) {
                            if (c0016b.a().d0().equals("option")) {
                                c0016b.d("option");
                            }
                        } else {
                            if (!str.equals("optgroup")) {
                                if (str.equals("select")) {
                                    c0016b.n(this);
                                    return c0016b.d("select");
                                }
                                if (!com.github.catvod.spider.merge.C0.b0.b.b(str, C0063z.H)) {
                                    if (str.equals("script")) {
                                        return c0016b.X(o, A.f);
                                    }
                                    c0016b.n(this);
                                    return false;
                                }
                                c0016b.n(this);
                                if (!c0016b.z("select")) {
                                    return false;
                                }
                                c0016b.d("select");
                                return c0016b.c(m);
                            }
                            if (c0016b.a().d0().equals("option")) {
                                c0016b.d("option");
                            }
                            if (c0016b.a().d0().equals("optgroup")) {
                                c0016b.d("optgroup");
                            }
                        }
                        c0016b.D(m);
                    } else if (iA == 2) {
                        String str2 = ((L) o).c;
                        str2.getClass();
                        int iHashCode = str2.hashCode();
                        byte b = -1;
                        if (iHashCode != -1010136971) {
                            if (iHashCode != -906021636) {
                                if (iHashCode == -80773204 && str2.equals("optgroup")) {
                                    b = 2;
                                }
                            } else if (str2.equals("select")) {
                                b = 1;
                            }
                        } else if (str2.equals("option")) {
                            b = 0;
                        }
                        if (b != 0) {
                            if (b != 1) {
                                if (b != 2) {
                                    c0016b.n(this);
                                    return false;
                                }
                                if (c0016b.a().d0().equals("option") && c0016b.g(c0016b.a()) != null && c0016b.g(c0016b.a()).d0().equals("optgroup")) {
                                    c0016b.d("option");
                                }
                                if (c0016b.a().d0().equals("optgroup")) {
                                    c0016b.U();
                                } else {
                                    c0016b.n(this);
                                }
                            } else {
                                if (!c0016b.z(str2)) {
                                    c0016b.n(this);
                                    return false;
                                }
                                c0016b.V(str2);
                                c0016b.e0();
                            }
                        } else if (c0016b.a().d0().equals("option")) {
                            c0016b.U();
                        } else {
                            c0016b.n(this);
                        }
                    } else if (iA == 3) {
                        c0016b.F((I) o);
                    } else if (iA == 4) {
                        H h = (H) o;
                        if (h.j().equals(A.z)) {
                            c0016b.n(this);
                            return false;
                        }
                        c0016b.E(h);
                    } else {
                        if (iA != 5) {
                            c0016b.n(this);
                            return false;
                        }
                        if (!c0016b.a().d0().equals("html")) {
                            c0016b.n(this);
                        }
                    }
                    return true;
                }
            }
