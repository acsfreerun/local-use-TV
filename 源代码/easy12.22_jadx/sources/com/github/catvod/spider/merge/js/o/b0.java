            package com.github.catvod.spider.merge.js.o;

            import java.util.Objects;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class b0 {
                public final int a;
                public final int b;
                public final int c;

                public b0(int i, int i2, int i3) {
                    this.a = i;
                    this.b = i2;
                    this.c = i3;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj != null && b0.class == obj.getClass()) {
                        b0 b0Var = (b0) obj;
                        if (this.a == b0Var.a && this.b == b0Var.b && this.c == b0Var.c) {
                            return true;
                        }
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c));
                }

                public final String toString() {
                    StringBuilder sbB = com.github.catvod.spider.merge.js.n.j.b();
                    sbB.append(this.b);
                    sbB.append(',');
                    sbB.append(this.c);
                    sbB.append(':');
                    sbB.append(this.a);
                    return com.github.catvod.spider.merge.js.n.j.l(sbB);
                }
            }
