            package com.github.catvod.spider.merge.js.o;

            import java.util.ConcurrentModificationException;
            import java.util.Iterator;
            import java.util.NoSuchElementException;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class b implements Iterator {
                public int a;
                public int b = 0;
                public final /* synthetic */ c c;

                public b(c cVar) {
                    this.c = cVar;
                    this.a = cVar.a;
                }

                @Override // java.util.Iterator
                public final boolean hasNext() {
                    c cVar = this.c;
                    if (cVar.a != this.a) {
                        throw new ConcurrentModificationException("Use Iterator#remove() instead to remove attributes while iterating.");
                    }
                    while (true) {
                        int i = this.b;
                        if (i >= cVar.a || !c.i(cVar.b[i])) {
                            break;
                        }
                        this.b++;
                    }
                    return this.b < cVar.a;
                }

                @Override // java.util.Iterator
                public final Object next() {
                    c cVar = this.c;
                    int i = cVar.a;
                    if (i != this.a) {
                        throw new ConcurrentModificationException("Use Iterator#remove() instead to remove attributes while iterating.");
                    }
                    int i2 = this.b;
                    if (i2 >= i) {
                        throw new NoSuchElementException();
                    }
                    a aVar = new a(cVar.b[i2], (String) cVar.c[this.b], cVar);
                    this.b++;
                    return aVar;
                }

                @Override // java.util.Iterator
                public final void remove() {
                    int i = this.b - 1;
                    this.b = i;
                    this.c.k(i);
                    this.a--;
                }
            }
