            package com.github.catvod.spider.merge.J;

            import com.google.gson.Gson;
            import java.nio.charset.StandardCharsets;
            import java.security.MessageDigest;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class e {
                public static final Gson a = new Gson();

                public static String a(String str) {
                    try {
                        byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes(StandardCharsets.UTF_8));
                        StringBuilder sb = new StringBuilder();
                        for (byte b : bArrDigest) {
                            String hexString = Integer.toHexString(b & 255);
                            if (hexString.length() == 1) {
                                sb.append('0');
                            }
                            sb.append(hexString);
                        }
                        return sb.toString();
                    } catch (Exception unused) {
                        return "";
                    }
                }

                public static String sha256(String str) {
                    try {
                        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8));
                        StringBuilder sb = new StringBuilder();
                        for (byte b : bArrDigest) {
                            sb.append(String.format("%02x", Integer.valueOf(b & 255)));
                        }
                        return sb.toString();
                    } catch (Exception e) {
                        return "";
                    }
                }
            }
