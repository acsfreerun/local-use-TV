            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.l;
            import com.github.catvod.spider.merge.FM.L.P;
            import com.github.catvod.spider.merge.FM.p023x.C;
            import com.github.catvod.spider.merge.FM.p023x.D;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class k0 extends l0 {
                public final int b;
                public final int c;
                public final boolean d;

                protected k0() {
                    this.b = -1;
                    this.c = -1;
                    this.d = false;
                }

                public k0(int i, int i2, boolean z) {
                    this.b = i;
                    this.c = i2;
                    this.d = z;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.l0
                public final boolean c(C<?, ?> c, D d) {
                    c.getClass();
                    return true;
                }

                public final boolean equals(Object obj) {
                    if (!(obj instanceof k0)) {
                        return false;
                    }
                    if (this == obj) {
                        return true;
                    }
                    k0 k0Var = (k0) obj;
                    return this.b == k0Var.b && this.c == k0Var.c && this.d == k0Var.d;
                }

                public final int hashCode() {
                    return l.c(l.i(l.i(l.i(0, this.b), this.c), this.d ? 1 : 0), 3);
                }

                public final String toString() {
                    StringBuilder sbB = P.b("{");
                    sbB.append(this.b);
                    sbB.append(":");
                    sbB.append(this.c);
                    sbB.append("}?");
                    return sbB.toString();
                }
            }
