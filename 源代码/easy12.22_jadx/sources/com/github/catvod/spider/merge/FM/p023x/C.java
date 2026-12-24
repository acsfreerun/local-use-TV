            package com.github.catvod.spider.merge.FM.p023x;

            import com.github.catvod.spider.merge.FM.p024y.AbstractC0227l;
            import com.github.catvod.spider.merge.FM.p024y.C0216a;
            import java.util.List;
            import java.util.WeakHashMap;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class C<Symbol, ATNInterpreter extends AbstractC0227l> {
                protected ATNInterpreter b;
                private List<InterfaceC0205a> a = new B();
                private int c = -1;

                static {
                    new WeakHashMap();
                    new WeakHashMap();
                }

                public abstract C0216a d();

                public final InterfaceC0205a e() {
                    return new z(this.a);
                }

                public final ATNInterpreter f() {
                    return this.b;
                }

                public final int g() {
                    return this.c;
                }

                public boolean h(int i) {
                    return true;
                }

                public final void i(int i) {
                    this.c = i;
                }
            }
