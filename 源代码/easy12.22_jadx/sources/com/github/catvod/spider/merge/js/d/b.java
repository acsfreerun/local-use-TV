            package com.github.catvod.spider.merge.js.d;

            import com.google.gson.annotations.SerializedName;
            import java.util.Collections;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public class b {

                @SerializedName("data")
                private List<b> a;

                @SerializedName("id")
                private String b;

                @SerializedName("name")
                private String c;

                @SerializedName("playing")
                private String d;

                @SerializedName("port")
                private String e;

                @SerializedName("stat")
                private c f;

                public final List a() {
                    return this.a == null ? Collections.EMPTY_LIST : this.a;
                }

                public final String b() {
                    return this.b == null ? "" : this.b;
                }

                public final String c() {
                    return this.c == null ? "" : this.c;
                }

                public final String d() {
                    return this.d == null ? "" : this.d;
                }

                public final String e() {
                    return this.e == null ? "" : this.e;
                }

                public final c f() {
                    return this.f == null ? new c() : this.f;
                }
            }
