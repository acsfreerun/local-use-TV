            package com.github.catvod.spider.merge.C0.h0;

            import com.github.catvod.spider.merge.C0.c0.l;
            import com.github.catvod.spider.merge.C0.e0.C0071g;
            import com.github.catvod.spider.merge.C0.x.b;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class d {
                private C0071g a;
                private boolean b = false;
                private d c;

                private d(l lVar) {
                    C0071g c0071g = new C0071g();
                    this.a = c0071g;
                    c0071g.add(lVar);
                }

                private d(C0071g c0071g) {
                    C0071g c0071g2 = new C0071g();
                    this.a = c0071g2;
                    c0071g2.addAll(c0071g);
                }

                public static d b(l lVar) {
                    return new d(lVar);
                }

                public static d c(C0071g c0071g) {
                    return new d(c0071g);
                }

                public static d d(d dVar) {
                    d dVar2 = new d(dVar.a);
                    dVar2.c = dVar;
                    return dVar2;
                }

                public final C0071g a() {
                    return this.a;
                }

                public final d e() {
                    return this.c;
                }

                public final boolean f() {
                    return this.b;
                }

                public final void g() {
                    this.b = false;
                }

                final void h() {
                    this.b = true;
                }

                public final void i(C0071g c0071g) {
                    this.a = c0071g;
                }

                public final d j(d dVar) {
                    this.c = dVar;
                    return this;
                }

                public final l k() {
                    if (this.a.size() != 1) {
                        StringBuilder sbB = com.github.catvod.spider.merge.C0.d.d.b("current context is more than one el,total = ");
                        sbB.append(this.a.size());
                        throw new b(sbB.toString());
                    }
                    C0071g c0071g = this.a;
                    if (c0071g.isEmpty()) {
                        return null;
                    }
                    return c0071g.get(0);
                }
            }
