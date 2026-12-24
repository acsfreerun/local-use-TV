            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.k;
            import java.util.BitSet;
            import java.util.Set;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.y.y, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0239y {
                public final C0216a a;

                public C0239y(C0216a c0216a) {
                    this.a = c0216a;
                }

                /* JADX WARN: Type inference failed for: r1v23, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                protected final void a(AbstractC0228m abstractC0228m, X x, k kVar, Set set, BitSet bitSet) {
                    if (set.add(new C0217b(abstractC0228m, 0, x, l0.a))) {
                        if (abstractC0228m == null) {
                            if (x == null) {
                                kVar.a(-2);
                                return;
                            } else if (x.f()) {
                                kVar.a(-1);
                                return;
                            }
                        }
                        if (abstractC0228m instanceof e0) {
                            if (x == null) {
                                kVar.a(-2);
                                return;
                            }
                            if (x.f()) {
                                kVar.a(-1);
                                return;
                            }
                            if (x != X.b) {
                                boolean z = bitSet.get(abstractC0228m.c);
                                try {
                                    bitSet.clear(abstractC0228m.c);
                                    for (int i = 0; i < x.h(); i++) {
                                        a((AbstractC0228m) this.a.a.get(x.d(i)), x.c(i), kVar, set, bitSet);
                                    }
                                    if (z) {
                                        bitSet.set(abstractC0228m.c);
                                        return;
                                    }
                                    return;
                                } catch (Throwable th) {
                                    if (z) {
                                        bitSet.set(abstractC0228m.c);
                                    }
                                    throw th;
                                }
                            }
                        }
                        int iB = abstractC0228m.b();
                        for (int i2 = 0; i2 < iB; i2++) {
                            t0 t0VarD = abstractC0228m.d(i2);
                            if (t0VarD.getClass() == f0.class) {
                                f0 f0Var = (f0) t0VarD;
                                if (bitSet.get(f0Var.a.c)) {
                                    continue;
                                } else {
                                    n0 n0VarI = n0.i(x, f0Var.c.b);
                                    try {
                                        bitSet.set(((f0) t0VarD).a.c);
                                        a(t0VarD.a, n0VarI, kVar, set, bitSet);
                                        bitSet.clear(f0Var.a.c);
                                    } catch (Throwable th2) {
                                        bitSet.clear(f0Var.a.c);
                                        throw th2;
                                    }
                                }
                            } else if ((t0VarD instanceof AbstractC0229n) || t0VarD.b()) {
                                a(t0VarD.a, x, kVar, set, bitSet);
                            } else if (t0VarD.getClass() == u0.class) {
                                kVar.c(k.g(1, this.a.f));
                            } else {
                                k kVarC = t0VarD.c();
                                if (kVarC != null) {
                                    if (t0VarD instanceof P) {
                                        k kVarG = k.g(1, this.a.f);
                                        if (kVarG.f()) {
                                            kVarC = null;
                                        } else if (kVarC.f()) {
                                            kVarC = new k(new int[0]);
                                            kVarC.c(kVarG);
                                        } else {
                                            kVarC = k.k(kVarG, kVarC);
                                        }
                                    }
                                    kVar.c(kVarC);
                                }
                            }
                        }
                    }
                }
            }
