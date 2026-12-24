            package com.github.catvod.spider.merge.u;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class Q extends AbstractC0321j {
                public final int b;
                public final int c;
                public final boolean d;

                public Q(AbstractC0320i abstractC0320i, int i, int i2, boolean z) {
                    super(abstractC0320i);
                    this.b = i;
                    this.c = i2;
                    this.d = z;
                }

                @Override // com.github.catvod.spider.merge.u.i0
                public final int a() {
                    return 4;
                }

                @Override // com.github.catvod.spider.merge.u.i0
                public final boolean b() {
                    return true;
                }

                @Override // com.github.catvod.spider.merge.u.i0
                public final boolean d(int i, int i2) {
                    return false;
                }

                public final String toString() {
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("pred_");
                    sbA.append(this.b);
                    sbA.append(":");
                    sbA.append(this.c);
                    return sbA.toString();
                }
            }
