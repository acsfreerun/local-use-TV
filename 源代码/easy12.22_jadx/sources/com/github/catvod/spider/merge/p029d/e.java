            package com.github.catvod.spider.merge.p029d;

            import android.text.TextUtils;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class e {

                @SerializedName("url")
                private String a;

                @SerializedName("file_id")
                private String b;

                @SerializedName("expiration")
                private String c;

                public final String a() {
                    return TextUtils.isEmpty(this.a) ? "" : this.a;
                }
            }
