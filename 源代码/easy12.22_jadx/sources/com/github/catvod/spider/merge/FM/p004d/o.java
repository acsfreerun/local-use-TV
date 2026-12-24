            package com.github.catvod.spider.merge.FM.p004d;

            import android.text.TextUtils;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class o {

                @SerializedName("token_type")
                private String a;

                @SerializedName("access_token")
                private String b;

                @SerializedName("refresh_token")
                private String c;

                public final void a() {
                    this.c = "";
                    this.b = "";
                }

                public final String b() {
                    return TextUtils.isEmpty(this.b) ? "" : this.b;
                }

                public final String c() {
                    StringBuilder sb = new StringBuilder();
                    sb.append(TextUtils.isEmpty(this.a) ? "" : this.a);
                    sb.append(" ");
                    sb.append(b());
                    return sb.toString();
                }

                public final String d() {
                    return TextUtils.isEmpty(this.c) ? "" : this.c;
                }

                public final boolean e() {
                    return (TextUtils.isEmpty(this.a) ? "" : this.a).length() > 0 && b().length() > 0;
                }

                public final void f(String str) {
                    this.c = str;
                }
            }
