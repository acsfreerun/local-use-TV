            package com.github.catvod.spider.merge.p031f;

            import android.text.TextUtils;
            import com.github.catvod.spider.merge.H.g;
            import com.github.catvod.spider.merge.p027b.k;
            import com.google.gson.Gson;
            import com.google.gson.JsonElement;
            import com.google.gson.annotations.SerializedName;
            import com.google.gson.reflect.TypeToken;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class e {

                @SerializedName("code")
                private Integer a;

                @SerializedName("message")
                private String b;

                @SerializedName("data")
                private b c;

                @SerializedName("result")
                private b d;

                public static class a {

                    @SerializedName("aid")
                    private String a;

                    @SerializedName("title")
                    private String b;

                    @SerializedName("pic")
                    private String c;

                    @SerializedName("duration")
                    private String d;

                    @SerializedName("length")
                    private String e;

                    @SerializedName("rcmd_reason")
                    private c f;

                    @SerializedName("stat")
                    private d g;

                    /* JADX INFO: renamed from: com.github.catvod.spider.merge.f.e$a$a, reason: collision with other inner class name */
                    class C0009a extends TypeToken<List<a>> {
                        C0009a() {
                        }
                    }

                    class b extends TypeToken<List<a>> {
                        b() {
                        }
                    }

                    public static class c {

                        @SerializedName("content")
                        private String a;

                        public final String a() {
                            return TextUtils.isEmpty(this.a) ? "" : this.a;
                        }
                    }

                    public static class d {

                        @SerializedName("view")
                        private String a;

                        @SerializedName("favorite")
                        private String b;

                        @SerializedName("danmaku")
                        private String c;

                        public final String a() {
                            return TextUtils.isEmpty(this.c) ? "" : this.c;
                        }

                        public final String b() {
                            return TextUtils.isEmpty(this.b) ? "" : this.b;
                        }

                        public final String c() {
                            return TextUtils.isEmpty(this.a) ? "" : this.a;
                        }
                    }

                    public static List<a> a(JsonElement jsonElement) {
                        return (List) new Gson().fromJson(jsonElement, new C0009a().getType());
                    }

                    public static List<a> b(String str) {
                        return (List) new Gson().fromJson(str, new b().getType());
                    }

                    public final String c() {
                        return TextUtils.isEmpty(this.c) ? "" : this.c;
                    }

                    public final d d() {
                        d dVar = this.g;
                        return dVar == null ? new d() : dVar;
                    }

                    /* JADX WARN: Code duplicated, block: B:49:0x0142  */
                    /* JADX WARN: Code duplicated, block: B:50:0x0154  */
                    public final com.github.catvod.spider.merge.p028c.e e() {
                        StringBuilder sbA;
                        StringBuilder sb;
                        String str;
                        String str2;
                        String string;
                        StringBuilder sbA2;
                        String strC;
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        String string2 = "";
                        eVar.j(TextUtils.isEmpty(this.a) ? "" : this.a);
                        eVar.k(g.d(TextUtils.isEmpty(this.b) ? "" : this.b).t0());
                        c cVar = this.f;
                        if (cVar == null) {
                            cVar = new c();
                        }
                        String strA = cVar.a();
                        if (TextUtils.isEmpty(strA)) {
                            String strC2 = d().c();
                            if (TextUtils.isEmpty(strC2)) {
                                String strB = d().b();
                                if (TextUtils.isEmpty(strC2)) {
                                    strB = d().a();
                                    if (TextUtils.isEmpty(strC2)) {
                                        sbA = com.github.catvod.spider.merge.p026a.a.a("时长:");
                                        if (!TextUtils.isEmpty(this.d)) {
                                            if (this.d.contains(":")) {
                                                sb = new StringBuilder();
                                                sb.append(this.d.split(":")[0]);
                                            } else {
                                                if (Integer.parseInt(this.d) < 60) {
                                                    sb = new StringBuilder();
                                                    sb.append(this.d);
                                                    str = "秒";
                                                } else {
                                                    sb = new StringBuilder();
                                                    sb.append(Integer.parseInt(this.d) / 60);
                                                }
                                                sb.append(str);
                                                string2 = sb.toString();
                                            }
                                            str = "分钟";
                                            sb.append(str);
                                            string2 = sb.toString();
                                        } else if (!TextUtils.isEmpty(this.e)) {
                                            string2 = this.e;
                                        }
                                        sbA.append(string2);
                                    } else {
                                        sbA = new StringBuilder();
                                        str2 = "弹幕:";
                                    }
                                    string = sbA.toString();
                                } else {
                                    sbA = new StringBuilder();
                                    str2 = "收藏:";
                                }
                                sbA.append(str2);
                                sbA.append(strB);
                                string = sbA.toString();
                            } else {
                                sbA2 = com.github.catvod.spider.merge.p026a.a.a("播放:");
                                double d2 = Integer.parseInt(strC2);
                                Double.isNaN(d2);
                                Double.isNaN(d2);
                                Double.isNaN(d2);
                                double dRound = Math.round((d2 / 10000.0d) * 10.0d);
                                Double.isNaN(dRound);
                                Double.isNaN(dRound);
                                Double.isNaN(dRound);
                                sbA2.append(dRound / 10.0d);
                                strA = "万";
                            }
                            eVar.o(string);
                            if (c().startsWith("//")) {
                                StringBuilder sbA3 = com.github.catvod.spider.merge.p026a.a.a("https:");
                                sbA3.append(c());
                                strC = sbA3.toString();
                            } else {
                                strC = c();
                            }
                            eVar.l(strC);
                            return eVar;
                        }
                        sbA2 = com.github.catvod.spider.merge.p026a.a.a("热度:");
                        sbA2.append(strA);
                        string = sbA2.toString();
                        eVar.o(string);
                        if (c().startsWith("//")) {
                            StringBuilder sbA4 = com.github.catvod.spider.merge.p026a.a.a("https:");
                            sbA4.append(c());
                            strC = sbA4.toString();
                        } else {
                            strC = c();
                        }
                        eVar.l(strC);
                        return eVar;
                    }

                    public final String toString() {
                        StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("Result{bvid='");
                        k.c(sbA, this.a, '\'', ", title='");
                        k.c(sbA, this.b, '\'', ", pic='");
                        k.c(sbA, this.c, '\'', ", duration='");
                        k.c(sbA, this.d, '\'', ", length='");
                        k.c(sbA, this.e, '\'', ", rcmd=");
                        sbA.append(this.f);
                        sbA.append(", stat=");
                        sbA.append(this.g);
                        sbA.append('}');
                        return sbA.toString();
                    }
                }

                public static e b(String str) {
                    return (e) new Gson().fromJson(str, e.class);
                }

                public final b a() {
                    b bVar = this.c;
                    return bVar == null ? new b() : bVar;
                }

                public final b b() {
                    b bVar = this.d;
                    return bVar == null ? new b() : bVar;
                }
            }
