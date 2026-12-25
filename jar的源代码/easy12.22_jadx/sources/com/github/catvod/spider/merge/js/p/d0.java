            package com.github.catvod.spider.merge.js.p;

            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.Map;
            import java.util.concurrent.locks.ReentrantLock;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class d0 implements Cloneable {
                public final b0 a;
                public final c0 b;
                public g0 c;

                public d0(c cVar) {
                    new ReentrantLock();
                    this.b = c0.c;
                    this.a = new b0(0);
                }

                public d0(d0 d0Var) {
                    new ReentrantLock();
                    new c();
                    this.a = new b0(0);
                    c0 c0Var = d0Var.b;
                    this.b = new c0(c0Var.a, c0Var.b);
                    g0 g0Var = d0Var.c;
                    if (g0Var == null) {
                        g0Var = new g0(g0.d, null);
                        d0Var.c = g0Var;
                    }
                    g0 g0Var2 = g0Var.b;
                    HashMap map = g0Var.a;
                    ArrayList arrayList = g0Var.c;
                    g0 g0Var3 = new g0(g0Var2, arrayList != null ? new ArrayList(arrayList) : null);
                    if (!map.isEmpty()) {
                        for (Map.Entry entry : map.entrySet()) {
                            HashMap map2 = new HashMap(((Map) entry.getValue()).size());
                            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                                map2.put((String) entry2.getKey(), ((e0) entry2.getValue()).clone());
                            }
                            g0Var3.a.put((String) entry.getKey(), map2);
                        }
                    }
                    this.c = g0Var3;
                }

                public final Object clone() {
                    return new d0(this);
                }
            }
