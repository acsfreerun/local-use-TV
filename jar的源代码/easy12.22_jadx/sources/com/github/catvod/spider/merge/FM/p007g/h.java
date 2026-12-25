            package com.github.catvod.spider.merge.FM.p007g;

            import com.google.gson.Gson;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class h {

                @SerializedName("code")
                private Integer a;

                @SerializedName("message")
                private String b;

                @SerializedName("data")
                private b c;

                public static h b(String str) {
                    return (h) new Gson().fromJson(str, h.class);
                }

                public final b a() {
                    b bVar = this.c;
                    return bVar == null ? new b() : bVar;
                }
            }
