            package com.github.catvod.spider.merge.js.q;

            import com.github.catvod.spider.merge.js.p.g0;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class g extends p {
                public static boolean b;
                public final /* synthetic */ byte a;

                public /* synthetic */ g(byte b2) {
                    this.a = b2;
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public int a() {
                    switch (this.a) {
                        case 0:
                            return 10;
                        case 6:
                            return 1;
                        case 7:
                            return -1;
                        case 8:
                            return 1;
                        default:
                            return super.a();
                    }
                }

                /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:35:0x0084  */
                /* JADX WARN: Code duplicated, block: B:65:0x00e9  */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.github.catvod.spider.merge.js.q.p
                public final boolean b(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.p pVar2) {
                    e eVar;
                    com.github.catvod.spider.merge.js.o.p pVar3 = null;
                    switch (this.a) {
                        case 0:
                            return true;
                        case 1:
                            for (com.github.catvod.spider.merge.js.o.w wVarJ = pVar2.j(); wVarJ != null; wVarJ = wVarJ.o()) {
                                if (wVarJ instanceof com.github.catvod.spider.merge.js.o.e0) {
                                    if (!com.github.catvod.spider.merge.js.n.j.f(((com.github.catvod.spider.merge.js.o.e0) wVarJ).E())) {
                                        return false;
                                    }
                                } else if (!(wVarJ instanceof com.github.catvod.spider.merge.js.o.e) && !(wVarJ instanceof com.github.catvod.spider.merge.js.o.j)) {
                                    return false;
                                }
                            }
                            return true;
                        case 2:
                            com.github.catvod.spider.merge.js.o.p pVar4 = pVar2.a;
                            return (pVar4 == null || (pVar4 instanceof com.github.catvod.spider.merge.js.o.i) || pVar2 != pVar4.N()) ? false : true;
                        case 3:
                            com.github.catvod.spider.merge.js.o.p pVar5 = pVar2.a;
                            if (pVar5 == null || (pVar5 instanceof com.github.catvod.spider.merge.js.o.i)) {
                                return false;
                            }
                            for (int size = pVar5.e.size() - 1; size >= 0; size--) {
                                com.github.catvod.spider.merge.js.o.w wVar = (com.github.catvod.spider.merge.js.o.w) pVar5.e.get(size);
                                if (wVar instanceof com.github.catvod.spider.merge.js.o.p) {
                                    pVar3 = (com.github.catvod.spider.merge.js.o.p) wVar;
                                    if (pVar2 == pVar3) {
                                        return true;
                                    }
                                    return false;
                                }
                            }
                            if (pVar2 == pVar3) {
                                return true;
                            }
                            return false;
                        case 4:
                            com.github.catvod.spider.merge.js.o.p pVar6 = pVar2.a;
                            if (pVar6 == null || (pVar6 instanceof com.github.catvod.spider.merge.js.o.i)) {
                                return false;
                            }
                            if (pVar6 == null) {
                                eVar = new e(0);
                            } else {
                                List<com.github.catvod.spider.merge.js.o.p> listI = pVar6.I();
                                e eVar2 = new e(listI.size() - 1);
                                for (com.github.catvod.spider.merge.js.o.p pVar7 : listI) {
                                    if (pVar7 != pVar2) {
                                        eVar2.add(pVar7);
                                    }
                                }
                                eVar = eVar2;
                            }
                            return eVar.isEmpty();
                        case 5:
                            com.github.catvod.spider.merge.js.o.p pVar8 = pVar2.a;
                            if (pVar8 == null || (pVar8 instanceof com.github.catvod.spider.merge.js.o.i)) {
                                return false;
                            }
                            int i = 0;
                            for (com.github.catvod.spider.merge.js.o.p pVarN = pVar8.N(); pVarN != null; pVarN = pVarN.n()) {
                                if (pVarN.d.c.equals(pVar2.d.c)) {
                                    i++;
                                }
                                if (i > 1) {
                                    if (i == 1) {
                                        return true;
                                    }
                                    return false;
                                }
                            }
                            if (i == 1) {
                                return true;
                            }
                            return false;
                        case 6:
                            if (pVar instanceof com.github.catvod.spider.merge.js.o.i) {
                                pVar = pVar.N();
                            }
                            return pVar2 == pVar;
                        case 7:
                            if (pVar2 instanceof com.github.catvod.spider.merge.js.o.z) {
                                return true;
                            }
                            for (com.github.catvod.spider.merge.js.o.w wVar2 : pVar2.M(com.github.catvod.spider.merge.js.o.e0.class)) {
                                com.github.catvod.spider.merge.js.p.e0 e0Var = pVar2.d;
                                com.github.catvod.spider.merge.js.o.z zVar = new com.github.catvod.spider.merge.js.o.z(new g0(g0.d, null).d(e0Var.b, null, e0Var.a, true), pVar2.d(), pVar2.c());
                                wVar2.A(zVar);
                                zVar.E(wVar2);
                            }
                            return false;
                        default:
                            return pVar == pVar2;
                    }
                }

                public final String toString() {
                    switch (this.a) {
                        case 0:
                            return "*";
                        case 1:
                            return ":empty";
                        case 2:
                            return ":first-child";
                        case 3:
                            return ":last-child";
                        case 4:
                            return ":only-child";
                        case 5:
                            return ":only-of-type";
                        case 6:
                            return ":root";
                        case 7:
                            return ":matchText";
                        default:
                            return ">";
                    }
                }
            }
