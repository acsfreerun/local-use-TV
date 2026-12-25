            package com.github.catvod.spider.merge.FM.M;
            
            /* JADX INFO: loaded from: classes.dex */
            public class I extends AbstractC0178v {
                public I(int i, int i2) {
                    super(i, i2);
                }

                @Override // com.github.catvod.spider.merge.FM.M.AbstractC0178v
                protected final int b(com.github.catvod.spider.merge.FM.K.m mVar) {
                    int i = 0;
                    if (mVar.k0() == null) {
                        return 0;
                    }
                    C0164g c0164gV = mVar.k0().V();
                    for (int iY = mVar.Y(); iY < c0164gV.size(); iY++) {
                        if (c0164gV.get(iY).s0().equals(mVar.s0())) {
                            i++;
                        }
                    }
                    return i;
                }

                @Override // com.github.catvod.spider.merge.FM.M.AbstractC0178v
                protected final String c() {
                    return "nth-last-of-type";
                }
            }
