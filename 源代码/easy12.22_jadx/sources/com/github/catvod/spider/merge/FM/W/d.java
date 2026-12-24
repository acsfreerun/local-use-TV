            package com.github.catvod.spider.merge.FM.W;

            import com.github.catvod.spider.merge.FM.M.C0164g;
            import java.util.Iterator;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class d implements com.github.catvod.spider.merge.FM.V.a {
                @Override // com.github.catvod.spider.merge.FM.V.a
                public final com.github.catvod.spider.merge.FM.V.f a(C0164g c0164g) {
                    C0164g c0164g2 = new C0164g();
                    Iterator<com.github.catvod.spider.merge.FM.K.m> it = c0164g.iterator();
                    while (it.hasNext()) {
                        c0164g2.addAll(it.next().V());
                    }
                    return new com.github.catvod.spider.merge.FM.V.f(c0164g2);
                }

                @Override // com.github.catvod.spider.merge.FM.V.a
                public final String name() {
                    return "child";
                }
            }
