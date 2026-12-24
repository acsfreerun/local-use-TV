            package com.github.catvod.spider.merge.p027b;

            import com.github.catvod.spider.merge.p028c.c;
            import java.util.ArrayList;
            import java.util.HashMap;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class h {
                public static String a(String str, c cVar, int i, int i2, int i3, ArrayList arrayList) {
                    cVar.i(Integer.valueOf(str).intValue(), i, i2, i3);
                    cVar.w(arrayList);
                    return cVar.toString();
                }

                public static String a(String str, String str2, String str3, String str4, String str5) {
                    return str + str2 + str3 + str4 + str5;
                }

                public static String b(StringBuilder sb, String str, String str2) {
                    sb.append(str);
                    sb.append(str2);
                    return sb.toString();
                }

                public static HashMap c(String str, String str2, String str3, String str4) {
                    HashMap map = new HashMap();
                    map.put(str, str2);
                    map.put(str3, str4);
                    return map;
                }
            }
