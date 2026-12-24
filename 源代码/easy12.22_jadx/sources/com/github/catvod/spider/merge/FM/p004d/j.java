            package com.github.catvod.spider.merge.FM.p004d;

            import android.text.TextUtils;
            import com.github.catvod.spider.merge.FM.p003c.h;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class j {

                @SerializedName("template_id")
                private String a;

                @SerializedName("language")
                private String b;

                @SerializedName("status")
                private String c;

                @SerializedName("url")
                private String d;

                public final h a() {
                    h hVar = new h();
                    hVar.d(TextUtils.isEmpty(this.d) ? "" : this.d);
                    hVar.c(TextUtils.isEmpty(this.b) ? "" : this.b);
                    hVar.b(TextUtils.isEmpty(this.b) ? "" : this.b);
                    return hVar.a("vtt");
                }

                public final String b() {
                    return TextUtils.isEmpty(this.a) ? "" : this.a;
                }

                public final String c() {
                    return TextUtils.isEmpty(this.d) ? "" : this.d;
                }
            }
