            package com.github.catvod.spider.merge.C0.Q;

            import com.github.catvod.spider.merge.C0.S.j;
            import java.io.InvalidClassException;
            import java.util.ArrayList;
            import java.util.List;
            import java.util.Locale;
            import java.util.UUID;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class k {
                private static final UUID b;
                private static final UUID c;
                private static final UUID d;
                private static final List<UUID> e;
                public static final UUID f;
                private final g a = g.a();

                static {
                    UUID uuidFromString = UUID.fromString("33761B2D-78BB-4A43-8B0B-4F5BEE8AACF3");
                    UUID uuidFromString2 = UUID.fromString("1DA0C57D-6C06-438A-9B27-10BCB3CE0F61");
                    b = uuidFromString2;
                    UUID uuidFromString3 = UUID.fromString("AADB8D7E-AEEF-4415-AD2B-8204D6CF042E");
                    c = uuidFromString3;
                    UUID uuidFromString4 = UUID.fromString("59627784-3BE5-417A-B9EB-8131A7286089");
                    d = uuidFromString4;
                    ArrayList arrayList = new ArrayList();
                    e = arrayList;
                    arrayList.add(uuidFromString);
                    arrayList.add(uuidFromString2);
                    arrayList.add(uuidFromString3);
                    arrayList.add(uuidFromString4);
                    f = uuidFromString4;
                }

                private int c(char[] cArr, int i, List<j> list, j jVar) {
                    int size = i + 1;
                    char c2 = cArr[i];
                    for (int i2 = 0; i2 < c2; i2++) {
                        char c3 = cArr[size];
                        int i3 = size + 1;
                        j jVar2 = new j(new int[0]);
                        list.add(jVar2);
                        if (cArr[i3] != 0) {
                            jVar2.a(-1);
                        }
                        size = i3 + 1;
                        for (int i4 = 0; i4 < c3; i4++) {
                            int iA = jVar.a(cArr, size);
                            int size2 = size + jVar.size();
                            int iA2 = jVar.a(cArr, size2);
                            size = size2 + jVar.size();
                            jVar2.b(iA, iA2);
                        }
                    }
                    return size;
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<java.util.UUID>] */
                protected static boolean d(UUID uuid, UUID uuid2) {
                    ?? r1 = e;
                    int iIndexOf = r1.indexOf(uuid);
                    return iIndexOf >= 0 && r1.indexOf(uuid2) >= iIndexOf;
                }

                protected static long e(char[] cArr, int i) {
                    int i2 = i + 2;
                    return ((cArr[i] | (cArr[i + 1] << 16)) & 4294967295L) | (((long) ((cArr[i2 + 1] << 16) | cArr[i2])) << 32);
                }

                protected final void a(boolean z) {
                    if (!z) {
                        throw new IllegalStateException((String) null);
                    }
                }

                /* JADX WARN: Code duplicated, block: B:222:0x0570  */
                /* JADX WARN: Code duplicated, block: B:26:0x00a9  */
                /* JADX WARN: Code duplicated, block: B:40:0x0104  */
                /* JADX WARN: Code duplicated, block: B:42:0x0108  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v13, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                /* JADX WARN: Type inference failed for: r1v112, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                /* JADX WARN: Type inference failed for: r1v29, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                /* JADX WARN: Type inference failed for: r1v36, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                /* JADX WARN: Type inference failed for: r1v38, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                /* JADX WARN: Type inference failed for: r1v9, types: [java.util.ArrayList, java.util.List<java.util.UUID>] */
                /* JADX WARN: Type inference failed for: r1v94, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                /* JADX WARN: Type inference failed for: r2v71, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                /* JADX WARN: Type inference failed for: r2v81, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                /* JADX WARN: Type inference failed for: r4v29, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                /* JADX WARN: Type inference failed for: r5v11, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.r0>] */
                /* JADX WARN: Type inference failed for: r5v7, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                /* JADX WARN: Type inference failed for: r5v8, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.v>] */
                /* JADX WARN: Type inference failed for: r9v10, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                /* JADX WARN: Type inference failed for: r9v12, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                /* JADX WARN: Type inference failed for: r9v13, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                /* JADX WARN: Type inference failed for: r9v9, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                public final a b(char[] cArr) {
                    int i;
                    J f2;
                    c0 xVar;
                    int i2;
                    O o;
                    O sVar;
                    char[] cArr2 = (char[]) cArr.clone();
                    for (int i3 = 1; i3 < cArr2.length; i3++) {
                        cArr2[i3] = (char) (cArr2[i3] - 2);
                    }
                    char c2 = cArr2[0];
                    if (c2 != 3) {
                        throw new UnsupportedOperationException(new InvalidClassException(a.class.getName(), String.format(Locale.getDefault(), "Could not deserialize ATN with version %d (expected %d).", Integer.valueOf(c2), 3)));
                    }
                    UUID uuid = new UUID(e(cArr2, 5), e(cArr2, 1));
                    if (!e.contains(uuid)) {
                        throw new UnsupportedOperationException(new InvalidClassException(a.class.getName(), String.format(Locale.getDefault(), "Could not deserialize ATN with UUID %s (expected %s or a legacy UUID).", uuid, f)));
                    }
                    boolean zD = d(b, uuid);
                    boolean zD2 = d(c, uuid);
                    a aVar = new a(com.github.catvod.spider.merge.C0.l.a.b(2)[cArr2[9]], cArr2[10]);
                    ArrayList<com.github.catvod.spider.merge.C0.S.l> arrayList = new ArrayList();
                    ArrayList<com.github.catvod.spider.merge.C0.S.l> arrayList2 = new ArrayList();
                    char c3 = cArr2[11];
                    int i4 = 0;
                    int i5 = 12;
                    while (i4 < c3) {
                        int i6 = i5 + 1;
                        char c4 = cArr2[i5];
                        if (c4 == 0) {
                            aVar.a(null);
                        } else {
                            int i7 = i6 + 1;
                            char c5 = cArr2[i6];
                            char c6 = c5 == 65535 ? (char) 65535 : c5;
                            switch (c4) {
                                case 0:
                                    o = null;
                                    if (c4 == '\f') {
                                        arrayList.add(new com.github.catvod.spider.merge.C0.S.l(o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else if (o instanceof u) {
                                        arrayList2.add(new com.github.catvod.spider.merge.C0.S.l((u) o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else {
                                        i6 = i7;
                                    }
                                    aVar.a(o);
                                    break;
                                case 1:
                                    sVar = new s();
                                    ((m) sVar).c = c6;
                                    o = sVar;
                                    if (c4 == '\f') {
                                        arrayList.add(new com.github.catvod.spider.merge.C0.S.l(o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else if (o instanceof u) {
                                        arrayList2.add(new com.github.catvod.spider.merge.C0.S.l((u) o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else {
                                        i6 = i7;
                                    }
                                    aVar.a(o);
                                    break;
                                case 2:
                                    sVar = new d0();
                                    ((m) sVar).c = c6;
                                    o = sVar;
                                    if (c4 == '\f') {
                                        arrayList.add(new com.github.catvod.spider.merge.C0.S.l(o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else if (o instanceof u) {
                                        arrayList2.add(new com.github.catvod.spider.merge.C0.S.l((u) o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else {
                                        i6 = i7;
                                    }
                                    aVar.a(o);
                                    break;
                                case 3:
                                    sVar = new r();
                                    ((m) sVar).c = c6;
                                    o = sVar;
                                    if (c4 == '\f') {
                                        arrayList.add(new com.github.catvod.spider.merge.C0.S.l(o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else if (o instanceof u) {
                                        arrayList2.add(new com.github.catvod.spider.merge.C0.S.l((u) o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else {
                                        i6 = i7;
                                    }
                                    aVar.a(o);
                                    break;
                                case 4:
                                    sVar = new T();
                                    ((m) sVar).c = c6;
                                    o = sVar;
                                    if (c4 == '\f') {
                                        arrayList.add(new com.github.catvod.spider.merge.C0.S.l(o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else if (o instanceof u) {
                                        arrayList2.add(new com.github.catvod.spider.merge.C0.S.l((u) o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else {
                                        i6 = i7;
                                    }
                                    aVar.a(o);
                                    break;
                                case 5:
                                    sVar = new o0();
                                    ((m) sVar).c = c6;
                                    o = sVar;
                                    if (c4 == '\f') {
                                        arrayList.add(new com.github.catvod.spider.merge.C0.S.l(o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else if (o instanceof u) {
                                        arrayList2.add(new com.github.catvod.spider.merge.C0.S.l((u) o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else {
                                        i6 = i7;
                                    }
                                    aVar.a(o);
                                    break;
                                case 6:
                                    sVar = new r0();
                                    ((m) sVar).c = c6;
                                    o = sVar;
                                    if (c4 == '\f') {
                                        arrayList.add(new com.github.catvod.spider.merge.C0.S.l(o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else if (o instanceof u) {
                                        arrayList2.add(new com.github.catvod.spider.merge.C0.S.l((u) o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else {
                                        i6 = i7;
                                    }
                                    aVar.a(o);
                                    break;
                                case 7:
                                    sVar = new e0();
                                    ((m) sVar).c = c6;
                                    o = sVar;
                                    if (c4 == '\f') {
                                        arrayList.add(new com.github.catvod.spider.merge.C0.S.l(o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else if (o instanceof u) {
                                        arrayList2.add(new com.github.catvod.spider.merge.C0.S.l((u) o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else {
                                        i6 = i7;
                                    }
                                    aVar.a(o);
                                    break;
                                case '\b':
                                    sVar = new t();
                                    ((m) sVar).c = c6;
                                    o = sVar;
                                    if (c4 == '\f') {
                                        arrayList.add(new com.github.catvod.spider.merge.C0.S.l(o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else if (o instanceof u) {
                                        arrayList2.add(new com.github.catvod.spider.merge.C0.S.l((u) o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else {
                                        i6 = i7;
                                    }
                                    aVar.a(o);
                                    break;
                                case '\t':
                                    sVar = new q0();
                                    ((m) sVar).c = c6;
                                    o = sVar;
                                    if (c4 == '\f') {
                                        arrayList.add(new com.github.catvod.spider.merge.C0.S.l(o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else if (o instanceof u) {
                                        arrayList2.add(new com.github.catvod.spider.merge.C0.S.l((u) o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else {
                                        i6 = i7;
                                    }
                                    aVar.a(o);
                                    break;
                                case '\n':
                                    sVar = new p0();
                                    ((m) sVar).c = c6;
                                    o = sVar;
                                    if (c4 == '\f') {
                                        arrayList.add(new com.github.catvod.spider.merge.C0.S.l(o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else if (o instanceof u) {
                                        arrayList2.add(new com.github.catvod.spider.merge.C0.S.l((u) o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else {
                                        i6 = i7;
                                    }
                                    aVar.a(o);
                                    break;
                                case 11:
                                    sVar = new U();
                                    ((m) sVar).c = c6;
                                    o = sVar;
                                    if (c4 == '\f') {
                                        arrayList.add(new com.github.catvod.spider.merge.C0.S.l(o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else if (o instanceof u) {
                                        arrayList2.add(new com.github.catvod.spider.merge.C0.S.l((u) o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else {
                                        i6 = i7;
                                    }
                                    aVar.a(o);
                                    break;
                                case '\f':
                                    sVar = new O();
                                    ((m) sVar).c = c6;
                                    o = sVar;
                                    if (c4 == '\f') {
                                        arrayList.add(new com.github.catvod.spider.merge.C0.S.l(o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else if (o instanceof u) {
                                        arrayList2.add(new com.github.catvod.spider.merge.C0.S.l((u) o, Integer.valueOf(cArr2[i7])));
                                        i6 = i7 + 1;
                                    } else {
                                        i6 = i7;
                                    }
                                    aVar.a(o);
                                    break;
                                default:
                                    throw new IllegalArgumentException(String.format(Locale.getDefault(), "The specified state type %d is not valid.", Integer.valueOf(c4)));
                            }
                        }
                        i4++;
                        i5 = i6;
                    }
                    for (com.github.catvod.spider.merge.C0.S.l lVar : arrayList) {
                        ((O) lVar.c).g = (m) aVar.a.get(((Integer) lVar.d).intValue());
                    }
                    for (com.github.catvod.spider.merge.C0.S.l lVar2 : arrayList2) {
                        ((u) lVar2.c).i = (t) aVar.a.get(((Integer) lVar2.d).intValue());
                    }
                    int i8 = i5 + 1;
                    char c7 = cArr2[i5];
                    for (int i9 = 0; i9 < c7; i9++) {
                        ((v) aVar.a.get(cArr2[i8])).h = true;
                        i8++;
                    }
                    if (zD) {
                        char c8 = cArr2[i8];
                        int i10 = i8 + 1;
                        for (int i11 = 0; i11 < c8; i11++) {
                            ((d0) aVar.a.get(cArr2[i10])).h = true;
                            i10++;
                        }
                        i = i10;
                    } else {
                        i = i8;
                    }
                    int i12 = i + 1;
                    char c9 = cArr2[i];
                    if (aVar.e == 1) {
                        aVar.g = new int[c9];
                    }
                    aVar.c = new d0[c9];
                    int i13 = 0;
                    int i14 = i12;
                    while (i13 < c9) {
                        int i15 = i14 + 1;
                        aVar.c[i13] = (d0) aVar.a.get(cArr2[i14]);
                        if (aVar.e == 1) {
                            int i16 = i15 + 1;
                            char c10 = cArr2[i15];
                            int i17 = c10;
                            if (c10 == 65535) {
                                i17 = -1;
                            }
                            aVar.g[i13] = i17;
                            if (d(c, uuid)) {
                                i2 = i16;
                            } else {
                                i2 = i16 + 1;
                                char c11 = cArr2[i16];
                            }
                        } else {
                            i2 = i15;
                        }
                        i13++;
                        i14 = i2;
                    }
                    aVar.d = new e0[c9];
                    for (e0 e0Var : aVar.a) {
                        if (e0Var instanceof e0) {
                            e0 e0Var2 = e0Var;
                            e0[] e0VarArr = aVar.d;
                            int i18 = ((m) e0Var).c;
                            e0VarArr[i18] = e0Var2;
                            aVar.c[i18].g = e0Var2;
                        }
                    }
                    int i19 = i14 + 1;
                    char c12 = cArr2[i14];
                    for (int i20 = 0; i20 < c12; i20++) {
                        aVar.i.add((r0) aVar.a.get(cArr2[i19]));
                        i19++;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int iC = c(cArr2, i19, arrayList3, new h());
                    if (d(d, uuid)) {
                        iC = c(cArr2, iC, arrayList3, new i());
                    }
                    char c13 = cArr2[iC];
                    int i21 = 0;
                    int i22 = iC + 1;
                    while (i21 < c13) {
                        char c14 = cArr2[i22];
                        char c15 = cArr2[i22 + 1];
                        char c16 = cArr2[i22 + 2];
                        char c17 = cArr2[i22 + 3];
                        char c18 = cArr2[i22 + 4];
                        char c19 = cArr2[i22 + 5];
                        m mVar = (m) aVar.a.get(c15);
                        switch (c16) {
                            case 1:
                                xVar = new x(mVar);
                                break;
                            case 2:
                                xVar = c19 != 0 ? new c0(mVar, -1, c18) : new c0(mVar, c17, c18);
                                break;
                            case 3:
                                xVar = new f0((d0) aVar.a.get(c17), c19, mVar);
                                break;
                            case 4:
                                xVar = new W(mVar, c17, c18, c19 != 0);
                                break;
                            case 5:
                                xVar = c19 != 0 ? new q(mVar, -1) : new q(mVar, c17);
                                break;
                            case 6:
                                xVar = new o(mVar, c17, c18);
                                break;
                            case 7:
                                xVar = new m0(mVar, (j) arrayList3.get(c17));
                                break;
                            case '\b':
                                xVar = new P(mVar, (j) arrayList3.get(c17));
                                break;
                            case '\t':
                                xVar = new u0(mVar);
                                break;
                            case '\n':
                                xVar = new V(mVar, c17);
                                break;
                            default:
                                throw new IllegalArgumentException("The specified transition type is not valid.");
                        }
                        ((m) aVar.a.get(c14)).a(xVar);
                        i21++;
                        i22 += 6;
                    }
                    for (m mVar2 : aVar.a) {
                        int i23 = 0;
                        while (true) {
                            int i24 = i23;
                            if (i24 < mVar2.b()) {
                                f0 f0VarD = mVar2.d(i24);
                                if (f0VarD instanceof f0) {
                                    f0 f0Var = f0VarD;
                                    d0[] d0VarArr = aVar.c;
                                    int i25 = ((t0) f0Var).a.c;
                                    if (!d0VarArr[i25].h || f0Var.b != 0) {
                                        i25 = -1;
                                    }
                                    aVar.d[((t0) f0Var).a.c].a(new x(f0Var.c, i25));
                                }
                                i23 = i24 + 1;
                            }
                        }
                    }
                    for (u uVar : aVar.a) {
                        if (uVar instanceof u) {
                            u uVar2 = uVar;
                            t tVar = uVar2.i;
                            if (tVar == null) {
                                throw new IllegalStateException();
                            }
                            if (tVar.g != null) {
                                throw new IllegalStateException();
                            }
                            tVar.g = uVar2;
                        }
                        if (uVar instanceof U) {
                            U u = (U) uVar;
                            int i26 = 0;
                            while (true) {
                                int i27 = i26;
                                if (i27 < u.b()) {
                                    T t = u.d(i27).a;
                                    if (t instanceof T) {
                                        t.j = u;
                                    }
                                    i26 = i27 + 1;
                                }
                            }
                        } else if (uVar instanceof q0) {
                            q0 q0Var = (q0) uVar;
                            int i28 = 0;
                            while (true) {
                                int i29 = i28;
                                if (i29 < q0Var.b()) {
                                    m mVar3 = q0Var.d(i29).a;
                                    if (mVar3 instanceof p0) {
                                        ((p0) mVar3).i = q0Var;
                                    }
                                    i28 = i29 + 1;
                                }
                            }
                        }
                    }
                    int i30 = i22 + 1;
                    char c20 = cArr2[i22];
                    for (int i31 = 1; i31 <= c20; i31++) {
                        v vVar = (v) aVar.a.get(cArr2[i30]);
                        aVar.b.add(vVar);
                        vVar.g = i31 - 1;
                        i30++;
                    }
                    if (aVar.e == 1) {
                        if (zD2) {
                            int i32 = i30 + 1;
                            aVar.h = new C[cArr2[i30]];
                            int i33 = 0;
                            while (i33 < aVar.h.length) {
                                int i34 = i32 + 1;
                                Enum r5 = E.values()[cArr2[i32]];
                                int i35 = i34 + 1;
                                char c21 = cArr2[i34];
                                int i36 = c21;
                                if (c21 == 65535) {
                                    i36 = -1;
                                }
                                char c22 = cArr2[i35];
                                int i37 = c22;
                                if (c22 == 65535) {
                                    i37 = -1;
                                }
                                switch (r5.ordinal()) {
                                    case 0:
                                        f2 = new F(i36);
                                        break;
                                    case 1:
                                        f2 = new G(i36, i37);
                                        break;
                                    case 2:
                                        f2 = new I(i36);
                                        break;
                                    case 3:
                                        f2 = J.a;
                                        break;
                                    case 4:
                                        f2 = K.a;
                                        break;
                                    case 5:
                                        f2 = new L(i36);
                                        break;
                                    case 6:
                                        f2 = M.a;
                                        break;
                                    case 7:
                                        f2 = new N(i36);
                                        break;
                                    default:
                                        throw new IllegalArgumentException(String.format(Locale.getDefault(), "The specified lexer action type %d is not valid.", r5));
                                }
                                aVar.h[i33] = f2;
                                i33++;
                                i32 = i35 + 1;
                            }
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            for (m mVar4 : aVar.a) {
                                int i38 = 0;
                                while (true) {
                                    int i39 = i38;
                                    if (i39 < mVar4.b()) {
                                        o oVarD = mVar4.d(i39);
                                        if (oVarD instanceof o) {
                                            o oVar = oVarD;
                                            int i40 = oVar.b;
                                            G g = new G(i40, oVar.c);
                                            mVar4.e.set(i39, new o(((t0) oVarD).a, i40, arrayList4.size()));
                                            arrayList4.add(g);
                                        }
                                        i38 = i39 + 1;
                                    }
                                }
                            }
                            aVar.h = (C[]) arrayList4.toArray(new C[arrayList4.size()]);
                        }
                    }
                    for (m mVar5 : aVar.a) {
                        if ((mVar5 instanceof p0) && aVar.c[mVar5.c].h) {
                            m mVar6 = mVar5.d(mVar5.b() - 1).a;
                            if ((mVar6 instanceof O) && mVar6.d && (mVar6.d(0).a instanceof e0)) {
                                ((p0) mVar5).j = true;
                            }
                        }
                    }
                    this.a.getClass();
                    f(aVar);
                    this.a.getClass();
                    return aVar;
                }

                /* JADX WARN: Code duplicated, block: B:66:0x00ce  */
                /* JADX WARN: Code duplicated, block: B:86:0x0114  */
                /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.C0.Q.m>] */
                protected final void f(a aVar) {
                    boolean z;
                    boolean z2;
                    for (T t : aVar.a) {
                        if (t != null) {
                            a(((m) t).d || t.b() <= 1);
                            if (t instanceof T) {
                                a(t.j != null);
                            }
                            if (t instanceof p0) {
                                p0 p0Var = (p0) t;
                                a(p0Var.i != null);
                                a(p0Var.b() == 2);
                                if (p0Var.d(0).a instanceof o0) {
                                    a(p0Var.d(1).a instanceof O);
                                    z2 = !p0Var.h;
                                } else {
                                    if (!(p0Var.d(0).a instanceof O)) {
                                        throw new IllegalStateException();
                                    }
                                    a(p0Var.d(1).a instanceof o0);
                                    z2 = p0Var.h;
                                }
                                a(z2);
                            }
                            if (t instanceof q0) {
                                a(t.b() == 1);
                                a(t.d(0).a instanceof p0);
                            }
                            if (t instanceof O) {
                                a(((O) t).g != null);
                            }
                            if (t instanceof d0) {
                                a(((d0) t).g != null);
                            }
                            if (t instanceof u) {
                                a(((u) t).i != null);
                            }
                            if (t instanceof t) {
                                a(((t) t).g != null);
                            }
                            if (t instanceof v) {
                                v vVar = (v) t;
                                if (vVar.b() <= 1 || vVar.g >= 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else if (t.b() <= 1 || (t instanceof e0)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            a(z);
                        }
                    }
                }
            }
