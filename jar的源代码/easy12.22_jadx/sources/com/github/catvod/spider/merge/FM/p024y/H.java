            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.l;
            import com.github.catvod.spider.merge.FM.p023x.t;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class H implements C {
                private final int a;
                private final C b;

                public H(int i, C c) {
                    this.a = i;
                    this.b = c;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.C
                public final boolean a() {
                    return true;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.C
                public final void b(t tVar) {
                    this.b.b(tVar);
                }

                public final C c() {
                    return this.b;
                }

                public final int d() {
                    return this.a;
                }

                public final boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    if (!(obj instanceof H)) {
                        return false;
                    }
                    H h = (H) obj;
                    return this.a == h.a && this.b.equals(h.b);
                }

                public final int hashCode() {
                    return l.c(l.j(l.i(0, this.a), this.b), 2);
                }
            }
