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
/* 64 */    public class AppHT extends Spider {
                private static final String COMMON_KEY = "ed5fdsgucxumegqa";
                private static final String DEF_CONFIG_URL = "https://az1-1456692500.cos.ap-guangzhou.myqcloud.com/az1.txt";
                private static final String DEF_DATA_IV = "OC1A06E197EF10CF3F6058CA7A803B5E";
                private static final String DEF_DATA_KEY = "V04XQZNYRWN6T0JODZFIAG5CTZB3PT0=";
                private static final String DEF_FROM = "蓝光4k,蓝光";
                private static final String DEF_PKG = "com.djlxxl.xcydzkj";
                private static final String DEF_PUBLIC_KEY = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCr8SzZhjYy+rsya1K09t8d2K50pWFoBkgUqMpKOiW+3IEVKd4eTdvg9RSOjQ82kypL6R9BnsmrS1V8s4PVDwjQbUtYhTPPC9Hz16qY7rpD6m0d2vr09/UpWQ5uOy9PR0QTrsioveZ+DIe9jc3C+zBCu/kZSY/R8stwJoiitki3gwIDAQAB";
                private static final String DEF_VERSION = "7.0.0.2";
                private static final String RANDOM_CHARS = "1234567890ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
                private static final String UA = "okhttp/3.12.1";
                private static final char[] B64C = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
                private static final Pattern VIDEO_RE = Pattern.compile("(?i)\\.(?:mp4|m3u8|flv|mkv|avi|ts|mov|mpd|m4a|wmv)(?:\\?.*)?$");
                private String host = "";
                private String configUrl = DEF_CONFIG_URL;
                private String publicKey = DEF_PUBLIC_KEY;
                private String dataKey = DEF_DATA_KEY;
                private String dataIv = DEF_DATA_IV;
                private String pkg = DEF_PKG;
                private String appName = "河豚";
                private String version = DEF_VERSION;
                private String fromCfg = DEF_FROM;
                private String dynamicKey = "";
                private List<String> lineOrder = new ArrayList();
                private List<String> lineBlock = new ArrayList();

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

/* 65 */        private static String textOf(Object obj) {
                    return obj == null ? "" : String.valueOf(obj);
                }

/* 71 */        private static byte[] varint(long j) {
/* 72 */            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (j > 127) {
/* 75 */                byteArrayOutputStream.write((int) ((127 & j) | 128));
                        j >>>= 7;
                    }
/* 78 */            byteArrayOutputStream.write((int) j);
/* 79 */            return byteArrayOutputStream.toByteArray();
                }

/* 82 */        private static byte[] pbInt(int i, long j) {
/* 83 */            byte[] bArrVarint = varint(((long) i) << 3);
/* 84 */            byte[] bArrVarint2 = varint(j);
/* 85 */            byte[] bArr = new byte[bArrVarint.length + bArrVarint2.length];
/* 86 */            System.arraycopy(bArrVarint, 0, bArr, 0, bArrVarint.length);
/* 87 */            System.arraycopy(bArrVarint2, 0, bArr, bArrVarint.length, bArrVarint2.length);
                    return bArr;
                }

/* 91 */        private static byte[] pbBytes(int i, byte[] bArr) {
/* 92 */            byte[] bArrVarint = varint((((long) i) << 3) | 2);
/* 93 */            byte[] bArrVarint2 = varint(bArr.length);
/* 94 */            byte[] bArr2 = new byte[bArrVarint.length + bArrVarint2.length + bArr.length];
/* 96 */            System.arraycopy(bArrVarint, 0, bArr2, 0, bArrVarint.length);
/* 97 */            int length = bArrVarint.length;
/* 98 */            System.arraycopy(bArrVarint2, 0, bArr2, length, bArrVarint2.length);
/* 100 */           System.arraycopy(bArr, 0, bArr2, length + bArrVarint2.length, bArr.length);
                    return bArr2;
                }

/* 104 */       private static byte[] pbBytes(int i, String str) {
/* 105 */           return pbBytes(i, str.getBytes(StandardCharsets.UTF_8));
                }

/* 110 */       private static long readVarintL(byte[] bArr, int[] iArr) {
/* 111 */           int i = iArr[0];
                    long j = 0;
                    int i2 = 0;
/* 112 */           while (i < bArr.length) {
                        int i3 = i + 1;
/* 113 */               byte b = bArr[i];
                        j |= ((long) (b & 127)) << i2;
                        if ((b & 128) == 0) {
/* 116 */                   iArr[0] = i3;
                            return j;
                        }
                        i2 += 7;
                        if (i2 > 70) {
/* 120 */                   throw new IllegalArgumentException("bad protobuf varint");
                        }
                        i = i3;
                    }
/* 122 */           throw new IllegalArgumentException("truncated protobuf varint");
                }

/* 125 */       private static int readVarint(byte[] bArr, int[] iArr) {
/* 126 */           return (int) readVarintL(bArr, iArr);
                }

/* 129 */       private static Map<Integer, List<byte[]>> pbParse(byte[] bArr) {
                    byte[] bArr2;
                    byte[] bytes;
/* 130 */           HashMap map = new HashMap();
/* 131 */           int[] iArr = {0};
/* 132 */           while (iArr[0] < bArr.length) {
/* 133 */               int varint = readVarint(bArr, iArr);
                        int i = varint >>> 3;
                        int i2 = varint & 7;
                        if (i2 == 0) {
/* 139 */                   bytes = String.valueOf(readVarintL(bArr, iArr)).getBytes(StandardCharsets.UTF_8);
                        } else {
                            if (i2 == 1) {
/* 141 */                       bArr2 = new byte[8];
/* 142 */                       System.arraycopy(bArr, iArr[0], bArr2, 0, 8);
/* 143 */                       iArr[0] = iArr[0] + 8;
                            } else {
                                if (i2 == 2) {
/* 145 */                           int varint2 = readVarint(bArr, iArr);
                                    if (varint2 >= 0) {
/* 146 */                               int i3 = iArr[0];
                                        if (i3 + varint2 <= bArr.length) {
/* 147 */                                   byte[] bArr3 = new byte[varint2];
/* 148 */                                   System.arraycopy(bArr, i3, bArr3, 0, varint2);
/* 149 */                                   iArr[0] = iArr[0] + varint2;
                                            bytes = bArr3;
                                        }
                                    }
/* 146 */                           throw new IllegalArgumentException("bad pb length");
                                }
                                if (i2 == 5) {
/* 151 */                           bArr2 = new byte[4];
/* 152 */                           System.arraycopy(bArr, iArr[0], bArr2, 0, 4);
/* 153 */                           iArr[0] = iArr[0] + 4;
                                } else {
/* 155 */                           throw new IllegalArgumentException("unsupported wire type " + i2);
                                }
                            }
                            bytes = bArr2;
                        }
/* 157 */               List arrayList = (List) map.get(Integer.valueOf(i));
                        if (arrayList == null) {
/* 159 */                   arrayList = new ArrayList();
/* 160 */                   map.put(Integer.valueOf(i), arrayList);
                        }
/* 162 */               arrayList.add(bytes);
                    }
                    return map;
                }

/* 167 */       private static byte[] first(Map<Integer, List<byte[]>> map, int i) {
/* 168 */           List<byte[]> list = map.get(Integer.valueOf(i));
                    return (list == null || list.isEmpty()) ? new byte[0] : list.get(0);
                }

/* 172 */       private static List<byte[]> all(Map<Integer, List<byte[]>> map, int i) {
/* 173 */           List<byte[]> list = map.get(Integer.valueOf(i));
                    return list == null ? new ArrayList() : list;
                }

/* 177 */       private static String bts(byte[] bArr) {
                    return bArr == null ? "" : new String(bArr, StandardCharsets.UTF_8);
                }

/* 183 */       private static byte[] aesEcb(String str, String str2) throws Exception {
/* 184 */           Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
/* 185 */           cipher.init(1, new SecretKeySpec(str2.getBytes(StandardCharsets.UTF_8), "AES"));
/* 186 */           return cipher.doFinal(str.getBytes(StandardCharsets.UTF_8));
                }

/* 189 */       private static String aesEcbB64(String str, String str2) throws Exception {
/* 190 */           return b64encode(aesEcb(str, str2));
                }

/* 193 */       private static String aesEcbDecB64(String str, String str2) throws Exception {
/* 194 */           Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
/* 195 */           cipher.init(2, new SecretKeySpec(str2.getBytes(StandardCharsets.UTF_8), "AES"));
/* 196 */           return new String(cipher.doFinal(b64decode(str)), StandardCharsets.UTF_8);
                }

/* 199 */       private static String aesCbcHex(String str, String str2) throws Exception {
/* 200 */           byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
/* 201 */           Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
/* 202 */           cipher.init(1, new SecretKeySpec(bytes, "AES"), new IvParameterSpec(bytes));
/* 203 */           StringBuilder sb = new StringBuilder();
                    for (byte b : cipher.doFinal(str.getBytes(StandardCharsets.UTF_8))) {
                        sb.append(String.format("%02x", Byte.valueOf(b)));
                    }
/* 205 */           return sb.toString();
                }

/* 208 */       private static String rsaEncrypt(String str, String str2) throws Exception {
/* 210 */           RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(b64decode(str2)));
/* 211 */           Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
/* 212 */           cipher.init(1, rSAPublicKey);
/* 213 */           return b64encode(cipher.doFinal(str.getBytes(StandardCharsets.UTF_8)));
                }

