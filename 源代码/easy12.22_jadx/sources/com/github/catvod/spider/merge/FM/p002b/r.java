            package com.github.catvod.spider.merge.FM.p002b;

            import com.github.catvod.spider.merge.FM.K.h;
            import com.github.catvod.spider.merge.FM.M.C0164g;
            import com.github.catvod.spider.merge.FM.p001a.a;
            import java.util.Iterator;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class r {
                public static String a(byte[] bArr, byte[] bArr2, C0164g c0164g, StringBuilder sb) {
                    sb.append(c0164g.a(a.b(bArr, bArr2)));
                    return sb.toString();
                }

                public static String b(byte[] bArr, byte[] bArr2, StringBuilder sb, String str) {
                    sb.append(a.b(bArr, bArr2));
                    sb.append(str);
                    return sb.toString();
                }

                public static Iterator c(byte[] bArr, byte[] bArr2, h hVar) {
                    return hVar.o0(a.b(bArr, bArr2)).iterator();
                }

                public static /* synthetic */ boolean d(Object obj, Object obj2) {
                    return obj == obj2 || (obj != null && obj.equals(obj2));
                }
            }
