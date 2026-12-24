            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.i;
            import com.github.catvod.spider.merge.FM.A.l;
            import com.github.catvod.spider.merge.FM.p023x.t;
            import java.util.EmptyStackException;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class K implements C {
                public static final K a = new K();

                private K() {
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.C
                public final boolean a() {
                    return false;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.C
                public final void b(t tVar) {
                    if (tVar.n.d()) {
                        throw new EmptyStackException();
                    }
                    i iVar = tVar.n;
                    tVar.o = iVar.e(iVar.f() - 1);
                }

                public final boolean equals(Object obj) {
                    return obj == this;
                }

                public final int hashCode() {
                    return l.c(l.i(0, 4), 1);
                }

                public final String toString() {
                    return "popMode";
                }
            }
