            package com.github.catvod.spider.merge.FM.Y;

            import com.github.catvod.spider.merge.FM.C.h;
            import com.github.catvod.spider.merge.FM.K.m;
            import com.github.catvod.spider.merge.FM.M.C0164g;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class c implements com.github.catvod.spider.merge.FM.V.d {
                @Override // com.github.catvod.spider.merge.FM.V.d
                public final com.github.catvod.spider.merge.FM.V.f a(com.github.catvod.spider.merge.FM.V.e eVar) {
                    C0164g c0164g = new C0164g();
                    for (m mVar : eVar.a()) {
                        c0164g.addAll(mVar.V());
                        String strJ0 = mVar.j0();
                        if (h.d(strJ0)) {
                            m mVar2 = new m("");
                            mVar2.P(strJ0);
                            c0164g.add(mVar2);
                        }
                    }
                    return new com.github.catvod.spider.merge.FM.V.f(c0164g);
                }

                @Override // com.github.catvod.spider.merge.FM.V.d
                public final String name() {
                    return "node";
                }
            }
