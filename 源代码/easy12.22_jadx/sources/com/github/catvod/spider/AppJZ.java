            package com.github.catvod.spider;

            import android.content.Context;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.crawler.SpiderDebug;
            import java.io.ByteArrayOutputStream;
            import java.io.IOException;
            import java.io.InputStream;
            import java.io.OutputStream;
            import java.net.HttpURLConnection;
            import java.net.URL;
            import java.nio.charset.StandardCharsets;
            import java.security.KeyFactory;
            import java.security.SecureRandom;
            import java.security.interfaces.RSAPublicKey;
            import java.security.spec.X509EncodedKeySpec;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import java.util.UUID;
            import java.util.regex.Pattern;
            import javax.crypto.Cipher;
            import javax.crypto.spec.IvParameterSpec;
            import javax.crypto.spec.SecretKeySpec;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
/* 61 */    public class AppJZ extends Spider {
                private static final String COMMON_KEY = "ed5fdsgucxumegqa";
                private static final String DEF_DATA_IV = "OC1A06E197EF10CF3F6058CA7A803B5E";
                private static final String DEF_DATA_KEY = "OW1WBLFZCLJ0WTNJCDMYEGXWYVP3PT0=";
                private static final String DEF_FALLBACK = "http://103.36.167.27:18004";
                private static final String DEF_HOST = "http://202.189.6.51:18004";
                private static final String DEF_PKG = "com.mxj.wylcjbxyx";
                private static final String DEF_PUBLIC_KEY = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCr8SzZhjYy+rsya1K09t8d2K50pWFoBkgUqMpKOiW+3IEVKd4eTdvg9RSOjQ82kypL6R9BnsmrS1V8s4PVDwjQbUtYhTPPC9Hz16qY7rpD6m0d2vr09/UpWQ5uOy9PR0QTrsioveZ+DIe9jc3C+zBCu/kZSY/R8stwJoiitki3gwIDAQAB";
                private static final String DEF_SITE = "https://123-1349250429.cos.ap-shanghai.myqcloud.com/app.txt";
                private static final String DEF_VERSION = "3.0.2.3";
                private static final String RANDOM_CHARS = "1234567890ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
                private static final String UA = "okhttp/3.12.1";
                private static final Pattern VIDEO_RE = Pattern.compile("(?i)\\.(?:mp4|m3u8|flv|mkv|avi|ts|mov|mpd|m4a|wmv)(?:\\?.*)?$");
                private static final char[] B64C = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
                private String host = DEF_HOST;
                private String publicKey = DEF_PUBLIC_KEY;
                private String dataKey = DEF_DATA_KEY;
                private String dataIv = DEF_DATA_IV;
                private String pkg = DEF_PKG;
                private String appName = "橘汁";
                private String version = DEF_VERSION;
                private String site = DEF_SITE;
                private String fallback = DEF_FALLBACK;
                private String dynamicKey = "";

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

/* 62 */        private static String textOf(Object obj) {
                    return obj == null ? "" : String.valueOf(obj);
                }

/* 66 */        private static boolean empty(Object obj) {
                    return obj == null || String.valueOf(obj).length() == 0;
                }

/* 72 */        private static byte[] varint(long j) {
/* 73 */            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (j > 127) {
/* 76 */                byteArrayOutputStream.write((int) ((127 & j) | 128));
                        j >>>= 7;
                    }
/* 79 */            byteArrayOutputStream.write((int) j);
/* 80 */            return byteArrayOutputStream.toByteArray();
                }

/* 83 */        private static byte[] pbInt(int i, long j) {
/* 84 */            byte[] bArrVarint = varint(((long) i) << 3);
/* 85 */            byte[] bArrVarint2 = varint(j);
/* 86 */            byte[] bArr = new byte[bArrVarint.length + bArrVarint2.length];
/* 87 */            System.arraycopy(bArrVarint, 0, bArr, 0, bArrVarint.length);
/* 88 */            System.arraycopy(bArrVarint2, 0, bArr, bArrVarint.length, bArrVarint2.length);
                    return bArr;
                }

/* 92 */        private static byte[] pbBytes(int i, byte[] bArr) {
/* 93 */            byte[] bArrVarint = varint((((long) i) << 3) | 2);
/* 94 */            byte[] bArrVarint2 = varint(bArr.length);
/* 95 */            byte[] bArr2 = new byte[bArrVarint.length + bArrVarint2.length + bArr.length];
/* 97 */            System.arraycopy(bArrVarint, 0, bArr2, 0, bArrVarint.length);
/* 98 */            int length = bArrVarint.length;
/* 99 */            System.arraycopy(bArrVarint2, 0, bArr2, length, bArrVarint2.length);
/* 101 */           System.arraycopy(bArr, 0, bArr2, length + bArrVarint2.length, bArr.length);
                    return bArr2;
                }

/* 105 */       private static byte[] pbBytes(int i, String str) {
/* 106 */           return pbBytes(i, str.getBytes(StandardCharsets.UTF_8));
                }

/* 111 */       private static long readVarintL(byte[] bArr, int[] iArr) {
/* 112 */           int i = iArr[0];
                    long j = 0;
                    int i2 = 0;
/* 113 */           while (i < bArr.length) {
                        int i3 = i + 1;
/* 114 */               byte b = bArr[i];
                        j |= ((long) (b & 127)) << i2;
                        if ((b & 128) == 0) {
/* 117 */                   iArr[0] = i3;
                            return j;
                        }
                        i2 += 7;
                        if (i2 > 70) {
/* 121 */                   throw new IllegalArgumentException("bad protobuf varint");
                        }
                        i = i3;
                    }
/* 123 */           throw new IllegalArgumentException("truncated protobuf varint");
                }

/* 126 */       private static int readVarint(byte[] bArr, int[] iArr) {
/* 127 */           return (int) readVarintL(bArr, iArr);
                }

/* 131 */       private static Map<Integer, List<byte[]>> pbParse(byte[] bArr) {
                    byte[] bArr2;
                    byte[] bytes;
/* 132 */           HashMap map = new HashMap();
/* 133 */           int[] iArr = {0};
/* 134 */           while (iArr[0] < bArr.length) {
/* 135 */               int varint = readVarint(bArr, iArr);
                        int i = varint >>> 3;
                        int i2 = varint & 7;
                        if (i2 == 0) {
/* 141 */                   bytes = String.valueOf(readVarintL(bArr, iArr)).getBytes(StandardCharsets.UTF_8);
                        } else {
                            if (i2 == 1) {
/* 143 */                       bArr2 = new byte[8];
/* 144 */                       System.arraycopy(bArr, iArr[0], bArr2, 0, 8);
/* 145 */                       iArr[0] = iArr[0] + 8;
                            } else if (i2 == 2) {
/* 147 */                       int varint2 = readVarint(bArr, iArr);
/* 148 */                       bArr2 = new byte[varint2];
/* 149 */                       System.arraycopy(bArr, iArr[0], bArr2, 0, varint2);
/* 150 */                       iArr[0] = iArr[0] + varint2;
                            } else if (i2 == 5) {
/* 152 */                       bArr2 = new byte[4];
/* 153 */                       System.arraycopy(bArr, iArr[0], bArr2, 0, 4);
/* 154 */                       iArr[0] = iArr[0] + 4;
                            } else {
/* 156 */                       throw new IllegalArgumentException("unsupported wire type " + i2);
                            }
                            bytes = bArr2;
                        }
/* 158 */               List arrayList = (List) map.get(Integer.valueOf(i));
                        if (arrayList == null) {
/* 160 */                   arrayList = new ArrayList();
/* 161 */                   map.put(Integer.valueOf(i), arrayList);
                        }
/* 163 */               arrayList.add(bytes);
                    }
                    return map;
                }

/* 168 */       private static byte[] first(Map<Integer, List<byte[]>> map, int i) {
/* 169 */           List<byte[]> list = map.get(Integer.valueOf(i));
                    return (list == null || list.isEmpty()) ? new byte[0] : list.get(0);
                }

/* 173 */       private static List<byte[]> all(Map<Integer, List<byte[]>> map, int i) {
/* 174 */           List<byte[]> list = map.get(Integer.valueOf(i));
                    return list == null ? new ArrayList() : list;
                }

/* 178 */       private static String bts(byte[] bArr) {
                    return bArr == null ? "" : new String(bArr, StandardCharsets.UTF_8);
                }

/* 184 */       private static byte[] aesEcb(String str, String str2) throws Exception {
/* 185 */           Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
/* 186 */           cipher.init(1, new SecretKeySpec(str2.getBytes(StandardCharsets.UTF_8), "AES"));
/* 187 */           return cipher.doFinal(str.getBytes(StandardCharsets.UTF_8));
                }

/* 190 */       private static String aesEcbB64(String str, String str2) throws Exception {
/* 191 */           return b64encode(aesEcb(str, str2));
                }

/* 194 */       private static String aesEcbDecB64(String str, String str2) throws Exception {
/* 195 */           Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
/* 196 */           cipher.init(2, new SecretKeySpec(str2.getBytes(StandardCharsets.UTF_8), "AES"));
/* 198 */           return new String(cipher.doFinal(b64decode(str)), StandardCharsets.UTF_8);
                }

/* 201 */       private static String aesCbcHex(String str, String str2) throws Exception {
/* 202 */           byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
/* 203 */           Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
/* 204 */           cipher.init(1, new SecretKeySpec(bytes, "AES"), new IvParameterSpec(bytes));
/* 205 */           StringBuilder sb = new StringBuilder();
                    for (byte b : cipher.doFinal(str.getBytes(StandardCharsets.UTF_8))) {
                        sb.append(String.format("%02x", Byte.valueOf(b)));
                    }
/* 207 */           return sb.toString();
                }

/* 210 */       private static String rsaEncrypt(String str, String str2) throws Exception {
/* 212 */           RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(b64decode(str2)));
/* 213 */           Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
/* 214 */           cipher.init(1, rSAPublicKey);
/* 215 */           return b64encode(cipher.doFinal(str.getBytes(StandardCharsets.UTF_8)));
                }

