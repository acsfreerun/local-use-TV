            package com.github.catvod.spider.merge.FM.p003c;

            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class h {

                @SerializedName("url")
                private String a;

                @SerializedName("name")
                private String b;

                @SerializedName("lang")
                private String c;

                @SerializedName("format")
                private String d;

                /* JADX WARN: Code duplicated, block: B:18:0x0034  */
                public final h a(String str) {
                    byte b;
                    int iHashCode = str.hashCode();
                    if (iHashCode != 96897) {
                        if (iHashCode != 114177) {
                            if (iHashCode == 117110 && str.equals("vtt")) {
                                b = 0;
                            } else {
                                b = -1;
                            }
                        } else if (str.equals("ssa")) {
                            b = 2;
                        } else {
                            b = -1;
                        }
                    } else if (str.equals("ass")) {
                        b = 1;
                    } else {
                        b = -1;
                    }
                    if (b == 0) {
                        this.d = "text/vtt";
                        return this;
                    }
                    if (b == 1 || b == 2) {
                        this.d = "text/x-ssa";
                        return this;
                    }
                    this.d = "application/x-subrip";
                    return this;
                }

                public final h b(String str) {
                    this.c = str;
                    return this;
                }

                public final h c(String str) {
                    this.b = str;
                    return this;
                }

                public final h d(String str) {
                    this.a = str;
                    return this;
                }
            }
