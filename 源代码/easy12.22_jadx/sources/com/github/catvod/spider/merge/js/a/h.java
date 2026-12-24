            package com.github.catvod.spider.merge.js.a;

            import com.google.gson.annotations.SerializedName;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public class h {

                @SerializedName("url")
                private String a;

                @SerializedName("name")
                private String b;

                @SerializedName("lang")
                private String c;

                @SerializedName("format")
                private String d;

                @SerializedName("flag")
                private Integer e;

                private h() {
                }

                public final void a(String str) {
                    String str2;
                    List list = com.github.catvod.spider.merge.js.k.b.a;
                    str.getClass();
                    switch (str) {
                        case "ass":
                        case "ssa":
                            str2 = "text/x-ssa";
                            break;
                        case "vtt":
                            str2 = "text/vtt";
                            break;
                        case "xml":
                        case "dfxp":
                        case "ttml":
                            str2 = "application/ttml+xml";
                            break;
                        default:
                            str2 = "application/x-subrip";
                            break;
                    }
                    this.d = str2;
                }

                public final void b(String str) {
                    this.b = str;
                }

                public final void c(String str) {
                    this.a = str;
                }
            }
