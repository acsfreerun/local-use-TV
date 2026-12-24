            package com.github.catvod.spider.merge.js.p;

            import java.util.ArrayList;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum w extends a0 {
                public w() {
                    super("InBody", 5);
                }

                /* JADX WARN: Code duplicated, block: B:731:0x0af0  */
                /* JADX WARN: Code duplicated, block: B:766:0x0b82  */
                /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v28 com.github.catvod.spider.merge.js.o.p, still in use, count: 2, list:
                      (r10v28 com.github.catvod.spider.merge.js.o.p) from 0x0225: IGET (r10v28 com.github.catvod.spider.merge.js.o.p) A[WRAPPED] com.github.catvod.spider.merge.js.o.p.d com.github.catvod.spider.merge.js.p.e0
                      (r10v28 com.github.catvod.spider.merge.js.o.p) from 0x0231: PHI (r10 I:??) = (r10v24 com.github.catvod.spider.merge.js.o.p), (r10v28 com.github.catvod.spider.merge.js.o.p) binds: [B:150:0x0230, B:858:0x0231] A[DONT_GENERATE, DONT_INLINE]
                    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                    	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
                    	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
                    	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
                    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
                    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
                    	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
                    	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
                    	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
                    */
                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(com.github.catvod.spider.merge.js.p.r0 r34, com.github.catvod.spider.merge.js.p.c r35) {
                    /*
                        Method dump skipped, instruction units count: 3752
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.js.p.w.d(com.github.catvod.spider.merge.js.p.r0, com.github.catvod.spider.merge.js.p.c):boolean");
                }

                public final boolean e(r0 r0Var, c cVar) {
                    r0Var.getClass();
                    String str = ((m0) r0Var).e;
                    ArrayList arrayList = cVar.e;
                    if (cVar.p(str) == null) {
                        cVar.l(this);
                        return false;
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        com.github.catvod.spider.merge.js.o.p pVar = (com.github.catvod.spider.merge.js.o.p) arrayList.get(size);
                        if (pVar.m(str)) {
                            cVar.n(str);
                            if (!cVar.i(str, "http://www.w3.org/1999/xhtml")) {
                                cVar.l(this);
                            }
                            cVar.F(str);
                            return true;
                        }
                        if (pVar.d.b(128)) {
                            cVar.l(this);
                            return false;
                        }
                    }
                    return true;
                }
            }
