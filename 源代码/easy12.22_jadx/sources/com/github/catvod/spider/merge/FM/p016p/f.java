            package com.github.catvod.spider.merge.FM.p016p;

            import java.util.Map;
            import java.util.concurrent.TimeUnit;
            import javax.net.ssl.X509TrustManager;
            import okhttp3.Call;
            import okhttp3.OkHttpClient;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class f {
                public static final String a = "GET";
                public static final String b = "POST";
                private static final Object c = new Object();
                private static OkHttpClient d = null;

                public static void a(Object obj) {
                    OkHttpClient okHttpClientB = b();
                    if (okHttpClientB == null || obj == null) {
                        return;
                    }
                    for (Call call : okHttpClientB.dispatcher().queuedCalls()) {
                        if (obj.equals(call.request().tag())) {
                            call.cancel();
                        }
                    }
                    for (Call call2 : okHttpClientB.dispatcher().runningCalls()) {
                        if (obj.equals(call2.request().tag())) {
                            call2.cancel();
                        }
                    }
                }

                public static OkHttpClient b() {
                    OkHttpClient okHttpClient;
                    synchronized (c) {
                        if (d == null) {
                            OkHttpClient.Builder builder = new OkHttpClient.Builder();
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            OkHttpClient.Builder builderRetryOnConnectionFailure = builder.readTimeout(15L, timeUnit).writeTimeout(15L, timeUnit).connectTimeout(15L, timeUnit).retryOnConnectionFailure(true);
                            X509TrustManager x509TrustManager = h.d;
                            d = builderRetryOnConnectionFailure.sslSocketFactory(new h(x509TrustManager), x509TrustManager).build();
                        }
                        okHttpClient = d;
                    }
                    return okHttpClient;
                }

                public static void c(OkHttpClient okHttpClient, String str, Map map, c cVar) {
                    new d(a, str, (Map<String, String>) null, (Map<String, String>) map, cVar).a(okHttpClient);
                }

                public static void d(OkHttpClient okHttpClient, String str, Map<String, String> map, Map<String, String> map2, c cVar) {
                    new d(b, str, map, map2, cVar).a(okHttpClient);
                }

                public static void e(OkHttpClient okHttpClient, String str, String str2, Map<String, String> map, c cVar) {
                    new d(b, str, str2, map, cVar).a(okHttpClient);
                }

                public static String f(String str, Map<String, String> map) {
                    return g(b(), str, null, map, null);
                }

                public static String g(OkHttpClient okHttpClient, String str, String str2, Map map, Map map2) {
                    e eVar = new e(map2);
                    d dVar = new d(a, str, (Map<String, String>) null, (Map<String, String>) map, eVar);
                    dVar.b(str2);
                    dVar.a(okHttpClient);
                    return eVar.getResult();
                }
            }
