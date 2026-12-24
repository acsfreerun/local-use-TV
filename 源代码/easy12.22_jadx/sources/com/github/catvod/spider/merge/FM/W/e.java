            package com.github.catvod.spider.merge.FM.W;

            import com.github.catvod.spider.merge.FM.M.C0164g;
            import java.util.HashSet;
            import java.util.Iterator;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class e implements com.github.catvod.spider.merge.FM.V.a {
                @Override // com.github.catvod.spider.merge.FM.V.a
                public final com.github.catvod.spider.merge.FM.V.f a(C0164g c0164g) {
                    HashSet hashSet = new HashSet();
                    C0164g c0164g2 = new C0164g();
                    Iterator<com.github.catvod.spider.merge.FM.K.m> it = c0164g.iterator();
                    while (it.hasNext()) {
                        hashSet.addAll(it.next().Z());
                    }
                    c0164g2.addAll(hashSet);
                    return new com.github.catvod.spider.merge.FM.V.f(c0164g2);
                }

                @Override // com.github.catvod.spider.merge.FM.V.a
                public final String name() {
                    return "descendant-or-self";
                }
            }
