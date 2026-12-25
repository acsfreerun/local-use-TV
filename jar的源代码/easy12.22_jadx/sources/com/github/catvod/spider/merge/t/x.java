            package com.github.catvod.spider.merge.t;

            import com.github.catvod.spider.merge.u.AbstractC0319h;
            import com.github.catvod.spider.merge.u.C0312a;
            import java.util.List;
            import java.util.WeakHashMap;
            import java.util.concurrent.CopyOnWriteArrayList;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class x<Symbol, ATNInterpreter extends AbstractC0319h> {
                protected ATNInterpreter b;
                private List<InterfaceC0306a> a = new a();
                private int c = -1;

                final class a extends CopyOnWriteArrayList<InterfaceC0306a> {
                    a() {
                        add(l.a);
                    }
                }

                static {
                    new WeakHashMap();
                    new WeakHashMap();
                }

                public abstract C0312a c();

                public final InterfaceC0306a d() {
                    return new v(this.a);
                }

                public final ATNInterpreter e() {
                    return this.b;
                }

                public final int f() {
                    return this.c;
                }

                public boolean g(int i) {
                    return true;
                }

                public final void h(int i) {
                    this.c = i;
                }
            }
