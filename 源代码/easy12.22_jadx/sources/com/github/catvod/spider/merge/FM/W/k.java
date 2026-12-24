            package com.github.catvod.spider.merge.FM.W;

            import com.github.catvod.spider.merge.FM.A.p;
            import com.github.catvod.spider.merge.FM.M.C0164g;
            import java.util.Iterator;
            import java.util.LinkedList;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class k implements com.github.catvod.spider.merge.FM.V.a {
                @Override // com.github.catvod.spider.merge.FM.V.a
                public final com.github.catvod.spider.merge.FM.V.f a(C0164g c0164g) {
                    C0164g c0164g2 = new C0164g();
                    LinkedList linkedList = new LinkedList();
                    for (com.github.catvod.spider.merge.FM.K.m mVar : c0164g) {
                        Iterator<com.github.catvod.spider.merge.FM.K.m> it = mVar.l0().iterator();
                        while (it.hasNext()) {
                            C0164g c0164gD = p.d(it.next());
                            if (c0164gD != null) {
                                linkedList.addAll(c0164gD);
                            }
                        }
                        C0164g c0164gD2 = p.d(mVar);
                        if (c0164gD2 != null) {
                            linkedList.addAll(c0164gD2);
                        }
                    }
                    c0164g2.addAll(linkedList);
                    return new com.github.catvod.spider.merge.FM.V.f(c0164g2);
                }

                @Override // com.github.catvod.spider.merge.FM.V.a
                public final String name() {
                    return "preceding";
                }
            }
