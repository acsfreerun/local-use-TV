            package com.github.catvod.spider.merge.FM.V;

            import com.github.catvod.spider.merge.FM.K.m;
            import com.github.catvod.spider.merge.FM.L.P;
            import com.github.catvod.spider.merge.FM.M.C0164g;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class e {
                private C0164g a;
                private boolean b = false;
                private e c;

                private e(m mVar) {
                    C0164g c0164g = new C0164g();
                    this.a = c0164g;
                    c0164g.add(mVar);
                }

                private e(C0164g c0164g) {
                    C0164g c0164g2 = new C0164g();
                    this.a = c0164g2;
                    c0164g2.addAll(c0164g);
                }

                public static e b(m mVar) {
                    return new e(mVar);
                }

                public static e c(C0164g c0164g) {
                    return new e(c0164g);
                }

                public static e d(e eVar) {
                    e eVar2 = new e(eVar.a);
                    eVar2.c = eVar;
                    return eVar2;
                }

                public final C0164g a() {
                    return this.a;
                }

                public final e e() {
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

                public final void i(C0164g c0164g) {
                    this.a = c0164g;
                }

                public final e j(e eVar) {
                    this.c = eVar;
                    return this;
                }

                public final m k() {
                    if (this.a.size() == 1) {
                        return this.a.e();
                    }
                    StringBuilder sbB = P.b("current context is more than one el,total = ");
                    sbB.append(this.a.size());
                    throw new com.github.catvod.spider.merge.FM.Z.e(sbB.toString());
                }
            }
