            package com.github.catvod.spider.merge.FM.p003c;

            import com.github.catvod.spider.merge.FM.p001a.a;
            import com.google.gson.Gson;
            import com.google.gson.annotations.SerializedName;
            import java.util.Collections;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class g {

                @SerializedName("class")
                private List<a> a;

                @SerializedName("list")
                private List<j> b;

                @SerializedName("filters")
                private LinkedHashMap<String, List<c>> c;

                @SerializedName("header")
                private String d;

                @SerializedName("format")
                private String e;

                @SerializedName("danmaku")
                private String f;

                @SerializedName("click")
                private String g;

                @SerializedName("msg")
                private String h;

                @SerializedName("url")
                private Object i;

                @SerializedName("subs")
                private List<h> j;

                @SerializedName("parse")
                private int k;

                @SerializedName("jx")
                private int l;

                @SerializedName("page")
                private Integer m;

                @SerializedName("pagecount")
                private Integer n;

                @SerializedName("limit")
                private Integer o;

                @SerializedName("total")
                private Integer p;

                public static String c(String str) {
                    g gVar = new g();
                    gVar.b = Collections.emptyList();
                    gVar.h = str;
                    return gVar.toString();
                }

                public static g e() {
                    return new g();
                }

                public static String i(String str) {
                    g gVar = new g();
                    gVar.h = str;
                    return gVar.toString();
                }

                public static String n(String str) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(a.b(new byte[]{77, -35, 124, -84, 4}, new byte[]{61, -68, 14, -33, 97, 111, 42, -22}), 0);
                        jSONObject.put("url", "");
                        jSONObject.put("msg", str);
                        jSONObject.put("errMsg", str);
                        return jSONObject.toString();
                    } catch (Exception unused) {
                        return str;
                    }
                }

                public static String p(j jVar) {
                    g gVar = new g();
                    gVar.b = Collections.singletonList(jVar);
                    return gVar.toString();
                }

                public static String q(List<j> list) {
                    g gVar = new g();
                    gVar.b = list;
                    return gVar.toString();
                }

                public static String r(List<a> list, LinkedHashMap<String, List<c>> linkedHashMap) {
                    g gVar = new g();
                    gVar.a = list;
                    gVar.c = linkedHashMap;
                    return gVar.toString();
                }

                public static String s(List<a> list, List<j> list2) {
                    g gVar = new g();
                    gVar.a = list;
                    gVar.b = list2;
                    return gVar.toString();
                }

                public static String t(List<a> list, List<j> list2, LinkedHashMap<String, List<c>> linkedHashMap) {
                    g gVar = new g();
                    gVar.a = list;
                    gVar.b = list2;
                    gVar.c = linkedHashMap;
                    return gVar.toString();
                }

                public static String u(List<a> list, List<j> list2, JSONObject jSONObject) {
                    g gVar = new g();
                    gVar.a = list;
                    gVar.b = list2;
                    gVar.d(jSONObject);
                    return gVar.toString();
                }

                public static String v(List<a> list, JSONObject jSONObject) {
                    g gVar = new g();
                    gVar.a = list;
                    gVar.d(jSONObject);
                    return gVar.toString();
                }

                public final g a(String str) {
                    this.f = str;
                    return this;
                }

                public final g b() {
                    this.e = "application/dash+xml";
                    return this;
                }

                public final g d(JSONObject jSONObject) {
                    this.c = (LinkedHashMap) new Gson().fromJson(jSONObject.toString(), new f().getType());
                    return this;
                }

                public final g f(Map<String, String> map) {
                    if (map.isEmpty()) {
                        return this;
                    }
                    this.d = new Gson().toJson(map);
                    return this;
                }

                public final g g() {
                    this.l = 1;
                    return this;
                }

                public final g h() {
                    this.e = "application/vnd.apple.mpegurl";
                    return this;
                }

                public final g j() {
                    this.e = "application/octet-stream";
                    return this;
                }

                public final g k(int i, int i2, int i3, int i4) {
                    if (i <= 0) {
                        i = Integer.MAX_VALUE;
                    }
                    this.m = Integer.valueOf(i);
                    if (i3 <= 0) {
                        i3 = Integer.MAX_VALUE;
                    }
                    this.o = Integer.valueOf(i3);
                    if (i4 <= 0) {
                        i4 = Integer.MAX_VALUE;
                    }
                    this.p = Integer.valueOf(i4);
                    if (i2 <= 0) {
                        i2 = Integer.MAX_VALUE;
                    }
                    this.n = Integer.valueOf(i2);
                    return this;
                }

                public final g l() {
                    this.k = 1;
                    return this;
                }

                public final g m(int i) {
                    this.k = i;
                    return this;
                }

                public final String o() {
                    return toString();
                }

                public final String toString() {
                    return new Gson().newBuilder().disableHtmlEscaping().create().toJson(this);
                }

                public final g w(List<h> list) {
                    this.j = list;
                    return this;
                }

                public final g x(String str) {
                    this.i = str;
                    return this;
                }

                public final g y(List<String> list) {
                    this.i = list;
                    return this;
                }

                public final g z(List<j> list) {
                    this.b = list;
                    return this;
                }
            }
