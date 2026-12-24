            package com.github.catvod.spider.merge.FM.M;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class H extends AbstractC0178v {
                public H(int i, int i2) {
                    super(i, i2);
                }

                @Override // com.github.catvod.spider.merge.FM.M.AbstractC0178v
                protected final int b(com.github.catvod.spider.merge.FM.K.m mVar) {
                    if (mVar.k0() == null) {
                        return 0;
                    }
                    return mVar.k0().V().size() - mVar.Y();
                }

                @Override // com.github.catvod.spider.merge.FM.M.AbstractC0178v
                protected final String c() {
                    return "nth-last-child";
                }
            }
