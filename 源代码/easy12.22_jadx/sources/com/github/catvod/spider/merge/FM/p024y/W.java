            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.L.P;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class W extends AbstractC0229n {
                public final int b;
                public final int c;
                public final boolean d;

                public W(AbstractC0228m abstractC0228m, int i, int i2, boolean z) {
                    super(abstractC0228m);
                    this.b = i;
                    this.c = i2;
                    this.d = z;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.t0
                public final int a() {
                    return 4;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.t0
                public final boolean b() {
                    return true;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.t0
                public final boolean d(int i, int i2) {
                    return false;
                }

                public final String toString() {
                    StringBuilder sbB = P.b("pred_");
                    sbB.append(this.b);
                    sbB.append(":");
                    sbB.append(this.c);
                    return sbB.toString();
                }
            }
