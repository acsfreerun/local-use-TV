            package com.github.catvod.spider.merge.js.b;

            import android.net.Uri;
            import android.text.TextUtils;
            import com.github.catvod.net.Net;
            import com.google.gson.annotations.SerializedName;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public class a {

                @SerializedName("params")
                private List<d> a;

                @SerializedName("login")
                private c b;

                @SerializedName("name")
                private String c;

                @SerializedName("server")
                private String d;

                @SerializedName("version")
                private int e;

                @SerializedName("path")
                private String f;

                @SerializedName("token")
                private String g;

                @SerializedName("search")
                private Boolean h;

                @SerializedName("hidden")
                private Boolean i;

                private a() {
                }

                public final void a(Net net) {
                    if (this.f == null) {
                        String path = Uri.parse(TextUtils.isEmpty(this.d) ? "" : this.d).getPath();
                        this.f = TextUtils.isEmpty(path) ? "" : path;
                    }
                    if (this.e == 0) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(d());
                        sb.append("/api/public/settings");
                        this.e = net.get(sb.toString()).contains("v2.") ? 2 : 3;
                    }
                }

                public final String b(String str) {
                    for (d dVar : this.a == null ? new ArrayList() : this.a) {
                        if (str.startsWith(dVar.b())) {
                            return dVar.a();
                        }
                    }
                    return "";
                }

                public final HashMap c() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    if (!(TextUtils.isEmpty(this.g) ? "" : this.g).isEmpty()) {
                        map.put("Authorization", this.g);
                    }
                    return map;
                }

                public final String d() {
                    return (TextUtils.isEmpty(this.d) ? "" : this.d).replace(g(), "");
                }

                public final c e() {
                    return this.b;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof a) {
                        return f().equals(((a) obj).f());
                    }
                    return false;
                }

                public final String f() {
                    return TextUtils.isEmpty(this.c) ? "" : this.c;
                }

                public final String g() {
                    return TextUtils.isEmpty(this.f) ? "" : this.f;
                }

                public final Boolean h() {
                    return Boolean.valueOf(this.i != null && this.i.booleanValue());
                }

                public final boolean i() {
                    return this.e == 3;
                }

                public final void j(String str) {
                    this.c = str;
                }

                public final Boolean k() {
                    return Boolean.valueOf(this.h == null || this.h.booleanValue());
                }

                public final void l(String str) {
                    this.g = str;
                }
            }
