            package com.github.catvod.spider.merge.FM.p004d;

            import android.text.TextUtils;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class l {

                @SerializedName("domain_id")
                private String a;

                @SerializedName("drive_id")
                private String b;

                @SerializedName("file_id")
                private String c;

                @SerializedName("code")
                private String d;

                @SerializedName("message")
                private String e;

                public final String a() {
                    return TextUtils.isEmpty(this.c) ? "" : this.c;
                }
            }
