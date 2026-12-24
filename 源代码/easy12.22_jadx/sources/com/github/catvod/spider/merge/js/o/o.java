            package com.github.catvod.spider.merge.js.o;

            import java.util.concurrent.atomic.AtomicBoolean;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class o implements com.github.catvod.spider.merge.js.q.u {
                public final StringBuilder a;

                public o(StringBuilder sb) {
                    this.a = sb;
                }

                @Override // com.github.catvod.spider.merge.js.q.u
                public final void a(w wVar, int i) {
                    char c;
                    boolean z = wVar instanceof e0;
                    StringBuilder sb = this.a;
                    if (z) {
                        p.G(sb, (e0) wVar);
                        return;
                    }
                    if (wVar instanceof p) {
                        p pVar = (p) wVar;
                        if (sb.length() > 0) {
                            if (!pVar.O() && !pVar.m("br")) {
                                if (!pVar.d.c(1024) || pVar.e.size() <= 0) {
                                    return;
                                }
                                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                                w wVarE = pVar;
                                int i2 = 0;
                                while (wVarE != null) {
                                    char c2 = 1;
                                    if (!(wVarE instanceof e0) || com.github.catvod.spider.merge.js.n.j.f(((e0) wVarE).E())) {
                                        c = 1;
                                    } else {
                                        atomicBoolean.set(true);
                                        c = 5;
                                    }
                                    if (c == 5) {
                                        break;
                                    }
                                    if (c != 1 || wVarE.f() <= 0) {
                                        while (wVarE.o() == null && i2 > 0) {
                                            if (c == 1 || c == 2) {
                                                c = 1;
                                            }
                                            p pVar2 = wVarE.a;
                                            i2--;
                                            if (c == 4) {
                                                wVarE.y();
                                            }
                                            c = 1;
                                            wVarE = pVar2;
                                        }
                                        if (c != 1 && c != 2) {
                                            c2 = c;
                                        }
                                        if (wVarE == pVar) {
                                            break;
                                        }
                                        w wVarO = wVarE.o();
                                        if (c2 == 4) {
                                            wVarE.y();
                                        }
                                        wVarE = wVarO;
                                    } else {
                                        wVarE = wVarE.e(0);
                                        i2++;
                                    }
                                }
                                if (!atomicBoolean.get()) {
                                    return;
                                }
                            }
                            if (e0.H(sb)) {
                                return;
                            }
                            sb.append(' ');
                        }
                    }
                }

                @Override // com.github.catvod.spider.merge.js.q.u
                public final void b(w wVar, int i) {
                    if (wVar instanceof p) {
                        p pVar = (p) wVar;
                        com.github.catvod.spider.merge.js.p.e0 e0Var = pVar.d;
                        w wVarO = wVar.o();
                        if (!e0Var.c(1024) && (e0Var.d & 4) == 0) {
                            for (int i2 = 0; i2 < pVar.e.size(); i2++) {
                                w wVarE = pVar.e(i2);
                                if (!(wVarE instanceof p) || !((p) wVarE).O()) {
                                }
                            }
                            return;
                        }
                        if ((wVarO instanceof e0) || ((wVarO instanceof p) && (((p) wVarO).d.d & 4) == 0)) {
                            StringBuilder sb = this.a;
                            if (e0.H(sb)) {
                                return;
                            }
                            sb.append(' ');
                        }
                    }
                }
            }
