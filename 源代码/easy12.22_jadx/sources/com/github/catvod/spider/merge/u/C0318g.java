            package com.github.catvod.spider.merge.u;

            import java.io.InvalidClassException;
            import java.util.ArrayList;
            import java.util.List;
            import java.util.Locale;
            import java.util.UUID;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.u.g, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0318g {
                private static final UUID b;
                private static final UUID c;
                private static final UUID d;
                private static final List<UUID> e;
                public static final UUID f;
                private final C0315d a = C0315d.a();

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.u.g$a */
                interface a {
                    int a(char[] cArr, int i);

                    int size();
                }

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

                private int c(char[] cArr, int i, List<com.github.catvod.spider.merge.w.i> list, a aVar) {
                    int size = i + 1;
                    char c2 = cArr[i];
                    for (int i2 = 0; i2 < c2; i2++) {
                        char c3 = cArr[size];
                        int i3 = size + 1;
                        com.github.catvod.spider.merge.w.i iVar = new com.github.catvod.spider.merge.w.i(new int[0]);
                        list.add(iVar);
                        int i4 = i3 + 1;
                        if (cArr[i3] != 0) {
                            iVar.a(-1);
                        }
                        size = i4;
                        for (int i5 = 0; i5 < c3; i5++) {
                            int iA = aVar.a(cArr, size);
                            int size2 = size + aVar.size();
                            int iA2 = aVar.a(cArr, size2);
                            size = size2 + aVar.size();
                            iVar.b(iA, iA2);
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
                /* JADX WARN: Type inference failed for: r11v19, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                /* JADX WARN: Type inference failed for: r11v20, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                /* JADX WARN: Type inference failed for: r11v21, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                /* JADX WARN: Type inference failed for: r11v26, types: [com.github.catvod.spider.merge.u.m] */
                /* JADX WARN: Type inference failed for: r11v27, types: [com.github.catvod.spider.merge.u.m] */
                /* JADX WARN: Type inference failed for: r11v28, types: [com.github.catvod.spider.merge.u.X] */
                /* JADX WARN: Type inference failed for: r11v29, types: [com.github.catvod.spider.merge.u.X] */
                /* JADX WARN: Type inference failed for: r13v10, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                /* JADX WARN: Type inference failed for: r14v1, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                /* JADX WARN: Type inference failed for: r1v11, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                /* JADX WARN: Type inference failed for: r1v15, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                /* JADX WARN: Type inference failed for: r1v9, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                /* JADX WARN: Type inference failed for: r2v10, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                /* JADX WARN: Type inference failed for: r4v14, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                /* JADX WARN: Type inference failed for: r6v23, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i0>] */
                /* JADX WARN: Type inference failed for: r7v14, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                /* JADX WARN: Type inference failed for: r7v15, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.r>] */
                /* JADX WARN: Type inference failed for: r8v0, types: [java.util.ArrayList, java.util.List<java.util.UUID>] */
                /* JADX WARN: Type inference failed for: r9v18, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                /* JADX WARN: Type inference failed for: r9v19, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.h0>] */
                /* JADX WARN: Type inference failed for: r9v22, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                /* JADX WARN: Type inference failed for: r9v25, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                /* JADX WARN: Type inference failed for: r9v27, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                /* JADX WARN: Type inference incomplete: some casts might be missing */
                public final C0312a b(char[] cArr) {
                    InterfaceC0334x a2;
                    i0 c0330t;
                    AbstractC0320i abstractC0320i;
                    AbstractC0320i c0326o;
                    char[] cArr2 = (char[]) cArr.clone();
                    for (int i = 1; i < cArr2.length; i++) {
                        cArr2[i] = (char) (cArr2[i] - 2);
                    }
                    char c2 = cArr2[0];
                    if (c2 != 3) {
                        throw new UnsupportedOperationException(new InvalidClassException(C0312a.class.getName(), String.format(Locale.getDefault(), "Could not deserialize ATN with version %d (expected %d).", Integer.valueOf(c2), 3)));
                    }
                    UUID uuid = new UUID(e(cArr2, 5), e(cArr2, 1));
                    if (!e.contains(uuid)) {
                        throw new UnsupportedOperationException(new InvalidClassException(C0312a.class.getName(), String.format(Locale.getDefault(), "Could not deserialize ATN with UUID %s (expected %s or a legacy UUID).", uuid, f)));
                    }
                    boolean zD = d(b, uuid);
                    boolean zD2 = d(c, uuid);
                    C0312a c0312a = new C0312a(com.github.catvod.spider.merge.t.g.b(2)[cArr2[9]], cArr2[10]);
                    ArrayList<com.github.catvod.spider.merge.w.k> arrayList = new ArrayList();
                    ArrayList<com.github.catvod.spider.merge.w.k> arrayList2 = new ArrayList();
                    char c3 = cArr2[11];
                    char c4 = '\f';
                    int i2 = 0;
                    int i3 = 12;
                    while (i2 < c3) {
                        int i4 = i3 + 1;
                        char c5 = cArr2[i3];
                        if (c5 == 0) {
                            c0312a.a(null);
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
                                    abstractC0320i = null;
                                    if (c5 == c4) {
                                        arrayList.add(new com.github.catvod.spider.merge.w.k((J) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0320i instanceof AbstractC0328q) {
                                        arrayList2.add(new com.github.catvod.spider.merge.w.k((AbstractC0328q) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0312a.a(abstractC0320i);
                                    i3 = i5;
                                    break;
                                case 1:
                                    c0326o = new C0326o();
                                    c0326o.c = i6;
                                    abstractC0320i = c0326o;
                                    if (c5 == c4) {
                                        arrayList.add(new com.github.catvod.spider.merge.w.k((J) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0320i instanceof AbstractC0328q) {
                                        arrayList2.add(new com.github.catvod.spider.merge.w.k((AbstractC0328q) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0312a.a(abstractC0320i);
                                    i3 = i5;
                                    break;
                                case 2:
                                    c0326o = new Y();
                                    c0326o.c = i6;
                                    abstractC0320i = c0326o;
                                    if (c5 == c4) {
                                        arrayList.add(new com.github.catvod.spider.merge.w.k((J) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0320i instanceof AbstractC0328q) {
                                        arrayList2.add(new com.github.catvod.spider.merge.w.k((AbstractC0328q) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0312a.a(abstractC0320i);
                                    i3 = i5;
                                    break;
                                case 3:
                                    c0326o = new C0325n();
                                    c0326o.c = i6;
                                    abstractC0320i = c0326o;
                                    if (c5 == c4) {
                                        arrayList.add(new com.github.catvod.spider.merge.w.k((J) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0320i instanceof AbstractC0328q) {
                                        arrayList2.add(new com.github.catvod.spider.merge.w.k((AbstractC0328q) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0312a.a(abstractC0320i);
                                    i3 = i5;
                                    break;
                                case 4:
                                    c0326o = new N();
                                    c0326o.c = i6;
                                    abstractC0320i = c0326o;
                                    if (c5 == c4) {
                                        arrayList.add(new com.github.catvod.spider.merge.w.k((J) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0320i instanceof AbstractC0328q) {
                                        arrayList2.add(new com.github.catvod.spider.merge.w.k((AbstractC0328q) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0312a.a(abstractC0320i);
                                    i3 = i5;
                                    break;
                                case 5:
                                    c0326o = new e0();
                                    c0326o.c = i6;
                                    abstractC0320i = c0326o;
                                    if (c5 == c4) {
                                        arrayList.add(new com.github.catvod.spider.merge.w.k((J) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0320i instanceof AbstractC0328q) {
                                        arrayList2.add(new com.github.catvod.spider.merge.w.k((AbstractC0328q) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0312a.a(abstractC0320i);
                                    i3 = i5;
                                    break;
                                case 6:
                                    c0326o = new h0();
                                    c0326o.c = i6;
                                    abstractC0320i = c0326o;
                                    if (c5 == c4) {
                                        arrayList.add(new com.github.catvod.spider.merge.w.k((J) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0320i instanceof AbstractC0328q) {
                                        arrayList2.add(new com.github.catvod.spider.merge.w.k((AbstractC0328q) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0312a.a(abstractC0320i);
                                    i3 = i5;
                                    break;
                                case 7:
                                    c0326o = new Z();
                                    c0326o.c = i6;
                                    abstractC0320i = c0326o;
                                    if (c5 == c4) {
                                        arrayList.add(new com.github.catvod.spider.merge.w.k((J) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0320i instanceof AbstractC0328q) {
                                        arrayList2.add(new com.github.catvod.spider.merge.w.k((AbstractC0328q) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0312a.a(abstractC0320i);
                                    i3 = i5;
                                    break;
                                case '\b':
                                    c0326o = new C0327p();
                                    c0326o.c = i6;
                                    abstractC0320i = c0326o;
                                    if (c5 == c4) {
                                        arrayList.add(new com.github.catvod.spider.merge.w.k((J) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0320i instanceof AbstractC0328q) {
                                        arrayList2.add(new com.github.catvod.spider.merge.w.k((AbstractC0328q) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0312a.a(abstractC0320i);
                                    i3 = i5;
                                    break;
                                case '\t':
                                    c0326o = new g0();
                                    c0326o.c = i6;
                                    abstractC0320i = c0326o;
                                    if (c5 == c4) {
                                        arrayList.add(new com.github.catvod.spider.merge.w.k((J) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0320i instanceof AbstractC0328q) {
                                        arrayList2.add(new com.github.catvod.spider.merge.w.k((AbstractC0328q) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0312a.a(abstractC0320i);
                                    i3 = i5;
                                    break;
                                case '\n':
                                    c0326o = new f0();
                                    c0326o.c = i6;
                                    abstractC0320i = c0326o;
                                    if (c5 == c4) {
                                        arrayList.add(new com.github.catvod.spider.merge.w.k((J) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0320i instanceof AbstractC0328q) {
                                        arrayList2.add(new com.github.catvod.spider.merge.w.k((AbstractC0328q) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0312a.a(abstractC0320i);
                                    i3 = i5;
                                    break;
                                case 11:
                                    c0326o = new O();
                                    c0326o.c = i6;
                                    abstractC0320i = c0326o;
                                    if (c5 == c4) {
                                        arrayList.add(new com.github.catvod.spider.merge.w.k((J) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0320i instanceof AbstractC0328q) {
                                        arrayList2.add(new com.github.catvod.spider.merge.w.k((AbstractC0328q) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0312a.a(abstractC0320i);
                                    i3 = i5;
                                    break;
                                case '\f':
                                    c0326o = new J();
                                    c0326o.c = i6;
                                    abstractC0320i = c0326o;
                                    if (c5 == c4) {
                                        arrayList.add(new com.github.catvod.spider.merge.w.k((J) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    } else if (abstractC0320i instanceof AbstractC0328q) {
                                        arrayList2.add(new com.github.catvod.spider.merge.w.k((AbstractC0328q) abstractC0320i, Integer.valueOf(cArr2[i5])));
                                        i5++;
                                    }
                                    c0312a.a(abstractC0320i);
                                    i3 = i5;
                                    break;
                                default:
                                    throw new IllegalArgumentException(String.format(Locale.getDefault(), "The specified state type %d is not valid.", Integer.valueOf(c5)));
                            }
                        }
                        i2++;
                        c4 = '\f';
                    }
                    for (com.github.catvod.spider.merge.w.k kVar : arrayList) {
                        ((J) kVar.a).g = (AbstractC0320i) c0312a.a.get(((Integer) kVar.b).intValue());
                    }
                    for (com.github.catvod.spider.merge.w.k kVar2 : arrayList2) {
                        ((AbstractC0328q) kVar2.a).i = (C0327p) c0312a.a.get(((Integer) kVar2.b).intValue());
                    }
                    int i7 = i3 + 1;
                    char c7 = cArr2[i3];
                    int i8 = 0;
                    while (i8 < c7) {
                        ((r) c0312a.a.get(cArr2[i7])).h = true;
                        i8++;
                        i7++;
                    }
                    if (zD) {
                        int i9 = i7 + 1;
                        char c8 = cArr2[i7];
                        int i10 = 0;
                        while (i10 < c8) {
                            ((Y) c0312a.a.get(cArr2[i9])).h = true;
                            i10++;
                            i9++;
                        }
                        i7 = i9;
                    }
                    int i11 = i7 + 1;
                    char c9 = cArr2[i7];
                    if (c0312a.e == 1) {
                        c0312a.g = new int[c9];
                    }
                    c0312a.c = new Y[c9];
                    for (int i12 = 0; i12 < c9; i12++) {
                        int i13 = i11 + 1;
                        c0312a.c[i12] = (Y) c0312a.a.get(cArr2[i11]);
                        if (c0312a.e == 1) {
                            i11 = i13 + 1;
                            char c10 = cArr2[i13];
                            int i14 = c10;
                            if (c10 == 65535) {
                                i14 = -1;
                            }
                            c0312a.g[i12] = i14;
                            if (!d(c, uuid)) {
                                i13 = i11 + 1;
                                char c11 = cArr2[i11];
                                i11 = i13;
                            }
                        } else {
                            i11 = i13;
                        }
                    }
                    c0312a.d = new Z[c9];
                    for (AbstractC0320i abstractC0320i2 : c0312a.a) {
                        if (abstractC0320i2 instanceof Z) {
                            Z z = (Z) abstractC0320i2;
                            Z[] zArr = c0312a.d;
                            int i15 = abstractC0320i2.c;
                            zArr[i15] = z;
                            c0312a.c[i15].g = z;
                        }
                    }
                    int i16 = i11 + 1;
                    char c12 = cArr2[i11];
                    int i17 = 0;
                    while (i17 < c12) {
                        c0312a.i.add((h0) c0312a.a.get(cArr2[i16]));
                        i17++;
                        i16++;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int iC = c(cArr2, i16, arrayList3, new C0316e());
                    if (d(d, uuid)) {
                        iC = c(cArr2, iC, arrayList3, new C0317f());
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
                        AbstractC0320i abstractC0320i3 = (AbstractC0320i) c0312a.a.get(c15);
                        switch (c16) {
                            case 1:
                                c0330t = new C0330t(abstractC0320i3);
                                break;
                            case 2:
                                c0330t = c19 != 0 ? new X(abstractC0320i3, -1, c18) : new X(abstractC0320i3, c17, c18);
                                break;
                            case 3:
                                c0330t = new a0((Y) c0312a.a.get(c17), c19, abstractC0320i3);
                                break;
                            case 4:
                                c0330t = new Q(abstractC0320i3, c17, c18, c19 != 0);
                                break;
                            case 5:
                                c0330t = c19 != 0 ? new C0324m(abstractC0320i3, -1) : new C0324m(abstractC0320i3, c17);
                                break;
                            case 6:
                                c0330t = new C0322k(abstractC0320i3, c17, c18);
                                break;
                            case 7:
                                c0330t = new c0(abstractC0320i3, (com.github.catvod.spider.merge.w.i) arrayList3.get(c17));
                                break;
                            case '\b':
                                c0330t = new K(abstractC0320i3, (com.github.catvod.spider.merge.w.i) arrayList3.get(c17));
                                break;
                            case '\t':
                                c0330t = new j0(abstractC0320i3);
                                break;
                            case '\n':
                                c0330t = new P(abstractC0320i3, c17);
                                break;
                            default:
                                throw new IllegalArgumentException("The specified transition type is not valid.");
                        }
                        ((AbstractC0320i) c0312a.a.get(c14)).a(c0330t);
                        i18 += 6;
                    }
                    for (AbstractC0320i abstractC0320i4 : c0312a.a) {
                        for (int i20 = 0; i20 < abstractC0320i4.b(); i20++) {
                            i0 i0VarD = abstractC0320i4.d(i20);
                            if (i0VarD instanceof a0) {
                                a0 a0Var = (a0) i0VarD;
                                Y[] yArr = c0312a.c;
                                int i21 = a0Var.a.c;
                                if (!yArr[i21].h || a0Var.b != 0) {
                                    i21 = -1;
                                }
                                c0312a.d[a0Var.a.c].a(new C0330t(a0Var.c, i21));
                            }
                        }
                    }
                    for (AbstractC0320i abstractC0320i5 : c0312a.a) {
                        if (abstractC0320i5 instanceof AbstractC0328q) {
                            AbstractC0328q abstractC0328q = (AbstractC0328q) abstractC0320i5;
                            C0327p c0327p = abstractC0328q.i;
                            if (c0327p == null) {
                                throw new IllegalStateException();
                            }
                            if (c0327p.g != null) {
                                throw new IllegalStateException();
                            }
                            c0327p.g = abstractC0328q;
                        }
                        if (abstractC0320i5 instanceof O) {
                            O o = (O) abstractC0320i5;
                            for (int i22 = 0; i22 < o.b(); i22++) {
                                AbstractC0320i abstractC0320i6 = o.d(i22).a;
                                if (abstractC0320i6 instanceof N) {
                                    ((N) abstractC0320i6).j = o;
                                }
                            }
                        } else if (abstractC0320i5 instanceof g0) {
                            g0 g0Var = (g0) abstractC0320i5;
                            for (int i23 = 0; i23 < g0Var.b(); i23++) {
                                AbstractC0320i abstractC0320i7 = g0Var.d(i23).a;
                                if (abstractC0320i7 instanceof f0) {
                                    ((f0) abstractC0320i7).i = g0Var;
                                }
                            }
                        }
                    }
                    int i24 = i18 + 1;
                    char c20 = cArr2[i18];
                    int i25 = 1;
                    while (i25 <= c20) {
                        int i26 = i24 + 1;
                        r rVar = (r) c0312a.a.get(cArr2[i24]);
                        c0312a.b.add(rVar);
                        rVar.g = i25 - 1;
                        i25++;
                        i24 = i26;
                    }
                    if (c0312a.e == 1) {
                        if (zD2) {
                            int i27 = i24 + 1;
                            c0312a.h = new InterfaceC0334x[cArr2[i24]];
                            int i28 = 0;
                            while (i28 < c0312a.h.length) {
                                int i29 = i27 + 1;
                                EnumC0336z enumC0336z = EnumC0336z.values()[cArr2[i27]];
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
                                switch (enumC0336z.ordinal()) {
                                    case 0:
                                        a2 = new A(i31);
                                        break;
                                    case 1:
                                        a2 = new B(i31, i33);
                                        break;
                                    case 2:
                                        a2 = new D(i31);
                                        break;
                                    case 3:
                                        a2 = E.a;
                                        break;
                                    case 4:
                                        a2 = F.a;
                                        break;
                                    case 5:
                                        a2 = new G(i31);
                                        break;
                                    case 6:
                                        a2 = H.a;
                                        break;
                                    case 7:
                                        a2 = new I(i31);
                                        break;
                                    default:
                                        throw new IllegalArgumentException(String.format(Locale.getDefault(), "The specified lexer action type %d is not valid.", enumC0336z));
                                }
                                c0312a.h[i28] = a2;
                                i28++;
                                i27 = i32;
                            }
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            for (AbstractC0320i abstractC0320i8 : c0312a.a) {
                                for (int i34 = 0; i34 < abstractC0320i8.b(); i34++) {
                                    i0 i0VarD2 = abstractC0320i8.d(i34);
                                    if (i0VarD2 instanceof C0322k) {
                                        C0322k c0322k = (C0322k) i0VarD2;
                                        int i35 = c0322k.b;
                                        B b2 = new B(i35, c0322k.c);
                                        abstractC0320i8.e.set(i34, new C0322k(i0VarD2.a, i35, arrayList4.size()));
                                        arrayList4.add(b2);
                                    }
                                }
                            }
                            c0312a.h = (InterfaceC0334x[]) arrayList4.toArray(new InterfaceC0334x[arrayList4.size()]);
                        }
                    }
                    for (AbstractC0320i abstractC0320i9 : c0312a.a) {
                        if ((abstractC0320i9 instanceof f0) && c0312a.c[abstractC0320i9.c].h) {
                            AbstractC0320i abstractC0320i10 = abstractC0320i9.d(abstractC0320i9.b() - 1).a;
                            if ((abstractC0320i10 instanceof J) && abstractC0320i10.d && (abstractC0320i10.d(0).a instanceof Z)) {
                                ((f0) abstractC0320i9).j = true;
                            }
                        }
                    }
                    this.a.getClass();
                    f(c0312a);
                    this.a.getClass();
                    return c0312a;
                }

                /* JADX WARN: Code duplicated, block: B:87:0x010b  */
                /* JADX WARN: Type inference failed for: r7v1, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.u.i>] */
                protected final void f(C0312a c0312a) {
                    boolean z;
                    for (AbstractC0320i abstractC0320i : c0312a.a) {
                        if (abstractC0320i != null) {
                            boolean z2 = false;
                            a(abstractC0320i.d || abstractC0320i.b() <= 1);
                            if (abstractC0320i instanceof N) {
                                a(((N) abstractC0320i).j != null);
                            }
                            if (abstractC0320i instanceof f0) {
                                f0 f0Var = (f0) abstractC0320i;
                                a(f0Var.i != null);
                                a(f0Var.b() == 2);
                                if (f0Var.d(0).a instanceof e0) {
                                    a(f0Var.d(1).a instanceof J);
                                    z = !f0Var.h;
                                } else {
                                    if (!(f0Var.d(0).a instanceof J)) {
                                        throw new IllegalStateException();
                                    }
                                    a(f0Var.d(1).a instanceof e0);
                                    z = f0Var.h;
                                }
                                a(z);
                            }
                            if (abstractC0320i instanceof g0) {
                                a(abstractC0320i.b() == 1);
                                a(abstractC0320i.d(0).a instanceof f0);
                            }
                            if (abstractC0320i instanceof J) {
                                a(((J) abstractC0320i).g != null);
                            }
                            if (abstractC0320i instanceof Y) {
                                a(((Y) abstractC0320i).g != null);
                            }
                            if (abstractC0320i instanceof AbstractC0328q) {
                                a(((AbstractC0328q) abstractC0320i).i != null);
                            }
                            if (abstractC0320i instanceof C0327p) {
                                a(((C0327p) abstractC0320i).g != null);
                            }
                            if (abstractC0320i instanceof r) {
                                r rVar = (r) abstractC0320i;
                                if (rVar.b() <= 1 || rVar.g >= 0) {
                                    z2 = true;
                                }
                            } else if (abstractC0320i.b() <= 1 || (abstractC0320i instanceof Z)) {
                                z2 = true;
                            }
                            a(z2);
                        }
                    }
                }
            }
