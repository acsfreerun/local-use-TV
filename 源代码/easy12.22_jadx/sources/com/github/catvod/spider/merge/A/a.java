            package com.github.catvod.spider.merge.A;

            import android.net.Uri;
            import android.text.TextUtils;
            import android.util.Base64;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.merge.p028c.e;
            import com.google.gson.JsonElement;
            import com.google.gson.JsonObject;
            import com.google.gson.JsonParser;
            import com.google.protobuf.DescriptorProtos;
            import java.nio.charset.Charset;
            import java.nio.charset.StandardCharsets;
            import java.security.InvalidAlgorithmParameterException;
            import java.security.InvalidKeyException;
            import java.security.MessageDigest;
            import java.security.NoSuchAlgorithmException;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.LinkedHashMap;
            import java.util.Random;
            import javax.crypto.Cipher;
            import javax.crypto.NoSuchPaddingException;
            import javax.crypto.spec.IvParameterSpec;
            import javax.crypto.spec.SecretKeySpec;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class a {
                public static void A(StringBuilder sb, String str, String str2, HashMap map, String str3) {
                    sb.append(str);
                    sb.append(str2);
                    map.put(str3, sb.toString());
                }

                public static void B(String str, String str2, String str3, ArrayList arrayList) {
                    arrayList.add(str + str2 + str3);
                }

                public static String C(String str, int i, int i2) {
                    return str.substring(str.lastIndexOf(i) + i2);
                }

                public static int a(int i, int i2, int i3, int i4) {
                    return ((i * i2) + i3) * i4;
                }

                public static String a(JSONObject jSONObject, String str, StringBuilder sb, String str2, String str3) {
                    sb.append(jSONObject.getString(str));
                    sb.append(str2);
                    sb.append(jSONObject.getString(str3));
                    return sb.toString();
                }

                public static String ad(int i) {
                    char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();
                    Random random = new Random();
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < i; i2++) {
                        sb.append(charArray[random.nextInt(charArray.length)]);
                    }
                    return sb.toString();
                }

                public static String adHexLower(int i) {
                    char[] charArray = "0123456789abcdef".toCharArray();
                    Random random = new Random();
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < i; i2++) {
                        sb.append(charArray[random.nextInt(charArray.length)]);
                    }
                    return sb.toString();
                }

                public static String adHexUpper(int i) {
                    char[] charArray = "0123456789ABCDEF".toCharArray();
                    Random random = new Random();
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < i; i2++) {
                        sb.append(charArray[random.nextInt(charArray.length)]);
                    }
                    return sb.toString();
                }

                public static String adNum(int i) {
                    char[] charArray = "0123456789".toCharArray();
                    Random random = new Random();
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < i; i2++) {
                        sb.append(charArray[random.nextInt(charArray.length)]);
                    }
                    return sb.toString();
                }

                public static String af(String str) {
                    if (str == null) {
                        return null;
                    }
                    try {
                        return Base64.encodeToString(str.getBytes(StandardCharsets.UTF_8), 2);
                    } catch (Exception unused) {
                        return null;
                    }
                }

                public static String an(String str, String str2, String str3) {
                    try {
                        str = str.replace("\\", "");
                        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                        cipher.init(2, new SecretKeySpec(str2.getBytes(), "AES"), new IvParameterSpec(str3.getBytes()));
                        return new String(cipher.doFinal(Base64.decode(str, 0)));
                    } catch (Exception unused) {
                        return str;
                    }
                }

                public static String at(String str) {
                    if (str == null) {
                        return null;
                    }
                    try {
                        return new String(Base64.decode(str, 2), StandardCharsets.UTF_8);
                    } catch (IllegalArgumentException | Exception unused) {
                        return null;
                    }
                }

                public static Object b(int i) {
                    return DescriptorProtos.getDescriptor().getMessageTypes().get(i);
                }

                public static String b() {
                    return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                }

                /* JADX INFO: renamed from: b, reason: collision with other method in class */
                public static String m9b(int i) {
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < i; i2++) {
                        double dRandom = Math.random();
                        double d = 62;
                        Double.isNaN(d);
                        sb.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt((int) Math.floor(dRandom * d)));
                    }
                    return sb.toString();
                }

                public static String b(String str) {
                    try {
                        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes());
                        StringBuilder sb = new StringBuilder();
                        for (byte b : bArrDigest) {
                            String hexString = Integer.toHexString(b & 255);
                            if (hexString.length() == 1) {
                                sb.append('0');
                            }
                            sb.append(hexString);
                        }
                        return sb.toString();
                    } catch (NoSuchAlgorithmException e) {
                        return "";
                    }
                }

                public static JSONArray b(String str, String str2, String str3) {
                    return new JSONObject(str).getJSONObject(str2).getJSONArray(str3);
                }

                public static void b(Runnable runnable) {
                    new Thread(runnable).start();
                }

                public static String bo(String str, String str2, String str3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    Charset charset = StandardCharsets.UTF_8;
                    SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(charset), "AES");
                    IvParameterSpec ivParameterSpec = new IvParameterSpec(str3.getBytes(charset));
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    cipher.init(1, secretKeySpec, ivParameterSpec);
                    return Base64.encodeToString(cipher.doFinal(str.getBytes(charset)), 2);
                }

                public static JsonObject c(String str) {
                    JsonElement string;
                    try {
                        try {
                            string = JsonParser.parseString(str);
                        } catch (Throwable unused) {
                            string = new JsonParser().parse(str);
                        }
                        JsonObject asJsonObject = string.getAsJsonObject();
                        return asJsonObject == null ? new JsonObject() : asJsonObject;
                    } catch (Throwable unused2) {
                        return new JsonObject();
                    }
                }

                public static String c(int i, String str, String str2) {
                    return str + i + str2;
                }

                public static String c(String str, int i) {
                    return str + i;
                }

                public static JSONArray c(String str, String str2) {
                    return new JSONObject(str).getJSONArray(str2);
                }

                /* JADX INFO: renamed from: c, reason: collision with other method in class */
                public static JSONObject m10c(String str, String str2) {
                    return new JSONObject(str).getJSONObject(str2);
                }

                public static String d(String str, String str2) {
                    return str + str2;
                }

                public static Integer e(String str, int i) {
                    return Integer.valueOf(Integer.parseInt(str) + i);
                }

                public static String e(String str, String str2) {
                    return new JSONObject(str).getString(str2);
                }

                public static StringBuilder e(String str, String str2, String str3) {
                    StringBuilder sb = new StringBuilder(str);
                    sb.append(str2);
                    sb.append(str3);
                    return sb;
                }

                public static StringBuilder f(String str, String str2, String str3, String str4, String str5) {
                    StringBuilder sb = new StringBuilder(str);
                    sb.append(str2);
                    sb.append(str3);
                    sb.append(str4);
                    sb.append(str5);
                    return sb;
                }

                public static StringBuilder f(StringBuilder sb, String str, String str2, String str3, String str4) {
                    sb.append(str);
                    StringBuilder sb2 = new StringBuilder(str2);
                    sb2.append(str3);
                    sb2.append(str4);
                    return sb2;
                }

                public static String g(String str, String str2, String str3, String str4, String str5) {
                    return str + str2 + str3 + str4 + str5;
                }

                public static String i(String str) {
                    try {
                        byte[] bArrDigest = MessageDigest.getInstance("SHA-1").digest(str.getBytes());
                        StringBuilder sb = new StringBuilder();
                        for (byte b : bArrDigest) {
                            sb.append(String.format("%02x", Byte.valueOf(b)));
                        }
                        return sb.toString();
                    } catch (NoSuchAlgorithmException e) {
                        e.printStackTrace();
                        return null;
                    }
                }

                public static String j(String str) {
                    if (TextUtils.isEmpty(str)) {
                        return "{}";
                    }
                    String strTrim = str.trim();
                    if (!strTrim.startsWith("{") && !strTrim.startsWith("http")) {
                        try {
                            byte[] bArrDecode = Base64.decode(strTrim, 2);
                            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                            cipher.init(2, new SecretKeySpec("CatVodAppGet2024".getBytes("UTF-8"), "AES"), new IvParameterSpec("SpiderExtConfig!".getBytes("UTF-8")));
                            return new String(cipher.doFinal(bArrDecode), "UTF-8");
                        } catch (Exception unused) {
                        }
                    }
                    return strTrim;
                }

                public static String j(String str, String str2, String str3) {
                    return str + str2 + str3;
                }

                public static String n(StringBuilder sb, String str, String str2, String str3, String str4) {
                    sb.append(str);
                    sb.append(str2);
                    sb.append(str3);
                    sb.append(str4);
                    return sb.toString();
                }

                public static void p(LinkedHashMap linkedHashMap, String str, e eVar, String str2) {
                    eVar.m(TextUtils.join(str, linkedHashMap.keySet()));
                    eVar.n(TextUtils.join(str2, linkedHashMap.values()));
                }

                public static void r(Exception exc, StringBuilder sb) {
                    sb.append(exc.getMessage());
                    SpiderDebug.log(sb.toString());
                }

                public static String s(String str, String str2) {
                    try {
                        byte[] bArrDecode = Base64.decode(str, 0);
                        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(StandardCharsets.UTF_8), "AES");
                        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
                        cipher.init(2, secretKeySpec);
                        return new String(cipher.doFinal(bArrDecode), StandardCharsets.UTF_8);
                    } catch (Exception unused) {
                        return "";
                    }
                }

                public static Integer t(int i, HashMap map, Integer num, int i2) {
                    map.put(num, Integer.valueOf(i));
                    return Integer.valueOf(i2);
                }

                public static String u(String str) {
                    return (str == null || str.length() <= 1) ? str : str.substring(0, str.length() - 1);
                }

                public static boolean v(String str) {
                    try {
                        String host = Uri.parse(str).getHost();
                        String[] strArr = {"iqiyi.com", "v.qq.com", "youku.com", "le.com", "tudou.com", "mgtv.com", "sohu.com", "acfun.cn", "bilibili.com", "baofeng.com", "pptv.com", "www.miguvideo.com", "www.ixigua.com", "vip.1905.com", "www.fun.tv", "m.fun.tv"};
                        for (int i = 0; i < 16; i++) {
                            if (host.contains(strArr[i]) && (!"iqiyi.com".equals(strArr[i]) || str.contains("iqiyi.com/a_") || str.contains("iqiyi.com/w_") || str.contains("iqiyi.com/v_"))) {
                                return true;
                            }
                        }
                        return false;
                    } catch (Exception unused) {
                        return false;
                    }
                }

                public static com.github.catvod.spider.merge.p028c.c w(ArrayList arrayList) {
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    cVar.z(arrayList);
                    return cVar;
                }

                public static String x() {
                    return com.github.catvod.spider.merge.p028c.c.i(new ArrayList());
                }

                public static String y(ArrayList arrayList, int i, int i2, int i3, int i4) {
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    cVar.z(arrayList);
                    cVar.r(i, i2, i3, i4);
                    return cVar.toString();
                }
            }
