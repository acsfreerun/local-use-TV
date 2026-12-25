            package com.github.catvod.spider.merge.js.c;

            import android.text.TextUtils;
            import com.github.catvod.spider.merge.js.a.g;
            import com.github.catvod.spider.merge.js.a.k;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public class b {

                @SerializedName("name")
                private String a;

                @SerializedName("url")
                private String b;

                @SerializedName("icon")
                private String c;

                @SerializedName("copy")
                private String d;

                @SerializedName("version")
                private String e;

                private b() {
                }

                public final String a() {
                    return TextUtils.isEmpty(this.d) ? "" : this.d;
                }

                public final void b(String str) {
                    this.b = str;
                }

                public final k c() {
                    k kVar = new k();
                    kVar.f("");
                    kVar.g(TextUtils.isEmpty(this.a) ? "" : this.a);
                    kVar.h(TextUtils.isEmpty(this.c) ? "" : this.c);
                    kVar.k(TextUtils.isEmpty(this.e) ? "" : this.e);
                    g gVar = new g();
                    gVar.b("rect");
                    gVar.a(1.0f);
                    kVar.l(gVar);
                    kVar.a(TextUtils.isEmpty(this.b) ? "" : this.b);
                    return kVar;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof b)) {
                        return false;
                    }
                    b bVar = (b) obj;
                    return (TextUtils.isEmpty(this.b) ? "" : this.b).equals(TextUtils.isEmpty(bVar.b) ? "" : bVar.b);
                }
            }
