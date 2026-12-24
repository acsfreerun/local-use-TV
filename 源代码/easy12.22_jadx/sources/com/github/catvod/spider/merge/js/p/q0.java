            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class q0 extends o0 {
                public boolean m;

                @Override // com.github.catvod.spider.merge.js.p.o0
                /* JADX INFO: renamed from: n */
                public final /* bridge */ /* synthetic */ o0 f() {
                    f();
                    return this;
                }

                @Override // com.github.catvod.spider.merge.js.p.o0, com.github.catvod.spider.merge.js.p.r0
                /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
                public final void f() {
                    super.f();
                    this.m = true;
                }

                public final String toString() {
                    boolean z = this.m;
                    String str = z ? "<!" : "<?";
                    String str2 = z ? ">" : "?>";
                    com.github.catvod.spider.merge.js.o.c cVar = this.g;
                    if (cVar == null || cVar.size() <= 0) {
                        return str + o() + str2;
                    }
                    return str + o() + " " + this.g.toString() + str2;
                }
            }
