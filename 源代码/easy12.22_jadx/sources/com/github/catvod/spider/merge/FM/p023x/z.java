            package com.github.catvod.spider.merge.FM.p023x;

            import com.github.catvod.spider.merge.FM.p024y.C0221f;
            import com.github.catvod.spider.merge.FM.p025z.b;
            import java.util.BitSet;
            import java.util.Collection;
            import java.util.Iterator;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class z implements InterfaceC0205a {
                private final Collection<? extends InterfaceC0205a> a;

                public z(Collection<? extends InterfaceC0205a> collection) {
                    if (collection == null) {
                        throw new NullPointerException("delegates");
                    }
                    this.a = collection;
                }

                @Override // com.github.catvod.spider.merge.FM.p023x.InterfaceC0205a
                public final void a(x xVar, b bVar, int i, int i2, BitSet bitSet, C0221f c0221f) {
                    Iterator<? extends InterfaceC0205a> it = this.a.iterator();
                    while (it.hasNext()) {
                        it.next().a(xVar, bVar, i, i2, bitSet, c0221f);
                    }
                }

                @Override // com.github.catvod.spider.merge.FM.p023x.InterfaceC0205a
                public final void b(C<?, ?> c, Object obj, int i, int i2, String str, A a) {
                    Iterator<? extends InterfaceC0205a> it = this.a.iterator();
                    while (it.hasNext()) {
                        it.next().b(c, obj, i, i2, str, a);
                    }
                }

                @Override // com.github.catvod.spider.merge.FM.p023x.InterfaceC0205a
                public final void c(x xVar, b bVar, int i, int i2, int i3, C0221f c0221f) {
                    Iterator<? extends InterfaceC0205a> it = this.a.iterator();
                    while (it.hasNext()) {
                        it.next().c(xVar, bVar, i, i2, i3, c0221f);
                    }
                }

                @Override // com.github.catvod.spider.merge.FM.p023x.InterfaceC0205a
                public final void d(x xVar, b bVar, int i, int i2, BitSet bitSet, C0221f c0221f) {
                    Iterator<? extends InterfaceC0205a> it = this.a.iterator();
                    while (it.hasNext()) {
                        it.next().d(xVar, bVar, i, i2, bitSet, c0221f);
                    }
                }
            }
