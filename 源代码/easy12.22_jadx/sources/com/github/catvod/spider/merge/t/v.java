            package com.github.catvod.spider.merge.t;

            import com.github.catvod.spider.merge.u.C0314c;
            import java.util.BitSet;
            import java.util.Collection;
            import java.util.Iterator;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class v implements InterfaceC0306a {
                private final Collection<? extends InterfaceC0306a> a;

                public v(Collection<? extends InterfaceC0306a> collection) {
                    if (collection == null) {
                        throw new NullPointerException("delegates");
                    }
                    this.a = collection;
                }

                @Override // com.github.catvod.spider.merge.t.InterfaceC0306a
                public final void a(t tVar, com.github.catvod.spider.merge.v.b bVar, int i, int i2, BitSet bitSet, C0314c c0314c) {
                    Iterator<? extends InterfaceC0306a> it = this.a.iterator();
                    while (it.hasNext()) {
                        it.next().a(tVar, bVar, i, i2, bitSet, c0314c);
                    }
                }

                @Override // com.github.catvod.spider.merge.t.InterfaceC0306a
                public final void b(t tVar, com.github.catvod.spider.merge.v.b bVar, int i, int i2, BitSet bitSet, C0314c c0314c) {
                    Iterator<? extends InterfaceC0306a> it = this.a.iterator();
                    while (it.hasNext()) {
                        it.next().b(tVar, bVar, i, i2, bitSet, c0314c);
                    }
                }

                @Override // com.github.catvod.spider.merge.t.InterfaceC0306a
                public final void c(t tVar, com.github.catvod.spider.merge.v.b bVar, int i, int i2, int i3, C0314c c0314c) {
                    Iterator<? extends InterfaceC0306a> it = this.a.iterator();
                    while (it.hasNext()) {
                        it.next().c(tVar, bVar, i, i2, i3, c0314c);
                    }
                }

                @Override // com.github.catvod.spider.merge.t.InterfaceC0306a
                public final void d(x<?, ?> xVar, Object obj, int i, int i2, String str, w wVar) {
                    Iterator<? extends InterfaceC0306a> it = this.a.iterator();
                    while (it.hasNext()) {
                        it.next().d(xVar, obj, i, i2, str, wVar);
                    }
                }
            }
