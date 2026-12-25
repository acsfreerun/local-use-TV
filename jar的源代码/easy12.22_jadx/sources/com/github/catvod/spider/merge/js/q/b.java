            package com.github.catvod.spider.merge.js.q;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class b extends d {
                @Override // com.github.catvod.spider.merge.js.q.p
                public final boolean b(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.p pVar2) {
                    for (int i = 0; i < this.c; i++) {
                        if (!((p) this.b.get(i)).b(pVar, pVar2)) {
                            return false;
                        }
                    }
                    return true;
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final boolean c(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.v vVar) {
                    for (int i = 0; i < this.c; i++) {
                        if (!((p) this.b.get(i)).c(pVar, vVar)) {
                            return false;
                        }
                    }
                    return true;
                }

                public final String toString() {
                    return com.github.catvod.spider.merge.js.n.j.j(this.a, "");
                }
            }
