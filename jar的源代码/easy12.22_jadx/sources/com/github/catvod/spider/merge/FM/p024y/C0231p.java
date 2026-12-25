            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.l;
            import com.github.catvod.spider.merge.FM.L.P;
            import java.util.Arrays;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.y.p, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0231p extends X {
                public final X[] c;
                public final int[] d;

                /* JADX WARN: Illegal instructions before constructor call */
                public C0231p(X[] xArr, int[] iArr) {
                    int i = 1;
                    for (X x : xArr) {
                        i = l.j(i, x);
                    }
                    for (int i2 : iArr) {
                        i = l.i(i, i2);
                    }
                    super(l.c(i, xArr.length * 2));
                    this.c = xArr;
                    this.d = iArr;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.X
                public final X c(int i) {
                    return this.c[i];
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.X
                public final int d(int i) {
                    return this.d[i];
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.X
                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0231p) || this.a != obj.hashCode()) {
                        return false;
                    }
                    C0231p c0231p = (C0231p) obj;
                    return Arrays.equals(this.d, c0231p.d) && Arrays.equals(this.c, c0231p.c);
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.X
                public final boolean f() {
                    return this.d[0] == Integer.MAX_VALUE;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.X
                public final int h() {
                    return this.d.length;
                }

                public final String toString() {
                    String string;
                    if (f()) {
                        return "[]";
                    }
                    StringBuilder sbB = P.b("[");
                    for (int i = 0; i < this.d.length; i++) {
                        if (i > 0) {
                            sbB.append(", ");
                        }
                        int[] iArr = this.d;
                        if (iArr[i] == Integer.MAX_VALUE) {
                            string = "$";
                        } else {
                            sbB.append(iArr[i]);
                            if (this.c[i] != null) {
                                sbB.append(' ');
                                string = this.c[i].toString();
                            } else {
                                string = "null";
                            }
                        }
                        sbB.append(string);
                    }
                    sbB.append("]");
                    return sbB.toString();
                }
            }
