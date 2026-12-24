            package com.github.catvod.spider.merge.js.q;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class z extends e0 {
                public final /* synthetic */ byte d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public /* synthetic */ z(p pVar, byte b) {
                    super(pVar);
                    this.d = b;
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final int a() {
                    switch (this.d) {
                        case 0:
                            return this.a.a() * 8;
                        case 1:
                            return this.a.a() + 2;
                        default:
                            return this.a.a() + 2;
                    }
                }

                @Override // com.github.catvod.spider.merge.js.q.e0
                public final boolean g(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.w wVar) {
                    switch (this.d) {
                        case 0:
                            if (pVar != wVar) {
                                for (com.github.catvod.spider.merge.js.o.p pVarW = wVar.w(); pVarW != null; pVarW = pVarW.a) {
                                    if (h(pVar, pVarW)) {
                                        return true;
                                    }
                                    if (pVarW != pVar) {
                                    }
                                }
                            }
                            return false;
                        case 1:
                            return this.a.d(pVar, wVar);
                        default:
                            return !h(pVar, wVar);
                    }
                }

                public final String toString() {
                    byte b = this.d;
                    p pVar = this.a;
                    switch (b) {
                        case 0:
                            return String.format("%s ", pVar);
                        case 1:
                            return String.format(":is(%s)", pVar);
                        default:
                            return String.format(":not(%s)", pVar);
                    }
                }
            }
