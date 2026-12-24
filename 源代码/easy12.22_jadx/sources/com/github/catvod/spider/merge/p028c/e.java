            package com.github.catvod.spider.merge.p028c;

            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class e {

                @SerializedName("type_name")
                private String a;

                @SerializedName("vod_id")
                private String b;

                @SerializedName("vod_name")
                private String c;

                @SerializedName("vod_pic")
                private String d;

                @SerializedName("vod_remarks")
                private String e;

                @SerializedName("vod_year")
                private String f;

                @SerializedName("vod_area")
                private String g;

                @SerializedName("vod_actor")
                private String h;

                @SerializedName("vod_director")
                private String i;

                @SerializedName("vod_content")
                private String j;

                @SerializedName("vod_play_from")
                private String k;

                @SerializedName("vod_play_url")
                private String l;

                @SerializedName("vod_tag")
                private String m;

                @SerializedName("action")
                private String n;

                @SerializedName("style")
                private a o;

                public static class a {

                    @SerializedName("type")
                    private final String a;

                    @SerializedName("ratio")
                    private Float b;

                    public a(String str) {
                        this.a = str;
                    }

                    public a(String str, Float f) {
                        this.a = str;
                        this.b = f;
                    }

                    public static a a() {
                        return new a("oval", Float.valueOf(1.0f));
                    }

                    public static a b(float f) {
                        return new a("rect", Float.valueOf(f));
                    }

                    public static a c() {
                        return new a("list");
                    }
                }

                public e() {
                }

                public e(String str, String str2, String str3) {
                    this.b = str;
                    this.c = str2;
                    this.d = str3;
                }

                public e(String str, String str2, String str3, String str4) {
                    this.b = str;
                    this.c = str2;
                    this.d = str3;
                    this.e = str4;
                }

                public e(String str, String str2, String str3, String str4, a aVar) {
                    this.b = str;
                    this.c = str2;
                    this.d = str3;
                    this.e = str4;
                    this.o = aVar;
                }

                public e(String str, String str2, String str3, String str4, a aVar, boolean z) {
                    this.b = str;
                    this.c = str2;
                    this.d = str3;
                    this.e = str4;
                    this.o = aVar;
                    this.m = z ? "folder" : "file";
                }

                public e(String str, String str2, String str3, String str4, String str5) {
                    this.b = str;
                    this.c = str2;
                    this.d = str3;
                    this.e = str4;
                    this.n = str5;
                }

                public e(String str, String str2, String str3, String str4, boolean z) {
                    this.b = str;
                    this.c = str2;
                    this.d = str3;
                    this.e = str4;
                    this.m = z ? "folder" : "file";
                }

                public static String e(e eVar) {
                    c cVar = new c();
                    cVar.q(eVar);
                    return cVar.toString();
                }

                public static e s(String str) {
                    e eVar = new e();
                    eVar.j(str);
                    return eVar;
                }

                public final String a() {
                    return this.b;
                }

                public final String b() {
                    return this.c;
                }

                public final String c() {
                    String str = this.l;
                    return str == null ? "" : str;
                }

                public final void d(a aVar) {
                    this.o = aVar;
                }

                public final void e(String str) {
                    this.a = str;
                }

                public final void f(String str) {
                    this.h = str;
                }

                public final void g(String str) {
                    this.g = str;
                }

                public final void h(String str) {
                    this.j = str;
                }

                public final void i(String str) {
                    this.i = str;
                }

                public final void j(String str) {
                    this.b = str;
                }

                public final void k(String str) {
                    this.c = str;
                }

                public final void l(String str) {
                    this.d = str;
                }

                public final void m(String str) {
                    this.k = str;
                }

                public final void n(String str) {
                    this.l = str;
                }

                public final void o(String str) {
                    this.e = str;
                }

                public final void p(String str) {
                    this.m = str;
                }

                public final void q(String str) {
                    this.f = str;
                }

                public final void r(String str) {
                    this.n = str;
                }
            }
