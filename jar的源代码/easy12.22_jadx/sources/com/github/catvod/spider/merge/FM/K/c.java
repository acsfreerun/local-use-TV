            package com.github.catvod.spider.merge.FM.K;

            import com.github.catvod.spider.merge.FM.L.E;
            import java.io.IOException;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.Collections;
            import java.util.Iterator;
            import java.util.List;
            import javax.annotation.Nullable;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class c implements Iterable<a>, Cloneable {
                private int a = 0;
                String[] b = new String[3];
                Object[] c = new Object[3];

                private void f(String str, @Nullable Object obj) {
                    h(this.a + 1);
                    String[] strArr = this.b;
                    int i = this.a;
                    strArr[i] = str;
                    this.c[i] = obj;
                    this.a = i + 1;
                }

                private void h(int i) {
                    com.github.catvod.spider.merge.FM.I.c.c(i >= this.a);
                    String[] strArr = this.b;
                    int length = strArr.length;
                    if (length >= i) {
                        return;
                    }
                    int i2 = length >= 3 ? this.a * 2 : 3;
                    if (i <= i2) {
                        i = i2;
                    }
                    this.b = (String[]) Arrays.copyOf(strArr, i);
                    this.c = Arrays.copyOf(this.c, i);
                }

                static String i(@Nullable Object obj) {
                    return obj == null ? "" : (String) obj;
                }

                private int r(String str) {
                    com.github.catvod.spider.merge.FM.I.c.g(str);
                    for (int i = 0; i < this.a; i++) {
                        if (str.equalsIgnoreCase(this.b[i])) {
                            return i;
                        }
                    }
                    return -1;
                }

                static String s(String str) {
                    return '/' + str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public boolean t(String str) {
                    return str != null && str.length() > 1 && str.charAt(0) == '/';
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void y(int i) {
                    com.github.catvod.spider.merge.FM.I.c.b(i >= this.a);
                    int i2 = (this.a - i) - 1;
                    if (i2 > 0) {
                        String[] strArr = this.b;
                        int i3 = i + 1;
                        System.arraycopy(strArr, i3, strArr, i, i2);
                        Object[] objArr = this.c;
                        System.arraycopy(objArr, i3, objArr, i, i2);
                    }
                    int i4 = this.a - 1;
                    this.a = i4;
                    this.b[i4] = null;
                    this.c[i4] = null;
                }

                public final c d(String str, @Nullable String str2) {
                    f(str, str2);
                    return this;
                }

                public final void e(c cVar) {
                    int i = cVar.a;
                    if (i == 0) {
                        return;
                    }
                    h(this.a + i);
                    boolean z = this.a != 0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= cVar.a || !cVar.t(cVar.b[i2])) {
                            if (!(i2 < cVar.a)) {
                                return;
                            }
                            a aVar = new a(cVar.b[i2], (String) cVar.c[i2], cVar);
                            i2++;
                            if (z) {
                                v(aVar);
                            } else {
                                f(aVar.a(), aVar.getValue());
                            }
                        } else {
                            i2++;
                        }
                    }
                }

                public final boolean equals(@Nullable Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj == null || c.class != obj.getClass()) {
                        return false;
                    }
                    c cVar = (c) obj;
                    if (this.a != cVar.a) {
                        return false;
                    }
                    for (int i = 0; i < this.a; i++) {
                        int iQ = cVar.q(this.b[i]);
                        if (iQ == -1) {
                            return false;
                        }
                        Object obj2 = this.c[i];
                        Object obj3 = cVar.c[iQ];
                        if (obj2 == null) {
                            if (obj3 != null) {
                                return false;
                            }
                        } else if (!obj2.equals(obj3)) {
                            return false;
                        }
                    }
                    return true;
                }

                public final List<a> g() {
                    ArrayList arrayList = new ArrayList(this.a);
                    for (int i = 0; i < this.a; i++) {
                        if (!t(this.b[i])) {
                            arrayList.add(new a(this.b[i], (String) this.c[i], this));
                        }
                    }
                    return Collections.unmodifiableList(arrayList);
                }

                public final int hashCode() {
                    return Arrays.hashCode(this.c) + (((this.a * 31) + Arrays.hashCode(this.b)) * 31);
                }

                public final boolean isEmpty() {
                    return this.a == 0;
                }

                @Override // java.lang.Iterable
                public final Iterator<a> iterator() {
                    return new b(this);
                }

                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final c clone() {
                    try {
                        c cVar = (c) super.clone();
                        cVar.a = this.a;
                        cVar.b = (String[]) Arrays.copyOf(this.b, this.a);
                        cVar.c = Arrays.copyOf(this.c, this.a);
                        return cVar;
                    } catch (CloneNotSupportedException e) {
                        throw new RuntimeException(e);
                    }
                }

                /* JADX WARN: Code duplicated, block: B:23:0x003d  */
                public final int k(E e) {
                    int i = 0;
                    if (this.a == 0) {
                        return 0;
                    }
                    boolean zE = e.e();
                    int i2 = 0;
                    while (i < this.b.length) {
                        int i3 = i + 1;
                        int i4 = i3;
                        while (true) {
                            Object[] objArr = this.b;
                            if (i4 >= objArr.length || objArr[i4] == null) {
                                break;
                            }
                            if (zE && objArr[i].equals(objArr[i4])) {
                                i2++;
                                y(i4);
                                i4--;
                            } else if (!zE) {
                                String[] strArr = this.b;
                                if (strArr[i].equalsIgnoreCase(strArr[i4])) {
                                    i2++;
                                    y(i4);
                                    i4--;
                                }
                            }
                            i4++;
                        }
                        i = i3;
                    }
                    return i2;
                }

                public final String l(String str) {
                    int iQ = q(str);
                    return iQ == -1 ? "" : i(this.c[iQ]);
                }

                public final String m(String str) {
                    int iR = r(str);
                    return iR == -1 ? "" : i(this.c[iR]);
                }

                public final boolean n(String str) {
                    return q(str) != -1;
                }

                public final boolean o(String str) {
                    return r(str) != -1;
                }

                final void p(Appendable appendable, g gVar) {
                    String strB;
                    int i = this.a;
                    for (int i2 = 0; i2 < i; i2++) {
                        if (!t(this.b[i2]) && (strB = a.b(this.b[i2], gVar.k())) != null) {
                            a.d(strB, (String) this.c[i2], appendable.append(' '), gVar);
                        }
                    }
                }

                final int q(String str) {
                    com.github.catvod.spider.merge.FM.I.c.g(str);
                    for (int i = 0; i < this.a; i++) {
                        if (str.equals(this.b[i])) {
                            return i;
                        }
                    }
                    return -1;
                }

                public final int size() {
                    return this.a;
                }

                public final String toString() {
                    StringBuilder sbB = com.github.catvod.spider.merge.FM.J.b.b();
                    try {
                        p(sbB, new h("").A0());
                        return com.github.catvod.spider.merge.FM.J.b.h(sbB);
                    } catch (IOException e) {
                        throw new com.github.catvod.spider.merge.FM.H.a(e);
                    }
                }

                public final void u() {
                    for (int i = 0; i < this.a; i++) {
                        String[] strArr = this.b;
                        strArr[i] = com.github.catvod.spider.merge.FM.A.l.d(strArr[i]);
                    }
                }

                public final c v(a aVar) {
                    w(aVar.a(), aVar.getValue());
                    aVar.c = this;
                    return this;
                }

                public final c w(String str, @Nullable String str2) {
                    com.github.catvod.spider.merge.FM.I.c.g(str);
                    int iQ = q(str);
                    if (iQ != -1) {
                        this.c[iQ] = str2;
                    } else {
                        f(str, str2);
                    }
                    return this;
                }

                final void x(String str, @Nullable String str2) {
                    int iR = r(str);
                    if (iR == -1) {
                        f(str, str2);
                        return;
                    }
                    this.c[iR] = str2;
                    if (this.b[iR].equals(str)) {
                        return;
                    }
                    this.b[iR] = str;
                }
            }
