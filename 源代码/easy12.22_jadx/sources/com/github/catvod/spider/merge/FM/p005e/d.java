            package com.github.catvod.spider.merge.FM.p005e;

            import android.text.TextUtils;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class d {

                @SerializedName("username")
                private String a;

                @SerializedName("password")
                private String b;

                public final String a() {
                    return TextUtils.isEmpty(this.b) ? "" : this.b;
                }

                public final String b() {
                    return TextUtils.isEmpty(this.a) ? "" : this.a;
                }
            }
