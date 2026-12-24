            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import android.util.Base64;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.Gulu;
            import com.github.catvod.spider.merge.p027b.u;
            import com.github.catvod.spider.merge.p027b.v;
            import java.io.ByteArrayOutputStream;
            import java.math.BigInteger;
            import java.net.URLEncoder;
            import java.security.AlgorithmParameters;
            import java.security.KeyFactory;
            import java.security.KeyPair;
            import java.security.KeyPairGenerator;
            import java.security.PublicKey;
            import java.security.SecureRandom;
            import java.security.interfaces.ECPublicKey;
            import java.security.spec.ECGenParameterSpec;
            import java.security.spec.ECParameterSpec;
            import java.security.spec.ECPoint;
            import java.security.spec.ECPublicKeySpec;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.HashSet;
            import java.util.Iterator;
            import java.util.List;
            import java.util.Map;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import java.util.zip.Deflater;
            import java.util.zip.Inflater;
            import javax.crypto.Cipher;
            import javax.crypto.KeyAgreement;
            import javax.crypto.Mac;
            import javax.crypto.spec.GCMParameterSpec;
            import javax.crypto.spec.IvParameterSpec;
            import javax.crypto.spec.SecretKeySpec;
            import okhttp3.MediaType;
            import okhttp3.OkHttpClient;
            import okhttp3.Request;
            import okhttp3.RequestBody;
            import okhttp3.Response;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Gulu extends Spider {
                private static final Map<String, Integer> c;
                private static final Map<String, String> d;
                private static final Map<String, String> e;
                private static final Map<String, String> f;
                private OkHttpClient a;
                private GuluCrypto b;

                /* JADX INFO: Access modifiers changed from: package-private */
                public static class GuluCrypto {
                    private OkHttpClient a;
                    private String b;
                    private byte[] c;
                    private boolean e = false;
                    public Map<String, String> f = new HashMap();
                    private String d = b(16);

                    public GuluCrypto(OkHttpClient okHttpClient) {
                        this.a = okHttpClient;
                    }

                    private byte[] a(byte[] bArr) {
                        if (bArr.length == 32) {
                            return bArr;
                        }
                        byte[] bArr2 = new byte[32];
                        if (bArr.length > 32) {
                            System.arraycopy(bArr, bArr.length - 32, bArr2, 0, 32);
                        } else {
                            System.arraycopy(bArr, 0, bArr2, 32 - bArr.length, bArr.length);
                        }
                        return bArr2;
                    }

                    private String b(int i) {
                        StringBuilder sb = new StringBuilder();
                        for (byte b : c(i / 2)) {
                            sb.append(String.format("%02x", Byte.valueOf(b)));
                        }
                        return sb.toString();
                    }

                    private byte[] c(int i) {
                        byte[] bArr = new byte[i];
                        new SecureRandom().nextBytes(bArr);
                        return bArr;
                    }

                    private byte[] d(byte[] bArr, int i, boolean z) {
                        Deflater deflater = new Deflater(i, z);
                        deflater.setInput(bArr);
                        deflater.finish();
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr2 = new byte[1024];
                        while (!deflater.finished()) {
                            byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
                        }
                        deflater.end();
                        return byteArrayOutputStream.toByteArray();
                    }

                    private byte[] e(byte[] bArr, boolean z) {
                        Inflater inflater = new Inflater(z);
                        inflater.setInput(bArr);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr2 = new byte[1024];
                        while (!inflater.finished()) {
                            byteArrayOutputStream.write(bArr2, 0, inflater.inflate(bArr2));
                        }
                        inflater.end();
                        return byteArrayOutputStream.toByteArray();
                    }

                    /* JADX WARN: Type inference failed for: r2v17, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
                    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
                    public boolean boot() {
                        try {
                            boolean z = true;
                            byte[] byteArray = new PbUtil.PbEncoder().writeStr(1, "咕噜咕噜").writeStr(2, "2.3.0").writeStr(3, "com.asjdhjhd.mgd.p5").writeStr(4, this.d).writeStr(5, "230").toByteArray();
                            byte[] bArrCallApi = callApi(1, 0, new PbUtil.PbEncoder().writeStr(1, "v1").writeStr(2, "Android 11").writeStr(3, "gulu").writeBytes(4, byteArray).writeBytes(5, new PbUtil.PbEncoder().writeStr(1, this.d).writeVar(2, 0L).writeStr(3, "11").writeStr(4, "Pixel 4").writeStr(5, "google/redfin/redfin:11/RQ3A.211001.001").writeStr(6, "google").writeStr(7, "redfin").writeVar(8, 0L).writeStr(9, "unknown").writeStr(10, "unknown").writeVar(11, 0L).writeVar(12, 30L).toByteArray()).toByteArray());
                            if (bArrCallApi == null) {
                                z = false;
                            }
                            this.e = z;
                            if (z) {
                                this.f.clear();
                                for (PbUtil.PbField pbField : PbUtil.decode(bArrCallApi)) {
                                    if (pbField.a == 7 && pbField.b == 2) {
                                        String asString = "";
                                        String asString2 = "";
                                        for (PbUtil.PbField pbField2 : PbUtil.decode(pbField.getAsBytes())) {
                                            int i = pbField2.a;
                                            if (i == 2 && pbField2.b == 2) {
                                                asString = pbField2.getAsString();
                                            } else if (i == 3 && pbField2.b == 2) {
                                                asString2 = pbField2.getAsString();
                                            }
                                        }
                                        if (!TextUtils.isEmpty(asString) && !TextUtils.isEmpty(asString2)) {
                                            this.f.put(asString, asString2);
                                        }
                                    }
                                }
                            }
                            return this.e;
                        } catch (Exception unused) {
                            return false;
                        }
                    }

                    public byte[] callApi(int i, int i2, byte[] bArr) {
                        byte[] asBytes;
                        if (this.c == null) {
                            return null;
                        }
                        try {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            byte[] bArrD = d(new PbUtil.PbEncoder().writeVar(1, jCurrentTimeMillis).writeVar(2, i).writeVar(3, i2).writeStr(4, this.d).writeBytes(5, new byte[0]).writeBytes(6, bArr).writeVar(7, jCurrentTimeMillis).toByteArray(), 6, true);
                            byte[] bArrC = c(12);
                            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                            cipher.init(1, new SecretKeySpec(this.c, "AES"), new GCMParameterSpec(128, bArrC));
                            byte[] bArrDoFinal = cipher.doFinal(bArrD);
                            byte[] bArr2 = new byte[bArrDoFinal.length + 12];
                            System.arraycopy(bArrC, 0, bArr2, 0, 12);
                            System.arraycopy(bArrDoFinal, 0, bArr2, 12, bArrDoFinal.length);
                            Response responseExecute = this.a.newCall(new Request.Builder().url("http://103.45.132.22:19987/app/bn/v2").addHeader("Content-Type", "application/x-protobuf").addHeader("User-Agent", "Dalvik/2.1.0 (Linux; U; Android 11; Pixel 4)").addHeader("X-Player-Page-Protection", "1").addHeader("X-Session-Id", this.b).post(RequestBody.create(MediaType.parse("application/x-protobuf"), new PbUtil.PbEncoder().writeVar(1, jCurrentTimeMillis).writeBytes(2, bArr2).toByteArray())).build()).execute();
                            try {
                                if (responseExecute.isSuccessful() && responseExecute.body() != null) {
                                    Iterator<PbUtil.PbField> it = PbUtil.decode(responseExecute.body().bytes()).iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            asBytes = null;
                                            break;
                                        }
                                        PbUtil.PbField next = it.next();
                                        if (next.a == 2 && next.b == 2) {
                                            asBytes = next.getAsBytes();
                                            break;
                                        }
                                    }
                                    if (asBytes != null && asBytes.length >= 28) {
                                        Cipher cipher2 = Cipher.getInstance("AES/GCM/NoPadding");
                                        cipher2.init(2, new SecretKeySpec(this.c, "AES"), new GCMParameterSpec(128, asBytes, 0, 12));
                                        for (PbUtil.PbField pbField : PbUtil.decode(e(cipher2.doFinal(asBytes, 12, asBytes.length - 12), true))) {
                                            if (pbField.a == 4 && pbField.b == 2) {
                                                byte[] asBytes2 = pbField.getAsBytes();
                                                responseExecute.close();
                                                return asBytes2;
                                            }
                                        }
                                        responseExecute.close();
                                        return null;
                                    }
                                    responseExecute.close();
                                    return null;
                                }
                                responseExecute.close();
                                return null;
                            } catch (Throwable th) {
                                if (responseExecute != null) {
                                    try {
                                        responseExecute.close();
                                    } catch (Throwable unused) {
                                    }
                                }
                                throw th;
                            }
                        } catch (Exception unused2) {
                            return null;
                        }
                    }

                    public boolean handshake() {
                        try {
                            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC");
                            keyPairGenerator.initialize(new ECGenParameterSpec("secp256r1"));
                            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                            ECPublicKey eCPublicKey = (ECPublicKey) keyPairGenerateKeyPair.getPublic();
                            byte[] bArrA = a(eCPublicKey.getW().getAffineX().toByteArray());
                            byte[] bArrA2 = a(eCPublicKey.getW().getAffineY().toByteArray());
                            byte[] bArr = new byte[65];
                            bArr[0] = 4;
                            System.arraycopy(bArrA, 0, bArr, 1, 32);
                            System.arraycopy(bArrA2, 0, bArr, 33, 32);
                            byte[] byteArray = new PbUtil.PbEncoder().writeBytes(1, bArr).writeStr(2, "1.0.0").writeBytes(3, new PbUtil.PbEncoder().writeVar(1, 1L).writeVar(2, 1L).writeVar(3, 1L).toByteArray()).toByteArray();
                            String strB = b(32);
                            byte[] bArrC = c(16);
                            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                            cipher.init(1, new SecretKeySpec(strB.getBytes("UTF-8"), "AES"), new IvParameterSpec(bArrC));
                            byte[] bArrDoFinal = cipher.doFinal(d(byteArray, 5, false));
                            byte[] bArr2 = new byte[bArrC.length + bArrDoFinal.length];
                            System.arraycopy(bArrC, 0, bArr2, 0, bArrC.length);
                            System.arraycopy(bArrDoFinal, 0, bArr2, bArrC.length, bArrDoFinal.length);
                            Response responseExecute = this.a.newCall(new Request.Builder().url("http://103.45.132.22:19987/app/bn/v2").addHeader("Content-Type", "application/x-protobuf").addHeader("User-Agent", "Dalvik/2.1.0 (Linux; U; Android 11; Pixel 4)").addHeader("X-Player-Page-Protection", "1").addHeader("X-Handshake-Key", strB).post(RequestBody.create(MediaType.parse("text/plain"), Base64.encodeToString(bArr2, 2))).build()).execute();
                            try {
                                if (responseExecute.isSuccessful() && responseExecute.body() != null) {
                                    byte[] bArrDecode = Base64.decode(responseExecute.body().string(), 0);
                                    Cipher cipher2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
                                    cipher2.init(2, new SecretKeySpec(strB.getBytes("UTF-8"), "AES"), new IvParameterSpec(bArrDecode, 0, 16));
                                    String asString = "";
                                    byte[] asBytes = null;
                                    for (PbUtil.PbField pbField : PbUtil.decode(e(cipher2.doFinal(bArrDecode, 16, bArrDecode.length - 16), false))) {
                                        int i = pbField.a;
                                        if (i == 1) {
                                            asString = pbField.getAsString();
                                        } else if (i == 2) {
                                            asBytes = pbField.getAsBytes();
                                        }
                                    }
                                    if (!TextUtils.isEmpty(asString) && asBytes != null) {
                                        byte[] bArr3 = new byte[32];
                                        byte[] bArr4 = new byte[32];
                                        System.arraycopy(asBytes, 1, bArr3, 0, 32);
                                        System.arraycopy(asBytes, 33, bArr4, 0, 32);
                                        ECPoint eCPoint = new ECPoint(new BigInteger(1, bArr3), new BigInteger(1, bArr4));
                                        AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("EC");
                                        algorithmParameters.init(new ECGenParameterSpec("secp256r1"));
                                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new ECPublicKeySpec(eCPoint, (ECParameterSpec) algorithmParameters.getParameterSpec(ECParameterSpec.class)));
                                        KeyAgreement keyAgreement = KeyAgreement.getInstance("ECDH");
                                        keyAgreement.init(keyPairGenerateKeyPair.getPrivate());
                                        keyAgreement.doPhase(publicKeyGeneratePublic, true);
                                        byte[] bArrA3 = a(keyAgreement.generateSecret());
                                        Mac mac = Mac.getInstance("HmacSHA256");
                                        mac.init(new SecretKeySpec(asString.getBytes("UTF-8"), "HmacSHA256"));
                                        mac.init(new SecretKeySpec(mac.doFinal(bArrA3), "HmacSHA256"));
                                        byte[] bArrDoFinal2 = mac.doFinal(new byte[]{118, 50, 45, 115, 101, 115, 115, 105, 111, 110, 1});
                                        byte[] bArr5 = new byte[32];
                                        this.c = bArr5;
                                        System.arraycopy(bArrDoFinal2, 0, bArr5, 0, 32);
                                        this.b = asString;
                                        responseExecute.close();
                                        return true;
                                    }
                                    responseExecute.close();
                                    return false;
                                }
                                responseExecute.close();
                                return false;
                            } catch (Throwable th) {
                                if (responseExecute != null) {
                                    try {
                                        responseExecute.close();
                                    } catch (Throwable unused) {
                                    }
                                }
                                throw th;
                            }
                        } catch (Exception unused2) {
                            return false;
                        }
                    }

                    public boolean isBooted() {
                        return this.e && this.c != null;
                    }
                }

                static class PbUtil {

                    public static class PbEncoder {
                        private final ByteArrayOutputStream a = new ByteArrayOutputStream();

                        public byte[] toByteArray() {
                            return this.a.toByteArray();
                        }

                        public PbEncoder writeBytes(int i, byte[] bArr) {
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            writeTag(i, 2);
                            writeVarint(bArr.length);
                            try {
                                this.a.write(bArr);
                            } catch (Exception unused) {
                            }
                            return this;
                        }

                        public PbEncoder writeStr(int i, String str) {
                            if (str == null) {
                                str = "";
                            }
                            try {
                                return writeBytes(i, str.getBytes("UTF-8"));
                            } catch (Exception unused) {
                                return writeBytes(i, str.getBytes());
                            }
                        }

                        public PbEncoder writeTag(int i, int i2) {
                            return writeVarint(((long) i2) | (((long) i) << 3));
                        }

                        public PbEncoder writeVar(int i, long j) {
                            writeTag(i, 0);
                            writeVarint(j);
                            return this;
                        }

                        public PbEncoder writeVarint(long j) {
                            while (true) {
                                int i = (int) (127 & j);
                                j >>>= 7;
                                if (j == 0) {
                                    this.a.write(i);
                                    return this;
                                }
                                this.a.write(i | 128);
                            }
                        }
                    }

                    public static class PbField {
                        public int a;
                        public int b;
                        public Object c;

                        public PbField(int i, int i2, Object obj) {
                            this.a = i;
                            this.b = i2;
                            this.c = obj;
                        }

                        public byte[] getAsBytes() {
                            Object obj = this.c;
                            return obj instanceof byte[] ? (byte[]) obj : new byte[0];
                        }

                        public long getAsLong() {
                            Object obj = this.c;
                            if (obj instanceof Long) {
                                return ((Long) obj).longValue();
                            }
                            return 0L;
                        }

                        public String getAsString() {
                            try {
                                Object obj = this.c;
                                return obj instanceof byte[] ? new String((byte[]) obj, "UTF-8") : "";
                            } catch (Exception unused) {
                                return "";
                            }
                        }
                    }

                    PbUtil() {
                    }

                    private static long a(byte[] bArr, int[] iArr) throws Exception {
                        long j = 0;
                        int i = 0;
                        while (iArr[0] < bArr.length) {
                            int i2 = iArr[0];
                            iArr[0] = i2 + 1;
                            int i3 = bArr[i2] & 255;
                            j |= ((long) (i3 & 127)) << i;
                            if ((i3 & 128) == 0) {
                                return j;
                            }
                            i += 7;
                            if (i >= 64) {
                                throw new Exception("Varint too long");
                            }
                        }
                        throw new Exception("Malformed varint");
                    }

                    public static List<PbField> decode(byte[] bArr) {
                        PbField pbField;
                        ArrayList arrayList = new ArrayList();
                        if (bArr != null && bArr.length != 0) {
                            int[] iArr = {0};
                            while (iArr[0] < bArr.length) {
                                try {
                                    long jA = a(bArr, iArr);
                                    int i = (int) (jA >>> 3);
                                    int i2 = (int) (jA & 7);
                                    if (i2 != 0) {
                                        if (i2 != 2) {
                                            if (i2 != 1) {
                                                if (i2 != 5) {
                                                    break;
                                                }
                                                iArr[0] = iArr[0] + 4;
                                            } else {
                                                iArr[0] = iArr[0] + 8;
                                            }
                                        } else {
                                            int iA = (int) a(bArr, iArr);
                                            if (iArr[0] + iA > bArr.length) {
                                                break;
                                            }
                                            byte[] bArr2 = new byte[iA];
                                            System.arraycopy(bArr, iArr[0], bArr2, 0, iA);
                                            iArr[0] = iArr[0] + iA;
                                            pbField = new PbField(i, i2, bArr2);
                                        }
                                    } else {
                                        pbField = new PbField(i, i2, Long.valueOf(a(bArr, iArr)));
                                    }
                                    arrayList.add(pbField);
                                } catch (Exception unused) {
                                }
                            }
                        }
                        return arrayList;
                    }
                }

                private static class SourceGroup {
                    String a;
                    List<String[]> b;

                    SourceGroup(String str, List<String[]> list) {
                        this.a = str;
                        this.b = list;
                    }
                }

                static {
                    HashMap map = new HashMap();
                    c = map;
                    HashMap map2 = new HashMap();
                    d = map2;
                    HashMap map3 = new HashMap();
                    e = map3;
                    HashMap map4 = new HashMap();
                    f = map4;
                    map.put("movie", 8);
                    map.put("tv", 9);
                    map.put("variety", 10);
                    map.put("anime", 11);
                    map.put("short", 12);
                    map.put("doc", 6);
                    map.put("cn", 34);
                    map.put("hk", 41);
                    map.put("tw", 42);
                    map.put("us", 35);
                    map.put("kr", 36);
                    map.put("jp", 38);
                    map.put("th", 39);
                    map.put("uk", 37);
                    map.put("ru", 45);
                    map2.put("CO4K_", "咖啡4K");
                    map2.put("rose_", "咖啡4K");
                    map2.put("NBY-", "蚂蚁");
                    map2.put("qsvip-", "熊出没");
                    map2.put("qingshan-", "熊出没");
                    map2.put("JP-", "旋风金牌");
                    map2.put("xfy-", "新咕噜4K");
                    map3.put("咖啡4K", "https://co4k.1ljx.com:32010/api/?key=6db7285d-c228-4cee-918e-67a01ef7c3f8&url=");
                    map3.put("蚂蚁", "https://api.nbyjson.top:7788/api/?key=8LJohkjTZHC2F9ct48&url=");
                    map3.put("熊出没", "https://jf.hxx2023.cc/api?key=Uw5rZokFSAywqcLN&url=");
                    map3.put("旋风金牌", "http://111.170.58.215:4470/api.php?id=");
                    map3.put("咕噜金牌", "http://111.170.58.215:4470/api.php?id=");
                    map3.put("新咕噜4K", "http://172.247.189.48:7788/dsxt/api.php?user=xt&key=969632c8da19b3ef8c56e5b51011d5e0&j=19227eae77225a30&url=");
                    map3.put("咕噜4K", "http://172.247.189.48:7788/dsxt/api.php?user=xt&key=e1234a9df0358c6d78f20721a1b7b055&j=b8582063bca37121&url=");
                    map4.put("dyttm3u8", "电影天堂");
                    map4.put("bfzym3u8", "暴风资源");
                    map4.put("lzm3u8", "量子资源");
                    map4.put("ffm3u8", "非凡资源");
                    map4.put("qq", "腾讯视频");
                    map4.put("qiyi", "爱奇艺");
                    map4.put("youku", "优酷");
                    map4.put("newxfyun", "咕噜4K");
                    map4.put("xfyun", "咕噜4K二线");
                    map4.put("CO4K", "咖啡4K超清");
                    map4.put("jplink", "金牌极速");
                    map4.put("rose", "玫瑰4K");
                    map4.put("NBY", "蚂蚁资源");
                    map4.put("qsvip", "旋风VIP");
                    map4.put("qingshan", "青山资源");
                }

                public static /* synthetic */ void a(Gulu gulu) {
                    if (gulu.b.handshake()) {
                        gulu.b.boot();
                    }
                }

                private com.github.catvod.spider.merge.p028c.e b(byte[] bArr) {
                    String asString = "";
                    String asString2 = "";
                    String strValueOf = asString2;
                    String strValueOf2 = null;
                    String asString3 = null;
                    for (PbUtil.PbField pbField : PbUtil.decode(bArr)) {
                        int i = pbField.b;
                        if (i == 0) {
                            int i2 = pbField.a;
                            if (i2 == 1) {
                                strValueOf2 = String.valueOf(pbField.getAsLong());
                            } else if (i2 == 2) {
                                strValueOf = String.valueOf(pbField.getAsLong());
                            }
                        } else if (i == 2) {
                            int i3 = pbField.a;
                            if (i3 == 3) {
                                asString3 = pbField.getAsString();
                            } else if (i3 == 6) {
                                asString = pbField.getAsString();
                            } else if (i3 == 11 || (i3 == 9 && TextUtils.isEmpty(asString2))) {
                                asString2 = pbField.getAsString();
                            }
                        }
                    }
                    if (TextUtils.isEmpty(strValueOf2) || TextUtils.isEmpty(asString3)) {
                        return null;
                    }
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    eVar.j(strValueOf2);
                    eVar.k(asString3);
                    eVar.l(asString);
                    eVar.o(asString2);
                    eVar.q(strValueOf);
                    return eVar;
                }

                private void d() {
                    if (this.b.isBooted() || !this.b.handshake()) {
                        return;
                    }
                    this.b.boot();
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
                private String e(String str) {
                    for (String str2 : d.keySet()) {
                        if (str.startsWith(str2)) {
                            return str2;
                        }
                    }
                    return null;
                }

                private List<com.github.catvod.spider.merge.p028c.e> f(byte[] bArr, int i) {
                    com.github.catvod.spider.merge.p028c.e eVarB;
                    ArrayList arrayList = new ArrayList();
                    if (bArr == null) {
                        return arrayList;
                    }
                    for (PbUtil.PbField pbField : PbUtil.decode(bArr)) {
                        if (pbField.b == 2 && pbField.getAsBytes().length >= 30) {
                            try {
                                List<PbUtil.PbField> listDecode = PbUtil.decode(pbField.getAsBytes());
                                boolean z = false;
                                for (PbUtil.PbField pbField2 : listDecode) {
                                    if (pbField2.a == 66 && pbField2.b == 2) {
                                        com.github.catvod.spider.merge.p028c.e eVarB2 = b(pbField2.getAsBytes());
                                        if (eVarB2 != null) {
                                            arrayList.add(eVarB2);
                                        }
                                        z = true;
                                    }
                                }
                                if (!z) {
                                    boolean z2 = false;
                                    for (PbUtil.PbField pbField3 : listDecode) {
                                        if (pbField3.a == 2 && pbField3.b == 0) {
                                            z2 = true;
                                        }
                                    }
                                    if (z2) {
                                        com.github.catvod.spider.merge.p028c.e eVarB3 = b(pbField.getAsBytes());
                                        if (eVarB3 != null) {
                                            arrayList.add(eVarB3);
                                        }
                                    } else {
                                        for (PbUtil.PbField pbField4 : listDecode) {
                                            if (pbField4.a == 3 && pbField4.b == 2 && pbField4.getAsBytes().length > 30 && (eVarB = b(pbField4.getAsBytes())) != null) {
                                                arrayList.add(eVarB);
                                            }
                                        }
                                    }
                                    if (arrayList.size() >= i) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                    return arrayList.subList(0, Math.min(arrayList.size(), i));
                }

                private String i(String str) {
                    if (str == null) {
                        return str;
                    }
                    try {
                        return str.contains(".m3u8") ? str.replaceAll("/\\d{3,4}k[bB]?/", "/2000k/").replaceAll("index_\\d+k", "index_2000k").replaceAll("/720[pP]/", "/1080p/") : str;
                    } catch (Exception unused) {
                        return str;
                    }
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Integer>] */
                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    int i;
                    d();
                    try {
                        i = Integer.parseInt(str2);
                    } catch (Exception unused) {
                        i = 1;
                    }
                    ?? r0 = c;
                    int iIntValue = r0.containsKey(str) ? ((Integer) r0.get(str)).intValue() : 9;
                    int i2 = 2;
                    PbUtil.PbEncoder pbEncoderWriteVar = new PbUtil.PbEncoder().writeVar(1, iIntValue).writeVar(2, i);
                    if (map != null) {
                        String str3 = map.get("year");
                        if (!TextUtils.isEmpty(str3)) {
                            pbEncoderWriteVar.writeStr(3, str3);
                        }
                        String str4 = map.get("sort");
                        if (!TextUtils.isEmpty(str4)) {
                            pbEncoderWriteVar.writeBytes(5, new PbUtil.PbEncoder().writeVar(1, 1L).writeVar(2, 0L).writeStr(3, str4).toByteArray());
                        }
                    }
                    List<com.github.catvod.spider.merge.p028c.e> listF = f(this.b.callApi(3, 66, pbEncoderWriteVar.toByteArray()), 100);
                    if (iIntValue >= 8 && iIntValue <= 12) {
                        i2 = 10;
                    } else if (iIntValue == 6) {
                        i2 = 3;
                    }
                    boolean z2 = listF.size() >= i2;
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    cVar.w(listF);
                    cVar.i(i, z2 ? i + 1 : i, Math.max(listF.size(), 12), listF.size());
                    return cVar.toString();
                }

                /* JADX WARN: Type inference failed for: r8v5, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
                public String detailContent(List<String> list) {
                    Iterator<PbUtil.PbField> it;
                    Iterator<PbUtil.PbField> it2;
                    Iterator<PbUtil.PbField> it3;
                    Iterator<PbUtil.PbField> it4;
                    int i;
                    d();
                    long j = Long.parseLong(list.get(0));
                    int i2 = 1;
                    int i3 = 5;
                    byte[] bArrCallApi = this.b.callApi(3, 62, new PbUtil.PbEncoder().writeVar(1, j).writeStr(4, "APP_PLATFORM_ANDROID_TV").writeVar(5, 0L).toByteArray());
                    if (bArrCallApi == null || bArrCallApi.length == 0) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    eVar.j(String.valueOf(j));
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList<SourceGroup> arrayList4 = new ArrayList();
                    Iterator<PbUtil.PbField> it5 = PbUtil.decode(bArrCallApi).iterator();
                    while (it5.hasNext()) {
                        PbUtil.PbField next = it5.next();
                        int i4 = next.b;
                        if (i4 != 0) {
                            int i5 = next.a;
                            if (i5 == i3) {
                                eVar.k(next.getAsString());
                            } else if (i5 == 13) {
                                eVar.l(next.getAsString());
                            } else if (i5 == 17) {
                                arrayList.add(next.getAsString());
                            } else if (i5 == 18) {
                                arrayList2.add(next.getAsString());
                            } else if (i5 == 12) {
                                arrayList3.add(next.getAsString());
                            } else if (i5 == 21) {
                                eVar.h(next.getAsString());
                            } else if (i5 == 22) {
                                eVar.o(next.getAsString());
                            } else if (i5 == 28) {
                                eVar.g(next.getAsString());
                            } else if (i5 == 30) {
                                eVar.q(next.getAsString());
                            } else {
                                if (i5 == 75) {
                                    int i6 = 2;
                                    if (i4 == 2) {
                                        List<PbUtil.PbField> listDecode = PbUtil.decode(next.getAsBytes());
                                        ArrayList arrayList5 = new ArrayList();
                                        Iterator<PbUtil.PbField> it6 = listDecode.iterator();
                                        String asString = "";
                                        while (it6.hasNext()) {
                                            PbUtil.PbField next2 = it6.next();
                                            int i7 = next2.a;
                                            if (i7 == i2 && next2.b == i6) {
                                                asString = next2.getAsString();
                                            } else {
                                                if (i7 == i6 && next2.b == i6 && next2.getAsBytes().length > 10) {
                                                    Iterator<PbUtil.PbField> it7 = PbUtil.decode(next2.getAsBytes()).iterator();
                                                    String asString2 = "";
                                                    String strA = asString2;
                                                    String strValueOf = strA;
                                                    while (it7.hasNext()) {
                                                        Iterator<PbUtil.PbField> it8 = it5;
                                                        PbUtil.PbField next3 = it7.next();
                                                        Iterator<PbUtil.PbField> it9 = it7;
                                                        int i8 = next3.a;
                                                        if (i8 == i2 && next3.b == 0) {
                                                            strValueOf = String.valueOf(next3.getAsLong());
                                                            it4 = it6;
                                                        } else {
                                                            if (i8 == 3) {
                                                                it4 = it6;
                                                                i = 2;
                                                                if (next3.b == 2) {
                                                                    asString2 = next3.getAsString();
                                                                }
                                                            } else {
                                                                it4 = it6;
                                                                i = 2;
                                                            }
                                                            if (i8 == 4 && next3.b == i) {
                                                                strA = next3.getAsString();
                                                            }
                                                        }
                                                        i2 = 1;
                                                        it5 = it8;
                                                        it7 = it9;
                                                        it6 = it4;
                                                    }
                                                    it2 = it5;
                                                    it3 = it6;
                                                    if (!TextUtils.isEmpty(asString2)) {
                                                        if (TextUtils.isEmpty(strA)) {
                                                            strA = u.a("第", strValueOf, "集");
                                                        }
                                                        arrayList5.add(new String[]{strA, asString2});
                                                    }
                                                }
                                                i2 = 1;
                                                i6 = 2;
                                                it5 = it2;
                                                it6 = it3;
                                            }
                                            it2 = it5;
                                            it3 = it6;
                                            i2 = 1;
                                            i6 = 2;
                                            it5 = it2;
                                            it6 = it3;
                                        }
                                        it = it5;
                                        if (!arrayList5.isEmpty()) {
                                            arrayList4.add(new SourceGroup(asString, arrayList5));
                                        }
                                    }
                                }
                                i2 = 1;
                                i3 = 5;
                                it5 = it;
                            }
                            it = it5;
                            i2 = 1;
                            i3 = 5;
                            it5 = it;
                        }
                    }
                    eVar.f(TextUtils.join("、", arrayList.subList(0, Math.min(arrayList.size(), 12))));
                    eVar.i(TextUtils.join("、", arrayList2));
                    eVar.e(TextUtils.join("/", arrayList3.subList(0, Math.min(arrayList3.size(), 4))));
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    HashSet hashSet = new HashSet();
                    for (SourceGroup sourceGroup : arrayList4) {
                        ArrayList arrayList8 = new ArrayList();
                        for (String[] strArr : sourceGroup.b) {
                            if (strArr[1].startsWith("http") || e(strArr[1]) != null) {
                                arrayList8.add(strArr[0] + "$" + strArr[1]);
                            }
                        }
                        if (!arrayList8.isEmpty()) {
                            ?? r8 = f;
                            boolean zContainsKey = r8.containsKey(sourceGroup.a);
                            String strA2 = sourceGroup.a;
                            if (zContainsKey) {
                                strA2 = (String) r8.get(strA2);
                            }
                            if (hashSet.contains(strA2)) {
                                strA2 = com.github.catvod.spider.merge.A.b.a(strA2, "2");
                            }
                            hashSet.add(strA2);
                            arrayList6.add(strA2);
                            arrayList7.add(TextUtils.join("#", arrayList8));
                        }
                    }
                    eVar.m(TextUtils.join("$$$", arrayList6));
                    eVar.n(TextUtils.join("$$$", arrayList7));
                    String strM = com.github.catvod.spider.merge.p028c.c.m(eVar);
                    com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(strM);
                    return strM;
                }

                public String homeContent(boolean z) throws JSONException {
                    d();
                    ArrayList arrayList = new ArrayList();
                    JSONObject jSONObject = new JSONObject();
                    int i = 12;
                    char c2 = 0;
                    char c3 = 1;
                    String[][] strArr = {new String[]{"movie", "电影"}, new String[]{"tv", "电视剧"}, new String[]{"variety", "综艺"}, new String[]{"anime", "动漫"}, new String[]{"short", "短剧"}, new String[]{"doc", "纪录片"}, new String[]{"cn", "大陆剧"}, new String[]{"hk", "港剧"}, new String[]{"tw", "台剧"}, new String[]{"us", "美剧"}, new String[]{"kr", "韩剧"}, new String[]{"jp", "日剧"}};
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(new JSONObject().put("n", "全部").put("v", ""));
                    for (int i2 = 2026; i2 >= 2010; i2--) {
                        jSONArray.put(new JSONObject().put("n", String.valueOf(i2)).put("v", String.valueOf(i2)));
                    }
                    jSONArray.put(new JSONObject().put("n", "更早").put("v", "2009"));
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put(new JSONObject().put("n", "最热").put("v", "vod_hits_week"));
                    jSONArray2.put(new JSONObject().put("n", "最新").put("v", "vod_time"));
                    jSONArray2.put(new JSONObject().put("n", "评分").put("v", "vod_score"));
                    int i3 = 0;
                    while (i3 < i) {
                        String[] strArr2 = strArr[i3];
                        String str = strArr2[c2];
                        arrayList.add(new com.github.catvod.spider.merge.p028c.a(str, strArr2[c3]));
                        JSONArray jSONArray3 = new JSONArray();
                        jSONArray3.put(new JSONObject().put("key", "year").put("name", "年份").put("init", "").put("value", jSONArray));
                        jSONArray3.put(new JSONObject().put("key", "sort").put("name", "排序").put("init", "vod_hits_week").put("value", jSONArray2));
                        jSONObject.put(str, jSONArray3);
                        i3++;
                        i = 12;
                        c2 = 0;
                        c3 = 1;
                    }
                    return com.github.catvod.spider.merge.p028c.c.r(arrayList, new ArrayList(), jSONObject);
                }

                public String homeVideoContent() {
                    d();
                    List<com.github.catvod.spider.merge.p028c.e> arrayList = new ArrayList<>();
                    try {
                        byte[] bArrCallApi = this.b.callApi(3, 66, new PbUtil.PbEncoder().writeVar(1, 9L).writeVar(2, 1L).toByteArray());
                        if (bArrCallApi != null && bArrCallApi.length > 0) {
                            arrayList = f(bArrCallApi, 24);
                        }
                    } catch (Exception unused) {
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                public void init(Context context, String str) {
                    super.init(context, str);
                    OkHttpClient okHttpClientBuild = new OkHttpClient.Builder().build();
                    this.a = okHttpClientBuild;
                    this.b = new GuluCrypto(okHttpClientBuild);
                    new Thread(new Runnable() { // from class: com.github.catvod.spider.merge.J.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            Gulu.a((Gulu) this);
                        }
                    }).start();
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r6v10, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
                /* JADX WARN: Type inference failed for: r6v12, types: [java.util.HashMap] */
                /* JADX WARN: Type inference failed for: r6v19 */
                /* JADX WARN: Type inference failed for: r6v20 */
                /* JADX WARN: Type inference failed for: r6v8, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
                public String playerContent$EasyParse(String str, String str2, List<String> list) throws InterruptedException {
                    String str3;
                    String strGroup;
                    com.github.catvod.spider.merge.p026a.a.V(str2);
                    if (TextUtils.isEmpty(str2)) {
                        str3 = "Empty ID";
                    } else {
                        HashMap mapB = v.b("User-Agent", "Dalvik/2.1.0 (Linux; U; Android 11; Pixel 4)");
                        if (str2.startsWith("http")) {
                            int i = (str2.contains(".m3u8") || str2.contains("m.php")) ? 1 : 0;
                            com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                            cVar.u(i(str2));
                            cVar.k(i ^ 1);
                            cVar.e((Map<String, String>) mapB);
                            return com.github.catvod.spider.merge.p026a.a.addDanmaku(cVar.toString());
                        }
                        if ((str2.startsWith("CO4K_") || str2.startsWith("rose_")) && str2.contains("+") && !str2.contains("%2B")) {
                            str2 = URLEncoder.encode(str2.replace(" ", "+"), "UTF-8").replace("%3A", ":").replace("%2C", ",").replace("%5F", "_").replace("%2D", "-");
                        }
                        String strE = e(str2);
                        if (strE == null) {
                            str3 = "Unknown Prefix";
                        } else {
                            String str4 = (String) d.get(strE);
                            ?? r6 = this.b.f;
                            String str5 = (String) ((r6 == 0 || !r6.containsKey(str4)) ? e : this.b.f).get(str4);
                            if (str5 == null) {
                                str3 = "Missing API Template";
                            } else {
                                for (int i2 = 0; i2 < 2; i2++) {
                                    try {
                                        Response responseExecute = this.a.newCall(new Request.Builder().url(str5 + URLEncoder.encode(str2, "UTF-8")).header("User-Agent", "Dalvik/2.1.0 (Linux; U; Android 11; Pixel 4)").get().build()).execute();
                                        try {
                                            if (responseExecute.isSuccessful() && responseExecute.body() != null) {
                                                String strString = responseExecute.body().string();
                                                try {
                                                    strGroup = new JSONObject(strString).optString("url", "").trim();
                                                } catch (Exception unused) {
                                                    Matcher matcher = Pattern.compile("\"url\"\\s*:\\s*\"([^\"]+)\"").matcher(strString);
                                                    strGroup = matcher.find() ? matcher.group(1) : "";
                                                }
                                                if (!TextUtils.isEmpty(strGroup)) {
                                                    com.github.catvod.spider.merge.p028c.c cVar2 = new com.github.catvod.spider.merge.p028c.c();
                                                    cVar2.u(i(strGroup.replace("\\/", "/")));
                                                    cVar2.k(0);
                                                    cVar2.e((Map<String, String>) mapB);
                                                    String strAddDanmaku = com.github.catvod.spider.merge.p026a.a.addDanmaku(cVar2.toString());
                                                    responseExecute.close();
                                                    return strAddDanmaku;
                                                }
                                            }
                                            responseExecute.close();
                                        } catch (Throwable th) {
                                            if (responseExecute != null) {
                                                try {
                                                    responseExecute.close();
                                                } catch (Throwable unused2) {
                                                }
                                            }
                                            throw th;
                                        }
                                    } catch (Exception unused3) {
                                        continue;
                                    }
                                    Thread.sleep(600L);
                                }
                                str3 = "Parse Failed";
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.c(str3);
                }

                public String searchContent(String str, boolean z) {
                    return searchContent(str, z, "1");
                }

                public String searchContent(String str, boolean z, String str2) throws InterruptedException {
                    int i;
                    d();
                    try {
                        i = Integer.parseInt(str2);
                    } catch (Exception unused) {
                        i = 1;
                    }
                    byte[] byteArray = new PbUtil.PbEncoder().writeStr(1, str).writeVar(2, i).writeBytes(5, new PbUtil.PbEncoder().writeVar(1, 1L).writeVar(2, 0L).writeStr(3, "vod_hits_week").toByteArray()).toByteArray();
                    byte[] bArrCallApi = null;
                    for (int i2 = 0; i2 < 3 && ((bArrCallApi = this.b.callApi(3, 61, byteArray)) == null || bArrCallApi.length <= 200); i2++) {
                        Thread.sleep((long) (Math.pow(2.0d, i2) * 500.0d));
                    }
                    if (bArrCallApi == null || bArrCallApi.length < 200) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    List<com.github.catvod.spider.merge.p028c.e> listF = f(bArrCallApi, 100);
                    boolean z2 = listF.size() >= 10;
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    cVar.w(listF);
                    cVar.i(i, z2 ? i + 1 : i, Math.max(listF.size(), 12), listF.size());
                    return cVar.toString();
                }
            }
