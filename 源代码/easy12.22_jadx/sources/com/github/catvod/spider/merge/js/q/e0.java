            package com.github.catvod.spider.merge.js.q;

            import java.util.Map;
            import java.util.function.Function;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class e0 extends p {
                public final p a;
                public boolean b;
                public final com.github.catvod.spider.merge.js.o.q c = new com.github.catvod.spider.merge.js.o.q(new com.github.catvod.spider.merge.js.n.c((byte) 6), (byte) 1);

                public e0(p pVar) {
                    this.a = pVar;
                    this.b = pVar.f();
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public boolean b(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.p pVar2) {
                    return g(pVar, pVar2);
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final boolean c(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.v vVar) {
                    return g(pVar, vVar);
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public void e() {
                    this.c.remove();
                    this.a.e();
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final boolean f() {
                    return this.b;
                }

                public boolean g(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.w wVar) {
                    return false;
                }

                public final boolean h(final com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.w wVar) {
                    return ((Boolean) ((Map) ((Map) this.c.get()).computeIfAbsent(pVar, new com.github.catvod.spider.merge.js.j.b((byte) 10))).computeIfAbsent(wVar, new Function() { // from class: com.github.catvod.spider.merge.js.q.y
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return Boolean.valueOf(this.a.a.d(pVar, (com.github.catvod.spider.merge.js.o.w) obj));
                        }
                    })).booleanValue();
                }
            }
