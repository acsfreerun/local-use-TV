            package com.github.catvod.spider.merge.js.o;

            import java.util.Arrays;
            import java.util.Objects;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class c0 {
                public com.github.catvod.spider.merge.js.n.a a = d0.d;
                public int b = -1;
                public int c = -1;
                public int d = -1;
                public int e = -1;
                public int[] f = d0.e;

                public final c0 a() {
                    c0 c0Var = new c0();
                    c0Var.a = this.a;
                    c0Var.b = this.b;
                    c0Var.c = this.c;
                    c0Var.d = this.d;
                    c0Var.e = this.e;
                    int[] iArr = this.f;
                    c0Var.f = iArr.length == 0 ? d0.e : (int[]) iArr.clone();
                    return c0Var;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj == null || c0.class != obj.getClass()) {
                        return false;
                    }
                    c0 c0Var = (c0) obj;
                    return this.b == c0Var.b && this.c == c0Var.c && this.d == c0Var.d && this.e == c0Var.e && Arrays.equals(this.f, c0Var.f);
                }

                public final int hashCode() {
                    return Arrays.hashCode(this.f) + (Objects.hash(Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.e)) * 31);
                }
            }
