            package com.github.catvod.spider.merge.js.p;

            import java.util.Arrays;
            
            /* JADX WARN: $VALUES field not found */
            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX INFO: loaded from: classes.dex */
            public abstract class a0 {
                public static final n a = new n();
                public static final s b = new s();
                public static final t c = new t();
                public static final u d = new u();
                public static final v e = new v();
                public static final w f = new w();
                public static final x g = new x();
                public static final y h = new y();
                public static final z i = new z();
                public static final d j = new d();
                public static final e k = new e();
                public static final f l = new f();
                public static final g m = new g();
                public static final h n = new h();
                public static final i o = new i();
                public static final j p = new j();
                public static final k q = new k();
                public static final l r = new l();
                public static final m s = new m();
                public static final o t = new o();
                public static final p u = new p();
                public static final q v = new q();
                public static final r w = new r();

                static {
                    String.valueOf((char) 0);
                }

                public static void a(n0 n0Var, c cVar, l3 l3Var) {
                    if (l3Var != null) {
                        cVar.c.m(l3Var);
                    }
                    cVar.n = cVar.m;
                    cVar.m = g;
                    cVar.x(n0Var);
                }

                public static boolean b(r0 r0Var) {
                    if (r0Var.a == 5) {
                        return com.github.catvod.spider.merge.js.n.j.f(((i0) r0Var).d.g());
                    }
                    return false;
                }

                public static void c(n0 n0Var, com.github.catvod.spider.merge.js.o.p pVar) {
                    int iN;
                    com.github.catvod.spider.merge.js.o.c0 c0VarL;
                    com.github.catvod.spider.merge.js.o.a0 a0Var;
                    if (n0Var.g != null) {
                        n0Var.j(n0Var.k.g);
                        com.github.catvod.spider.merge.js.o.c cVar = n0Var.g;
                        cVar.getClass();
                        com.github.catvod.spider.merge.js.o.b bVar = new com.github.catvod.spider.merge.js.o.b(cVar);
                        while (bVar.hasNext()) {
                            com.github.catvod.spider.merge.js.o.a aVar = (com.github.catvod.spider.merge.js.o.a) bVar.next();
                            com.github.catvod.spider.merge.js.o.c cVarC = pVar.c();
                            String str = aVar.a;
                            if (cVarC.g(str) == -1) {
                                com.github.catvod.spider.merge.js.o.c cVar2 = aVar.c;
                                if (cVar2 == null || (iN = cVar2.n(str)) == -1 || (c0VarL = cVar2.l()) == null || iN < 0) {
                                    a0Var = com.github.catvod.spider.merge.js.o.a0.f;
                                } else {
                                    int[] iArr = c0VarL.f;
                                    int i2 = iN * 4;
                                    int i3 = i2 + 2;
                                    int i4 = i2 + 3;
                                    if (i4 >= iArr.length) {
                                        a0Var = com.github.catvod.spider.merge.js.o.a0.f;
                                    } else {
                                        int i5 = iArr[i2];
                                        a0Var = i5 == -1 ? com.github.catvod.spider.merge.js.o.a0.f : new com.github.catvod.spider.merge.js.o.a0(c0VarL.a, i5, iArr[i2 + 1], iArr[i3], iArr[i4]);
                                    }
                                }
                                cVarC.j(str, com.github.catvod.spider.merge.js.o.c.b(aVar.b));
                                aVar.c = cVarC;
                                com.github.catvod.spider.merge.js.m.g.e(a0Var);
                                int iN2 = cVarC.n(str);
                                if (iN2 != -1 && a0Var.b != -1) {
                                    com.github.catvod.spider.merge.js.o.c0 c0VarL2 = cVarC.l();
                                    if (c0VarL2 == null) {
                                        c0VarL2 = new com.github.catvod.spider.merge.js.o.c0();
                                        cVarC.a("/jsoup.spans", c0VarL2);
                                    }
                                    com.github.catvod.spider.merge.js.n.a aVar2 = a0Var.a;
                                    int i6 = a0Var.b;
                                    int i7 = a0Var.c;
                                    int i8 = a0Var.d;
                                    int i9 = a0Var.e;
                                    if (i6 < 0 || i7 < 0 || i8 < 0 || i9 < 0) {
                                        throw new IllegalArgumentException("Attribute range positions must be non-negative");
                                    }
                                    com.github.catvod.spider.merge.js.n.a aVar3 = c0VarL2.a;
                                    if (aVar3 == com.github.catvod.spider.merge.js.o.d0.d) {
                                        c0VarL2.a = aVar2;
                                    } else if (aVar3 != aVar2) {
                                        throw new IllegalArgumentException("Source ranges must come from the same parse");
                                    }
                                    int i10 = iN2 * 4;
                                    int i11 = i10 + 2;
                                    int i12 = i10 + 4;
                                    int[] iArr2 = c0VarL2.f;
                                    if (iArr2.length < i12) {
                                        int length = iArr2.length;
                                        int[] iArrCopyOf = Arrays.copyOf(iArr2, i12);
                                        c0VarL2.f = iArrCopyOf;
                                        Arrays.fill(iArrCopyOf, length, iArrCopyOf.length, -1);
                                    }
                                    int[] iArr3 = c0VarL2.f;
                                    iArr3[i10] = i6;
                                    iArr3[i10 + 1] = i7;
                                    iArr3[i11] = i8;
                                    iArr3[i10 + 3] = i9;
                                }
                            }
                        }
                    }
                }

                public boolean d(r0 r0Var, c cVar) {
                    boolean zD = r0Var.d();
                    y yVar = h;
                    if (zD && ((m0) r0Var).m().equals("caption")) {
                        if (!cVar.s("caption", 8)) {
                            cVar.l(this);
                            return false;
                        }
                        cVar.o(false);
                        if (!cVar.i("caption", "http://www.w3.org/1999/xhtml")) {
                            cVar.l(this);
                        }
                        cVar.F("caption");
                        cVar.c();
                        cVar.m = yVar;
                        return true;
                    }
                    if ((!r0Var.e() || !com.github.catvod.spider.merge.js.n.j.d(((n0) r0Var).m(), b.G)) && (!r0Var.d() || !((m0) r0Var).m().equals("table"))) {
                        if (!r0Var.d() || !com.github.catvod.spider.merge.js.n.j.d(((m0) r0Var).m(), b.Q)) {
                            return f.d(r0Var, cVar);
                        }
                        cVar.l(this);
                        return false;
                    }
                    if (!cVar.s("caption", 8)) {
                        cVar.l(this);
                        return false;
                    }
                    cVar.o(false);
                    if (!cVar.i("caption", "http://www.w3.org/1999/xhtml")) {
                        cVar.l(this);
                    }
                    cVar.F("caption");
                    cVar.c();
                    cVar.m = yVar;
                    yVar.d(r0Var, cVar);
                    return true;
                }
            }
