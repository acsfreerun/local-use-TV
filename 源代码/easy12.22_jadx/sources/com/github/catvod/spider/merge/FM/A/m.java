            package com.github.catvod.spider.merge.FM.A;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class m extends a {
                public static final m a = new m();

                @Override // com.github.catvod.spider.merge.FM.A.a
                public final boolean E(Object obj, Object obj2) {
                    if (obj == null) {
                        return obj2 == null;
                    }
                    return obj.equals(obj2);
                }

                @Override // com.github.catvod.spider.merge.FM.A.a
                public final int F(Object obj) {
                    if (obj == null) {
                        return 0;
                    }
                    return obj.hashCode();
                }
            }
