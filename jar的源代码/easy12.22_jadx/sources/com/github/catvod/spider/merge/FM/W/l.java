            package com.github.catvod.spider.merge.FM.W;

            import com.github.catvod.spider.merge.FM.M.C0164g;
            import java.util.LinkedList;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class l implements com.github.catvod.spider.merge.FM.V.a {
                @Override // com.github.catvod.spider.merge.FM.V.a
                public final com.github.catvod.spider.merge.FM.V.f a(C0164g c0164g) {
                    LinkedList linkedList = new LinkedList();
                    for (com.github.catvod.spider.merge.FM.K.m mVar : c0164g) {
                        if (mVar.n0() != null) {
                            linkedList.add(mVar.n0());
                        }
                    }
                    C0164g c0164g2 = new C0164g();
                    c0164g2.addAll(linkedList);
                    return new com.github.catvod.spider.merge.FM.V.f(c0164g2);
                }

                @Override // com.github.catvod.spider.merge.FM.V.a
                public final String name() {
                    return "preceding-sibling-one";
                }
            }
