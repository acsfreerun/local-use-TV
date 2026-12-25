            package com.github.catvod.spider.merge.js.p;

            import java.util.ArrayList;
            import java.util.Arrays;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class t0 {
                public static final char[] t;
                public static final int[] u = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
                public final a a;
                public final b0 b;
                public final c c;
                public final n0 h;
                public final m0 i;
                public o0 j;
                public final q0 n;
                public String o;
                public int p;
                public l3 d = l3.a;
                public r0 e = null;
                public boolean f = false;
                public final com.github.catvod.spider.merge.js.n.e g = new com.github.catvod.spider.merge.js.n.e();
                public final i0 k = new i0();
                public final k0 l = new k0();
                public final j0 m = new j0();
                public int q = 0;
                public final int[] r = new int[1];
                public final int[] s = new int[2];

                static {
                    char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
                    t = cArr;
                    Arrays.sort(cArr);
                }

                public t0(c cVar) {
                    this.c = cVar;
                    n0 n0Var = new n0(2, cVar);
                    this.h = n0Var;
                    this.j = n0Var;
                    this.i = new m0(3, cVar);
                    q0 q0Var = new q0(6, cVar);
                    q0Var.m = true;
                    this.n = q0Var;
                    this.a = cVar.b;
                    this.b = cVar.a.a;
                }

                public final void a(l3 l3Var) {
                    m(l3Var);
                    this.a.a();
                }

                public final void b(String str, Object... objArr) {
                    b0 b0Var = this.b;
                    if (b0Var.a()) {
                        b0Var.add(new com.github.catvod.spider.merge.js.n.e(this.a, String.format("Invalid character reference: ".concat(str), objArr)));
                    }
                }

                /* JADX WARN: Code duplicated, block: B:102:0x01b1  */
                /* JADX WARN: Code duplicated, block: B:104:0x01b7  */
                /* JADX WARN: Code duplicated, block: B:106:0x01bd  */
                /* JADX WARN: Code duplicated, block: B:108:0x01c3  */
                /* JADX WARN: Code duplicated, block: B:109:0x01c5  */
                /* JADX WARN: Code duplicated, block: B:111:0x01d1  */
                /* JADX WARN: Code duplicated, block: B:117:0x01e9  */
                /* JADX WARN: Code duplicated, block: B:120:0x01ff  */
                /* JADX WARN: Code duplicated, block: B:121:0x020d  */
                /* JADX WARN: Code duplicated, block: B:123:0x0217  */
                /* JADX WARN: Code duplicated, block: B:124:0x021c  */
                /* JADX WARN: Code duplicated, block: B:126:0x021f  */
                /* JADX WARN: Code duplicated, block: B:127:0x0223  */
                /* JADX WARN: Code duplicated, block: B:129:0x0226  */
                /* JADX WARN: Code duplicated, block: B:131:0x022b A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:132:0x022d A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:133:0x022e  */
                /* JADX WARN: Code duplicated, block: B:147:0x01a9 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:149:? A[LOOP:4: B:95:0x0199->B:149:?, LOOP_END, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:14:0x0032  */
                /* JADX WARN: Code duplicated, block: B:16:0x003c  */
                /* JADX WARN: Code duplicated, block: B:19:0x0054  */
                /* JADX WARN: Code duplicated, block: B:21:0x005c  */
                /* JADX WARN: Code duplicated, block: B:28:0x0077  */
                /* JADX WARN: Code duplicated, block: B:29:0x0081  */
                /* JADX WARN: Code duplicated, block: B:31:0x008d  */
                /* JADX WARN: Code duplicated, block: B:38:0x009e  */
                /* JADX WARN: Code duplicated, block: B:41:0x00ad  */
                /* JADX WARN: Code duplicated, block: B:43:0x00b8  */
                /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
                /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
                /* JADX WARN: Code duplicated, block: B:48:0x00ce  */
                /* JADX WARN: Code duplicated, block: B:62:0x0100  */
                /* JADX WARN: Code duplicated, block: B:64:0x0113  */
                /* JADX WARN: Code duplicated, block: B:78:0x0163  */
                /* JADX WARN: Code duplicated, block: B:79:0x0168  */
                /* JADX WARN: Code duplicated, block: B:82:0x016c  */
                /* JADX WARN: Code duplicated, block: B:84:0x0176  */
                /* JADX WARN: Code duplicated, block: B:85:0x017b  */
                /* JADX WARN: Code duplicated, block: B:91:0x0186  */
                /* JADX WARN: Code duplicated, block: B:94:0x0192  */
                /* JADX WARN: Code duplicated, block: B:96:0x019b  */
                /* JADX WARN: Code restructure failed: missing block: B:112:0x01db, code lost:
                
                    if (r0.o('=', '-', '_') == false) goto L115;
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final int[] c(Character ch, boolean z) {
                    boolean zL;
                    String strC;
                    int[] iArr;
                    int i;
                    int i2;
                    String strC2;
                    boolean zN;
                    com.github.catvod.spider.merge.js.o.r rVar;
                    int iBinarySearch;
                    int i3;
                    String str;
                    int[] iArr2;
                    com.github.catvod.spider.merge.js.o.r rVar2;
                    int iBinarySearch2;
                    int i4;
                    char c;
                    boolean zG;
                    com.github.catvod.spider.merge.js.o.r rVar3;
                    int iBinarySearch3;
                    int i5;
                    ArrayList arrayList;
                    int size;
                    int i6;
                    String str2;
                    boolean zM;
                    int i7;
                    int i8;
                    char[] cArr;
                    int i9;
                    char c2;
                    int i10;
                    int iIntValue;
                    int i11;
                    int i12;
                    int i13;
                    a aVar = this.a;
                    if (!aVar.k() && (ch == null || ch.charValue() != aVar.j())) {
                        aVar.b();
                        if (aVar.k()) {
                            if (aVar.e - aVar.d < 1024) {
                                aVar.f = 0;
                            }
                            aVar.b();
                            aVar.h = aVar.d;
                            zL = aVar.l("#");
                            strC = "";
                            iArr = this.r;
                            if (zL) {
                                zM = aVar.m("X");
                                if (zM) {
                                    aVar.b();
                                    i11 = aVar.d;
                                    i12 = aVar.e;
                                    char[] cArr2 = aVar.c;
                                    i13 = i11;
                                    while (i13 < i12) {
                                        i13++;
                                    }
                                    aVar.d = i13;
                                    if (i13 > i11) {
                                        strC = a.c(aVar.c, aVar.a, i11, i13 - i11);
                                    }
                                } else {
                                    aVar.b();
                                    i7 = aVar.d;
                                    i8 = aVar.e;
                                    cArr = aVar.c;
                                    i9 = i7;
                                    while (i9 < i8) {
                                        c2 = cArr[i9];
                                        if (c2 < '0') {
                                            break;
                                        }
                                        break;
                                        break;
                                    }
                                    aVar.d = i9;
                                    if (i9 > i7) {
                                        strC = a.c(aVar.c, aVar.a, i7, i9 - i7);
                                    }
                                }
                                if (strC.isEmpty()) {
                                    b("numeric reference with no numerals", new Object[0]);
                                    aVar.t();
                                    return null;
                                }
                                aVar.h = -1;
                                if (!aVar.l(";")) {
                                    b("missing semicolon on [&#%s]", strC);
                                }
                                if (zM) {
                                    i10 = 16;
                                } else {
                                    i10 = 10;
                                }
                                iIntValue = Integer.valueOf(strC, i10).intValue();
                                if (iIntValue != -1) {
                                    b("character [%s] outside of valid range", Integer.valueOf(iIntValue));
                                    iArr[0] = 65533;
                                } else {
                                    b("character [%s] outside of valid range", Integer.valueOf(iIntValue));
                                    iArr[0] = 65533;
                                }
                                return iArr;
                            }
                            aVar.b();
                            int i14 = aVar.d;
                            while (true) {
                                i = aVar.d;
                                if (i >= aVar.e) {
                                    break;
                                }
                                break;
                                break;
                                aVar.d++;
                            }
                            while (true) {
                                i2 = aVar.d;
                                if (i2 < aVar.e) {
                                    break;
                                }
                                aVar.d++;
                            }
                            strC2 = a.c(aVar.c, aVar.a, i14, aVar.d - i14);
                            zN = aVar.n(';');
                            char[] cArr3 = com.github.catvod.spider.merge.js.o.s.a;
                            rVar = com.github.catvod.spider.merge.js.o.r.base;
                            iBinarySearch = Arrays.binarySearch(rVar.a, strC2);
                            if (iBinarySearch >= 0) {
                                i3 = rVar.b[iBinarySearch];
                            } else {
                                i3 = -1;
                            }
                            if (i3 == -1) {
                                rVar3 = com.github.catvod.spider.merge.js.o.r.extended;
                                iBinarySearch3 = Arrays.binarySearch(rVar3.a, strC2);
                                if (iBinarySearch3 >= 0) {
                                    i5 = rVar3.b[iBinarySearch3];
                                } else {
                                    i5 = -1;
                                }
                                if (i5 != -1) {
                                }
                                aVar.t();
                                if (zN) {
                                    b("invalid named reference [%s]", strC2);
                                }
                                if (!z) {
                                    arrayList = com.github.catvod.spider.merge.js.o.s.c;
                                    size = arrayList.size();
                                    i6 = 0;
                                    while (i6 < size) {
                                        Object obj = arrayList.get(i6);
                                        i6++;
                                        str2 = (String) obj;
                                        if (strC2.startsWith(str2)) {
                                            strC = str2;
                                            break;
                                        }
                                    }
                                    if (!strC.isEmpty()) {
                                        aVar.l(strC);
                                        strC2 = strC;
                                    }
                                }
                            }
                            if (z) {
                                if (!aVar.p()) {
                                    if (aVar.k()) {
                                        zG = false;
                                    } else {
                                        zG = com.github.catvod.spider.merge.js.n.j.g(aVar.c[aVar.d]);
                                    }
                                    if (!zG) {
                                    }
                                }
                                aVar.t();
                                return null;
                            }
                            aVar.h = -1;
                            if (!aVar.l(";")) {
                                b("missing semicolon on [&%s]", strC2);
                            }
                            str = (String) com.github.catvod.spider.merge.js.o.s.b.get(strC2);
                            iArr2 = this.s;
                            if (str != null) {
                                iArr2[0] = str.codePointAt(0);
                                iArr2[1] = str.codePointAt(1);
                                c = 2;
                            } else {
                                rVar2 = com.github.catvod.spider.merge.js.o.r.extended;
                                iBinarySearch2 = Arrays.binarySearch(rVar2.a, strC2);
                                if (iBinarySearch2 >= 0) {
                                    i4 = rVar2.b[iBinarySearch2];
                                } else {
                                    i4 = -1;
                                }
                                if (i4 != -1) {
                                    iArr2[0] = i4;
                                    c = 1;
                                } else {
                                    c = 0;
                                }
                            }
                            if (c == 1) {
                                iArr[0] = iArr2[0];
                                return iArr;
                            }
                            if (c == 2) {
                                return iArr2;
                            }
                            throw new com.github.catvod.spider.merge.js.m.h("Unexpected characters returned for ".concat(strC2));
                        }
                        if (Arrays.binarySearch(t, aVar.c[aVar.d]) < 0) {
                            if (aVar.e - aVar.d < 1024) {
                                aVar.f = 0;
                            }
                            aVar.b();
                            aVar.h = aVar.d;
                            zL = aVar.l("#");
                            strC = "";
                            iArr = this.r;
                            if (zL) {
                                zM = aVar.m("X");
                                if (zM) {
                                    aVar.b();
                                    i11 = aVar.d;
                                    i12 = aVar.e;
                                    char[] cArr4 = aVar.c;
                                    i13 = i11;
                                    while (i13 < i12 && com.github.catvod.spider.merge.js.n.j.h(cArr4[i13])) {
                                        i13++;
                                    }
                                    aVar.d = i13;
                                    if (i13 > i11) {
                                        strC = a.c(aVar.c, aVar.a, i11, i13 - i11);
                                    }
                                } else {
                                    aVar.b();
                                    i7 = aVar.d;
                                    i8 = aVar.e;
                                    cArr = aVar.c;
                                    i9 = i7;
                                    while (i9 < i8) {
                                        c2 = cArr[i9];
                                        if (c2 < '0' || c2 > '9') {
                                            break;
                                        }
                                        i9++;
                                    }
                                    aVar.d = i9;
                                    if (i9 > i7) {
                                        strC = a.c(aVar.c, aVar.a, i7, i9 - i7);
                                    }
                                }
                                if (strC.isEmpty()) {
                                    b("numeric reference with no numerals", new Object[0]);
                                    aVar.t();
                                    return null;
                                }
                                aVar.h = -1;
                                if (!aVar.l(";")) {
                                    b("missing semicolon on [&#%s]", strC);
                                }
                                if (zM) {
                                    i10 = 16;
                                } else {
                                    i10 = 10;
                                }
                                try {
                                    iIntValue = Integer.valueOf(strC, i10).intValue();
                                } catch (NumberFormatException unused) {
                                    iIntValue = -1;
                                }
                                if (iIntValue != -1 || iIntValue > 1114111) {
                                    b("character [%s] outside of valid range", Integer.valueOf(iIntValue));
                                    iArr[0] = 65533;
                                } else {
                                    if (iIntValue >= 128 && iIntValue < 160) {
                                        b("character [%s] is not a valid unicode code point", Integer.valueOf(iIntValue));
                                        iIntValue = u[iIntValue - 128];
                                    }
                                    iArr[0] = iIntValue;
                                }
                                return iArr;
                            }
                            aVar.b();
                            int i15 = aVar.d;
                            while (true) {
                                i = aVar.d;
                                if (i >= aVar.e || !com.github.catvod.spider.merge.js.n.j.e(aVar.c[i])) {
                                    break;
                                }
                                aVar.d++;
                            }
                            while (true) {
                                i2 = aVar.d;
                                if (i2 < aVar.e || !com.github.catvod.spider.merge.js.n.j.g(aVar.c[i2])) {
                                    break;
                                }
                                aVar.d++;
                            }
                            strC2 = a.c(aVar.c, aVar.a, i15, aVar.d - i15);
                            zN = aVar.n(';');
                            char[] cArr5 = com.github.catvod.spider.merge.js.o.s.a;
                            rVar = com.github.catvod.spider.merge.js.o.r.base;
                            iBinarySearch = Arrays.binarySearch(rVar.a, strC2);
                            if (iBinarySearch >= 0) {
                                i3 = rVar.b[iBinarySearch];
                            } else {
                                i3 = -1;
                            }
                            if (i3 == -1) {
                                rVar3 = com.github.catvod.spider.merge.js.o.r.extended;
                                iBinarySearch3 = Arrays.binarySearch(rVar3.a, strC2);
                                if (iBinarySearch3 >= 0) {
                                    i5 = rVar3.b[iBinarySearch3];
                                } else {
                                    i5 = -1;
                                }
                                if (i5 != -1 || !zN) {
                                    aVar.t();
                                    if (zN) {
                                        b("invalid named reference [%s]", strC2);
                                    }
                                    if (!z) {
                                        arrayList = com.github.catvod.spider.merge.js.o.s.c;
                                        size = arrayList.size();
                                        i6 = 0;
                                        while (i6 < size) {
                                            Object obj2 = arrayList.get(i6);
                                            i6++;
                                            str2 = (String) obj2;
                                            if (strC2.startsWith(str2)) {
                                                strC = str2;
                                                break;
                                            }
                                        }
                                        if (!strC.isEmpty()) {
                                            aVar.l(strC);
                                            strC2 = strC;
                                        }
                                    }
                                }
                            }
                            if (z) {
                                if (!aVar.p()) {
                                    if (aVar.k()) {
                                        zG = false;
                                    } else {
                                        zG = com.github.catvod.spider.merge.js.n.j.g(aVar.c[aVar.d]);
                                    }
                                    if (!zG) {
                                    }
                                }
                                aVar.t();
                                return null;
                            }
                            aVar.h = -1;
                            if (!aVar.l(";")) {
                                b("missing semicolon on [&%s]", strC2);
                            }
                            str = (String) com.github.catvod.spider.merge.js.o.s.b.get(strC2);
                            iArr2 = this.s;
                            if (str != null) {
                                iArr2[0] = str.codePointAt(0);
                                iArr2[1] = str.codePointAt(1);
                                c = 2;
                            } else {
                                rVar2 = com.github.catvod.spider.merge.js.o.r.extended;
                                iBinarySearch2 = Arrays.binarySearch(rVar2.a, strC2);
                                if (iBinarySearch2 >= 0) {
                                    i4 = rVar2.b[iBinarySearch2];
                                } else {
                                    i4 = -1;
                                }
                                if (i4 != -1) {
                                    iArr2[0] = i4;
                                    c = 1;
                                } else {
                                    c = 0;
                                }
                            }
                            if (c == 1) {
                                iArr[0] = iArr2[0];
                                return iArr;
                            }
                            if (c == 2) {
                                return iArr2;
                            }
                            throw new com.github.catvod.spider.merge.js.m.h("Unexpected characters returned for ".concat(strC2));
                        }
                    }
                    return null;
                }

                public final void d(boolean z) {
                    o0 o0Var;
                    if (z) {
                        o0Var = this.h;
                        o0Var.f();
                    } else {
                        o0Var = this.i;
                        o0Var.f();
                    }
                    this.j = o0Var;
                }

                public final void e(char c) {
                    i0 i0Var = this.k;
                    i0Var.d.a(c);
                    i0Var.b = this.q;
                    i0Var.c = this.a.r();
                }

                public final void f(r0 r0Var) {
                    if (this.f) {
                        throw new com.github.catvod.spider.merge.js.m.h("Must be false");
                    }
                    this.e = r0Var;
                    this.f = true;
                    r0Var.b = this.p;
                    a aVar = this.a;
                    r0Var.c = aVar.r();
                    this.q = aVar.r();
                    int i = r0Var.a;
                    if (i == 2) {
                        this.o = ((n0) r0Var).d.g();
                        return;
                    }
                    if (i == 3) {
                        m0 m0Var = (m0) r0Var;
                        if (m0Var.g != null) {
                            Object[] objArr = {m0Var.m()};
                            b0 b0Var = this.b;
                            if (b0Var.a()) {
                                b0Var.add(new com.github.catvod.spider.merge.js.n.e(aVar, "Attributes incorrectly present on end tag [/%s]", objArr));
                            }
                        }
                    }
                }

                public final void g(String str) {
                    i0 i0Var = this.k;
                    i0Var.d.b(str);
                    i0Var.b = this.q;
                    i0Var.c = this.a.r();
                }

                public final void h() {
                    f(this.m);
                }

                public final void i() {
                    f(this.l);
                }

                public final void j() {
                    o0 o0Var = this.j;
                    if (o0Var.h.d()) {
                        o0Var.l();
                    }
                    f(this.j);
                }

                public final void k(l3 l3Var) {
                    b0 b0Var = this.b;
                    if (b0Var.a()) {
                        b0Var.add(new com.github.catvod.spider.merge.js.n.e(this.a, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{l3Var}));
                    }
                }

                public final void l(l3 l3Var) {
                    b0 b0Var = this.b;
                    if (b0Var.a()) {
                        a aVar = this.a;
                        b0Var.add(new com.github.catvod.spider.merge.js.n.e(aVar, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(aVar.j()), l3Var}));
                    }
                }

                public final void m(l3 l3Var) {
                    if (l3Var == l3.h) {
                        this.p = this.a.r();
                    }
                    this.d = l3Var;
                }
            }
