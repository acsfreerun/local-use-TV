            package com.github.catvod.spider.merge.FM.p009i;

            import com.google.gson.annotations.SerializedName;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class a {

                @SerializedName("Next")
                private String a;

                @SerializedName("Len")
                private int b;

                @SerializedName("IsFirst")
                private Boolean c;

                @SerializedName("Expired")
                private Boolean d;

                @SerializedName("InfoList")
                private List<b> e;

                public final List<b> a() {
                    return this.e;
                }

                public final int b() {
                    return this.b;
                }

                public final String c() {
                    return this.a;
                }

                public final String toString() {
                    return "Data{Next='" + this.a + "', Len=" + this.b + ", IsFirst=" + this.c + ", Expired=" + this.d + ", InfoList=" + this.e + '}';
                }
            }
