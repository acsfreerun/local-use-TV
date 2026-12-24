            package com.github.catvod.spider.merge.FM.O;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class h extends b {
                private int a;
                private int b;
                private byte c;
                private byte d;
                private b e = null;
                private b f = null;

                public h() {
                    h();
                }

                protected static boolean i(byte b) {
                    int i = b & 255;
                    return i == 234 || i == 237 || i == 239 || i == 243 || i == 245;
                }

                @Override // com.github.catvod.spider.merge.FM.O.b
                public final String c() {
                    int i = this.a - this.b;
                    if (i >= 5) {
                        return com.github.catvod.spider.merge.FM.N.a.t;
                    }
                    if (i <= -5) {
                        return com.github.catvod.spider.merge.FM.N.a.f;
                    }
                    float fD = this.e.d() - this.f.d();
                    if (fD > 0.01f) {
                        return com.github.catvod.spider.merge.FM.N.a.t;
                    }
                    if (fD >= -0.01f && i >= 0) {
                        return com.github.catvod.spider.merge.FM.N.a.t;
                    }
                    return com.github.catvod.spider.merge.FM.N.a.f;
                }

                @Override // com.github.catvod.spider.merge.FM.O.b
                public final float d() {
                    return 0.0f;
                }

                @Override // com.github.catvod.spider.merge.FM.O.b
                public final int e() {
                    return (this.e.e() == 3 && this.f.e() == 3) ? 3 : 1;
                }

                /* JADX WARN: Code duplicated, block: B:31:0x004d  */
                @Override // com.github.catvod.spider.merge.FM.O.b
                public final int f(byte[] bArr, int i) {
                    if (e() == 3) {
                        return 3;
                    }
                    int i2 = i + 0;
                    for (int i3 = 0; i3 < i2; i3++) {
                        byte b = bArr[i3];
                        byte b2 = this.d;
                        if (b == 32) {
                            if (b2 != 32) {
                                if (i(this.c)) {
                                    this.a++;
                                } else {
                                    int i4 = this.c & 255;
                                    if (i4 == 235 || i4 == 238 || i4 == 240 || i4 == 244) {
                                        this.b++;
                                    }
                                }
                            }
                        } else if (b2 == 32 && i(this.c) && b != 32) {
                            this.b++;
                        }
                        this.d = this.c;
                        this.c = b;
                    }
                    return 1;
                }

                @Override // com.github.catvod.spider.merge.FM.O.b
                public final void h() {
                    this.a = 0;
                    this.b = 0;
                    this.c = (byte) 32;
                    this.d = (byte) 32;
                }

                public final void j(b bVar, b bVar2) {
                    this.e = bVar;
                    this.f = bVar2;
                }
            }
