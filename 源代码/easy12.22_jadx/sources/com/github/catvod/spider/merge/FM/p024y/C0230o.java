            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.L.P;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.y.o, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0230o extends t0 {
                public final int b;
                public final int c;

                public C0230o(AbstractC0228m abstractC0228m, int i, int i2) {
                    super(abstractC0228m);
                    this.b = i;
                    this.c = i2;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.t0
                public final int a() {
                    return 6;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.t0
                public final boolean d(int i, int i2) {
                    return false;
                }

                public final String toString() {
                    StringBuilder sbB = P.b("action_");
                    sbB.append(this.b);
                    sbB.append(":");
                    sbB.append(this.c);
                    return sbB.toString();
                }
            }
