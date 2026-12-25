            package com.github.catvod.spider.merge.C0.S;

            import com.github.catvod.spider.merge.C0.N.a;
            import java.io.Serializable;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class l<A, B> implements Serializable {
                public final A c;
                public final B d;

                public l(A a, B b) {
                    this.c = a;
                    this.d = b;
                }

                public final boolean equals(Object obj) {
                    boolean zEquals;
                    boolean zEquals2;
                    if (obj == this) {
                        return true;
                    }
                    if (!(obj instanceof l)) {
                        return false;
                    }
                    l lVar = (l) obj;
                    A a = this.c;
                    A a2 = lVar.c;
                    if (a == null) {
                        zEquals = a2 == null;
                    } else {
                        zEquals = a.equals(a2);
                    }
                    if (zEquals) {
                        B b = this.d;
                        B b2 = lVar.d;
                        if (b == null) {
                            zEquals2 = b2 == null;
                        } else {
                            zEquals2 = b.equals(b2);
                        }
                        if (zEquals2) {
                            return true;
                        }
                    }
                    return false;
                }

                public final int hashCode() {
                    return a.b(a.p(a.p(0, this.c), this.d), 2);
                }

                public final String toString() {
                    return String.format("(%s, %s)", this.c, this.d);
                }
            }
