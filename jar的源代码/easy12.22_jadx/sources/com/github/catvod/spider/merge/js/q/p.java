            package com.github.catvod.spider.merge.js.q;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class p {
                public int a() {
                    return 5;
                }

                public abstract boolean b(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.p pVar2);

                public boolean c(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.v vVar) {
                    return false;
                }

                public final boolean d(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.w wVar) {
                    if (wVar instanceof com.github.catvod.spider.merge.js.o.p) {
                        return b(pVar, (com.github.catvod.spider.merge.js.o.p) wVar);
                    }
                    if ((wVar instanceof com.github.catvod.spider.merge.js.o.v) && f()) {
                        return c(pVar, (com.github.catvod.spider.merge.js.o.v) wVar);
                    }
                    return false;
                }

                public void e() {
                }

                public boolean f() {
                    return false;
                }
            }
