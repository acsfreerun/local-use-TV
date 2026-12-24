            package com.github.catvod.spider.merge.FM.A;

            import java.util.Arrays;
            import java.util.Collection;
            import java.util.Iterator;
            import java.util.Set;
            
            /* JADX INFO: loaded from: classes.dex */
            public class c<T> implements Set<T> {
                protected final a a;
                protected T[][] b;
                protected int c;
                protected int d;
                protected int e;

                public c() {
                    this(null, 8);
                }

                public c(a aVar, int i) {
                    this.c = 0;
                    this.d = (int) Math.floor(12.0d);
                    this.e = 8;
                    this.a = aVar == null ? m.a : aVar;
                    this.b = d(16);
                    this.e = i;
                }

                /* JADX WARN: Multi-variable type inference failed */
                protected T a(Object obj) {
                    return obj;
                }

                @Override // java.util.Set, java.util.Collection
                public final boolean add(T t) {
                    return f(t) == t;
                }

                @Override // java.util.Set, java.util.Collection
                public final boolean addAll(Collection<? extends T> collection) {
                    boolean z = false;
                    for (T t : collection) {
                        if (f(t) != t) {
                            z = true;
                        }
                    }
                    return z;
                }

                public final boolean b(T t) {
                    if (t == null) {
                        return false;
                    }
                    T[] tArr = this.b[e(t)];
                    T t2 = null;
                    if (tArr != null) {
                        for (T t3 : tArr) {
                            if (t3 == null) {
                                break;
                            }
                            if (this.a.E(t3, t)) {
                                t2 = t3;
                                break;
                            }
                        }
                    }
                    return t2 != null;
                }

                protected T[] c(int i) {
                    return (T[]) new Object[i];
                }

                @Override // java.util.Set, java.util.Collection
                public final void clear() {
                    this.b = d(16);
                    this.c = 0;
                    this.d = (int) Math.floor(12.0d);
                }

                @Override // java.util.Set, java.util.Collection
                public final boolean contains(Object obj) {
                    return b(a(obj));
                }

                @Override // java.util.Set, java.util.Collection
                public final boolean containsAll(Collection<?> collection) {
                    if (!(collection instanceof c)) {
                        Iterator<?> it = collection.iterator();
                        while (it.hasNext()) {
                            if (!b(a(it.next()))) {
                                return false;
                            }
                        }
                        return true;
                    }
                    for (T[] tArr : ((c) collection).b) {
                        if (tArr != null) {
                            for (T t : tArr) {
                                if (t == null) {
                                    break;
                                }
                                if (!b(a(t))) {
                                    return false;
                                }
                            }
                        }
                    }
                    return true;
                }

                protected T[][] d(int i) {
                    return (T[][]) new Object[i][];
                }

                protected final int e(T t) {
                    return this.a.F(t) & (this.b.length - 1);
                }

                @Override // java.util.Set, java.util.Collection
                public final boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    if (!(obj instanceof c)) {
                        return false;
                    }
                    c cVar = (c) obj;
                    if (cVar.c != this.c) {
                        return false;
                    }
                    return containsAll(cVar);
                }

                public final T f(T t) {
                    T[] tArrC;
                    if (this.c > this.d) {
                        T[][] tArr = this.b;
                        int length = tArr.length * 2;
                        T[][] tArrD = d(length);
                        int[] iArr = new int[tArrD.length];
                        this.b = tArrD;
                        double d = length;
                        Double.isNaN(d);
                        Double.isNaN(d);
                        Double.isNaN(d);
                        this.d = (int) (d * 0.75d);
                        for (T[] tArr2 : tArr) {
                            if (tArr2 != null) {
                                for (T t2 : tArr2) {
                                    if (t2 == null) {
                                        break;
                                    }
                                    int iE = e(t2);
                                    int i = iArr[iE];
                                    if (i == 0) {
                                        tArrC = c(this.e);
                                        tArrD[iE] = tArrC;
                                    } else {
                                        tArrC = tArrD[iE];
                                        if (i == tArrC.length) {
                                            tArrC = (T[]) Arrays.copyOf(tArrC, tArrC.length * 2);
                                            tArrD[iE] = tArrC;
                                        }
                                    }
                                    tArrC[i] = t2;
                                    iArr[iE] = iArr[iE] + 1;
                                }
                            }
                        }
                    }
                    int iE2 = e(t);
                    T[] tArr3 = this.b[iE2];
                    if (tArr3 == null) {
                        T[] tArrC2 = c(this.e);
                        tArrC2[0] = t;
                        this.b[iE2] = tArrC2;
                    } else {
                        for (int i2 = 0; i2 < tArr3.length; i2++) {
                            T t3 = tArr3[i2];
                            if (t3 == null) {
                                tArr3[i2] = t;
                            } else {
                                if (this.a.E(t3, t)) {
                                    return t3;
                                }
                            }
                        }
                        int length2 = tArr3.length;
                        Object[] objArrCopyOf = Arrays.copyOf(tArr3, tArr3.length * 2);
                        ((T[][]) this.b)[iE2] = objArrCopyOf;
                        objArrCopyOf[length2] = t;
                    }
                    this.c++;
                    return t;
                }

                public final boolean g(T t) {
                    T t2;
                    if (t == null) {
                        return false;
                    }
                    T[] tArr = this.b[e(t)];
                    if (tArr == null) {
                        return false;
                    }
                    for (int i = 0; i < tArr.length && (t2 = tArr[i]) != null; i++) {
                        if (this.a.E(t2, t)) {
                            System.arraycopy(tArr, i + 1, tArr, i, (tArr.length - i) - 1);
                            tArr[tArr.length - 1] = null;
                            this.c--;
                            return true;
                        }
                    }
                    return false;
                }

                @Override // java.util.Set, java.util.Collection
                public final int hashCode() {
                    int i = 0;
                    for (T[] tArr : this.b) {
                        if (tArr != null) {
                            for (T t : tArr) {
                                if (t == null) {
                                    break;
                                }
                                i = l.i(i, this.a.F(t));
                            }
                        }
                    }
                    return l.c(i, this.c);
                }

                @Override // java.util.Set, java.util.Collection
                public final boolean isEmpty() {
                    return this.c == 0;
                }

                @Override // java.util.Set, java.util.Collection, java.lang.Iterable
                public final Iterator<T> iterator() {
                    return new b(this, toArray());
                }

                @Override // java.util.Set, java.util.Collection
                public final boolean remove(Object obj) {
                    return g(a(obj));
                }

                @Override // java.util.Set, java.util.Collection
                public final boolean removeAll(Collection<?> collection) {
                    Iterator<?> it = collection.iterator();
                    boolean zG = false;
                    while (it.hasNext()) {
                        zG |= g(a(it.next()));
                    }
                    return zG;
                }

                @Override // java.util.Set, java.util.Collection
                public final boolean retainAll(Collection<?> collection) {
                    int i = 0;
                    for (T[] tArr : this.b) {
                        if (tArr != null) {
                            int i2 = 0;
                            int i3 = 0;
                            while (i2 < tArr.length && tArr[i2] != null) {
                                if (collection.contains(tArr[i2])) {
                                    if (i2 != i3) {
                                        tArr[i3] = tArr[i2];
                                    }
                                    i3++;
                                    i++;
                                }
                                i2++;
                            }
                            i += i3;
                            while (i3 < i2) {
                                tArr[i3] = null;
                                i3++;
                            }
                        }
                    }
                    boolean z = i != this.c;
                    this.c = i;
                    return z;
                }

                @Override // java.util.Set, java.util.Collection
                public final int size() {
                    return this.c;
                }

                @Override // java.util.Set, java.util.Collection
                public final T[] toArray() {
                    T[] tArrC = c(this.c);
                    int i = 0;
                    for (T[] tArr : this.b) {
                        if (tArr != null) {
                            int length = tArr.length;
                            int i2 = 0;
                            while (i2 < length) {
                                T t = tArr[i2];
                                if (t == null) {
                                    break;
                                }
                                tArrC[i] = t;
                                i2++;
                                i++;
                            }
                        }
                    }
                    return tArrC;
                }

                @Override // java.util.Set, java.util.Collection
                public final <U> U[] toArray(U[] uArr) {
                    int length = uArr.length;
                    int i = this.c;
                    if (length < i) {
                        uArr = (U[]) Arrays.copyOf(uArr, i);
                    }
                    int i2 = 0;
                    for (T[] tArr : this.b) {
                        if (tArr != null) {
                            int length2 = tArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                T t = tArr[i3];
                                if (t == null) {
                                    break;
                                }
                                uArr[i2] = t;
                                i3++;
                                i2++;
                            }
                        }
                    }
                    return uArr;
                }

                public final String toString() {
                    if (this.c == 0) {
                        return "{}";
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append('{');
                    boolean z = true;
                    for (T[] tArr : this.b) {
                        if (tArr != null) {
                            for (T t : tArr) {
                                if (t == null) {
                                    break;
                                }
                                if (z) {
                                    z = false;
                                } else {
                                    sb.append(", ");
                                }
                                sb.append(t.toString());
                            }
                        }
                    }
                    sb.append('}');
                    return sb.toString();
                }
            }
