            package com.github.catvod.spider.merge.FM.p023x;

            import com.github.catvod.spider.merge.FM.A.n;
            import java.nio.CharBuffer;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.x.e, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0209e implements F {
                public static final C0209e a = new C0209e();

                public static l b(String str) {
                    C0210f c0210f = new C0210f(str.length());
                    CharBuffer charBufferAllocate = CharBuffer.allocate(str.length());
                    charBufferAllocate.put(str);
                    charBufferAllocate.flip();
                    c0210f.a(charBufferAllocate);
                    C0212h c0212hD = c0210f.d();
                    int iA = C0211g.a(c0212hD.d());
                    if (iA == 0) {
                        int iF = c0212hD.f();
                        int iG = c0212hD.g();
                        byte[] bArrB = c0212hD.b();
                        c0212hD.a();
                        return new C0215k(iF, iG, bArrB);
                    }
                    if (iA == 1) {
                        int iF2 = c0212hD.f();
                        int iG2 = c0212hD.g();
                        char[] cArrC = c0212hD.c();
                        c0212hD.a();
                        return new C0213i(iF2, iG2, cArrC);
                    }
                    if (iA != 2) {
                        throw new UnsupportedOperationException("Not reached");
                    }
                    int iF3 = c0212hD.f();
                    int iG3 = c0212hD.g();
                    int[] iArrE = c0212hD.e();
                    c0212hD.a();
                    return new C0214j(iF3, iG3, iArrE);
                }

                public E a(n nVar, int i, String str, int i2, int i3, int i4, int i5, int i6) {
                    m mVar = new m(nVar, i, i2, i3, i4);
                    mVar.b = i5;
                    mVar.c = i6;
                    if (str != null) {
                        mVar.f = str;
                    }
                    return mVar;
                }
            }
