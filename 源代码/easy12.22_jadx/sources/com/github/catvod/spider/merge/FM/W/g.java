            package com.github.catvod.spider.merge.FM.W;

            import com.github.catvod.spider.merge.FM.A.p;
            import com.github.catvod.spider.merge.FM.M.C0164g;
            import java.util.Iterator;
            import java.util.LinkedList;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class g implements com.github.catvod.spider.merge.FM.V.a {
                @Override // com.github.catvod.spider.merge.FM.V.a
                public final com.github.catvod.spider.merge.FM.V.f a(C0164g c0164g) {
                    LinkedList linkedList = new LinkedList();
                    for (com.github.catvod.spider.merge.FM.K.m mVar : c0164g) {
                        Iterator<com.github.catvod.spider.merge.FM.K.m> it = mVar.l0().iterator();
                        while (it.hasNext()) {
                            C0164g c0164gA = p.a(it.next());
                            if (c0164gA != null) {
                                Iterator<com.github.catvod.spider.merge.FM.K.m> it2 = c0164gA.iterator();
                                while (it2.hasNext()) {
                                    linkedList.addAll(it2.next().Z());
                                }
                            }
                        }
                        C0164g c0164gA2 = p.a(mVar);
                        if (c0164gA2 != null) {
                            Iterator<com.github.catvod.spider.merge.FM.K.m> it3 = c0164gA2.iterator();
                            while (it3.hasNext()) {
                                linkedList.addAll(it3.next().Z());
                            }
                        }
                    }
                    return new com.github.catvod.spider.merge.FM.V.f(new C0164g(linkedList));
                }

                @Override // com.github.catvod.spider.merge.FM.V.a
                public final String name() {
                    return "following";
                }
            }
