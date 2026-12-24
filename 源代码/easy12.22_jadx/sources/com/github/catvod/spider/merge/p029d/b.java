            package com.github.catvod.spider.merge.p029d;

            import com.github.catvod.spider.merge.p038m.k;
            import com.google.gson.Gson;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class b {

                @SerializedName("user")
                private l a;

                @SerializedName("oauth")
                private h b;

                @SerializedName("drive")
                private f c;

                @SerializedName("signature")
                private String d;

                public final f a() {
                    f fVar = this.c;
                    return fVar == null ? new f() : fVar;
                }

                public final h b() {
                    h hVar = this.b;
                    return hVar == null ? new h() : hVar;
                }

                public final l c() {
                    l lVar = this.a;
                    return lVar == null ? new l() : lVar;
                }

                public final void d() {
                    k.c(k.b("/aliyun.txt"), toString());
                }

                public final void e(f fVar) {
                    this.c = fVar;
                    d();
                }

                public final void f(h hVar) {
                    this.b = hVar;
                    d();
                }

                public final void g(l lVar) {
                    this.a = lVar;
                    d();
                }

                public final String toString() {
                    return new Gson().toJson(this);
                }
            }
