            package com.github.catvod.spider.merge.u;

            import java.util.ArrayList;
            import java.util.BitSet;
            import java.util.Collection;
            import java.util.HashMap;
            import java.util.HashSet;
            import java.util.Iterator;
            import java.util.Set;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class M extends AbstractC0319h {
                public static final boolean k;
                protected final com.github.catvod.spider.merge.t.t d;
                public final com.github.catvod.spider.merge.v.b[] e;
                protected com.github.catvod.spider.merge.w.c<S, S, S> f;
                protected com.github.catvod.spider.merge.t.C g;
                protected int h;
                protected com.github.catvod.spider.merge.t.u i;
                protected com.github.catvod.spider.merge.v.b j;

                static {
                    String str;
                    try {
                        str = System.getenv("TURN_OFF_LR_LOOP_ENTRY_BRANCH_OPT");
                    } catch (SecurityException unused) {
                        str = null;
                    }
                    k = Boolean.parseBoolean(str);
                }

                public M(com.github.catvod.spider.merge.t.t tVar, C0312a c0312a, com.github.catvod.spider.merge.v.b[] bVarArr, T t) {
                    super(c0312a, t);
                    this.d = tVar;
                    this.e = bVarArr;
                }

                protected static int o(C0314c c0314c) {
                    int i = 0;
                    for (C0313b c0313b : c0314c) {
                        if (i == 0) {
                            i = c0313b.b;
                        } else if (c0313b.b != i) {
                            return 0;
                        }
                    }
                    return i;
                }

                @Override // com.github.catvod.spider.merge.u.AbstractC0319h
                public final void a() {
                }

                /* JADX WARN: Multi-variable type inference failed */
                public final int b(com.github.catvod.spider.merge.t.C c, int i, com.github.catvod.spider.merge.t.u uVar) {
                    this.g = c;
                    this.h = c.h();
                    this.i = uVar;
                    com.github.catvod.spider.merge.v.b bVar = this.e[i];
                    this.j = bVar;
                    c.c();
                    int i2 = this.h;
                    try {
                        com.github.catvod.spider.merge.v.d dVarA = bVar.b() ? bVar.a(this.d.o()) : bVar.b;
                        if (dVarA == null) {
                            if (uVar == null) {
                                uVar = com.github.catvod.spider.merge.t.y.c;
                            }
                            C0314c c0314cI = i(bVar.d, com.github.catvod.spider.merge.t.y.c, false);
                            if (bVar.b()) {
                                bVar.b.b = c0314cI;
                                dVarA = d(bVar, new com.github.catvod.spider.merge.v.d(e(c0314cI)));
                                bVar.c(this.d.o(), dVarA);
                            } else {
                                dVarA = d(bVar, new com.github.catvod.spider.merge.v.d(c0314cI));
                                bVar.b = dVarA;
                            }
                        }
                        return l(bVar, dVarA, c, i2, uVar);
                    } finally {
                        this.f = null;
                        this.j = null;
                        c.e(i2);
                        c.release();
                    }
                }

                protected final com.github.catvod.spider.merge.v.d c(com.github.catvod.spider.merge.v.b bVar, com.github.catvod.spider.merge.v.d dVar, int i, com.github.catvod.spider.merge.v.d dVar2) {
                    if (dVar2 == null) {
                        return null;
                    }
                    com.github.catvod.spider.merge.v.d dVarD = d(bVar, dVar2);
                    if (i < -1 || i > this.a.f) {
                        return dVarD;
                    }
                    synchronized (dVar) {
                        if (dVar.c == null) {
                            dVar.c = new com.github.catvod.spider.merge.v.d[this.a.f + 1 + 1];
                        }
                        dVar.c[i + 1] = dVarD;
                    }
                    return dVarD;
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.v.d, com.github.catvod.spider.merge.v.d>] */
                /* JADX WARN: Type inference failed for: r1v3, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.v.d, com.github.catvod.spider.merge.v.d>] */
                /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.v.d, com.github.catvod.spider.merge.v.d>] */
                protected final com.github.catvod.spider.merge.v.d d(com.github.catvod.spider.merge.v.b bVar, com.github.catvod.spider.merge.v.d dVar) {
                    if (dVar == AbstractC0319h.c) {
                        return dVar;
                    }
                    synchronized (bVar.a) {
                        com.github.catvod.spider.merge.v.d dVar2 = (com.github.catvod.spider.merge.v.d) bVar.a.get(dVar);
                        if (dVar2 != null) {
                            return dVar2;
                        }
                        dVar.a = bVar.a.size();
                        C0314c c0314c = dVar.b;
                        if (!c0314c.a) {
                            c0314c.b(this);
                            C0314c c0314c2 = dVar.b;
                            c0314c2.a = true;
                            c0314c2.b = null;
                        }
                        bVar.a.put(dVar, dVar);
                        return dVar;
                    }
                }

                protected final C0314c e(C0314c c0314c) {
                    S s;
                    b0 b0VarD;
                    HashMap map = new HashMap();
                    C0314c c0314c2 = new C0314c(c0314c.h);
                    for (C0313b c0313b : c0314c) {
                        if (c0313b.b == 1 && (b0VarD = c0313b.e.d(this.d, this.i)) != null) {
                            map.put(Integer.valueOf(c0313b.a.b), c0313b.c);
                            if (b0VarD != c0313b.e) {
                                c0314c2.a(new C0313b(c0313b, c0313b.a, c0313b.c, b0VarD), this.f);
                            } else {
                                c0314c2.a(c0313b, this.f);
                            }
                        }
                    }
                    for (C0313b c0313b2 : c0314c) {
                        if (c0313b2.b != 1 && (c0313b2.c() || (s = (S) map.get(Integer.valueOf(c0313b2.a.b))) == null || !s.equals(c0313b2.c))) {
                            c0314c2.a(c0313b2, this.f);
                        }
                    }
                    return c0314c2;
                }

                /* JADX WARN: Type inference failed for: r0v11, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                protected final void f(C0313b c0313b, C0314c c0314c, Set<C0313b> set, boolean z, boolean z2, int i, boolean z3) {
                    if (c0313b.a instanceof Z) {
                        if (!c0313b.c.f()) {
                            for (int i2 = 0; i2 < c0313b.c.h(); i2++) {
                                if (c0313b.c.d(i2) != Integer.MAX_VALUE) {
                                    C0313b c0313b2 = new C0313b((AbstractC0320i) this.a.a.get(c0313b.c.d(i2)), c0313b.b, c0313b.c.c(i2), c0313b.e);
                                    c0313b2.d = c0313b.d;
                                    f(c0313b2, c0314c, set, z, z2, i - 1, z3);
                                } else if (z2) {
                                    c0314c.a(new C0313b(c0313b, c0313b.a, S.b, c0313b.e), this.f);
                                } else {
                                    g(c0313b, c0314c, set, z, z2, i, z3);
                                }
                            }
                            return;
                        }
                        if (z2) {
                            c0314c.a(c0313b, this.f);
                            return;
                        }
                    }
                    g(c0313b, c0314c, set, z, z2, i, z3);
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
  0x01da: PHI (r5v5 com.github.catvod.spider.merge.u.b) = 
  (r5v3 com.github.catvod.spider.merge.u.b)
  (r5v0 com.github.catvod.spider.merge.u.b)
  (r5v0 com.github.catvod.spider.merge.u.b)
  (r5v0 com.github.catvod.spider.merge.u.b)
  (r5v0 com.github.catvod.spider.merge.u.b)
  (r5v10 com.github.catvod.spider.merge.u.b)
  (r5v13 com.github.catvod.spider.merge.u.b)
 binds: [B:93:0x01dc, B:90:0x01cc, B:66:0x0101, B:80:0x0188, B:82:0x018f, B:79:0x0171, B:77:0x014a] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:94:0x01f3  */
                /* JADX WARN: Code duplicated, block: B:96:0x0200  */
                /* JADX WARN: Code duplicated, block: B:98:0x0206  */
                /* JADX WARN: Type inference failed for: r5v20, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                /* JADX WARN: Type inference failed for: r5v25, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                /* JADX WARN: Type inference failed for: r7v6, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                protected final void g(C0313b c0313b, C0314c c0314c, Set<C0313b> set, boolean z, boolean z2, int i, boolean z3) {
                    i0 i0VarD;
                    boolean z4;
                    boolean z5;
                    int iA;
                    C0313b c0313b2;
                    P p;
                    C0313b c0313b3;
                    int i2;
                    int i3;
                    com.github.catvod.spider.merge.v.b bVar;
                    Q q;
                    boolean z6;
                    boolean z7;
                    AbstractC0320i abstractC0320i = c0313b.a;
                    if (!abstractC0320i.d) {
                        c0314c.a(c0313b, this.f);
                    }
                    for (int i4 = 0; i4 < abstractC0320i.b(); i4++) {
                        if (i4 != 0) {
                            i0VarD = abstractC0320i.d(i4);
                            if ((i0VarD instanceof C0322k) && z) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (i == 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            iA = i0VarD.a();
                            c0313b2 = null;
                            if (iA != 10) {
                                switch (iA) {
                                    case 1:
                                        c0313b3 = new C0313b(c0313b, i0VarD.a, c0313b.c, c0313b.e);
                                        break;
                                    case 2:
                                    case 5:
                                    case 7:
                                        if (z3 || !i0VarD.d(-1, 1)) {
                                            c0313b3 = c0313b2;
                                        } else {
                                            c0313b3 = new C0313b(c0313b, i0VarD.a, c0313b.c, c0313b.e);
                                        }
                                        break;
                                    case 3:
                                        a0 a0Var = (a0) i0VarD;
                                        c0313b2 = new C0313b(c0313b, a0Var.a, d0.i(c0313b.c, a0Var.c.b), c0313b.e);
                                        c0313b3 = c0313b2;
                                        break;
                                    case 4:
                                        q = (Q) i0VarD;
                                        if (z4 || ((z6 = q.d) && !(z6 && z5))) {
                                            c0313b3 = new C0313b(c0313b, q.a, c0313b.c, c0313b.e);
                                        } else if (z2) {
                                            int iH = this.g.h();
                                            this.g.e(this.h);
                                            this.d.getClass();
                                            this.g.e(iH);
                                            c0313b3 = new C0313b(c0313b, q.a, c0313b.c, c0313b.e);
                                        } else {
                                            c0313b2 = new C0313b(c0313b, q.a, c0313b.c, b0.b(c0313b.e, new b0.e(q.b, q.c, z6)));
                                            c0313b3 = c0313b2;
                                        }
                                        break;
                                    case 6:
                                        c0313b3 = new C0313b(c0313b, ((C0322k) i0VarD).a, c0313b.c, c0313b.e);
                                        break;
                                    default:
                                        c0313b3 = c0313b2;
                                        break;
                                }
                            } else {
                                p = (P) i0VarD;
                                if (z4 || !z5) {
                                    c0313b3 = new C0313b(c0313b, p.a, c0313b.c, c0313b.e);
                                } else {
                                    if (z2) {
                                        int iH2 = this.g.h();
                                        this.g.e(this.h);
                                        boolean zG = this.d.g(p.b);
                                        this.g.e(iH2);
                                        if (zG) {
                                            c0313b3 = new C0313b(c0313b, p.a, c0313b.c, c0313b.e);
                                        }
                                    } else {
                                        c0313b2 = new C0313b(c0313b, p.a, c0313b.c, b0.b(c0313b.e, new b0.d(p.b)));
                                    }
                                    c0313b3 = c0313b2;
                                }
                            }
                            if (c0313b3 == null) {
                                if (c0313b.a instanceof Z) {
                                    bVar = this.j;
                                    if (bVar != null && bVar.b() && ((C0330t) i0VarD).e() == this.j.d.c) {
                                        c0313b3.d |= 1073741824;
                                    }
                                    c0313b3.d++;
                                    if (!set.add(c0313b3)) {
                                        c0314c.g = true;
                                        i3 = i - 1;
                                        i2 = i3;
                                        f(c0313b3, c0314c, set, z4, z2, i2, z3);
                                    }
                                } else if (!i0VarD.b() || set.add(c0313b3)) {
                                    if ((i0VarD instanceof a0) || i < 0) {
                                        i2 = i;
                                    } else {
                                        i3 = i + 1;
                                        i2 = i3;
                                    }
                                    f(c0313b3, c0314c, set, z4, z2, i2, z3);
                                }
                            }
                        } else {
                            if (k) {
                                z7 = false;
                            } else {
                                AbstractC0320i abstractC0320i2 = c0313b.a;
                                if (abstractC0320i2.c() != 10 || !((f0) abstractC0320i2).j || c0313b.c.f() || c0313b.c.e()) {
                                    z7 = false;
                                } else {
                                    int iH3 = c0313b.c.h();
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= iH3) {
                                            C0327p c0327p = (C0327p) this.a.a.get(((AbstractC0328q) abstractC0320i2.d(0).a).i.b);
                                            int i6 = 0;
                                            while (true) {
                                                if (i6 < iH3) {
                                                    AbstractC0320i abstractC0320i3 = (AbstractC0320i) this.a.a.get(c0313b.c.d(i6));
                                                    if (abstractC0320i3.b() == 1 && abstractC0320i3.d(0).b()) {
                                                        AbstractC0320i abstractC0320i4 = abstractC0320i3.d(0).a;
                                                        if ((abstractC0320i3.c() == 8 && abstractC0320i4 == abstractC0320i2) || abstractC0320i3 == c0327p || abstractC0320i4 == c0327p || (abstractC0320i4.c() == 8 && abstractC0320i4.b() == 1 && abstractC0320i4.d(0).b() && abstractC0320i4.d(0).a == abstractC0320i2)) {
                                                            i6++;
                                                        }
                                                    }
                                                } else {
                                                    z7 = true;
                                                }
                                            }
                                        } else if (((AbstractC0320i) this.a.a.get(c0313b.c.d(i5))).c == abstractC0320i2.c) {
                                            i5++;
                                        }
                                        z7 = false;
                                    }
                                }
                            }
                            if (!z7) {
                                i0VarD = abstractC0320i.d(i4);
                                if (i0VarD instanceof C0322k) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (i == 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                iA = i0VarD.a();
                                c0313b2 = null;
                                if (iA != 10) {
                                    switch (iA) {
                                        case 1:
                                            c0313b3 = new C0313b(c0313b, i0VarD.a, c0313b.c, c0313b.e);
                                            break;
                                        case 2:
                                        case 5:
                                        case 7:
                                            if (z3) {
                                                c0313b3 = c0313b2;
                                            } else {
                                                c0313b3 = c0313b2;
                                            }
                                            break;
                                        case 3:
                                            a0 a0Var2 = (a0) i0VarD;
                                            c0313b2 = new C0313b(c0313b, a0Var2.a, d0.i(c0313b.c, a0Var2.c.b), c0313b.e);
                                            c0313b3 = c0313b2;
                                            break;
                                        case 4:
                                            q = (Q) i0VarD;
                                            if (z4) {
                                                c0313b3 = new C0313b(c0313b, q.a, c0313b.c, c0313b.e);
                                            } else {
                                                c0313b3 = new C0313b(c0313b, q.a, c0313b.c, c0313b.e);
                                            }
                                            break;
                                        case 6:
                                            c0313b3 = new C0313b(c0313b, ((C0322k) i0VarD).a, c0313b.c, c0313b.e);
                                            break;
                                        default:
                                            c0313b3 = c0313b2;
                                            break;
                                    }
                                } else {
                                    p = (P) i0VarD;
                                    if (z4) {
                                        c0313b3 = new C0313b(c0313b, p.a, c0313b.c, c0313b.e);
                                    } else {
                                        c0313b3 = new C0313b(c0313b, p.a, c0313b.c, c0313b.e);
                                    }
                                }
                                if (c0313b3 == null) {
                                    if (c0313b.a instanceof Z) {
                                        bVar = this.j;
                                        if (bVar != null) {
                                            c0313b3.d |= 1073741824;
                                        }
                                        c0313b3.d++;
                                        if (!set.add(c0313b3)) {
                                            c0314c.g = true;
                                            i3 = i - 1;
                                            i2 = i3;
                                            f(c0313b3, c0314c, set, z4, z2, i2, z3);
                                        }
                                    } else {
                                        if (!i0VarD.b()) {
                                        }
                                        if (i0VarD instanceof a0) {
                                        }
                                        i2 = i;
                                        f(c0313b3, c0314c, set, z4, z2, i2, z3);
                                    }
                                }
                            }
                        }
                    }
                }

                /* JADX WARN: Code duplicated, block: B:74:0x0143  */
                /* JADX WARN: Code duplicated, block: B:77:0x014d A[LOOP:5: B:75:0x0147->B:77:0x014d, LOOP_END] */
                protected final C0314c h(C0314c c0314c, int i, boolean z) {
                    int i2;
                    Iterator it;
                    if (this.f == null) {
                        this.f = new com.github.catvod.spider.merge.w.c<>();
                    }
                    C0314c c0314c2 = new C0314c(z);
                    Iterator<C0313b> it2 = c0314c.iterator();
                    ArrayList arrayList = null;
                    while (true) {
                        i2 = 0;
                        if (!it2.hasNext()) {
                            break;
                        }
                        C0313b next = it2.next();
                        AbstractC0320i abstractC0320i = next.a;
                        if (!(abstractC0320i instanceof Z)) {
                            int iB = abstractC0320i.b();
                            while (i2 < iB) {
                                i0 i0VarD = next.a.d(i2);
                                AbstractC0320i abstractC0320i2 = i0VarD.d(i, this.a.f) ? i0VarD.a : null;
                                if (abstractC0320i2 != null) {
                                    c0314c2.a(new C0313b(next, abstractC0320i2, next.c, next.e), this.f);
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
                    C0314c c0314c3 = (arrayList != null || i == -1 || (c0314c2.size() != 1 && o(c0314c2) == 0)) ? null : c0314c2;
                    if (c0314c3 == null) {
                        C0314c c0314c4 = new C0314c(z);
                        HashSet hashSet = new HashSet();
                        boolean z2 = i == -1;
                        Iterator<C0313b> it3 = c0314c2.iterator();
                        while (it3.hasNext()) {
                            f(it3.next(), c0314c4, hashSet, false, z, 0, z2);
                            c0314c4 = c0314c4;
                        }
                        c0314c3 = c0314c4;
                    }
                    if (i == -1) {
                        boolean z3 = c0314c3 == c0314c2;
                        if (!W.a(c0314c3)) {
                            C0314c c0314c5 = new C0314c(c0314c3.h);
                            for (C0313b c0313b : c0314c3) {
                                AbstractC0320i abstractC0320i3 = c0313b.a;
                                if (abstractC0320i3 instanceof Z) {
                                    c0314c5.a(c0313b, this.f);
                                } else if (z3 && abstractC0320i3.d && this.a.e(abstractC0320i3).d(-2)) {
                                    c0314c5.a(new C0313b(c0313b, this.a.d[c0313b.a.c], c0313b.c, c0313b.e), this.f);
                                }
                            }
                            c0314c3 = c0314c5;
                        }
                    }
                    if (arrayList != null) {
                        if (z) {
                            Iterator<C0313b> it4 = c0314c3.iterator();
                            while (it4.hasNext()) {
                                if (it4.next().a instanceof Z) {
                                    i2 = 1;
                                    break;
                                }
                            }
                            if (i2 == 0) {
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    c0314c3.a((C0313b) it.next(), this.f);
                                }
                            }
                        } else {
                            it = arrayList.iterator();
                            while (it.hasNext()) {
                                c0314c3.a((C0313b) it.next(), this.f);
                            }
                        }
                    }
                    if (c0314c3.isEmpty()) {
                        return null;
                    }
                    return c0314c3;
                }

                protected final C0314c i(AbstractC0320i abstractC0320i, com.github.catvod.spider.merge.t.y yVar, boolean z) {
                    S sA = S.a(this.a, yVar);
                    C0314c c0314c = new C0314c(z);
                    int i = 0;
                    while (i < abstractC0320i.b()) {
                        int i2 = i + 1;
                        f(new C0313b(abstractC0320i.d(i).a, i2, sA, b0.a), c0314c, new HashSet(), true, z, 0, false);
                        i = i2;
                    }
                    return c0314c;
                }

                protected final BitSet j(com.github.catvod.spider.merge.v.d.a[] aVarArr, com.github.catvod.spider.merge.t.u uVar) {
                    BitSet bitSet = new BitSet();
                    for (com.github.catvod.spider.merge.v.d.a aVar : aVarArr) {
                        b0 b0Var = aVar.a;
                        if (b0Var == b0.a || k(b0Var, uVar)) {
                            bitSet.set(aVar.b);
                        }
                    }
                    return bitSet;
                }

                protected final boolean k(b0 b0Var, com.github.catvod.spider.merge.t.u uVar) {
                    return b0Var.c(this.d, uVar);
                }

                /* JADX WARN: Code duplicated, block: B:46:0x00c0  */
                /* JADX WARN: Type inference failed for: r4v0 */
                /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
                /* JADX WARN: Type inference failed for: r4v32 */
                protected final int l(com.github.catvod.spider.merge.v.b bVar, com.github.catvod.spider.merge.v.d dVar, com.github.catvod.spider.merge.t.C c, int i, com.github.catvod.spider.merge.t.u uVar) {
                    boolean z;
                    BitSet bitSet;
                    C0314c c0314cH;
                    int i2;
                    boolean z2;
                    boolean z3;
                    boolean z4;
                    boolean z5;
                    BitSet bitSet2;
                    int i3;
                    ?? r4 = 1;
                    int iG = c.g(1);
                    com.github.catvod.spider.merge.v.d dVar2 = dVar;
                    while (true) {
                        com.github.catvod.spider.merge.v.d[] dVarArr = dVar2.c;
                        com.github.catvod.spider.merge.v.d dVarC = (dVarArr == null || (i3 = iG + 1) < 0 || i3 >= dVarArr.length) ? null : dVarArr[i3];
                        if (dVarC == null) {
                            C0314c c0314cH2 = h(dVar2.b, iG, false);
                            if (c0314cH2 == null) {
                                dVarC = AbstractC0319h.c;
                                c(bVar, dVar2, iG, dVarC);
                            } else {
                                com.github.catvod.spider.merge.v.d dVar3 = new com.github.catvod.spider.merge.v.d(c0314cH2);
                                int iO = o(c0314cH2);
                                if (iO != 0) {
                                    dVar3.d = r4;
                                    dVar3.b.d = iO;
                                    dVar3.e = iO;
                                } else {
                                    if (!W.a(c0314cH2)) {
                                        Iterator it = ((ArrayList) W.b(c0314cH2)).iterator();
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
                                            for (C0313b c0313b : c0314cH2) {
                                                BitSet bitSet3 = (BitSet) map.get(c0313b.a);
                                                if (bitSet3 == null) {
                                                    bitSet3 = new BitSet();
                                                    map.put(c0313b.a, bitSet3);
                                                }
                                                bitSet3.set(c0313b.b);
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
                                        C0314c c0314c = dVar3.b;
                                        Collection<BitSet> collectionB = W.b(c0314cH2);
                                        BitSet bitSet4 = new BitSet();
                                        Iterator it3 = ((ArrayList) collectionB).iterator();
                                        while (it3.hasNext()) {
                                            bitSet4.or((BitSet) it3.next());
                                        }
                                        c0314c.e = bitSet4;
                                        dVar3.g = r4;
                                        dVar3.d = r4;
                                        dVar3.e = dVar3.b.e.nextSetBit(0);
                                    }
                                }
                                if (dVar3.d && dVar3.b.f) {
                                    int iB = this.a.b(bVar.c).b();
                                    C0314c c0314c2 = dVar3.b;
                                    if (c0314c2.d != 0) {
                                        bitSet2 = new BitSet();
                                        bitSet2.set(c0314c2.d);
                                    } else {
                                        bitSet2 = c0314c2.e;
                                    }
                                    b0[] b0VarArr = new b0[iB + 1];
                                    for (C0313b c0313b2 : dVar3.b) {
                                        if (bitSet2.get(c0313b2.b)) {
                                            int i4 = c0313b2.b;
                                            b0VarArr[i4] = b0.e(b0VarArr[i4], c0313b2.e);
                                        }
                                    }
                                    int i5 = 0;
                                    for (int i6 = 1; i6 <= iB; i6++) {
                                        if (b0VarArr[i6] == null) {
                                            b0VarArr[i6] = b0.a;
                                        } else if (b0VarArr[i6] != b0.a) {
                                            i5++;
                                        }
                                    }
                                    if (i5 == 0) {
                                        b0VarArr = null;
                                    }
                                    if (b0VarArr != null) {
                                        ArrayList arrayList = new ArrayList();
                                        boolean z6 = false;
                                        for (int i7 = 1; i7 < b0VarArr.length; i7++) {
                                            b0 b0Var = b0VarArr[i7];
                                            if (bitSet2 != null && bitSet2.get(i7)) {
                                                arrayList.add(new com.github.catvod.spider.merge.v.d.a(b0Var, i7));
                                            }
                                            if (b0Var != b0.a) {
                                                z6 = true;
                                            }
                                        }
                                        dVar3.h = !z6 ? null : (com.github.catvod.spider.merge.v.d.a[]) arrayList.toArray(new com.github.catvod.spider.merge.v.d.a[arrayList.size()]);
                                        dVar3.e = 0;
                                    } else {
                                        dVar3.e = bitSet2.nextSetBit(0);
                                    }
                                    if (dVar3.h != null) {
                                        dVar3.e = 0;
                                    }
                                }
                                dVarC = c(bVar, dVar2, iG, dVar3);
                            }
                        }
                        if (dVarC == AbstractC0319h.c) {
                            com.github.catvod.spider.merge.t.s sVarP = p(c, uVar, dVar2.b, i);
                            c.e(i);
                            int iN = n(dVar2.b, uVar);
                            if (iN != 0) {
                                return iN;
                            }
                            throw sVarP;
                        }
                        if (dVarC.g) {
                            BitSet bitSet5 = dVarC.b.e;
                            if (dVarC.h != null) {
                                int iH = c.h();
                                if (iH != i) {
                                    c.e(i);
                                }
                                BitSet bitSetJ = j(dVarC.h, uVar);
                                z = true;
                                if (bitSetJ.cardinality() == 1) {
                                    return bitSetJ.nextSetBit(0);
                                }
                                if (iH != i) {
                                    c.e(iH);
                                }
                                bitSet = bitSetJ;
                            } else {
                                z = true;
                                bitSet = bitSet5;
                            }
                            C0314c c0314cI = i(bVar.d, uVar, z);
                            C0314c c0314c3 = dVarC.b;
                            int iH2 = c.h();
                            com.github.catvod.spider.merge.t.t tVar = this.d;
                            if (tVar != null) {
                                ((com.github.catvod.spider.merge.t.v) tVar.d()).b(this.d, bVar, i, iH2, bitSet, c0314c3);
                            }
                            c.e(i);
                            boolean z7 = true;
                            int iG2 = c.g(1);
                            while (true) {
                                c0314cH = h(c0314cI, iG2, z7);
                                if (c0314cH == null) {
                                    com.github.catvod.spider.merge.t.s sVarP2 = p(c, uVar, c0314cI, i);
                                    c.e(i);
                                    int iN2 = n(c0314cI, uVar);
                                    if (iN2 != 0) {
                                        return iN2;
                                    }
                                    throw sVarP2;
                                }
                                Collection<BitSet> collectionB2 = W.b(c0314cH);
                                int iO2 = o(c0314cH);
                                c0314cH.d = iO2;
                                if (iO2 != 0) {
                                    i2 = iO2;
                                    break;
                                }
                                int iC = W.c(collectionB2);
                                if (iC != 0) {
                                    i2 = iC;
                                    break;
                                }
                                if (iG2 != -1) {
                                    c.i();
                                    iG2 = c.g(1);
                                }
                                c0314cI = c0314cH;
                                z7 = true;
                            }
                            int i8 = c0314cH.d;
                            int iH3 = c.h();
                            if (i8 != 0) {
                                com.github.catvod.spider.merge.t.t tVar2 = this.d;
                                if (tVar2 != null) {
                                    ((com.github.catvod.spider.merge.t.v) tVar2.d()).c(this.d, bVar, i, iH3, i2, c0314cH);
                                }
                            } else {
                                BitSet bitSet6 = new BitSet();
                                Iterator<C0313b> it4 = c0314cH.c.iterator();
                                while (it4.hasNext()) {
                                    bitSet6.set(it4.next().b);
                                }
                                q(bVar, i, iH3, bitSet6, c0314cH);
                            }
                            return i2;
                        }
                        if (dVarC.d) {
                            if (dVarC.h == null) {
                                return dVarC.e;
                            }
                            int iH4 = c.h();
                            c.e(i);
                            BitSet bitSetJ2 = j(dVarC.h, uVar);
                            int iCardinality = bitSetJ2.cardinality();
                            if (iCardinality == 0) {
                                throw p(c, uVar, dVarC.b, i);
                            }
                            if (iCardinality == 1) {
                                return bitSetJ2.nextSetBit(0);
                            }
                            q(bVar, i, iH4, bitSetJ2, dVarC.b);
                            return bitSetJ2.nextSetBit(0);
                        }
                        if (iG != -1) {
                            c.i();
                            z2 = true;
                            iG = c.g(1);
                        } else {
                            z2 = true;
                        }
                        dVar2 = dVarC;
                        r4 = z2;
                    }
                }

                protected final int m(C0314c c0314c) {
                    com.github.catvod.spider.merge.w.i iVar = new com.github.catvod.spider.merge.w.i(new int[0]);
                    for (C0313b c0313b : c0314c) {
                        if (c0313b.b() > 0 || ((c0313b.a instanceof Z) && c0313b.c.e())) {
                            iVar.a(c0313b.b);
                        }
                    }
                    if (iVar.j() == 0) {
                        return 0;
                    }
                    return iVar.e();
                }

                protected final int n(C0314c c0314c, com.github.catvod.spider.merge.t.u uVar) {
                    int iM;
                    C0314c c0314c2 = new C0314c(c0314c.h);
                    C0314c c0314c3 = new C0314c(c0314c.h);
                    for (C0313b c0313b : c0314c) {
                        b0 b0Var = c0313b.e;
                        if (b0Var == b0.a || k(b0Var, uVar)) {
                            c0314c2.a(c0313b, null);
                        } else {
                            c0314c3.a(c0313b, null);
                        }
                    }
                    int iM2 = m(c0314c2);
                    if (iM2 != 0) {
                        return iM2;
                    }
                    if (c0314c3.size() <= 0 || (iM = m(c0314c3)) == 0) {
                        return 0;
                    }
                    return iM;
                }

                protected final com.github.catvod.spider.merge.t.s p(com.github.catvod.spider.merge.t.C c, com.github.catvod.spider.merge.t.u uVar, C0314c c0314c, int i) {
                    return new com.github.catvod.spider.merge.t.s(this.d, c, c.get(i), c.f(1), uVar);
                }

                protected final void q(com.github.catvod.spider.merge.v.b bVar, int i, int i2, BitSet bitSet, C0314c c0314c) {
                    com.github.catvod.spider.merge.t.t tVar = this.d;
                    if (tVar != null) {
                        ((com.github.catvod.spider.merge.t.v) tVar.d()).a(this.d, bVar, i, i2, bitSet, c0314c);
                    }
                }
            }
