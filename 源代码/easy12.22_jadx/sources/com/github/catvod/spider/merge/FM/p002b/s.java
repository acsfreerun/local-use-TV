            package com.github.catvod.spider.merge.FM.p002b;

            import com.github.catvod.spider.merge.FM.p001a.a;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class s {
                public static Matcher a(byte[] bArr, byte[] bArr2, String str) {
                    return Pattern.compile(a.b(bArr, bArr2)).matcher(str);
                }

                public static void b(byte[] bArr, byte[] bArr2, StringBuilder sb, String str) {
                    sb.append(a.b(bArr, bArr2));
                    sb.append(str);
                }

                public static void c(byte[] bArr, byte[] bArr2, JSONObject jSONObject, JSONObject jSONObject2, String str) throws JSONException {
                    jSONObject2.put(str, jSONObject.getString(a.b(bArr, bArr2)));
                }
            }
