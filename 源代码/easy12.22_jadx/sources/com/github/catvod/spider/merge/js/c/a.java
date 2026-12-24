            package com.github.catvod.spider.merge.js.c;

            import android.text.TextUtils;
            import com.google.gson.annotations.SerializedName;
            import java.util.ArrayList;
            import java.util.Collections;
            import java.util.Iterator;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public class a {

                @SerializedName("name")
                private String a;

                @SerializedName("list")
                private List<b> b;

                public final List a() {
                    return this.b == null ? Collections.EMPTY_LIST : this.b;
                }

                public final String b() {
                    return TextUtils.isEmpty(this.a) ? "" : this.a;
                }

                public final ArrayList c() {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = a().iterator();
                    while (it.hasNext()) {
                        arrayList.add(((b) it.next()).c());
                    }
                    return arrayList;
                }
            }
