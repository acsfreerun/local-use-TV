            package com.github.catvod.spider.merge.C0.Q;

            import com.github.catvod.spider.merge.C0.P.InterfaceC0013d;
            import com.github.catvod.spider.merge.C0.P.s;
            import java.util.Arrays;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class D {
                private final C[] a;
                private final int b;

                public D(C[] cArr) {
                    this.a = cArr;
                    int length = cArr.length;
                    int i = 0;
                    int i2 = 0;
                    while (i < length) {
                        int iP = com.github.catvod.spider.merge.C0.N.a.p(i2, cArr[i]);
                        i++;
                        i2 = iP;
                    }
                    this.b = com.github.catvod.spider.merge.C0.N.a.b(i2, cArr.length);
                }

                public static D a(D d, C c) {
                    if (d == null) {
                        return new D(new C[]{c});
                    }
                    C[] cArr = d.a;
                    C[] cArr2 = (C[]) Arrays.copyOf(cArr, cArr.length + 1);
                    cArr2[cArr2.length - 1] = c;
                    return new D(cArr2);
                }

                public final void b(s sVar, InterfaceC0013d interfaceC0013d, int i) throws Throwable {
                    boolean z;
                    Throwable th;
                    boolean z2;
                    int i2 = interfaceC0013d.i();
                    try {
                        C[] cArr = this.a;
                        int length = cArr.length;
                        int i3 = 0;
                        z = false;
                        while (i3 < length) {
                            C c = cArr[i3];
                            try {
                                if (c instanceof H) {
                                    int iD = ((H) c).d() + i;
                                    interfaceC0013d.d(iD);
                                    c = ((H) c).c();
                                    z2 = iD != i2;
                                } else if (c.b()) {
                                    interfaceC0013d.d(i2);
                                } else {
                                    z2 = z;
                                }
                                try {
                                    c.a(sVar);
                                    i3++;
                                    z = z2;
                                } catch (Throwable th2) {
                                    th = th2;
                                    z = z2;
                                    if (!z) {
                                        throw th;
                                    }
                                    interfaceC0013d.d(i2);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        if (z) {
                            interfaceC0013d.d(i2);
                        }
                    } catch (Throwable th4) {
                        z = false;
                        th = th4;
                    }
                }

                public final D c(int i) {
                    C[] cArr = null;
                    int i2 = 0;
                    while (true) {
                        C[] cArr2 = this.a;
                        if (i2 >= cArr2.length) {
                            break;
                        }
                        if (cArr2[i2].b()) {
                            C[] cArr3 = this.a;
                            if (!(cArr3[i2] instanceof H)) {
                                if (cArr == null) {
                                    cArr = (C[]) cArr3.clone();
                                }
                                cArr[i2] = new H(i, this.a[i2]);
                            }
                        }
                        i2++;
                    }
                    return cArr == null ? this : new D(cArr);
                }

                public final boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    if (!(obj instanceof D)) {
                        return false;
                    }
                    D d = (D) obj;
                    return this.b == d.b && Arrays.equals(this.a, d.a);
                }

                public final int hashCode() {
                    return this.b;
                }
            }
