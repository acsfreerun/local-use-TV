            package com.github.catvod.spider.merge.p031f;

            import android.text.TextUtils;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class h {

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
