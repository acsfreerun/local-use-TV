            package com.github.catvod.spider.merge.FM.W;

            import com.github.catvod.spider.merge.FM.M.C0164g;
            import java.util.LinkedList;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class a implements com.github.catvod.spider.merge.FM.V.a {
                @Override // com.github.catvod.spider.merge.FM.V.a
                public final com.github.catvod.spider.merge.FM.V.f a(C0164g c0164g) {
                    LinkedList linkedList = new LinkedList();
                    for (com.github.catvod.spider.merge.FM.K.m mVar : c0164g) {
                        linkedList.addAll(mVar.l0());
                        linkedList.add(mVar);
                    }
                    return new com.github.catvod.spider.merge.FM.V.f(new C0164g(linkedList));
                }

                @Override // com.github.catvod.spider.merge.FM.V.a
                public final String name() {
                    return "ancestor-or-self";
                }
            }
