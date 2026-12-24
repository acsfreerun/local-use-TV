            package com.github.catvod.spider.merge.C0.e0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.e0.l, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0076l extends AbstractC0074j {
                public C0076l(String str, String str2) {
                    super(str, str2, true);
                }

                @Override // com.github.catvod.spider.merge.C0.e0.N
                public final boolean a(com.github.catvod.spider.merge.C0.c0.l lVar, com.github.catvod.spider.merge.C0.c0.l lVar2) {
                    return lVar2.o(this.a) && this.b.equalsIgnoreCase(lVar2.c(this.a).trim());
                }

                public final String toString() {
                    return String.format("[%s=%s]", this.a, this.b);
                }
            }
