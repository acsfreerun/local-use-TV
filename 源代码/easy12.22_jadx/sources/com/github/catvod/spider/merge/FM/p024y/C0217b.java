            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.l;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.y.b, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public class C0217b {
                public final AbstractC0228m a;
                public final int b;
                public X c;
                public int d;
                public final l0 e;

                public C0217b(C0217b c0217b, AbstractC0228m abstractC0228m, X x, l0 l0Var) {
                    this.a = abstractC0228m;
                    this.b = c0217b.b;
                    this.c = x;
                    this.e = l0Var;
                    this.d = c0217b.d;
                }

                public C0217b(AbstractC0228m abstractC0228m, int i, X x, l0 l0Var) {
                    this.a = abstractC0228m;
                    this.b = i;
                    this.c = x;
                    this.e = l0Var;
                }

                public boolean a(C0217b c0217b) {
                    X x;
                    X x2;
                    if (this == c0217b) {
                        return true;
                    }
                    return c0217b != null && this.a.b == c0217b.a.b && this.b == c0217b.b && ((x = this.c) == (x2 = c0217b.c) || (x != null && x.equals(x2))) && this.e.equals(c0217b.e) && c() == c0217b.c();
                }

                public final int b() {
                    return this.d & (-1073741825);
                }

                public final boolean c() {
                    return (this.d & 1073741824) != 0;
                }

                public final boolean equals(Object obj) {
                    if (obj instanceof C0217b) {
                        return a((C0217b) obj);
                    }
                    return false;
                }

                public int hashCode() {
                    return l.c(l.j(l.j(l.i(l.i(7, this.a.b), this.b), this.c), this.e), 4);
                }

                public final String toString() {
                    StringBuilder sb = new StringBuilder();
                    sb.append('(');
                    sb.append(this.a);
                    sb.append(",");
                    sb.append(this.b);
                    if (this.c != null) {
                        sb.append(",[");
                        sb.append(this.c.toString());
                        sb.append("]");
                    }
                    l0 l0Var = this.e;
                    if (l0Var != null && l0Var != l0.a) {
                        sb.append(",");
                        sb.append(this.e);
                    }
                    if (b() > 0) {
                        sb.append(",up=");
                        sb.append(b());
                    }
                    sb.append(')');
                    return sb.toString();
                }
            }
