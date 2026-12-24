            package com.github.catvod.spider.merge.u;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.u.k, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0322k extends i0 {
                public final int b;
                public final int c;

                public C0322k(AbstractC0320i abstractC0320i, int i, int i2) {
                    super(abstractC0320i);
                    this.b = i;
                    this.c = i2;
                }

                @Override // com.github.catvod.spider.merge.u.i0
                public final int a() {
                    return 6;
                }

                @Override // com.github.catvod.spider.merge.u.i0
                public final boolean d(int i, int i2) {
                    return false;
                }

                public final String toString() {
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("action_");
                    sbA.append(this.b);
                    sbA.append(":");
                    sbA.append(this.c);
                    return sbA.toString();
                }
            }
