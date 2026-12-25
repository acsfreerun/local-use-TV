            package com.github.catvod.spider.merge.FM.W;

            import com.github.catvod.spider.merge.FM.A.p;
            import com.github.catvod.spider.merge.FM.M.C0164g;
            import java.util.Iterator;
            import java.util.LinkedList;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class i implements com.github.catvod.spider.merge.FM.V.a {
                @Override // com.github.catvod.spider.merge.FM.V.a
                public final com.github.catvod.spider.merge.FM.V.f a(C0164g c0164g) {
                    LinkedList linkedList = new LinkedList();
                    Iterator<com.github.catvod.spider.merge.FM.K.m> it = c0164g.iterator();
                    while (it.hasNext()) {
                        C0164g c0164gA = p.a(it.next());
                        if (c0164gA != null) {
                            linkedList.addAll(c0164gA);
                        }
                    }
                    C0164g c0164g2 = new C0164g();
                    c0164g2.addAll(linkedList);
                    return new com.github.catvod.spider.merge.FM.V.f(c0164g2);
                }

                @Override // com.github.catvod.spider.merge.FM.V.a
                public final String name() {
                    return "following-sibling";
                }
            }
