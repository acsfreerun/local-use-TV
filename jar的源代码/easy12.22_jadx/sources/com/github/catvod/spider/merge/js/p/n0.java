            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class n0 extends o0 {
                @Override // com.github.catvod.spider.merge.js.p.o0, com.github.catvod.spider.merge.js.p.r0
                /* JADX INFO: renamed from: n */
                public final o0 f() {
                    super.f();
                    this.g = null;
                    return this;
                }

                public final String toString() {
                    String str = this.f ? "/>" : ">";
                    com.github.catvod.spider.merge.js.o.c cVar = this.g;
                    if (cVar == null || cVar.size() <= 0) {
                        return "<" + o() + str;
                    }
                    return "<" + o() + " " + this.g.toString() + str;
                }
            }
