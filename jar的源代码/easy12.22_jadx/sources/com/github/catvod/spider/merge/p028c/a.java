            package com.github.catvod.spider.merge.p028c;

            import com.google.gson.Gson;
            import com.google.gson.annotations.SerializedName;
            import com.google.gson.reflect.TypeToken;
            import java.util.ArrayList;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class a {

                @SerializedName("type_id")
                private String a;

                @SerializedName("type_name")
                private String b;

                @SerializedName("type_flag")
                private String c;

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.c.a$a, reason: collision with other inner class name */
                class C0008a extends TypeToken<List<a>> {
                    C0008a() {
                    }
                }

                public a(String str, String str2) {
                    this.a = str;
                    this.b = str2;
                    this.c = null;
                }

                public a(String str, String str2, String str3) {
                    this.a = str;
                    this.b = str2;
                    this.c = str3;
                }

                public static List<a> a(String str) {
                    return (List) new Gson().fromJson(str, new C0008a().getType());
                }

                public static void b(String str, String str2, String str3, ArrayList arrayList) {
                    arrayList.add(new a(str, str2, str3));
                }

                public final String a() {
                    return this.a;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof a) {
                        return this.a.equals(((a) obj).a);
                    }
                    return false;
                }
            }
