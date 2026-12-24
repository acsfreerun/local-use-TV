            package com.github.catvod.spider.merge.js.o;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class i extends p {
                public h j;
                public com.github.catvod.spider.merge.js.p.d0 k;
                public int l;

                public i() {
                    this("http://www.w3.org/1999/xhtml", "", new com.github.catvod.spider.merge.js.p.d0(new com.github.catvod.spider.merge.js.p.c()));
                }

                public i(String str, String str2, com.github.catvod.spider.merge.js.p.d0 d0Var) {
                    super(new com.github.catvod.spider.merge.js.p.e0("#root", com.github.catvod.spider.merge.js.n.b.d("#root"), str), str2, null);
                    this.j = new h();
                    this.l = 1;
                    this.k = d0Var;
                }

                @Override // com.github.catvod.spider.merge.js.o.p, com.github.catvod.spider.merge.js.o.w
                /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final i g() {
                    i iVar = (i) super.g();
                    c cVar = this.f;
                    if (cVar != null) {
                        iVar.f = cVar.clone();
                    }
                    iVar.j = this.j.clone();
                    return iVar;
                }

                @Override // com.github.catvod.spider.merge.js.o.p, com.github.catvod.spider.merge.js.o.w
                public final String p() {
                    return "#document";
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public final void t(com.github.catvod.spider.merge.js.n.b bVar) {
                    w wVarJ = j();
                    if (wVarJ != null) {
                        i iVarV = wVarJ.v();
                        if (iVarV == null) {
                            iVarV = new i();
                        }
                        h hVar = iVarV.j;
                        hVar.getClass();
                        y yVar = new y(wVarJ, bVar, hVar);
                        yVar.d = false;
                        for (w wVar = wVarJ; wVar != null; wVar = wVar.a) {
                            if ((wVar instanceof p) && ((p) wVar).d.c(64)) {
                                yVar.d = true;
                                break;
                            }
                        }
                        while (wVarJ != null) {
                            com.github.catvod.spider.merge.js.m.g.j(yVar, wVarJ);
                            wVarJ = wVarJ.o();
                        }
                    }
                }
            }
