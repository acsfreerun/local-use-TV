            package com.github.catvod.spider.merge.FM.p024y;

            import java.util.HashMap;
            import java.util.Map;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class Y {
                protected final Map<X, X> a = new HashMap();

                /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.FM.y.X, com.github.catvod.spider.merge.FM.y.X>] */
                /* JADX WARN: Type inference failed for: r0v4, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.FM.y.X, com.github.catvod.spider.merge.FM.y.X>] */
                public final X a(X x) {
                    C0237w c0237w = X.b;
                    if (x == c0237w) {
                        return c0237w;
                    }
                    X x2 = (X) this.a.get(x);
                    if (x2 != null) {
                        return x2;
                    }
                    this.a.put(x, x);
                    return x;
                }
            }