/* 220 */       private static String randomStr(int i) {
/* 221 */           SecureRandom secureRandom = new SecureRandom();
/* 222 */           StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < i - 1; i2++) {
/* 223 */               sb.append(RANDOM_CHARS.charAt(secureRandom.nextInt(62)));
                    }
/* 224 */           sb.append('=');
/* 225 */           return sb.toString();
                }

/* 228 */       private JSONObject device() {
                    String upperCase = UUID.randomUUID().toString().replace("-", "").toUpperCase();
/* 230 */           JSONObject jSONObject = new JSONObject();
                    try {
/* 240 */               jSONObject.put("country", "CN").put("vName", this.version).put("cpuId", "MT6893Z%2FCZA").put("young", 0).put("facturer", "Xiaomi").put("pkg", this.pkg).put("uuid", upperCase).put("resolution", "1080x2272").put("mac", "02%3A00%3A00%3A00%3A00%3A00").put("abid", "397").put("model", "M2012K11AC").put("plat", "android").put("udid", upperCase).put("dpi", "440").put("net", "1").put("lang", "zh").put("brand", "Xiaomi").put("density", "2.75").put("appName", this.appName).put("cpu", "arm64-v8a").put("chid", "10000").put("carrier", "%E8%81%94%E9%80%9A").put("_vOsCode", 30).put("vOs", "11").put("v", 1).put("tenantId", "").put("vApp", this.version.replace(".", "")).put("device", 0).put("androidID", upperCase.substring(0, 16).toLowerCase());
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }

/* 246 */       private HashMap<String, String> publicHeaders(boolean z) throws Exception {
/* 247 */           String str = this.dynamicKey.length() > 0 ? this.dynamicKey : this.publicKey;
/* 248 */           JSONObject jSONObjectDevice = device();
/* 249 */           long jCurrentTimeMillis = System.currentTimeMillis();
/* 250 */           String strRandomStr = randomStr(16);
/* 251 */           String strOptString = jSONObjectDevice.optString("vApp", "3019");
                    jSONObjectDevice.put("sig", rsaEncrypt(String.valueOf(jCurrentTimeMillis) + strRandomStr + (strOptString.length() != 0 ? strOptString : "3019"), str));
/* 254 */           jSONObjectDevice.put("random_str", strRandomStr);
/* 255 */           jSONObjectDevice.put("timestamp", Long.valueOf(jCurrentTimeMillis));
                    String strAesEcbB64 = aesEcbB64(String.valueOf(jCurrentTimeMillis) + strRandomStr, this.dataIv);
/* 257 */           jSONObjectDevice.put("sig2", strAesEcbB64.substring(0, Math.min(8, strAesEcbB64.length())));
/* 258 */           jSONObjectDevice.put("sig3", strAesEcbB64.length() > 8 ? strAesEcbB64.substring(8) : "");
/* 259 */           String strAesCbcHex = aesCbcHex(jSONObjectDevice.toString(), COMMON_KEY);
/* 260 */           JSONObject jSONObject = new JSONObject();
/* 261 */           jSONObject.put("paramsData", strAesCbcHex);
/* 262 */           HashMap<String, String> map = new HashMap<>();
/* 263 */           map.put("User-Agent", UA);
/* 264 */           String str2 = "application/x-protobuf";
/* 264 */           map.put("Accept", z ? "application/x-protobuf" : "application/json");
                    if (!z) {
/* 265 */               str2 = "application/json; charset=utf-8";
                    }
                    map.put("Content-Type", str2);
/* 266 */           map.put("publicParams", jSONObject.toString());
                    return map;
                }

/* 270 */       private byte[] secureBody(Map<String, String> map) throws Exception {
/* 271 */           long jCurrentTimeMillis = System.currentTimeMillis();
/* 272 */           String strRandomStr = randomStr(8);
/* 273 */           String strRandomStr2 = randomStr(20);
/* 274 */           StringBuilder sb = new StringBuilder();
                    for (Map.Entry<String, String> entry : map.entrySet()) {
/* 276 */               String value = entry.getValue();
/* 277 */               if (value != null && value.length() != 0) {
/* 278 */                   if (sb.length() > 0) {
                                sb.append('&');
                            }
/* 279 */                   sb.append(entry.getKey()).append('=').append(value);
                        }
                    }
                    String str = strRandomStr + aesEcbB64(sb.toString() + jCurrentTimeMillis, this.dataKey);
/* 282 */           ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/* 283 */           byteArrayOutputStream.write(pbBytes(1, str.substring(0, Math.min(20, str.length()))));
                    byteArrayOutputStream.write(pbBytes(2, str.length() > 20 ? str.substring(20) : ""));
/* 285 */           byteArrayOutputStream.write(pbBytes(3, strRandomStr2));
/* 286 */           byteArrayOutputStream.write(pbInt(4, jCurrentTimeMillis));
/* 287 */           byteArrayOutputStream.write(pbBytes(5, strRandomStr));
/* 288 */           return byteArrayOutputStream.toByteArray();
                }

/* 293 */       private byte[] post(String str, byte[] bArr) throws Exception {
/* 294 */           if (this.host.length() == 0) {
/* 294 */               throw new IllegalStateException("橘汁接口域名获取失败");
                    }
                    IOException e = null;
                    for (int i = 0; i < 2; i++) {
                        try {
/* 298 */                   HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.host + str).openConnection();
/* 299 */                   httpURLConnection.setConnectTimeout(18000);
/* 300 */                   httpURLConnection.setReadTimeout(18000);
/* 301 */                   httpURLConnection.setRequestMethod("POST");
/* 302 */                   httpURLConnection.setDoOutput(true);
                            for (Map.Entry<String, String> entry : publicHeaders(true).entrySet()) {
                                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                            }
/* 304 */                   OutputStream outputStream = httpURLConnection.getOutputStream();
/* 305 */                   outputStream.write(bArr);
/* 306 */                   outputStream.close();
/* 307 */                   int responseCode = httpURLConnection.getResponseCode();
                            if (responseCode >= 400) {
/* 308 */                       throw new IOException("HTTP " + responseCode);
                            }
/* 309 */                   return readAll(httpURLConnection.getInputStream());
                        } catch (IOException e2) {
                            e = e2;
/* 312 */                   Thread.sleep(800L);
                        }
                    }
/* 315 */           throw e;
                }

