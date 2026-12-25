            package com.github.catvod.spider.merge.js.d;

            import android.net.Uri;
            import com.github.catvod.net.Net;
            import com.google.gson.Gson;
            import com.google.gson.JsonObject;
            import com.google.gson.annotations.SerializedName;
            import java.util.ArrayList;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public class a {

                @SerializedName("name")
                private String a;

                @SerializedName("url")
                private String b;
                public List c;
                public List d;
                public Uri e;

                private a() {
                }

                public final List a(Net net) {
                    List listA = this.d;
                    if (listA == null) {
                        String str = net.get(d() + "/api/post?item=itv_traffic", 3000);
                        Gson gson = new Gson();
                        JsonObject jsonObject = (JsonObject) gson.fromJson(str, JsonObject.class);
                        if (jsonObject == null || !jsonObject.has("data")) {
                            throw new IllegalArgumentException("直播回應缺少 data");
                        }
                        listA = ((b) gson.fromJson(jsonObject, b.class)).a();
                    }
                    this.d = listA;
                    return listA;
                }

                public final String b() {
                    return this.a == null ? "" : this.a;
                }

                public final String c(String str, String str2) {
                    StringBuilder sb = new StringBuilder("http://");
                    Uri uri = this.e;
                    if (uri == null) {
                        uri = Uri.parse(d());
                    }
                    this.e = uri;
                    sb.append(uri.getHost());
                    sb.append(":");
                    sb.append(str);
                    sb.append("/");
                    sb.append(str2.replace(":/", ""));
                    return sb.toString();
                }

                public final String d() {
                    return this.b == null ? "" : this.b;
                }

                public final List e() {
                    List arrayList = this.c;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    this.c = arrayList;
                    return arrayList;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof a) {
                        return d().equals(((a) obj).d());
                    }
                    return false;
                }

                public final void f(String str) {
                    this.b = str;
                }
            }
