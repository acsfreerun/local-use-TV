            package com.github.catvod.spider.merge.C0.Q;

            import com.github.catvod.spider.merge.C0.P.InterfaceC0013d;
            import com.github.catvod.spider.merge.C0.P.s;
            import com.github.catvod.spider.merge.C0.P.t;
            import com.github.catvod.spider.merge.C0.R.b;
            import com.github.catvod.spider.merge.C0.R.e;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class B extends l {
                protected final s d;
                protected int e;
                protected int f;
                protected int g;
                public final b[] h;
                protected int i;
                protected final A j;

                public B(s sVar, a aVar, b[] bVarArr, Y y) {
                    super(aVar, y);
                    this.e = -1;
                    this.f = 1;
                    this.g = 0;
                    this.i = 0;
                    this.j = new A();
                    this.h = bVarArr;
                    this.d = sVar;
                }

                @Override // com.github.catvod.spider.merge.C0.Q.l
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

                /* JADX WARN: Type inference failed for: r0v10, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.C0.R.e, com.github.catvod.spider.merge.C0.R.e>] */
                /* JADX WARN: Type inference failed for: r0v3, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.C0.R.e, com.github.catvod.spider.merge.C0.R.e>] */
                /* JADX WARN: Type inference failed for: r0v6, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.C0.R.e, com.github.catvod.spider.merge.C0.R.e>] */
                protected final e c(f fVar) {
                    b bVar = null;
                    e eVar = new e(fVar);
                    for (b bVar2 : fVar) {
                        if (bVar2.a instanceof e0) {
                            bVar = bVar2;
                            break;
                        }
                    }
                    if (bVar != null) {
                        eVar.d = true;
                        eVar.f = ((z) bVar).e();
                        eVar.e = this.a.g[bVar.a.c];
                    }
                    b bVar3 = this.h[this.i];
                    synchronized (bVar3.a) {
                        e eVar2 = (e) bVar3.a.get(eVar);
                        if (eVar2 != null) {
                            return eVar2;
                        }
                        eVar.a = bVar3.a.size();
                        fVar.c = true;
                        fVar.d = null;
                        eVar.b = fVar;
                        bVar3.a.put(eVar, eVar);
                        return eVar;
                    }
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
                /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
                /* JADX WARN: Code duplicated, block: B:77:0x00af A[SYNTHETIC] */
                /* JADX WARN: Type inference failed for: r0v48, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                protected final boolean d(InterfaceC0013d interfaceC0013d, z zVar, f fVar, boolean z, boolean z2, boolean z3) {
                    z zVar2;
                    z zVar3;
                    m mVar = ((b) zVar).a;
                    if (mVar instanceof e0) {
                        X x = ((b) zVar).c;
                        if (x == null || x.e()) {
                            X x2 = ((b) zVar).c;
                            if (x2 == null || x2.f()) {
                                fVar.a(zVar, null);
                                return true;
                            }
                            fVar.a(new z(zVar, ((b) zVar).a, X.b), null);
                            z = true;
                        }
                        X x3 = ((b) zVar).c;
                        if (x3 == null || x3.f()) {
                            return z;
                        }
                        boolean zD = z;
                        for (int i = 0; i < ((b) zVar).c.h(); i++) {
                            if (((b) zVar).c.d(i) != Integer.MAX_VALUE) {
                                zD = d(interfaceC0013d, new z(zVar, (m) this.a.a.get(((b) zVar).c.d(i)), ((b) zVar).c.c(i)), fVar, zD, z2, z3);
                            }
                        }
                        return zD;
                    }
                    if (!mVar.d && (!z || !zVar.f())) {
                        fVar.a(zVar, null);
                    }
                    m mVar2 = ((b) zVar).a;
                    int i2 = 0;
                    boolean zD2 = z;
                    while (true) {
                        int i3 = i2;
                        if (i3 >= mVar2.b()) {
                            return zD2;
                        }
                        o oVarD = mVar2.d(i3);
                        int iA = oVarD.a();
                        if (iA == 10) {
                            throw new UnsupportedOperationException("Precedence predicates are not supported in lexers.");
                        }
                        switch (iA) {
                            case 1:
                                zVar2 = new z(zVar, ((t0) oVarD).a);
                                zVar3 = zVar2;
                                if (zVar3 != null) {
                                    zD2 = d(interfaceC0013d, zVar3, fVar, zD2, z2, z3);
                                }
                                i2 = i3 + 1;
                                break;
                            case 2:
                            case 5:
                            case 7:
                                if (z3 && oVarD.d(-1, 1114111)) {
                                    zVar2 = new z(zVar, ((t0) oVarD).a);
                                    zVar3 = zVar2;
                                } else {
                                    zVar3 = null;
                                }
                                if (zVar3 != null) {
                                    zD2 = d(interfaceC0013d, zVar3, fVar, zD2, z2, z3);
                                }
                                i2 = i3 + 1;
                                break;
                            case 3:
                                zVar3 = new z(zVar, ((t0) oVarD).a, n0.i(((b) zVar).c, ((f0) oVarD).c.b));
                                if (zVar3 != null) {
                                    zD2 = d(interfaceC0013d, zVar3, fVar, zD2, z2, z3);
                                }
                                i2 = i3 + 1;
                                break;
                            case 4:
                                fVar.h = true;
                                if (this.d != null && z2) {
                                    int i4 = this.g;
                                    int i5 = this.f;
                                    int i6 = interfaceC0013d.i();
                                    interfaceC0013d.g();
                                    try {
                                        e(interfaceC0013d);
                                        this.d.getClass();
                                        this.g = i4;
                                        this.f = i5;
                                        interfaceC0013d.d(i6);
                                        interfaceC0013d.a();
                                    } catch (Throwable th) {
                                        this.g = i4;
                                        this.f = i5;
                                        interfaceC0013d.d(i6);
                                        interfaceC0013d.a();
                                        throw th;
                                    }
                                }
                                zVar2 = new z(zVar, ((t0) oVarD).a);
                                zVar3 = zVar2;
                                if (zVar3 != null) {
                                    zD2 = d(interfaceC0013d, zVar3, fVar, zD2, z2, z3);
                                }
                                i2 = i3 + 1;
                                break;
                            case 6:
                                X x4 = ((b) zVar).c;
                                if (x4 == null || x4.e()) {
                                    zVar3 = new z(zVar, ((t0) oVarD).a, D.a(zVar.e(), this.a.h[oVarD.c]));
                                } else {
                                    zVar2 = new z(zVar, ((t0) oVarD).a);
                                    zVar3 = zVar2;
                                }
                                if (zVar3 != null) {
                                    zD2 = d(interfaceC0013d, zVar3, fVar, zD2, z2, z3);
                                }
                                i2 = i3 + 1;
                                break;
                            default:
                                zVar3 = null;
                                if (zVar3 != null) {
                                    zD2 = d(interfaceC0013d, zVar3, fVar, zD2, z2, z3);
                                }
                                i2 = i3 + 1;
                                break;
                        }
                    }
                }

                public final void e(InterfaceC0013d interfaceC0013d) {
                    if (interfaceC0013d.f(1) == 10) {
                        this.f++;
                        this.g = 0;
                    } else {
                        this.g++;
                    }
                    interfaceC0013d.j();
                }

                protected final int f(InterfaceC0013d interfaceC0013d, e eVar) throws Throwable {
                    int i;
                    s sVar;
                    int i2;
                    if (eVar.d) {
                        A a = this.j;
                        a.a = interfaceC0013d.i();
                        a.b = this.f;
                        a.c = this.g;
                        a.d = eVar;
                    }
                    int iF = interfaceC0013d.f(1);
                    while (true) {
                        i = iF;
                        e[] eVarArr = eVar.c;
                        e eVar2 = (eVarArr == null || i < 0 || i > 127) ? null : eVarArr[i + 0];
                        if (eVar2 == null) {
                            Q q = new Q();
                            int i3 = 0;
                            for (z zVar : eVar.b) {
                                boolean z = ((b) zVar).b == i3;
                                if (z && zVar.f()) {
                                    i2 = i3;
                                } else {
                                    int iB = ((b) zVar).a.b();
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= iB) {
                                            i2 = i3;
                                            break;
                                        }
                                        t0 t0VarD = ((b) zVar).a.d(i4);
                                        m mVar = t0VarD.d(i, 1114111) ? t0VarD.a : null;
                                        if (mVar != null) {
                                            z zVar2 = zVar;
                                            D dE = zVar2.e();
                                            if (dE != null) {
                                                dE = dE.c(interfaceC0013d.i() - this.e);
                                            }
                                            if (d(interfaceC0013d, new z(zVar2, mVar, dE), q, z, true, i == -1)) {
                                                i2 = ((b) zVar).b;
                                                break;
                                            }
                                        }
                                        i4++;
                                    }
                                }
                                i3 = i2;
                            }
                            if (q.isEmpty()) {
                                if (!q.h) {
                                    b(eVar, i, l.c);
                                }
                                eVar = l.c;
                            } else {
                                boolean z2 = q.h;
                                q.h = false;
                                e eVarC = c(q);
                                if (!z2) {
                                    b(eVar, i, eVarC);
                                }
                                eVar = eVarC;
                            }
                        } else {
                            eVar = eVar2;
                        }
                        if (eVar == l.c) {
                            break;
                        }
                        if (i != -1) {
                            e(interfaceC0013d);
                        }
                        if (eVar.d) {
                            A a2 = this.j;
                            a2.a = interfaceC0013d.i();
                            a2.b = this.f;
                            a2.c = this.g;
                            a2.d = eVar;
                            if (i == -1) {
                                break;
                            }
                        }
                        iF = interfaceC0013d.f(1);
                    }
                    A a3 = this.j;
                    e eVar3 = a3.d;
                    if (eVar3 == null) {
                        if (i == -1 && interfaceC0013d.i() == this.e) {
                            return -1;
                        }
                        throw new t(this.d, interfaceC0013d, this.e);
                    }
                    D d = eVar3.f;
                    int i5 = this.e;
                    int i6 = a3.a;
                    int i7 = a3.b;
                    int i8 = a3.c;
                    interfaceC0013d.d(i6);
                    this.f = i7;
                    this.g = i8;
                    if (d != null && (sVar = this.d) != null) {
                        d.b(sVar, interfaceC0013d, i5);
                    }
                    return a3.d.e;
                }

                public final int g() {
                    return this.g;
                }

                public final int h() {
                    return this.f;
                }

                public final int i(InterfaceC0013d interfaceC0013d, int i) {
                    this.i = i;
                    interfaceC0013d.g();
                    try {
                        this.e = interfaceC0013d.i();
                        A a = this.j;
                        a.a = -1;
                        a.b = 0;
                        a.c = -1;
                        a.d = null;
                        b bVar = this.h[i];
                        return bVar.b == null ? j(interfaceC0013d) : f(interfaceC0013d, bVar.b);
                    } finally {
                        interfaceC0013d.a();
                    }
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.r0>] */
                protected final int j(InterfaceC0013d interfaceC0013d) {
                    m mVar = (m) this.a.i.get(this.i);
                    w wVar = X.b;
                    Q q = new Q();
                    int i = 0;
                    while (i < mVar.b()) {
                        int i2 = i + 1;
                        d(interfaceC0013d, new z(mVar.d(i).a, i2, wVar), q, false, false, false);
                        i = i2;
                    }
                    boolean z = q.h;
                    q.h = false;
                    e eVarC = c(q);
                    if (!z) {
                        this.h[this.i].b = eVarC;
                    }
                    return f(interfaceC0013d, eVarC);
                }
            }
