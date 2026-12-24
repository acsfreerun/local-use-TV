            package com.github.catvod.spider.merge.js.q;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class c0 extends e0 {
                @Override // com.github.catvod.spider.merge.js.q.p
                public final int a() {
                    return this.a.a() + 2;
                }

                @Override // com.github.catvod.spider.merge.js.q.e0
                public final boolean g(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.w wVar) {
                    com.github.catvod.spider.merge.js.o.w wVarX;
                    if (pVar == wVar) {
                        return false;
                    }
                    if (!this.b) {
                        wVar.getClass();
                        while (true) {
                            wVar = wVar.x();
                            if (wVar == null) {
                                wVarX = null;
                                break;
                            }
                            if (wVar instanceof com.github.catvod.spider.merge.js.o.p) {
                                wVarX = (com.github.catvod.spider.merge.js.o.p) wVar;
                                break;
                            }
                        }
                    } else {
                        wVarX = wVar.x();
                    }
                    return wVarX != null && h(pVar, wVarX);
                }

                public final String toString() {
                    return String.format("%s + ", this.a);
                }
            }
