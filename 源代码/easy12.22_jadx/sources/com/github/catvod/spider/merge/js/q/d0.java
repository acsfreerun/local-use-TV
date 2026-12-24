            package com.github.catvod.spider.merge.js.q;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class d0 extends e0 {
                @Override // com.github.catvod.spider.merge.js.q.p
                public final int a() {
                    return this.a.a() * 3;
                }

                @Override // com.github.catvod.spider.merge.js.q.e0
                public final boolean g(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.w wVar) {
                    if (pVar == wVar) {
                        return false;
                    }
                    com.github.catvod.spider.merge.js.o.p pVar2 = wVar.a;
                    for (com.github.catvod.spider.merge.js.o.w wVarJ = pVar2 != null ? pVar2.j() : wVar; wVarJ != null && wVarJ != wVar; wVarJ = wVarJ.o()) {
                        if (h(pVar, wVarJ)) {
                            return true;
                        }
                    }
                    return false;
                }

                public final String toString() {
                    return String.format("%s ~ ", this.a);
                }
            }
