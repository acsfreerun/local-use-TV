            package com.github.catvod.spider.merge.FM.p023x;

            import com.github.catvod.spider.merge.FM.A.k;
            import com.github.catvod.spider.merge.FM.A.n;
            import com.github.catvod.spider.merge.FM.L.P;
            import com.github.catvod.spider.merge.FM.U.D;
            import com.github.catvod.spider.merge.FM.p024y.AbstractC0228m;
            import com.github.catvod.spider.merge.FM.p024y.C0216a;
            import com.github.catvod.spider.merge.FM.p024y.S;
            import com.github.catvod.spider.merge.FM.p024y.f0;
            import java.io.PrintStream;
            
            /* JADX INFO: loaded from: classes.dex */
            public class p {
                protected boolean a = false;
                protected int b = -1;
                protected k c;
                protected y d;
                protected int e;

                protected final void a(x xVar, k kVar) {
                    H h = xVar.e;
                    while (true) {
                        int iH = h.h(1);
                        if (iH == -1 || kVar.d(iH)) {
                            return;
                        }
                        xVar.j();
                        h = xVar.e;
                    }
                }

                protected final String b(String str) {
                    return "'" + str.replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t") + "'";
                }

                /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                protected final k c(x xVar) {
                    C0216a c0216a = ((S) xVar.b).a;
                    k kVar = new k(new int[0]);
                    for (D d = xVar.g; d != null; d = d.a) {
                        int i = d.b;
                        if (i < 0) {
                            break;
                        }
                        kVar.c(c0216a.e(((f0) ((AbstractC0228m) c0216a.a.get(i)).d(0)).c));
                    }
                    kVar.h();
                    return kVar;
                }

                protected final k d(x xVar) {
                    xVar.getClass();
                    return D.q.c(xVar.g(), xVar.g);
                }

                protected final String e(E e) {
                    if (e == null) {
                        return "<no token>";
                    }
                    String text = e.getText();
                    if (text == null) {
                        if (e.getType() == -1) {
                            text = "<EOF>";
                        } else {
                            StringBuilder sbB = P.b("<");
                            sbB.append(e.getType());
                            sbB.append(">");
                            text = sbB.toString();
                        }
                    }
                    return b(text);
                }

                public void f(x xVar, A a) {
                    k kVar;
                    if (this.b == xVar.e.i() && (kVar = this.c) != null && kVar.d(xVar.g())) {
                        xVar.j();
                    }
                    this.b = xVar.e.i();
                    if (this.c == null) {
                        this.c = new k(new int[0]);
                    }
                    this.c.a(xVar.g());
                    a(xVar, c(xVar));
                }

                /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                public E g(x xVar) {
                    String string;
                    E eK = k(xVar);
                    if (eK != null) {
                        xVar.j();
                        return eK;
                    }
                    boolean z = true;
                    if (!((S) xVar.b).a.f(((AbstractC0228m) ((S) xVar.b).a.a.get(xVar.g())).d(0).a, xVar.g).d(xVar.e.h(1))) {
                        z = false;
                    } else if (!this.a) {
                        this.a = true;
                        E eO = xVar.o();
                        k kVarD = d(xVar);
                        StringBuilder sbB = P.b("missing ");
                        sbB.append(kVarD.l(D.o));
                        sbB.append(" at ");
                        sbB.append(e(eO));
                        xVar.r(eO, sbB.toString(), null);
                    }
                    if (!z) {
                        if (this.d == null) {
                            throw new r(xVar);
                        }
                        throw new r(xVar, this.e, this.d);
                    }
                    E eO2 = xVar.o();
                    k kVarD2 = d(xVar);
                    int iE = !kVarD2.f() ? kVarD2.e() : 0;
                    if (iE == -1) {
                        string = "<missing EOF>";
                    } else {
                        StringBuilder sbB2 = P.b("<missing ");
                        sbB2.append(D.o.a(iE));
                        sbB2.append(">");
                        string = sbB2.toString();
                    }
                    String str = string;
                    E eG = xVar.e.g(-1);
                    if (eO2.getType() == -1 && eG != null) {
                        eO2 = eG;
                    }
                    return ((C0209e) xVar.e.b().c()).a(new n(eO2.b(), eO2.b().b()), iE, str, 0, -1, -1, eO2.getLine(), eO2.a());
                }

                public final void h(x xVar, A a) {
                    String strC;
                    if (this.a) {
                        return;
                    }
                    this.a = true;
                    if (a instanceof v) {
                        v vVar = (v) a;
                        H h = xVar.e;
                        if (h != null) {
                            strC = vVar.f().getType() == -1 ? "<EOF>" : h.c(vVar.f(), vVar.c());
                        } else {
                            strC = "<unknown input>";
                        }
                        StringBuilder sbB = P.b("no viable alternative at input ");
                        sbB.append(b(strC));
                        xVar.r(vVar.c(), sbB.toString(), vVar);
                        return;
                    }
                    if (a instanceof r) {
                        A a2 = (r) a;
                        StringBuilder sbB2 = P.b("mismatched input ");
                        sbB2.append(e(a2.c()));
                        sbB2.append(" expecting ");
                        k kVarA = a2.a();
                        ((D) xVar).getClass();
                        sbB2.append(kVarA.l(D.o));
                        xVar.r(a2.c(), sbB2.toString(), a2);
                        return;
                    }
                    if (!(a instanceof q)) {
                        PrintStream printStream = System.err;
                        StringBuilder sbB3 = P.b("unknown recognition error type: ");
                        sbB3.append(a.getClass().getName());
                        printStream.println(sbB3.toString());
                        xVar.r(a.c(), a.getMessage(), a);
                        return;
                    }
                    A a3 = (q) a;
                    ((D) xVar).getClass();
                    xVar.r(a3.c(), "rule " + D.n[xVar.g.e()] + " " + a3.getMessage(), a3);
                }

                public final void i() {
                    this.a = false;
                    this.c = null;
                    this.b = -1;
                }

                protected final void j(x xVar) {
                    if (this.a) {
                        return;
                    }
                    this.a = true;
                    E eO = xVar.o();
                    xVar.r(eO, "extraneous input " + e(eO) + " expecting " + d(xVar).l(D.o), null);
                }

                protected final E k(x xVar) {
                    if (!d(xVar).d(xVar.e.h(2))) {
                        return null;
                    }
                    j(xVar);
                    xVar.j();
                    E eO = xVar.o();
                    i();
                    return eO;
                }

                /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                public final void l(x xVar) {
                    AbstractC0228m abstractC0228m = (AbstractC0228m) ((S) xVar.b).a.a.get(xVar.g());
                    if (this.a) {
                        return;
                    }
                    int iH = xVar.e.h(1);
                    C0216a c0216a = D.q;
                    k kVarE = c0216a.e(abstractC0228m);
                    if (kVarE.d(iH)) {
                        this.d = null;
                        this.e = -1;
                        return;
                    }
                    if (kVarE.d(-2)) {
                        if (this.d == null) {
                            this.d = xVar.g;
                            this.e = xVar.g();
                            return;
                        }
                        return;
                    }
                    int iC = abstractC0228m.c();
                    if (iC != 3 && iC != 4 && iC != 5) {
                        switch (iC) {
                            case 9:
                            case 11:
                                j(xVar);
                                k kVarC = c0216a.c(xVar.g(), xVar.g);
                                k kVarC2 = c(xVar);
                                k kVar = new k(new int[0]);
                                kVar.c(kVarC);
                                kVar.c(kVarC2);
                                a(xVar, kVar);
                                return;
                            case 10:
                                break;
                            default:
                                return;
                        }
                    }
                    if (k(xVar) == null) {
                        throw new r(xVar);
                    }
                }
            }
