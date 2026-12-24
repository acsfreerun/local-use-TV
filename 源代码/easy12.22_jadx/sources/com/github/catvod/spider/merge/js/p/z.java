            package com.github.catvod.spider.merge.js.p;

            import java.util.ArrayList;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum z extends a0 {
                public z() {
                    super("InTableText", 8);
                }

                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(r0 r0Var, c cVar) {
                    if (r0Var.a == 5) {
                        cVar.u.add(new i0((i0) r0Var));
                        return true;
                    }
                    if (cVar.u.size() > 0) {
                        r0 r0Var2 = cVar.f;
                        ArrayList arrayList = cVar.u;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            i0 i0Var = (i0) obj;
                            cVar.f = i0Var;
                            if (a0.b(i0Var)) {
                                cVar.t(i0Var, false);
                            } else {
                                cVar.l(this);
                                boolean zD = com.github.catvod.spider.merge.js.n.j.d(cVar.h().d.c, b.I);
                                w wVar = a0.f;
                                if (zD) {
                                    cVar.x = true;
                                    wVar.d(i0Var, cVar);
                                    cVar.x = false;
                                } else {
                                    wVar.d(i0Var, cVar);
                                }
                            }
                        }
                        cVar.f = r0Var2;
                        cVar.u.clear();
                    }
                    cVar.m = cVar.n;
                    return cVar.H(r0Var);
                }
            }