/* 318 */       private JSONObject getJson(String str) throws Exception {
/* 319 */           if (this.host.length() == 0) {
/* 319 */               throw new IllegalStateException("橘汁接口域名获取失败");
                    }
                    IOException e = null;
                    for (int i = 0; i < 2; i++) {
                        try {
/* 323 */                   HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.host + str).openConnection();
/* 324 */                   httpURLConnection.setConnectTimeout(18000);
/* 325 */                   httpURLConnection.setReadTimeout(18000);
                            for (Map.Entry<String, String> entry : publicHeaders(false).entrySet()) {
                                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                            }
/* 327 */                   int responseCode = httpURLConnection.getResponseCode();
                            if (responseCode >= 400) {
/* 328 */                       throw new IOException("HTTP " + responseCode);
                            }
/* 329 */                   return new JSONObject(bts(readAll(httpURLConnection.getInputStream())));
                        } catch (IOException e2) {
                            e = e2;
/* 332 */                   Thread.sleep(800L);
                        }
                    }
/* 335 */           throw e;
                }

/* 338 */       private static byte[] readAll(InputStream inputStream) throws Exception {
/* 339 */           ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/* 340 */           byte[] bArr = new byte[8192];
                    while (true) {
/* 342 */               int i = inputStream.read(bArr);
                        if (i <= 0) {
/* 343 */                   inputStream.close();
/* 344 */                   return byteArrayOutputStream.toByteArray();
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                }

/* 347 */       private byte[] apiData(byte[] bArr) {
/* 348 */           return first(pbParse(bArr), 3);
                }

/* 354 */       public void init(Context context, String str) {
                    String strTrim = str == null ? "" : str.trim();
/* 356 */           if (strTrim.startsWith("{")) {
                        try {
/* 358 */                   JSONObject jSONObject = new JSONObject(strTrim);
/* 360 */                   String strTrim2 = jSONObject.optString("host", "").trim();
/* 361 */                   if (strTrim2.length() > 0) {
                                this.host = strTrim2;
                            }
/* 362 */                   JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("fallbackHosts");
/* 363 */                   if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
/* 364 */                       StringBuilder sb = new StringBuilder();
/* 365 */                       for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
/* 366 */                           if (sb.length() > 0) {
                                        sb.append(',');
                                    }
/* 367 */                           sb.append(textOf(jSONArrayOptJSONArray.opt(i)).trim());
                                }
/* 369 */                       this.fallback = sb.toString();
                            } else {
/* 371 */                       String strTrim3 = jSONObject.optString("fallbackHosts", "").trim();
/* 372 */                       if (strTrim3.length() > 0) {
                                    this.fallback = strTrim3;
                                }
                            }
/* 374 */                   String strTrim4 = jSONObject.optString("publicKey", "").trim();
/* 375 */                   if (strTrim4.length() > 0) {
                                this.publicKey = strTrim4;
                            }
/* 376 */                   String strTrim5 = jSONObject.optString("dataKey", "").trim();
/* 377 */                   if (strTrim5.length() > 0) {
                                this.dataKey = strTrim5;
                            }
/* 378 */                   String strTrim6 = jSONObject.optString("dataIv", "").trim();
/* 379 */                   if (strTrim6.length() > 0) {
                                this.dataIv = strTrim6;
                            }
/* 380 */                   String strTrim7 = jSONObject.optString("pkg", "").trim();
/* 381 */                   if (strTrim7.length() > 0) {
                                this.pkg = strTrim7;
                            }
/* 382 */                   String strTrim8 = jSONObject.optString("appName", "").trim();
/* 383 */                   if (strTrim8.length() > 0) {
                                this.appName = strTrim8;
                            }
/* 384 */                   String strTrim9 = jSONObject.optString("version", "").trim();
/* 385 */                   if (strTrim9.length() > 0) {
                                this.version = strTrim9;
                            }
/* 386 */                   String strTrim10 = jSONObject.optString("site", "").trim();
/* 387 */                   if (strTrim10.length() > 0) {
                                this.site = strTrim10;
                            }
                        } catch (Throwable unused) {
                        }
                    }
/* 393 */           ArrayList<String> arrayList = new ArrayList();
/* 394 */           String strTrim11 = this.host.trim();
/* 395 */           if (strTrim11.length() > 0) {
/* 396 */               while (strTrim11.endsWith("/")) {
                            strTrim11 = strTrim11.substring(0, strTrim11.length() - 1);
                        }
/* 397 */               arrayList.add(strTrim11);
                    }
                    for (String str2 : this.fallback.split(",")) {
/* 400 */               String strTrim12 = str2.trim();
/* 401 */               while (strTrim12.endsWith("/")) {
                            strTrim12 = strTrim12.substring(0, strTrim12.length() - 1);
                        }
/* 402 */               if (strTrim12.length() > 0 && !arrayList.contains(strTrim12)) {
                            arrayList.add(strTrim12);
                        }
                    }
/* 404 */           if (this.site.length() > 0) {
                        try {
/* 406 */                   HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.site).openConnection();
/* 407 */                   httpURLConnection.setConnectTimeout(12000);
/* 408 */                   httpURLConnection.setReadTimeout(12000);
/* 409 */                   httpURLConnection.setRequestProperty("User-Agent", UA);
/* 411 */                   String strTrim13 = new JSONObject(bts(readAll(httpURLConnection.getInputStream()))).optString("domain", "").trim();
/* 412 */                   while (strTrim13.endsWith("/")) {
                                strTrim13 = strTrim13.substring(0, strTrim13.length() - 1);
                            }
/* 413 */                   if (strTrim13.length() > 0 && !arrayList.contains(strTrim13)) {
                                arrayList.add(strTrim13);
                            }
                        } catch (Throwable unused2) {
                        }
                    }
