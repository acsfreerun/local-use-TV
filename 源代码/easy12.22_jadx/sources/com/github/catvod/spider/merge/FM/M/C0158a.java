            package com.github.catvod.spider.merge.FM.M;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.M.a, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final class C0158a implements O {
                private final com.github.catvod.spider.merge.FM.K.m a;
                private final C0164g b;
                private final N c;

                C0158a(com.github.catvod.spider.merge.FM.K.m mVar, C0164g c0164g, N n) {
                    this.a = mVar;
                    this.b = c0164g;
                    this.c = n;
                }

                @Override // com.github.catvod.spider.merge.FM.M.O
                public final void a(com.github.catvod.spider.merge.FM.K.s sVar, int i) {
                }

                @Override // com.github.catvod.spider.merge.FM.M.O
                public final void b(com.github.catvod.spider.merge.FM.K.s sVar, int i) {
                    if (sVar instanceof com.github.catvod.spider.merge.FM.K.m) {
                        com.github.catvod.spider.merge.FM.K.m mVar = (com.github.catvod.spider.merge.FM.K.m) sVar;
                        if (this.c.a(this.a, mVar)) {
                            this.b.add(mVar);
                        }
                    }
                }
            }
