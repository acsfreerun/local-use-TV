            package com.github.catvod.spider.merge.p036k;

            import com.github.catvod.crawler.Spider;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            import java.util.concurrent.TimeUnit;
            import javax.net.ssl.HostnameVerifier;
            import javax.net.ssl.SSLSession;
            import okhttp3.Headers;
            import okhttp3.OkHttpClient;
            import okhttp3.Request;
            import okhttp3.Response;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class b {
                private OkHttpClient a;

                private static class a {
                    static volatile b a = new b();
                }

                public static OkHttpClient a() {
                    if (a.a.a != null) {
                        return a.a.a;
                    }
                    b bVar = a.a;
                    OkHttpClient.Builder builderDns = new OkHttpClient.Builder().addInterceptor(new e()).dns(Spider.safeDns());
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    OkHttpClient okHttpClientBuild = builderDns.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit).hostnameVerifier(new HostnameVerifier() { // from class: com.github.catvod.spider.merge.k.a
                        @Override // javax.net.ssl.HostnameVerifier
                        public final boolean verify(String str, SSLSession sSLSession) {
                            return true;
                        }
                    }).sslSocketFactory(new f(), f.d).build();
                    bVar.a = okHttpClientBuild;
                    return okHttpClientBuild;
                }

                public static h b(String str, byte[] bArr, HashMap map) {
                    return new g("POST", str, bArr, map).a(a());
                }

                public static String b(String str, Map<String, String> map) {
                    String str2;
                    Response responseExecute = null;
                    try {
                        responseExecute = e().newBuilder().followRedirects(false).followSslRedirects(false).build().newCall(new Request.Builder().url(str).headers(Headers.of(map)).build()).execute();
                        Map multimap = responseExecute.headers().toMultimap();
                        List list = (List) multimap.get("location");
                        if (list == null || list.isEmpty()) {
                            List list2 = (List) multimap.get("Location");
                            str2 = (list2 == null || list2.isEmpty()) ? null : (String) list2.get(0);
                        } else {
                            str2 = (String) list.get(0);
                        }
                        String str3 = str2;
                        responseExecute.close();
                        return str3;
                    } catch (Exception e) {
                        if (responseExecute == null) {
                            return null;
                        }
                        responseExecute.close();
                        return null;
                    }
                }

                public static Response c(String str) {
                    return a().newCall(new Request.Builder().url(str).build()).execute();
                }

                public static Response d(String str, Map<String, String> map) {
                    return a().newCall(new Request.Builder().url(str).headers(Headers.of(map)).build()).execute();
                }

                public static OkHttpClient e() {
                    return a().newBuilder().followRedirects(false).followSslRedirects(false).build();
                }

                public static d f(String str, String str2, Map<String, String> map) {
                    return new c(str, str2, map).a(a());
                }

                public static d g(String str, Map<String, String> map, Map<String, String> map2) {
                    return new c("POST", str, map, map2).a(a());
                }

                public static String h(String str, String str2) {
                    return f(str, str2, null).a();
                }

                public static String h(String str, String str2, Map<String, String> map) {
                    return f(str, str2, map).a();
                }

                public static String i(Map map) {
                    return new c("POST", "https://passport.aliyundrive.com/newlogin/qrcode/query.do?appName=aliyun_drive&fromSite=52&_bx-v=2.2.3", (Map<String, String>) map, (Map<String, String>) null).a(a()).a();
                }

                public static d j(OkHttpClient okHttpClient, String str, Map map, Map map2, Map map3) {
                    c cVar = new c(str, map, map2, map3);
                    cVar.b();
                    return cVar.a(okHttpClient);
                }

                public static String k(String str) {
                    return l(str, null);
                }

                public static String l(String str, Map<String, String> map) {
                    return str.startsWith("http") ? new c("GET", str, (Map<String, String>) null, map).a(a()).a() : "";
                }

                public static String m(String str, Map map, Map map2) {
                    return str.startsWith("http") ? new c("GET", str, (Map<String, String>) map, (Map<String, String>) map2).a(a()).a() : "";
                }

                public static d n(String str, Map<String, String> map) {
                    OkHttpClient okHttpClientA = a();
                    if (str.startsWith("http")) {
                        return new c("GET", str, (Map<String, String>) null, map).a(okHttpClientA);
                    }
                    return null;
                }

                public static String o(String str, Map<String, String> map) {
                    String string;
                    Response responseExecute = null;
                    try {
                        OkHttpClient okHttpClientBuild = e().newBuilder().followRedirects(false).followSslRedirects(false).build();
                        Request.Builder builderUrl = new Request.Builder().url(str);
                        if (map != null) {
                            for (Map.Entry<String, String> entry : map.entrySet()) {
                                String key = entry.getKey();
                                String value = entry.getValue();
                                if (key != null && value != null) {
                                    builderUrl.header(key, value);
                                }
                            }
                        }
                        responseExecute = okHttpClientBuild.newCall(builderUrl.build()).execute();
                        List<String> listHeaders = responseExecute.headers("Set-Cookie");
                        if (listHeaders == null || listHeaders.isEmpty()) {
                            string = "";
                        } else {
                            StringBuilder sb = new StringBuilder();
                            for (String str2 : listHeaders) {
                                int iIndexOf = str2.indexOf(";");
                                sb.append(iIndexOf > 0 ? str2.substring(0, iIndexOf) : str2);
                                sb.append("; ");
                            }
                            string = sb.toString();
                        }
                        String str3 = string;
                        responseExecute.close();
                        return str3;
                    } catch (Exception e) {
                        if (responseExecute == null) {
                            return "";
                        }
                        responseExecute.close();
                        return "";
                    }
                }

                public static String p(String str, Map map, Map map2) {
                    try {
                        Map<String, List<String>> mapC = new c("POST", str, (Map<String, String>) map, (Map<String, String>) map2).a(e()).c();
                        if (mapC == null) {
                            return null;
                        }
                        Object obj = mapC.get("location");
                        if (obj == null) {
                            obj = mapC.get("Location");
                        }
                        if (obj == null) {
                            return null;
                        }
                        if (obj instanceof List) {
                            List list = (List) obj;
                            if (list.isEmpty() || (obj = list.get(0)) == null) {
                                return null;
                            }
                        }
                        return String.valueOf(obj);
                    } catch (Exception e) {
                        e.printStackTrace();
                        return null;
                    }
                }
            }
