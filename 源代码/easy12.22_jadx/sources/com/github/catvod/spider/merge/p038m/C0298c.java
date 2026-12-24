            package com.github.catvod.spider.merge.p038m;

            import android.util.Base64;
            import java.security.InvalidKeyException;
            import java.security.KeyFactory;
            import java.security.NoSuchAlgorithmException;
            import java.security.PrivateKey;
            import java.security.PublicKey;
            import java.security.spec.InvalidKeySpecException;
            import java.security.spec.PKCS8EncodedKeySpec;
            import java.security.spec.X509EncodedKeySpec;
            import javax.crypto.BadPaddingException;
            import javax.crypto.Cipher;
            import javax.crypto.IllegalBlockSizeException;
            import javax.crypto.NoSuchPaddingException;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.m.c, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0298c {
                public static String a(String str, String str2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
                    PublicKey publicKeyGeneratePublic;
                    Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                    try {
                        publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str2.getBytes(), 0)));
                    } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
                        e.printStackTrace();
                        publicKeyGeneratePublic = null;
                    }
                    cipher.init(1, publicKeyGeneratePublic);
                    byte[] bArrDoFinal = cipher.doFinal(str.getBytes());
                    StringBuilder sb = new StringBuilder();
                    for (byte b : bArrDoFinal) {
                        sb.append(String.format("%02x", Byte.valueOf(b)));
                    }
                    return sb.toString();
                }

                public static String b(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
                    PublicKey publicKeyGeneratePublic;
                    Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                    try {
                        publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str2.getBytes(), 0)));
                    } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
                        e.printStackTrace();
                        publicKeyGeneratePublic = null;
                    }
                    cipher.init(2, publicKeyGeneratePublic);
                    int length = str.length() / 2;
                    byte[] bArr = new byte[length];
                    for (int i = 0; i < length; i++) {
                        int i2 = i * 2;
                        bArr[i] = (byte) Integer.parseInt(str.substring(i2, i2 + 2), 16);
                    }
                    return new String(cipher.doFinal(bArr));
                }

                public static String c(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
                    PrivateKey privateKeyGeneratePrivate;
                    Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                    try {
                        privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str2.getBytes(), 0)));
                    } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
                        e.printStackTrace();
                        privateKeyGeneratePrivate = null;
                    }
                    cipher.init(2, privateKeyGeneratePrivate);
                    int length = str.length() / 2;
                    byte[] bArr = new byte[length];
                    for (int i = 0; i < length; i++) {
                        int i2 = i * 2;
                        bArr[i] = (byte) Integer.parseInt(str.substring(i2, i2 + 2), 16);
                    }
                    return new String(cipher.doFinal(bArr));
                }
            }
