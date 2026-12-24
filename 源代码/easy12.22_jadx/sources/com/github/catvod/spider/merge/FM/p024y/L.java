            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.l;
            import com.github.catvod.spider.merge.FM.p023x.t;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class L implements C {
                private final int a;

                public L(int i) {
                    this.a = i;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.C
                public final boolean a() {
                    return false;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.C
                public final void b(t tVar) {
                    int i = this.a;
                    tVar.n.a(tVar.o);
                    tVar.o = i;
                }

                public final boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    return (obj instanceof L) && this.a == ((L) obj).a;
                }

                public final int hashCode() {
                    return l.c(l.i(l.i(0, 5), this.a), 2);
                }

                public final String toString() {
                    return String.format("pushMode(%d)", Integer.valueOf(this.a));
                }
            }
