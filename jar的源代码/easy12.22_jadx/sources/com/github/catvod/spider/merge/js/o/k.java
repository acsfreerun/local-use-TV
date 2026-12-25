            package com.github.catvod.spider.merge.js.o;

            import java.io.Serializable;
            import java.util.HashSet;
            import java.util.function.Predicate;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class k implements Predicate {
                public final /* synthetic */ byte a;
                public final /* synthetic */ Serializable b;

                public /* synthetic */ k(Serializable serializable, byte b) {
                    this.a = b;
                    this.b = serializable;
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    byte b = this.a;
                    Serializable serializable = this.b;
                    switch (b) {
                        case 0:
                            return ((Class) serializable).isInstance((w) obj);
                        default:
                            return ((HashSet) serializable).add((p) obj);
                    }
                }
            }
