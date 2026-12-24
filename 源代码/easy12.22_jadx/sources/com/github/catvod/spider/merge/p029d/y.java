            package com.github.catvod.spider.merge.p029d;

            import android.text.TextUtils;
            import com.google.gson.Gson;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class y {

                @SerializedName("token_type")
                private String a;

                @SerializedName("access_token")
                private String b;

                @SerializedName("refresh_token")
                private String c;

                @SerializedName("expires_in")
                private long d;

                @SerializedName("sub")
                private String f;

                @SerializedName("expires_end")
                private long k;

                public final String a() {
                    StringBuilder sb = new StringBuilder();
                    sb.append(TextUtils.isEmpty(this.a) ? "" : this.a);
                    sb.append(" ");
                    sb.append(TextUtils.isEmpty(this.b) ? "" : this.b);
                    return sb.toString();
                }

                public final String b() {
                    return TextUtils.isEmpty(this.c) ? "" : this.c;
                }

                public final long c() {
                    return this.d;
                }

                public final boolean d() {
                    return (TextUtils.isEmpty(this.a) || TextUtils.isEmpty(this.b)) ? false : true;
                }

                public final String e() {
                    return new Gson().toJson(this);
                }

                public final String f() {
                    return TextUtils.isEmpty(this.f) ? "" : this.f;
                }

                public final void k(String str) {
                    this.f = str;
                }

                public final void p(long j) {
                    this.k = j;
                }

                public final String toString() {
                    return "XunleiUser{tokenType='" + this.a + "', accessToken='" + this.b + "', refreshToken='" + this.c + "', expiresIn=" + this.d + ", sub='" + this.f + "', expiresEnd=" + this.k + '}';
                }
            }
