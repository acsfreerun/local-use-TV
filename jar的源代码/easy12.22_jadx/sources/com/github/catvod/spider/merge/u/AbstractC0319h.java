            package com.github.catvod.spider.merge.u;

            import java.util.UUID;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.u.h, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public abstract class AbstractC0319h {
                public static final com.github.catvod.spider.merge.v.d c;
                public final C0312a a;
                protected final T b;

                static {
                    UUID uuid = C0318g.f;
                    UUID uuid2 = C0318g.f;
                    com.github.catvod.spider.merge.v.d dVar = new com.github.catvod.spider.merge.v.d(new C0314c(true));
                    c = dVar;
                    dVar.a = Integer.MAX_VALUE;
                }

                public AbstractC0319h(C0312a c0312a, T t) {
                    this.a = c0312a;
                    this.b = t;
                }

                public abstract void a();
            }
