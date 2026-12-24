            package com.github.catvod.spider.merge.p033h;

            import android.text.TextUtils;
            import com.github.catvod.spider.merge.A.l;
            import com.github.catvod.spider.merge.p027b.k;
            import com.github.catvod.spider.merge.p038m.I;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class a implements Comparable<a> {

                @SerializedName("FileId")
                private String a;

                @SerializedName("FileName")
                private String b;

                @SerializedName("Type")
                private int c;

                @SerializedName("Size")
                private long d;

                @SerializedName("ContentType")
                private String e;

                @SerializedName("S3KeyFlag")
                private String f;

                @SerializedName("CreateAt")
                private String g;

                @SerializedName("UpdateAt")
                private String h;

                @SerializedName("Etag")
                private String i;

                @SerializedName("DownloadUrl")
                private String j;

                @SerializedName("Status")
                private int k;

                @SerializedName("ParentFileId")
                private int l;

                @SerializedName("Category")
                private int m;

                @SerializedName("PunishFlag")
                private int n;

                @SerializedName("StorageNode")
                private String o;

                @SerializedName("PreviewType")
                private String p;

                @SerializedName("pfName")
                private int q;

                public final String a() {
                    return this.i;
                }

                public final String b() {
                    if (TextUtils.isEmpty(this.a)) {
                        this.a = "0";
                    }
                    return this.a;
                }

                public final String c() {
                    return l.format(this.b, "");
                }

                @Override // java.lang.Comparable
                public final int compareTo(a aVar) {
                    return this.b.compareTo(aVar.b);
                }

                public final String d() {
                    return this.f;
                }

                public final long e() {
                    return this.d;
                }

                public final String f() {
                    if (this.d == 0) {
                        return "";
                    }
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("[");
                    sbA.append(I.e(this.d));
                    sbA.append("]");
                    return sbA.toString();
                }

                public final boolean g() {
                    return this.m == 2;
                }

                public final String getDownloadUrl() {
                    return this.j;
                }

                public final boolean h() {
                    return this.m == 0;
                }

                public final String toString() {
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("Item{FileId='");
                    k.c(sbA, this.a, '\'', ", FileName='");
                    k.c(sbA, this.b, '\'', ", Type=");
                    sbA.append(this.c);
                    sbA.append(", Size=");
                    sbA.append(this.d);
                    sbA.append(", ContentType='");
                    k.c(sbA, this.e, '\'', ", S3KeyFlag='");
                    k.c(sbA, this.f, '\'', ", CreateAt='");
                    k.c(sbA, this.g, '\'', ", UpdateAt='");
                    k.c(sbA, this.h, '\'', ", Etag='");
                    k.c(sbA, this.i, '\'', ", DownloadUrl='");
                    k.c(sbA, this.j, '\'', ", Status=");
                    sbA.append(this.k);
                    sbA.append(", ParentFileId=");
                    sbA.append(this.l);
                    sbA.append(", Category=");
                    sbA.append(this.m);
                    sbA.append(", PunishFlag=");
                    sbA.append(this.n);
                    sbA.append(", StorageNode='");
                    k.c(sbA, this.o, '\'', ", PreviewType=");
                    sbA.append(this.q);
                    sbA.append('}');
                    return sbA.toString();
                }
            }
