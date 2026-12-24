            package com.github.catvod.spider.merge.FM.p007g;

            import com.github.catvod.spider.merge.FM.p001a.a;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class j {
                public static String a(String str, long j) {
                    return str + j;
                }

                public static String b(String str, String str2) {
                    return str + str2;
                }

                public static void c(byte[] bArr, byte[] bArr2, JSONObject jSONObject, JSONObject jSONObject2, String str) throws JSONException {
                    jSONObject2.put(str, jSONObject.optString(a.b(bArr, bArr2)));
                }
            }
