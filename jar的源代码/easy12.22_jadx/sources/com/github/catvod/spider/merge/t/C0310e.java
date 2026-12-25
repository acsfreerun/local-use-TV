            package com.github.catvod.spider.merge.t;

            import java.nio.CharBuffer;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.t.e, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0310e {
                public static h a(String str) {
                    C0311f.a aVar = new C0311f.a(str.length());
                    CharBuffer charBufferAllocate = CharBuffer.allocate(str.length());
                    charBufferAllocate.put(str);
                    charBufferAllocate.flip();
                    aVar.a(charBufferAllocate);
                    C0311f c0311fD = aVar.d();
                    int iA = g.a(c0311fD.d());
                    if (iA == 0) {
                        int iF = c0311fD.f();
                        int iG = c0311fD.g();
                        byte[] bArrB = c0311fD.b();
                        c0311fD.a();
                        return new h.c(iF, iG, bArrB);
                    }
                    if (iA == 1) {
                        int iF2 = c0311fD.f();
                        int iG2 = c0311fD.g();
                        char[] cArrC = c0311fD.c();
                        c0311fD.a();
                        return new h.a(iF2, iG2, cArrC);
                    }
                    if (iA != 2) {
                        throw new UnsupportedOperationException("Not reached");
                    }
                    int iF3 = c0311fD.f();
                    int iG3 = c0311fD.g();
                    int[] iArrE = c0311fD.e();
                    c0311fD.a();
                    return new h.b(iF3, iG3, iArrE);
                }
            }
