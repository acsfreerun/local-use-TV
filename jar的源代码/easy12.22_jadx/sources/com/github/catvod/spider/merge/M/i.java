            package com.github.catvod.spider.merge.M;

            import com.github.catvod.spider.merge.p038m.C0299d;
            import java.util.Iterator;
            import java.util.LinkedList;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class i implements com.github.catvod.spider.merge.L.a {
                @Override // com.github.catvod.spider.merge.L.a
                public final com.github.catvod.spider.merge.L.f a(com.github.catvod.spider.merge.I.c cVar) {
                    LinkedList linkedList = new LinkedList();
                    Iterator<com.github.catvod.spider.merge.G.i> it = cVar.iterator();
                    while (it.hasNext()) {
                        com.github.catvod.spider.merge.I.c cVarA = C0299d.a(it.next());
                        if (cVarA != null) {
                            linkedList.addAll(cVarA);
                        }
                    }
                    com.github.catvod.spider.merge.I.c cVar2 = new com.github.catvod.spider.merge.I.c();
                    cVar2.addAll(linkedList);
                    return new com.github.catvod.spider.merge.L.f(cVar2);
                }

                @Override // com.github.catvod.spider.merge.L.a
                public final String name() {
                    return "following-sibling";
                }
            }
