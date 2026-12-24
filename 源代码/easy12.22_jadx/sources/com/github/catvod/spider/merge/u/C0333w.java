            package com.github.catvod.spider.merge.u;

            import com.github.catvod.spider.merge.t.InterfaceC0309d;
            import java.util.Iterator;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.u.w, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0333w extends AbstractC0319h {
                protected final com.github.catvod.spider.merge.t.q d;
                protected int e;
                protected int f;
                protected int g;
                public final com.github.catvod.spider.merge.v.b[] h;
                protected int i;
                protected final a j;

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.u.w$a */
                protected static class a {
                    protected int a = -1;
                    protected int b = 0;
                    protected int c = -1;
                    protected com.github.catvod.spider.merge.v.d d;

                    protected a() {
                    }
                }

                public C0333w(com.github.catvod.spider.merge.t.q qVar, C0312a c0312a, com.github.catvod.spider.merge.v.b[] bVarArr, T t) {
                    super(c0312a, t);
                    this.e = -1;
                    this.f = 1;
                    this.g = 0;
                    this.i = 0;
                    this.j = new a();
                    this.h = bVarArr;
                    this.d = qVar;
                }

                @Override // com.github.catvod.spider.merge.u.AbstractC0319h
                public final void a() {
                    a aVar = this.j;
                    aVar.a = -1;
                    aVar.b = 0;
                    aVar.c = -1;
                    aVar.d = null;
                    this.e = -1;
                    this.f = 1;
                    this.g = 0;
                    this.i = 0;
                }

                protected final void b(com.github.catvod.spider.merge.v.d dVar, int i, com.github.catvod.spider.merge.v.d dVar2) {
                    if (i < 0 || i > 127) {
                        return;
                    }
                    synchronized (dVar) {
                        if (dVar.c == null) {
                            dVar.c = new com.github.catvod.spider.merge.v.d[128];
                        }
                        dVar.c[i + 0] = dVar2;
                    }
                }

                /* JADX WARN: Type inference failed for: r5v0, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.v.d, com.github.catvod.spider.merge.v.d>] */
                /* JADX WARN: Type inference failed for: r5v3, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.v.d, com.github.catvod.spider.merge.v.d>] */
                /* JADX WARN: Type inference failed for: r7v2, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.v.d, com.github.catvod.spider.merge.v.d>] */
                protected final com.github.catvod.spider.merge.v.d c(C0314c c0314c) {
                    C0313b next;
                    com.github.catvod.spider.merge.v.d dVar = new com.github.catvod.spider.merge.v.d(c0314c);
                    Iterator<C0313b> it = c0314c.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!(next.a instanceof Z));
                    if (next != null) {
                        dVar.d = true;
                        dVar.f = ((C0332v) next).e();
                        dVar.e = this.a.g[next.a.c];
                    }
                    com.github.catvod.spider.merge.v.b bVar = this.h[this.i];
                    synchronized (bVar.a) {
                        com.github.catvod.spider.merge.v.d dVar2 = (com.github.catvod.spider.merge.v.d) bVar.a.get(dVar);
                        if (dVar2 != null) {
                            return dVar2;
                        }
                        dVar.a = bVar.a.size();
                        c0314c.a = true;
                        c0314c.b = null;
                        dVar.b = c0314c;
                        bVar.a.put(dVar, dVar);
                        return dVar;
                    }
                }

                /* JADX WARN: Code duplicated, block: B:72:0x0152  */
                /* JADX WARN: Code duplicated, block: B:85:0x0160 A[SYNTHETIC] */
                /* JADX WARN: Type inference failed for: r2v26, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                protected final boolean d(InterfaceC0309d interfaceC0309d, C0332v c0332v, C0314c c0314c, boolean z, boolean z2, boolean z3) {
                    C0332v c0332v2;
                    C0332v c0332v3;
                    AbstractC0320i abstractC0320i = c0332v.a;
                    boolean z4 = true;
                    if (abstractC0320i instanceof Z) {
                        S s = c0332v.c;
                        if (s == null || s.e()) {
                            S s2 = c0332v.c;
                            if (s2 == null || s2.f()) {
                                c0314c.a(c0332v, null);
                                return true;
                            }
                            c0314c.a(new C0332v(c0332v, c0332v.a, S.b), null);
                        } else {
                            z4 = z;
                        }
                        S s3 = c0332v.c;
                        if (s3 == null || s3.f()) {
                            return z4;
                        }
                        boolean zD = z4;
                        for (int i = 0; i < c0332v.c.h(); i++) {
                            if (c0332v.c.d(i) != Integer.MAX_VALUE) {
                                zD = d(interfaceC0309d, new C0332v(c0332v, (AbstractC0320i) this.a.a.get(c0332v.c.d(i)), c0332v.c.c(i)), c0314c, zD, z2, z3);
                            }
                        }
                        return zD;
                    }
                    if (!abstractC0320i.d && (!z || !c0332v.f())) {
                        c0314c.a(c0332v, null);
                    }
                    AbstractC0320i abstractC0320i2 = c0332v.a;
                    boolean zD2 = z;
                    for (int i2 = 0; i2 < abstractC0320i2.b(); i2++) {
                        i0 i0VarD = abstractC0320i2.d(i2);
                        int iA = i0VarD.a();
                        if (iA == 10) {
                            throw new UnsupportedOperationException("Precedence predicates are not supported in lexers.");
                        }
                        switch (iA) {
                            case 1:
                                c0332v3 = new C0332v(c0332v, i0VarD.a);
                                c0332v2 = c0332v3;
                                if (c0332v2 != null) {
                                    zD2 = d(interfaceC0309d, c0332v2, c0314c, zD2, z2, z3);
                                }
                                break;
                            case 2:
                            case 5:
                            case 7:
                                if (z3 && i0VarD.d(-1, 1114111)) {
                                    c0332v3 = new C0332v(c0332v, i0VarD.a);
                                    c0332v2 = c0332v3;
                                } else {
                                    c0332v2 = null;
                                }
                                if (c0332v2 != null) {
                                    zD2 = d(interfaceC0309d, c0332v2, c0314c, zD2, z2, z3);
                                }
                                break;
                            case 3:
                                c0332v2 = new C0332v(c0332v, i0VarD.a, d0.i(c0332v.c, ((a0) i0VarD).c.b));
                                if (c0332v2 != null) {
                                    zD2 = d(interfaceC0309d, c0332v2, c0314c, zD2, z2, z3);
                                }
                                break;
                            case 4:
                                c0314c.f = true;
                                if (this.d != null && z2) {
                                    int i3 = this.g;
                                    int i4 = this.f;
                                    int iH = interfaceC0309d.h();
                                    interfaceC0309d.c();
                                    try {
                                        e(interfaceC0309d);
                                        this.d.getClass();
                                        this.g = i3;
                                        this.f = i4;
                                        interfaceC0309d.e(iH);
                                        interfaceC0309d.release();
                                    } catch (Throwable th) {
                                        this.g = i3;
                                        this.f = i4;
                                        interfaceC0309d.e(iH);
                                        interfaceC0309d.release();
                                        throw th;
                                    }
                                }
                                c0332v3 = new C0332v(c0332v, i0VarD.a);
                                c0332v2 = c0332v3;
                                if (c0332v2 != null) {
                                    zD2 = d(interfaceC0309d, c0332v2, c0314c, zD2, z2, z3);
                                }
                                break;
                            case 6:
                                S s4 = c0332v.c;
                                if (s4 == null || s4.e()) {
                                    c0332v2 = new C0332v(c0332v, i0VarD.a, C0335y.a(c0332v.e(), this.a.h[((C0322k) i0VarD).c]));
                                } else {
                                    c0332v3 = new C0332v(c0332v, i0VarD.a);
                                    c0332v2 = c0332v3;
                                }
                                if (c0332v2 != null) {
                                    zD2 = d(interfaceC0309d, c0332v2, c0314c, zD2, z2, z3);
                                }
                                break;
                            default:
                                c0332v2 = null;
                                if (c0332v2 != null) {
                                    zD2 = d(interfaceC0309d, c0332v2, c0314c, zD2, z2, z3);
                                }
                                break;
                        }
                    }
                    return zD2;
                }

                public final void e(InterfaceC0309d interfaceC0309d) {
                    if (interfaceC0309d.g(1) == 10) {
                        this.f++;
                        this.g = 0;
                    } else {
                        this.g++;
                    }
                    interfaceC0309d.i();
                }

                protected final int f(InterfaceC0309d interfaceC0309d, com.github.catvod.spider.merge.v.d dVar) throws Throwable {
                    com.github.catvod.spider.merge.t.q qVar;
                    int i;
                    C0313b c0313b;
                    if (dVar.d) {
                        a aVar = this.j;
                        aVar.a = interfaceC0309d.h();
                        aVar.b = this.f;
                        aVar.c = this.g;
                        aVar.d = dVar;
                    }
                    com.github.catvod.spider.merge.v.d dVar2 = dVar;
                    int iG = interfaceC0309d.g(1);
                    while (true) {
                        com.github.catvod.spider.merge.v.d[] dVarArr = dVar2.c;
                        com.github.catvod.spider.merge.v.d dVar3 = (dVarArr == null || iG < 0 || iG > 127) ? null : dVarArr[iG + 0];
                        int i2 = -1;
                        if (dVar3 == null) {
                            L l = new L();
                            int i3 = 0;
                            for (C0313b c0313b2 : dVar2.b) {
                                boolean z = c0313b2.b == i3;
                                if (z && ((C0332v) c0313b2).f()) {
                                    i3 = i3;
                                    break;
                                    break;
                                }
                                int iB = c0313b2.a.b();
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= iB) {
                                        i3 = i3;
                                        break;
                                    }
                                    i0 i0VarD = c0313b2.a.d(i4);
                                    AbstractC0320i abstractC0320i = i0VarD.d(iG, 1114111) ? i0VarD.a : null;
                                    if (abstractC0320i != null) {
                                        C0332v c0332v = (C0332v) c0313b2;
                                        C0335y c0335yE = c0332v.e();
                                        if (c0335yE != null) {
                                            c0335yE = c0335yE.c(interfaceC0309d.h() - this.e);
                                        }
                                        boolean z2 = iG == i2;
                                        c0313b = c0313b2;
                                        i = iB;
                                        if (d(interfaceC0309d, new C0332v(c0332v, abstractC0320i, c0335yE), l, z, true, z2)) {
                                            i3 = c0313b.b;
                                            break;
                                        }
                                    } else {
                                        i = iB;
                                        c0313b = c0313b2;
                                    }
                                    i4++;
                                    c0313b2 = c0313b;
                                    i3 = i3;
                                    iB = i;
                                    i2 = -1;
                                }
                                i2 = -1;
                            }
                            if (l.isEmpty()) {
                                if (!l.f) {
                                    b(dVar2, iG, AbstractC0319h.c);
                                }
                                dVar3 = AbstractC0319h.c;
                                dVar2 = dVar3;
                            } else {
                                boolean z3 = l.f;
                                l.f = false;
                                com.github.catvod.spider.merge.v.d dVarC = c(l);
                                if (!z3) {
                                    b(dVar2, iG, dVarC);
                                }
                                dVar2 = dVarC;
                            }
                        } else {
                            dVar2 = dVar3;
                        }
                        if (dVar2 == AbstractC0319h.c) {
                            break;
                        }
                        if (iG != -1) {
                            e(interfaceC0309d);
                        }
                        if (dVar2.d) {
                            a aVar2 = this.j;
                            aVar2.a = interfaceC0309d.h();
                            aVar2.b = this.f;
                            aVar2.c = this.g;
                            aVar2.d = dVar2;
                            if (iG == -1) {
                                break;
                            }
                        }
                        iG = interfaceC0309d.g(1);
                    }
                    a aVar3 = this.j;
                    com.github.catvod.spider.merge.v.d dVar4 = aVar3.d;
                    if (dVar4 == null) {
                        if (iG == -1 && interfaceC0309d.h() == this.e) {
                            return -1;
                        }
                        throw new com.github.catvod.spider.merge.t.r(this.d, interfaceC0309d, this.e);
                    }
                    C0335y c0335y = dVar4.f;
                    int i5 = this.e;
                    int i6 = aVar3.a;
                    int i7 = aVar3.b;
                    int i8 = aVar3.c;
                    interfaceC0309d.e(i6);
                    this.f = i7;
                    this.g = i8;
                    if (c0335y != null && (qVar = this.d) != null) {
                        c0335y.b(qVar, interfaceC0309d, i5);
                    }
                    return aVar3.d.e;
                }

                public final int g() {
                    return this.g;
                }

                public final int h() {
                    return this.f;
                }

                public final int i(InterfaceC0309d interfaceC0309d, int i) {
                    this.i = i;
                    interfaceC0309d.c();
                    try {
                        this.e = interfaceC0309d.h();
                        a aVar = this.j;
                        aVar.a = -1;
                        aVar.b = 0;
                        aVar.c = -1;
                        aVar.d = null;
                        com.github.catvod.spider.merge.v.b bVar = this.h[i];
                        return bVar.b == null ? j(interfaceC0309d) : f(interfaceC0309d, bVar.b);
                    } finally {
                        interfaceC0309d.release();
                    }
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.h0>] */
                protected final int j(InterfaceC0309d interfaceC0309d) {
                    AbstractC0320i abstractC0320i = (AbstractC0320i) this.a.i.get(this.i);
                    C0329s c0329s = S.b;
                    L l = new L();
                    int i = 0;
                    while (i < abstractC0320i.b()) {
                        int i2 = i + 1;
                        d(interfaceC0309d, new C0332v(abstractC0320i.d(i).a, i2, c0329s), l, false, false, false);
                        i = i2;
                    }
                    boolean z = l.f;
                    l.f = false;
                    com.github.catvod.spider.merge.v.d dVarC = c(l);
                    if (!z) {
                        this.h[this.i].b = dVarC;
                    }
                    return f(interfaceC0309d, dVarC);
                }
            }
