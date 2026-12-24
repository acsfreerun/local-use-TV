            package com.github.catvod.spider.merge.p034i;

            import com.google.gson.Gson;
            import com.google.gson.annotations.SerializedName;
            import java.util.Collections;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class b {

                @SerializedName("data")
                private a a;

                @SerializedName("metadata")
                private C0010b b;

                public static class a {

                    @SerializedName("list")
                    private List<com.github.catvod.spider.merge.p034i.a> a;

                    public final List<com.github.catvod.spider.merge.p034i.a> a() {
                        List<com.github.catvod.spider.merge.p034i.a> list = this.a;
                        return list == null ? Collections.emptyList() : list;
                    }

                    public final String toString() {
                        StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("Data{items=");
                        sbA.append(this.a);
                        sbA.append('}');
                        return sbA.toString();
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.i.b$b, reason: collision with other inner class name */
                public static class C0010b {

                    @SerializedName("_total")
                    private int a;

                    @SerializedName("_size")
                    private int b;

                    @SerializedName("_page")
                    private int c;

                    public final boolean a() {
                        return Math.ceil((double) (this.a / this.b)) > ((double) this.c);
                    }

                    public final String toString() {
                        StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("Meta{total=");
                        sbA.append(this.a);
                        sbA.append(", size=");
                        sbA.append(this.b);
                        sbA.append(", currentPage=");
                        sbA.append(this.c);
                        sbA.append('}');
                        return sbA.toString();
                    }
                }

                public static b c(String str) {
                    return (b) new Gson().fromJson(str, b.class);
                }

                public final a a() {
                    return this.a;
                }

                public final C0010b b() {
                    return this.b;
                }

                public final String toString() {
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("Resp{data=");
                    sbA.append(this.a);
                    sbA.append('}');
                    return sbA.toString();
                }
            }
