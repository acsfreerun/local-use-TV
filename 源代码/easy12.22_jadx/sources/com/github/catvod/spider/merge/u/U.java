            package com.github.catvod.spider.merge.u;
            
            /* JADX INFO: loaded from: classes.dex */
            final class U extends com.github.catvod.spider.merge.w.a {
                public static final U a = new U();

                private U() {
                }

                @Override // com.github.catvod.spider.merge.w.a
                public final boolean E(Object obj, Object obj2) {
                    C0313b c0313b = (C0313b) obj;
                    C0313b c0313b2 = (C0313b) obj2;
                    if (c0313b == c0313b2) {
                        return true;
                    }
                    return c0313b != null && c0313b2 != null && c0313b.a.b == c0313b2.a.b && c0313b.c.equals(c0313b2.c);
                }

                @Override // com.github.catvod.spider.merge.w.a
                public final int F(Object obj) {
                    C0313b c0313b = (C0313b) obj;
                    return com.github.catvod.spider.merge.F.a.b(com.github.catvod.spider.merge.F.a.i(com.github.catvod.spider.merge.F.a.h(7, c0313b.a.b), c0313b.c), 2);
                }
            }
