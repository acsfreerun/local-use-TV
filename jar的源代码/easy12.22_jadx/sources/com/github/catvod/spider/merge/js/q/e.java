            package com.github.catvod.spider.merge.js.q;

            import java.util.ArrayList;
            import java.util.Collection;
            import java.util.Iterator;
            import java.util.function.Predicate;
            import java.util.function.UnaryOperator;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class e extends ArrayList {
                @Override // java.util.ArrayList
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final e clone() {
                    e eVar = new e(size());
                    int size = size();
                    int i = 0;
                    while (i < size) {
                        Object obj = get(i);
                        i++;
                        eVar.add(((com.github.catvod.spider.merge.js.o.p) obj).g());
                    }
                    return eVar;
                }

                @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
                public final void clear() {
                    int size = size();
                    int i = 0;
                    while (i < size) {
                        Object obj = get(i);
                        i++;
                        ((com.github.catvod.spider.merge.js.o.w) obj).y();
                    }
                    super.clear();
                }

                @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
                public final Object remove(int i) {
                    com.github.catvod.spider.merge.js.o.w wVar = (com.github.catvod.spider.merge.js.o.w) super.remove(i);
                    wVar.y();
                    return (com.github.catvod.spider.merge.js.o.p) wVar;
                }

                @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
                public final boolean remove(Object obj) {
                    int iIndexOf = indexOf(obj);
                    if (iIndexOf == -1) {
                        return false;
                    }
                    com.github.catvod.spider.merge.js.o.w wVar = (com.github.catvod.spider.merge.js.o.w) super.remove(iIndexOf);
                    wVar.y();
                    return true;
                }

                @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
                public final boolean removeAll(Collection collection) {
                    Iterator it = collection.iterator();
                    boolean zRemove = false;
                    while (it.hasNext()) {
                        zRemove |= remove(it.next());
                    }
                    return zRemove;
                }

                @Override // java.util.ArrayList, java.util.Collection
                public final boolean removeIf(Predicate predicate) {
                    Iterator<E> it = iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        if (predicate.test((com.github.catvod.spider.merge.js.o.w) it.next())) {
                            it.remove();
                            z = true;
                        }
                    }
                    return z;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.ArrayList, java.util.List
                public final void replaceAll(UnaryOperator unaryOperator) {
                    for (int i = 0; i < size(); i++) {
                        com.github.catvod.spider.merge.js.o.p pVar = (com.github.catvod.spider.merge.js.o.p) ((com.github.catvod.spider.merge.js.o.w) unaryOperator.apply((com.github.catvod.spider.merge.js.o.w) get(i)));
                        com.github.catvod.spider.merge.js.m.g.e(pVar);
                        com.github.catvod.spider.merge.js.o.w wVar = (com.github.catvod.spider.merge.js.o.w) super.set(i, pVar);
                        wVar.A(pVar);
                    }
                }

                @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
                public final boolean retainAll(Collection collection) {
                    Iterator<E> it = iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        if (!collection.contains((com.github.catvod.spider.merge.js.o.w) it.next())) {
                            it.remove();
                            z = true;
                        }
                    }
                    return z;
                }

                @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
                public final Object set(int i, Object obj) {
                    com.github.catvod.spider.merge.js.o.p pVar = (com.github.catvod.spider.merge.js.o.p) obj;
                    com.github.catvod.spider.merge.js.m.g.e(pVar);
                    com.github.catvod.spider.merge.js.o.w wVar = (com.github.catvod.spider.merge.js.o.w) super.set(i, pVar);
                    wVar.A(pVar);
                    return (com.github.catvod.spider.merge.js.o.p) wVar;
                }

                @Override // java.util.AbstractCollection
                public final String toString() {
                    return (String) stream().map(new com.github.catvod.spider.merge.js.j.b((byte) 9)).collect(com.github.catvod.spider.merge.js.n.j.k("\n"));
                }
            }
