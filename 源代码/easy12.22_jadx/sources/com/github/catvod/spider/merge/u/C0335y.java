            package com.github.catvod.spider.merge.u;

            import com.github.catvod.spider.merge.t.InterfaceC0309d;
            import java.util.Arrays;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.u.y, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0335y {
                private final InterfaceC0334x[] a;
                private final int b;

                public C0335y(InterfaceC0334x[] interfaceC0334xArr) {
                    this.a = interfaceC0334xArr;
                    int i = 0;
                    for (InterfaceC0334x interfaceC0334x : interfaceC0334xArr) {
                        i = com.github.catvod.spider.merge.F.a.i(i, interfaceC0334x);
                    }
                    this.b = com.github.catvod.spider.merge.F.a.b(i, interfaceC0334xArr.length);
                }

                public static C0335y a(C0335y c0335y, InterfaceC0334x interfaceC0334x) {
                    if (c0335y == null) {
                        return new C0335y(new InterfaceC0334x[]{interfaceC0334x});
                    }
                    InterfaceC0334x[] interfaceC0334xArr = c0335y.a;
                    InterfaceC0334x[] interfaceC0334xArr2 = (InterfaceC0334x[]) Arrays.copyOf(interfaceC0334xArr, interfaceC0334xArr.length + 1);
                    interfaceC0334xArr2[interfaceC0334xArr2.length - 1] = interfaceC0334x;
                    return new C0335y(interfaceC0334xArr2);
                }

                public final void b(com.github.catvod.spider.merge.t.q qVar, InterfaceC0309d interfaceC0309d, int i) throws Throwable {
                    int iH = interfaceC0309d.h();
                    boolean z = false;
                    try {
                        InterfaceC0334x[] interfaceC0334xArr = this.a;
                        int length = interfaceC0334xArr.length;
                        boolean z2 = false;
                        for (int i2 = 0; i2 < length; i2++) {
                            try {
                                InterfaceC0334x interfaceC0334xC = interfaceC0334xArr[i2];
                                if (interfaceC0334xC instanceof C) {
                                    int iD = ((C) interfaceC0334xC).d() + i;
                                    interfaceC0309d.e(iD);
                                    interfaceC0334xC = ((C) interfaceC0334xC).c();
                                    z2 = iD != iH;
                                } else if (interfaceC0334xC.b()) {
                                    interfaceC0309d.e(iH);
                                }
                                interfaceC0334xC.a(qVar);
                            } catch (Throwable th) {
                                th = th;
                                z = z2;
                                if (z) {
                                    interfaceC0309d.e(iH);
                                }
                                throw th;
                            }
                        }
                        if (z2) {
                            interfaceC0309d.e(iH);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }

                public final C0335y c(int i) {
                    InterfaceC0334x[] interfaceC0334xArr = null;
                    int i2 = 0;
                    while (true) {
                        InterfaceC0334x[] interfaceC0334xArr2 = this.a;
                        if (i2 >= interfaceC0334xArr2.length) {
                            break;
                        }
                        if (interfaceC0334xArr2[i2].b()) {
                            InterfaceC0334x[] interfaceC0334xArr3 = this.a;
                            if (!(interfaceC0334xArr3[i2] instanceof C)) {
                                if (interfaceC0334xArr == null) {
                                    interfaceC0334xArr = (InterfaceC0334x[]) interfaceC0334xArr3.clone();
                                }
                                interfaceC0334xArr[i2] = new C(i, this.a[i2]);
                            }
                        }
                        i2++;
                    }
                    return interfaceC0334xArr == null ? this : new C0335y(interfaceC0334xArr);
                }

                public final boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    if (!(obj instanceof C0335y)) {
                        return false;
                    }
                    C0335y c0335y = (C0335y) obj;
                    return this.b == c0335y.b && Arrays.equals(this.a, c0335y.a);
                }

                public final int hashCode() {
                    return this.b;
                }
            }
