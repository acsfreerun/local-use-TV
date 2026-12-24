            package com.github.catvod.spider.merge.p030e;

            import com.github.catvod.spider.merge.p026a.a;
            import com.github.catvod.spider.merge.p027b.k;
            import com.google.gson.Gson;
            import com.google.gson.annotations.SerializedName;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class b {

                @SerializedName("list")
                private List<a> a;

                @SerializedName("uk")
                private String b;

                @SerializedName("share_id")
                private String c;

                @SerializedName("errno")
                private int d;

                public static b e(String str) {
                    return (b) new Gson().fromJson(str, b.class);
                }

                public final int a() {
                    return this.d;
                }

                public final List<a> b() {
                    return this.a;
                }

                public final String c() {
                    return this.c;
                }

                public final String d() {
                    return this.b;
                }

                public final String toString() {
                    StringBuilder sbA = a.a("Resp{list=");
                    sbA.append(this.a);
                    sbA.append(", uk='");
                    k.c(sbA, this.b, '\'', ", shareId='");
                    k.c(sbA, this.c, '\'', ", errno=");
                    sbA.append(this.d);
                    sbA.append('}');
                    return sbA.toString();
                }
            }
