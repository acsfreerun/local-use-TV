            package com.github.catvod.spider.merge.js.q;

            import java.util.function.Predicate;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class f implements Predicate {
                public final /* synthetic */ byte a;
                public final /* synthetic */ p b;
                public final /* synthetic */ com.github.catvod.spider.merge.js.o.p c;

                public /* synthetic */ f(p pVar, com.github.catvod.spider.merge.js.o.p pVar2, byte b) {
                    this.a = b;
                    this.b = pVar;
                    this.c = pVar2;
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    byte b = this.a;
                    com.github.catvod.spider.merge.js.o.p pVar = this.c;
                    p pVar2 = this.b;
                    switch (b) {
                        case 0:
                            return pVar2.d((com.github.catvod.spider.merge.js.o.i) pVar, (com.github.catvod.spider.merge.js.o.w) obj);
                        default:
                            return pVar2.b(pVar, (com.github.catvod.spider.merge.js.o.p) obj);
                    }
                }
            }
