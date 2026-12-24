            package com.github.catvod.spider.merge.C0.e0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.e0.s, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0082s extends N {
                private final String a;

                public C0082s(String str) {
                    this.a = com.github.catvod.spider.merge.C0.x.a.c(str);
                }

                @Override // com.github.catvod.spider.merge.C0.e0.N
                public final boolean a(com.github.catvod.spider.merge.C0.c0.l lVar, com.github.catvod.spider.merge.C0.c0.l lVar2) {
                    return com.github.catvod.spider.merge.C0.x.a.c(lVar2.p0()).contains(this.a);
                }

                public final String toString() {
                    return String.format(":contains(%s)", this.a);
                }
            }
