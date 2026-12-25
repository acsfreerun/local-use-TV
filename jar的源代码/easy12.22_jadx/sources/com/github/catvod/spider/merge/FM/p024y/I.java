            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.l;
            import com.github.catvod.spider.merge.FM.p023x.t;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class I implements C {
                private final int a;

                public I(int i) {
                    this.a = i;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.C
                public final boolean a() {
                    return false;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.C
                public final void b(t tVar) {
                    tVar.o = this.a;
                }

                public final boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    return (obj instanceof I) && this.a == ((I) obj).a;
                }

                public final int hashCode() {
                    return l.c(l.i(l.i(0, 2), this.a), 2);
                }

                public final String toString() {
                    return String.format("mode(%d)", Integer.valueOf(this.a));
                }
            }
