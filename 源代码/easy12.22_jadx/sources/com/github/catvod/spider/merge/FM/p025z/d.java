            package com.github.catvod.spider.merge.FM.p025z;

            import com.github.catvod.spider.merge.FM.L.P;
            import com.github.catvod.spider.merge.FM.p024y.l0;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class d {
                public l0 a;
                public int b;

                public d(l0 l0Var, int i) {
                    this.b = i;
                    this.a = l0Var;
                }

                public final String toString() {
                    StringBuilder sbB = P.b("(");
                    sbB.append(this.a);
                    sbB.append(", ");
                    sbB.append(this.b);
                    sbB.append(")");
                    return sbB.toString();
                }
            }
