            package com.github.catvod.spider.merge.FM.p008h;

            import android.text.TextUtils;
            import com.github.catvod.spider.Init;
            import com.github.catvod.spider.merge.FM.p003c.i;
            import com.github.catvod.spider.merge.FM.p003c.j;
            import com.github.catvod.spider.merge.p036k.b;
            import com.google.gson.annotations.SerializedName;
            import java.util.HashMap;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class c {

                @SerializedName("name")
                private String a;

                @SerializedName("url")
                private final String b;

                @SerializedName("icon")
                private String c;

                @SerializedName("copy")
                private String d;

                @SerializedName("version")
                private String e;

                public c(String str) {
                    this.b = str;
                }

                public final String a() {
                    return TextUtils.isEmpty(this.d) ? "" : this.d;
                }

                public final String b() {
                    return TextUtils.isEmpty(this.b) ? "" : this.b;
                }

                /* JADX WARN: Code duplicated, block: B:23:0x0052  */
                /* JADX WARN: Code duplicated, block: B:27:0x006d  */
                /* JADX WARN: Code duplicated, block: B:29:0x007d  */
                public final j c() {
                    String strGroup;
                    String str;
                    String strL;
                    Matcher matcher;
                    String str2 = TextUtils.isEmpty(this.a) ? "" : this.a;
                    String str3 = TextUtils.isEmpty(this.c) ? "" : this.c;
                    if (!TextUtils.isEmpty(this.e)) {
                        String strL2 = this.e;
                        if (strL2.equals("version")) {
                            strL2 = b.l("https://9877.kstore.space/version.txt", new HashMap());
                            if (TextUtils.isEmpty(strL2)) {
                                str = Init.v;
                            }
                            if (!TextUtils.isEmpty(this.e) && this.e.equals("Fongmi")) {
                                strL = b.l("https://wget.la/https://raw.githubusercontent.com/FongMi/Release/fongmi/apk/mobile.json", new HashMap());
                                if (!TextUtils.isEmpty(strL)) {
                                    matcher = Pattern.compile("\"name\"\\s*:\\s*\"([^\"]+)\"").matcher(strL);
                                    if (matcher.find()) {
                                        strGroup = matcher.group(1);
                                    }
                                }
                            }
                            return new j("", str2, str3, strGroup, i.a(1.0f), b());
                        }
                        strGroup = strL2;
                        if (!TextUtils.isEmpty(this.e)) {
                            strL = b.l("https://wget.la/https://raw.githubusercontent.com/FongMi/Release/fongmi/apk/mobile.json", new HashMap());
                            if (!TextUtils.isEmpty(strL)) {
                                matcher = Pattern.compile("\"name\"\\s*:\\s*\"([^\"]+)\"").matcher(strL);
                                if (matcher.find()) {
                                    strGroup = matcher.group(1);
                                }
                            }
                        }
                        return new j("", str2, str3, strGroup, i.a(1.0f), b());
                    }
                    str = Init.v;
                    strGroup = str;
                    if (!TextUtils.isEmpty(this.e)) {
                        strL = b.l("https://wget.la/https://raw.githubusercontent.com/FongMi/Release/fongmi/apk/mobile.json", new HashMap());
                        if (!TextUtils.isEmpty(strL)) {
                            matcher = Pattern.compile("\"name\"\\s*:\\s*\"([^\"]+)\"").matcher(strL);
                            if (matcher.find()) {
                                strGroup = matcher.group(1);
                            }
                        }
                    }
                    return new j("", str2, str3, strGroup, i.a(1.0f), b());
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof c) {
                        return b().equals(((c) obj).b());
                    }
                    return false;
                }
            }
