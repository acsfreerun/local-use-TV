            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.l;
            import com.github.catvod.spider.merge.FM.p023x.t;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class F implements C {
                private final int a;

                public F(int i) {
                    this.a = i;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.C
                public final boolean a() {
                    return false;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.C
                public final void b(t tVar) {
                    tVar.l = this.a;
                }

                public final boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    return (obj instanceof F) && this.a == ((F) obj).a;
                }

                public final int hashCode() {
                    return l.c(l.i(l.i(0, 0), this.a), 2);
                }

                public final String toString() {
                    return String.format("channel(%d)", Integer.valueOf(this.a));
                }
            }
