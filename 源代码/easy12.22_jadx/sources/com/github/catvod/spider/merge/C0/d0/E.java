            package com.github.catvod.spider.merge.C0.d0;

            import java.io.StringReader;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class E {
                private i1 a;
                private C b = new C();

                public E(i1 i1Var) {
                    this.a = i1Var;
                }

                public static com.github.catvod.spider.merge.C0.c0.h c(String str) {
                    O oT;
                    C0016b c0016b = new C0016b();
                    c0016b.C(new StringReader(str), new E(c0016b));
                    Q q = c0016b.c;
                    do {
                        oT = q.t();
                        c0016b.c(oT);
                        oT.g();
                    } while (oT.a != 6);
                    c0016b.b.d();
                    c0016b.b = null;
                    c0016b.c = null;
                    c0016b.e = null;
                    return c0016b.d;
                }

                public final C a() {
                    return this.b;
                }

                public final boolean b(String str) {
                    return this.a.b(str);
                }
            }
