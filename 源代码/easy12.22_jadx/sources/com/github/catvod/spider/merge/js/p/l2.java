            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final enum l2 extends l3 {
                public l2() {
                    super("CharacterReferenceInRcdata", 3);
                }

                @Override // com.github.catvod.spider.merge.js.p.l3
                public final void c(t0 t0Var, a aVar) {
                    int[] iArrC = t0Var.c(null, false);
                    if (iArrC == null) {
                        t0Var.e('&');
                    } else {
                        t0Var.g(new String(iArrC, 0, iArrC.length));
                    }
                    t0Var.m(l3.c);
                }
            }
