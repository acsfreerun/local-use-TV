            package com.github.catvod.spider.merge.p029d;

            import android.text.TextUtils;
            import com.github.catvod.spider.merge.p026a.a;
            import com.google.gson.Gson;
            import com.google.gson.annotations.SerializedName;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class k {

                @SerializedName("share_id")
                private String a;

                @SerializedName("share_token")
                private String b;

                @SerializedName("expire_time")
                private String c;

                @SerializedName("expires_in")
                private int d;

                @SerializedName("creator_id")
                private String e;

                @SerializedName("creator_name")
                private String f;

                @SerializedName("creator_phone")
                private String g;

                @SerializedName("expiration")
                private String h;

                @SerializedName("updated_at")
                private String i;

                @SerializedName("vip")
                private String j;

                @SerializedName("avatar")
                private String k;

                @SerializedName("share_name")
                private String l;

                @SerializedName("display_name")
                private String m;

                @SerializedName("share_title")
                private String n;

                @SerializedName("has_pwd")
                private boolean o;

                @SerializedName("file_infos")
                private List<g> p;

                @SerializedName("time")
                private long q;

                public static k d(String str) {
                    return (k) new Gson().fromJson(str, k.class);
                }

                public final boolean a(String str) {
                    return (TextUtils.isEmpty(this.a) ? "" : this.a).equals(str) && System.currentTimeMillis() <= this.q;
                }

                public final String b() {
                    return TextUtils.isEmpty(this.l) ? "" : this.l;
                }

                public final String c() {
                    return TextUtils.isEmpty(this.b) ? "" : this.b;
                }

                public final k e(String str) {
                    this.a = str;
                    return this;
                }

                public final k f() {
                    this.q = System.currentTimeMillis() + 3600000;
                    return this;
                }

                public final String toString() {
                    StringBuilder sbA = a.a("{share_id='");
                    com.github.catvod.spider.merge.p027b.k.c(sbA, this.a, '\'', ", share_token='");
                    com.github.catvod.spider.merge.p027b.k.c(sbA, this.b, '\'', ", expireTime='");
                    com.github.catvod.spider.merge.p027b.k.c(sbA, this.c, '\'', ", expiresIn=");
                    sbA.append(this.d);
                    sbA.append(", creatorId='");
                    com.github.catvod.spider.merge.p027b.k.c(sbA, this.e, '\'', ", creatorName='");
                    com.github.catvod.spider.merge.p027b.k.c(sbA, this.f, '\'', ", creatorPhone='");
                    com.github.catvod.spider.merge.p027b.k.c(sbA, this.g, '\'', ", expiration='");
                    com.github.catvod.spider.merge.p027b.k.c(sbA, this.h, '\'', ", updatedAt='");
                    com.github.catvod.spider.merge.p027b.k.c(sbA, this.i, '\'', ", vip='");
                    com.github.catvod.spider.merge.p027b.k.c(sbA, this.j, '\'', ", avatar='");
                    com.github.catvod.spider.merge.p027b.k.c(sbA, this.k, '\'', ", shareName='");
                    com.github.catvod.spider.merge.p027b.k.c(sbA, this.l, '\'', ", displayName='");
                    com.github.catvod.spider.merge.p027b.k.c(sbA, this.m, '\'', ", shareTitle='");
                    com.github.catvod.spider.merge.p027b.k.c(sbA, this.n, '\'', ", hasPwd=");
                    sbA.append(this.o);
                    sbA.append(", fileInfos=");
                    sbA.append(this.p);
                    sbA.append(", time=");
                    sbA.append(this.q);
                    sbA.append('}');
                    return sbA.toString();
                }
            }
