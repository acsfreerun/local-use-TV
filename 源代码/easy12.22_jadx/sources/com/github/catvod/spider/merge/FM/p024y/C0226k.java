            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.k;
            import com.github.catvod.spider.merge.FM.A.n;
            import com.github.catvod.spider.merge.FM.p023x.C0211g;
            import java.io.InvalidClassException;
            import java.util.ArrayList;
            import java.util.List;
            import java.util.Locale;
            import java.util.UUID;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.y.k, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0226k {
                private static final UUID b;
                private static final UUID c;
                private static final UUID d;
                private static final List<UUID> e;
                public static final UUID f;
                private final C0222g a = C0222g.a();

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

                private int c(char[] cArr, int i, List<k> list, InterfaceC0225j interfaceC0225j) {
                    int size = i + 1;
                    char c2 = cArr[i];
                    for (int i2 = 0; i2 < c2; i2++) {
                        char c3 = cArr[size];
                        int i3 = size + 1;
                        k kVar = new k(new int[0]);
                        list.add(kVar);
                        int i4 = i3 + 1;
                        if (cArr[i3] != 0) {
                            kVar.a(-1);
                        }
                        size = i4;
                        for (int i5 = 0; i5 < c3; i5++) {
                            int iA = interfaceC0225j.a(cArr, size);
                            int size2 = size + interfaceC0225j.size();
                            int iA2 = interfaceC0225j.a(cArr, size2);
                            size = size2 + interfaceC0225j.size();
                            kVar.b(iA, iA2);
                        }
                    }
                    return size;
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<java.util.UUID>] */
                protected static boolean d(UUID uuid, UUID uuid2) {
                    ?? r0 = e;
                    int iIndexOf = r0.indexOf(uuid);
                    return iIndexOf >= 0 && r0.indexOf(uuid2) >= iIndexOf;
                }

                protected static long e(char[] cArr, int i) {
                    long j = ((long) (cArr[i] | (cArr[i + 1] << 16))) & 4294967295L;
                    int i2 = i + 2;
                    return (((long) ((cArr[i2 + 1] << 16) | cArr[i2])) << 32) | j;
                }

                protected final void a(boolean z) {
                    if (!z) {
                        throw new IllegalStateException((String) null);
                    }
                }

                /* JADX WARN: Code duplicated, block: B:37:0x00eb  */
                /* JADX WARN: Code duplicated, block: B:38:0x0101  */
                /* JADX WARN: Code duplicated, block: B:40:0x0105  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r11v19, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference failed for: r11v20, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference failed for: r11v21, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference failed for: r11v26, types: [com.github.catvod.spider.merge.FM.y.q] */
                /* JADX WARN: Type inference failed for: r11v27, types: [com.github.catvod.spider.merge.FM.y.q] */
                /* JADX WARN: Type inference failed for: r11v28, types: [com.github.catvod.spider.merge.FM.y.c0] */
                /* JADX WARN: Type inference failed for: r11v29, types: [com.github.catvod.spider.merge.FM.y.c0] */
                /* JADX WARN: Type inference failed for: r13v10, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference failed for: r14v1, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference failed for: r1v11, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference failed for: r1v15, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference failed for: r1v9, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference failed for: r2v10, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference failed for: r4v14, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference failed for: r6v23, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.t0>] */
                /* JADX WARN: Type inference failed for: r7v14, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference failed for: r7v15, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.v>] */
                /* JADX WARN: Type inference failed for: r8v0, types: [java.util.ArrayList, java.util.List<java.util.UUID>] */
                /* JADX WARN: Type inference failed for: r9v18, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference failed for: r9v19, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.r0>] */
                /* JADX WARN: Type inference failed for: r9v22, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference failed for: r9v25, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference failed for: r9v27, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference incomplete: some casts might be missing */
                public final C0216a b(char[] cArr) {
                    C f2;
                    t0 c0238x;
                    AbstractC0228m abstractC0228m;
                    AbstractC0228m c0233s;
                    char[] cArr2 = (char[]) cArr.clone();
                    for (int i = 1; i < cArr2.length; i++) {
                        cArr2[i] = (char) (cArr2[i] - 2);
                    }
                    char c2 = cArr2[0];
                    if (c2 != 3) {
                        throw new UnsupportedOperationException(new InvalidClassException(C0216a.class.getName(), String.format(Locale.getDefault(), "Could not deserialize ATN with version %d (expected %d).", Integer.valueOf(c2), 3)));
                    }
                    UUID uuid = new UUID(e(cArr2, 5), e(cArr2, 1));
                    if (!e.contains(uuid)) {
                        throw new UnsupportedOperationException(new InvalidClassException(C0216a.class.getName(), String.format(Locale.getDefault(), "Could not deserialize ATN with UUID %s (expected %s or a legacy UUID).", uuid, f)));
                    }
                    boolean zD = d(b, uuid);
                    boolean zD2 = d(c, uuid);
                    C0216a c0216a = new C0216a(C0211g.b(2)[cArr2[9]], cArr2[10]);
                    ArrayList<n> arrayList = new ArrayList();
                    ArrayList<n> arrayList2 = new ArrayList();
                    char c3 = cArr2[11];
                    char c4 = '\f';
                    int i2 = 0;
                    int i3 = 12;
                    while (i2 < c3) {
                        int i4 = i3 + 1;
                        char c5 = cArr2[i3];
                        if (c5 == 0) {
                            c0216a.a(null);
                            i3 = i4;
                        } else {
                            int i5 = i4 + 1;
                            char c6 = cArr2[i4];
                            int i6 = c6;
                            if (c6 == 65535) {
                                i6 = -1;
                            }
                            switch (c5) {
                                case 0:
                                    abstractC0228m = null;
                                    if (c5 == c4) {
                                        arrayList.add(new n((O) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0228m instanceof AbstractC0235u) {
                                        arrayList2.add(new n((AbstractC0235u) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0216a.a(abstractC0228m);
                                    i3 = i5;
                                    break;
                                case 1:
                                    c0233s = new C0233s();
                                    c0233s.c = i6;
                                    abstractC0228m = c0233s;
                                    if (c5 == c4) {
                                        arrayList.add(new n((O) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0228m instanceof AbstractC0235u) {
                                        arrayList2.add(new n((AbstractC0235u) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0216a.a(abstractC0228m);
                                    i3 = i5;
                                    break;
                                case 2:
                                    c0233s = new d0();
                                    c0233s.c = i6;
                                    abstractC0228m = c0233s;
                                    if (c5 == c4) {
                                        arrayList.add(new n((O) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0228m instanceof AbstractC0235u) {
                                        arrayList2.add(new n((AbstractC0235u) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0216a.a(abstractC0228m);
                                    i3 = i5;
                                    break;
                                case 3:
                                    c0233s = new r();
                                    c0233s.c = i6;
                                    abstractC0228m = c0233s;
                                    if (c5 == c4) {
                                        arrayList.add(new n((O) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0228m instanceof AbstractC0235u) {
                                        arrayList2.add(new n((AbstractC0235u) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0216a.a(abstractC0228m);
                                    i3 = i5;
                                    break;
                                case 4:
                                    c0233s = new T();
                                    c0233s.c = i6;
                                    abstractC0228m = c0233s;
                                    if (c5 == c4) {
                                        arrayList.add(new n((O) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0228m instanceof AbstractC0235u) {
                                        arrayList2.add(new n((AbstractC0235u) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0216a.a(abstractC0228m);
                                    i3 = i5;
                                    break;
                                case 5:
                                    c0233s = new o0();
                                    c0233s.c = i6;
                                    abstractC0228m = c0233s;
                                    if (c5 == c4) {
                                        arrayList.add(new n((O) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0228m instanceof AbstractC0235u) {
                                        arrayList2.add(new n((AbstractC0235u) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0216a.a(abstractC0228m);
                                    i3 = i5;
                                    break;
                                case 6:
                                    c0233s = new r0();
                                    c0233s.c = i6;
                                    abstractC0228m = c0233s;
                                    if (c5 == c4) {
                                        arrayList.add(new n((O) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0228m instanceof AbstractC0235u) {
                                        arrayList2.add(new n((AbstractC0235u) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0216a.a(abstractC0228m);
                                    i3 = i5;
                                    break;
                                case 7:
                                    c0233s = new e0();
                                    c0233s.c = i6;
                                    abstractC0228m = c0233s;
                                    if (c5 == c4) {
                                        arrayList.add(new n((O) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0228m instanceof AbstractC0235u) {
                                        arrayList2.add(new n((AbstractC0235u) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0216a.a(abstractC0228m);
                                    i3 = i5;
                                    break;
                                case '\b':
                                    c0233s = new C0234t();
                                    c0233s.c = i6;
                                    abstractC0228m = c0233s;
                                    if (c5 == c4) {
                                        arrayList.add(new n((O) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0228m instanceof AbstractC0235u) {
                                        arrayList2.add(new n((AbstractC0235u) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0216a.a(abstractC0228m);
                                    i3 = i5;
                                    break;
                                case '\t':
                                    c0233s = new q0();
                                    c0233s.c = i6;
                                    abstractC0228m = c0233s;
                                    if (c5 == c4) {
                                        arrayList.add(new n((O) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0228m instanceof AbstractC0235u) {
                                        arrayList2.add(new n((AbstractC0235u) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0216a.a(abstractC0228m);
                                    i3 = i5;
                                    break;
                                case '\n':
                                    c0233s = new p0();
                                    c0233s.c = i6;
                                    abstractC0228m = c0233s;
                                    if (c5 == c4) {
                                        arrayList.add(new n((O) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0228m instanceof AbstractC0235u) {
                                        arrayList2.add(new n((AbstractC0235u) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0216a.a(abstractC0228m);
                                    i3 = i5;
                                    break;
                                case 11:
                                    c0233s = new U();
                                    c0233s.c = i6;
                                    abstractC0228m = c0233s;
                                    if (c5 == c4) {
                                        arrayList.add(new n((O) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0228m instanceof AbstractC0235u) {
                                        arrayList2.add(new n((AbstractC0235u) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0216a.a(abstractC0228m);
                                    i3 = i5;
                                    break;
                                case '\f':
                                    c0233s = new O();
                                    c0233s.c = i6;
                                    abstractC0228m = c0233s;
                                    if (c5 == c4) {
                                        arrayList.add(new n((O) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0228m instanceof AbstractC0235u) {
                                        arrayList2.add(new n((AbstractC0235u) abstractC0228m, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0216a.a(abstractC0228m);
                                    i3 = i5;
                                    break;
                                default:
                                    throw new IllegalArgumentException(String.format(Locale.getDefault(), "The specified state type %d is not valid.", Integer.valueOf(c5)));
                            }
                        }
                        i2++;
                        c4 = '\f';
                    }
                    for (n nVar : arrayList) {
                        ((O) nVar.a).g = (AbstractC0228m) c0216a.a.get(((Integer) nVar.b).intValue());
                    }
                    for (n nVar2 : arrayList2) {
                        ((AbstractC0235u) nVar2.a).i = (C0234t) c0216a.a.get(((Integer) nVar2.b).intValue());
                    }
                    int i7 = i3 + 1;
                    char c7 = cArr2[i3];
                    int i8 = 0;
                    while (i8 < c7) {
                        ((AbstractC0236v) c0216a.a.get(cArr2[i7])).h = true;
                        i8++;
                        i7++;
                    }
                    if (zD) {
                        int i9 = i7 + 1;
                        char c8 = cArr2[i7];
                        int i10 = 0;
                        while (i10 < c8) {
                            ((d0) c0216a.a.get(cArr2[i9])).h = true;
                            i10++;
                            i9++;
                        }
                        i7 = i9;
                    }
                    int i11 = i7 + 1;
                    char c9 = cArr2[i7];
                    if (c0216a.e == 1) {
                        c0216a.g = new int[c9];
                    }
                    c0216a.c = new d0[c9];
                    for (int i12 = 0; i12 < c9; i12++) {
                        int i13 = i11 + 1;
                        c0216a.c[i12] = (d0) c0216a.a.get(cArr2[i11]);
                        if (c0216a.e == 1) {
                            i11 = i13 + 1;
                            char c10 = cArr2[i13];
                            int i14 = c10;
                            if (c10 == 65535) {
                                i14 = -1;
                            }
                            c0216a.g[i12] = i14;
                            if (!d(c, uuid)) {
                                i13 = i11 + 1;
                                char c11 = cArr2[i11];
                                i11 = i13;
                            }
                        } else {
                            i11 = i13;
                        }
                    }
                    c0216a.d = new e0[c9];
                    for (AbstractC0228m abstractC0228m2 : c0216a.a) {
                        if (abstractC0228m2 instanceof e0) {
                            e0 e0Var = (e0) abstractC0228m2;
                            e0[] e0VarArr = c0216a.d;
                            int i15 = abstractC0228m2.c;
                            e0VarArr[i15] = e0Var;
                            c0216a.c[i15].g = e0Var;
                        }
                    }
                    int i16 = i11 + 1;
                    char c12 = cArr2[i11];
                    int i17 = 0;
                    while (i17 < c12) {
                        c0216a.i.add((r0) c0216a.a.get(cArr2[i16]));
                        i17++;
                        i16++;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int iC = c(cArr2, i16, arrayList3, new C0223h());
                    if (d(d, uuid)) {
                        iC = c(cArr2, iC, arrayList3, new C0224i());
                    }
                    int i18 = iC + 1;
                    char c13 = cArr2[iC];
                    for (int i19 = 0; i19 < c13; i19++) {
                        char c14 = cArr2[i18];
                        char c15 = cArr2[i18 + 1];
                        char c16 = cArr2[i18 + 2];
                        char c17 = cArr2[i18 + 3];
                        char c18 = cArr2[i18 + 4];
                        char c19 = cArr2[i18 + 5];
                        AbstractC0228m abstractC0228m3 = (AbstractC0228m) c0216a.a.get(c15);
                        switch (c16) {
                            case 1:
                                c0238x = new C0238x(abstractC0228m3);
                                break;
                            case 2:
                                c0238x = c19 != 0 ? new c0(abstractC0228m3, -1, c18) : new c0(abstractC0228m3, c17, c18);
                                break;
                            case 3:
                                c0238x = new f0((d0) c0216a.a.get(c17), c19, abstractC0228m3);
                                break;
                            case 4:
                                c0238x = new W(abstractC0228m3, c17, c18, c19 != 0);
                                break;
                            case 5:
                                c0238x = c19 != 0 ? new C0232q(abstractC0228m3, -1) : new C0232q(abstractC0228m3, c17);
                                break;
                            case 6:
                                c0238x = new C0230o(abstractC0228m3, c17, c18);
                                break;
                            case 7:
                                c0238x = new m0(abstractC0228m3, (k) arrayList3.get(c17));
                                break;
                            case '\b':
                                c0238x = new P(abstractC0228m3, (k) arrayList3.get(c17));
                                break;
                            case '\t':
                                c0238x = new u0(abstractC0228m3);
                                break;
                            case '\n':
                                c0238x = new V(abstractC0228m3, c17);
                                break;
                            default:
                                throw new IllegalArgumentException("The specified transition type is not valid.");
                        }
                        ((AbstractC0228m) c0216a.a.get(c14)).a(c0238x);
                        i18 += 6;
                    }
                    for (AbstractC0228m abstractC0228m4 : c0216a.a) {
                        for (int i20 = 0; i20 < abstractC0228m4.b(); i20++) {
                            t0 t0VarD = abstractC0228m4.d(i20);
                            if (t0VarD instanceof f0) {
                                f0 f0Var = (f0) t0VarD;
                                d0[] d0VarArr = c0216a.c;
                                int i21 = f0Var.a.c;
                                if (!d0VarArr[i21].h || f0Var.b != 0) {
                                    i21 = -1;
                                }
                                c0216a.d[f0Var.a.c].a(new C0238x(f0Var.c, i21));
                            }
                        }
                    }
                    for (AbstractC0228m abstractC0228m5 : c0216a.a) {
                        if (abstractC0228m5 instanceof AbstractC0235u) {
                            AbstractC0235u abstractC0235u = (AbstractC0235u) abstractC0228m5;
                            C0234t c0234t = abstractC0235u.i;
                            if (c0234t == null) {
                                throw new IllegalStateException();
                            }
                            if (c0234t.g != null) {
                                throw new IllegalStateException();
                            }
                            c0234t.g = abstractC0235u;
                        }
                        if (abstractC0228m5 instanceof U) {
                            U u = (U) abstractC0228m5;
                            for (int i22 = 0; i22 < u.b(); i22++) {
                                AbstractC0228m abstractC0228m6 = u.d(i22).a;
                                if (abstractC0228m6 instanceof T) {
                                    ((T) abstractC0228m6).j = u;
                                }
                            }
                        } else if (abstractC0228m5 instanceof q0) {
                            q0 q0Var = (q0) abstractC0228m5;
                            for (int i23 = 0; i23 < q0Var.b(); i23++) {
                                AbstractC0228m abstractC0228m7 = q0Var.d(i23).a;
                                if (abstractC0228m7 instanceof p0) {
                                    ((p0) abstractC0228m7).i = q0Var;
                                }
                            }
                        }
                    }
                    int i24 = i18 + 1;
                    char c20 = cArr2[i18];
                    int i25 = 1;
                    while (i25 <= c20) {
                        int i26 = i24 + 1;
                        AbstractC0236v abstractC0236v = (AbstractC0236v) c0216a.a.get(cArr2[i24]);
                        c0216a.b.add(abstractC0236v);
                        abstractC0236v.g = i25 - 1;
                        i25++;
                        i24 = i26;
                    }
                    if (c0216a.e == 1) {
                        if (zD2) {
                            int i27 = i24 + 1;
                            c0216a.h = new C[cArr2[i24]];
                            int i28 = 0;
                            while (i28 < c0216a.h.length) {
                                int i29 = i27 + 1;
                                E e2 = E.values()[cArr2[i27]];
                                int i30 = i29 + 1;
                                char c21 = cArr2[i29];
                                int i31 = c21;
                                if (c21 == 65535) {
                                    i31 = -1;
                                }
                                int i32 = i30 + 1;
                                char c22 = cArr2[i30];
                                int i33 = c22;
                                if (c22 == 65535) {
                                    i33 = -1;
                                }
                                switch (e2) {
                                    case CHANNEL:
                                        f2 = new F(i31);
                                        break;
                                    case CUSTOM:
                                        f2 = new G(i31, i33);
                                        break;
                                    case MODE:
                                        f2 = new I(i31);
                                        break;
                                    case MORE:
                                        f2 = J.a;
                                        break;
                                    case POP_MODE:
                                        f2 = K.a;
                                        break;
                                    case PUSH_MODE:
                                        f2 = new L(i31);
                                        break;
                                    case SKIP:
                                        f2 = M.a;
                                        break;
                                    case TYPE:
                                        f2 = new N(i31);
                                        break;
                                    default:
                                        throw new IllegalArgumentException(String.format(Locale.getDefault(), "The specified lexer action type %d is not valid.", e2));
                                }
                                c0216a.h[i28] = f2;
                                i28++;
                                i27 = i32;
                            }
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            for (AbstractC0228m abstractC0228m8 : c0216a.a) {
                                for (int i34 = 0; i34 < abstractC0228m8.b(); i34++) {
                                    t0 t0VarD2 = abstractC0228m8.d(i34);
                                    if (t0VarD2 instanceof C0230o) {
                                        C0230o c0230o = (C0230o) t0VarD2;
                                        int i35 = c0230o.b;
                                        G g = new G(i35, c0230o.c);
                                        abstractC0228m8.e.set(i34, new C0230o(t0VarD2.a, i35, arrayList4.size()));
                                        arrayList4.add(g);
                                    }
                                }
                            }
                            c0216a.h = (C[]) arrayList4.toArray(new C[arrayList4.size()]);
                        }
                    }
                    for (AbstractC0228m abstractC0228m9 : c0216a.a) {
                        if ((abstractC0228m9 instanceof p0) && c0216a.c[abstractC0228m9.c].h) {
                            AbstractC0228m abstractC0228m10 = abstractC0228m9.d(abstractC0228m9.b() - 1).a;
                            if ((abstractC0228m10 instanceof O) && abstractC0228m10.d && (abstractC0228m10.d(0).a instanceof e0)) {
                                ((p0) abstractC0228m9).j = true;
                            }
                        }
                    }
                    this.a.getClass();
                    f(c0216a);
                    this.a.getClass();
                    return c0216a;
                }

                /* JADX WARN: Code duplicated, block: B:87:0x010b  */
                /* JADX WARN: Type inference failed for: r7v1, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                protected final void f(C0216a c0216a) {
                    boolean z;
                    for (AbstractC0228m abstractC0228m : c0216a.a) {
                        if (abstractC0228m != null) {
                            boolean z2 = false;
                            a(abstractC0228m.d || abstractC0228m.b() <= 1);
                            if (abstractC0228m instanceof T) {
                                a(((T) abstractC0228m).j != null);
                            }
                            if (abstractC0228m instanceof p0) {
                                p0 p0Var = (p0) abstractC0228m;
                                a(p0Var.i != null);
                                a(p0Var.b() == 2);
                                if (p0Var.d(0).a instanceof o0) {
                                    a(p0Var.d(1).a instanceof O);
                                    z = !p0Var.h;
                                } else {
                                    if (!(p0Var.d(0).a instanceof O)) {
                                        throw new IllegalStateException();
                                    }
                                    a(p0Var.d(1).a instanceof o0);
                                    z = p0Var.h;
                                }
                                a(z);
                            }
                            if (abstractC0228m instanceof q0) {
                                a(abstractC0228m.b() == 1);
                                a(abstractC0228m.d(0).a instanceof p0);
                            }
                            if (abstractC0228m instanceof O) {
                                a(((O) abstractC0228m).g != null);
                            }
                            if (abstractC0228m instanceof d0) {
                                a(((d0) abstractC0228m).g != null);
                            }
                            if (abstractC0228m instanceof AbstractC0235u) {
                                a(((AbstractC0235u) abstractC0228m).i != null);
                            }
                            if (abstractC0228m instanceof C0234t) {
                                a(((C0234t) abstractC0228m).g != null);
                            }
                            if (abstractC0228m instanceof AbstractC0236v) {
                                AbstractC0236v abstractC0236v = (AbstractC0236v) abstractC0228m;
                                if (abstractC0236v.b() <= 1 || abstractC0236v.g >= 0) {
                                    z2 = true;
                                }
                            } else if (abstractC0228m.b() <= 1 || (abstractC0228m instanceof e0)) {
                                z2 = true;
                            }
                            a(z2);
                        }
                    }
                }
            }
