            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.L.P;
            import com.github.catvod.spider.merge.FM.p023x.C;
            import com.github.catvod.spider.merge.FM.p023x.D;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class j0 extends l0 implements Comparable<j0> {
                public final int b;

                protected j0() {
                    this.b = 0;
                }

                public j0(int i) {
                    this.b = i;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.l0
                public final boolean c(C<?, ?> c, D d) {
                    return c.h(this.b);
                }

                @Override // java.lang.Comparable
                public final int compareTo(j0 j0Var) {
                    return this.b - j0Var.b;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.l0
                public final l0 d(C<?, ?> c, D d) {
                    if (c.h(this.b)) {
                        return l0.a;
                    }
                    return null;
                }

                public final boolean equals(Object obj) {
                    if (obj instanceof j0) {
                        return this == obj || this.b == ((j0) obj).b;
                    }
                    return false;
                }

                public final int hashCode() {
                    return 31 + this.b;
                }

                public final String toString() {
                    StringBuilder sbB = P.b("{");
                    sbB.append(this.b);
                    sbB.append(">=prec}?");
                    return sbB.toString();
                }
            }
