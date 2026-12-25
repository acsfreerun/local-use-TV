            package com.github.catvod.spider.merge.js.k;

            import com.github.catvod.spider.merge.js.a.k;
            import com.google.gson.Gson;
            import com.google.gson.GsonBuilder;
            import com.google.gson.JsonObject;
            import java.util.ArrayList;
            import java.util.Collections;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class a {
                public static final Gson b = new GsonBuilder().disableHtmlEscaping().create();
                public final JsonObject a = new JsonObject();

                public static a a() {
                    a aVar = new a();
                    aVar.e("parse", 0);
                    aVar.e("jx", 0);
                    return aVar;
                }

                public static String b(String str) {
                    a aVarA = a();
                    aVarA.e("msg", str);
                    return aVarA.f();
                }

                public static a c(ArrayList arrayList, int i) {
                    int iMax = Math.max(1, i);
                    int size = arrayList.size();
                    long j = size;
                    int iMin = (int) Math.min(j, ((long) (iMax - 1)) * 4);
                    int iMin2 = (int) Math.min(j, ((long) iMin) + 4);
                    int iMax2 = Math.max(1, (int) ((j + 3) / 4));
                    a aVarA = a();
                    aVarA.e("list", arrayList.subList(iMin, iMin2));
                    aVarA.e("page", Integer.valueOf(Math.max(1, iMax)));
                    aVarA.e("pagecount", Integer.valueOf(Math.max(1, iMax2)));
                    aVarA.e("limit", 4);
                    aVarA.e("total", Integer.valueOf(size));
                    return aVarA;
                }

                public final void d() {
                    e("page", 1);
                    e("pagecount", 1);
                }

                public final void e(String str, Object obj) {
                    JsonObject jsonObject = this.a;
                    if (obj == null) {
                        jsonObject.remove(str);
                    } else {
                        jsonObject.add(str, b.toJsonTree(obj));
                    }
                }

                public final String f() {
                    return b.toJson(this.a);
                }

                public final void g(k kVar) {
                    e("list", Collections.singletonList(kVar));
                }
            }
