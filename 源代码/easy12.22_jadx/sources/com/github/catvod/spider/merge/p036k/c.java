            package com.github.catvod.spider.merge.p036k;

            import android.text.TextUtils;
            import com.github.catvod.spider.merge.p027b.h;
            import java.io.IOException;
            import java.util.Map;
            import okhttp3.FormBody;
            import okhttp3.MediaType;
            import okhttp3.OkHttpClient;
            import okhttp3.Request;
            import okhttp3.RequestBody;
            import okhttp3.Response;
            
            /* JADX INFO: loaded from: classes.dex */
            final class c {
                private final Map<String, String> a;
                private final Map<String, String> b;
                private final String c;
                private final String d;
                private Request e;
                private String f;
                private Object g;

                private c(String str, String str2, String str3, Map map, Map map2) {
                    RequestBody requestBodyBuild;
                    this.f = str2;
                    this.d = str3;
                    this.c = str;
                    this.b = map;
                    this.a = map2;
                    Request.Builder builder = new Request.Builder();
                    if (str.equals("GET") && map != null) {
                        this.f = h.b(new StringBuilder(), this.f, "?");
                        for (String str4 : map.keySet()) {
                            this.f = this.f.concat(str4 + "=" + this.b.get(str4) + "&");
                        }
                        String strSubstring = this.f;
                        if (strSubstring != null && strSubstring.length() > 1) {
                            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                        }
                        this.f = strSubstring;
                    }
                    if (this.c.equals("POST")) {
                        if (TextUtils.isEmpty(this.d)) {
                            FormBody.Builder builder2 = new FormBody.Builder();
                            Map<String, String> map3 = this.b;
                            if (map3 != null) {
                                for (String str5 : map3.keySet()) {
                                    builder2.add(str5, this.b.get(str5));
                                }
                            }
                            requestBodyBuild = builder2.build();
                        } else {
                            requestBodyBuild = RequestBody.create(MediaType.get("application/json; charset=utf-8"), this.d);
                        }
                        builder.post(requestBodyBuild);
                    }
                    Map<String, String> map4 = this.a;
                    if (map4 != null) {
                        for (String str6 : map4.keySet()) {
                            builder.addHeader(str6, this.a.get(str6));
                        }
                    }
                    Object obj = this.g;
                    if (obj != null) {
                        builder.tag(obj);
                    }
                    this.e = builder.url(this.f).build();
                }

                c(String str, String str2, Map map) {
                    this("POST", str, str2, null, map);
                }

                c(String str, String str2, Map<String, String> map, Map<String, String> map2) {
                    this(str, str2, null, map, map2);
                }

                c(String str, Map map, Map map2, Map map3) {
                    this("GET", str, null, map, map2);
                }

                public final d a(OkHttpClient okHttpClient) {
                    Response response = null;
                    try {
                        Response responseExecute = okHttpClient.newCall(this.e).execute();
                        response = responseExecute;
                        d dVar = new d(responseExecute.code(), responseExecute.body().string(), responseExecute.headers().toMultimap());
                        if (response != null) {
                            response.close();
                        }
                        return dVar;
                    } catch (IOException e) {
                        if (response != null) {
                            response.close();
                        }
                        return new d();
                    }
                }

                public final c b() {
                    this.g = "";
                    return this;
                }
            }
