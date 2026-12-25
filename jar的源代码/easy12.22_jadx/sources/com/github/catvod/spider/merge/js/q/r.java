            package com.github.catvod.spider.merge.js.q;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class r extends t {
                public final /* synthetic */ byte a = 1;
                public final Object b;

                public r(com.github.catvod.spider.merge.js.m.f fVar) {
                    this.b = fVar;
                }

                public r(String str) {
                    StringBuilder sbB = com.github.catvod.spider.merge.js.n.j.b();
                    com.github.catvod.spider.merge.js.n.j.a(sbB, str, false);
                    this.b = com.github.catvod.spider.merge.js.n.b.c(com.github.catvod.spider.merge.js.n.j.l(sbB));
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final int a() {
                    switch (this.a) {
                        case 0:
                            return 6;
                        default:
                            return 8;
                    }
                }

                @Override // com.github.catvod.spider.merge.js.q.t
                public final boolean g(com.github.catvod.spider.merge.js.o.w wVar) {
                    byte b = this.a;
                    Object obj = this.b;
                    switch (b) {
                        case 0:
                            return com.github.catvod.spider.merge.js.n.b.c(wVar.q()).contains((String) obj);
                        default:
                            return ((com.github.catvod.spider.merge.js.m.f) obj).b(wVar.q()).a();
                    }
                }

                public final String toString() {
                    byte b = this.a;
                    Object obj = this.b;
                    switch (b) {
                        case 0:
                            return ":contains(" + ((String) obj) + ")";
                        default:
                            return String.format(":matches(%s)", (com.github.catvod.spider.merge.js.m.f) obj);
                    }
                }
            }
