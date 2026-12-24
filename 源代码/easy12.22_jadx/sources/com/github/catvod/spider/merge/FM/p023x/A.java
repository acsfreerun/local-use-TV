            package com.github.catvod.spider.merge.FM.p023x;

            import com.github.catvod.spider.merge.FM.A.k;
            
            /* JADX INFO: loaded from: classes.dex */
            public class A extends RuntimeException {
                private final C<?, ?> a;
                private final y b;
                private final s c;
                private E d;
                private int e;

                public A(C<?, ?> c, s sVar, y yVar) {
                    this.e = -1;
                    this.a = c;
                    this.c = sVar;
                    this.b = yVar;
                    if (c != null) {
                        this.e = c.g();
                    }
                }

                public final k a() {
                    C<?, ?> c = this.a;
                    if (c != null) {
                        return c.d().c(this.e, this.b);
                    }
                    return null;
                }

                public final s b() {
                    return this.c;
                }

                public final E c() {
                    return this.d;
                }

                protected final void d(int i) {
                    this.e = i;
                }

                protected final void e(E e) {
                    this.d = e;
                }
            }
