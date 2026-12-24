            package com.github.catvod.spider.merge.FM.p023x;

            import com.github.catvod.spider.merge.FM.A.j;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class l implements InterfaceC0208d {
                protected final int a;
                protected int b = 0;

                l(int i) {
                    this.a = i;
                }

                @Override // com.github.catvod.spider.merge.FM.p023x.s
                public final void a() {
                }

                @Override // com.github.catvod.spider.merge.FM.p023x.s
                public final int d() {
                    return -1;
                }

                @Override // com.github.catvod.spider.merge.FM.p023x.s
                public final void f(int i) {
                    this.b = i;
                }

                @Override // com.github.catvod.spider.merge.FM.p023x.s
                public final int i() {
                    return this.b;
                }

                @Override // com.github.catvod.spider.merge.FM.p023x.s
                public final void j() {
                    int i = this.a;
                    int i2 = this.b;
                    if (i - i2 == 0) {
                        throw new IllegalStateException("cannot consume EOF");
                    }
                    this.b = i2 + 1;
                }

                @Override // com.github.catvod.spider.merge.FM.p023x.s
                public final int size() {
                    return this.a;
                }

                public final String toString() {
                    return e(j.b(0, this.a - 1));
                }
            }
