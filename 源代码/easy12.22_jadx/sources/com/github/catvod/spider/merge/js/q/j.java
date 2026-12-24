            package com.github.catvod.spider.merge.js.q;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class j extends p {
                public final String a;
                public final com.github.catvod.spider.merge.js.m.f b;

                public j(String str, com.github.catvod.spider.merge.js.m.f fVar) {
                    this.a = com.github.catvod.spider.merge.js.n.b.d(str);
                    this.b = fVar;
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final int a() {
                    return 8;
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final boolean b(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.p pVar2) {
                    String str = this.a;
                    return pVar2.k(str) && this.b.b(pVar2.b(str)).a();
                }

                public final String toString() {
                    return "[" + this.a + "~=" + this.b.toString() + "]";
                }
            }
