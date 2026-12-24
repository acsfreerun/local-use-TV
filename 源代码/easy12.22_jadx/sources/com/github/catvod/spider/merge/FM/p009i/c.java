            package com.github.catvod.spider.merge.FM.p009i;

            import com.google.gson.Gson;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class c {

                @SerializedName("code")
                private Integer a;

                @SerializedName("message")
                private String b;

                @SerializedName("data")
                private a c;

                public static c b(String str) {
                    return (c) new Gson().fromJson(str, c.class);
                }

                public final a a() {
                    a aVar = this.c;
                    return aVar == null ? new a() : aVar;
                }
            }
