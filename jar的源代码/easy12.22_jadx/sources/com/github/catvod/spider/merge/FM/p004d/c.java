            package com.github.catvod.spider.merge.FM.p004d;

            import android.text.TextUtils;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class c {

                @SerializedName("redirectUri")
                private String a;

                public final String a() {
                    return (TextUtils.isEmpty(this.a) ? "" : this.a).split("code=")[1];
                }
            }