/* 221 */       private static String b64encode(byte[] bArr) {
/* 222 */           StringBuilder sb = new StringBuilder(((bArr.length + 2) / 3) * 4);
/* 223 */           for (int i = 0; i < bArr.length; i += 3) {
/* 224 */               byte b = bArr[i];
                        int i2 = b & 255;
                        int i3 = i + 1;
/* 225 */               int i4 = i3 < bArr.length ? bArr[i3] & 255 : 0;
                        int i5 = i + 2;
/* 226 */               int i6 = i5 < bArr.length ? bArr[i5] & 255 : 0;
/* 227 */               char[] cArr = B64C;
                        sb.append(cArr[i2 >> 2]);
/* 228 */               sb.append(cArr[((b & 3) << 4) | (i4 >> 4)]);
                        char c = '=';
/* 229 */               sb.append(i3 < bArr.length ? cArr[((i4 & 15) << 2) | (i6 >> 6)] : '=');
/* 230 */               if (i5 < bArr.length) {
                            c = cArr[i6 & 63];
                        }
                        sb.append(c);
                    }
/* 232 */           return sb.toString();
                }

/* 235 */       private static byte[] b64decode(String str) {
                    if (str == null) {
/* 236 */               return new byte[0];
                    }
/* 237 */           StringBuilder sb = new StringBuilder(str.length());
/* 238 */           for (int i = 0; i < str.length(); i++) {
/* 239 */               char cCharAt = str.charAt(i);
                        if (cCharAt > ' ' && cCharAt != '\r' && cCharAt != '\n') {
/* 240 */                   sb.append(cCharAt);
                        }
                    }
/* 242 */           String strReplace = sb.toString().replace('-', '+').replace('_', '/');
/* 243 */           int iIndexOf = strReplace.indexOf(61);
                    if (iIndexOf >= 0) {
/* 244 */               strReplace = strReplace.substring(0, iIndexOf);
                    }
/* 245 */           int[] iArr = new int[128];
                    for (int i2 = 0; i2 < 128; i2++) {
/* 246 */               iArr[i2] = -1;
                    }
                    int i3 = 0;
                    while (true) {
/* 247 */               char[] cArr = B64C;
                        if (i3 >= cArr.length) {
                            break;
                        }
                        iArr[cArr[i3]] = i3;
                        i3++;
                    }
/* 248 */           int length = (strReplace.length() * 3) / 4;
/* 249 */           if (strReplace.length() % 4 == 2) {
                        length++;
                    } else if (strReplace.length() % 4 == 3) {
                        length += 2;
                    }
/* 251 */           byte[] bArr = new byte[length];
                    int i4 = 0;
                    int i5 = 0;
                    int i6 = 0;
/* 253 */           for (int i7 = 0; i7 < strReplace.length(); i7++) {
/* 254 */               char cCharAt2 = strReplace.charAt(i7);
/* 255 */               int i8 = cCharAt2 < 128 ? iArr[cCharAt2] : -1;
                        if (i8 >= 0) {
                            i5 = (i5 << 6) | i8;
                            int i9 = i6 + 6;
                            if (i9 >= 8) {
                                i6 -= 2;
/* 261 */                       bArr[i4] = (byte) ((i5 >> i6) & 255);
                                i4++;
                            } else {
                                i6 = i9;
                            }
                        }
                    }
                    if (i4 == length) {
                        return bArr;
                    }
/* 265 */           byte[] bArr2 = new byte[i4];
/* 266 */           System.arraycopy(bArr, 0, bArr2, 0, i4);
                    return bArr2;
                }

/* 272 */       private static String randomStr(int i) {
/* 273 */           SecureRandom secureRandom = new SecureRandom();
/* 274 */           StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < i - 1; i2++) {
/* 275 */               sb.append(RANDOM_CHARS.charAt(secureRandom.nextInt(62)));
                    }
