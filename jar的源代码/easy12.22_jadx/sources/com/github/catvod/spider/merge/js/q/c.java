            package com.github.catvod.spider.merge.js.q;

            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class c extends d {
                public c(p... pVarArr) {
                    List listAsList = Arrays.asList(pVarArr);
                    int i = this.c;
                    ArrayList arrayList = this.a;
                    if (i > 1) {
                        arrayList.add(new b(listAsList));
                    } else {
                        arrayList.addAll(listAsList);
                    }
                    g();
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final boolean b(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.p pVar2) {
                    for (int i = 0; i < this.c; i++) {
                        if (((p) this.b.get(i)).b(pVar, pVar2)) {
                            return true;
                        }
                    }
                    return false;
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final boolean c(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.v vVar) {
                    for (int i = 0; i < this.c; i++) {
                        if (((p) this.b.get(i)).c(pVar, vVar)) {
                            return true;
                        }
                    }
                    return false;
                }

                public final String toString() {
                    return com.github.catvod.spider.merge.js.n.j.j(this.a, ", ");
                }
            }
