            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum n extends a0 {
                public n() {
                    super("Initial", 0);
                }

                @Override // com.github.catvod.spider.merge.js.p.a0
                public final boolean d(r0 r0Var, c cVar) {
                    if (a0.b(r0Var)) {
                        return true;
                    }
                    if (r0Var.a()) {
                        cVar.v((j0) r0Var);
                        return true;
                    }
                    boolean zB = r0Var.b();
                    s sVar = a0.b;
                    if (!zB) {
                        cVar.d.l = 2;
                        cVar.m = sVar;
                        return cVar.H(r0Var);
                    }
                    k0 k0Var = (k0) r0Var;
                    c0 c0Var = cVar.g;
                    String strG = k0Var.d.g();
                    c0Var.getClass();
                    String strTrim = strG.trim();
                    if (!c0Var.a) {
                        strTrim = com.github.catvod.spider.merge.js.n.b.c(strTrim);
                    }
                    String strG2 = k0Var.f.g();
                    String strG3 = k0Var.g.g();
                    com.github.catvod.spider.merge.js.o.j jVar = new com.github.catvod.spider.merge.js.o.j(strTrim);
                    com.github.catvod.spider.merge.js.m.g.e(strG2);
                    com.github.catvod.spider.merge.js.m.g.e(strG3);
                    com.github.catvod.spider.merge.js.o.c cVarC = jVar.c();
                    cVarC.a("name", strTrim);
                    cVarC.a("publicId", strG2);
                    cVarC.a("systemId", strG3);
                    if (jVar.G("publicId")) {
                        jVar.c().a("pubSysKey", "PUBLIC");
                    } else if (jVar.G("systemId")) {
                        jVar.c().a("pubSysKey", "SYSTEM");
                    }
                    String str = k0Var.e;
                    if (str != null) {
                        jVar.F();
                        com.github.catvod.spider.merge.js.o.i iVarV = jVar.v();
                        String strC = (iVarV != null ? iVarV.k.b : c0.c).b ? "pubSysKey" : com.github.catvod.spider.merge.js.n.b.c("pubSysKey");
                        com.github.catvod.spider.merge.js.o.c cVarC2 = jVar.c();
                        int iH = cVarC2.h(strC);
                        if (iH != -1) {
                            cVarC2.c[iH] = str;
                            if (!cVarC2.b[iH].equals(strC)) {
                                cVarC2.b[iH] = strC;
                            }
                        } else {
                            cVarC2.a(strC, str);
                        }
                    }
                    cVar.d.E(jVar);
                    if (k0Var.i || !jVar.b("name").equals("html") || jVar.b("publicId").equalsIgnoreCase("HTML")) {
                        cVar.d.l = 2;
                    }
                    cVar.m = sVar;
                    return true;
                }
            }
