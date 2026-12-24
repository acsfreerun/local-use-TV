            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.a;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.y.d, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0219d extends a {
                public static final C0219d a = new C0219d();

                private C0219d() {
                }

                @Override // com.github.catvod.spider.merge.FM.A.a
                public final boolean E(Object obj, Object obj2) {
                    C0217b c0217b = (C0217b) obj;
                    C0217b c0217b2 = (C0217b) obj2;
                    if (c0217b == c0217b2) {
                        return true;
                    }
                    return c0217b != null && c0217b2 != null && c0217b.a.b == c0217b2.a.b && c0217b.b == c0217b2.b && c0217b.e.equals(c0217b2.e);
                }

                @Override // com.github.catvod.spider.merge.FM.A.a
                public final int F(Object obj) {
                    C0217b c0217b = (C0217b) obj;
                    return c0217b.e.hashCode() + ((((c0217b.a.b + 217) * 31) + c0217b.b) * 31);
                }
            }
