            package com.github.catvod.spider.merge.J;

            import javax.net.ssl.HostnameVerifier;
            import javax.net.ssl.SSLSession;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class j implements HostnameVerifier {
                public static final /* synthetic */ j a = new j(0);
                public static final /* synthetic */ j b = new j(1);

                public /* synthetic */ j(int i) {
                }

                @Override // javax.net.ssl.HostnameVerifier
                public final boolean verify(String str, SSLSession sSLSession) {
                    return true;
                }
            }
