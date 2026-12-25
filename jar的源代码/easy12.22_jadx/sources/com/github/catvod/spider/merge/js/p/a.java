            package com.github.catvod.spider.merge.js.p;

            import java.io.IOException;
            import java.io.StringReader;
            import java.io.UncheckedIOException;
            import java.util.Arrays;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class a implements AutoCloseable {
                public static final com.github.catvod.spider.merge.js.n.e k = new com.github.catvod.spider.merge.js.n.e(new com.github.catvod.spider.merge.js.n.c(3));
                public static final com.github.catvod.spider.merge.js.n.e l = new com.github.catvod.spider.merge.js.n.e(new com.github.catvod.spider.merge.js.n.c(4));
                public String[] a;
                public StringReader b;
                public char[] c;
                public int d;
                public int e;
                public int f;
                public int g;
                public int h;
                public boolean i;
                public com.github.catvod.spider.merge.js.n.a j;

                public a(StringReader stringReader) {
                    this.f = 0;
                    this.h = -1;
                    this.j = null;
                    this.b = stringReader;
                    this.c = (char[]) l.c();
                    this.a = (String[]) k.c();
                    b();
                }

                public a(String str) {
                    this(new StringReader(str));
                }

                public static String c(char[] cArr, String[] strArr, int i, int i2) {
                    if (i2 > 12) {
                        return new String(cArr, i, i2);
                    }
                    if (i2 < 1) {
                        return "";
                    }
                    int i3 = i2 + i;
                    int i4 = 0;
                    int i5 = 0;
                    for (int i6 = i; i6 < i3; i6++) {
                        i5 = (i5 * 31) + cArr[i6];
                    }
                    int i7 = i5 & 511;
                    String str = strArr[i7];
                    if (str != null && i2 == str.length()) {
                        int i8 = i;
                        int i9 = i2;
                        while (true) {
                            int i10 = i9 - 1;
                            if (i9 == 0) {
                                return str;
                            }
                            int i11 = i8 + 1;
                            int i12 = i4 + 1;
                            if (cArr[i8] == str.charAt(i4)) {
                                i8 = i11;
                                i9 = i10;
                                i4 = i12;
                            }
                        }
                    }
                    String str2 = new String(cArr, i, i2);
                    strArr[i7] = str2;
                    return str2;
                }

                public final void a() {
                    this.d++;
                }

                public final void b() {
                    int i;
                    if (this.i || (i = this.d) < this.f || this.h != -1) {
                        return;
                    }
                    this.g += i;
                    int i2 = this.e - i;
                    this.e = i2;
                    if (i2 > 0) {
                        char[] cArr = this.c;
                        System.arraycopy(cArr, i, cArr, 0, i2);
                    }
                    this.d = 0;
                    while (true) {
                        int i3 = this.e;
                        if (i3 >= 2048) {
                            break;
                        }
                        try {
                            StringReader stringReader = this.b;
                            char[] cArr2 = this.c;
                            int i4 = stringReader.read(cArr2, i3, cArr2.length - i3);
                            if (i4 == -1) {
                                this.i = true;
                                break;
                            } else if (i4 == 0) {
                                break;
                            } else {
                                this.e += i4;
                            }
                        } catch (IOException e) {
                            throw new UncheckedIOException(e);
                        }
                    }
                    this.f = Math.min(this.e, 1024);
                    if (this.j != null) {
                        for (int i5 = this.d; i5 < this.e; i5++) {
                            if (this.c[i5] == '\n') {
                                int i6 = this.g + 1 + i5;
                                com.github.catvod.spider.merge.js.n.a aVar = this.j;
                                int i7 = aVar.b;
                                if (i7 == 0 || i6 > aVar.a[i7 - 1]) {
                                    int i8 = i7 + 1;
                                    int[] iArrCopyOf = aVar.a;
                                    if (iArrCopyOf.length < i8) {
                                        int length = iArrCopyOf.length == 0 ? 16 : iArrCopyOf.length * 2;
                                        if (length >= i8) {
                                            i8 = length;
                                        }
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i8);
                                        aVar.a = iArrCopyOf;
                                    }
                                    int i9 = aVar.b;
                                    aVar.b = i9 + 1;
                                    iArrCopyOf[i9] = i6;
                                }
                            }
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.AutoCloseable
                public final void close() {
                    com.github.catvod.spider.merge.js.n.e eVar = k;
                    com.github.catvod.spider.merge.js.n.e eVar2 = l;
                    StringReader stringReader = this.b;
                    if (stringReader == null) {
                        return;
                    }
                    try {
                        stringReader.close();
                        this.b = null;
                        Arrays.fill(this.c, (char) 0);
                        eVar2.e(this.c);
                        this.c = null;
                        eVar.e(this.a);
                    } catch (IOException unused) {
                        this.b = null;
                        Arrays.fill(this.c, (char) 0);
                        eVar2.e(this.c);
                        this.c = null;
                        eVar.e(this.a);
                    } finally {
                        this.b = null;
                        Arrays.fill(this.c, (char) 0);
                        eVar2.e(this.c);
                        this.c = null;
                        eVar.e(this.a);
                        this.a = null;
                        this.j = null;
                    }
                }

                public final char d() {
                    b();
                    int i = this.d;
                    char c = i >= this.e ? (char) 65535 : this.c[i];
                    this.d = i + 1;
                    return c;
                }

                public final String e() {
                    b();
                    int i = this.d;
                    int i2 = this.e;
                    char[] cArr = this.c;
                    int i3 = i;
                    while (i3 < i2 && com.github.catvod.spider.merge.js.n.j.e(cArr[i3])) {
                        i3++;
                    }
                    this.d = i3;
                    return i3 > i ? c(this.c, this.a, i, i3 - i) : "";
                }

                public final String f(int i, int i2) {
                    this.d = i2;
                    return i2 > i ? c(this.c, this.a, i, i2 - i) : "";
                }

                public final String g(char c) {
                    int i;
                    b();
                    int i2 = this.d;
                    while (true) {
                        if (i2 >= this.e) {
                            i = -1;
                            break;
                        }
                        if (c == this.c[i2]) {
                            i = i2 - this.d;
                            break;
                        }
                        i2++;
                    }
                    if (i == -1) {
                        return i();
                    }
                    String strC = c(this.c, this.a, this.d, i);
                    this.d += i;
                    return strC;
                }

                public final String h(char c, char c2, char c3) {
                    b();
                    int i = this.d;
                    int i2 = this.e;
                    char[] cArr = this.c;
                    int i3 = i;
                    while (i3 < i2) {
                        char c4 = cArr[i3];
                        if (c4 == c || c4 == c2 || c4 == c3) {
                            break;
                        }
                        i3++;
                    }
                    return f(i, i3);
                }

                public final String i() {
                    b();
                    char[] cArr = this.c;
                    String[] strArr = this.a;
                    int i = this.d;
                    String strC = c(cArr, strArr, i, this.e - i);
                    this.d = this.e;
                    return strC;
                }

                public final char j() {
                    b();
                    int i = this.d;
                    if (i >= this.e) {
                        return (char) 65535;
                    }
                    return this.c[i];
                }

                public final boolean k() {
                    b();
                    return this.d >= this.e;
                }

                public final boolean l(String str) {
                    b();
                    b();
                    int length = str.length();
                    if (length <= this.e - this.d) {
                        for (int i = 0; i < length; i++) {
                            if (str.charAt(i) == this.c[this.d + i]) {
                            }
                        }
                        this.d = str.length() + this.d;
                        return true;
                    }
                    return false;
                }

                public final boolean m(String str) {
                    if (!q(str)) {
                        return false;
                    }
                    this.d = str.length() + this.d;
                    return true;
                }

                public final boolean n(char c) {
                    return !k() && this.c[this.d] == c;
                }

                public final boolean o(char... cArr) {
                    if (!k()) {
                        b();
                        char c = this.c[this.d];
                        for (char c2 : cArr) {
                            if (c2 == c) {
                                return true;
                            }
                        }
                    }
                    return false;
                }

                public final boolean p() {
                    if (k()) {
                        return false;
                    }
                    return com.github.catvod.spider.merge.js.n.j.e(this.c[this.d]);
                }

                public final boolean q(String str) {
                    b();
                    int length = str.length();
                    int i = this.e;
                    int i2 = this.d;
                    if (length > i - i2) {
                        return false;
                    }
                    for (int i3 = 0; i3 < str.length(); i3++) {
                        char cCharAt = str.charAt(i3);
                        char c = this.c[i2 + i3];
                        if (cCharAt != c && Character.toUpperCase(cCharAt) != Character.toUpperCase(c)) {
                            return false;
                        }
                    }
                    return true;
                }

                public final int r() {
                    return Math.min(this.d, this.e) + this.g;
                }

                public final String s() {
                    int i;
                    StringBuilder sb = new StringBuilder();
                    int iR = r();
                    com.github.catvod.spider.merge.js.n.a aVar = this.j;
                    int i2 = -1;
                    if (aVar == null) {
                        i = 1;
                    } else if (iR < 0) {
                        aVar.getClass();
                        i = -1;
                    } else {
                        int iBinarySearch = Arrays.binarySearch(aVar.a, 0, aVar.b, iR);
                        if (iBinarySearch < 0) {
                            iBinarySearch = (-iBinarySearch) - 2;
                        }
                        i = iBinarySearch + 2;
                    }
                    sb.append(i);
                    sb.append(":");
                    int iR2 = r();
                    com.github.catvod.spider.merge.js.n.a aVar2 = this.j;
                    if (aVar2 == null) {
                        i2 = iR2 + 1;
                    } else if (iR2 < 0) {
                        aVar2.getClass();
                    } else {
                        int iBinarySearch2 = Arrays.binarySearch(aVar2.a, 0, aVar2.b, iR2);
                        if (iBinarySearch2 < 0) {
                            iBinarySearch2 = (-iBinarySearch2) - 2;
                        }
                        if (iBinarySearch2 != -1) {
                            iR2 -= aVar2.a[iBinarySearch2];
                        }
                        i2 = iR2 + 1;
                    }
                    sb.append(i2);
                    return sb.toString();
                }

                public final void t() {
                    int i = this.h;
                    if (i == -1) {
                        throw new UncheckedIOException(new IOException("Mark invalid"));
                    }
                    this.d = i;
                    this.h = -1;
                }

                public final String toString() {
                    int i = this.e;
                    int i2 = this.d;
                    return i - i2 < 0 ? "" : new String(this.c, i2, i - i2);
                }

                public final void u() {
                    int i = this.d;
                    if (i < 1) {
                        throw new UncheckedIOException(new IOException("WTF: No buffer left to unconsume."));
                    }
                    this.d = i - 1;
                }
            }
