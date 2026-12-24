            package com.github.catvod.spider.merge.p028c;

            import com.google.gson.Gson;
            import com.google.gson.annotations.SerializedName;
            import com.google.gson.reflect.TypeToken;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.Collections;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class c {

                @SerializedName("class")
                private List<com.github.catvod.spider.merge.p028c.a> a;

                @SerializedName("list")
                private List<e> b;

                @SerializedName("filters")
                private LinkedHashMap<String, List<b>> c;

                @SerializedName("header")
                private String d;

                @SerializedName("format")
                private String e;

                @SerializedName("danmaku")
                private String f;

                @SerializedName("url")
                private Object g;

                @SerializedName("subs")
                private List<d> h;

                @SerializedName("parse")
                private int i;

                @SerializedName("jx")
                private int j;

                @SerializedName("page")
                private Integer k;

                @SerializedName("pagecount")
                private Integer l;

                @SerializedName("lrc")
                private String lrc;

                @SerializedName("limit")
                private Integer m;

                @SerializedName("total")
                private Integer n;

                @SerializedName("msg")
                private String o;

                @SerializedName("errMsg")
                private String p;

                class a extends TypeToken<LinkedHashMap<String, List<b>>> {
                    a() {
                    }
                }

                public static String a(String str, ArrayList arrayList) {
                    return s(arrayList, new JSONObject(str));
                }

                public static String b(Integer num, Integer num2, Integer num3, Integer num4, List list) {
                    c cVar = new c();
                    cVar.r(num.intValue(), num2.intValue(), num3.intValue(), num4.intValue());
                    cVar.b = list;
                    return cVar.toString();
                }

                public static String c(String str) {
                    c cVar = new c();
                    cVar.b = Collections.emptyList();
                    cVar.o = str;
                    return cVar.toString();
                }

                public static String d(ArrayList arrayList, int i, int i2, int i3, int i4) {
                    c cVar = new c();
                    cVar.w(arrayList);
                    cVar.i(i, i2, i3, i4);
                    return cVar.toString();
                }

                public static c e() {
                    return new c();
                }

                public static String empty(List<e> list) {
                    return new c().i(1, 1, Integer.MAX_VALUE, Integer.MAX_VALUE).w(list).toString();
                }

                public static String f(String str) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("parse", 0);
                        jSONObject.put("url", "");
                        jSONObject.put("msg", str);
                        jSONObject.put("errMsg", str);
                        return jSONObject.toString();
                    } catch (Exception unused) {
                        return str;
                    }
                }

                public static String g(ArrayList arrayList, List list, LinkedHashMap linkedHashMap) {
                    c cVar = new c();
                    cVar.a = arrayList;
                    cVar.b = list;
                    cVar.c = linkedHashMap;
                    return cVar.toString();
                }

                public static c h(String str) {
                    c cVar = new c();
                    cVar.s(str);
                    return cVar;
                }

                public static String h(ArrayList arrayList, c cVar, int i, int i2, int i3) {
                    return cVar.i(i, i2, i3, arrayList.size()).toString();
                }

                public static String i(List list) {
                    if (list != null && !list.isEmpty()) {
                        if (list.get(0) instanceof e) {
                            c cVar = new c();
                            cVar.b = list;
                            return cVar.toString();
                        }
                        if (list.get(0) instanceof com.github.catvod.spider.merge.p028c.a) {
                            c cVar2 = new c();
                            cVar2.a = list;
                            return cVar2.toString();
                        }
                    }
                    return "";
                }

                public static String l(String str) {
                    c cVar = new c();
                    cVar.i = 0;
                    cVar.g = "";
                    cVar.o = str;
                    cVar.p = str;
                    return cVar.toString();
                }

                public static String m(e eVar) {
                    c cVar = new c();
                    cVar.b = Arrays.asList(eVar);
                    return cVar.toString();
                }

                public static String n(List<e> list) {
                    c cVar = new c();
                    cVar.b = list;
                    return cVar.toString();
                }

                public static String o(List<com.github.catvod.spider.merge.p028c.a> list, LinkedHashMap<String, List<b>> linkedHashMap) {
                    c cVar = new c();
                    cVar.a = list;
                    cVar.c = linkedHashMap;
                    return cVar.toString();
                }

                public static String p(List<com.github.catvod.spider.merge.p028c.a> list, List<e> list2) {
                    c cVar = new c();
                    cVar.a = list;
                    cVar.b = list2;
                    return cVar.toString();
                }

                public static String q(List<com.github.catvod.spider.merge.p028c.a> list, List<e> list2, LinkedHashMap<String, List<b>> linkedHashMap) {
                    c cVar = new c();
                    cVar.a = list;
                    cVar.b = list2;
                    cVar.c = linkedHashMap;
                    return cVar.toString();
                }

                public static String r(List<com.github.catvod.spider.merge.p028c.a> list, List<e> list2, JSONObject jSONObject) {
                    c cVar = new c();
                    cVar.a = list;
                    cVar.b = list2;
                    cVar.d(jSONObject);
                    return cVar.toString();
                }

                public static String s(List<com.github.catvod.spider.merge.p028c.a> list, JSONObject jSONObject) {
                    c cVar = new c();
                    cVar.a = list;
                    cVar.d(jSONObject);
                    return cVar.toString();
                }

                public final c a(String str) {
                    this.f = str;
                    return this;
                }

                /* JADX INFO: renamed from: a, reason: collision with other method in class */
                public final void m18a(String str) {
                    this.f = str;
                }

                public final c b() {
                    this.e = "application/dash+xml";
                    return this;
                }

                public final void c(int i) {
                    if (i <= 0) {
                        i = Integer.MAX_VALUE;
                    }
                    this.k = Integer.valueOf(i);
                    this.m = Integer.MAX_VALUE;
                    this.n = Integer.MAX_VALUE;
                    this.l = Integer.MAX_VALUE;
                }

                public final c d(JSONObject jSONObject) {
                    if (jSONObject == null) {
                        return this;
                    }
                    this.c = (LinkedHashMap) new Gson().fromJson(jSONObject.toString(), new a().getType());
                    return this;
                }

                public final c e(Map<String, String> map) {
                    if (map.isEmpty()) {
                        return this;
                    }
                    this.d = new Gson().toJson(map);
                    return this;
                }

                /* JADX INFO: renamed from: e, reason: collision with other method in class */
                public final void m19e(Map map) {
                    if (map.isEmpty()) {
                        return;
                    }
                    this.d = new Gson().toJson(map);
                }

                public final c f() {
                    this.j = 1;
                    return this;
                }

                public final c g() {
                    this.e = "application/vnd.apple.mpegurl";
                    return this;
                }

                /* JADX INFO: renamed from: g, reason: collision with other method in class */
                public final void m20g() {
                    this.e = "application/vnd.apple.mpegurl";
                }

                public final c h() {
                    this.e = "application/octet-stream";
                    return this;
                }

                public final c hh() {
                    this.e = "video/x-iso";
                    return this;
                }

                public final c i(int i, int i2, int i3, int i4) {
                    if (i <= 0) {
                        i = Integer.MAX_VALUE;
                    }
                    this.k = Integer.valueOf(i);
                    if (i3 <= 0) {
                        i3 = Integer.MAX_VALUE;
                    }
                    this.m = Integer.valueOf(i3);
                    if (i4 <= 0) {
                        i4 = Integer.MAX_VALUE;
                    }
                    this.n = Integer.valueOf(i4);
                    if (i2 <= 0) {
                        i2 = Integer.MAX_VALUE;
                    }
                    this.l = Integer.valueOf(i2);
                    return this;
                }

                public final c j() {
                    this.i = 1;
                    return this;
                }

                public final c k(int i) {
                    this.i = i;
                    return this;
                }

                public final void l(int i) {
                    this.i = i;
                }

                public final void m(Map map) {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : map.entrySet()) {
                        arrayList.add((String) entry.getKey());
                        arrayList.add((String) entry.getValue());
                    }
                    this.g = arrayList;
                }

                public final c n(String str) {
                    this.lrc = str;
                    return this;
                }

                public final String o() {
                    return toString();
                }

                /* JADX INFO: renamed from: o, reason: collision with other method in class */
                public final void m21o() {
                    this.i = 0;
                }

                public final c p(String str) {
                    this.o = str;
                    return this;
                }

                /* JADX INFO: renamed from: p, reason: collision with other method in class */
                public final void m22p(String str) {
                    this.o = str;
                }

                public final c q(e eVar) {
                    this.b = Arrays.asList(eVar);
                    return this;
                }

                public final void r(int i, int i2, int i3, int i4) {
                    if (i <= 0) {
                        i = Integer.MAX_VALUE;
                    }
                    this.k = Integer.valueOf(i);
                    if (i3 <= 0) {
                        i3 = Integer.MAX_VALUE;
                    }
                    this.m = Integer.valueOf(i3);
                    if (i4 <= 0) {
                        i4 = Integer.MAX_VALUE;
                    }
                    this.n = Integer.valueOf(i4);
                    if (i2 <= 0) {
                        i2 = Integer.MAX_VALUE;
                    }
                    this.l = Integer.valueOf(i2);
                }

                public final void s(String str) {
                    this.g = str;
                }

                public final c t(List<d> list) {
                    this.h = list;
                    return this;
                }

                public final String toString() {
                    return new Gson().newBuilder().disableHtmlEscaping().create().toJson(this);
                }

                public final c u(String str) {
                    this.g = str;
                    return this;
                }

                public final c v(List<String> list) {
                    this.g = list;
                    return this;
                }

                public final c w(List<e> list) {
                    this.b = list;
                    return this;
                }

                public final c x(List<com.github.catvod.spider.merge.p028c.a> list) {
                    this.a = list;
                    return this;
                }

                public final void y(List list) {
                    this.g = list;
                }

                public final void z(List list) {
                    this.b = list;
                }
            }
