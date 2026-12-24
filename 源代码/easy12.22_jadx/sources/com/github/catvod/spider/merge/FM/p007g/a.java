            package com.github.catvod.spider.merge.FM.p007g;

            import com.google.gson.annotations.SerializedName;
            import java.util.Collections;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class a {

                @SerializedName("duration")
                private String a;

                @SerializedName("minBufferTime")
                private String b;

                @SerializedName("video")
                private List<c> c;

                @SerializedName("audio")
                private List<c> d;

                public final List<c> a() {
                    List<c> list = this.d;
                    return list == null ? Collections.emptyList() : list;
                }

                public final String b() {
                    String str = this.a;
                    return str == null ? "0" : str;
                }

                public final String c() {
                    String str = this.b;
                    return str == null ? "0" : str;
                }

                public final List<c> d() {
                    List<c> list = this.c;
                    return list == null ? Collections.emptyList() : list;
                }
            }
