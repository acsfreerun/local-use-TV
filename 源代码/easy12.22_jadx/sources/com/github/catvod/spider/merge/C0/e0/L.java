            package com.github.catvod.spider.merge.C0.e0;

            import java.util.regex.Pattern;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class L extends N {
                private final Pattern a;

                public L(Pattern pattern) {
                    this.a = pattern;
                }

                @Override // com.github.catvod.spider.merge.C0.e0.N
                public final boolean a(com.github.catvod.spider.merge.C0.c0.l lVar, com.github.catvod.spider.merge.C0.c0.l lVar2) {
                    return this.a.matcher(lVar2.e0()).find();
                }

                public final String toString() {
                    return String.format(":matchesOwn(%s)", this.a);
                }
            }
