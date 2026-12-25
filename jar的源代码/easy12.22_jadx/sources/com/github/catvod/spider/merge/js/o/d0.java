            package com.github.catvod.spider.merge.js.o;

            import java.util.Arrays;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class d0 {
                public static final com.github.catvod.spider.merge.js.n.a d;
                public static final int[] e;
                public static final b0 f;
                public static final d0 g;
                public final com.github.catvod.spider.merge.js.n.a a;
                public final int b;
                public final int c;

                static {
                    com.github.catvod.spider.merge.js.n.a aVar = new com.github.catvod.spider.merge.js.n.a();
                    aVar.a = com.github.catvod.spider.merge.js.n.a.c;
                    d = aVar;
                    e = new int[0];
                    f = new b0(-1, -1, -1);
                    g = new d0();
                }

                public d0() {
                    this.a = d;
                    this.b = -1;
                    this.c = -1;
                }

                public d0(com.github.catvod.spider.merge.js.n.a aVar, int i, int i2) {
                    this.a = aVar;
                    if (i < 0 || i2 < 0) {
                        throw new IllegalArgumentException("Range positions must be non-negative");
                    }
                    this.b = i;
                    this.c = i2;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj != null && d0.class == obj.getClass()) {
                        d0 d0Var = (d0) obj;
                        if (this.b == d0Var.b && this.c == d0Var.c) {
                            return true;
                        }
                    }
                    return false;
                }

                public final int hashCode() {
                    return (this.b * 31) + this.c;
                }

                public final String toString() {
                    b0 b0Var;
                    int i;
                    int i2;
                    int i3;
                    StringBuilder sbB = com.github.catvod.spider.merge.js.n.j.b();
                    com.github.catvod.spider.merge.js.n.a aVar = this.a;
                    b0 b0Var2 = f;
                    int i4 = this.b;
                    int i5 = -1;
                    if (i4 == -1) {
                        b0Var = b0Var2;
                    } else {
                        if (i4 < 0) {
                            aVar.getClass();
                            i = -1;
                        } else {
                            int iBinarySearch = Arrays.binarySearch(aVar.a, 0, aVar.b, i4);
                            if (iBinarySearch < 0) {
                                iBinarySearch = (-iBinarySearch) - 2;
                            }
                            i = iBinarySearch + 2;
                        }
                        if (i4 < 0) {
                            i2 = -1;
                        } else {
                            int iBinarySearch2 = Arrays.binarySearch(aVar.a, 0, aVar.b, i4);
                            if (iBinarySearch2 < 0) {
                                iBinarySearch2 = (-iBinarySearch2) - 2;
                            }
                            i2 = iBinarySearch2 == -1 ? i4 + 1 : (i4 - aVar.a[iBinarySearch2]) + 1;
                        }
                        b0Var = new b0(i4, i, i2);
                    }
                    sbB.append(b0Var);
                    sbB.append('-');
                    int i6 = this.c;
                    if (i6 != -1) {
                        if (i6 < 0) {
                            aVar.getClass();
                            i3 = -1;
                        } else {
                            int iBinarySearch3 = Arrays.binarySearch(aVar.a, 0, aVar.b, i6);
                            if (iBinarySearch3 < 0) {
                                iBinarySearch3 = (-iBinarySearch3) - 2;
                            }
                            i3 = iBinarySearch3 + 2;
                        }
                        if (i6 >= 0) {
                            int iBinarySearch4 = Arrays.binarySearch(aVar.a, 0, aVar.b, i6);
                            if (iBinarySearch4 < 0) {
                                iBinarySearch4 = (-iBinarySearch4) - 2;
                            }
                            i5 = iBinarySearch4 == -1 ? i6 + 1 : (i6 - aVar.a[iBinarySearch4]) + 1;
                        }
                        b0Var2 = new b0(i6, i3, i5);
                    }
                    sbB.append(b0Var2);
                    return com.github.catvod.spider.merge.js.n.j.l(sbB);
                }
            }
