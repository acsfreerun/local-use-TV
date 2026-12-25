            package com.github.catvod.spider.merge.C0.Q;

            import com.github.catvod.spider.merge.C0.P.C;
            import com.github.catvod.spider.merge.C0.P.G;
            import com.github.catvod.spider.merge.C0.P.u;
            import com.github.catvod.spider.merge.C0.P.w;
            import com.github.catvod.spider.merge.C0.P.x;
            import com.github.catvod.spider.merge.C0.P.y;
            import com.github.catvod.spider.merge.C0.R.b;
            import com.github.catvod.spider.merge.C0.R.d;
            import com.github.catvod.spider.merge.C0.R.e;
            import com.github.catvod.spider.merge.C0.S.c;
            import com.github.catvod.spider.merge.C0.S.j;
            import java.util.ArrayList;
            import java.util.BitSet;
            import java.util.Collection;
            import java.util.HashMap;
            import java.util.HashSet;
            import java.util.Iterator;
            import java.util.Set;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class S extends l {
                public static final boolean k;
                protected final w d;
                public final b[] e;
                protected c<X, X, X> f;
                protected G g;
                protected int h;
                protected x i;
                protected b j;

                static {
                    String str;
                    try {
                        str = System.getenv("TURN_OFF_LR_LOOP_ENTRY_BRANCH_OPT");
                    } catch (SecurityException e) {
                        str = null;
                    }
                    k = Boolean.parseBoolean(str);
                }

                public S(w wVar, a aVar, b[] bVarArr, Y y) {
                    super(aVar, y);
                    this.d = wVar;
                    this.e = bVarArr;
                }

                protected static int o(f fVar) {
                    int i = 0;
                    for (b bVar : fVar) {
                        if (i == 0) {
                            i = bVar.b;
                        } else if (bVar.b != i) {
                            return 0;
                        }
                    }
                    return i;
                }

                @Override // com.github.catvod.spider.merge.C0.Q.l
                public final void a() {
                }

                /* JADX WARN: Multi-variable type inference failed */
                public final int b(G g, int i, x xVar) {
                    x xVar2;
                    this.g = g;
                    this.h = g.i();
                    this.i = xVar;
                    b bVar = this.e[i];
                    this.j = bVar;
                    g.g();
                    int i2 = this.h;
                    try {
                        e eVarA = bVar.b() ? bVar.a(this.d.r()) : bVar.b;
                        if (eVarA == null) {
                            xVar2 = xVar == null ? C.c : xVar;
                            f fVarI = i(bVar.d, C.c, false);
                            if (bVar.b()) {
                                bVar.b.b = fVarI;
                                eVarA = d(bVar, new e(e(fVarI)));
                                bVar.c(this.d.r(), eVarA);
                            } else {
                                eVarA = d(bVar, new e(fVarI));
                                bVar.b = eVarA;
                            }
                        } else {
                            xVar2 = xVar;
                        }
                        return l(bVar, eVarA, g, i2, xVar2);
                    } finally {
                        this.f = null;
                        this.j = null;
                        g.d(i2);
                        g.a();
                    }
                }

                protected final e c(b bVar, e eVar, int i, e eVar2) {
                    if (eVar2 == null) {
                        return null;
                    }
                    e eVarD = d(bVar, eVar2);
                    if (i < -1 || i > this.a.f) {
                        return eVarD;
                    }
                    synchronized (eVar) {
                        if (eVar.c == null) {
                            eVar.c = new e[this.a.f + 1 + 1];
                        }
                        eVar.c[i + 1] = eVarD;
                    }
                    return eVarD;
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.C0.R.e, com.github.catvod.spider.merge.C0.R.e>] */
                /* JADX WARN: Type inference failed for: r0v5, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.C0.R.e, com.github.catvod.spider.merge.C0.R.e>] */
                /* JADX WARN: Type inference failed for: r0v8, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.C0.R.e, com.github.catvod.spider.merge.C0.R.e>] */
                protected final e d(b bVar, e eVar) {
                    if (eVar == l.c) {
                        return eVar;
                    }
                    synchronized (bVar.a) {
                        e eVar2 = (e) bVar.a.get(eVar);
                        if (eVar2 != null) {
                            return eVar2;
                        }
                        eVar.a = bVar.a.size();
                        f fVar = eVar.b;
                        if (!fVar.c) {
                            fVar.b(this);
                            f fVar2 = eVar.b;
                            fVar2.c = true;
                            fVar2.d = null;
                        }
                        bVar.a.put(eVar, eVar);
                        return eVar;
                    }
                }

                protected final f e(f fVar) {
                    X x;
                    l0 l0VarD;
                    HashMap map = new HashMap();
                    f fVar2 = new f(fVar.j);
                    for (b bVar : fVar) {
                        if (bVar.b == 1 && (l0VarD = bVar.e.d(this.d, this.i)) != null) {
                            map.put(Integer.valueOf(bVar.a.b), bVar.c);
                            if (l0VarD != bVar.e) {
                                fVar2.a(new b(bVar, bVar.a, bVar.c, l0VarD), this.f);
                            } else {
                                fVar2.a(bVar, this.f);
                            }
                        }
                    }
                    for (b bVar2 : fVar) {
                        if (bVar2.b != 1 && (bVar2.c() || (x = (X) map.get(Integer.valueOf(bVar2.a.b))) == null || !x.equals(bVar2.c))) {
                            fVar2.a(bVar2, this.f);
                        }
                    }
                    return fVar2;
                }

                /* JADX WARN: Type inference failed for: r0v12, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                protected final void f(b bVar, f fVar, Set<b> set, boolean z, boolean z2, int i, boolean z3) {
                    if (bVar.a instanceof e0) {
                        if (!bVar.c.f()) {
                            int i2 = 0;
                            while (true) {
                                int i3 = i2;
                                if (i3 >= bVar.c.h()) {
                                    return;
                                }
                                if (bVar.c.d(i3) != Integer.MAX_VALUE) {
                                    b bVar2 = new b((m) this.a.a.get(bVar.c.d(i3)), bVar.b, bVar.c.c(i3), bVar.e);
                                    bVar2.d = bVar.d;
                                    f(bVar2, fVar, set, z, z2, i - 1, z3);
                                } else if (z2) {
                                    fVar.a(new b(bVar, bVar.a, X.b, bVar.e), this.f);
                                } else {
                                    g(bVar, fVar, set, z, z2, i, z3);
                                }
                                i2 = i3 + 1;
                            }
                        } else if (z2) {
                            fVar.a(bVar, this.f);
                            return;
                        }
                    }
                    g(bVar, fVar, set, z, z2, i, z3);
                }

                /* JADX WARN: Code duplicated, block: B:102:0x0237  */
                /* JADX WARN: Code duplicated, block: B:103:0x0244  */
                /* JADX WARN: Code duplicated, block: B:113:0x025f  */
                /* JADX WARN: Code duplicated, block: B:116:0x001c A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:117:0x001c A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:11:0x0019  */
                /* JADX WARN: Code duplicated, block: B:49:0x00e2  */
                /* JADX WARN: Code duplicated, block: B:54:0x00ef  */
                /* JADX WARN: Code duplicated, block: B:57:0x00fa  */
                /* JADX WARN: Code duplicated, block: B:58:0x00fd  */
                /* JADX WARN: Code duplicated, block: B:61:0x0101  */
                /* JADX WARN: Code duplicated, block: B:63:0x0107  */
                /* JADX WARN: Code duplicated, block: B:72:0x0132  */
                /* JADX WARN: Code duplicated, block: B:75:0x0143  */
                /* JADX WARN: Code duplicated, block: B:76:0x0145  */
                /* JADX WARN: Code duplicated, block: B:77:0x0148  */
                /* JADX WARN: Code duplicated, block: B:78:0x0157  */
                /* JADX WARN: Code duplicated, block: B:87:0x01a4  */
                /* JADX WARN: Code duplicated, block: B:88:0x01b1  */
                /* JADX WARN: Code duplicated, block: B:89:0x01c9  */
                /* JADX WARN: Code duplicated, block: B:93:0x01e0  */
                /* JADX WARN: Code duplicated, block: B:94:0x01ed  */
                /* JADX WARN: Type inference failed for: r0v71, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                /* JADX WARN: Type inference failed for: r2v11, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                /* JADX WARN: Type inference failed for: r5v19, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                protected final void g(b bVar, f fVar, Set<b> set, boolean z, boolean z2, int i, boolean z3) {
                    o oVarD;
                    boolean z4;
                    boolean z5;
                    int iA;
                    V v;
                    b bVar2;
                    b bVar3;
                    int i2;
                    int i3;
                    b bVar4;
                    W w;
                    boolean z6;
                    boolean z7;
                    m mVar = bVar.a;
                    if (!mVar.d) {
                        fVar.a(bVar, this.f);
                    }
                    int i4 = 0;
                    while (true) {
                        int i5 = i4;
                        if (i5 >= mVar.b()) {
                            return;
                        }
                        if (i5 != 0) {
                            oVarD = mVar.d(i5);
                            if ((oVarD instanceof o) && z) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (i == 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            iA = oVarD.a();
                            if (iA != 10) {
                                switch (iA) {
                                    case 1:
                                        bVar2 = new b(bVar, ((t0) oVarD).a, bVar.c, bVar.e);
                                        break;
                                    case 2:
                                    case 5:
                                    case 7:
                                        if (!z3 && oVarD.d(-1, 1)) {
                                            bVar2 = new b(bVar, ((t0) oVarD).a, bVar.c, bVar.e);
                                        } else {
                                            bVar3 = null;
                                            bVar2 = bVar3;
                                        }
                                        break;
                                    case 3:
                                        f0 f0Var = (f0) oVarD;
                                        bVar3 = new b(bVar, ((t0) f0Var).a, n0.i(bVar.c, f0Var.c.b), bVar.e);
                                        bVar2 = bVar3;
                                        break;
                                    case 4:
                                        w = (W) oVarD;
                                        if (!z4 || ((z6 = w.d) && (!z6 || !z5))) {
                                            bVar2 = new b(bVar, ((t0) w).a, bVar.c, bVar.e);
                                        } else if (!z2) {
                                            bVar3 = new b(bVar, ((t0) w).a, bVar.c, l0.b(bVar.e, new k0(w.b, w.c, z6)));
                                            bVar2 = bVar3;
                                        } else {
                                            int i6 = this.g.i();
                                            this.g.d(this.h);
                                            this.d.getClass();
                                            this.g.d(i6);
                                            bVar2 = new b(bVar, ((t0) w).a, bVar.c, bVar.e);
                                        }
                                        break;
                                    case 6:
                                        bVar2 = new b(bVar, ((t0) oVarD).a, bVar.c, bVar.e);
                                        break;
                                    default:
                                        bVar3 = null;
                                        bVar2 = bVar3;
                                        break;
                                }
                            } else {
                                v = (V) oVarD;
                                if (z4 || !z5) {
                                    bVar2 = new b(bVar, ((t0) v).a, bVar.c, bVar.e);
                                } else if (z2) {
                                    int i7 = this.g.i();
                                    this.g.d(this.h);
                                    boolean zJ = this.d.j(v.b);
                                    this.g.d(i7);
                                    if (zJ) {
                                        bVar2 = new b(bVar, ((t0) v).a, bVar.c, bVar.e);
                                    } else {
                                        bVar3 = null;
                                        bVar2 = bVar3;
                                    }
                                } else {
                                    bVar3 = new b(bVar, ((t0) v).a, bVar.c, l0.b(bVar.e, new j0(v.b)));
                                    bVar2 = bVar3;
                                }
                            }
                            if (bVar2 == null) {
                                if (bVar.a instanceof e0) {
                                    bVar4 = this.j;
                                    if (bVar4 != null && bVar4.b() && ((x) oVarD).e() == ((m) this.j.d).c) {
                                        bVar2.d |= 1073741824;
                                    }
                                    bVar2.d++;
                                    if (set.add(bVar2)) {
                                        fVar.i = true;
                                        i3 = i - 1;
                                        i2 = i3;
                                        f(bVar2, fVar, set, z4, z2, i2, z3);
                                    }
                                } else if (!oVarD.b() || set.add(bVar2)) {
                                    if ((oVarD instanceof f0) || i < 0) {
                                        i2 = i;
                                    } else {
                                        i3 = i + 1;
                                        i2 = i3;
                                    }
                                    f(bVar2, fVar, set, z4, z2, i2, z3);
                                }
                            }
                        } else {
                            if (k) {
                                z7 = false;
                            } else {
                                m mVar2 = bVar.a;
                                if (mVar2.c() != 10 || !((p0) mVar2).j || bVar.c.f() || bVar.c.e()) {
                                    z7 = false;
                                } else {
                                    int iH = bVar.c.h();
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 >= iH) {
                                            m mVar3 = (t) this.a.a.get(((m) mVar2.d(0).a.i).b);
                                            int i9 = 0;
                                            while (true) {
                                                if (i9 < iH) {
                                                    m mVar4 = (m) this.a.a.get(bVar.c.d(i9));
                                                    if (mVar4.b() == 1 && mVar4.d(0).b()) {
                                                        m mVar5 = mVar4.d(0).a;
                                                        if ((mVar4.c() == 8 && mVar5 == mVar2) || mVar4 == mVar3 || mVar5 == mVar3 || (mVar5.c() == 8 && mVar5.b() == 1 && mVar5.d(0).b() && mVar5.d(0).a == mVar2)) {
                                                            i9++;
                                                        }
                                                    }
                                                } else {
                                                    z7 = true;
                                                }
                                            }
                                        } else if (((m) this.a.a.get(bVar.c.d(i8))).c == mVar2.c) {
                                            i8++;
                                        }
                                        z7 = false;
                                    }
                                }
                            }
                            if (!z7) {
                                oVarD = mVar.d(i5);
                                if (oVarD instanceof o) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (i == 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                iA = oVarD.a();
                                if (iA != 10) {
                                    switch (iA) {
                                        case 1:
                                            bVar2 = new b(bVar, ((t0) oVarD).a, bVar.c, bVar.e);
                                            break;
                                        case 2:
                                        case 5:
                                        case 7:
                                            if (!z3) {
                                            }
                                            bVar3 = null;
                                            bVar2 = bVar3;
                                            break;
                                        case 3:
                                            f0 f0Var2 = (f0) oVarD;
                                            bVar3 = new b(bVar, ((t0) f0Var2).a, n0.i(bVar.c, f0Var2.c.b), bVar.e);
                                            bVar2 = bVar3;
                                            break;
                                        case 4:
                                            w = (W) oVarD;
                                            if (!z4) {
                                                bVar2 = new b(bVar, ((t0) w).a, bVar.c, bVar.e);
                                            } else {
                                                bVar2 = new b(bVar, ((t0) w).a, bVar.c, bVar.e);
                                            }
                                            break;
                                        case 6:
                                            bVar2 = new b(bVar, ((t0) oVarD).a, bVar.c, bVar.e);
                                            break;
                                        default:
                                            bVar3 = null;
                                            bVar2 = bVar3;
                                            break;
                                    }
                                } else {
                                    v = (V) oVarD;
                                    if (z4) {
                                        bVar2 = new b(bVar, ((t0) v).a, bVar.c, bVar.e);
                                    } else {
                                        bVar2 = new b(bVar, ((t0) v).a, bVar.c, bVar.e);
                                    }
                                }
                                if (bVar2 == null) {
                                    if (bVar.a instanceof e0) {
                                        bVar4 = this.j;
                                        if (bVar4 != null) {
                                            bVar2.d |= 1073741824;
                                        }
                                        bVar2.d++;
                                        if (set.add(bVar2)) {
                                            fVar.i = true;
                                            i3 = i - 1;
                                            i2 = i3;
                                            f(bVar2, fVar, set, z4, z2, i2, z3);
                                        }
                                    } else {
                                        if (!oVarD.b()) {
                                        }
                                        if (oVarD instanceof f0) {
                                        }
                                        i2 = i;
                                        f(bVar2, fVar, set, z4, z2, i2, z3);
                                    }
                                }
                            }
                        }
                        i4 = i5 + 1;
                    }
                }

                /* JADX WARN: Code duplicated, block: B:59:0x00d2  */
                /* JADX WARN: Code duplicated, block: B:62:0x00dc A[LOOP:4: B:60:0x00d6->B:62:0x00dc, LOOP_END] */
                protected final f h(f fVar, int i, boolean z) {
                    f fVar2;
                    Iterator it;
                    boolean z2;
                    if (this.f == null) {
                        this.f = new c<>();
                    }
                    f fVar3 = new f(z);
                    Iterator<b> it2 = fVar.iterator();
                    ArrayList arrayList = null;
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        b next = it2.next();
                        m mVar = next.a;
                        if (!(mVar instanceof e0)) {
                            int iB = mVar.b();
                            for (int i2 = 0; i2 < iB; i2++) {
                                t0 t0VarD = next.a.d(i2);
                                m mVar2 = t0VarD.d(i, this.a.f) ? t0VarD.a : null;
                                if (mVar2 != null) {
                                    fVar3.a(new b(next, mVar2, next.c, next.e), this.f);
                                }
                            }
                        } else if (z || i == -1) {
                            ArrayList arrayList2 = arrayList == null ? new ArrayList() : arrayList;
                            arrayList2.add(next);
                            arrayList = arrayList2;
                        }
                    }
                    f fVar4 = (arrayList != null || i == -1 || (fVar3.size() != 1 && o(fVar3) == 0)) ? null : fVar3;
                    if (fVar4 == null) {
                        fVar4 = new f(z);
                        HashSet hashSet = new HashSet();
                        boolean z3 = i == -1;
                        Iterator<b> it3 = fVar3.iterator();
                        while (it3.hasNext()) {
                            f(it3.next(), fVar4, hashSet, false, z, 0, z3);
                        }
                    }
                    if (i == -1) {
                        boolean z4 = fVar4 == fVar3;
                        if (b0.a(fVar4)) {
                            fVar2 = fVar4;
                        } else {
                            f fVar5 = new f(fVar4.j);
                            for (b bVar : fVar4) {
                                m mVar3 = bVar.a;
                                if (mVar3 instanceof e0) {
                                    fVar5.a(bVar, this.f);
                                } else if (z4 && mVar3.d && this.a.e(mVar3).d(-2)) {
                                    fVar5.a(new b(bVar, this.a.d[bVar.a.c], bVar.c, bVar.e), this.f);
                                }
                            }
                            fVar2 = fVar5;
                        }
                    } else {
                        fVar2 = fVar4;
                    }
                    if (arrayList != null) {
                        if (z) {
                            Iterator<b> it4 = fVar2.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    z2 = false;
                                    break;
                                }
                                if (it4.next().a instanceof e0) {
                                    z2 = true;
                                    break;
                                }
                            }
                            if (!z2) {
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    fVar2.a((b) it.next(), this.f);
                                }
                            }
                        } else {
                            it = arrayList.iterator();
                            while (it.hasNext()) {
                                fVar2.a((b) it.next(), this.f);
                            }
                        }
                    }
                    if (fVar2.isEmpty()) {
                        return null;
                    }
                    return fVar2;
                }

                protected final f i(m mVar, C c, boolean z) {
                    X xA = X.a(this.a, c);
                    f fVar = new f(z);
                    int i = 0;
                    while (i < mVar.b()) {
                        int i2 = i + 1;
                        f(new b(mVar.d(i).a, i2, xA, l0.c), fVar, new HashSet(), true, z, 0, false);
                        i = i2;
                    }
                    return fVar;
                }

                protected final BitSet j(d[] dVarArr, x xVar) {
                    BitSet bitSet = new BitSet();
                    for (d dVar : dVarArr) {
                        k0 k0Var = dVar.a;
                        if (k0Var == l0.c || k(k0Var, xVar)) {
                            bitSet.set(dVar.b);
                        }
                    }
                    return bitSet;
                }

                protected final boolean k(l0 l0Var, x xVar) {
                    return l0Var.c(this.d, xVar);
                }

                /* JADX WARN: Code duplicated, block: B:38:0x00c9  */
                protected final int l(b bVar, e eVar, G g, int i, x xVar) {
                    f fVarH;
                    int iO;
                    int iF;
                    boolean z;
                    boolean z2;
                    boolean z3;
                    BitSet bitSet;
                    int i2;
                    int iF2 = g.f(1);
                    while (true) {
                        e[] eVarArr = eVar.c;
                        e eVarC = (eVarArr == null || (i2 = iF2 + 1) < 0 || i2 >= eVarArr.length) ? null : eVarArr[i2];
                        if (eVarC == null) {
                            f fVarH2 = h(eVar.b, iF2, false);
                            if (fVarH2 == null) {
                                eVarC = l.c;
                                c(bVar, eVar, iF2, eVarC);
                            } else {
                                e eVar2 = new e(fVarH2);
                                int iO2 = o(fVarH2);
                                if (iO2 != 0) {
                                    eVar2.d = true;
                                    eVar2.b.f = iO2;
                                    eVar2.e = iO2;
                                } else {
                                    if (b0.a(fVarH2)) {
                                        z2 = true;
                                    } else {
                                        Iterator it = ((ArrayList) b0.b(fVarH2)).iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                z = false;
                                                break;
                                            }
                                            if (((BitSet) it.next()).cardinality() > 1) {
                                                z = true;
                                                break;
                                            }
                                        }
                                        if (z) {
                                            HashMap map = new HashMap();
                                            for (b bVar2 : fVarH2) {
                                                BitSet bitSet2 = (BitSet) map.get(bVar2.a);
                                                if (bitSet2 == null) {
                                                    bitSet2 = new BitSet();
                                                    map.put(bVar2.a, bitSet2);
                                                }
                                                bitSet2.set(bVar2.b);
                                            }
                                            Iterator it2 = map.values().iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    z3 = false;
                                                    break;
                                                }
                                                if (((BitSet) it2.next()).cardinality() == 1) {
                                                    z3 = true;
                                                    break;
                                                }
                                            }
                                            if (!z3) {
                                                z2 = true;
                                            }
                                        }
                                        z2 = false;
                                    }
                                    if (z2) {
                                        f fVar = eVar2.b;
                                        Collection collectionB = b0.b(fVarH2);
                                        BitSet bitSet3 = new BitSet();
                                        Iterator it3 = ((ArrayList) collectionB).iterator();
                                        while (it3.hasNext()) {
                                            bitSet3.or((BitSet) it3.next());
                                        }
                                        fVar.g = bitSet3;
                                        eVar2.g = true;
                                        eVar2.d = true;
                                        eVar2.e = eVar2.b.g.nextSetBit(0);
                                    }
                                }
                                if (eVar2.d && eVar2.b.h) {
                                    int iB = this.a.b(bVar.c).b();
                                    f fVar2 = eVar2.b;
                                    if (fVar2.f != 0) {
                                        BitSet bitSet4 = new BitSet();
                                        bitSet4.set(fVar2.f);
                                        bitSet = bitSet4;
                                    } else {
                                        bitSet = fVar2.g;
                                    }
                                    l0[] l0VarArr = new l0[iB + 1];
                                    for (b bVar3 : eVar2.b) {
                                        if (bitSet.get(bVar3.b)) {
                                            int i3 = bVar3.b;
                                            l0VarArr[i3] = l0.e(l0VarArr[i3], bVar3.e);
                                        }
                                    }
                                    int i4 = 0;
                                    for (int i5 = 1; i5 <= iB; i5++) {
                                        if (l0VarArr[i5] == null) {
                                            l0VarArr[i5] = l0.c;
                                        } else if (l0VarArr[i5] != l0.c) {
                                            i4++;
                                        }
                                    }
                                    l0[] l0VarArr2 = i4 == 0 ? null : l0VarArr;
                                    if (l0VarArr2 != null) {
                                        ArrayList arrayList = new ArrayList();
                                        boolean z4 = false;
                                        for (int i6 = 1; i6 < l0VarArr2.length; i6++) {
                                            l0 l0Var = l0VarArr2[i6];
                                            if (bitSet != null && bitSet.get(i6)) {
                                                arrayList.add(new d(l0Var, i6));
                                            }
                                            if (l0Var != l0.c) {
                                                z4 = true;
                                            }
                                        }
                                        eVar2.h = !z4 ? null : (d[]) arrayList.toArray(new d[arrayList.size()]);
                                        eVar2.e = 0;
                                    } else {
                                        eVar2.e = bitSet.nextSetBit(0);
                                    }
                                    if (eVar2.h != null) {
                                        eVar2.e = 0;
                                    }
                                }
                                eVarC = c(bVar, eVar, iF2, eVar2);
                            }
                        }
                        if (eVarC == l.c) {
                            u uVarP = p(g, xVar, eVar.b, i);
                            g.d(i);
                            int iN = n(eVar.b, xVar);
                            if (iN != 0) {
                                return iN;
                            }
                            throw uVarP;
                        }
                        if (eVarC.g) {
                            BitSet bitSetJ = eVarC.b.g;
                            if (eVarC.h != null) {
                                int i7 = g.i();
                                if (i7 != i) {
                                    g.d(i);
                                }
                                bitSetJ = j(eVarC.h, xVar);
                                if (bitSetJ.cardinality() == 1) {
                                    return bitSetJ.nextSetBit(0);
                                }
                                if (i7 != i) {
                                    g.d(i7);
                                }
                            }
                            f fVarI = i(bVar.d, xVar, true);
                            f fVar3 = eVarC.b;
                            int i8 = g.i();
                            w wVar = this.d;
                            if (wVar != null) {
                                ((y) wVar.g()).b(this.d, bVar, i, i8, bitSetJ, fVar3);
                            }
                            g.d(i);
                            int iF3 = g.f(1);
                            f fVar4 = fVarI;
                            while (true) {
                                fVarH = h(fVar4, iF3, true);
                                if (fVarH == null) {
                                    u uVarP2 = p(g, xVar, fVar4, i);
                                    g.d(i);
                                    int iN2 = n(fVar4, xVar);
                                    if (iN2 == 0) {
                                        throw uVarP2;
                                    }
                                    return iN2;
                                }
                                Collection collectionB2 = b0.b(fVarH);
                                iO = o(fVarH);
                                fVarH.f = iO;
                                if (iO != 0 || (iO = b0.c(collectionB2)) != 0) {
                                    break;
                                }
                                if (iF3 != -1) {
                                    g.j();
                                    iF3 = g.f(1);
                                }
                                fVar4 = fVarH;
                            }
                            int i9 = fVarH.f;
                            int i10 = g.i();
                            if (i9 != 0) {
                                w wVar2 = this.d;
                                if (wVar2 == null) {
                                    return iO;
                                }
                                ((y) wVar2.g()).d(this.d, bVar, i, i10, iO, fVarH);
                                return iO;
                            }
                            BitSet bitSet5 = new BitSet();
                            Iterator<b> it4 = fVarH.e.iterator();
                            while (it4.hasNext()) {
                                bitSet5.set(it4.next().b);
                            }
                            q(bVar, i, i10, bitSet5, fVarH);
                            return iO;
                        }
                        if (eVarC.d) {
                            if (eVarC.h == null) {
                                return eVarC.e;
                            }
                            int i11 = g.i();
                            g.d(i);
                            BitSet bitSetJ2 = j(eVarC.h, xVar);
                            int iCardinality = bitSetJ2.cardinality();
                            if (iCardinality == 0) {
                                throw p(g, xVar, eVarC.b, i);
                            }
                            if (iCardinality == 1) {
                                return bitSetJ2.nextSetBit(0);
                            }
                            q(bVar, i, i11, bitSetJ2, eVarC.b);
                            return bitSetJ2.nextSetBit(0);
                        }
                        if (iF2 != -1) {
                            g.j();
                            iF = g.f(1);
                        } else {
                            iF = iF2;
                        }
                        eVar = eVarC;
                        iF2 = iF;
                    }
                }

                protected final int m(f fVar) {
                    j jVar = new j(new int[0]);
                    for (b bVar : fVar) {
                        if (bVar.b() > 0 || ((bVar.a instanceof e0) && bVar.c.e())) {
                            jVar.a(bVar.b);
                        }
                    }
                    if (jVar.j() == 0) {
                        return 0;
                    }
                    return jVar.e();
                }

                protected final int n(f fVar, x xVar) {
                    int iM;
                    f fVar2 = new f(fVar.j);
                    f fVar3 = new f(fVar.j);
                    for (b bVar : fVar) {
                        k0 k0Var = bVar.e;
                        if (k0Var == l0.c || k(k0Var, xVar)) {
                            fVar2.a(bVar, null);
                        } else {
                            fVar3.a(bVar, null);
                        }
                    }
                    int iM2 = m(fVar2);
                    if (iM2 != 0) {
                        return iM2;
                    }
                    if (fVar3.size() <= 0 || (iM = m(fVar3)) == 0) {
                        return 0;
                    }
                    return iM;
                }

                protected final u p(G g, x xVar, f fVar, int i) {
                    return new u(this.d, g, g.get(i), g.e(1), xVar);
                }

                protected final void q(b bVar, int i, int i2, BitSet bitSet, f fVar) {
                    w wVar = this.d;
                    if (wVar != null) {
                        ((y) wVar.g()).c(this.d, bVar, i, i2, bitSet, fVar);
                    }
                }
            }
