            package com.github.catvod.spider.merge.js.a;

            import com.google.gson.annotations.SerializedName;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public class b {

                @SerializedName("type_id")
                private String a;

                @SerializedName("type_name")
                private String b;

                @SerializedName("type_flag")
                private String c;

                @SerializedName("filters")
                private List<e> d;

                @SerializedName("land")
                private Integer e;

                @SerializedName("circle")
                private Integer f;

                @SerializedName("ratio")
                private Float g;

                private b() {
                }

                public final void a() {
                    this.f = 1;
                }

                public final void b(String str) {
                    this.c = str;
                }

                public final String c() {
                    return this.a == null ? "" : this.a;
                }

                public final void d(String str) {
                    this.a = str;
                }

                public final void e() {
                    this.e = 1;
                }

                public final void f(String str) {
                    this.b = str;
                }

                public final void g(float f) {
                    this.g = Float.valueOf(f);
                }
            }