/* 419 */           this.host = "";
/* 420 */           Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
/* 421 */               this.host = (String) it.next();
                        try {
/* 423 */                   loadDynamicKey();
                        } catch (Throwable unused3) {
/* 425 */                   this.dynamicKey = "";
                        }
/* 427 */               if (this.dynamicKey.length() > 0) {
                            return;
                        }
                    }
                    for (String str3 : arrayList) {
                        try {
/* 432 */                   HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str3 + "/api/v3/drama/getCategory?orderBy=type_id").openConnection();
/* 433 */                   httpURLConnection2.setConnectTimeout(10000);
/* 434 */                   httpURLConnection2.setReadTimeout(10000);
                            for (Map.Entry<String, String> entry : publicHeaders(false).entrySet()) {
                                httpURLConnection2.setRequestProperty(entry.getKey(), entry.getValue());
                            }
/* 436 */                   if (httpURLConnection2.getResponseCode() < 400 && bts(readAll(httpURLConnection2.getInputStream())).replace(" ", "").startsWith("{\"code\":200")) {
/* 440 */                       this.host = str3;
                                return;
                            }
                        } catch (Throwable unused4) {
                        }
                    }
/* 447 */           if (!arrayList.isEmpty()) {
                        this.host = (String) arrayList.get(0);
                    }
                    SpiderDebug.log("AppJZ init host=" + this.host + " dynamicKey=" + (this.dynamicKey.length() > 0));
                }

/* 451 */       private void loadDynamicKey() throws Exception {
/* 452 */           long jCurrentTimeMillis = System.currentTimeMillis();
/* 453 */           String strRandomStr = randomStr(16);
/* 454 */           ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/* 455 */           byteArrayOutputStream.write(pbInt(1, jCurrentTimeMillis));
                    byteArrayOutputStream.write(pbBytes(2, rsaEncrypt(String.valueOf(jCurrentTimeMillis) + strRandomStr, this.publicKey)));
/* 457 */           byteArrayOutputStream.write(pbBytes(3, randomStr(16)));
/* 458 */           byteArrayOutputStream.write(pbBytes(4, strRandomStr));
/* 459 */           byteArrayOutputStream.write(pbBytes(5, randomStr(16)));
/* 460 */           Map<Integer, List<byte[]>> mapPbParse = pbParse(apiData(post("/api/v5/find/app/zone", byteArrayOutputStream.toByteArray())));
/* 461 */           StringBuilder sb = new StringBuilder();
/* 462 */           int[] iArr = {2, 3, 4, 5};
                    for (int i = 0; i < 4; i++) {
                        sb.append(bts(first(mapPbParse, iArr[i])));
                    }
/* 463 */           this.dynamicKey = sb.toString();
                }

/* 471 */       public boolean isVideoFormat(String str) {
                    return str != null && VIDEO_RE.matcher(str).find();
                }

/* 479 */       private static String b64encode(byte[] bArr) {
/* 480 */           StringBuilder sb = new StringBuilder(((bArr.length + 2) / 3) * 4);
/* 481 */           for (int i = 0; i < bArr.length; i += 3) {
/* 482 */               byte b = bArr[i];
                        int i2 = b & 255;
                        int i3 = i + 1;
/* 483 */               int i4 = i3 < bArr.length ? bArr[i3] & 255 : 0;
                        int i5 = i + 2;
/* 484 */               int i6 = i5 < bArr.length ? bArr[i5] & 255 : 0;
/* 485 */               char[] cArr = B64C;
                        sb.append(cArr[i2 >> 2]);
/* 486 */               sb.append(cArr[((b & 3) << 4) | (i4 >> 4)]);
                        char c = '=';
/* 487 */               sb.append(i3 < bArr.length ? cArr[((i4 & 15) << 2) | (i6 >> 6)] : '=');
/* 488 */               if (i5 < bArr.length) {
                            c = cArr[i6 & 63];
                        }
                        sb.append(c);
                    }
/* 490 */           return sb.toString();
                }

/* 493 */       private static byte[] b64decode(String str) {
/* 494 */           StringBuilder sb = new StringBuilder(str.length());
/* 495 */           for (int i = 0; i < str.length(); i++) {
/* 496 */               char cCharAt = str.charAt(i);
                        if (cCharAt > ' ' && cCharAt != '\r' && cCharAt != '\n') {
/* 497 */                   sb.append(cCharAt);
                        }
                    }
/* 499 */           String string = sb.toString();
/* 500 */           int iIndexOf = string.indexOf(61);
                    if (iIndexOf >= 0) {
/* 501 */               string = string.substring(0, iIndexOf);
                    }
/* 502 */           int[] iArr = new int[128];
                    int i2 = 0;
                    while (true) {
/* 503 */               char[] cArr = B64C;
                        if (i2 >= cArr.length) {
                            break;
                        }
                        iArr[cArr[i2]] = i2;
                        i2++;
                    }
/* 504 */           int length = (string.length() * 3) / 4;
/* 505 */           if (string.length() % 4 == 2) {
                        length++;
                    } else if (string.length() % 4 == 3) {
                        length += 2;
                    }
/* 507 */           byte[] bArr = new byte[length];
                    int i3 = 0;
                    int i4 = 0;
                    int i5 = 0;
/* 509 */           for (int i6 = 0; i6 < string.length(); i6++) {
/* 510 */               i3 = (i3 << 6) | iArr[string.charAt(i6)];
                        int i7 = i4 + 6;
                        if (i7 >= 8) {
                            i4 -= 2;
/* 514 */                   bArr[i5] = (byte) ((i3 >> i4) & 255);
                            i5++;
                        } else {
                            i4 = i7;
                        }
                    }
                    return bArr;
                }

