            package com.github.catvod.spider.merge.FM.p011k;

            import com.google.gson.annotations.SerializedName;
            import java.util.Collections;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class b {

                @SerializedName("list")
                private List<a> a;

                public final List<a> a() {
                    List<a> list = this.a;
                    return list == null ? Collections.emptyList() : list;
                }

                public final String toString() {
                    return "Data{items=" + this.a + '}';
                }
            }
