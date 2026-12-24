            package com.github.catvod.spider.merge.p028c;

            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class d {

                @SerializedName("url")
                private String a;

                @SerializedName("name")
                private String b;

                @SerializedName("lang")
                private String c;

                @SerializedName("format")
                private String d;

                public final d a(String str) {
                    String str2;
                    switch (str) {
                        case "ass":
                        case "ssa":
                            str2 = "text/x-ssa";
                            break;
                        case "vtt":
                            str2 = "text/vtt";
                            break;
                        default:
                            str2 = "application/x-subrip";
                            break;
                    }
                    this.d = str2;
                    return this;
                }

                public final d b(String str) {
                    this.b = str;
                    return this;
                }

                public final d c(String str) {
                    this.a = str;
                    return this;
                }
            }
