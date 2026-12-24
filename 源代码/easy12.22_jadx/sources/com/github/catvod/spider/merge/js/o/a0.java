            package com.github.catvod.spider.merge.js.o;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class a0 {
                public static final a0 f = new a0();
                public final com.github.catvod.spider.merge.js.n.a a;
                public final int b;
                public final int c;
                public final int d;
                public final int e;

                public a0() {
                    this.a = d0.d;
                    this.b = -1;
                    this.c = -1;
                    this.d = -1;
                    this.e = -1;
                }

                public a0(com.github.catvod.spider.merge.js.n.a aVar, int i, int i2, int i3, int i4) {
                    this.a = aVar;
                    if (i < 0 || i2 < 0 || i3 < 0 || i4 < 0) {
                        throw new IllegalArgumentException("Attribute range positions must be non-negative");
                    }
                    this.b = i;
                    this.c = i2;
                    this.d = i3;
                    this.e = i4;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj != null && a0.class == obj.getClass()) {
                        a0 a0Var = (a0) obj;
                        if (this.b == a0Var.b && this.c == a0Var.c && this.d == a0Var.d && this.e == a0Var.e) {
                            return true;
                        }
                    }
                    return false;
                }

                public final int hashCode() {
                    return (((((this.b * 31) + this.c) * 31) + this.d) * 31) + this.e;
                }

                public final String toString() {
                    StringBuilder sbB = com.github.catvod.spider.merge.js.n.j.b();
                    com.github.catvod.spider.merge.js.n.a aVar = this.a;
                    int i = this.b;
                    sbB.append(i != -1 ? new d0(aVar, i, this.c) : d0.g);
                    sbB.append('=');
                    sbB.append(i != -1 ? new d0(aVar, this.d, this.e) : d0.g);
                    return com.github.catvod.spider.merge.js.n.j.l(sbB);
                }
            }
