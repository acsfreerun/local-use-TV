            package com.github.catvod.spider.merge.js.q;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class o extends p {
                public final /* synthetic */ byte a;
                public final com.github.catvod.spider.merge.js.m.f b;

                public /* synthetic */ o(com.github.catvod.spider.merge.js.m.f fVar, byte b) {
                    this.a = b;
                    this.b = fVar;
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final int a() {
                    switch (this.a) {
                        case 0:
                            return 8;
                        case 1:
                            return 7;
                        case 2:
                            return 7;
                        default:
                            return 8;
                    }
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final boolean b(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.p pVar2) {
                    byte b = this.a;
                    com.github.catvod.spider.merge.js.m.f fVar = this.b;
                    switch (b) {
                        case 0:
                            return fVar.b(pVar2.R()).a();
                        case 1:
                            return fVar.b(pVar2.Q()).a();
                        case 2:
                            return fVar.b((String) pVar2.e.stream().map(new com.github.catvod.spider.merge.js.j.b((byte) 4)).collect(com.github.catvod.spider.merge.js.n.j.k(""))).a();
                        default:
                            pVar2.getClass();
                            return fVar.b((String) com.github.catvod.spider.merge.js.m.g.i(pVar2, com.github.catvod.spider.merge.js.o.w.class).map(new com.github.catvod.spider.merge.js.j.b((byte) 4)).collect(com.github.catvod.spider.merge.js.n.j.k(""))).a();
                    }
                }

                public final String toString() {
                    byte b = this.a;
                    com.github.catvod.spider.merge.js.m.f fVar = this.b;
                    switch (b) {
                        case 0:
                            return String.format(":matches(%s)", fVar);
                        case 1:
                            return String.format(":matchesOwn(%s)", fVar);
                        case 2:
                            return String.format(":matchesWholeOwnText(%s)", fVar);
                        default:
                            return String.format(":matchesWholeText(%s)", fVar);
                    }
                }
            }
