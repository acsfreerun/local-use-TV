            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum q2 extends l3 {
                public q2() {
                    super("DoctypeName", 53);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    if (aVar.p()) {
                        t0Var.l.d.b(aVar.e());
                        return;
                    }
                    char cD = aVar.d();
                    if (cD == 0) {
                        t0Var.l(this);
                        t0Var.l.d.a((char) 65533);
                        return;
                    }
                    if (cD != ' ') {
                        e1 e1Var = l3.a;
                        if (cD == '>') {
                            t0Var.i();
                            t0Var.m(e1Var);
                            return;
                        }
                        if (cD == 65535) {
                            t0Var.k(this);
                            t0Var.l.i = true;
                            t0Var.i();
                            t0Var.m(e1Var);
                            return;
                        }
                        if (cD != '\t' && cD != '\n' && cD != '\f' && cD != '\r') {
                            t0Var.l.d.a(cD);
                            return;
                        }
                    }
                    t0Var.m(l3.b0);
                }
            }
