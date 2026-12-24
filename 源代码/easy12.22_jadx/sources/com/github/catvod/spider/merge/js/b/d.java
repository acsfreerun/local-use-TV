            package com.github.catvod.spider.merge.js.b;

            import android.text.TextUtils;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public class d {

                @SerializedName("path")
                private String a;

                @SerializedName("pass")
                private String b;

                public final String a() {
                    return TextUtils.isEmpty(this.b) ? "" : this.b;
                }

                public final String b() {
                    return TextUtils.isEmpty(this.a) ? "" : this.a;
                }
            }
