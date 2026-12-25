            package com.github.catvod.spider.merge.u;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class B implements InterfaceC0334x {
                private final int a;
                private final int b;

                public B(int i, int i2) {
                    this.a = i;
                    this.b = i2;
                }

                @Override // com.github.catvod.spider.merge.u.InterfaceC0334x
                public final void a(com.github.catvod.spider.merge.t.q qVar) {
                    qVar.getClass();
                }

                @Override // com.github.catvod.spider.merge.u.InterfaceC0334x
                public final boolean b() {
                    return true;
                }

                public final boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    if (!(obj instanceof B)) {
                        return false;
                    }
                    B b = (B) obj;
                    return this.a == b.a && this.b == b.b;
                }

                public final int hashCode() {
                    return com.github.catvod.spider.merge.F.a.b(com.github.catvod.spider.merge.F.a.h(com.github.catvod.spider.merge.F.a.h(com.github.catvod.spider.merge.F.a.h(0, 1), this.a), this.b), 3);
                }
            }
