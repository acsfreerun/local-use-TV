            package com.github.catvod.spider.merge.A;

            import java.util.LinkedHashMap;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class b {
                public static String a(String str, String str2) {
                    return str + str2;
                }

                public static StringBuilder b(String str, int i, String str2) {
                    StringBuilder sb = new StringBuilder(str);
                    sb.append(i);
                    sb.append(str2);
                    return sb;
                }

                public static LinkedHashMap c(String str, String str2, String str3, String str4) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put(str, str2);
                    linkedHashMap.put(str3, str4);
                    return linkedHashMap;
                }

                public static JSONObject d(String str, String str2) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, str2);
                    return jSONObject;
                }

                public static JSONObject e(String str, String str2, String str3, String str4) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, str2);
                    jSONObject.put(str3, str4);
                    return jSONObject;
                }
            }
