            package com.github.catvod.spider.merge.FM.p002b;

            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.merge.FM.p001a.a;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class v {
                public static String a(String str, Object[] objArr, StringBuilder sb) {
                    sb.append(String.format(str, objArr));
                    return sb.toString();
                }

                public static String b(StringBuilder sb, String str, String str2) {
                    sb.append(str);
                    sb.append(str2);
                    return sb.toString();
                }

                public static void c(byte[] bArr, byte[] bArr2, StringBuilder sb, Exception exc) {
                    sb.append(a.b(bArr, bArr2));
                    sb.append(exc);
                    SpiderDebug.log(sb.toString());
                }
            }