/* 276 */           sb.append('=');
/* 277 */           return sb.toString();
                }

/* 280 */       private JSONObject device() {
                    String upperCase = UUID.randomUUID().toString().replace("-", "").toUpperCase();
/* 282 */           JSONObject jSONObject = new JSONObject();
                    try {
/* 292 */               jSONObject.put("country", "CN").put("vName", this.version).put("cpuId", "MT6893Z%2FCZA").put("young", 0).put("facturer", "Xiaomi").put("pkg", this.pkg).put("uuid", upperCase).put("resolution", "1080x2272").put("mac", "02%3A00%3A00%3A00%3A00%3A00").put("abid", "397").put("model", "M2012K11AC").put("plat", "android").put("udid", upperCase).put("dpi", "440").put("net", "1").put("lang", "zh").put("brand", "Xiaomi").put("density", "2.75").put("appName", this.appName).put("cpu", "arm64-v8a").put("chid", "10000").put("carrier", "%E8%81%94%E9%80%9A").put("_vOsCode", 30).put("vOs", "11").put("v", 1).put("tenantId", "").put("vApp", this.version.replace(".", "")).put("device", 0).put("androidID", upperCase.substring(0, 16).toLowerCase());
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }

/* 298 */       private HashMap<String, String> publicHeaders(boolean z) throws Exception {
/* 299 */           String str = this.dynamicKey.length() > 0 ? this.dynamicKey : this.publicKey;
/* 300 */           JSONObject jSONObjectDevice = device();
/* 301 */           long jCurrentTimeMillis = System.currentTimeMillis();
/* 302 */           String strRandomStr = randomStr(16);
/* 303 */           String strOptString = jSONObjectDevice.optString("vApp", "3019");
                    jSONObjectDevice.put("sig", rsaEncrypt(String.valueOf(jCurrentTimeMillis) + strRandomStr + (strOptString.length() != 0 ? strOptString : "3019"), str));
/* 306 */           jSONObjectDevice.put("random_str", strRandomStr);
/* 307 */           jSONObjectDevice.put("timestamp", Long.valueOf(jCurrentTimeMillis));
                    String strAesEcbB64 = aesEcbB64(String.valueOf(jCurrentTimeMillis) + strRandomStr, this.dataIv);
/* 309 */           jSONObjectDevice.put("sig2", strAesEcbB64.substring(0, Math.min(8, strAesEcbB64.length())));
/* 310 */           jSONObjectDevice.put("sig3", strAesEcbB64.length() > 8 ? strAesEcbB64.substring(8) : "");
/* 311 */           String strAesCbcHex = aesCbcHex(jSONObjectDevice.toString(), COMMON_KEY);
/* 312 */           JSONObject jSONObject = new JSONObject();
/* 313 */           jSONObject.put("paramsData", strAesCbcHex);
/* 314 */           HashMap<String, String> map = new HashMap<>();
/* 315 */           map.put("User-Agent", UA);
/* 316 */           String str2 = "application/x-protobuf";
/* 316 */           map.put("Accept", z ? "application/x-protobuf" : "application/json");
                    if (!z) {
/* 317 */               str2 = "application/json; charset=utf-8";
                    }
                    map.put("Content-Type", str2);
/* 318 */           map.put("publicParams", jSONObject.toString());
                    return map;
                }

/* 322 */       private byte[] secureBody(Map<String, String> map) throws Exception {
/* 323 */           long jCurrentTimeMillis = System.currentTimeMillis();
/* 324 */           String strRandomStr = randomStr(8);
/* 325 */           String strRandomStr2 = randomStr(20);
/* 326 */           StringBuilder sb = new StringBuilder();
                    for (Map.Entry<String, String> entry : map.entrySet()) {
/* 328 */               String value = entry.getValue();
/* 329 */               if (value != null && value.length() != 0) {
/* 330 */                   if (sb.length() > 0) {
                                sb.append('&');
                            }
/* 331 */                   sb.append(entry.getKey()).append('=').append(value);
                        }
                    }
                    String str = strRandomStr + aesEcbB64(sb.toString() + jCurrentTimeMillis, this.dataKey);
/* 334 */           ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/* 335 */           byteArrayOutputStream.write(pbBytes(1, str.substring(0, Math.min(20, str.length()))));
                    byteArrayOutputStream.write(pbBytes(2, str.length() > 20 ? str.substring(20) : ""));
/* 337 */           byteArrayOutputStream.write(pbBytes(3, strRandomStr2));
/* 338 */           byteArrayOutputStream.write(pbInt(4, jCurrentTimeMillis));
/* 339 */           byteArrayOutputStream.write(pbBytes(5, strRandomStr));
/* 340 */           return byteArrayOutputStream.toByteArray();
                }

/* 345 */       private static byte[] readAll(InputStream inputStream) throws Exception {
/* 346 */           ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/* 347 */           byte[] bArr = new byte[8192];
                    while (true) {
/* 349 */               int i = inputStream.read(bArr);
                        if (i <= 0) {
/* 350 */                   inputStream.close();
/* 351 */                   return byteArrayOutputStream.toByteArray();
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                }

/* 354 */       private byte[] post(String str, byte[] bArr) throws Exception {
/* 355 */           if (this.host.length() == 0) {
/* 355 */               throw new IllegalStateException("河豚接口域名获取失败");
                    }
                    IOException e = null;
                    for (int i = 0; i < 2; i++) {
                        try {
/* 359 */                   HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.host + str).openConnection();
/* 360 */                   httpURLConnection.setConnectTimeout(18000);
/* 361 */                   httpURLConnection.setReadTimeout(18000);
/* 362 */                   httpURLConnection.setRequestMethod("POST");
/* 363 */                   httpURLConnection.setDoOutput(true);
                            for (Map.Entry<String, String> entry : publicHeaders(true).entrySet()) {
                                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                            }
/* 365 */                   OutputStream outputStream = httpURLConnection.getOutputStream();
/* 366 */                   outputStream.write(bArr);
/* 367 */                   outputStream.close();
/* 368 */                   int responseCode = httpURLConnection.getResponseCode();
                            if (responseCode >= 400) {
/* 369 */                       throw new IOException("HTTP " + responseCode);
                            }
/* 370 */                   return readAll(httpURLConnection.getInputStream());
                        } catch (IOException e2) {
                            e = e2;
/* 373 */                   Thread.sleep(800L);
                        }
                    }
/* 376 */           throw e;
                }

/* 379 */       private JSONObject getJson(String str) throws Exception {
/* 380 */           if (this.host.length() == 0) {
/* 380 */               throw new IllegalStateException("河豚接口域名获取失败");
                    }
                    IOException e = null;
                    for (int i = 0; i < 2; i++) {
                        try {
/* 384 */                   HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.host + str).openConnection();
/* 385 */                   httpURLConnection.setConnectTimeout(18000);
/* 386 */                   httpURLConnection.setReadTimeout(18000);
                            for (Map.Entry<String, String> entry : publicHeaders(false).entrySet()) {
                                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                            }
/* 388 */                   int responseCode = httpURLConnection.getResponseCode();
                            if (responseCode >= 400) {
/* 389 */                       throw new IOException("HTTP " + responseCode);
                            }
/* 390 */                   return new JSONObject(bts(readAll(httpURLConnection.getInputStream())));
                        } catch (IOException e2) {
                            e = e2;
/* 393 */                   Thread.sleep(800L);
                        }
                    }
/* 396 */           throw e;
                }

/* 399 */       private byte[] apiData(byte[] bArr) {
/* 400 */           return first(pbParse(bArr), 3);
                }

/* 403 */       private static String plainGet(String str) throws Exception {
/* 404 */           HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
/* 405 */           httpURLConnection.setConnectTimeout(12000);
/* 406 */           httpURLConnection.setReadTimeout(12000);
/* 407 */           httpURLConnection.setRequestProperty("User-Agent", UA);
/* 408 */           if (httpURLConnection.getResponseCode() >= 400) {
/* 409 */               return "";
                    }
/* 410 */           return new String(readAll(httpURLConnection.getInputStream()), StandardCharsets.UTF_8);
                }

                /* JADX WARN: Code duplicated, block: B:74:0x0161  */
/* 416 */       public void init(Context context, String str) {
                    String strTrim;
/* 417 */           String strTrim2 = str == null ? "" : str.trim();
/* 419 */           if (strTrim2.startsWith("{")) {
                        try {
/* 421 */                   JSONObject jSONObject = new JSONObject(strTrim2);
/* 417 */                   strTrim2 = jSONObject.optString("host", "").trim();
/* 424 */                   if (strTrim2.length() <= 0) {
/* 417 */                       strTrim2 = "";
                            }
                            try {
/* 417 */                       String strTrim3 = jSONObject.optString("configUrl", "").trim();
/* 426 */                       if (strTrim3.length() > 0) {
                                    this.configUrl = strTrim3;
                                }
/* 417 */                       String strTrim4 = jSONObject.optString("publicKey", "").trim();
/* 428 */                       if (strTrim4.length() > 0) {
                                    this.publicKey = strTrim4;
                                }
/* 417 */                       String strTrim5 = jSONObject.optString("dataKey", "").trim();
/* 430 */                       if (strTrim5.length() > 0) {
                                    this.dataKey = strTrim5;
                                }
/* 417 */                       String strTrim6 = jSONObject.optString("dataIv", "").trim();
/* 432 */                       if (strTrim6.length() > 0) {
                                    this.dataIv = strTrim6;
                                }
/* 417 */                       String strTrim7 = jSONObject.optString("mSafeCode", "").trim();
/* 434 */                       if (strTrim7.length() > 0) {
                                    this.dataKey = strTrim7;
                                }
/* 417 */                       String strTrim8 = jSONObject.optString("pkg", "").trim();
/* 436 */                       if (strTrim8.length() > 0) {
                                    this.pkg = strTrim8;
                                }
/* 417 */                       String strTrim9 = jSONObject.optString("appName", "").trim();
/* 438 */                       if (strTrim9.length() > 0) {
                                    this.appName = strTrim9;
                                }
/* 417 */                       String strTrim10 = jSONObject.optString("vName", "").trim();
/* 440 */                       if (strTrim10.length() > 0) {
                                    this.version = strTrim10;
                                }
/* 417 */                       String strTrim11 = jSONObject.optString("version", "").trim();
/* 442 */                       if (strTrim11.length() > 0) {
                                    this.version = strTrim11;
                                }
/* 417 */                       String strTrim12 = jSONObject.optString("from", "").trim();
/* 444 */                       if (strTrim12.length() > 0) {
                                    this.fromCfg = strTrim12;
                                }
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
/* 417 */                   strTrim2 = "";
                        }
                    } else if ((strTrim2.length() <= 0 || strTrim2.startsWith("http")) && !strTrim2.startsWith("http")) {
/* 417 */               strTrim2 = "";
                    }
/* 454 */           buildLineRules();
/* 456 */           ArrayList arrayList = new ArrayList();
/* 457 */           String strTrimSlash = trimSlash(strTrim2);
/* 458 */           if (strTrimSlash.length() > 0) {
/* 459 */               if (isConfigUrl(strTrimSlash)) {
                            this.configUrl = strTrimSlash;
                        } else {
/* 460 */                   arrayList.add(strTrimSlash);
                        }
                    }
                    try {
/* 464 */               String strPlainGet = plainGet(this.configUrl);
/* 465 */               if (strPlainGet.length() > 0) {
                            try {
/* 417 */                       strTrim = new JSONObject(strPlainGet).optString("domain", "").trim();
                            } catch (Throwable unused3) {
/* 470 */                       int iIndexOf = strPlainGet.indexOf("\"domain\"");
                                if (iIndexOf < 0) {
/* 417 */                           strTrim = "";
                                } else {
/* 472 */                           int iIndexOf2 = strPlainGet.indexOf(34, strPlainGet.indexOf(58, iIndexOf) + 1);
/* 473 */                           int iIndexOf3 = iIndexOf2 >= 0 ? strPlainGet.indexOf(34, iIndexOf2 + 1) : -1;
                                    if (iIndexOf2 < 0 || iIndexOf3 <= iIndexOf2) {
/* 417 */                               strTrim = "";
                                    } else {
/* 474 */                               strTrim = strPlainGet.substring(iIndexOf2 + 1, iIndexOf3).trim();
                                    }
                                }
                            }
/* 477 */                   String strTrimSlash2 = trimSlash(strTrim);
/* 478 */                   if (strTrimSlash2.length() > 0 && !arrayList.contains(strTrimSlash2)) {
                                arrayList.add(strTrimSlash2);
                            }
                        }
                    } catch (Throwable th) {
                        SpiderDebug.log("AppHT configUrl: " + String.valueOf(th));
                    }
/* 484 */           this.host = "";
/* 485 */           Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
/* 486 */               this.host = (String) it.next();
                        try {
/* 488 */                   loadDynamicKey();
                        } catch (Throwable unused4) {
/* 490 */                   this.dynamicKey = "";
                        }
/* 492 */               if (this.dynamicKey.length() > 0) {
                            break;
                        }
                    }
/* 494 */           if (this.host.length() == 0 && !arrayList.isEmpty()) {
                        this.host = (String) arrayList.get(0);
                    }
                    SpiderDebug.log("AppHT init host=" + this.host + " dynamicKey=" + (this.dynamicKey.length() > 0));
                }

/* 498 */       private static String trimSlash(String str) {
/* 499 */           String strTrim = str == null ? "" : str.trim();
/* 500 */           while (strTrim.endsWith("/")) {
                        strTrim = strTrim.substring(0, strTrim.length() - 1);
                    }
                    return strTrim;
                }

/* 504 */       private static boolean isConfigUrl(String str) {
/* 505 */           String lowerCase = str.toLowerCase();
                    return lowerCase.endsWith(".txt") || lowerCase.endsWith(".json");
                }

/* 509 */       private void buildLineRules() {
/* 510 */           this.lineOrder = new ArrayList();
/* 511 */           this.lineBlock = new ArrayList();
/* 512 */           String str = this.fromCfg;
                    String strSubstring = "";
                    String strTrim = str == null ? "" : str.trim();
/* 513 */           if (strTrim.length() == 0) {
                        return;
                    }
/* 516 */           int iIndexOf = strTrim.indexOf(64);
                    if (iIndexOf >= 0) {
/* 518 */               String strSubstring2 = strTrim.substring(0, iIndexOf);
/* 519 */               strSubstring = strTrim.substring(iIndexOf + 1);
                        strTrim = strSubstring2;
                    }
                    for (String str2 : strTrim.split(",|@@")) {
/* 522 */               String strTrim2 = str2.trim();
/* 523 */               if (strTrim2.length() > 0) {
                            this.lineOrder.add(strTrim2);
                        }
                    }
                    for (String str3 : strSubstring.split(",|@@")) {
/* 526 */               String strTrim3 = str3.trim();
/* 527 */               if (strTrim3.length() > 0) {
                            this.lineBlock.add(strTrim3);
                        }
                    }
                }

/* 531 */       private void loadDynamicKey() throws Exception {
/* 532 */           long jCurrentTimeMillis = System.currentTimeMillis();
/* 533 */           String strRandomStr = randomStr(16);
/* 534 */           ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/* 535 */           byteArrayOutputStream.write(pbInt(1, jCurrentTimeMillis));
                    byteArrayOutputStream.write(pbBytes(2, rsaEncrypt(String.valueOf(jCurrentTimeMillis) + strRandomStr, this.publicKey)));
/* 537 */           byteArrayOutputStream.write(pbBytes(3, randomStr(16)));
/* 538 */           byteArrayOutputStream.write(pbBytes(4, strRandomStr));
/* 539 */           byteArrayOutputStream.write(pbBytes(5, randomStr(16)));
/* 540 */           Map<Integer, List<byte[]>> mapPbParse = pbParse(apiData(post("/api/v5/find/app/zone", byteArrayOutputStream.toByteArray())));
/* 541 */           StringBuilder sb = new StringBuilder();
/* 542 */           int[] iArr = {2, 3, 4, 5};
                    for (int i = 0; i < 4; i++) {
                        sb.append(bts(first(mapPbParse, iArr[i])));
                    }
/* 543 */           this.dynamicKey = sb.toString();
                }

/* 551 */       public boolean isVideoFormat(String str) {
                    return str != null && VIDEO_RE.matcher(str).find();
                }

/* 555 */       private JSONObject parseCover(byte[] bArr) {
/* 556 */           Map<Integer, List<byte[]>> mapPbParse = pbParse(bArr);
/* 557 */           JSONObject jSONObject = new JSONObject();
                    try {
/* 559 */               jSONObject.put("path", bts(first(mapPbParse, 1)));
/* 560 */               jSONObject.put("thumb", bts(first(mapPbParse, 2)));
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }

/* 566 */       private JSONObject parseDrama(byte[] bArr) {
/* 567 */           Map<Integer, List<byte[]>> mapPbParse = pbParse(bArr);
/* 568 */           JSONObject jSONObject = new JSONObject();
                    try {
/* 570 */               byte[] bArrFirst = first(mapPbParse, 2);
                        String strOptString = "";
/* 572 */               if (bArrFirst.length > 0) {
/* 573 */                   JSONObject cover = parseCover(bArrFirst);
/* 574 */                   String strOptString2 = cover.optString("thumb", "");
/* 575 */                   strOptString = strOptString2.length() == 0 ? cover.optString("path", "") : strOptString2;
                        }
/* 577 */               byte[] bArrFirst2 = first(mapPbParse, 3);
/* 579 */               jSONObject.put("vod_id", bArrFirst2.length == 0 ? "0" : bts(bArrFirst2));
/* 580 */               jSONObject.put("vod_name", bts(first(mapPbParse, 5)));
/* 581 */               jSONObject.put("vod_pic", strOptString);
/* 582 */               jSONObject.put("vod_remarks", bts(first(mapPbParse, 13)));
/* 583 */               jSONObject.put("vod_year", bts(first(mapPbParse, 14)));
/* 584 */               jSONObject.put("vod_area", bts(first(mapPbParse, 1)));
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }

/* 590 */       private JSONArray parseDramaPage(byte[] bArr) {
/* 591 */           Map<Integer, List<byte[]>> mapPbParse = pbParse(apiData(bArr));
/* 592 */           JSONArray jSONArray = new JSONArray();
/* 593 */           Iterator<byte[]> it = all(mapPbParse, 1).iterator();
                    while (it.hasNext()) {
                        jSONArray.put(parseDrama(it.next()));
                    }
                    return jSONArray;
                }

/* 598 */       private static String pickHttp(byte[] bArr) {
                    if (bArr != null && bArr.length != 0) {
/* 601 */               Iterator<List<byte[]>> it = pbParse(bArr).values().iterator();
                        while (it.hasNext()) {
/* 602 */                   Iterator<byte[]> it2 = it.next().iterator();
                            while (it2.hasNext()) {
/* 603 */                       String strTrim = bts(it2.next()).trim();
/* 604 */                       int iIndexOf = strTrim.indexOf("http");
                                if (iIndexOf >= 0) {
/* 606 */                           String strSubstring = strTrim.substring(iIndexOf);
/* 607 */                           if (strSubstring.startsWith("http")) {
                                        return strSubstring;
                                    }
                                }
                            }
                        }
                    }
/* 599 */           return "";
                }

/* 615 */       private void appendVod(JSONArray jSONArray, JSONObject jSONObject) throws Exception {
                    String strOptString;
/* 616 */           JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("coverImage");
                    if (jSONObjectOptJSONObject == null) {
/* 617 */               jSONObjectOptJSONObject = jSONObject.optJSONObject("cover");
                    }
                    if (jSONObjectOptJSONObject != null) {
/* 618 */               strOptString = jSONObjectOptJSONObject.optString("path", "");
/* 620 */               if (strOptString.length() == 0) {
/* 618 */                   strOptString = jSONObjectOptJSONObject.optString("thumb", "");
                        }
                    } else {
/* 618 */               strOptString = "";
                    }
/* 622 */           JSONObject jSONObject2 = new JSONObject();
/* 623 */           String strTextOf = textOf(jSONObject.opt("id"));
/* 624 */           if (strTextOf.length() == 0) {
                        strTextOf = textOf(jSONObject.opt("vod_id"));
                    }
/* 625 */           jSONObject2.put("vod_id", strTextOf);
/* 618 */           String strOptString2 = jSONObject.optString("name", "");
/* 627 */           if (strOptString2.length() == 0) {
                        strOptString2 = jSONObject.optString("vod_name");
                    }
/* 628 */           jSONObject2.put("vod_name", strOptString2);
/* 629 */           jSONObject2.put("vod_pic", strOptString);
/* 618 */           String strOptString3 = jSONObject.optString("remark", "");
/* 631 */           if (strOptString3.length() == 0) {
                        strOptString3 = jSONObject.optString("vod_remarks");
                    }
/* 632 */           jSONObject2.put("vod_remarks", strOptString3);
/* 633 */           jSONArray.put(jSONObject2);
                }

/* 636 */       private static boolean isMatchLine(String str, String str2) {
                    if (str == null) {
/* 637 */               str = "";
                    }
                    String lowerCase = str.trim().toLowerCase();
                    if (str2 == null) {
/* 637 */               str2 = "";
                    }
/* 638 */           String strTrim = str2.trim();
/* 639 */           if (strTrim.length() == 0) {
                        return false;
                    }
/* 640 */           if (strTrim.startsWith("/") && strTrim.endsWith("/") && strTrim.length() > 2) {
                        try {
/* 643 */                   return Pattern.compile(strTrim.substring(1, strTrim.length() - 1), 2).matcher(lowerCase).find();
                        } catch (Throwable unused) {
                            return false;
                        }
                    }
/* 648 */           return lowerCase.contains(strTrim.toLowerCase());
                }

/* 651 */       private List<String> sortFilterLines(List<String> list) {
/* 652 */           if (list == null || list.isEmpty()) {
                        return list;
                    }
/* 654 */           if (!this.lineBlock.isEmpty()) {
/* 655 */               ArrayList arrayList = new ArrayList();
                        for (String str : list) {
/* 658 */                   Iterator<String> it = this.lineBlock.iterator();
/* 659 */                   do {
                                if (!it.hasNext()) {
/* 664 */                           arrayList.add(str);
                                    break;
                                }
/* 659 */                   } while (!isMatchLine(str, it.next()));
                        }
                        list = arrayList;
                    }
/* 668 */           if (this.lineOrder.isEmpty()) {
                        return list;
                    }
/* 669 */           ArrayList arrayList2 = new ArrayList();
/* 670 */           ArrayList<String> arrayList3 = new ArrayList(list);
                    for (String str2 : this.lineOrder) {
/* 672 */               ArrayList arrayList4 = new ArrayList();
                        for (String str3 : arrayList3) {
/* 674 */                   if (isMatchLine(str3, str2)) {
                                arrayList2.add(str3);
                            } else {
/* 675 */                       arrayList4.add(str3);
                            }
                        }
                        arrayList3 = arrayList4;
                    }
/* 679 */           arrayList2.addAll(arrayList3);
                    return arrayList2;
                }

/* 689 */       public String homeContent(boolean z) {
                    try {
/* 690 */               JSONObject json = getJson("/api/v3/drama/getCategory?orderBy=type_id");
/* 691 */               JSONArray jSONArray = new JSONArray();
/* 692 */               JSONArray jSONArrayOptJSONArray = json.optJSONArray("data");
                        if (jSONArrayOptJSONArray != null) {
/* 694 */                   for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
/* 695 */                       JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null) {
/* 697 */                           String strOptString = jSONObjectOptJSONObject.optString("name", "");
/* 698 */                           if (!strOptString.equals("公告")) {
/* 699 */                               String strTextOf = textOf(jSONObjectOptJSONObject.opt("id"));
/* 700 */                               if (strTextOf.length() != 0) {
/* 701 */                                   JSONObject jSONObject = new JSONObject();
/* 702 */                                   jSONObject.put("type_id", strTextOf);
/* 703 */                                   jSONObject.put("type_name", strOptString);
/* 704 */                                   jSONArray.put(jSONObject);
                                        }
                                    }
                                }
                            }
                        }
/* 707 */               JSONObject jSONObject2 = new JSONObject();
/* 708 */               jSONObject2.put("class", jSONArray);
/* 709 */               jSONObject2.put("filters", new JSONObject());
/* 710 */               return jSONObject2.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppHT homeContent: " + String.valueOf(th));
/* 713 */               return "{\"class\":[],\"filters\":{}}";
                    }
                }

/* 719 */       public String homeVideoContent() {
                    JSONArray jSONArray;
                    JSONArray jSONArrayOptJSONArray;
                    JSONArray jSONArray2;
                    JSONArray jSONArrayOptJSONArray2;
                    JSONArray jSONArrayOptJSONArray3;
                    try {
/* 722 */               Object objOpt = getJson("/api/ex/v3/security/tag/list").opt("data");
/* 723 */               if (objOpt instanceof JSONArray) {
/* 724 */                   jSONArrayOptJSONArray = (JSONArray) objOpt;
                        } else {
/* 725 */                   if (objOpt instanceof JSONObject) {
/* 726 */                       jSONArray = new JSONArray();
/* 727 */                       jSONArray.put(objOpt);
                            } else {
                                jSONArray = null;
                                if (objOpt != null) {
/* 729 */                           String strTrim = String.valueOf(objOpt).trim();
/* 730 */                           if (strTrim.length() > 0) {
                                        try {
/* 731 */                                   if (strTrim.charAt(0) == '[' || strTrim.charAt(0) == '{') {
/* 733 */                                       if (strTrim.charAt(0) == '[') {
                                                    jSONArray2 = new JSONArray(strTrim);
                                                } else {
                                                    jSONArrayOptJSONArray = new JSONObject(strTrim).optJSONArray("list");
                                                }
                                            } else {
                                                try {
/* 739 */                                           jSONArray = new JSONArray(aesEcbDecB64(strTrim, this.dataKey));
                                                } catch (Throwable unused) {
                                                }
                                                if (jSONArray == null) {
/* 746 */                                           jSONArray2 = new JSONArray(aesEcbDecB64(aesEcbDecB64(strTrim, this.dataKey), this.dataIv));
                                                }
                                            }
                                            jSONArrayOptJSONArray = jSONArray2;
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                }
                            }
                            jSONArrayOptJSONArray = jSONArray;
                        }
/* 753 */               JSONArray jSONArray3 = new JSONArray();
                        if (jSONArrayOptJSONArray != null) {
/* 755 */                   for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
/* 756 */                       JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("sections")) != null) {
/* 760 */                           for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
/* 761 */                               JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                                        if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("vodList")) != null) {
/* 765 */                                   for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
/* 766 */                                       JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3.optJSONObject(i3);
                                                if (jSONObjectOptJSONObject3 != null) {
/* 767 */                                           appendVod(jSONArray3, jSONObjectOptJSONObject3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
/* 772 */               JSONObject jSONObject = new JSONObject();
/* 773 */               jSONObject.put("list", jSONArray3);
/* 774 */               return jSONObject.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppHT homeVideoContent: " + String.valueOf(th));
/* 777 */               return "{\"list\":[]}";
                    }
                }

/* 782 */       public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    int i;
                    String str3 = map != null ? map.get("排序") : null;
/* 784 */           String str4 = map != null ? map.get("地区") : null;
/* 785 */           String str5 = map != null ? map.get("语言") : null;
/* 786 */           String str6 = map != null ? map.get("类型") : null;
/* 787 */           String str7 = map != null ? map.get("年份") : null;
                    if (str2 != null) {
                        try {
/* 790 */                   String strTrim = str2.length() == 0 ? "1" : str2.trim();
                            i = Integer.parseInt(strTrim);
                        } catch (Throwable unused) {
                            i = 1;
                        }
                    } else {
                        i = Integer.parseInt(strTrim);
                    }
/* 793 */           LinkedHashMap linkedHashMap = new LinkedHashMap();
/* 794 */           linkedHashMap.put("pagesize", "21");
/* 795 */           linkedHashMap.put("typeId1", str);
/* 796 */           linkedHashMap.put("page", String.valueOf(i));
/* 797 */           if (str3 == null || str3.length() == 0) {
                        str3 = "最新";
                    }
                    linkedHashMap.put("vodOrderBy", str3);
                    if (str4 == null) {
/* 798 */               str4 = "";
                    }
                    linkedHashMap.put("vodArea", str4);
                    if (str5 == null) {
/* 798 */               str5 = "";
                    }
/* 799 */           linkedHashMap.put("vodLang", str5);
                    if (str6 == null) {
/* 798 */               str6 = "";
                    }
/* 800 */           linkedHashMap.put("vodClass", str6);
                    if (str7 == null) {
/* 798 */               str7 = "";
                    }
/* 801 */           linkedHashMap.put("vodYear", str7);
                    try {
/* 804 */               Map<Integer, List<byte[]>> mapPbParse = pbParse(apiData(post("/api/proto/v5/drama/category", secureBody(linkedHashMap))));
/* 805 */               JSONArray jSONArray = new JSONArray();
/* 806 */               Iterator<byte[]> it = all(mapPbParse, 1).iterator();
                        while (it.hasNext()) {
/* 807 */                   Map<Integer, List<byte[]>> mapPbParse2 = pbParse(it.next());
/* 808 */                   JSONObject jSONObject = new JSONObject();
/* 809 */                   jSONObject.put("vod_id", bts(first(mapPbParse2, 3)));
/* 810 */                   jSONObject.put("vod_name", bts(first(mapPbParse2, 5)));
/* 811 */                   jSONObject.put("vod_pic", pickHttp(first(mapPbParse2, 2)));
/* 812 */                   jSONObject.put("vod_remarks", bts(first(mapPbParse2, 13)));
/* 813 */                   jSONArray.put(jSONObject);
                        }
/* 815 */               JSONObject jSONObject2 = new JSONObject();
/* 816 */               jSONObject2.put("list", jSONArray);
/* 817 */               jSONObject2.put("page", i);
/* 818 */               jSONObject2.put("pagecount", 9999);
/* 819 */               jSONObject2.put("limit", 21);
/* 820 */               jSONObject2.put("total", 9999);
/* 821 */               return jSONObject2.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppHT categoryContent: " + String.valueOf(th));
                        try {
/* 825 */                   JSONObject jSONObject3 = new JSONObject();
/* 826 */                   jSONObject3.put("list", new JSONArray());
/* 827 */                   jSONObject3.put("page", i);
/* 828 */                   jSONObject3.put("pagecount", 0);
/* 829 */                   jSONObject3.put("limit", 21);
/* 830 */                   jSONObject3.put("total", 0);
/* 831 */                   return jSONObject3.toString();
                        } catch (Throwable unused2) {
/* 833 */                   return "{\"list\":[]}";
                        }
                    }
                }

/* 840 */       public String detailContent(List<String> list) {
                    try {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
/* 842 */               linkedHashMap.put("id", list.get(0));
/* 844 */               Map<Integer, List<byte[]>> mapPbParse = pbParse(apiData(post("/api/proto/v5/drama/getDetail", secureBody(linkedHashMap))));
/* 845 */               byte[] bArrFirst = first(mapPbParse, 2);
                        String strOptString = "";
/* 847 */               if (bArrFirst.length > 0) {
/* 848 */                   JSONObject cover = parseCover(bArrFirst);
/* 849 */                   String strOptString2 = cover.optString("path", "");
/* 850 */                   strOptString = strOptString2.length() == 0 ? cover.optString("thumb", "") : strOptString2;
                        }
/* 854 */               LinkedHashMap linkedHashMap2 = new LinkedHashMap();
/* 855 */               Iterator<byte[]> it = all(mapPbParse, 29).iterator();
                        while (it.hasNext()) {
/* 856 */                   Map<Integer, List<byte[]>> mapPbParse2 = pbParse(it.next());
/* 857 */                   String strBts = bts(first(mapPbParse2, 2));
/* 858 */                   String strBts2 = bts(first(mapPbParse2, 4));
/* 859 */                   String strBts3 = bts(first(mapPbParse2, 9));
/* 860 */                   String strBts4 = bts(first(mapPbParse2, 10));
/* 861 */                   if (strBts4.length() <= 0) {
                                strBts4 = strBts3.length() > 0 ? strBts3 : "未知";
                            }
/* 862 */                   if (strBts3.length() > 0 && !strBts4.equals(strBts3)) {
                                strBts4 = strBts4 + " (" + strBts3 + ")";
                            }
/* 864 */                   if (!isVideoFormat(strBts2)) {
/* 867 */                       JSONObject jSONObject = new JSONObject();
/* 868 */                       jSONObject.put("vodPlayFrom", strBts3);
/* 869 */                       jSONObject.put("playUrl", strBts2);
/* 870 */                       strBts2 = b64encode(jSONObject.toString().getBytes(StandardCharsets.UTF_8));
                            }
/* 872 */                   List arrayList = (List) linkedHashMap2.get(strBts4);
                            if (arrayList == null) {
/* 874 */                       arrayList = new ArrayList();
/* 875 */                       linkedHashMap2.put(strBts4, arrayList);
                            }
/* 877 */                   if (strBts.length() <= 0) {
                                strBts = "播放";
                            }
                            arrayList.add(strBts + "$" + strBts2);
                        }
/* 881 */               List<String> listSortFilterLines = sortFilterLines(new ArrayList(linkedHashMap2.keySet()));
/* 883 */               StringBuilder sb = new StringBuilder();
/* 884 */               StringBuilder sb2 = new StringBuilder();
                        for (String str : listSortFilterLines) {
/* 886 */                   if (sb.length() > 0) {
/* 887 */                       sb.append("$$$");
/* 888 */                       sb2.append("$$$");
                            }
/* 890 */                   sb.append(str);
/* 891 */                   StringBuilder sb3 = new StringBuilder();
                            for (String str2 : (List) linkedHashMap2.get(str)) {
/* 893 */                       if (sb3.length() > 0) {
                                    sb3.append('#');
                                }
/* 894 */                       sb3.append(str2);
                            }
/* 896 */                   sb2.append((CharSequence) sb3);
                        }
/* 899 */               JSONObject jSONObject2 = new JSONObject();
/* 900 */               jSONObject2.put("vod_id", list.get(0));
/* 901 */               jSONObject2.put("vod_name", bts(first(mapPbParse, 9)));
/* 902 */               jSONObject2.put("vod_pic", strOptString);
/* 903 */               jSONObject2.put("vod_actor", bts(first(mapPbParse, 25)));
/* 904 */               jSONObject2.put("vod_director", bts(first(mapPbParse, 12)));
/* 905 */               jSONObject2.put("vod_area", bts(first(mapPbParse, 1)));
/* 906 */               jSONObject2.put("vod_year", bts(first(mapPbParse, 18)));
/* 907 */               jSONObject2.put("vod_remarks", bts(first(mapPbParse, 26)));
/* 908 */               jSONObject2.put("vod_content", bts(first(mapPbParse, 6)));
/* 909 */               jSONObject2.put("vod_play_from", sb.toString());
/* 910 */               jSONObject2.put("vod_play_url", sb2.toString());
/* 911 */               JSONObject jSONObject3 = new JSONObject();
/* 912 */               jSONObject3.put("list", new JSONArray().put(jSONObject2));
/* 913 */               return jSONObject3.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppHT detailContent: " + String.valueOf(th));
/* 916 */               return "{\"list\":[]}";
                    }
                }

/* 921 */       public String searchContent(String str, boolean z) {
/* 922 */           return searchContent(str, z, "1");
                }

/* 927 */       public String searchContent(String str, boolean z, String str2) {
                    try {
/* 928 */               LinkedHashMap linkedHashMap = new LinkedHashMap();
/* 929 */               linkedHashMap.put("searchKeys", str);
                        if (str2 == null || str2.length() == 0) {
                            str2 = "1";
                        }
/* 930 */               linkedHashMap.put("page", str2);
/* 931 */               linkedHashMap.put("pagesize", "21");
/* 933 */               JSONArray dramaPage = parseDramaPage(post("/api/proto/v5/drama/search", secureBody(linkedHashMap)));
/* 934 */               JSONArray jSONArray = new JSONArray();
/* 936 */               if (dramaPage.length() > 0) {
                            jSONArray.put(dramaPage.getJSONObject(0));
                        }
/* 937 */               JSONObject jSONObject = new JSONObject();
/* 938 */               jSONObject.put("list", jSONArray);
/* 939 */               return jSONObject.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppHT searchContent: " + String.valueOf(th));
/* 942 */               return "{\"list\":[]}";
                    }
                }

/* 948 */       public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    try {
                        if (isVideoFormat(str2)) {
/* 950 */                   JSONObject jSONObject = new JSONObject();
/* 951 */                   jSONObject.put("parse", 0);
/* 952 */                   jSONObject.put("url", str2);
/* 949 */                   jSONObject.put("header", new JSONObject());
/* 954 */                   jSONObject.put("playUrl", "");
/* 955 */                   return jSONObject.toString();
                        }
/* 958 */               JSONObject jSONObject2 = new JSONObject(new String(b64decode(str2), StandardCharsets.UTF_8));
/* 959 */               LinkedHashMap linkedHashMap = new LinkedHashMap();
/* 960 */               Iterator<String> itKeys = jSONObject2.keys();
/* 961 */               while (itKeys.hasNext()) {
/* 962 */                   String next = itKeys.next();
/* 963 */                   Object objOpt = jSONObject2.opt(next);
/* 964 */                   if (objOpt != null && !String.valueOf(objOpt).equals("null")) {
                                linkedHashMap.put(next, String.valueOf(objOpt));
                            }
                        }
/* 967 */               Map<Integer, List<byte[]>> mapPbParse = pbParse(apiData(post("/api/proto/v5/videoUsableUrl", secureBody(linkedHashMap))));
/* 968 */               JSONObject jSONObject3 = new JSONObject();
/* 969 */               Iterator<byte[]> it = all(mapPbParse, 6).iterator();
                        while (it.hasNext()) {
/* 970 */                   Map<Integer, List<byte[]>> mapPbParse2 = pbParse(it.next());
/* 971 */                   String strBts = bts(first(mapPbParse2, 1));
/* 972 */                   String strBts2 = bts(first(mapPbParse2, 2));
/* 973 */                   if (strBts.length() > 0) {
                                jSONObject3.put(strBts, strBts2);
                            }
                        }
/* 975 */               JSONObject jSONObject4 = new JSONObject();
/* 976 */               jSONObject4.put("parse", 0);
/* 977 */               jSONObject4.put("url", bts(first(mapPbParse, 1)));
/* 978 */               jSONObject4.put("header", jSONObject3);
/* 979 */               jSONObject4.put("playUrl", "");
/* 980 */               return jSONObject4.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppHT playerContent: " + String.valueOf(th));
/* 983 */               JSONObject jSONObject5 = new JSONObject();
                        try {
/* 985 */                   jSONObject5.put("parse", 1);
/* 986 */                   jSONObject5.put("url", str2);
/* 949 */                   jSONObject5.put("header", new JSONObject());
                        } catch (Throwable unused) {
                        }
/* 990 */               return jSONObject5.toString();
                    }
                }
            }
