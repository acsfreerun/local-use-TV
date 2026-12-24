            package com.github.catvod.spider.merge.u;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class C implements InterfaceC0334x {
                private final int a;
                private final InterfaceC0334x b;

                public C(int i, InterfaceC0334x interfaceC0334x) {
                    this.a = i;
                    this.b = interfaceC0334x;
                }

                @Override // com.github.catvod.spider.merge.u.InterfaceC0334x
                public final void a(com.github.catvod.spider.merge.t.q qVar) {
                    this.b.a(qVar);
                }

                @Override // com.github.catvod.spider.merge.u.InterfaceC0334x
                public final boolean b() {
                    return true;
                }

                public final InterfaceC0334x c() {
                    return this.b;
                }

                public final int d() {
                    return this.a;
                }

                public final boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    if (!(obj instanceof C)) {
                        return false;
                    }
                    C c = (C) obj;
                    return this.a == c.a && this.b.equals(c.b);
                }

                public final int hashCode() {
                    return com.github.catvod.spider.merge.F.a.b(com.github.catvod.spider.merge.F.a.i(com.github.catvod.spider.merge.F.a.h(0, this.a), this.b), 2);
                }
            }
