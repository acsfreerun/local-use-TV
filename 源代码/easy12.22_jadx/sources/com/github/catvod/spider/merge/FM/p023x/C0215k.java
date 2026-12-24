            package com.github.catvod.spider.merge.FM.p023x;

            import com.github.catvod.spider.merge.FM.A.j;
            import java.nio.charset.StandardCharsets;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.x.k, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final class C0215k extends l {
                private final byte[] c;

                C0215k(int i, int i2, byte[] bArr) {
                    super(i2);
                    this.c = bArr;
                }

                @Override // com.github.catvod.spider.merge.FM.p023x.InterfaceC0208d
                public final String e(j jVar) {
                    int iMin = Math.min(jVar.a, this.a);
                    return new String(this.c, iMin, Math.min((jVar.b - jVar.a) + 1, this.a - iMin), StandardCharsets.ISO_8859_1);
                }

                @Override // com.github.catvod.spider.merge.FM.p023x.s
                public final int h(int i) {
                    byte b;
                    int iSignum = Integer.signum(1);
                    if (iSignum == -1) {
                        int i2 = this.b + 1;
                        if (i2 < 0) {
                            return -1;
                        }
                        b = this.c[i2];
                    } else {
                        if (iSignum == 0) {
                            return 0;
                        }
                        if (iSignum != 1) {
                            throw new UnsupportedOperationException("Not reached");
                        }
                        int i3 = (this.b + 1) - 1;
                        if (i3 >= this.a) {
                            return -1;
                        }
                        b = this.c[i3];
                    }
                    return b & 255;
                }
            }