/* 520 */       private JSONObject parseCover(byte[] bArr) {
/* 521 */           Map<Integer, List<byte[]>> mapPbParse = pbParse(bArr);
/* 522 */           JSONObject jSONObject = new JSONObject();
                    try {
/* 524 */               jSONObject.put("path", bts(first(mapPbParse, 1)));
/* 525 */               jSONObject.put("thumb", bts(first(mapPbParse, 2)));
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }

/* 531 */       private JSONObject parseDrama(byte[] bArr) {
/* 532 */           Map<Integer, List<byte[]>> mapPbParse = pbParse(bArr);
/* 533 */           JSONObject jSONObject = new JSONObject();
                    try {
/* 535 */               byte[] bArrFirst = first(mapPbParse, 2);
                        String strOptString = "";
/* 537 */               if (bArrFirst.length > 0) {
/* 538 */                   JSONObject cover = parseCover(bArrFirst);
/* 539 */                   String strOptString2 = cover.optString("thumb", "");
/* 540 */                   strOptString = strOptString2.length() == 0 ? cover.optString("path", "") : strOptString2;
                        }
/* 542 */               byte[] bArrFirst2 = first(mapPbParse, 3);
/* 544 */               jSONObject.put("vod_id", bArrFirst2.length == 0 ? "0" : bts(bArrFirst2));
/* 545 */               jSONObject.put("vod_name", bts(first(mapPbParse, 5)));
/* 546 */               jSONObject.put("vod_pic", strOptString);
/* 547 */               jSONObject.put("vod_remarks", bts(first(mapPbParse, 13)));
/* 548 */               jSONObject.put("vod_year", bts(first(mapPbParse, 14)));
/* 549 */               jSONObject.put("vod_area", bts(first(mapPbParse, 1)));
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }

/* 555 */       private JSONArray parseDramaPage(byte[] bArr) {
/* 556 */           Map<Integer, List<byte[]>> mapPbParse = pbParse(apiData(bArr));
/* 557 */           JSONArray jSONArray = new JSONArray();
/* 558 */           Iterator<byte[]> it = all(mapPbParse, 1).iterator();
                    while (it.hasNext()) {
                        jSONArray.put(parseDrama(it.next()));
                    }
                    return jSONArray;
                }

/* 563 */       private void appendVod(JSONArray jSONArray, JSONObject jSONObject) throws Exception {
                    String strOptString;
/* 564 */           JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("coverImage");
                    if (jSONObjectOptJSONObject == null) {
/* 565 */               jSONObjectOptJSONObject = jSONObject.optJSONObject("cover");
                    }
                    if (jSONObjectOptJSONObject != null) {
/* 566 */               strOptString = jSONObjectOptJSONObject.optString("path", "");
/* 568 */               if (strOptString.length() == 0) {
/* 566 */                   strOptString = jSONObjectOptJSONObject.optString("thumb", "");
                        }
/* 569 */               if (strOptString.length() == 0) {
/* 566 */                   strOptString = jSONObjectOptJSONObject.optString("url", "");
                        }
                    } else {
/* 566 */               strOptString = "";
                    }
/* 571 */           JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("vod_id", textOf(textOf(jSONObject.opt("id")).length() > 0 ? jSONObject.opt("id") : jSONObject.opt("vod_id")));
/* 573 */           jSONObject2.put("vod_name", jSONObject.optString("name", "").length() > 0 ? jSONObject.optString("name") : jSONObject.optString("vod_name"));
/* 574 */           jSONObject2.put("vod_pic", strOptString);
/* 575 */           jSONObject2.put("vod_remarks", jSONObject.optString("remark", "").length() > 0 ? jSONObject.optString("remark") : jSONObject.optString("vod_remarks"));
/* 576 */           jSONArray.put(jSONObject2);
                }

/* 583 */       public String homeContent(boolean z) {
                    Object obj;
                    Object obj2;
                    JSONArray jSONArray;
                    int i;
                    String str;
                    String str2;
                    String str3;
                    JSONObject jSONObject;
                    JSONObject jSONObject2;
                    String[] strArr;
                    String str4;
                    String str5;
                    String str6;
                    JSONObject jSONObject3;
                    AppJZ appJZ = this;
                    String str7 = "extend_sort";
                    String str8 = "data";
                    String str9 = "year";
                    String str10 = "area";
                    String str11 = "lang";
                    String str12 = "name";
                    try {
                        JSONObject json = appJZ.getJson("/api/v3/drama/getCategory?orderBy=type_id");
/* 585 */               JSONArray jSONArray2 = new JSONArray();
/* 586 */               JSONObject jSONObject4 = new JSONObject();
/* 587 */               JSONArray jSONArrayOptJSONArray = json.optJSONArray("data");
                        if (jSONArrayOptJSONArray != null) {
/* 584 */                   String str13 = "value";
                            JSONObject jSONObject5 = jSONObject4;
                            int i2 = 0;
/* 589 */                   while (i2 < jSONArrayOptJSONArray.length()) {
/* 590 */                       JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                                if (jSONObjectOptJSONObject == null) {
                                    jSONArray = jSONArrayOptJSONArray;
                                    i = i2;
                                } else {
                                    jSONArray = jSONArrayOptJSONArray;
/* 592 */                           String strOptString = jSONObjectOptJSONObject.optString(str12, "");
                                    i = i2;
/* 593 */                           if (!strOptString.equals("公告")) {
/* 594 */                               String strTextOf = textOf(jSONObjectOptJSONObject.opt("id"));
/* 595 */                               if (strTextOf.length() != 0) {
/* 596 */                                   JSONObject jSONObject6 = new JSONObject();
                                            String str14 = str12;
/* 597 */                                   jSONObject6.put("type_id", strTextOf);
/* 598 */                                   jSONObject6.put("type_name", strOptString);
/* 599 */                                   jSONArray2.put(jSONObject6);
/* 601 */                                   JSONArray jSONArray3 = new JSONArray();
                                            try {
/* 604 */                                       JSONObject jSONObjectOptJSONObject2 = appJZ.getJson("/api/ex/v3/drama/typeExtend?cate=" + strTextOf).optJSONObject(str8);
                                                if (jSONObjectOptJSONObject2 != null) {
/* 606 */                                           String[][] strArr2 = new String[5][];
                                                    str8 = str8;
                                                    try {
                                                        strArr2[0] = new String[]{"movieClass", "class", "类型"};
                                                        strArr2[1] = new String[]{str10, str10, "地区"};
                                                        strArr2[2] = new String[]{str11, str11, "语言"};
                                                        strArr2[3] = new String[]{str9, str9, "年份"};
                                                        strArr2[4] = new String[]{"extendSort", str7, "排序"};
                                                        int i3 = 0;
                                                        while (i3 < 5) {
/* 613 */                                                   String[] strArr3 = strArr2[i3];
                                                            String[][] strArr4 = strArr2;
/* 614 */                                                   String strOptString2 = jSONObjectOptJSONObject2.optString(strArr3[0], "");
/* 615 */                                                   if (strOptString2.length() > 0) {
                                                                jSONObject3 = jSONObjectOptJSONObject2;
/* 616 */                                                       JSONArray jSONArray4 = new JSONArray();
                                                                jSONArray2 = jSONArray2;
                                                                try {
/* 617 */                                                           String[] strArrSplit = strOptString2.split(",");
                                                                    int length = strArrSplit.length;
                                                                    str = strTextOf;
                                                                    int i4 = 0;
                                                                    while (i4 < length) {
                                                                        int i5 = length;
                                                                        try {
                                                                            String str15 = strArrSplit[i4];
/* 618 */                                                                   if (str15.length() != 0) {
/* 619 */                                                                       JSONObject jSONObject7 = new JSONObject();
/* 620 */                                                                       jSONObject7.put("n", str15).put("v", str15);
/* 621 */                                                                       jSONArray4.put(jSONObject7);
                                                                            }
                                                                            try {
                                                                                i4++;
                                                                                length = i5;
                                                                                strArrSplit = strArrSplit;
                                                                                str7 = str7;
                                                                            } catch (Throwable unused) {
                                                                            }
                                                                        } catch (Throwable unused2) {
                                                                            str7 = str7;
                                                                        }
                                                                    }
                                                                    str7 = str7;
/* 623 */                                                           if (jSONArray4.length() > 0) {
/* 624 */                                                               JSONObject jSONObject8 = new JSONObject();
                                                                        str2 = str14;
                                                                        try {
/* 625 */                                                                   JSONObject jSONObjectPut = jSONObject8.put("key", strArr3[1]).put(str2, strArr3[2]);
                                                                            str3 = str13;
                                                                            try {
                                                                                jSONObjectPut.put(str3, jSONArray4);
/* 626 */                                                                       jSONArray3.put(jSONObject8);
                                                                            } catch (Throwable unused3) {
                                                                            }
                                                                        } catch (Throwable unused4) {
                                                                            str3 = str13;
                                                                        }
                                                                    }
                                                                    i3++;
                                                                    str13 = str3;
                                                                    str14 = str2;
                                                                    strArr2 = strArr4;
                                                                    jSONObjectOptJSONObject2 = jSONObject3;
                                                                    jSONArray2 = jSONArray2;
                                                                    strTextOf = str;
                                                                    str7 = str7;
                                                                } catch (Throwable unused5) {
                                                                    str7 = str7;
                                                                    str = strTextOf;
                                                                }
                                                            } else {
                                                                str7 = str7;
                                                                jSONObject3 = jSONObjectOptJSONObject2;
                                                                jSONArray2 = jSONArray2;
                                                                str = strTextOf;
                                                            }
                                                            str3 = str13;
                                                            str2 = str14;
                                                            i3++;
                                                            str13 = str3;
                                                            str14 = str2;
                                                            strArr2 = strArr4;
                                                            jSONObjectOptJSONObject2 = jSONObject3;
                                                            jSONArray2 = jSONArray2;
                                                            strTextOf = str;
                                                            str7 = str7;
                                                        }
                                                    } catch (Throwable unused6) {
                                                    }
                                                    str7 = str7;
                                                } else {
                                                    str7 = str7;
                                                    str8 = str8;
                                                }
                                            } catch (Throwable unused7) {
                                            }
                                            jSONArray2 = jSONArray2;
                                            str = strTextOf;
                                            str3 = str13;
                                            str2 = str14;
/* 633 */                                   if (jSONArray3.length() == 0) {
/* 634 */                                       String strOptString3 = jSONObjectOptJSONObject.optString("converUrl", "");
/* 636 */                                       if (strOptString3.length() > 0) {
                                                    try {
/* 638 */                                               jSONObject = new JSONObject(strOptString3);
                                                    } catch (Throwable unused8) {
                                                        jSONObject = null;
                                                    }
                                                } else {
                                                    jSONObject = null;
                                                }
                                                if (jSONObject != null) {
/* 643 */                                           String[] strArr5 = {"class", str11, str10, str9, str7};
                                                    int i6 = 0;
                                                    while (i6 < 5) {
                                                        String str16 = strArr5[i6];
/* 644 */                                               String strOptString4 = jSONObject.optString(str16, "");
/* 645 */                                               if (strOptString4.length() > 0) {
                                                            jSONObject2 = jSONObject;
/* 646 */                                                   JSONArray jSONArray5 = new JSONArray();
                                                            strArr = strArr5;
/* 647 */                                                   String[] strArrSplit2 = strOptString4.split("\\|");
                                                            int length2 = strArrSplit2.length;
                                                            str4 = str9;
                                                            int i7 = 0;
                                                            while (i7 < length2) {
                                                                String str17 = str10;
                                                                String str18 = strArrSplit2[i7];
/* 648 */                                                       if (str18.length() != 0) {
/* 649 */                                                           JSONObject jSONObject9 = new JSONObject();
/* 650 */                                                           jSONObject9.put("n", str18).put("v", str18);
/* 651 */                                                           jSONArray5.put(jSONObject9);
                                                                }
                                                                i7++;
                                                                str10 = str17;
                                                                strArrSplit2 = strArrSplit2;
                                                                str11 = str11;
                                                            }
                                                            str5 = str10;
                                                            str6 = str11;
/* 653 */                                                   if (jSONArray5.length() > 0) {
/* 654 */                                                       JSONObject jSONObject10 = new JSONObject();
/* 655 */                                                       jSONObject10.put("key", str16).put(str2, str16).put(str3, jSONArray5);
/* 656 */                                                       jSONArray3.put(jSONObject10);
                                                            }
                                                        } else {
                                                            jSONObject2 = jSONObject;
                                                            strArr = strArr5;
                                                            str4 = str9;
                                                            str5 = str10;
                                                            str6 = str11;
                                                        }
                                                        i6++;
                                                        jSONObject = jSONObject2;
                                                        strArr5 = strArr;
                                                        str9 = str4;
                                                        str10 = str5;
                                                        str11 = str6;
                                                    }
                                                }
                                            }
                                            str9 = str9;
                                            str10 = str10;
                                            str11 = str11;
/* 662 */                                   if (jSONArray3.length() > 0) {
                                                jSONObject5 = jSONObject5;
                                                jSONObject5.put(str, jSONArray3);
                                            } else {
                                                jSONObject5 = jSONObject5;
                                            }
                                        }
                                        i2 = i + 1;
                                        jSONObject5 = jSONObject5;
                                        str13 = str3;
                                        str12 = str2;
                                        jSONArrayOptJSONArray = jSONArray;
                                        str9 = str9;
                                        str10 = str10;
                                        str11 = str11;
                                        str8 = str8;
                                        jSONArray2 = jSONArray2;
                                        str7 = str7;
                                        appJZ = this;
                                    }
                                }
                                str3 = str13;
                                str2 = str12;
                                i2 = i + 1;
                                jSONObject5 = jSONObject5;
                                str13 = str3;
                                str12 = str2;
                                jSONArrayOptJSONArray = jSONArray;
                                str9 = str9;
                                str10 = str10;
                                str11 = str11;
                                str8 = str8;
                                jSONArray2 = jSONArray2;
                                str7 = str7;
                                appJZ = this;
                            }
                            obj2 = jSONObject5;
                            obj = jSONArray2;
                        } else {
                            obj = jSONArray2;
                            obj2 = jSONObject4;
                        }
/* 665 */               JSONObject jSONObject11 = new JSONObject();
/* 666 */               jSONObject11.put("class", obj);
/* 667 */               jSONObject11.put("filters", obj2);
/* 668 */               return jSONObject11.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppJZ homeContent: " + String.valueOf(th));
/* 671 */               return "{\"class\":[],\"filters\":{}}";
                    }
                }

/* 676 */       public String homeVideoContent() {
                    String str;
                    JSONArray jSONArrayOptJSONArray;
                    JSONArray jSONArrayOptJSONArray2;
                    JSONArray jSONArray;
                    JSONArray jSONArrayOptJSONArray3;
                    JSONArray jSONArray2 = new JSONArray();
                    try {
/* 682 */               Object objOpt = getJson("/api/ex/v3/security/tag/list").opt("data");
/* 683 */               if (objOpt instanceof JSONArray) {
/* 684 */                   jSONArray = (JSONArray) objOpt;
                        } else {
/* 685 */                   if (objOpt instanceof JSONObject) {
/* 686 */                       jSONArrayOptJSONArray2 = new JSONArray();
/* 687 */                       jSONArrayOptJSONArray2.put(objOpt);
                            } else {
                                jSONArrayOptJSONArray2 = null;
                                if (objOpt != null) {
/* 689 */                           String strValueOf = String.valueOf(objOpt);
/* 690 */                           if (strValueOf.length() > 0) {
                                        try {
/* 692 */                                   jSONArrayOptJSONArray2 = new JSONArray(strValueOf);
                                        } catch (Throwable unused) {
                                        }
                                        if (jSONArrayOptJSONArray2 == null) {
                                            try {
/* 697 */                                       jSONArrayOptJSONArray2 = new JSONObject(strValueOf).optJSONArray("list");
                                            } catch (Throwable unused2) {
                                            }
                                        }
/* 701 */                               if (jSONArrayOptJSONArray2 == null && !strValueOf.isEmpty()) {
                                            try {
/* 704 */                                       jSONArrayOptJSONArray2 = new JSONArray(aesEcbDecB64(strValueOf, this.dataKey));
                                            } catch (Throwable unused3) {
                                            }
                                        }
/* 708 */                               if (jSONArrayOptJSONArray2 == null && !strValueOf.isEmpty()) {
                                            try {
/* 712 */                                       jSONArray = new JSONArray(aesEcbDecB64(aesEcbDecB64(strValueOf, this.dataKey), this.dataIv));
                                            } catch (Throwable unused4) {
                                                jSONArray = jSONArrayOptJSONArray2;
                                            }
                                        }
                                    }
                                }
                            }
                            jSONArray = jSONArrayOptJSONArray2;
                        }
                        if (jSONArray != null) {
/* 719 */                   for (int i = 0; i < jSONArray.length(); i++) {
/* 720 */                       JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null) {
/* 722 */                           if (jSONObjectOptJSONObject.has("vodList")) {
/* 723 */                               JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject.optJSONArray("vodList");
                                        if (jSONArrayOptJSONArray4 != null) {
/* 724 */                                   for (int i2 = 0; i2 < jSONArrayOptJSONArray4.length(); i2++) {
/* 725 */                                       JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray4.optJSONObject(i2);
                                                if (jSONObjectOptJSONObject2 != null) {
/* 726 */                                           appendVod(jSONArray2, jSONObjectOptJSONObject2);
                                                }
                                            }
                                        }
                                    } else {
/* 730 */                               JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject.optJSONArray("sections");
                                        if (jSONArrayOptJSONArray5 != null) {
/* 732 */                                   for (int i3 = 0; i3 < jSONArrayOptJSONArray5.length(); i3++) {
/* 733 */                                       JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray5.optJSONObject(i3);
                                                if (jSONObjectOptJSONObject3 != null && (jSONArrayOptJSONArray3 = jSONObjectOptJSONObject3.optJSONArray("vodList")) != null) {
/* 736 */                                           for (int i4 = 0; i4 < jSONArrayOptJSONArray3.length(); i4++) {
/* 737 */                                               JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray3.optJSONObject(i4);
                                                        if (jSONObjectOptJSONObject4 != null) {
/* 738 */                                                   appendVod(jSONArray2, jSONObjectOptJSONObject4);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
/* 744 */               if (jSONArray2.length() <= 0) {
/* 678 */                   str = "";
                        } else {
/* 745 */                   JSONObject jSONObject = new JSONObject();
/* 746 */                   jSONObject.put("list", jSONArray2);
/* 747 */                   return jSONObject.toString();
                        }
                    } catch (Throwable th) {
                        str = "推荐接口异常: " + String.valueOf(th);
                        SpiderDebug.log("AppJZ homeVideoContent: " + String.valueOf(th));
                    }
                    try {
/* 756 */               JSONArray jSONArrayOptJSONArray6 = new JSONObject(homeContent(false)).optJSONArray("class");
/* 757 */               if (jSONArrayOptJSONArray6 != null && jSONArrayOptJSONArray6.length() > 0) {
/* 758 */                   String strOptString = jSONArrayOptJSONArray6.getJSONObject(0).optString("type_id");
/* 759 */                   if (strOptString.length() > 0 && (jSONArrayOptJSONArray = new JSONObject(categoryContent(strOptString, "1", false, new HashMap<>())).optJSONArray("list")) != null && jSONArrayOptJSONArray.length() > 0) {
/* 763 */                       JSONObject jSONObject2 = new JSONObject();
/* 764 */                       jSONObject2.put("list", jSONArrayOptJSONArray);
/* 765 */                       return jSONObject2.toString();
                            }
                        }
                    } catch (Throwable th2) {
                        SpiderDebug.log("AppJZ homeVideoContent fallback: " + String.valueOf(th2));
                    }
/* 772 */           str.length();
/* 678 */           return "{\"list\":[]}".concat("");
                }

                /* JADX WARN: Code duplicated, block: B:45:0x00a2  */
/* 776 */       public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    int i;
                    String str3 = map != null ? map.get("extend_sort") : null;
/* 778 */           String str4 = map != null ? map.get("area") : null;
/* 779 */           String str5 = map != null ? map.get("lang") : null;
/* 780 */           String str6 = map != null ? map.get("class") : null;
/* 781 */           String str7 = map != null ? map.get("year") : null;
/* 782 */           LinkedHashMap linkedHashMap = new LinkedHashMap();
/* 783 */           linkedHashMap.put("pagesize", "21");
/* 784 */           linkedHashMap.put("typeId1", str);
/* 785 */           linkedHashMap.put("page", (str2 == null || str2.length() == 0) ? "1" : str2);
/* 786 */           if (str3 == null || str3.length() == 0) {
                        str3 = "最新";
                    }
                    linkedHashMap.put("vodOrderBy", str3);
                    if (str4 == null) {
/* 787 */               str4 = "";
                    }
                    linkedHashMap.put("vodArea", str4);
                    if (str5 == null) {
/* 787 */               str5 = "";
                    }
/* 788 */           linkedHashMap.put("vodLang", str5);
                    if (str6 == null) {
/* 787 */               str6 = "";
                    }
/* 789 */           linkedHashMap.put("vodClass", str6);
                    if (str7 == null) {
/* 787 */               str7 = "";
                    }
/* 790 */           linkedHashMap.put("vodYear", str7);
                    if (str2 == null) {
/* 785 */               str2 = "1";
                        i = Integer.parseInt(str2);
                    } else {
                        try {
/* 793 */                   if (str2.length() == 0) {
/* 785 */                       str2 = "1";
                            }
                            i = Integer.parseInt(str2);
                        } catch (Throwable unused) {
                            i = 1;
                        }
                    }
                    try {
/* 798 */               JSONArray dramaPage = parseDramaPage(post("/api/proto/v5/drama/list", secureBody(linkedHashMap)));
/* 799 */               JSONObject jSONObject = new JSONObject();
/* 800 */               jSONObject.put("list", dramaPage);
/* 801 */               jSONObject.put("page", i);
                        jSONObject.put("pagecount", (dramaPage.length() >= 21 ? 1 : 0) + i);
/* 803 */               jSONObject.put("limit", 21);
/* 804 */               jSONObject.put("total", 999999);
/* 805 */               return jSONObject.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppJZ categoryContent: " + String.valueOf(th));
/* 808 */               JSONObject jSONObject2 = new JSONObject();
                        try {
/* 810 */                   jSONObject2.put("list", new JSONArray());
/* 811 */                   jSONObject2.put("page", i);
/* 812 */                   jSONObject2.put("pagecount", 1);
/* 813 */                   jSONObject2.put("limit", 21);
/* 814 */                   jSONObject2.put("total", 0);
                        } catch (Throwable unused2) {
                        }
/* 817 */               return jSONObject2.toString();
                    }
                }

/* 823 */       public String detailContent(List<String> list) {
                    try {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
/* 825 */               linkedHashMap.put("id", list.get(0));
/* 827 */               Map<Integer, List<byte[]>> mapPbParse = pbParse(apiData(post("/api/proto/v5/drama/getDetail", secureBody(linkedHashMap))));
/* 828 */               byte[] bArrFirst = first(mapPbParse, 2);
                        String strOptString = "";
/* 830 */               if (bArrFirst.length > 0) {
/* 831 */                   JSONObject cover = parseCover(bArrFirst);
/* 832 */                   String strOptString2 = cover.optString("path", "");
/* 833 */                   strOptString = strOptString2.length() == 0 ? cover.optString("thumb", "") : strOptString2;
                        }
/* 835 */               LinkedHashMap linkedHashMap2 = new LinkedHashMap();
/* 836 */               Iterator<byte[]> it = all(mapPbParse, 29).iterator();
                        while (it.hasNext()) {
/* 837 */                   Map<Integer, List<byte[]>> mapPbParse2 = pbParse(it.next());
/* 838 */                   String strBts = bts(first(mapPbParse2, 2));
/* 839 */                   String strBts2 = bts(first(mapPbParse2, 4));
/* 840 */                   String strBts3 = bts(first(mapPbParse2, 9));
/* 841 */                   String strBts4 = bts(first(mapPbParse2, 10));
/* 843 */                   if (!isVideoFormat(strBts2)) {
/* 846 */                       JSONObject jSONObject = new JSONObject();
/* 847 */                       jSONObject.put("vodPlayFrom", strBts3);
/* 848 */                       jSONObject.put("playUrl", strBts2);
/* 849 */                       strBts2 = b64encode(jSONObject.toString().getBytes(StandardCharsets.UTF_8));
                            }
/* 851 */                   if (strBts4.length() <= 0) {
                                strBts4 = "橘汁";
                            }
/* 852 */                   List arrayList = (List) linkedHashMap2.get(strBts4);
                            if (arrayList == null) {
/* 854 */                       arrayList = new ArrayList();
/* 855 */                       linkedHashMap2.put(strBts4, arrayList);
                            }
/* 857 */                   if (strBts.length() <= 0) {
                                strBts = "播放";
                            }
                            arrayList.add(strBts + "$" + strBts2);
                        }
/* 859 */               JSONObject jSONObject2 = new JSONObject();
/* 860 */               jSONObject2.put("vod_id", list.get(0));
/* 861 */               jSONObject2.put("vod_name", bts(first(mapPbParse, 9)));
/* 862 */               jSONObject2.put("vod_pic", strOptString);
/* 863 */               jSONObject2.put("vod_actor", bts(first(mapPbParse, 25)));
/* 864 */               jSONObject2.put("vod_director", bts(first(mapPbParse, 12)));
/* 865 */               jSONObject2.put("vod_area", bts(first(mapPbParse, 1)));
/* 866 */               jSONObject2.put("vod_year", bts(first(mapPbParse, 18)));
/* 867 */               jSONObject2.put("vod_remarks", bts(first(mapPbParse, 26)));
/* 868 */               jSONObject2.put("vod_content", bts(first(mapPbParse, 6)));
/* 869 */               StringBuilder sb = new StringBuilder();
/* 870 */               StringBuilder sb2 = new StringBuilder();
                        for (Map.Entry entry : linkedHashMap2.entrySet()) {
/* 872 */                   if (sb.length() > 0) {
/* 873 */                       sb.append("$$$");
/* 874 */                       sb2.append("$$$");
                            }
/* 876 */                   sb.append((String) entry.getKey());
/* 877 */                   StringBuilder sb3 = new StringBuilder();
                            for (String str : (List) entry.getValue()) {
/* 879 */                       if (sb3.length() > 0) {
                                    sb3.append('#');
                                }
/* 880 */                       sb3.append(str);
                            }
/* 882 */                   sb2.append((CharSequence) sb3);
                        }
/* 884 */               jSONObject2.put("vod_play_from", sb.toString());
/* 885 */               jSONObject2.put("vod_play_url", sb2.toString());
/* 886 */               JSONObject jSONObject3 = new JSONObject();
/* 887 */               jSONObject3.put("list", new JSONArray().put(jSONObject2));
/* 888 */               return jSONObject3.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppJZ detailContent: " + String.valueOf(th));
/* 891 */               return "{\"list\":[]}";
                    }
                }

/* 896 */       public String searchContent(String str, boolean z) {
/* 897 */           return searchContent(str, z, "1");
                }

/* 902 */       public String searchContent(String str, boolean z, String str2) {
                    try {
/* 903 */               LinkedHashMap linkedHashMap = new LinkedHashMap();
/* 904 */               linkedHashMap.put("searchKeys", str);
                        if (str2 == null || str2.length() == 0) {
                            str2 = "1";
                        }
/* 905 */               linkedHashMap.put("page", str2);
/* 906 */               linkedHashMap.put("pagesize", "21");
/* 907 */               byte[] bArrPost = post("/api/proto/v5/drama/search", secureBody(linkedHashMap));
/* 908 */               JSONObject jSONObject = new JSONObject();
/* 909 */               jSONObject.put("list", parseDramaPage(bArrPost));
/* 910 */               return jSONObject.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppJZ searchContent: " + String.valueOf(th));
/* 913 */               return "{\"list\":[]}";
                    }
                }

/* 919 */       public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    try {
                        if (isVideoFormat(str2)) {
/* 921 */                   JSONObject jSONObject = new JSONObject();
/* 922 */                   jSONObject.put("parse", 0);
/* 923 */                   jSONObject.put("url", str2);
/* 920 */                   jSONObject.put("header", new JSONObject());
/* 925 */                   jSONObject.put("playUrl", "");
/* 926 */                   return jSONObject.toString();
                        }
/* 929 */               JSONObject jSONObject2 = new JSONObject(new String(b64decode(str2), StandardCharsets.UTF_8));
/* 930 */               LinkedHashMap linkedHashMap = new LinkedHashMap();
/* 931 */               Iterator<String> itKeys = jSONObject2.keys();
/* 932 */               while (itKeys.hasNext()) {
/* 933 */                   String next = itKeys.next();
/* 934 */                   Object objOpt = jSONObject2.opt(next);
/* 935 */                   if (objOpt != null && !String.valueOf(objOpt).equals("null")) {
                                linkedHashMap.put(next, String.valueOf(objOpt));
                            }
                        }
/* 938 */               Map<Integer, List<byte[]>> mapPbParse = pbParse(apiData(post("/api/proto/v5/videoUsableUrl", secureBody(linkedHashMap))));
/* 939 */               JSONObject jSONObject3 = new JSONObject();
/* 940 */               Iterator<byte[]> it = all(mapPbParse, 6).iterator();
                        while (it.hasNext()) {
/* 941 */                   Map<Integer, List<byte[]>> mapPbParse2 = pbParse(it.next());
/* 942 */                   String strBts = bts(first(mapPbParse2, 1));
/* 943 */                   String strBts2 = bts(first(mapPbParse2, 2));
/* 944 */                   if (strBts.length() > 0) {
                                jSONObject3.put(strBts, strBts2);
                            }
                        }
/* 946 */               JSONObject jSONObject4 = new JSONObject();
/* 947 */               jSONObject4.put("parse", 0);
/* 948 */               jSONObject4.put("url", bts(first(mapPbParse, 1)));
/* 949 */               jSONObject4.put("header", jSONObject3);
/* 950 */               jSONObject4.put("playUrl", "");
/* 951 */               return jSONObject4.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppJZ playerContent: " + String.valueOf(th));
/* 954 */               JSONObject jSONObject5 = new JSONObject();
                        try {
/* 956 */                   jSONObject5.put("parse", 1);
/* 957 */                   jSONObject5.put("url", str2);
/* 920 */                   jSONObject5.put("header", new JSONObject());
                        } catch (Throwable unused) {
                        }
/* 961 */               return jSONObject5.toString();
                    }
                }
            }
