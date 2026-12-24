            package com.github.catvod.spider.merge.FM.p007g;

            import android.text.TextUtils;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class e {

                @SerializedName("cid")
                private String a;

                @SerializedName("part")
                private String b;

                public final String a() {
                    return TextUtils.isEmpty(this.a) ? "" : this.a;
                }

                public final String b() {
                    return TextUtils.isEmpty(this.b) ? "" : this.b.replace("#", "");
                }
            }
