            package com.github.catvod.spider.merge.u;

            import java.util.HashMap;
            import java.util.Map;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class T {
                protected final Map<S, S> a = new HashMap();

                /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.u.S, com.github.catvod.spider.merge.u.S>] */
                /* JADX WARN: Type inference failed for: r0v4, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.u.S, com.github.catvod.spider.merge.u.S>] */
                public final S a(S s) {
                    C0329s c0329s = S.b;
                    if (s == c0329s) {
                        return c0329s;
                    }
                    S s2 = (S) this.a.get(s);
                    if (s2 != null) {
                        return s2;
                    }
                    this.a.put(s, s);
                    return s;
                }
            }
