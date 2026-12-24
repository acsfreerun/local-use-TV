            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum j3 extends l3 {
                public j3() {
                    super("TagOpen", 7);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    char cJ = aVar.j();
                    if (cJ == '!') {
                        t0Var.a(l3.R);
                        return;
                    }
                    if (cJ == '/') {
                        t0Var.a(l3.i);
                        return;
                    }
                    if (cJ == '?') {
                        t0Var.getClass();
                        t0Var.m.f();
                        t0Var.m(l3.Q);
                    } else if (aVar.p()) {
                        t0Var.d(true);
                        t0Var.m(l3.j);
                    } else {
                        t0Var.l(this);
                        t0Var.e('<');
                        t0Var.m(l3.a);
                    }
                }
            }
