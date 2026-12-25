            package com.github.catvod.spider.merge.js.p;
            
            /* JADX WARN: $VALUES field not found */
            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX INFO: loaded from: classes.dex */
            public abstract class l3 {
                public static final e1 a = new e1();
                public static final p1 b = new p1();
                public static final a2 c = new a2();
                public static final l2 d = new l2();
                public static final w2 e = new w2();
                public static final h3 f = new h3();
                public static final i3 g = new i3();
                public static final j3 h = new j3();
                public static final k3 i = new k3();
                public static final u0 j = new u0();
                public static final v0 k = new v0();
                public static final w0 l = new w0();
                public static final x0 m = new x0();
                public static final y0 n = new y0();
                public static final z0 o = new z0();
                public static final a1 p = new a1();
                public static final b1 q = new b1();
                public static final c1 r = new c1();
                public static final d1 s = new d1();
                public static final f1 t = new f1();
                public static final g1 u = new g1();
                public static final h1 v = new h1();
                public static final i1 w = new i1();
                public static final j1 x = new j1();
                public static final k1 y = new k1();
                public static final l1 z = new l1();
                public static final m1 A = new m1();
                public static final n1 B = new n1();
                public static final o1 C = new o1();
                public static final q1 D = new q1();
                public static final r1 E = new r1();
                public static final s1 F = new s1();
                public static final t1 G = new t1();
                public static final u1 H = new u1();
                public static final v1 I = new v1();
                public static final w1 J = new w1();
                public static final x1 K = new x1();
                public static final y1 L = new y1();
                public static final z1 M = new z1();
                public static final b2 N = new b2();
                public static final c2 O = new c2();
                public static final d2 P = new d2();
                public static final e2 Q = new e2();
                public static final f2 R = new f2();
                public static final h2 S = new h2();
                public static final i2 T = new i2();
                public static final j2 U = new j2();
                public static final k2 V = new k2();
                public static final m2 W = new m2();
                public static final n2 X = new n2();
                public static final o2 Y = new o2();
                public static final p2 Z = new p2();
                public static final q2 a0 = new q2();
                public static final r2 b0 = new r2();
                public static final s2 c0 = new s2();
                public static final t2 d0 = new t2();
                public static final u2 e0 = new u2();
                public static final v2 f0 = new v2();
                public static final x2 g0 = new x2();
                public static final y2 h0 = new y2();
                public static final z2 i0 = new z2();
                public static final a3 j0 = new a3();
                public static final b3 k0 = new b3();
                public static final c3 l0 = new c3();
                public static final d3 m0 = new d3();
                public static final e3 n0 = new e3();
                public static final g3 o0 = new g3();
                public static final char[] p0 = {'\t', '\n', '\f', '\r', ' ', '\"', '\'', '/', '<', '=', '>', '?'};
                public static final char[] q0 = {0, '\t', '\n', '\f', '\r', ' ', '\"', '&', '\'', '<', '=', '>', '`'};
                public static final String r0 = String.valueOf((char) 65533);

                public static void a(t0 t0Var, a aVar, l3 l3Var, l3 l3Var2) {
                    if (aVar.p()) {
                        String strE = aVar.e();
                        t0Var.g.b(strE);
                        t0Var.g(strE);
                        return;
                    }
                    char cD = aVar.d();
                    if (cD != '\t' && cD != '\n' && cD != '\f' && cD != '\r' && cD != ' ' && cD != '/' && cD != '>') {
                        aVar.u();
                        t0Var.m(l3Var2);
                    } else {
                        if (t0Var.g.g().equals("script")) {
                            t0Var.m(l3Var);
                        } else {
                            t0Var.m(l3Var2);
                        }
                        t0Var.e(cD);
                    }
                }

                public static void b(t0 t0Var, a aVar, l3 l3Var) {
                    char cJ;
                    String strM;
                    int length;
                    if (aVar.p()) {
                        t0Var.j.i(aVar.e());
                        return;
                    }
                    if (!aVar.k() && (cJ = aVar.j()) != '<' && cJ != '/' && cJ != '>' && !com.github.catvod.spider.merge.js.n.j.i(cJ) && t0Var.o != null && (length = (strM = t0Var.j.m()).length()) < t0Var.o.length() && t0Var.o.regionMatches(true, 0, strM, 0, length) && t0Var.o.charAt(length) == cJ) {
                        aVar.a();
                        t0Var.j.i(String.valueOf(cJ));
                        return;
                    }
                    if (t0Var.o != null && t0Var.j.d.g().equalsIgnoreCase(t0Var.o) && !aVar.k()) {
                        char cJ2 = aVar.j();
                        if (cJ2 == '\t' || cJ2 == '\n' || cJ2 == '\f' || cJ2 == '\r' || cJ2 == ' ') {
                            aVar.a();
                            t0Var.m(H);
                            return;
                        } else if (cJ2 == '/') {
                            aVar.a();
                            t0Var.m(P);
                            return;
                        } else if (cJ2 == '>') {
                            aVar.a();
                            t0Var.j();
                            t0Var.m(a);
                            return;
                        }
                    }
                    t0Var.g("</");
                    t0Var.g(t0Var.j.d.g());
                    t0Var.m(l3Var);
                }

                public static void d(t0 t0Var, a aVar, l3 l3Var, l3 l3Var2) {
                    if (aVar.p()) {
                        t0Var.d(false);
                        t0Var.m(l3Var);
                    } else {
                        t0Var.g("</");
                        t0Var.m(l3Var2);
                    }
                }

                public static void e(t0 t0Var, a aVar, l3 l3Var, l3 l3Var2) {
                    char cJ = aVar.j();
                    if (cJ == 0) {
                        t0Var.l(l3Var);
                        aVar.a();
                        t0Var.e((char) 65533);
                        return;
                    }
                    if (cJ == '<') {
                        t0Var.a(l3Var2);
                        return;
                    }
                    if (cJ == 65535) {
                        t0Var.f(new l0());
                        return;
                    }
                    aVar.b();
                    int i2 = aVar.d;
                    int i3 = aVar.e;
                    char[] cArr = aVar.c;
                    int i4 = i2;
                    while (i4 < i3) {
                        char c2 = cArr[i4];
                        if (c2 == '<' || c2 == 0) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    t0Var.g(aVar.f(i2, i4));
                }

                public void c(t0 t0Var, a aVar) {
                    if (aVar.n('/')) {
                        t0Var.a(l);
                    } else {
                        t0Var.e('<');
                        t0Var.m(c);
                    }
                }
            }
