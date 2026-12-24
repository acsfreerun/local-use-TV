            package com.github.catvod.spider.merge.js.q;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class s extends t {
                public final Class a;
                public final String b;

                public s(Class cls, String str) {
                    this.a = cls;
                    this.b = "::".concat(str);
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final int a() {
                    return 1;
                }

                @Override // com.github.catvod.spider.merge.js.q.t
                public final boolean g(com.github.catvod.spider.merge.js.o.w wVar) {
                    return this.a.isInstance(wVar);
                }

                public final String toString() {
                    return this.b;
                }
            }
