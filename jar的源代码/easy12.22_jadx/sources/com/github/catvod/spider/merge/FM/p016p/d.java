            package com.github.catvod.spider.merge.FM.p016p;

            import android.text.TextUtils;
            import com.github.catvod.spider.merge.FM.L.P;
            import java.io.IOException;
            import java.util.Map;
            import okhttp3.Call;
            import okhttp3.FormBody;
            import okhttp3.MediaType;
            import okhttp3.OkHttpClient;
            import okhttp3.Request;
            import okhttp3.RequestBody;
            import okhttp3.Response;
            
            /* JADX INFO: loaded from: classes.dex */
            final class d {
                private String a;
                private Object b;
                private final Map<String, String> c;
                private final Map<String, String> d;
                private final c e;
                private Request f;
                private Request.Builder g;

                d(String str, String str2, String str3, Map<String, String> map, c cVar) {
                    this(str, str2, str3, null, map, cVar);
                }

                /* JADX WARN: Code duplicated, block: B:13:0x003c  */
                private d(String str, String str2, String str3, Map<String, String> map, Map<String, String> map2, c cVar) {
                    byte b;
                    RequestBody requestBodyBuild;
                    this.b = null;
                    this.a = str2;
                    this.c = map;
                    this.d = map2;
                    this.e = cVar;
                    this.g = new Request.Builder();
                    int iHashCode = str.hashCode();
                    if (iHashCode != 70454) {
                        if (iHashCode == 2461856 && str.equals("POST")) {
                            b = 1;
                        } else {
                            b = -1;
                        }
                    } else if (str.equals("GET")) {
                        b = 0;
                    } else {
                        b = -1;
                    }
                    if (b != 0) {
                        if (b == 1) {
                            Request.Builder builder = this.g;
                            if (TextUtils.isEmpty(str3)) {
                                FormBody.Builder builder2 = new FormBody.Builder();
                                if (map != null) {
                                    for (String str4 : map.keySet()) {
                                        builder2.add(str4, this.c.get(str4));
                                    }
                                }
                                requestBodyBuild = builder2.build();
                            } else {
                                requestBodyBuild = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), str3);
                            }
                            builder.post(requestBodyBuild);
                        }
                    } else if (map != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(this.a);
                        this.a = P.a(new byte[]{37}, new byte[]{26, -65, 41, -57, 49, -9, -42, 31}, sb);
                        for (String str5 : map.keySet()) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(this.a);
                            sb2.append(str5);
                            sb2.append("=");
                            sb2.append(this.c.get(str5));
                            this.a = P.a(new byte[]{111}, new byte[]{73, 35, 62, -107, 3, 92, -39, 116}, sb2);
                        }
                        String str6 = this.a;
                        this.a = str6.substring(0, str6.length() - 1);
                    }
                    this.g.url(this.a);
                    Object obj = this.b;
                    if (obj != null) {
                        this.g.tag(obj);
                    }
                    Map<String, String> map3 = this.d;
                    if (map3 != null) {
                        for (String str7 : map3.keySet()) {
                            this.g.addHeader(str7, this.d.get(str7));
                        }
                    }
                    this.f = this.g.build();
                }

                d(String str, String str2, Map<String, String> map, Map<String, String> map2, c cVar) {
                    this(str, str2, null, map, map2, cVar);
                }

                final void a(OkHttpClient okHttpClient) {
                    Call callNewCall = okHttpClient.newCall(this.f);
                    try {
                        Response responseExecute = callNewCall.execute();
                        c cVar = this.e;
                        if (cVar != null) {
                            cVar.c(callNewCall, responseExecute);
                        }
                    } catch (IOException e) {
                        c cVar2 = this.e;
                        if (cVar2 != null) {
                            cVar2.onError(callNewCall, e);
                        }
                    }
                }

                public final void b(Object obj) {
                    this.b = obj;
                }
            }
