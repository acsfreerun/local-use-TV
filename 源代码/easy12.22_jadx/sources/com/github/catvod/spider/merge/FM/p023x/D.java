            package com.github.catvod.spider.merge.FM.p023x;

            import com.github.catvod.spider.merge.FM.B.b;
            import com.github.catvod.spider.merge.FM.B.d;
            import com.github.catvod.spider.merge.FM.B.e;
            import com.github.catvod.spider.merge.FM.L.P;
            
            /* JADX INFO: loaded from: classes.dex */
            public class D implements e {
                public static final y c = new y();
                public D a;
                public int b;

                public D() {
                    this.b = -1;
                }

                public D(D d, int i) {
                    this.a = d;
                    this.b = i;
                }

                @Override // com.github.catvod.spider.merge.FM.B.b
                public <T> T b(d<? extends T> dVar) {
                    return dVar.g(this);
                }

                @Override // com.github.catvod.spider.merge.FM.B.b
                public b c(int i) {
                    throw null;
                }

                @Override // com.github.catvod.spider.merge.FM.B.b
                public int d() {
                    throw null;
                }

                public int e() {
                    return -1;
                }

                public final boolean f() {
                    return this.b == -1;
                }

                @Override // com.github.catvod.spider.merge.FM.B.b
                public final String getText() {
                    if (d() == 0) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < d(); i++) {
                        sb.append(c(i).getText());
                    }
                    return sb.toString();
                }

                public final String toString() {
                    StringBuilder sbB = P.b("[");
                    for (D d = this; d != null; d = d.a) {
                        if (!d.f()) {
                            sbB.append(d.b);
                        }
                        D d2 = d.a;
                        if (d2 != null && !d2.f()) {
                            sbB.append(" ");
                        }
                    }
                    sbB.append("]");
                    return sbB.toString();
                }
            }
