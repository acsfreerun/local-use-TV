            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.m, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0131m extends B {
                C0131m() {
                    super("Initial", 0, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    C0142s c0142s = B.b;
                    if (B.a(q)) {
                        return true;
                    }
                    if (q.c()) {
                        c0109b.L((J) q);
                    } else {
                        if (!q.d()) {
                            c0109b.u0(c0142s);
                            return c0109b.g(q);
                        }
                        K k = (K) q;
                        com.github.catvod.spider.merge.FM.K.i iVar = new com.github.catvod.spider.merge.FM.K.i(c0109b.h.d(k.k()), k.f.toString(), k.g.toString());
                        iVar.L(k.e);
                        c0109b.d.L(iVar);
                        if (k.h) {
                            c0109b.d.D0();
                        }
                        c0109b.u0(c0142s);
                    }
                    return true;
                }
            }
