            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.k;
            import java.util.Arrays;
            import java.util.Collections;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class t0 {
                public AbstractC0228m a;

                static {
                    Collections.unmodifiableList(Arrays.asList("INVALID", "EPSILON", "RANGE", "RULE", "PREDICATE", "ATOM", "ACTION", "SET", "NOT_SET", "WILDCARD", "PRECEDENCE"));
                    Collections.unmodifiableMap(new s0());
                }

                protected t0(AbstractC0228m abstractC0228m) {
                    if (abstractC0228m == null) {
                        throw new NullPointerException("target cannot be null.");
                    }
                    this.a = abstractC0228m;
                }

                public abstract int a();

                public boolean b() {
                    return this instanceof C0230o;
                }

                public k c() {
                    return null;
                }

                public abstract boolean d(int i, int i2);
            }
