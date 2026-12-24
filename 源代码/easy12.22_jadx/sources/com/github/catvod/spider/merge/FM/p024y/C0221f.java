            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.d;
            import java.util.ArrayList;
            import java.util.BitSet;
            import java.util.Collection;
            import java.util.IdentityHashMap;
            import java.util.Iterator;
            import java.util.Set;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.y.f, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public class C0221f implements Set<C0217b> {
                protected boolean a;
                public C0220e b;
                public final ArrayList<C0217b> c;
                public int d;
                protected BitSet e;
                public boolean f;
                public boolean g;
                public final boolean h;
                private int i;

                public C0221f() {
                    this(true);
                }

                public C0221f(boolean z) {
                    this.a = false;
                    this.c = new ArrayList<>(7);
                    this.i = -1;
                    this.b = new C0220e(0);
                    this.h = z;
                }

                /* JADX WARN: Incorrect return type in method signature: (Lcom/github/catvod/spider/merge/FM/y/b;Lcom/github/catvod/spider/merge/FM/A/d<Lcom/github/catvod/spider/merge/FM/y/X;Lcom/github/catvod/spider/merge/FM/y/X;Lcom/github/catvod/spider/merge/FM/y/X;>;)Z */
                public final void a(C0217b c0217b, d dVar) {
                    if (this.a) {
                        throw new IllegalStateException("This set is readonly");
                    }
                    if (c0217b.e != l0.a) {
                        this.f = true;
                    }
                    if (c0217b.b() > 0) {
                        this.g = true;
                    }
                    C0217b c0217bF = this.b.f(c0217b);
                    if (c0217bF == c0217b) {
                        this.i = -1;
                        this.c.add(c0217b);
                        return;
                    }
                    X xG = X.g(c0217bF.c, c0217b.c, !this.h, dVar);
                    c0217bF.d = Math.max(c0217bF.d, c0217b.d);
                    if (c0217b.c()) {
                        c0217bF.d |= 1073741824;
                    }
                    c0217bF.c = xG;
                }

                @Override // java.util.Set, java.util.Collection
                public final boolean add(Object obj) {
                    a((C0217b) obj, null);
                    return true;
                }

                @Override // java.util.Set, java.util.Collection
                public final boolean addAll(Collection<? extends C0217b> collection) {
                    Iterator<? extends C0217b> it = collection.iterator();
                    while (it.hasNext()) {
                        a(it.next(), null);
                    }
                    return false;
                }

                public final void b(AbstractC0227l abstractC0227l) {
                    if (this.a) {
                        throw new IllegalStateException("This set is readonly");
                    }
                    if (this.b.isEmpty()) {
                        return;
                    }
                    for (C0217b c0217b : this.c) {
                        X xB = c0217b.c;
                        Y y = abstractC0227l.b;
                        if (y != null) {
                            synchronized (y) {
                                xB = X.b(xB, abstractC0227l.b, new IdentityHashMap());
                            }
                        }
                        c0217b.c = xB;
                    }
                }

                @Override // java.util.Set, java.util.Collection
                public final void clear() {
                    if (this.a) {
                        throw new IllegalStateException("This set is readonly");
                    }
                    this.c.clear();
                    this.i = -1;
                    this.b.clear();
                }

                @Override // java.util.Set, java.util.Collection
                public final boolean contains(Object obj) {
                    C0220e c0220e = this.b;
                    if (c0220e != null) {
                        return c0220e.contains(obj);
                    }
                    throw new UnsupportedOperationException("This method is not implemented for readonly sets.");
                }

                @Override // java.util.Set, java.util.Collection
                public final boolean containsAll(Collection<?> collection) {
                    throw new UnsupportedOperationException();
                }

                @Override // java.util.Set, java.util.Collection
                public final boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    if (!(obj instanceof C0221f)) {
                        return false;
                    }
                    C0221f c0221f = (C0221f) obj;
                    ArrayList<C0217b> arrayList = this.c;
                    return arrayList != null && arrayList.equals(c0221f.c) && this.h == c0221f.h && this.d == c0221f.d && this.e == c0221f.e && this.f == c0221f.f && this.g == c0221f.g;
                }

                @Override // java.util.Set, java.util.Collection
                public final int hashCode() {
                    if (!this.a) {
                        return this.c.hashCode();
                    }
                    if (this.i == -1) {
                        this.i = this.c.hashCode();
                    }
                    return this.i;
                }

                @Override // java.util.Set, java.util.Collection
                public final boolean isEmpty() {
                    return this.c.isEmpty();
                }

                @Override // java.util.Set, java.util.Collection, java.lang.Iterable
                public final Iterator<C0217b> iterator() {
                    return this.c.iterator();
                }

                @Override // java.util.Set, java.util.Collection
                public final boolean remove(Object obj) {
                    throw new UnsupportedOperationException();
                }

                @Override // java.util.Set, java.util.Collection
                public final boolean removeAll(Collection<?> collection) {
                    throw new UnsupportedOperationException();
                }

                @Override // java.util.Set, java.util.Collection
                public final boolean retainAll(Collection<?> collection) {
                    throw new UnsupportedOperationException();
                }

                @Override // java.util.Set, java.util.Collection
                public final int size() {
                    return this.c.size();
                }

                @Override // java.util.Set, java.util.Collection
                public final Object[] toArray() {
                    return this.b.toArray();
                }

                @Override // java.util.Set, java.util.Collection
                public final <T> T[] toArray(T[] tArr) {
                    return (T[]) this.b.toArray(tArr);
                }

                public final String toString() {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.c.toString());
                    if (this.f) {
                        sb.append(",hasSemanticContext=");
                        sb.append(this.f);
                    }
                    if (this.d != 0) {
                        sb.append(",uniqueAlt=");
                        sb.append(this.d);
                    }
                    if (this.e != null) {
                        sb.append(",conflictingAlts=");
                        sb.append(this.e);
                    }
                    if (this.g) {
                        sb.append(",dipsIntoOuterContext");
                    }
                    return sb.toString();
                }
            }
