            package com.github.catvod.spider.merge.w;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class j extends a {
                public static final j a = new j();

                @Override // com.github.catvod.spider.merge.w.a
                public final boolean E(Object obj, Object obj2) {
                    if (obj == null) {
                        return obj2 == null;
                    }
                    return obj.equals(obj2);
                }

                @Override // com.github.catvod.spider.merge.w.a
                public final int F(Object obj) {
                    if (obj == null) {
                        return 0;
                    }
                    return obj.hashCode();
                }
            }
