            package com.github.catvod.spider.merge.js.f;

            import android.net.Uri;
            import android.text.TextUtils;
            import com.github.catvod.spider.merge.js.a.k;
            import com.github.catvod.spider.merge.js.k.b;
            import com.google.gson.annotations.SerializedName;
            import com.thegrizzlylabs.sardineandroid.DavResource;
            import com.thegrizzlylabs.sardineandroid.impl.OkHttpSardine;
            
            /* JADX INFO: loaded from: classes.dex */
            public class a {

                @SerializedName("name")
                private String a;

                @SerializedName("server")
                private String b;

                @SerializedName("user")
                private String c;

                @SerializedName("pass")
                private String d;

                @SerializedName("path")
                private String e;
                public transient OkHttpSardine f;

                private a() {
                }

                public final String a() {
                    return (TextUtils.isEmpty(this.b) ? "" : this.b).replace(c(), "");
                }

                public final String b() {
                    return TextUtils.isEmpty(this.a) ? "" : this.a;
                }

                public final String c() {
                    return TextUtils.isEmpty(this.e) ? "" : this.e;
                }

                public final OkHttpSardine d() {
                    if (this.f == null) {
                        OkHttpSardine okHttpSardine = new OkHttpSardine();
                        this.f = okHttpSardine;
                        okHttpSardine.setCredentials(TextUtils.isEmpty(this.c) ? "" : this.c, TextUtils.isEmpty(this.d) ? "" : this.d);
                        String path = Uri.parse(TextUtils.isEmpty(this.b) ? "" : this.b).getPath();
                        this.e = TextUtils.isEmpty(path) ? "" : path;
                    }
                    return this.f;
                }

                public final void e(String str) {
                    this.a = str;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof a) {
                        return b().equals(((a) obj).b());
                    }
                    return false;
                }

                public final k f(DavResource davResource, String str) {
                    k kVar = new k();
                    kVar.f(b() + davResource.getPath());
                    kVar.g(davResource.getName());
                    kVar.h(str);
                    kVar.k(b.b((double) davResource.getContentLength().longValue()));
                    kVar.m(davResource.isDirectory() ? "folder" : "file");
                    return kVar;
                }
            }
