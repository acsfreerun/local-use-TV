            package com.github.catvod.spider.merge.p028c;

            import com.google.gson.annotations.SerializedName;
            import java.util.ArrayList;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class b {

                @SerializedName("key")
                private String a;

                @SerializedName("name")
                private String b;

                @SerializedName("value")
                private List<a> c;

                public static class a {

                    @SerializedName("n")
                    private String a;

                    @SerializedName("v")
                    private String b;

                    public a(String str, String str2) {
                        this.a = str;
                        this.b = str2;
                    }
                }

                public b(String str, String str2, List<a> list) {
                    this.a = str;
                    this.b = str2;
                    this.c = list;
                }

                public static void a(String str, String str2, ArrayList arrayList, ArrayList arrayList2) {
                    arrayList2.add(new b(str, str2, arrayList));
                }
            }
