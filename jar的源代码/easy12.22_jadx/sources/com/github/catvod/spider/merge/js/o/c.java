            package com.github.catvod.spider.merge.js.o;

            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.HashSet;
            import java.util.Iterator;
            import java.util.Map;
            import java.util.Objects;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class c implements Iterable, Cloneable {
                public int a = 0;
                public String[] b = new String[3];
                public Object[] c = new Object[3];

                public static String b(Object obj) {
                    return obj instanceof String ? (String) obj : "";
                }

                public static boolean i(String str) {
                    return str.length() > 1 && str.charAt(0) == '/';
                }

                public final void a(String str, Object obj) {
                    int i = this.a;
                    int i2 = i + 1;
                    com.github.catvod.spider.merge.js.m.g.b(i2 >= i);
                    String[] strArr = this.b;
                    int length = strArr.length;
                    if (length < i2) {
                        int i3 = length >= 3 ? this.a * 2 : 3;
                        if (i2 <= i3) {
                            i2 = i3;
                        }
                        this.b = (String[]) Arrays.copyOf(strArr, i2);
                        this.c = Arrays.copyOf(this.c, i2);
                    }
                    String[] strArr2 = this.b;
                    int i4 = this.a;
                    strArr2[i4] = str;
                    this.c[i4] = obj;
                    this.a = i4 + 1;
                }

                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final c clone() {
                    try {
                        c cVar = (c) super.clone();
                        cVar.a = this.a;
                        cVar.b = (String[]) Arrays.copyOf(this.b, this.a);
                        cVar.c = Arrays.copyOf(this.c, this.a);
                        int iG = g("/jsoup.userdata");
                        if (iG != -1) {
                            cVar.c[iG] = new HashMap((Map) this.c[iG]);
                        }
                        int iG2 = g("/jsoup.spans");
                        if (iG2 != -1) {
                            cVar.c[iG2] = ((c0) this.c[iG2]).a();
                        }
                        return cVar;
                    } catch (CloneNotSupportedException e) {
                        throw new RuntimeException(e);
                    }
                }

                public final String d(String str) {
                    int iG = g(str);
                    return iG == -1 ? "" : b(this.c[iG]);
                }

                public final String e(String str) {
                    int iH = h(str);
                    return iH == -1 ? "" : b(this.c[iH]);
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj != null && c.class == obj.getClass()) {
                        c cVar = (c) obj;
                        if (this.a == cVar.a) {
                            for (int i = 0; i < this.a; i++) {
                                int iG = cVar.g(this.b[i]);
                                if (iG != -1 && Objects.equals(this.c[i], cVar.c[iG])) {
                                }
                            }
                            return true;
                        }
                    }
                    return false;
                }

                public final void f(com.github.catvod.spider.merge.js.n.b bVar, h hVar) {
                    int i = this.a;
                    HashSet hashSet = null;
                    for (int i2 = 0; i2 < i; i2++) {
                        String str = this.b[i2];
                        if (!i(str)) {
                            String strA = a.a(str, 1);
                            if (!strA.equals(str)) {
                                if (hashSet == null) {
                                    hashSet = new HashSet(this.a);
                                    for (int i3 = 0; i3 < this.a; i3++) {
                                        String str2 = this.b[i3];
                                        if (!i(str2)) {
                                            hashSet.add(com.github.catvod.spider.merge.js.n.b.c(str2));
                                        }
                                    }
                                }
                                while (!hashSet.add(com.github.catvod.spider.merge.js.n.b.c(strA))) {
                                    StringBuilder sbB = com.github.catvod.spider.merge.js.n.j.b();
                                    sbB.append('_');
                                    sbB.append(strA);
                                    strA = com.github.catvod.spider.merge.js.n.j.l(sbB);
                                }
                            }
                            a.b(strA, (String) this.c[i2], bVar.a(' '), hVar);
                        }
                    }
                }

                public final int g(String str) {
                    com.github.catvod.spider.merge.js.m.g.e(str);
                    for (int i = 0; i < this.a; i++) {
                        if (str.equals(this.b[i])) {
                            return i;
                        }
                    }
                    return -1;
                }

                public final int h(String str) {
                    com.github.catvod.spider.merge.js.m.g.e(str);
                    for (int i = 0; i < this.a; i++) {
                        if (str.equalsIgnoreCase(this.b[i])) {
                            return i;
                        }
                    }
                    return -1;
                }

                public final int hashCode() {
                    return Arrays.hashCode(this.c) + (((this.a * 31) + Arrays.hashCode(this.b)) * 31);
                }

                @Override // java.lang.Iterable
                public final Iterator iterator() {
                    return new b(this);
                }

                public final void j(String str, String str2) {
                    com.github.catvod.spider.merge.js.m.g.e(str);
                    int iG = g(str);
                    if (iG != -1) {
                        this.c[iG] = str2;
                    } else {
                        a(str, str2);
                    }
                }

                public final void k(int i) {
                    if (i >= this.a) {
                        throw new com.github.catvod.spider.merge.js.m.h("Must be false");
                    }
                    c0 c0VarL = l();
                    if (c0VarL != null && !i(this.b[i])) {
                        int i2 = 0;
                        for (int i3 = 0; i3 < i; i3++) {
                            if (!i(this.b[i3])) {
                                i2++;
                            }
                        }
                        if (i2 >= 0) {
                            int[] iArr = c0VarL.f;
                            int i4 = i2 * 4;
                            if (i4 < iArr.length) {
                                int i5 = i4 + 4;
                                int length = iArr.length - i5;
                                if (length > 0) {
                                    System.arraycopy(iArr, i5, iArr, i4, length);
                                }
                                Arrays.fill(iArr, iArr.length - 4, iArr.length, -1);
                            }
                        }
                    }
                    int i6 = (this.a - i) - 1;
                    if (i6 > 0) {
                        String[] strArr = this.b;
                        int i7 = i + 1;
                        System.arraycopy(strArr, i7, strArr, i, i6);
                        Object[] objArr = this.c;
                        System.arraycopy(objArr, i7, objArr, i, i6);
                    }
                    int i8 = this.a - 1;
                    this.a = i8;
                    this.b[i8] = null;
                    this.c[i8] = null;
                }

                public final c0 l() {
                    int iG = g("/jsoup.spans");
                    if (iG == -1) {
                        return null;
                    }
                    return (c0) this.c[iG];
                }

                public final Map m() {
                    int iG = g("/jsoup.userdata");
                    if (iG != -1) {
                        return (Map) this.c[iG];
                    }
                    HashMap map = new HashMap();
                    a("/jsoup.userdata", map);
                    return map;
                }

                public final int n(String str) {
                    com.github.catvod.spider.merge.js.m.g.e(str);
                    int i = 0;
                    for (int i2 = 0; i2 < this.a; i2++) {
                        String str2 = this.b[i2];
                        if (!i(str2)) {
                            if (str.equals(str2)) {
                                return i;
                            }
                            i++;
                        }
                    }
                    return -1;
                }

                public final int size() {
                    if (this.a == 0) {
                        return 0;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < this.a; i2++) {
                        if (!i(this.b[i2])) {
                            i++;
                        }
                    }
                    return i;
                }

                public final String toString() {
                    StringBuilder sbB = com.github.catvod.spider.merge.js.n.j.b();
                    f(com.github.catvod.spider.merge.js.n.b.e(sbB), new h());
                    return com.github.catvod.spider.merge.js.n.j.l(sbB);
                }
            }
