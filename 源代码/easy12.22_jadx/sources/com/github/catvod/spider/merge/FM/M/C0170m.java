            package com.github.catvod.spider.merge.FM.M;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.M.m, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0170m extends AbstractC0167j {
                public C0170m(String str, String str2) {
                    super(str, str2, true);
                }

                @Override // com.github.catvod.spider.merge.FM.M.N
                public final boolean a(com.github.catvod.spider.merge.FM.K.m mVar, com.github.catvod.spider.merge.FM.K.m mVar2) {
                    return mVar2.n(this.a) && com.github.catvod.spider.merge.FM.A.l.d(mVar2.c(this.a)).contains(this.b);
                }

                public final String toString() {
                    return String.format("[%s*=%s]", this.a, this.b);
                }
            }
