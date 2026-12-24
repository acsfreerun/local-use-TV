            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class P {
                public static String a(byte[] bArr, byte[] bArr2, StringBuilder sb) {
                    sb.append(com.github.catvod.spider.merge.FM.p001a.a.b(bArr, bArr2));
                    return sb.toString();
                }

                public static StringBuilder b(String str) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    return sb;
                }

                public static /* synthetic */ String c(int i) {
                    if (i == 1) {
                        return "Doctype";
                    }
                    if (i == 2) {
                        return "StartTag";
                    }
                    if (i == 3) {
                        return "EndTag";
                    }
                    if (i == 4) {
                        return "Comment";
                    }
                    if (i == 5) {
                        return "Character";
                    }
                    return i == 6 ? "EOF" : "null";
                }
            }
