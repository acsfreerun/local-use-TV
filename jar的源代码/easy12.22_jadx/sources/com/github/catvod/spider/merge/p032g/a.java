            package com.github.catvod.spider.merge.p032g;

            import com.github.catvod.spider.merge.A.l;
            import com.github.catvod.spider.merge.p027b.k;
            import com.github.catvod.spider.merge.p038m.I;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class a implements Comparable<a> {

                @SerializedName("createDate")
                private String a;

                @SerializedName("fileCata")
                private int b;

                @SerializedName("fileListSize")
                private int c;

                @SerializedName("id")
                private String d;

                @SerializedName("lastOpTime")
                private String e;

                @SerializedName("name")
                private String f;

                @SerializedName("parentId")
                private String g;

                @SerializedName("rev")
                private String h;

                @SerializedName("starLabel")
                private String i;

                @SerializedName("size")
                private double j;

                @SerializedName("mediaType")
                private int k = -1;

                public final String a() {
                    return this.d;
                }

                public final String b() {
                    return l.format(this.f, e());
                }

                public final boolean c() {
                    return this.k == 3;
                }

                @Override // java.lang.Comparable
                public final int compareTo(a aVar) {
                    return b().compareTo(aVar.b());
                }

                public final boolean d() {
                    return this.k == -1;
                }

                public final String e() {
                    if (this.j == 0.0d) {
                        return "";
                    }
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("[");
                    sbA.append(I.e(this.j));
                    sbA.append("]");
                    return sbA.toString();
                }

                public final String f() {
                    return this.f;
                }

                public final String toString() {
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("Item{createDate='");
                    k.c(sbA, this.a, '\'', ", fileCata=");
                    sbA.append(this.b);
                    sbA.append(", fileListSize=");
                    sbA.append(this.c);
                    sbA.append(", id='");
                    k.c(sbA, this.d, '\'', ", lastOpTime='");
                    k.c(sbA, this.e, '\'', ", name='");
                    k.c(sbA, this.f, '\'', ", parentId='");
                    k.c(sbA, this.g, '\'', ", rev='");
                    k.c(sbA, this.h, '\'', ", starLabel='");
                    k.c(sbA, this.i, '\'', ", mediaType='");
                    sbA.append(this.k);
                    sbA.append('\'');
                    sbA.append('}');
                    return sbA.toString();
                }
            }
