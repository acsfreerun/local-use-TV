            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public class i0 extends r0 {
                public static final String e = String.valueOf((char) 0);
                public final com.github.catvod.spider.merge.js.n.e d;

                public i0() {
                    super(5);
                    this.d = new com.github.catvod.spider.merge.js.n.e();
                }

                public i0(i0 i0Var) {
                    super(5);
                    com.github.catvod.spider.merge.js.n.e eVar = new com.github.catvod.spider.merge.js.n.e();
                    this.d = eVar;
                    this.b = i0Var.b;
                    this.c = i0Var.c;
                    String strG = i0Var.d.g();
                    eVar.f();
                    eVar.b = strG;
                }

                @Override // com.github.catvod.spider.merge.js.p.r0
                public final void f() {
                    this.b = -1;
                    this.c = -1;
                    this.d.f();
                }

                public String toString() {
                    return this.d.g();
                }
            }
