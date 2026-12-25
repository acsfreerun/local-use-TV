            package com.github.catvod.spider.merge.FM.W;

            import com.github.catvod.spider.merge.FM.M.C0164g;
            import java.util.HashSet;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class f implements com.github.catvod.spider.merge.FM.V.a {
                @Override // com.github.catvod.spider.merge.FM.V.a
                public final com.github.catvod.spider.merge.FM.V.f a(C0164g c0164g) {
                    HashSet hashSet = new HashSet();
                    C0164g c0164g2 = new C0164g();
                    for (com.github.catvod.spider.merge.FM.K.m mVar : c0164g) {
                        C0164g c0164gZ = mVar.Z();
                        c0164gZ.remove(mVar);
                        hashSet.addAll(c0164gZ);
                    }
                    c0164g2.addAll(hashSet);
                    return new com.github.catvod.spider.merge.FM.V.f(c0164g2);
                }

                @Override // com.github.catvod.spider.merge.FM.V.a
                public final String name() {
                    return "descendant";
                }
            }
