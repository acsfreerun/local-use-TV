            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.l;
            import com.github.catvod.spider.merge.FM.p023x.t;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class G implements C {
                private final int a;
                private final int b;

                public G(int i, int i2) {
                    this.a = i;
                    this.b = i2;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.C
                public final boolean a() {
                    return true;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.C
                public final void b(t tVar) {
                    tVar.getClass();
                }

                public final boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    if (!(obj instanceof G)) {
                        return false;
                    }
                    G g = (G) obj;
                    return this.a == g.a && this.b == g.b;
                }

                public final int hashCode() {
                    return l.c(l.i(l.i(l.i(0, 1), this.a), this.b), 3);
                }
            }
