            package com.github.catvod.spider.merge.FM.B;

            import com.github.catvod.spider.merge.FM.p023x.E;
            
            /* JADX INFO: loaded from: classes.dex */
            public class g implements f {
                public E a;

                public g(E e) {
                    this.a = e;
                }

                @Override // com.github.catvod.spider.merge.FM.B.f
                public final E a() {
                    return this.a;
                }

                @Override // com.github.catvod.spider.merge.FM.B.b
                public <T> T b(d<? extends T> dVar) {
                    dVar.f();
                    return null;
                }

                @Override // com.github.catvod.spider.merge.FM.B.b
                public final String getText() {
                    return this.a.getText();
                }

                public final String toString() {
                    return this.a.getType() == -1 ? "<EOF>" : this.a.getText();
                }
            }
