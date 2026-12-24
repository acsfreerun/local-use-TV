            package com.github.catvod.spider.merge.p032g;

            import com.google.gson.annotations.SerializedName;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class b {

                @SerializedName("fileListAO")
                private a a;

                public static class a {

                    @SerializedName("folderList")
                    private List<com.github.catvod.spider.merge.p032g.a> a;

                    @SerializedName("fileList")
                    private List<com.github.catvod.spider.merge.p032g.a> b;

                    public final List<com.github.catvod.spider.merge.p032g.a> a() {
                        this.a.addAll(this.b);
                        return this.a;
                    }

                    public final String toString() {
                        StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("Data{folderList=");
                        sbA.append(this.a);
                        sbA.append(", fileList=");
                        sbA.append(this.b);
                        sbA.append('}');
                        return sbA.toString();
                    }
                }

                public final a a() {
                    return this.a;
                }
            }
