            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.k;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class c0 extends t0 {
                public final int b;
                public final int c;

                public c0(AbstractC0228m abstractC0228m, int i, int i2) {
                    super(abstractC0228m);
                    this.b = i;
                    this.c = i2;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.t0
                public final int a() {
                    return 2;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.t0
                public final k c() {
                    return k.g(this.b, this.c);
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.t0
                public final boolean d(int i, int i2) {
                    return i >= this.b && i <= this.c;
                }

                public final String toString() {
                    StringBuilder sbAppendCodePoint = new StringBuilder("'").appendCodePoint(this.b);
                    sbAppendCodePoint.append("'..'");
                    StringBuilder sbAppendCodePoint2 = sbAppendCodePoint.appendCodePoint(this.c);
                    sbAppendCodePoint2.append("'");
                    return sbAppendCodePoint2.toString();
                }
            }
