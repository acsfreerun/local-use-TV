            package com.github.catvod.spider.merge.FM.p007g;

            import android.text.TextUtils;
            import com.github.catvod.spider.merge.FM.L.F;
            import com.github.catvod.spider.merge.FM.p003c.j;
            import com.google.gson.Gson;
            import com.google.gson.JsonElement;
            import com.google.gson.annotations.SerializedName;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class g {

                @SerializedName("bvid")
                private String a;

                @SerializedName("aid")
                private String b;

                @SerializedName("title")
                private String c;

                @SerializedName("pic")
                private String d;

                @SerializedName("duration")
                private String e;

                @SerializedName("length")
                private String f;

                public static List<g> a(JsonElement jsonElement) {
                    return (List) new Gson().fromJson(jsonElement, new f().getType());
                }

                public final String b() {
                    return TextUtils.isEmpty(this.d) ? "" : this.d;
                }

                public final j c() {
                    String strB;
                    StringBuilder sb;
                    String str;
                    j jVar = new j();
                    StringBuilder sb2 = new StringBuilder();
                    String string = "";
                    sb2.append(TextUtils.isEmpty(this.a) ? "" : this.a);
                    sb2.append("@");
                    sb2.append(TextUtils.isEmpty(this.b) ? "" : this.b);
                    jVar.g(sb2.toString());
                    jVar.h(F.d(TextUtils.isEmpty(this.c) ? "" : this.c).v0());
                    if (b().startsWith("//")) {
                        strB = "https:" + b();
                    } else {
                        strB = b();
                    }
                    jVar.i(strB);
                    if (!TextUtils.isEmpty(this.e)) {
                        if (this.e.contains(":")) {
                            sb = new StringBuilder();
                            sb.append(this.e.split(":")[0]);
                            str = "分鐘";
                        } else if (Integer.parseInt(this.e) < 60) {
                            sb = new StringBuilder();
                            sb.append(this.e);
                            str = "秒";
                        } else {
                            sb = new StringBuilder();
                            sb.append(Integer.parseInt(this.e) / 60);
                            str = "分鐘";
                        }
                        sb.append(str);
                        string = sb.toString();
                    } else if (!TextUtils.isEmpty(this.f)) {
                        string = this.f;
                    }
                    jVar.l(string);
                    return jVar;
                }
            }
