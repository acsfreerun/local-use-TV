            package com.github.catvod.spider.merge.js.a;

            import com.google.gson.annotations.SerializedName;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public class e {

                @SerializedName("key")
                private String a;

                @SerializedName("name")
                private String b;

                @SerializedName("init")
                private String c;

                @SerializedName("value")
                private List<j> d;

                private e() {
                }

                public final void a(String str) {
                    this.c = str;
                }

                public final void b(String str) {
                    this.a = str;
                }

                public final void c(String str) {
                    this.b = str;
                }

                public final void d(List list) {
                    this.d = list;
                }
            }
