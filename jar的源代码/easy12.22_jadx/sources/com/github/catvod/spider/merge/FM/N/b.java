            package com.github.catvod.spider.merge.FM.N;

            import com.github.catvod.spider.merge.FM.O.f;
            import com.github.catvod.spider.merge.FM.O.i;
            import com.github.catvod.spider.merge.FM.O.j;
            import com.github.catvod.spider.merge.FM.O.k;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class b {
                private int a;
                private boolean b;
                private boolean c;
                private boolean d;
                private byte e;
                private String f;
                private f h = null;
                private com.github.catvod.spider.merge.FM.O.b[] g = new com.github.catvod.spider.merge.FM.O.b[3];

                public b() {
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        com.github.catvod.spider.merge.FM.O.b[] bVarArr = this.g;
                        if (i2 >= bVarArr.length) {
                            break;
                        }
                        bVarArr[i2] = null;
                        i2++;
                    }
                    this.b = false;
                    this.c = true;
                    this.f = null;
                    this.d = false;
                    this.a = 1;
                    this.e = (byte) 0;
                    f fVar = this.h;
                    if (fVar != null) {
                        fVar.h();
                    }
                    while (true) {
                        com.github.catvod.spider.merge.FM.O.b[] bVarArr2 = this.g;
                        if (i >= bVarArr2.length) {
                            return;
                        }
                        if (bVarArr2[i] != null) {
                            bVarArr2[i].h();
                        }
                        i++;
                    }
                }

                public final void a() {
                    com.github.catvod.spider.merge.FM.O.b[] bVarArr;
                    if (this.d) {
                        if (this.f != null) {
                            this.b = true;
                            return;
                        }
                        if (this.a == 3) {
                            float f = 0.0f;
                            int i = 0;
                            int i2 = 0;
                            while (true) {
                                bVarArr = this.g;
                                if (i >= bVarArr.length) {
                                    break;
                                }
                                float fD = bVarArr[i].d();
                                if (fD > f) {
                                    i2 = i;
                                    f = fD;
                                }
                                i++;
                            }
                            if (f > 0.2f) {
                                this.f = bVarArr[i2].c();
                            }
                        }
                    }
                }

                public final String b() {
                    return this.f;
                }

                public final void c(byte[] bArr, int i) {
                    String str;
                    if (this.b) {
                        return;
                    }
                    if (i > 0) {
                        this.d = true;
                    }
                    int i2 = 0;
                    if (this.c) {
                        this.c = false;
                        if (i > 3) {
                            int i3 = bArr[0] & 255;
                            int i4 = bArr[1] & 255;
                            int i5 = bArr[2] & 255;
                            int i6 = bArr[3] & 255;
                            if (i3 == 0) {
                                if (i4 == 0 && i5 == 254 && i6 == 255) {
                                    str = a.x;
                                } else if (i4 == 0 && i5 == 255 && i6 == 254) {
                                    str = a.B;
                                }
                                this.f = str;
                            } else if (i3 != 239) {
                                if (i3 == 254) {
                                    if (i4 == 255 && i5 == 0 && i6 == 0) {
                                        str = a.A;
                                    } else if (i4 == 255) {
                                        str = a.v;
                                    }
                                    this.f = str;
                                } else if (i3 == 255) {
                                    if (i4 == 254 && i5 == 0 && i6 == 0) {
                                        str = a.y;
                                    } else if (i4 == 254) {
                                        str = a.w;
                                    }
                                    this.f = str;
                                }
                            } else if (i4 == 187 && i5 == 191) {
                                str = a.u;
                                this.f = str;
                            }
                            if (this.f != null) {
                                this.b = true;
                                return;
                            }
                        }
                    }
                    int i7 = 0 + i;
                    for (int i8 = 0; i8 < i7; i8++) {
                        int i9 = bArr[i8] & 255;
                        if ((i9 & 128) == 0 || i9 == 160) {
                            if (this.a == 1 && (i9 == 27 || (i9 == 123 && this.e == 126))) {
                                this.a = 2;
                            }
                            this.e = bArr[i8];
                        } else if (this.a != 3) {
                            this.a = 3;
                            if (this.h != null) {
                                this.h = null;
                            }
                            com.github.catvod.spider.merge.FM.O.b[] bVarArr = this.g;
                            if (bVarArr[0] == null) {
                                bVarArr[0] = new j();
                            }
                            com.github.catvod.spider.merge.FM.O.b[] bVarArr2 = this.g;
                            if (bVarArr2[1] == null) {
                                bVarArr2[1] = new k();
                            }
                            com.github.catvod.spider.merge.FM.O.b[] bVarArr3 = this.g;
                            if (bVarArr3[2] == null) {
                                bVarArr3[2] = new i();
                            }
                        }
                    }
                    int i10 = this.a;
                    if (i10 == 2) {
                        if (this.h == null) {
                            this.h = new f();
                        }
                        if (this.h.f(bArr, i) == 2) {
                            this.b = true;
                            this.f = this.h.c();
                            return;
                        }
                        return;
                    }
                    if (i10 != 3) {
                        return;
                    }
                    while (true) {
                        com.github.catvod.spider.merge.FM.O.b[] bVarArr4 = this.g;
                        if (i2 >= bVarArr4.length) {
                            return;
                        }
                        if (bVarArr4[i2].f(bArr, i) == 2) {
                            this.b = true;
                            this.f = this.g[i2].c();
                            return;
                        }
                        i2++;
                    }
                }
            }
