            package com.github.catvod.spider.merge.p032g;

            import android.util.Base64;
            import java.nio.charset.StandardCharsets;
            import java.security.InvalidAlgorithmParameterException;
            import java.security.InvalidKeyException;
            import java.security.NoSuchAlgorithmException;
            import javax.crypto.Cipher;
            import javax.crypto.NoSuchPaddingException;
            import javax.crypto.spec.IvParameterSpec;
            import javax.crypto.spec.SecretKeySpec;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class a3 {
                public static final byte[] a = "dzkjgfyxgshylgzm".getBytes(StandardCharsets.UTF_8);
                public static final byte[] b = "apiupdownedcrypt".getBytes(StandardCharsets.UTF_8);

                public static String a(JSONObject jSONObject) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    String strReplace = jSONObject.toString().replace(", ", ",").replace(": ", ":");
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    cipher.init(1, new SecretKeySpec(a, "AES"), new IvParameterSpec(b));
                    return Base64.encodeToString(cipher.doFinal(strReplace.getBytes(StandardCharsets.UTF_8)), 2).trim();
                }
            }
