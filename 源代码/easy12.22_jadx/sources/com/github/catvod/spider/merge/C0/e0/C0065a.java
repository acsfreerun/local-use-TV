            package com.github.catvod.spider.merge.C0.e0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.e0.a, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final class C0065a implements O {
                private final com.github.catvod.spider.merge.C0.c0.l a;
                private final C0071g b;
                private final N c;

                C0065a(com.github.catvod.spider.merge.C0.c0.l lVar, C0071g c0071g, N n) {
                    this.a = lVar;
                    this.b = c0071g;
                    this.c = n;
                }

                @Override // com.github.catvod.spider.merge.C0.e0.O
                public final void a(com.github.catvod.spider.merge.C0.c0.r rVar, int i) {
                    if (rVar instanceof com.github.catvod.spider.merge.C0.c0.l) {
                        com.github.catvod.spider.merge.C0.c0.l lVar = (com.github.catvod.spider.merge.C0.c0.l) rVar;
                        if (this.c.a(this.a, lVar)) {
                            this.b.add(lVar);
                        }
                    }
                }

                @Override // com.github.catvod.spider.merge.C0.e0.O
                public final void b(com.github.catvod.spider.merge.C0.c0.r rVar, int i) {
                }
            }
