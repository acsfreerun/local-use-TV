            package com.github.catvod.spider.merge.p034i;

            import android.text.TextUtils;
            import com.github.catvod.spider.merge.A.l;
            import com.github.catvod.spider.merge.p027b.k;
            import com.github.catvod.spider.merge.p038m.I;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class a implements Comparable<a> {

                @SerializedName("fid")
                private String a;

                @SerializedName("file_name")
                private String b;

                @SerializedName("pdir_fid")
                private String c;

                @SerializedName("category")
                private int d;

                @SerializedName("file_type")
                private int e;

                @SerializedName("size")
                private double f;

                @SerializedName("format_type")
                private String g;

                @SerializedName("dir")
                private boolean h;

                @SerializedName("file")
                private boolean i;

                @SerializedName("updated_at")
                private String j;

                @SerializedName("share_fid_token")
                private String k;
                private String l;

                public final int a() {
                    return this.d;
                }

                public final String b() {
                    return this.a;
                }

                public final String c() {
                    StringBuilder sb = new StringBuilder();
                    String firstFiveOrDefault = l.getFirstFiveOrDefault(i().replaceAll("\\{[^{}]*\\}|\\[[^\\[\\]]*\\]|\\([^()]*\\)|（[^（）]*）", ""));
                    if (!TextUtils.isEmpty(firstFiveOrDefault)) {
                        sb.append("[");
                        sb.append(firstFiveOrDefault);
                        sb.append("]");
                    }
                    if (TextUtils.isEmpty(i())) {
                        sb.append(l.format(this.b, ""));
                    } else {
                        sb.append(l.format(this.b, e()));
                    }
                    return sb.toString();
                }

                public final String cc() {
                    return this.b;
                }

                @Override // java.lang.Comparable
                public final int compareTo(a aVar) {
                    return c().compareTo(aVar.c());
                }

                public final String d() {
                    return TextUtils.isEmpty(this.k) ? "" : this.k;
                }

                public final String e() {
                    if (this.f == 0.0d) {
                        return "";
                    }
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("[");
                    sbA.append(I.e(this.f));
                    sbA.append("]");
                    return sbA.toString();
                }

                public final boolean f() {
                    return this.h;
                }

                public final boolean g() {
                    return this.i;
                }

                public final void h(String str) {
                    this.l = str;
                }

                public final String i() {
                    return TextUtils.isEmpty(this.l) ? "" : this.l;
                }

                public final String toString() {
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("Item{fid='");
                    k.c(sbA, this.a, '\'', ", fileName='");
                    k.c(sbA, this.b, '\'', ", pfid='");
                    k.c(sbA, this.c, '\'', ", category=");
                    sbA.append(this.d);
                    sbA.append(", fileType=");
                    sbA.append(this.e);
                    sbA.append(", size=");
                    sbA.append(this.f);
                    sbA.append(", formatType='");
                    k.c(sbA, this.g, '\'', ", isDir=");
                    sbA.append(this.h);
                    sbA.append(", isFile=");
                    sbA.append(this.i);
                    sbA.append(", updatedAt=");
                    sbA.append(this.j);
                    sbA.append('}');
                    return sbA.toString();
                }
            }
