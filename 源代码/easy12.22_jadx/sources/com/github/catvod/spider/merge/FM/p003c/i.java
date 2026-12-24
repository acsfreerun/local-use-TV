            package com.github.catvod.spider.merge.FM.p003c;

            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class i {

                @SerializedName("type")
                private final String a;

                @SerializedName("ratio")
                private Float b;

                public i(String str, Float f) {
                    this.a = str;
                    this.b = f;
                }

                public static i a(float f) {
                    return new i("rect", Float.valueOf(f));
                }
            }
