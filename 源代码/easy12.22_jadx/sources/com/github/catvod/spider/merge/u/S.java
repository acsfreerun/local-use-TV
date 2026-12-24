            package com.github.catvod.spider.merge.u;

            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.IdentityHashMap;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class S {
                public static final C0329s b = new C0329s();
                public final int a;

                protected S(int i) {
                    this.a = i;
                }

                /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                public static S a(C0312a c0312a, com.github.catvod.spider.merge.t.y yVar) {
                    if (yVar == null) {
                        yVar = com.github.catvod.spider.merge.t.y.c;
                    }
                    com.github.catvod.spider.merge.t.y yVar2 = yVar.a;
                    return (yVar2 == null || yVar == com.github.catvod.spider.merge.t.y.c) ? b : d0.i(a(c0312a, yVar2), ((a0) ((AbstractC0320i) c0312a.a.get(yVar.b)).d(0)).c.b);
                }

                /* JADX WARN: Type inference failed for: r0v3, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.u.S, com.github.catvod.spider.merge.u.S>] */
                public static S b(S s, T t, IdentityHashMap<S, S> identityHashMap) {
                    if (s.f()) {
                        return s;
                    }
                    S s2 = identityHashMap.get(s);
                    if (s2 != null) {
                        return s2;
                    }
                    S s3 = (S) t.a.get(s);
                    if (s3 != null) {
                        identityHashMap.put(s, s3);
                        return s3;
                    }
                    S[] sArr = new S[s.h()];
                    boolean z = false;
                    for (int i = 0; i < sArr.length; i++) {
                        S sB = b(s.c(i), t, identityHashMap);
                        if (z || sB != s.c(i)) {
                            if (!z) {
                                sArr = new S[s.h()];
                                for (int i2 = 0; i2 < s.h(); i2++) {
                                    sArr[i2] = s.c(i2);
                                }
                                z = true;
                            }
                            sArr[i] = sB;
                        }
                    }
                    if (!z) {
                        t.a(s);
                        identityHashMap.put(s, s);
                        return s;
                    }
                    S sI = sArr.length == 0 ? b : sArr.length == 1 ? d0.i(sArr[0], s.d(0)) : new C0323l(sArr, ((C0323l) s).d);
                    t.a(sI);
                    identityHashMap.put(sI, sI);
                    identityHashMap.put(s, sI);
                    return sI;
                }

                /* JADX WARN: Code duplicated, block: B:33:0x007b  */
                /* JADX WARN: Code duplicated, block: B:63:0x00dc A[PHI: r4
  0x00dc: PHI (r4v21 com.github.catvod.spider.merge.u.S) = (r4v20 com.github.catvod.spider.merge.u.S), (r4v22 com.github.catvod.spider.merge.u.S) binds: [B:68:0x0104, B:62:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
                public static S g(S s, S s2, boolean z, com.github.catvod.spider.merge.w.c<S, S, S> cVar) {
                    int[] iArr;
                    S c0323l;
                    S c0323l2;
                    S c0323l3;
                    S s3;
                    S c0323l4 = s;
                    S c0323l5 = s2;
                    if (c0323l4 == c0323l5 || s.equals(s2)) {
                        return c0323l4;
                    }
                    boolean z2 = c0323l4 instanceof d0;
                    if (z2 && (c0323l5 instanceof d0)) {
                        d0 d0Var = (d0) c0323l4;
                        d0 d0Var2 = (d0) c0323l5;
                        if (cVar == null || ((c0323l3 = cVar.a(d0Var, d0Var2)) == null && (c0323l3 = cVar.a(d0Var2, d0Var)) == null)) {
                            S s4 = null;
                            S s5 = b;
                            if (z) {
                                if (d0Var != s5 && d0Var2 != s5) {
                                    s5 = null;
                                }
                            } else if (d0Var != s5 || d0Var2 != s5) {
                                if (d0Var == s5) {
                                    c0323l2 = new C0323l(new S[]{d0Var2.c, null}, new int[]{d0Var2.d, Integer.MAX_VALUE});
                                } else if (d0Var2 == s5) {
                                    c0323l2 = new C0323l(new S[]{d0Var.c, null}, new int[]{d0Var.d, Integer.MAX_VALUE});
                                } else {
                                    s5 = null;
                                }
                                s5 = c0323l2;
                            }
                            if (s5 != null) {
                                if (cVar != null) {
                                    cVar.b(d0Var, d0Var2, s5);
                                }
                                return s5;
                            }
                            if (d0Var.d == d0Var2.d) {
                                S sG = g(d0Var.c, d0Var2.c, z, cVar);
                                if (sG == d0Var.c) {
                                    return d0Var;
                                }
                                if (sG == d0Var2.c) {
                                    return d0Var2;
                                }
                                S sI = d0.i(sG, d0Var.d);
                                if (cVar != null) {
                                    cVar.b(d0Var, d0Var2, sI);
                                }
                                return sI;
                            }
                            if (d0Var == d0Var2 || ((s3 = d0Var.c) != null && s3.equals(d0Var2.c))) {
                                s4 = d0Var.c;
                            }
                            int[] iArr2 = new int[2];
                            if (s4 != null) {
                                int i = d0Var.d;
                                iArr2[0] = i;
                                int i2 = d0Var2.d;
                                iArr2[1] = i2;
                                if (i > i2) {
                                    iArr2[0] = i2;
                                    iArr2[1] = i;
                                }
                                c0323l3 = new C0323l(new S[]{s4, s4}, iArr2);
                                if (cVar != null) {
                                    cVar.b(d0Var, d0Var2, c0323l3);
                                }
                            } else {
                                int i3 = d0Var.d;
                                iArr2[0] = i3;
                                int i4 = d0Var2.d;
                                iArr2[1] = i4;
                                S s6 = d0Var.c;
                                S s7 = d0Var2.c;
                                S[] sArr = {s6, s7};
                                if (i3 > i4) {
                                    iArr2[0] = i4;
                                    iArr2[1] = i3;
                                    sArr = new S[]{s7, s6};
                                }
                                c0323l3 = new C0323l(sArr, iArr2);
                                if (cVar != null) {
                                    cVar.b(d0Var, d0Var2, c0323l3);
                                }
                            }
                        }
                        return c0323l3;
                    }
                    if (z) {
                        if (c0323l4 instanceof C0329s) {
                            return c0323l4;
                        }
                        if (c0323l5 instanceof C0329s) {
                            return c0323l5;
                        }
                    }
                    if (z2) {
                        d0 d0Var3 = (d0) c0323l4;
                        c0323l4 = new C0323l(new S[]{d0Var3.c}, new int[]{d0Var3.d});
                    }
                    if (c0323l5 instanceof d0) {
                        d0 d0Var4 = (d0) c0323l5;
                        c0323l5 = new C0323l(new S[]{d0Var4.c}, new int[]{d0Var4.d});
                    }
                    C0323l c0323l6 = (C0323l) c0323l4;
                    C0323l c0323l7 = (C0323l) c0323l5;
                    if (cVar == null || ((c0323l = cVar.a(c0323l6, c0323l7)) == null && (c0323l = cVar.a(c0323l7, c0323l6)) == null)) {
                        int[] iArr3 = c0323l6.d;
                        int length = iArr3.length;
                        int[] iArr4 = c0323l7.d;
                        int[] iArrCopyOf = new int[length + iArr4.length];
                        int length2 = iArr3.length + iArr4.length;
                        S[] sArr2 = new S[length2];
                        int i5 = 0;
                        int i6 = 0;
                        int i7 = 0;
                        while (true) {
                            iArr = c0323l6.d;
                            if (i5 >= iArr.length) {
                                break;
                            }
                            int[] iArr5 = c0323l7.d;
                            if (i6 >= iArr5.length) {
                                break;
                            }
                            S s8 = c0323l6.c[i5];
                            S s9 = c0323l7.c[i6];
                            if (iArr[i5] == iArr5[i6]) {
                                int i8 = iArr[i5];
                                boolean z3 = i8 == Integer.MAX_VALUE && s8 == null && s9 == null;
                                boolean z4 = (s8 == null || s9 == null || !s8.equals(s9)) ? false : true;
                                if (z3 || z4) {
                                    sArr2[i7] = s8;
                                    iArrCopyOf[i7] = i8;
                                } else {
                                    sArr2[i7] = g(s8, s9, z, cVar);
                                    iArrCopyOf[i7] = i8;
                                }
                                i5++;
                            } else {
                                if (iArr[i5] < iArr5[i6]) {
                                    sArr2[i7] = s8;
                                    iArrCopyOf[i7] = iArr[i5];
                                    i5++;
                                } else {
                                    sArr2[i7] = s9;
                                    iArrCopyOf[i7] = iArr5[i6];
                                }
                                i7++;
                            }
                            i6++;
                            i7++;
                        }
                        if (i5 >= iArr.length) {
                            while (true) {
                                int[] iArr6 = c0323l7.d;
                                if (i6 >= iArr6.length) {
                                    break;
                                }
                                sArr2[i7] = c0323l7.c[i6];
                                iArrCopyOf[i7] = iArr6[i6];
                                i7++;
                                i6++;
                            }
                        } else {
                            while (true) {
                                int[] iArr7 = c0323l6.d;
                                if (i5 >= iArr7.length) {
                                    break;
                                }
                                sArr2[i7] = c0323l6.c[i5];
                                iArrCopyOf[i7] = iArr7[i5];
                                i7++;
                                i5++;
                            }
                        }
                        if (i7 < length2) {
                            if (i7 == 1) {
                                S sI2 = d0.i(sArr2[0], iArrCopyOf[0]);
                                if (cVar != null) {
                                    cVar.b(c0323l6, c0323l7, sI2);
                                }
                                return sI2;
                            }
                            sArr2 = (S[]) Arrays.copyOf(sArr2, i7);
                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i7);
                        }
                        c0323l = new C0323l(sArr2, iArrCopyOf);
                        if (c0323l.equals(c0323l6)) {
                            if (cVar == null) {
                                return c0323l6;
                            }
                            cVar.b(c0323l6, c0323l7, c0323l6);
                            return c0323l6;
                        }
                        if (c0323l.equals(c0323l7)) {
                            if (cVar != null) {
                                cVar.b(c0323l6, c0323l7, c0323l7);
                            }
                            return c0323l7;
                        }
                        HashMap map = new HashMap();
                        for (S s10 : sArr2) {
                            if (!map.containsKey(s10)) {
                                map.put(s10, s10);
                            }
                        }
                        for (int i9 = 0; i9 < sArr2.length; i9++) {
                            sArr2[i9] = (S) map.get(sArr2[i9]);
                        }
                        if (cVar != null) {
                            cVar.b(c0323l6, c0323l7, c0323l);
                        }
                    }
                    return c0323l;
                }

                public abstract S c(int i);

                public abstract int d(int i);

                public final boolean e() {
                    return d(h() - 1) == Integer.MAX_VALUE;
                }

                public abstract boolean equals(Object obj);

                public boolean f() {
                    return this == b;
                }

                public abstract int h();

                public final int hashCode() {
                    return this.a;
                }
            }
