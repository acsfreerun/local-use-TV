            package com.github.catvod.spider.merge.js.q;

            import java.util.ArrayList;
            import java.util.NoSuchElementException;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class a0 extends e0 {
                public static final com.github.catvod.spider.merge.js.n.e e = new com.github.catvod.spider.merge.js.n.e(new com.github.catvod.spider.merge.js.n.c((byte) 7));
                public final boolean d;

                public a0(p pVar) {
                    super(pVar);
                    boolean z = false;
                    if (pVar instanceof d) {
                        ArrayList arrayList = ((d) pVar).a;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            p pVar2 = (p) obj;
                            if ((pVar2 instanceof d0) || (pVar2 instanceof c0)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    this.d = z;
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final int a() {
                    return this.a.a() * 10;
                }

                @Override // com.github.catvod.spider.merge.js.q.e0, com.github.catvod.spider.merge.js.q.p
                public final boolean b(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.p pVar2) {
                    boolean z = this.d;
                    p pVar3 = this.a;
                    if (z) {
                        com.github.catvod.spider.merge.js.o.p pVar4 = pVar2.a;
                        for (com.github.catvod.spider.merge.js.o.p pVarN = pVar4 != null ? pVar4.N() : pVar2; pVarN != null; pVarN = pVarN.n()) {
                            if (pVarN != pVar2 && pVar3.b(pVar2, pVarN)) {
                                return true;
                            }
                        }
                    }
                    com.github.catvod.spider.merge.js.n.e eVar = e;
                    com.github.catvod.spider.merge.js.o.x xVar = (com.github.catvod.spider.merge.js.o.x) eVar.c();
                    Class cls = xVar.f;
                    if (cls.isInstance(pVar2)) {
                        xVar.b = (com.github.catvod.spider.merge.js.o.w) cls.cast(pVar2);
                    }
                    xVar.c = pVar2;
                    xVar.d = pVar2;
                    xVar.a = pVar2;
                    xVar.e = pVar2.w();
                    while (xVar.hasNext()) {
                        try {
                            xVar.a();
                            com.github.catvod.spider.merge.js.o.w wVar = xVar.b;
                            if (wVar == null) {
                                throw new NoSuchElementException();
                            }
                            xVar.d = xVar.c;
                            xVar.c = wVar;
                            xVar.e = wVar.w();
                            xVar.b = null;
                            if (wVar != pVar2 && pVar3.d(pVar2, wVar)) {
                                eVar.e(xVar);
                                return true;
                            }
                        } catch (Throwable th) {
                            eVar.e(xVar);
                            throw th;
                        }
                    }
                    eVar.e(xVar);
                    return false;
                }

                public final String toString() {
                    return String.format(":has(%s)", this.a);
                }
            }
