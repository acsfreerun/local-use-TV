            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.d;
            import com.github.catvod.spider.merge.FM.A.k;
            import com.github.catvod.spider.merge.FM.p023x.D;
            import com.github.catvod.spider.merge.FM.p023x.H;
            import com.github.catvod.spider.merge.FM.p023x.v;
            import com.github.catvod.spider.merge.FM.p023x.x;
            import com.github.catvod.spider.merge.FM.p023x.y;
            import com.github.catvod.spider.merge.FM.p023x.z;
            import com.github.catvod.spider.merge.FM.p025z.b;
            import com.github.catvod.spider.merge.FM.p025z.e;
            import java.util.ArrayList;
            import java.util.BitSet;
            import java.util.Collection;
            import java.util.HashMap;
            import java.util.HashSet;
            import java.util.Iterator;
            import java.util.Set;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class S extends AbstractC0227l {
                public static final boolean k;
                protected final x d;
                public final b[] e;
                protected d<X, X, X> f;
                protected H g;
                protected int h;
                protected y i;
                protected b j;

                static {
                    String str;
                    try {
                        str = System.getenv("TURN_OFF_LR_LOOP_ENTRY_BRANCH_OPT");
                    } catch (SecurityException unused) {
                        str = null;
                    }
                    k = Boolean.parseBoolean(str);
                }

                public S(x xVar, C0216a c0216a, b[] bVarArr, Y y) {
                    super(c0216a, y);
                    this.d = xVar;
                    this.e = bVarArr;
                }

                protected static int o(C0221f c0221f) {
                    int i = 0;
                    for (C0217b c0217b : c0221f) {
                        if (i == 0) {
                            i = c0217b.b;
                        } else if (c0217b.b != i) {
                            return 0;
                        }
                    }
                    return i;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.AbstractC0227l
                public final void a() {
                }

                /* JADX WARN: Multi-variable type inference failed */
                public final int b(H h, int i, y yVar) {
                    this.g = h;
                    this.h = h.i();
                    this.i = yVar;
                    b bVar = this.e[i];
                    this.j = bVar;
                    h.d();
                    int i2 = this.h;
                    try {
                        e eVarA = bVar.b() ? bVar.a(this.d.p()) : bVar.b;
                        if (eVarA == null) {
                            if (yVar == null) {
                                yVar = D.c;
                            }
                            C0221f c0221fI = i(bVar.d, D.c, false);
                            if (bVar.b()) {
                                bVar.b.b = c0221fI;
                                eVarA = d(bVar, new e(e(c0221fI)));
                                bVar.c(this.d.p(), eVarA);
                            } else {
                                eVarA = d(bVar, new e(c0221fI));
                                bVar.b = eVarA;
                            }
                        }
                        return l(bVar, eVarA, h, i2, yVar);
                    } finally {
                        this.f = null;
                        this.j = null;
                        h.f(i2);
                        h.a();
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

                /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.FM.z.e, com.github.catvod.spider.merge.FM.z.e>] */
                /* JADX WARN: Type inference failed for: r1v3, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.FM.z.e, com.github.catvod.spider.merge.FM.z.e>] */
                /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.FM.z.e, com.github.catvod.spider.merge.FM.z.e>] */
                protected final e d(b bVar, e eVar) {
                    if (eVar == AbstractC0227l.c) {
                        return eVar;
                    }
                    synchronized (bVar.a) {
                        e eVar2 = (e) bVar.a.get(eVar);
                        if (eVar2 != null) {
                            return eVar2;
                        }
                        eVar.a = bVar.a.size();
                        C0221f c0221f = eVar.b;
                        if (!c0221f.a) {
                            c0221f.b(this);
                            C0221f c0221f2 = eVar.b;
                            c0221f2.a = true;
                            c0221f2.b = null;
                        }
                        bVar.a.put(eVar, eVar);
                        return eVar;
                    }
                }

                protected final C0221f e(C0221f c0221f) {
                    X x;
                    l0 l0VarD;
                    HashMap map = new HashMap();
                    C0221f c0221f2 = new C0221f(c0221f.h);
                    for (C0217b c0217b : c0221f) {
                        if (c0217b.b == 1 && (l0VarD = c0217b.e.d(this.d, this.i)) != null) {
                            map.put(Integer.valueOf(c0217b.a.b), c0217b.c);
                            if (l0VarD != c0217b.e) {
                                c0221f2.a(new C0217b(c0217b, c0217b.a, c0217b.c, l0VarD), this.f);
                            } else {
                                c0221f2.a(c0217b, this.f);
                            }
                        }
                    }
                    for (C0217b c0217b2 : c0221f) {
                        if (c0217b2.b != 1 && (c0217b2.c() || (x = (X) map.get(Integer.valueOf(c0217b2.a.b))) == null || !x.equals(c0217b2.c))) {
                            c0221f2.a(c0217b2, this.f);
                        }
                    }
                    return c0221f2;
                }

                /* JADX WARN: Type inference failed for: r0v11, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                protected final void f(C0217b c0217b, C0221f c0221f, Set<C0217b> set, boolean z, boolean z2, int i, boolean z3) {
                    if (c0217b.a instanceof e0) {
                        if (!c0217b.c.f()) {
                            for (int i2 = 0; i2 < c0217b.c.h(); i2++) {
                                if (c0217b.c.d(i2) != Integer.MAX_VALUE) {
                                    C0217b c0217b2 = new C0217b((AbstractC0228m) this.a.a.get(c0217b.c.d(i2)), c0217b.b, c0217b.c.c(i2), c0217b.e);
                                    c0217b2.d = c0217b.d;
                                    f(c0217b2, c0221f, set, z, z2, i - 1, z3);
                                } else if (z2) {
                                    c0221f.a(new C0217b(c0217b, c0217b.a, X.b, c0217b.e), this.f);
                                } else {
                                    g(c0217b, c0221f, set, z, z2, i, z3);
                                }
                            }
                            return;
                        }
                        if (z2) {
                            c0221f.a(c0217b, this.f);
                            return;
                        }
                    }
                    g(c0217b, c0221f, set, z, z2, i, z3);
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:108:0x0231  */
                /* JADX WARN: Code duplicated, block: B:109:0x0236  */
                /* JADX WARN: Code duplicated, block: B:125:0x025d A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:127:0x025d A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:53:0x00e1  */
                /* JADX WARN: Code duplicated, block: B:56:0x00e6  */
                /* JADX WARN: Code duplicated, block: B:60:0x00f2  */
                /* JADX WARN: Code duplicated, block: B:62:0x00f5  */
                /* JADX WARN: Code duplicated, block: B:63:0x00f7  */
                /* JADX WARN: Code duplicated, block: B:66:0x0101  */
                /* JADX WARN: Code duplicated, block: B:68:0x0106  */
                /* JADX WARN: Code duplicated, block: B:69:0x0117  */
                /* JADX WARN: Code duplicated, block: B:78:0x0164  */
                /* JADX WARN: Code duplicated, block: B:79:0x0171  */
                /* JADX WARN: Code duplicated, block: B:80:0x0188  */
                /* JADX WARN: Code duplicated, block: B:84:0x019d  */
                /* JADX WARN: Code duplicated, block: B:85:0x01a9  */
                /* JADX WARN: Code duplicated, block: B:92:0x01da A[PHI: r5
  0x01da: PHI (r5v5 com.github.catvod.spider.merge.FM.y.b) = 
  (r5v3 com.github.catvod.spider.merge.FM.y.b)
  (r5v0 com.github.catvod.spider.merge.FM.y.b)
  (r5v0 com.github.catvod.spider.merge.FM.y.b)
  (r5v0 com.github.catvod.spider.merge.FM.y.b)
  (r5v0 com.github.catvod.spider.merge.FM.y.b)
  (r5v10 com.github.catvod.spider.merge.FM.y.b)
  (r5v13 com.github.catvod.spider.merge.FM.y.b)
 binds: [B:93:0x01dc, B:90:0x01cc, B:66:0x0101, B:80:0x0188, B:82:0x018f, B:79:0x0171, B:77:0x014a] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:94:0x01f3  */
                /* JADX WARN: Code duplicated, block: B:96:0x0200  */
                /* JADX WARN: Code duplicated, block: B:98:0x0206  */
                /* JADX WARN: Type inference failed for: r5v20, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference failed for: r5v25, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference failed for: r7v6, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                protected final void g(C0217b c0217b, C0221f c0221f, Set<C0217b> set, boolean z, boolean z2, int i, boolean z3) {
                    t0 t0VarD;
                    boolean z4;
                    boolean z5;
                    int iA;
                    C0217b c0217b2;
                    V v;
                    C0217b c0217b3;
                    int i2;
                    int i3;
                    b bVar;
                    W w;
                    boolean z6;
                    boolean z7;
                    AbstractC0228m abstractC0228m = c0217b.a;
                    if (!abstractC0228m.d) {
                        c0221f.a(c0217b, this.f);
                    }
                    for (int i4 = 0; i4 < abstractC0228m.b(); i4++) {
                        if (i4 != 0) {
                            t0VarD = abstractC0228m.d(i4);
                            if ((t0VarD instanceof C0230o) && z) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (i == 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            iA = t0VarD.a();
                            c0217b2 = null;
                            if (iA != 10) {
                                switch (iA) {
                                    case 1:
                                        c0217b3 = new C0217b(c0217b, t0VarD.a, c0217b.c, c0217b.e);
                                        break;
                                    case 2:
                                    case 5:
                                    case 7:
                                        if (z3 || !t0VarD.d(-1, 1)) {
                                            c0217b3 = c0217b2;
                                        } else {
                                            c0217b3 = new C0217b(c0217b, t0VarD.a, c0217b.c, c0217b.e);
                                        }
                                        break;
                                    case 3:
                                        f0 f0Var = (f0) t0VarD;
                                        c0217b2 = new C0217b(c0217b, f0Var.a, n0.i(c0217b.c, f0Var.c.b), c0217b.e);
                                        c0217b3 = c0217b2;
                                        break;
                                    case 4:
                                        w = (W) t0VarD;
                                        if (z4 || ((z6 = w.d) && !(z6 && z5))) {
                                            c0217b3 = new C0217b(c0217b, w.a, c0217b.c, c0217b.e);
                                        } else if (z2) {
                                            int i5 = this.g.i();
                                            this.g.f(this.h);
                                            this.d.getClass();
                                            this.g.f(i5);
                                            c0217b3 = new C0217b(c0217b, w.a, c0217b.c, c0217b.e);
                                        } else {
                                            c0217b2 = new C0217b(c0217b, w.a, c0217b.c, l0.b(c0217b.e, new k0(w.b, w.c, z6)));
                                            c0217b3 = c0217b2;
                                        }
                                        break;
                                    case 6:
                                        c0217b3 = new C0217b(c0217b, ((C0230o) t0VarD).a, c0217b.c, c0217b.e);
                                        break;
                                    default:
                                        c0217b3 = c0217b2;
                                        break;
                                }
                            } else {
                                v = (V) t0VarD;
                                if (z4 || !z5) {
                                    c0217b3 = new C0217b(c0217b, v.a, c0217b.c, c0217b.e);
                                } else {
                                    if (z2) {
                                        int i6 = this.g.i();
                                        this.g.f(this.h);
                                        boolean zH = this.d.h(v.b);
                                        this.g.f(i6);
                                        if (zH) {
                                            c0217b3 = new C0217b(c0217b, v.a, c0217b.c, c0217b.e);
                                        }
                                    } else {
                                        c0217b2 = new C0217b(c0217b, v.a, c0217b.c, l0.b(c0217b.e, new j0(v.b)));
                                    }
                                    c0217b3 = c0217b2;
                                }
                            }
                            if (c0217b3 == null) {
                                if (c0217b.a instanceof e0) {
                                    bVar = this.j;
                                    if (bVar != null && bVar.b() && ((C0238x) t0VarD).e() == this.j.d.c) {
                                        c0217b3.d |= 1073741824;
                                    }
                                    c0217b3.d++;
                                    if (!set.add(c0217b3)) {
                                        c0221f.g = true;
                                        i3 = i - 1;
                                        i2 = i3;
                                        f(c0217b3, c0221f, set, z4, z2, i2, z3);
                                    }
                                } else if (!t0VarD.b() || set.add(c0217b3)) {
                                    if ((t0VarD instanceof f0) || i < 0) {
                                        i2 = i;
                                    } else {
                                        i3 = i + 1;
                                        i2 = i3;
                                    }
                                    f(c0217b3, c0221f, set, z4, z2, i2, z3);
                                }
                            }
                        } else {
                            if (k) {
                                z7 = false;
                            } else {
                                AbstractC0228m abstractC0228m2 = c0217b.a;
                                if (abstractC0228m2.c() != 10 || !((p0) abstractC0228m2).j || c0217b.c.f() || c0217b.c.e()) {
                                    z7 = false;
                                } else {
                                    int iH = c0217b.c.h();
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 >= iH) {
                                            C0234t c0234t = (C0234t) this.a.a.get(((AbstractC0235u) abstractC0228m2.d(0).a).i.b);
                                            int i8 = 0;
                                            while (true) {
                                                if (i8 < iH) {
                                                    AbstractC0228m abstractC0228m3 = (AbstractC0228m) this.a.a.get(c0217b.c.d(i8));
                                                    if (abstractC0228m3.b() == 1 && abstractC0228m3.d(0).b()) {
                                                        AbstractC0228m abstractC0228m4 = abstractC0228m3.d(0).a;
                                                        if ((abstractC0228m3.c() == 8 && abstractC0228m4 == abstractC0228m2) || abstractC0228m3 == c0234t || abstractC0228m4 == c0234t || (abstractC0228m4.c() == 8 && abstractC0228m4.b() == 1 && abstractC0228m4.d(0).b() && abstractC0228m4.d(0).a == abstractC0228m2)) {
                                                            i8++;
                                                        }
                                                    }
                                                } else {
                                                    z7 = true;
                                                }
                                            }
                                        } else if (((AbstractC0228m) this.a.a.get(c0217b.c.d(i7))).c == abstractC0228m2.c) {
                                            i7++;
                                        }
                                        z7 = false;
                                    }
                                }
                            }
                            if (!z7) {
                                t0VarD = abstractC0228m.d(i4);
                                if (t0VarD instanceof C0230o) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (i == 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                iA = t0VarD.a();
                                c0217b2 = null;
                                if (iA != 10) {
                                    switch (iA) {
                                        case 1:
                                            c0217b3 = new C0217b(c0217b, t0VarD.a, c0217b.c, c0217b.e);
                                            break;
                                        case 2:
                                        case 5:
                                        case 7:
                                            if (z3) {
                                                c0217b3 = c0217b2;
                                            } else {
                                                c0217b3 = c0217b2;
                                            }
                                            break;
                                        case 3:
                                            f0 f0Var2 = (f0) t0VarD;
                                            c0217b2 = new C0217b(c0217b, f0Var2.a, n0.i(c0217b.c, f0Var2.c.b), c0217b.e);
                                            c0217b3 = c0217b2;
                                            break;
                                        case 4:
                                            w = (W) t0VarD;
                                            if (z4) {
                                                c0217b3 = new C0217b(c0217b, w.a, c0217b.c, c0217b.e);
                                            } else {
                                                c0217b3 = new C0217b(c0217b, w.a, c0217b.c, c0217b.e);
                                            }
                                            break;
                                        case 6:
                                            c0217b3 = new C0217b(c0217b, ((C0230o) t0VarD).a, c0217b.c, c0217b.e);
                                            break;
                                        default:
                                            c0217b3 = c0217b2;
                                            break;
                                    }
                                } else {
                                    v = (V) t0VarD;
                                    if (z4) {
                                        c0217b3 = new C0217b(c0217b, v.a, c0217b.c, c0217b.e);
                                    } else {
                                        c0217b3 = new C0217b(c0217b, v.a, c0217b.c, c0217b.e);
                                    }
                                }
                                if (c0217b3 == null) {
                                    if (c0217b.a instanceof e0) {
                                        bVar = this.j;
                                        if (bVar != null) {
                                            c0217b3.d |= 1073741824;
                                        }
                                        c0217b3.d++;
                                        if (!set.add(c0217b3)) {
                                            c0221f.g = true;
                                            i3 = i - 1;
                                            i2 = i3;
                                            f(c0217b3, c0221f, set, z4, z2, i2, z3);
                                        }
                                    } else {
                                        if (!t0VarD.b()) {
                                        }
                                        if (t0VarD instanceof f0) {
                                        }
                                        i2 = i;
                                        f(c0217b3, c0221f, set, z4, z2, i2, z3);
                                    }
                                }
                            }
                        }
                    }
                }

                /* JADX WARN: Code duplicated, block: B:74:0x0143  */
                /* JADX WARN: Code duplicated, block: B:77:0x014d A[LOOP:5: B:75:0x0147->B:77:0x014d, LOOP_END] */
                protected final C0221f h(C0221f c0221f, int i, boolean z) {
                    int i2;
                    Iterator it;
                    if (this.f == null) {
                        this.f = new d<>();
                    }
                    C0221f c0221f2 = new C0221f(z);
                    Iterator<C0217b> it2 = c0221f.iterator();
                    ArrayList arrayList = null;
                    while (true) {
                        i2 = 0;
                        if (!it2.hasNext()) {
                            break;
                        }
                        C0217b next = it2.next();
                        AbstractC0228m abstractC0228m = next.a;
                        if (!(abstractC0228m instanceof e0)) {
                            int iB = abstractC0228m.b();
                            while (i2 < iB) {
                                t0 t0VarD = next.a.d(i2);
                                AbstractC0228m abstractC0228m2 = t0VarD.d(i, this.a.f) ? t0VarD.a : null;
                                if (abstractC0228m2 != null) {
                                    c0221f2.a(new C0217b(next, abstractC0228m2, next.c, next.e), this.f);
                                }
                                i2++;
                            }
                        } else if (z || i == -1) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(next);
                        }
                    }
                    C0221f c0221f3 = (arrayList != null || i == -1 || (c0221f2.size() != 1 && o(c0221f2) == 0)) ? null : c0221f2;
                    if (c0221f3 == null) {
                        C0221f c0221f4 = new C0221f(z);
                        HashSet hashSet = new HashSet();
                        boolean z2 = i == -1;
                        Iterator<C0217b> it3 = c0221f2.iterator();
                        while (it3.hasNext()) {
                            f(it3.next(), c0221f4, hashSet, false, z, 0, z2);
                            c0221f4 = c0221f4;
                        }
                        c0221f3 = c0221f4;
                    }
                    if (i == -1) {
                        boolean z3 = c0221f3 == c0221f2;
                        if (!b0.a(c0221f3)) {
                            C0221f c0221f5 = new C0221f(c0221f3.h);
                            for (C0217b c0217b : c0221f3) {
                                AbstractC0228m abstractC0228m3 = c0217b.a;
                                if (abstractC0228m3 instanceof e0) {
                                    c0221f5.a(c0217b, this.f);
                                } else if (z3 && abstractC0228m3.d && this.a.e(abstractC0228m3).d(-2)) {
                                    c0221f5.a(new C0217b(c0217b, this.a.d[c0217b.a.c], c0217b.c, c0217b.e), this.f);
                                }
                            }
                            c0221f3 = c0221f5;
                        }
                    }
                    if (arrayList != null) {
                        if (z) {
                            Iterator<C0217b> it4 = c0221f3.iterator();
                            while (it4.hasNext()) {
                                if (it4.next().a instanceof e0) {
                                    i2 = 1;
                                    break;
                                }
                            }
                            if (i2 == 0) {
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    c0221f3.a((C0217b) it.next(), this.f);
                                }
                            }
                        } else {
                            it = arrayList.iterator();
                            while (it.hasNext()) {
                                c0221f3.a((C0217b) it.next(), this.f);
                            }
                        }
                    }
                    if (c0221f3.isEmpty()) {
                        return null;
                    }
                    return c0221f3;
                }

                protected final C0221f i(AbstractC0228m abstractC0228m, D d, boolean z) {
                    X xA = X.a(this.a, d);
                    C0221f c0221f = new C0221f(z);
                    int i = 0;
                    while (i < abstractC0228m.b()) {
                        int i2 = i + 1;
                        f(new C0217b(abstractC0228m.d(i).a, i2, xA, l0.a), c0221f, new HashSet(), true, z, 0, false);
                        i = i2;
                    }
                    return c0221f;
                }

                protected final BitSet j(com.github.catvod.spider.merge.FM.p025z.d[] dVarArr, y yVar) {
                    BitSet bitSet = new BitSet();
                    for (com.github.catvod.spider.merge.FM.p025z.d dVar : dVarArr) {
                        l0 l0Var = dVar.a;
                        if (l0Var == l0.a || k(l0Var, yVar)) {
                            bitSet.set(dVar.b);
                        }
                    }
                    return bitSet;
                }

                protected final boolean k(l0 l0Var, y yVar) {
                    return l0Var.c(this.d, yVar);
                }

                /* JADX WARN: Code duplicated, block: B:46:0x00c0  */
                /* JADX WARN: Type inference failed for: r4v0 */
                /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
                /* JADX WARN: Type inference failed for: r4v32 */
                protected final int l(b bVar, e eVar, H h, int i, y yVar) {
                    boolean z;
                    BitSet bitSet;
                    C0221f c0221fH;
                    int i2;
                    boolean z2;
                    boolean z3;
                    boolean z4;
                    boolean z5;
                    BitSet bitSet2;
                    int i3;
                    ?? r4 = 1;
                    int iH = h.h(1);
                    e eVar2 = eVar;
                    while (true) {
                        e[] eVarArr = eVar2.c;
                        e eVarC = (eVarArr == null || (i3 = iH + 1) < 0 || i3 >= eVarArr.length) ? null : eVarArr[i3];
                        if (eVarC == null) {
                            C0221f c0221fH2 = h(eVar2.b, iH, false);
                            if (c0221fH2 == null) {
                                eVarC = AbstractC0227l.c;
                                c(bVar, eVar2, iH, eVarC);
                            } else {
                                e eVar3 = new e(c0221fH2);
                                int iO = o(c0221fH2);
                                if (iO != 0) {
                                    eVar3.d = r4;
                                    eVar3.b.d = iO;
                                    eVar3.e = iO;
                                } else {
                                    if (!b0.a(c0221fH2)) {
                                        Iterator it = ((ArrayList) b0.b(c0221fH2)).iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                z4 = false;
                                                break;
                                            }
                                            if (((BitSet) it.next()).cardinality() > r4) {
                                                z4 = true;
                                                break;
                                            }
                                        }
                                        if (z4) {
                                            HashMap map = new HashMap();
                                            for (C0217b c0217b : c0221fH2) {
                                                BitSet bitSet3 = (BitSet) map.get(c0217b.a);
                                                if (bitSet3 == null) {
                                                    bitSet3 = new BitSet();
                                                    map.put(c0217b.a, bitSet3);
                                                }
                                                bitSet3.set(c0217b.b);
                                            }
                                            Iterator it2 = map.values().iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    z5 = false;
                                                    break;
                                                }
                                                if (((BitSet) it2.next()).cardinality() == r4) {
                                                    z5 = true;
                                                    break;
                                                }
                                            }
                                            z3 = z5 ? false : true;
                                        }
                                    }
                                    if (z3) {
                                        C0221f c0221f = eVar3.b;
                                        Collection<BitSet> collectionB = b0.b(c0221fH2);
                                        BitSet bitSet4 = new BitSet();
                                        Iterator it3 = ((ArrayList) collectionB).iterator();
                                        while (it3.hasNext()) {
                                            bitSet4.or((BitSet) it3.next());
                                        }
                                        c0221f.e = bitSet4;
                                        eVar3.g = r4;
                                        eVar3.d = r4;
                                        eVar3.e = eVar3.b.e.nextSetBit(0);
                                    }
                                }
                                if (eVar3.d && eVar3.b.f) {
                                    int iB = this.a.b(bVar.c).b();
                                    C0221f c0221f2 = eVar3.b;
                                    if (c0221f2.d != 0) {
                                        bitSet2 = new BitSet();
                                        bitSet2.set(c0221f2.d);
                                    } else {
                                        bitSet2 = c0221f2.e;
                                    }
                                    l0[] l0VarArr = new l0[iB + 1];
                                    for (C0217b c0217b2 : eVar3.b) {
                                        if (bitSet2.get(c0217b2.b)) {
                                            int i4 = c0217b2.b;
                                            l0VarArr[i4] = l0.e(l0VarArr[i4], c0217b2.e);
                                        }
                                    }
                                    int i5 = 0;
                                    for (int i6 = 1; i6 <= iB; i6++) {
                                        if (l0VarArr[i6] == null) {
                                            l0VarArr[i6] = l0.a;
                                        } else if (l0VarArr[i6] != l0.a) {
                                            i5++;
                                        }
                                    }
                                    if (i5 == 0) {
                                        l0VarArr = null;
                                    }
                                    if (l0VarArr != null) {
                                        ArrayList arrayList = new ArrayList();
                                        boolean z6 = false;
                                        for (int i7 = 1; i7 < l0VarArr.length; i7++) {
                                            l0 l0Var = l0VarArr[i7];
                                            if (bitSet2 != null && bitSet2.get(i7)) {
                                                arrayList.add(new com.github.catvod.spider.merge.FM.p025z.d(l0Var, i7));
                                            }
                                            if (l0Var != l0.a) {
                                                z6 = true;
                                            }
                                        }
                                        eVar3.h = !z6 ? null : (com.github.catvod.spider.merge.FM.p025z.d[]) arrayList.toArray(new com.github.catvod.spider.merge.FM.p025z.d[arrayList.size()]);
                                        eVar3.e = 0;
                                    } else {
                                        eVar3.e = bitSet2.nextSetBit(0);
                                    }
                                    if (eVar3.h != null) {
                                        eVar3.e = 0;
                                    }
                                }
                                eVarC = c(bVar, eVar2, iH, eVar3);
                            }
                        }
                        if (eVarC == AbstractC0227l.c) {
                            v vVarP = p(h, yVar, eVar2.b, i);
                            h.f(i);
                            int iN = n(eVar2.b, yVar);
                            if (iN != 0) {
                                return iN;
                            }
                            throw vVarP;
                        }
                        if (eVarC.g) {
                            BitSet bitSet5 = eVarC.b.e;
                            if (eVarC.h != null) {
                                int i8 = h.i();
                                if (i8 != i) {
                                    h.f(i);
                                }
                                BitSet bitSetJ = j(eVarC.h, yVar);
                                z = true;
                                if (bitSetJ.cardinality() == 1) {
                                    return bitSetJ.nextSetBit(0);
                                }
                                if (i8 != i) {
                                    h.f(i8);
                                }
                                bitSet = bitSetJ;
                            } else {
                                z = true;
                                bitSet = bitSet5;
                            }
                            C0221f c0221fI = i(bVar.d, yVar, z);
                            C0221f c0221f3 = eVarC.b;
                            int i9 = h.i();
                            x xVar = this.d;
                            if (xVar != null) {
                                ((z) xVar.e()).d(this.d, bVar, i, i9, bitSet, c0221f3);
                            }
                            h.f(i);
                            boolean z7 = true;
                            int iH2 = h.h(1);
                            while (true) {
                                c0221fH = h(c0221fI, iH2, z7);
                                if (c0221fH == null) {
                                    v vVarP2 = p(h, yVar, c0221fI, i);
                                    h.f(i);
                                    int iN2 = n(c0221fI, yVar);
                                    if (iN2 != 0) {
                                        return iN2;
                                    }
                                    throw vVarP2;
                                }
                                Collection<BitSet> collectionB2 = b0.b(c0221fH);
                                int iO2 = o(c0221fH);
                                c0221fH.d = iO2;
                                if (iO2 != 0) {
                                    i2 = iO2;
                                    break;
                                }
                                int iC = b0.c(collectionB2);
                                if (iC != 0) {
                                    i2 = iC;
                                    break;
                                }
                                if (iH2 != -1) {
                                    h.j();
                                    iH2 = h.h(1);
                                }
                                c0221fI = c0221fH;
                                z7 = true;
                            }
                            int i10 = c0221fH.d;
                            int i11 = h.i();
                            if (i10 != 0) {
                                x xVar2 = this.d;
                                if (xVar2 != null) {
                                    ((z) xVar2.e()).c(this.d, bVar, i, i11, i2, c0221fH);
                                }
                            } else {
                                BitSet bitSet6 = new BitSet();
                                Iterator<C0217b> it4 = c0221fH.c.iterator();
                                while (it4.hasNext()) {
                                    bitSet6.set(it4.next().b);
                                }
                                q(bVar, i, i11, bitSet6, c0221fH);
                            }
                            return i2;
                        }
                        if (eVarC.d) {
                            if (eVarC.h == null) {
                                return eVarC.e;
                            }
                            int i12 = h.i();
                            h.f(i);
                            BitSet bitSetJ2 = j(eVarC.h, yVar);
                            int iCardinality = bitSetJ2.cardinality();
                            if (iCardinality == 0) {
                                throw p(h, yVar, eVarC.b, i);
                            }
                            if (iCardinality == 1) {
                                return bitSetJ2.nextSetBit(0);
                            }
                            q(bVar, i, i12, bitSetJ2, eVarC.b);
                            return bitSetJ2.nextSetBit(0);
                        }
                        if (iH != -1) {
                            h.j();
                            z2 = true;
                            iH = h.h(1);
                        } else {
                            z2 = true;
                        }
                        eVar2 = eVarC;
                        r4 = z2;
                    }
                }

                protected final int m(C0221f c0221f) {
                    k kVar = new k(new int[0]);
                    for (C0217b c0217b : c0221f) {
                        if (c0217b.b() > 0 || ((c0217b.a instanceof e0) && c0217b.c.e())) {
                            kVar.a(c0217b.b);
                        }
                    }
                    if (kVar.j() == 0) {
                        return 0;
                    }
                    return kVar.e();
                }

                protected final int n(C0221f c0221f, y yVar) {
                    int iM;
                    C0221f c0221f2 = new C0221f(c0221f.h);
                    C0221f c0221f3 = new C0221f(c0221f.h);
                    for (C0217b c0217b : c0221f) {
                        l0 l0Var = c0217b.e;
                        if (l0Var == l0.a || k(l0Var, yVar)) {
                            c0221f2.a(c0217b, null);
                        } else {
                            c0221f3.a(c0217b, null);
                        }
                    }
                    int iM2 = m(c0221f2);
                    if (iM2 != 0) {
                        return iM2;
                    }
                    if (c0221f3.size() <= 0 || (iM = m(c0221f3)) == 0) {
                        return 0;
                    }
                    return iM;
                }

                protected final v p(H h, y yVar, C0221f c0221f, int i) {
                    return new v(this.d, h, h.get(i), h.g(1), yVar);
                }

                protected final void q(b bVar, int i, int i2, BitSet bitSet, C0221f c0221f) {
                    x xVar = this.d;
                    if (xVar != null) {
                        ((z) xVar.e()).a(this.d, bVar, i, i2, bitSet, c0221f);
                    }
                }
            }
