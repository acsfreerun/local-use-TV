            package com.github.catvod.spider.merge.FM.p020t;

            import java.io.Serializable;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class a implements Serializable {
                private String a;
                private String b;
                private String c;

                public a(String str, String str2, String str3) {
                    if (str2 == null) {
                        throw new IllegalArgumentException("Local part not allowed to be null");
                    }
                    str = str == null ? "" : str;
                    str3 = str3 == null ? "" : str3;
                    this.a = str;
                    this.b = str2;
                    this.c = str3;
                }

                public final String a() {
                    return this.b;
                }

                public final String b() {
                    return this.a;
                }

                public final String c() {
                    return this.c;
                }

                public final boolean equals(Object obj) {
                    if (obj == null || !(obj instanceof a)) {
                        return false;
                    }
                    a aVar = (a) obj;
                    return this.b.equals(aVar.b) && this.a.equals(aVar.a);
                }

                public final int hashCode() {
                    return this.a.hashCode() ^ this.b.hashCode();
                }

                public final String toString() {
                    if (this.a.equals("")) {
                        return this.b;
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("{");
                    stringBuffer.append(this.a);
                    stringBuffer.append("}");
                    stringBuffer.append(this.b);
                    return stringBuffer.toString();
                }
            }
