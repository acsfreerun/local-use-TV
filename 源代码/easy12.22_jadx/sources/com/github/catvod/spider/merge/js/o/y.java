            package com.github.catvod.spider.merge.js.o;
            
            /* JADX INFO: loaded from: classes.dex */
            public class y implements com.github.catvod.spider.merge.js.q.u {
                public final w a;
                public final com.github.catvod.spider.merge.js.n.b b;
                public final h c;
                public boolean d;

                public y(w wVar, com.github.catvod.spider.merge.js.n.b bVar, h hVar) {
                    this.a = wVar;
                    this.b = bVar;
                    this.c = hVar;
                }

                public static boolean d(w wVar) {
                    return (wVar instanceof e0) && com.github.catvod.spider.merge.js.n.j.f(((e0) wVar).E());
                }

                /* JADX WARN: Code duplicated, block: B:8:0x001d A[PHI: r5
  0x001d: PHI (r5v3 int) = (r5v0 int), (r5v2 int), (r5v2 int) binds: [B:7:0x001b, B:29:0x0059, B:31:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // com.github.catvod.spider.merge.js.q.u
                public final void a(w wVar, int i) {
                    Class<?> cls = wVar.getClass();
                    h hVar = this.c;
                    com.github.catvod.spider.merge.js.n.b bVar = this.b;
                    if (cls != e0.class) {
                        if (!(wVar instanceof p)) {
                            w wVar2 = (v) wVar;
                            if (f(wVar2)) {
                                c(i);
                            }
                            wVar2.u(bVar, hVar);
                            return;
                        }
                        p pVar = (p) wVar;
                        if (f(pVar)) {
                            c(i);
                        }
                        pVar.u(bVar, hVar);
                        if (pVar.d.c(64)) {
                            this.d = true;
                            return;
                        }
                        return;
                    }
                    e0 e0Var = (e0) wVar;
                    int i2 = 0;
                    if (!this.d) {
                        int i3 = 4;
                        if (e(e0Var.a)) {
                            w wVarX = e0Var.x();
                            w wVarO = e0Var.o();
                            if ((!(wVarX instanceof p) || e(wVarX)) && (wVarX == null || (!(wVarX instanceof e0) && f(wVarX)))) {
                                i3 = 12;
                            }
                            if (wVarO != null && ((wVarO instanceof e0) || !f(wVarO))) {
                                while (d(wVarO)) {
                                    wVarO = wVarO.o();
                                }
                                if (!(wVarO instanceof e0) || !com.github.catvod.spider.merge.js.n.j.i(((v) wVarO).E().codePointAt(0))) {
                                    i2 = i3;
                                }
                            }
                            i2 = i3 | 16;
                        } else {
                            i2 = i3;
                        }
                        if (!com.github.catvod.spider.merge.js.n.j.f(e0Var.E()) && e(e0Var.a) && f(e0Var)) {
                            c(i);
                        }
                    }
                    s.c(bVar, e0Var.E(), hVar, i2 | 1);
                }

                @Override // com.github.catvod.spider.merge.js.q.u
                public final void b(w wVar, int i) {
                    if (wVar instanceof p) {
                        p pVar = (p) wVar;
                        w wVarJ = pVar.j();
                        while (d(wVarJ)) {
                            wVarJ = wVarJ.o();
                        }
                        if (f(wVarJ)) {
                            c(i);
                        }
                        pVar.P(this.b, this.c);
                        if (this.d && pVar.d.c(64)) {
                            for (p pVar2 = pVar.a; pVar2 != null; pVar2 = pVar2.a) {
                                if ((pVar2.d.d & 64) != 0) {
                                    return;
                                }
                            }
                            this.d = false;
                        }
                    }
                }

                public final void c(int i) {
                    String strValueOf;
                    com.github.catvod.spider.merge.js.n.b bVarA = this.b.a('\n');
                    String[] strArr = com.github.catvod.spider.merge.js.n.j.a;
                    com.github.catvod.spider.merge.js.m.g.a("width must be >= 0", i >= 0);
                    int iMin = Math.min(i, 30);
                    String[] strArr2 = com.github.catvod.spider.merge.js.n.j.a;
                    if (iMin < 21) {
                        strValueOf = strArr2[iMin];
                    } else {
                        char[] cArr = new char[iMin];
                        for (int i2 = 0; i2 < iMin; i2++) {
                            cArr[i2] = ' ';
                        }
                        strValueOf = String.valueOf(cArr);
                    }
                    bVarA.b(strValueOf);
                }

                public boolean e(w wVar) {
                    if (wVar != null && (wVar instanceof p)) {
                        p pVar = (p) wVar;
                        if (!pVar.m("br") && !pVar.O()) {
                            if ((pVar.d.d & 1) == 0) {
                                if (!(pVar.a instanceof i)) {
                                    p pVarN = pVar.N();
                                    for (int i = 0; i < 5 && pVarN != null; i++) {
                                        if (!pVarN.O() && (pVarN.d.d & 1) != 0) {
                                            pVarN = pVarN.n();
                                        }
                                    }
                                }
                            }
                        }
                        return true;
                    }
                    return false;
                }

                public boolean f(w wVar) {
                    if (wVar != null && wVar != this.a && !this.d && !d(wVar)) {
                        if (e(wVar)) {
                            return true;
                        }
                        w wVarX = wVar.x();
                        while (d(wVarX)) {
                            wVarX = wVarX.x();
                        }
                        if (e(wVarX)) {
                            return true;
                        }
                        p pVar = wVar.a;
                        if (e(pVar) && !pVar.d.c(8)) {
                            w wVarJ = pVar.j();
                            for (int i = 0; i < 5 && wVarJ != null; i++) {
                                if (!(wVarJ instanceof e0)) {
                                    if (wVarX == null) {
                                        return true;
                                    }
                                    if ((wVarX instanceof e0) || (!e(wVarX) && (wVarX instanceof p))) {
                                        break;
                                    }
                                    return true;
                                }
                                wVarJ = wVarJ.o();
                            }
                        }
                    }
                    return false;
                }
            }
