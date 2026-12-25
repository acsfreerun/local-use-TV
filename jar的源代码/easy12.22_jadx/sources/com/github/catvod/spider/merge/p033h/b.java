            package com.github.catvod.spider.merge.p033h;

            import com.google.gson.annotations.SerializedName;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class b {

                @SerializedName("data")
                private a a;

                @SerializedName("message")
                private String b;

                public static class a {

                    @SerializedName("InfoList")
                    private List<com.github.catvod.spider.merge.p033h.a> a;

                    @SerializedName("Next")
                    private String b;

                    public final List<com.github.catvod.spider.merge.p033h.a> a() {
                        return this.a;
                    }

                    public final String b() {
                        return this.b;
                    }

                    public final String toString() {
                        StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("Data{InfoList=");
                        sbA.append(this.a);
                        sbA.append(", Next='");
                        sbA.append(this.b);
                        sbA.append('\'');
                        sbA.append('}');
                        return sbA.toString();
                    }
                }

                public final a a() {
                    return this.a;
                }

                public final String b() {
                    return this.b;
                }

                public final String toString() {
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("Resp{data=");
                    sbA.append(this.a);
                    sbA.append(", message='");
                    sbA.append(this.b);
                    sbA.append('\'');
                    sbA.append('}');
                    return sbA.toString();
                }
            }
