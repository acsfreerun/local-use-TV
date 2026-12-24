            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.p023x.InterfaceC0208d;
            import com.github.catvod.spider.merge.FM.p023x.t;
            import com.github.catvod.spider.merge.FM.p023x.u;
            import com.github.catvod.spider.merge.FM.p025z.b;
            import com.github.catvod.spider.merge.FM.p025z.e;
            import java.util.Iterator;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class B extends AbstractC0227l {
                protected final t d;
                protected int e;
                protected int f;
                protected int g;
                public final b[] h;
                protected int i;
                protected final A j;

                public B(t tVar, C0216a c0216a, b[] bVarArr, Y y) {
                    super(c0216a, y);
                    this.e = -1;
                    this.f = 1;
                    this.g = 0;
                    this.i = 0;
                    this.j = new A();
                    this.h = bVarArr;
                    this.d = tVar;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.AbstractC0227l
                public final void a() {
                    A a = this.j;
                    a.a = -1;
                    a.b = 0;
                    a.c = -1;
                    a.d = null;
                    this.e = -1;
                    this.f = 1;
                    this.g = 0;
                    this.i = 0;
                }

                protected final void b(e eVar, int i, e eVar2) {
                    if (i < 0 || i > 127) {
                        return;
                    }
                    synchronized (eVar) {
                        if (eVar.c == null) {
                            eVar.c = new e[128];
                        }
                        eVar.c[i + 0] = eVar2;
                    }
                }

                /* JADX WARN: Type inference failed for: r5v0, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.FM.z.e, com.github.catvod.spider.merge.FM.z.e>] */
                /* JADX WARN: Type inference failed for: r5v3, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.FM.z.e, com.github.catvod.spider.merge.FM.z.e>] */
                /* JADX WARN: Type inference failed for: r7v2, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.FM.z.e, com.github.catvod.spider.merge.FM.z.e>] */
                protected final e c(C0221f c0221f) {
                    C0217b next;
                    e eVar = new e(c0221f);
                    Iterator<C0217b> it = c0221f.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!(next.a instanceof e0));
                    if (next != null) {
                        eVar.d = true;
                        eVar.f = ((C0240z) next).e();
                        eVar.e = this.a.g[next.a.c];
                    }
                    b bVar = this.h[this.i];
                    synchronized (bVar.a) {
                        e eVar2 = (e) bVar.a.get(eVar);
                        if (eVar2 != null) {
                            return eVar2;
                        }
                        eVar.a = bVar.a.size();
                        c0221f.a = true;
                        c0221f.b = null;
                        eVar.b = c0221f;
                        bVar.a.put(eVar, eVar);
                        return eVar;
                    }
                }

                /* JADX WARN: Code duplicated, block: B:72:0x0152  */
                /* JADX WARN: Code duplicated, block: B:85:0x0160 A[SYNTHETIC] */
                /* JADX WARN: Type inference failed for: r2v26, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                protected final boolean d(InterfaceC0208d interfaceC0208d, C0240z c0240z, C0221f c0221f, boolean z, boolean z2, boolean z3) {
                    C0240z c0240z2;
                    C0240z c0240z3;
                    AbstractC0228m abstractC0228m = c0240z.a;
                    boolean z4 = true;
                    if (abstractC0228m instanceof e0) {
                        X x = c0240z.c;
                        if (x == null || x.e()) {
                            X x2 = c0240z.c;
                            if (x2 == null || x2.f()) {
                                c0221f.a(c0240z, null);
                                return true;
                            }
                            c0221f.a(new C0240z(c0240z, c0240z.a, X.b), null);
                        } else {
                            z4 = z;
                        }
                        X x3 = c0240z.c;
                        if (x3 == null || x3.f()) {
                            return z4;
                        }
                        boolean zD = z4;
                        for (int i = 0; i < c0240z.c.h(); i++) {
                            if (c0240z.c.d(i) != Integer.MAX_VALUE) {
                                zD = d(interfaceC0208d, new C0240z(c0240z, (AbstractC0228m) this.a.a.get(c0240z.c.d(i)), c0240z.c.c(i)), c0221f, zD, z2, z3);
                            }
                        }
                        return zD;
                    }
                    if (!abstractC0228m.d && (!z || !c0240z.f())) {
                        c0221f.a(c0240z, null);
                    }
                    AbstractC0228m abstractC0228m2 = c0240z.a;
                    boolean zD2 = z;
                    for (int i2 = 0; i2 < abstractC0228m2.b(); i2++) {
                        t0 t0VarD = abstractC0228m2.d(i2);
                        int iA = t0VarD.a();
                        if (iA == 10) {
                            throw new UnsupportedOperationException("Precedence predicates are not supported in lexers.");
                        }
                        switch (iA) {
                            case 1:
                                c0240z3 = new C0240z(c0240z, t0VarD.a);
                                c0240z2 = c0240z3;
                                if (c0240z2 != null) {
                                    zD2 = d(interfaceC0208d, c0240z2, c0221f, zD2, z2, z3);
                                }
                                break;
                            case 2:
                            case 5:
                            case 7:
                                if (z3 && t0VarD.d(-1, 1114111)) {
                                    c0240z3 = new C0240z(c0240z, t0VarD.a);
                                    c0240z2 = c0240z3;
                                } else {
                                    c0240z2 = null;
                                }
                                if (c0240z2 != null) {
                                    zD2 = d(interfaceC0208d, c0240z2, c0221f, zD2, z2, z3);
                                }
                                break;
                            case 3:
                                c0240z2 = new C0240z(c0240z, t0VarD.a, n0.i(c0240z.c, ((f0) t0VarD).c.b));
                                if (c0240z2 != null) {
                                    zD2 = d(interfaceC0208d, c0240z2, c0221f, zD2, z2, z3);
                                }
                                break;
                            case 4:
                                c0221f.f = true;
                                if (this.d != null && z2) {
                                    int i3 = this.g;
                                    int i4 = this.f;
                                    int i5 = interfaceC0208d.i();
                                    interfaceC0208d.d();
                                    try {
                                        e(interfaceC0208d);
                                        this.d.getClass();
                                        this.g = i3;
                                        this.f = i4;
                                        interfaceC0208d.f(i5);
                                        interfaceC0208d.a();
                                    } catch (Throwable th) {
                                        this.g = i3;
                                        this.f = i4;
                                        interfaceC0208d.f(i5);
                                        interfaceC0208d.a();
                                        throw th;
                                    }
                                }
                                c0240z3 = new C0240z(c0240z, t0VarD.a);
                                c0240z2 = c0240z3;
                                if (c0240z2 != null) {
                                    zD2 = d(interfaceC0208d, c0240z2, c0221f, zD2, z2, z3);
                                }
                                break;
                            case 6:
                                X x4 = c0240z.c;
                                if (x4 == null || x4.e()) {
                                    c0240z2 = new C0240z(c0240z, t0VarD.a, D.a(c0240z.e(), this.a.h[((C0230o) t0VarD).c]));
                                } else {
                                    c0240z3 = new C0240z(c0240z, t0VarD.a);
                                    c0240z2 = c0240z3;
                                }
                                if (c0240z2 != null) {
                                    zD2 = d(interfaceC0208d, c0240z2, c0221f, zD2, z2, z3);
                                }
                                break;
                            default:
                                c0240z2 = null;
                                if (c0240z2 != null) {
                                    zD2 = d(interfaceC0208d, c0240z2, c0221f, zD2, z2, z3);
                                }
                                break;
                        }
                    }
                    return zD2;
                }

                public final void e(InterfaceC0208d interfaceC0208d) {
                    if (interfaceC0208d.h(1) == 10) {
                        this.f++;
                        this.g = 0;
                    } else {
                        this.g++;
                    }
                    interfaceC0208d.j();
                }

                protected final int f(InterfaceC0208d interfaceC0208d, e eVar) throws Throwable {
                    t tVar;
                    int i;
                    C0217b c0217b;
                    if (eVar.d) {
                        A a = this.j;
                        a.a = interfaceC0208d.i();
                        a.b = this.f;
                        a.c = this.g;
                        a.d = eVar;
                    }
                    e eVar2 = eVar;
                    int iH = interfaceC0208d.h(1);
                    while (true) {
                        e[] eVarArr = eVar2.c;
                        e eVar3 = (eVarArr == null || iH < 0 || iH > 127) ? null : eVarArr[iH + 0];
                        int i2 = -1;
                        if (eVar3 == null) {
                            Q q = new Q();
                            int i3 = 0;
                            for (C0217b c0217b2 : eVar2.b) {
                                boolean z = c0217b2.b == i3;
                                if (z && ((C0240z) c0217b2).f()) {
                                    i3 = i3;
                                    break;
                                    break;
                                }
                                int iB = c0217b2.a.b();
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= iB) {
                                        i3 = i3;
                                        break;
                                    }
                                    t0 t0VarD = c0217b2.a.d(i4);
                                    AbstractC0228m abstractC0228m = t0VarD.d(iH, 1114111) ? t0VarD.a : null;
                                    if (abstractC0228m != null) {
                                        C0240z c0240z = (C0240z) c0217b2;
                                        D dE = c0240z.e();
                                        if (dE != null) {
                                            dE = dE.c(interfaceC0208d.i() - this.e);
                                        }
                                        boolean z2 = iH == i2;
                                        c0217b = c0217b2;
                                        i = iB;
                                        if (d(interfaceC0208d, new C0240z(c0240z, abstractC0228m, dE), q, z, true, z2)) {
                                            i3 = c0217b.b;
                                            break;
                                        }
                                    } else {
                                        i = iB;
                                        c0217b = c0217b2;
                                    }
                                    i4++;
                                    c0217b2 = c0217b;
                                    i3 = i3;
                                    iB = i;
                                    i2 = -1;
                                }
                                i2 = -1;
                            }
                            if (q.isEmpty()) {
                                if (!q.f) {
                                    b(eVar2, iH, AbstractC0227l.c);
                                }
                                eVar3 = AbstractC0227l.c;
                                eVar2 = eVar3;
                            } else {
                                boolean z3 = q.f;
                                q.f = false;
                                e eVarC = c(q);
                                if (!z3) {
                                    b(eVar2, iH, eVarC);
                                }
                                eVar2 = eVarC;
                            }
                        } else {
                            eVar2 = eVar3;
                        }
                        if (eVar2 == AbstractC0227l.c) {
                            break;
                        }
                        if (iH != -1) {
                            e(interfaceC0208d);
                        }
                        if (eVar2.d) {
                            A a2 = this.j;
                            a2.a = interfaceC0208d.i();
                            a2.b = this.f;
                            a2.c = this.g;
                            a2.d = eVar2;
                            if (iH == -1) {
                                break;
                            }
                        }
                        iH = interfaceC0208d.h(1);
                    }
                    A a3 = this.j;
                    e eVar4 = a3.d;
                    if (eVar4 == null) {
                        if (iH == -1 && interfaceC0208d.i() == this.e) {
                            return -1;
                        }
                        throw new u(this.d, interfaceC0208d, this.e);
                    }
                    D d = eVar4.f;
                    int i5 = this.e;
                    int i6 = a3.a;
                    int i7 = a3.b;
                    int i8 = a3.c;
                    interfaceC0208d.f(i6);
                    this.f = i7;
                    this.g = i8;
                    if (d != null && (tVar = this.d) != null) {
                        d.b(tVar, interfaceC0208d, i5);
                    }
                    return a3.d.e;
                }

                public final int g() {
                    return this.g;
                }

                public final int h() {
                    return this.f;
                }

                public final int i(InterfaceC0208d interfaceC0208d, int i) {
                    this.i = i;
                    interfaceC0208d.d();
                    try {
                        this.e = interfaceC0208d.i();
                        A a = this.j;
                        a.a = -1;
                        a.b = 0;
                        a.c = -1;
                        a.d = null;
                        b bVar = this.h[i];
                        return bVar.b == null ? j(interfaceC0208d) : f(interfaceC0208d, bVar.b);
                    } finally {
                        interfaceC0208d.a();
                    }
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.r0>] */
                protected final int j(InterfaceC0208d interfaceC0208d) {
                    AbstractC0228m abstractC0228m = (AbstractC0228m) this.a.i.get(this.i);
                    C0237w c0237w = X.b;
                    Q q = new Q();
                    int i = 0;
                    while (i < abstractC0228m.b()) {
                        int i2 = i + 1;
                        d(interfaceC0208d, new C0240z(abstractC0228m.d(i).a, i2, c0237w), q, false, false, false);
                        i = i2;
                    }
                    boolean z = q.f;
                    q.f = false;
                    e eVarC = c(q);
                    if (!z) {
                        this.h[this.i].b = eVarC;
                    }
                    return f(interfaceC0208d, eVarC);
                }
            }
