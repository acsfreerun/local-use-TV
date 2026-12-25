            package com.github.catvod.spider.merge.C0.c0;

            import com.github.catvod.spider.merge.C0.d0.D;
            import java.net.MalformedURLException;
            import java.net.URL;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.Collections;
            import java.util.LinkedList;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class r implements Cloneable {
                static final List<r> e = Collections.emptyList();
                r c;
                int d;

                protected r() {
                }

                private void B(int i) {
                    List<r> listN = n();
                    while (i < listN.size()) {
                        listN.get(i).d = i;
                        i++;
                    }
                }

                public final r A() {
                    return this.c;
                }

                public final void C() {
                    com.github.catvod.spider.merge.C0.N.a.k(this.c);
                    this.c.D(this);
                }

                protected void D(r rVar) {
                    com.github.catvod.spider.merge.C0.N.a.f(rVar.c == this);
                    int i = rVar.d;
                    n().remove(i);
                    B(i);
                    rVar.c = null;
                }

                public final void E(r rVar) {
                    com.github.catvod.spider.merge.C0.N.a.k(this.c);
                    r rVar2 = this.c;
                    rVar2.getClass();
                    com.github.catvod.spider.merge.C0.N.a.f(this.c == rVar2);
                    r rVar3 = rVar.c;
                    if (rVar3 != null) {
                        rVar3.D(rVar);
                    }
                    int i = this.d;
                    rVar2.n().set(i, rVar);
                    rVar.c = rVar2;
                    rVar.d = i;
                    this.c = null;
                }

                public r F() {
                    while (true) {
                        r rVar = this.c;
                        if (rVar == null) {
                            return this;
                        }
                        this = rVar;
                    }
                }

                public final void G(String str) {
                    l(str);
                }

                public final int H() {
                    return this.d;
                }

                public String a(String str) {
                    com.github.catvod.spider.merge.C0.N.a.i(str);
                    String externalForm = "";
                    if (p() && d().m(str)) {
                        String strE = e();
                        String strK = d().k(str);
                        int i = com.github.catvod.spider.merge.C0.b0.b.d;
                        try {
                            try {
                                externalForm = com.github.catvod.spider.merge.C0.b0.b.h(new URL(strE), strK).toExternalForm();
                            } catch (MalformedURLException e2) {
                                externalForm = new URL(strK).toExternalForm();
                            }
                        } catch (MalformedURLException e3) {
                        }
                    }
                    return externalForm;
                }

                public r b(String str, String str2) {
                    s.a(this).getClass();
                    d().u(D.c.a(str), str2);
                    return this;
                }

                public String c(String str) {
                    com.github.catvod.spider.merge.C0.N.a.k(str);
                    if (!p()) {
                        return "";
                    }
                    String strK = d().k(str);
                    if (strK.length() <= 0) {
                        return str.startsWith("abs:") ? a(str.substring(4)) : "";
                    }
                    return strK;
                }

                public abstract c d();

                public abstract String e();

                public final boolean equals(Object obj) {
                    return this == obj;
                }

                /* JADX WARN: Code duplicated, block: B:19:0x0051  */
                /* JADX WARN: Code duplicated, block: B:21:0x0054  */
                /* JADX WARN: Code duplicated, block: B:23:0x0058 A[LOOP:2: B:20:0x0052->B:23:0x0058, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:27:0x0065  */
                /* JADX WARN: Code duplicated, block: B:29:0x006e  */
                /* JADX WARN: Code duplicated, block: B:38:0x005b A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:41:0x0071 A[SYNTHETIC] */
                public final r f(r rVar) {
                    int i;
                    r rVar2;
                    r rVar3;
                    boolean z;
                    com.github.catvod.spider.merge.C0.N.a.k(this.c);
                    r rVar4 = this.c;
                    int i2 = this.d;
                    r[] rVarArr = {rVar};
                    rVar4.getClass();
                    List<r> listN = rVar4.n();
                    r rVarZ = rVarArr[0].z();
                    if (rVarZ == null || rVarZ.h() != 1) {
                        for (i = 0; i < 1; i++) {
                            if (rVarArr[i] != null) {
                                throw new IllegalArgumentException("Array must not contain any null objects");
                            }
                        }
                        for (int i3 = 0; i3 < 1; i3++) {
                            rVar2 = rVarArr[i3];
                            rVar2.getClass();
                            rVar3 = rVar2.c;
                            if (rVar3 != null) {
                                rVar3.D(rVar2);
                            }
                            rVar2.c = rVar4;
                        }
                        listN.addAll(i2, Arrays.asList(rVarArr));
                    } else {
                        List<r> listN2 = rVarZ.n();
                        int i4 = 1;
                        while (true) {
                            int i5 = i4 - 1;
                            if (i4 <= 0) {
                                z = true;
                                break;
                            }
                            if (rVarArr[i5] != listN2.get(i5)) {
                                z = false;
                                break;
                            }
                            i4 = i5;
                        }
                        if (z) {
                            rVarZ.m();
                            listN.addAll(i2, Arrays.asList(rVarArr));
                            int i6 = 1;
                            while (true) {
                                int i7 = i6 - 1;
                                if (i6 <= 0) {
                                    break;
                                }
                                rVarArr[i7].c = rVar4;
                                i6 = i7;
                            }
                        } else {
                            while (i < 1) {
                                if (rVarArr[i] != null) {
                                    throw new IllegalArgumentException("Array must not contain any null objects");
                                }
                            }
                            while (i3 < 1) {
                                rVar2 = rVarArr[i3];
                                rVar2.getClass();
                                rVar3 = rVar2.c;
                                if (rVar3 != null) {
                                    rVar3.D(rVar2);
                                }
                                rVar2.c = rVar4;
                            }
                            listN.addAll(i2, Arrays.asList(rVarArr));
                        }
                    }
                    rVar4.B(i2);
                    return this;
                }

                public final r g(int i) {
                    return n().get(i);
                }

                public abstract int h();

                public final List<r> i() {
                    if (h() == 0) {
                        return e;
                    }
                    List<r> listN = n();
                    ArrayList arrayList = new ArrayList(listN.size());
                    arrayList.addAll(listN);
                    return Collections.unmodifiableList(arrayList);
                }

                @Override // 
                public r j() {
                    r rVarK = k(null);
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(rVarK);
                    while (!linkedList.isEmpty()) {
                        r rVar = (r) linkedList.remove();
                        int iH = rVar.h();
                        for (int i = 0; i < iH; i++) {
                            List<r> listN = rVar.n();
                            r rVarK2 = listN.get(i).k(rVar);
                            listN.set(i, rVarK2);
                            linkedList.add(rVarK2);
                        }
                    }
                    return rVarK;
                }

                protected r k(r rVar) {
                    try {
                        r rVar2 = (r) super.clone();
                        rVar2.c = rVar;
                        rVar2.d = rVar == null ? 0 : this.d;
                        return rVar2;
                    } catch (CloneNotSupportedException e2) {
                        throw new RuntimeException(e2);
                    }
                }

                protected abstract void l(String str);

                public abstract r m();

                protected abstract List<r> n();

                public final boolean o(String str) {
                    com.github.catvod.spider.merge.C0.N.a.k(str);
                    if (!p()) {
                        return false;
                    }
                    if (str.startsWith("abs:")) {
                        String strSubstring = str.substring(4);
                        if (d().m(strSubstring) && !a(strSubstring).isEmpty()) {
                            return true;
                        }
                    }
                    return d().m(str);
                }

                protected abstract boolean p();

                public final boolean q() {
                    return this.c != null;
                }

                protected final void r(Appendable appendable, int i, g gVar) {
                    appendable.append('\n').append(com.github.catvod.spider.merge.C0.b0.b.f(gVar.d() * i));
                }

                public final r s() {
                    r rVar = this.c;
                    if (rVar == null) {
                        return null;
                    }
                    List<r> listN = rVar.n();
                    int i = this.d + 1;
                    if (listN.size() > i) {
                        return listN.get(i);
                    }
                    return null;
                }

                public abstract String t();

                public String toString() {
                    return u();
                }

                public String u() {
                    StringBuilder sbA = com.github.catvod.spider.merge.C0.b0.b.a();
                    v(sbA);
                    return com.github.catvod.spider.merge.C0.b0.b.g(sbA);
                }

                protected final void v(Appendable appendable) {
                    h hVarY = y();
                    if (hVarY == null) {
                        hVarY = new h();
                    }
                    com.github.catvod.spider.merge.C0.W.a.c(new q(appendable, hVarY.s0()), this);
                }

                abstract void w(Appendable appendable, int i, g gVar);

                abstract void x(Appendable appendable, int i, g gVar);

                public final h y() {
                    r rVarF = F();
                    if (rVarF instanceof h) {
                        return (h) rVarF;
                    }
                    return null;
                }

                public r z() {
                    return this.c;
                }
            }
