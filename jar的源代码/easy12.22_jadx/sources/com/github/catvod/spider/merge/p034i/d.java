            package com.github.catvod.spider.merge.p034i;

            import android.text.TextUtils;
            import com.google.gson.Gson;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class d {

                @SerializedName("nickname")
                private String a;

                @SerializedName("member_type")
                private String b;

                @SerializedName("cookie")
                private String c;

                public d() {
                }

                public d(String str) {
                    this.c = str;
                }

                public static d e(String str) {
                    d dVar = (d) new Gson().fromJson(str, d.class);
                    return dVar == null ? new d() : dVar;
                }

                public final String a() {
                    return TextUtils.isEmpty(this.c) ? "" : this.c;
                }

                public final String b() {
                    return TextUtils.isEmpty(this.b) ? "" : this.b;
                }

                public final String c() {
                    return TextUtils.isEmpty(this.a) ? "" : this.a;
                }

                public final boolean d() {
                    return a().length() > 0 && b().length() > 0 && c().length() > 0;
                }

                public final void f(String str) {
                    this.c = str;
                }

                public final void g(String str) {
                    this.b = str;
                }

                public final void h(String str) {
                    this.a = str;
                }

                public final String toString() {
                    return new Gson().toJson(this);
                }
            }
