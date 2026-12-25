            package com.github.catvod.spider.merge.FM.p007g;

            import android.text.TextUtils;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class d {

                @SerializedName("mid")
                private String a;

                @SerializedName("name")
                private String b;

                public final String a() {
                    String str = this.b;
                    if (TextUtils.isEmpty(str)) {
                        str = "";
                    }
                    return "[a=cr:{\"id\":\"" + str + "\",\"name\":\"" + str + "\"}/]" + str + "[/a]";
                }
            }
