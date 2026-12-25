            package com.github.catvod.spider.merge.js.q;
            
            /* JADX INFO: loaded from: classes.dex */
            public class n extends p {
                public final int a;
                public final int b;
                public final /* synthetic */ byte c;

                public n(int i, int i2, byte b) {
                    this.c = b;
                    this.a = i;
                    this.b = i2;
                }

                /* JADX WARN: Code duplicated, block: B:11:0x0015  */
                /* JADX WARN: Code duplicated, block: B:47:0x0091 A[RETURN] */
                @Override // com.github.catvod.spider.merge.js.q.p
                public final boolean b(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.p pVar2) {
                    int iL;
                    com.github.catvod.spider.merge.js.o.p pVar3 = pVar2.a;
                    if (pVar3 != null && !(pVar3 instanceof com.github.catvod.spider.merge.js.o.i)) {
                        switch (this.c) {
                            case 0:
                                iL = pVar2.L() + 1;
                                break;
                            case 1:
                                com.github.catvod.spider.merge.js.o.p pVar4 = pVar2.a;
                                if (pVar4 == null) {
                                    iL = 0;
                                } else {
                                    iL = (pVar4.e.size() == 0 ? 0 : pVar4.I().size()) - pVar2.L();
                                }
                                break;
                            case 2:
                                if (pVar2.a == null) {
                                    iL = 0;
                                } else {
                                    int i = 0;
                                    for (com.github.catvod.spider.merge.js.o.p pVarN = pVar2; pVarN != null; pVarN = pVarN.n()) {
                                        if (pVarN.d.c.equals(pVar2.d.c)) {
                                            i++;
                                        }
                                    }
                                    iL = i;
                                }
                                break;
                            default:
                                com.github.catvod.spider.merge.js.o.p pVar5 = pVar2.a;
                                if (pVar5 == null) {
                                    iL = 0;
                                } else {
                                    int size = pVar5.e.size();
                                    iL = 0;
                                    for (int i2 = 0; i2 < size; i2++) {
                                        com.github.catvod.spider.merge.js.o.w wVarE = pVar5.e(i2);
                                        if (wVarE.r().equals(pVar2.d.c)) {
                                            iL++;
                                        }
                                        if (wVarE == pVar2) {
                                        }
                                    }
                                }
                                break;
                        }
                        int i3 = this.a;
                        int i4 = this.b;
                        if (i3 != 0) {
                            int i5 = iL - i4;
                            if (i5 * i3 >= 0 && i5 % i3 == 0) {
                                return true;
                            }
                        } else if (iL == i4) {
                            return true;
                        }
                    }
                    return false;
                }

                public String toString() {
                    String str;
                    String str2;
                    int i = this.b;
                    int i2 = this.a;
                    if (i2 == 0) {
                        str = ":%s(%3$d)";
                    } else {
                        str = i == 0 ? ":%s(%2$dn)" : ":%s(%2$dn%3$+d)";
                    }
                    switch (this.c) {
                        case 0:
                            str2 = "nth-child";
                            break;
                        case 1:
                            str2 = "nth-last-child";
                            break;
                        case 2:
                            str2 = "nth-last-of-type";
                            break;
                        default:
                            str2 = "nth-of-type";
                            break;
                    }
                    return String.format(str, str2, Integer.valueOf(i2), Integer.valueOf(i));
                }
            }
