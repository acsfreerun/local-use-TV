            package com.github.catvod.spider.merge.FM.p025z;

            import com.github.catvod.spider.merge.FM.A.l;
            import com.github.catvod.spider.merge.FM.p024y.C0221f;
            import com.github.catvod.spider.merge.FM.p024y.D;
            import java.util.Arrays;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class e {
                public int a;
                public C0221f b;
                public e[] c;
                public boolean d;
                public int e;
                public D f;
                public boolean g;
                public d[] h;

                public e() {
                    this.a = -1;
                    this.b = new C0221f(true);
                    this.d = false;
                }

                public e(C0221f c0221f) {
                    this.a = -1;
                    new C0221f(true);
                    this.d = false;
                    this.b = c0221f;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof e) {
                        return this.b.equals(((e) obj).b);
                    }
                    return false;
                }

                public final int hashCode() {
                    return l.c(l.i(7, this.b.hashCode()), 1);
                }

                public final String toString() {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.a);
                    sb.append(":");
                    sb.append(this.b);
                    if (this.d) {
                        sb.append("=>");
                        d[] dVarArr = this.h;
                        if (dVarArr != null) {
                            sb.append(Arrays.toString(dVarArr));
                        } else {
                            sb.append(this.e);
                        }
                    }
                    return sb.toString();
                }
            }
