            package com.github.catvod.spider.merge.js.q;

            import java.util.ArrayList;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class b0 extends e0 {
                public final ArrayList d;
                public int e;

                public b0(p pVar) {
                    super(pVar);
                    ArrayList arrayList = new ArrayList();
                    this.d = arrayList;
                    this.e = 2;
                    arrayList.add(pVar);
                    this.e = pVar.a() + this.e;
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final int a() {
                    return this.e;
                }

                @Override // com.github.catvod.spider.merge.js.q.e0, com.github.catvod.spider.merge.js.q.p
                public final void e() {
                    ArrayList arrayList = this.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((p) obj).e();
                    }
                    super.e();
                }

                @Override // com.github.catvod.spider.merge.js.q.e0
                public final boolean g(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.w wVar) {
                    if (wVar == pVar) {
                        return false;
                    }
                    ArrayList arrayList = this.d;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (wVar == null || !((p) arrayList.get(size)).d(pVar, wVar)) {
                            return false;
                        }
                        wVar = wVar.w();
                    }
                    return true;
                }

                public final String toString() {
                    return com.github.catvod.spider.merge.js.n.j.j(this.d, " > ");
                }
            }
