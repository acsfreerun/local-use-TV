            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.d;
            import com.github.catvod.spider.merge.FM.p023x.D;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.IdentityHashMap;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class X {
                public static final C0237w b = new C0237w();
                public final int a;

                protected X(int i) {
                    this.a = i;
                }

                /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                public static X a(C0216a c0216a, D d) {
                    if (d == null) {
                        d = D.c;
                    }
                    D d2 = d.a;
                    return (d2 == null || d == D.c) ? b : n0.i(a(c0216a, d2), ((f0) ((AbstractC0228m) c0216a.a.get(d.b)).d(0)).c.b);
                }

                /* JADX WARN: Type inference failed for: r0v3, types: [java.util.HashMap, java.util.Map<com.github.catvod.spider.merge.FM.y.X, com.github.catvod.spider.merge.FM.y.X>] */
                public static X b(X x, Y y, IdentityHashMap<X, X> identityHashMap) {
                    if (x.f()) {
                        return x;
                    }
                    X x2 = identityHashMap.get(x);
                    if (x2 != null) {
                        return x2;
                    }
                    X x3 = (X) y.a.get(x);
                    if (x3 != null) {
                        identityHashMap.put(x, x3);
                        return x3;
                    }
                    X[] xArr = new X[x.h()];
                    boolean z = false;
                    for (int i = 0; i < xArr.length; i++) {
                        X xB = b(x.c(i), y, identityHashMap);
                        if (z || xB != x.c(i)) {
                            if (!z) {
                                xArr = new X[x.h()];
                                for (int i2 = 0; i2 < x.h(); i2++) {
                                    xArr[i2] = x.c(i2);
                                }
                                z = true;
                            }
                            xArr[i] = xB;
                        }
                    }
                    if (!z) {
                        y.a(x);
                        identityHashMap.put(x, x);
                        return x;
                    }
                    X xI = xArr.length == 0 ? b : xArr.length == 1 ? n0.i(xArr[0], x.d(0)) : new C0231p(xArr, ((C0231p) x).d);
                    y.a(xI);
                    identityHashMap.put(xI, xI);
                    identityHashMap.put(x, xI);
                    return xI;
                }

                /* JADX WARN: Code duplicated, block: B:33:0x007b  */
                /* JADX WARN: Code duplicated, block: B:63:0x00dc A[PHI: r4
  0x00dc: PHI (r4v21 com.github.catvod.spider.merge.FM.y.X) = (r4v20 com.github.catvod.spider.merge.FM.y.X), (r4v22 com.github.catvod.spider.merge.FM.y.X) binds: [B:68:0x0104, B:62:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
                public static X g(X x, X x2, boolean z, d<X, X, X> dVar) {
                    int[] iArr;
                    X c0231p;
                    X c0231p2;
                    X c0231p3;
                    X x3;
                    X c0231p4 = x;
                    X c0231p5 = x2;
                    if (c0231p4 == c0231p5 || x.equals(x2)) {
                        return c0231p4;
                    }
                    boolean z2 = c0231p4 instanceof n0;
                    if (z2 && (c0231p5 instanceof n0)) {
                        n0 n0Var = (n0) c0231p4;
                        n0 n0Var2 = (n0) c0231p5;
                        if (dVar == null || ((c0231p3 = dVar.a(n0Var, n0Var2)) == null && (c0231p3 = dVar.a(n0Var2, n0Var)) == null)) {
                            X x4 = null;
                            X x5 = b;
                            if (z) {
                                if (n0Var != x5 && n0Var2 != x5) {
                                    x5 = null;
                                }
                            } else if (n0Var != x5 || n0Var2 != x5) {
                                if (n0Var == x5) {
                                    c0231p2 = new C0231p(new X[]{n0Var2.c, null}, new int[]{n0Var2.d, Integer.MAX_VALUE});
                                } else if (n0Var2 == x5) {
                                    c0231p2 = new C0231p(new X[]{n0Var.c, null}, new int[]{n0Var.d, Integer.MAX_VALUE});
                                } else {
                                    x5 = null;
                                }
                                x5 = c0231p2;
                            }
                            if (x5 != null) {
                                if (dVar != null) {
                                    dVar.b(n0Var, n0Var2, x5);
                                }
                                return x5;
                            }
                            if (n0Var.d == n0Var2.d) {
                                X xG = g(n0Var.c, n0Var2.c, z, dVar);
                                if (xG == n0Var.c) {
                                    return n0Var;
                                }
                                if (xG == n0Var2.c) {
                                    return n0Var2;
                                }
                                X xI = n0.i(xG, n0Var.d);
                                if (dVar != null) {
                                    dVar.b(n0Var, n0Var2, xI);
                                }
                                return xI;
                            }
                            if (n0Var == n0Var2 || ((x3 = n0Var.c) != null && x3.equals(n0Var2.c))) {
                                x4 = n0Var.c;
                            }
                            int[] iArr2 = new int[2];
                            if (x4 != null) {
                                int i = n0Var.d;
                                iArr2[0] = i;
                                int i2 = n0Var2.d;
                                iArr2[1] = i2;
                                if (i > i2) {
                                    iArr2[0] = i2;
                                    iArr2[1] = i;
                                }
                                c0231p3 = new C0231p(new X[]{x4, x4}, iArr2);
                                if (dVar != null) {
                                    dVar.b(n0Var, n0Var2, c0231p3);
                                }
                            } else {
                                int i3 = n0Var.d;
                                iArr2[0] = i3;
                                int i4 = n0Var2.d;
                                iArr2[1] = i4;
                                X x6 = n0Var.c;
                                X x7 = n0Var2.c;
                                X[] xArr = {x6, x7};
                                if (i3 > i4) {
                                    iArr2[0] = i4;
                                    iArr2[1] = i3;
                                    xArr = new X[]{x7, x6};
                                }
                                c0231p3 = new C0231p(xArr, iArr2);
                                if (dVar != null) {
                                    dVar.b(n0Var, n0Var2, c0231p3);
                                }
                            }
                        }
                        return c0231p3;
                    }
                    if (z) {
                        if (c0231p4 instanceof C0237w) {
                            return c0231p4;
                        }
                        if (c0231p5 instanceof C0237w) {
                            return c0231p5;
                        }
                    }
                    if (z2) {
                        n0 n0Var3 = (n0) c0231p4;
                        c0231p4 = new C0231p(new X[]{n0Var3.c}, new int[]{n0Var3.d});
                    }
                    if (c0231p5 instanceof n0) {
                        n0 n0Var4 = (n0) c0231p5;
                        c0231p5 = new C0231p(new X[]{n0Var4.c}, new int[]{n0Var4.d});
                    }
                    C0231p c0231p6 = (C0231p) c0231p4;
                    C0231p c0231p7 = (C0231p) c0231p5;
                    if (dVar == null || ((c0231p = dVar.a(c0231p6, c0231p7)) == null && (c0231p = dVar.a(c0231p7, c0231p6)) == null)) {
                        int[] iArr3 = c0231p6.d;
                        int length = iArr3.length;
                        int[] iArr4 = c0231p7.d;
                        int[] iArrCopyOf = new int[length + iArr4.length];
                        int length2 = iArr3.length + iArr4.length;
                        X[] xArr2 = new X[length2];
                        int i5 = 0;
                        int i6 = 0;
                        int i7 = 0;
                        while (true) {
                            iArr = c0231p6.d;
                            if (i5 >= iArr.length) {
                                break;
                            }
                            int[] iArr5 = c0231p7.d;
                            if (i6 >= iArr5.length) {
                                break;
                            }
                            X x8 = c0231p6.c[i5];
                            X x9 = c0231p7.c[i6];
                            if (iArr[i5] == iArr5[i6]) {
                                int i8 = iArr[i5];
                                boolean z3 = i8 == Integer.MAX_VALUE && x8 == null && x9 == null;
                                boolean z4 = (x8 == null || x9 == null || !x8.equals(x9)) ? false : true;
                                if (z3 || z4) {
                                    xArr2[i7] = x8;
                                    iArrCopyOf[i7] = i8;
                                } else {
                                    xArr2[i7] = g(x8, x9, z, dVar);
                                    iArrCopyOf[i7] = i8;
                                }
                                i5++;
                            } else {
                                if (iArr[i5] < iArr5[i6]) {
                                    xArr2[i7] = x8;
                                    iArrCopyOf[i7] = iArr[i5];
                                    i5++;
                                } else {
                                    xArr2[i7] = x9;
                                    iArrCopyOf[i7] = iArr5[i6];
                                }
                                i7++;
                            }
                            i6++;
                            i7++;
                        }
                        if (i5 >= iArr.length) {
                            while (true) {
                                int[] iArr6 = c0231p7.d;
                                if (i6 >= iArr6.length) {
                                    break;
                                }
                                xArr2[i7] = c0231p7.c[i6];
                                iArrCopyOf[i7] = iArr6[i6];
                                i7++;
                                i6++;
                            }
                        } else {
                            while (true) {
                                int[] iArr7 = c0231p6.d;
                                if (i5 >= iArr7.length) {
                                    break;
                                }
                                xArr2[i7] = c0231p6.c[i5];
                                iArrCopyOf[i7] = iArr7[i5];
                                i7++;
                                i5++;
                            }
                        }
                        if (i7 < length2) {
                            if (i7 == 1) {
                                X xI2 = n0.i(xArr2[0], iArrCopyOf[0]);
                                if (dVar != null) {
                                    dVar.b(c0231p6, c0231p7, xI2);
                                }
                                return xI2;
                            }
                            xArr2 = (X[]) Arrays.copyOf(xArr2, i7);
                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i7);
                        }
                        c0231p = new C0231p(xArr2, iArrCopyOf);
                        if (c0231p.equals(c0231p6)) {
                            if (dVar == null) {
                                return c0231p6;
                            }
                            dVar.b(c0231p6, c0231p7, c0231p6);
                            return c0231p6;
                        }
                        if (c0231p.equals(c0231p7)) {
                            if (dVar != null) {
                                dVar.b(c0231p6, c0231p7, c0231p7);
                            }
                            return c0231p7;
                        }
                        HashMap map = new HashMap();
                        for (X x10 : xArr2) {
                            if (!map.containsKey(x10)) {
                                map.put(x10, x10);
                            }
                        }
                        for (int i9 = 0; i9 < xArr2.length; i9++) {
                            xArr2[i9] = (X) map.get(xArr2[i9]);
                        }
                        if (dVar != null) {
                            dVar.b(c0231p6, c0231p7, c0231p);
                        }
                    }
                    return c0231p;
                }

                public abstract X c(int i);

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
