            package com.github.catvod.spider.merge.u;

            import java.util.EmptyStackException;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class F implements InterfaceC0334x {
                public static final F a = new F();

                private F() {
                }

                @Override // com.github.catvod.spider.merge.u.InterfaceC0334x
                public final void a(com.github.catvod.spider.merge.t.q qVar) {
                    if (qVar.n.d()) {
                        throw new EmptyStackException();
                    }
                    com.github.catvod.spider.merge.w.g gVar = qVar.n;
                    qVar.o = gVar.e(gVar.f() - 1);
                }

                @Override // com.github.catvod.spider.merge.u.InterfaceC0334x
                public final boolean b() {
                    return false;
                }

                public final boolean equals(Object obj) {
                    return obj == this;
                }

                public final int hashCode() {
                    return com.github.catvod.spider.merge.F.a.b(com.github.catvod.spider.merge.F.a.h(0, 4), 1);
                }

                public final String toString() {
                    return "popMode";
                }
            }
