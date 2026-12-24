            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.m, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0038m extends A {
                C0038m() {
                    super("Initial", 0, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.A
                final boolean d(O o, C0016b c0016b) {
                    r rVar = A.d;
                    if (A.a(o)) {
                        return true;
                    }
                    if (o.b()) {
                        c0016b.F((I) o);
                        return true;
                    }
                    if (!o.c()) {
                        c0016b.j0(rVar);
                        return c0016b.c(o);
                    }
                    J j = (J) o;
                    com.github.catvod.spider.merge.C0.c0.i iVar = new com.github.catvod.spider.merge.C0.c0.i(c0016b.h.c(j.b.toString()), j.d.toString(), j.e.toString());
                    iVar.L(j.c);
                    c0016b.d.L(iVar);
                    if (j.f) {
                        c0016b.d.v0();
                    }
                    c0016b.j0(rVar);
                    return true;
                }
            }
