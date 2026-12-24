            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.a;
            import com.github.catvod.spider.merge.FM.A.l;
            
            /* JADX INFO: loaded from: classes.dex */
            final class Z extends a {
                public static final Z a = new Z();

                private Z() {
                }

                @Override // com.github.catvod.spider.merge.FM.A.a
                public final boolean E(Object obj, Object obj2) {
                    C0217b c0217b = (C0217b) obj;
                    C0217b c0217b2 = (C0217b) obj2;
                    if (c0217b == c0217b2) {
                        return true;
                    }
                    return c0217b != null && c0217b2 != null && c0217b.a.b == c0217b2.a.b && c0217b.c.equals(c0217b2.c);
                }

                @Override // com.github.catvod.spider.merge.FM.A.a
                public final int F(Object obj) {
                    C0217b c0217b = (C0217b) obj;
                    return l.c(l.j(l.i(7, c0217b.a.b), c0217b.c), 2);
                }
            }
