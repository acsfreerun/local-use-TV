            package com.github.catvod.spider.merge.FM.p004d;

            import android.text.TextUtils;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class h {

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
                    StringBuilder sb = new StringBuilder();
                    sb.append(TextUtils.isEmpty(this.a) ? "" : this.a);
                    sb.append(" ");
                    sb.append(TextUtils.isEmpty(this.b) ? "" : this.b);
                    return sb.toString();
                }

                public final String c() {
                    return TextUtils.isEmpty(this.c) ? "" : this.c;
                }
            }
