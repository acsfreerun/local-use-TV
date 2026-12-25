            package com.github.catvod.spider.merge.js.p;

            import java.util.ArrayList;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum r extends a0 {
                public r() {
                    super("ForeignContent", 22);
                }

                public static boolean e(r0 r0Var, c cVar) {
                    while (!cVar.e.isEmpty()) {
                        com.github.catvod.spider.merge.js.o.p pVarH = cVar.h();
                        if (!"http://www.w3.org/1999/xhtml".equals(pVarH.d.a)) {
                            e0 e0Var = pVarH.d;
                            if (("http://www.w3.org/1998/Math/MathML".equals(e0Var.a) && com.github.catvod.spider.merge.js.n.j.d(e0Var.c, c.y)) || c.B(pVarH)) {
                                break;
                            }
                            cVar.E();
                        } else {
                            break;
                        }
                    }
                    return cVar.m.d(r0Var, cVar);
                }

                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(r0 r0Var, c cVar) {
                    com.github.catvod.spider.merge.js.o.c cVar2;
                    com.github.catvod.spider.merge.js.o.c cVar3;
                    com.github.catvod.spider.merge.js.o.c cVar4;
                    ArrayList arrayList = cVar.e;
                    int iA = com.github.catvod.spider.merge.js.o.g.a(r0Var.a);
                    if (iA == 0) {
                        cVar.l(this);
                        return true;
                    }
                    if (iA == 1) {
                        n0 n0Var = (n0) r0Var;
                        if (com.github.catvod.spider.merge.js.n.j.c(n0Var.e, b.T)) {
                            return e(r0Var, cVar);
                        }
                        if (n0Var.e.equals("font") && (((cVar2 = n0Var.g) != null && cVar2.h("color") != -1) || (((cVar3 = n0Var.g) != null && cVar3.h("face") != -1) || ((cVar4 = n0Var.g) != null && cVar4.h("size") != -1)))) {
                            return e(r0Var, cVar);
                        }
                        String str = cVar.h().d.a;
                        cVar.z(n0Var, str);
                        l3 l3VarH = cVar.h.d(n0Var.d.g(), n0Var.e, str, cVar.g.a).h();
                        if (l3VarH != null) {
                            boolean zEquals = n0Var.e.equals("script");
                            t0 t0Var = cVar.c;
                            if (zEquals) {
                                t0Var.m(l3.f);
                                return true;
                            }
                            t0Var.m(l3VarH);
                        }
                    } else if (iA == 2) {
                        m0 m0Var = (m0) r0Var;
                        if (m0Var.e.equals("br") || m0Var.e.equals("p")) {
                            return e(r0Var, cVar);
                        }
                        if (m0Var.e.equals("script") && cVar.i("script", "http://www.w3.org/2000/svg")) {
                            cVar.E();
                            return true;
                        }
                        if (arrayList.isEmpty()) {
                            throw new IllegalStateException("Stack unexpectedly empty");
                        }
                        int size = arrayList.size() - 1;
                        com.github.catvod.spider.merge.js.o.p pVar = (com.github.catvod.spider.merge.js.o.p) arrayList.get(size);
                        if (!pVar.m(m0Var.e)) {
                            cVar.l(this);
                        }
                        while (size != 0) {
                            if (pVar.m(m0Var.e)) {
                                String str2 = pVar.d.c;
                                for (int size2 = arrayList.size() - 1; size2 >= 0 && !cVar.E().m(str2); size2--) {
                                }
                                break;
                            }
                            size--;
                            pVar = (com.github.catvod.spider.merge.js.o.p) arrayList.get(size);
                            if (pVar.d.a.equals("http://www.w3.org/1999/xhtml")) {
                                return cVar.m.d(r0Var, cVar);
                            }
                        }
                    } else {
                        if (iA == 3) {
                            cVar.v((j0) r0Var);
                            return true;
                        }
                        if (iA == 4) {
                            i0 i0Var = (i0) r0Var;
                            if (a0.b(i0Var)) {
                                cVar.t(i0Var, false);
                                return true;
                            }
                            cVar.t(i0Var, true);
                            cVar.w = false;
                            return true;
                        }
                        if (iA != 6) {
                            throw new IllegalStateException("Unexpected state: ".concat(p0.a(r0Var.a)));
                        }
                    }
                    return true;
                }
            }
