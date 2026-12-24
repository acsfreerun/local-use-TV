            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import android.util.Base64;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.h;
            import java.io.ByteArrayOutputStream;
            import java.io.UnsupportedEncodingException;
            import java.security.InvalidAlgorithmParameterException;
            import java.security.InvalidKeyException;
            import java.security.MessageDigest;
            import java.security.NoSuchAlgorithmException;
            import java.security.SecureRandom;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import java.util.UUID;
            import java.util.zip.Inflater;
            import javax.crypto.BadPaddingException;
            import javax.crypto.Cipher;
            import javax.crypto.IllegalBlockSizeException;
            import javax.crypto.NoSuchPaddingException;
            import javax.crypto.spec.IvParameterSpec;
            import javax.crypto.spec.SecretKeySpec;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class App99 extends Spider {
                private String a = "";
                private String b = "";
                private String c = "";
                private String d = "";
                private String e = "";
                private HashMap g = new HashMap();

                public App99() {
                    new HashMap();
                }

                private List<com.github.catvod.spider.merge.c.b.a> a(JSONArray jSONArray) {
                    ArrayList arrayList = new ArrayList();
                    if (jSONArray != null && jSONArray.length() != 0) {
                        for (int i = 0; i < jSONArray.length(); i++) {
                            String strOptString = jSONArray.optString(i);
                            if (!TextUtils.isEmpty(strOptString)) {
                                arrayList.add(new com.github.catvod.spider.merge.c.b.a(strOptString, strOptString));
                            }
                        }
                    }
                    return arrayList;
                }

                private List<com.github.catvod.spider.merge.p028c.e> b(JSONArray jSONArray) throws JSONException {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.j(jSONObject.optString("id"));
                        eVar.k(jSONObject.optString("name"));
                        eVar.l(jSONObject.optString("pic"));
                        eVar.o(jSONObject.optString("remarks"));
                        eVar.q(jSONObject.optString("year"));
                        eVar.h(jSONObject.optString("blurb"));
                        eVar.e(jSONObject.optString("class"));
                        eVar.g(jSONObject.optString("area"));
                        eVar.f(jSONObject.optString("actor"));
                        eVar.i(jSONObject.optString("director"));
                        arrayList.add(eVar);
                    }
                    return arrayList;
                }

                private String c(String str, String str2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    if (TextUtils.isEmpty(str2)) {
                        str2 = this.c;
                    }
                    byte[] bArrDecode = Base64.decode(str, 2);
                    byte[] bArr = new byte[16];
                    int length = bArrDecode.length - 16;
                    byte[] bArr2 = new byte[length];
                    System.arraycopy(bArrDecode, 0, bArr, 0, 16);
                    System.arraycopy(bArrDecode, 16, bArr2, 0, length);
                    SecretKeySpec secretKeySpec = new SecretKeySpec(str2.replace("-", "").getBytes("UTF-8"), "AES");
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    cipher.init(2, secretKeySpec, new IvParameterSpec(bArr));
                    byte[] bArrDoFinal = cipher.doFinal(bArr2);
                    try {
                        Inflater inflater = new Inflater();
                        inflater.setInput(bArrDoFinal);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArrDoFinal.length);
                        byte[] bArr3 = new byte[1024];
                        while (!inflater.finished()) {
                            byteArrayOutputStream.write(bArr3, 0, inflater.inflate(bArr3));
                        }
                        byteArrayOutputStream.close();
                        return byteArrayOutputStream.toString("UTF-8");
                    } catch (Exception unused) {
                        return new String(bArrDoFinal, "UTF-8");
                    }
                }

                private String d(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException {
                    String str2 = TextUtils.isEmpty("") ? this.c : "";
                    byte[] bytes = str.getBytes("UTF-8");
                    SecretKeySpec secretKeySpec = new SecretKeySpec(str2.replace("-", "").getBytes("UTF-8"), "AES");
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    cipher.init(1, secretKeySpec);
                    byte[] bArrDoFinal = cipher.doFinal(bytes);
                    byte[] iv = cipher.getIV();
                    byte[] bArr = new byte[iv.length + bArrDoFinal.length];
                    System.arraycopy(iv, 0, bArr, 0, iv.length);
                    System.arraycopy(bArrDoFinal, 0, bArr, iv.length, bArrDoFinal.length);
                    return Base64.encodeToString(bArr, 2);
                }

                private String e() {
                    byte[] bArr = new byte[16];
                    new SecureRandom().nextBytes(bArr);
                    return Base64.encodeToString(bArr, 2);
                }

                private Map<String, String> f() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", this.d);
                    map.put("Accept", "application/json");
                    map.put("Content-Type", "application/json");
                    map.put("client_type", "android");
                    return map;
                }

                private Map<String, String> g(String str, String str2, String str3) {
                    String string;
                    try {
                        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(String.format("%s:%s:%s:%s", str3, str2, str, this.b).getBytes("UTF-8"));
                        StringBuilder sb = new StringBuilder();
                        for (byte b : bArrDigest) {
                            String hexString = Integer.toHexString(b & 255);
                            if (hexString.length() == 1) {
                                sb.append('0');
                            }
                            sb.append(hexString);
                        }
                        string = sb.toString();
                    } catch (Exception unused) {
                        string = "";
                    }
                    Map<String, String> mapF = f();
                    HashMap map = (HashMap) mapF;
                    map.put("uuid", this.c);
                    map.put("timestamp", str2);
                    map.put("sign", string);
                    map.put("nonce", str);
                    map.put("version", this.e);
                    map.put("api_version", "v1");
                    return mapF;
                }

                public static String processDetailResult(String str) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("list");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(0);
                            String strOptString = jSONObject2.optString("vod_play_from");
                            String strOptString2 = jSONObject2.optString("vod_play_url");
                            if (!strOptString.isEmpty() && !strOptString2.isEmpty()) {
                                String[] strArrSplit = strOptString.split("\\$\\$\\$");
                                String[] strArrSplit2 = strOptString2.split("\\$\\$\\$");
                                int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
                                if (iMin == 0) {
                                    return str;
                                }
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList arrayList4 = new ArrayList();
                                for (int i = 0; i < iMin; i++) {
                                    if (strArrSplit[i].contains("4K")) {
                                        arrayList.add(strArrSplit[i]);
                                        arrayList2.add(strArrSplit2[i]);
                                    } else if (strArrSplit[i].contains("蓝光")) {
                                        arrayList3.add(strArrSplit[i]);
                                        arrayList4.add(strArrSplit2[i]);
                                    }
                                }
                                if (arrayList.size() + arrayList3.size() == iMin) {
                                    return str;
                                }
                                arrayList.addAll(arrayList3);
                                arrayList2.addAll(arrayList4);
                                for (int i2 = 0; i2 < iMin; i2++) {
                                    if (!strArrSplit[i2].contains("4K") && !strArrSplit[i2].contains("蓝光")) {
                                        arrayList.add(strArrSplit[i2]);
                                        arrayList2.add(strArrSplit2[i2]);
                                    }
                                }
                                String strJoin = TextUtils.join("$$$", arrayList);
                                String strJoin2 = TextUtils.join("$$$", arrayList2);
                                jSONObject2.put("vod_play_from", strJoin);
                                jSONObject2.put("vod_play_url", strJoin2);
                                str = jSONObject.toString();
                                return str;
                            }
                            return str;
                        }
                        return str;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return str;
                    }
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException, BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException {
                    String strE = e();
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    if (map != null && map.containsKey("class")) {
                        map.get("class");
                    }
                    if (map != null && map.containsKey("area")) {
                        map.get("area");
                    }
                    if (map != null && map.containsKey("lang")) {
                        map.get("lang");
                    }
                    if (map != null && map.containsKey("year")) {
                        map.get("year");
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("kw", "");
                    jSONObject.put("page", str2);
                    jSONObject.put("limit", 21);
                    jSONObject.put("pid", str);
                    jSONObject.put("orderBy", "time");
                    jSONObject.put("isCategory", 1);
                    jSONObject.put("token", this.b);
                    jSONObject.put("timestamp", strValueOf);
                    jSONObject.put("nonce", strE);
                    String strD = d(jSONObject.toString());
                    String strA = com.github.catvod.spider.merge.p036k.b.f(h.b(new StringBuilder(), this.a, "/vod/search"), strD, g(strE, strValueOf, strD)).a();
                    if (!TextUtils.isEmpty(strA)) {
                        JSONObject jSONObject2 = new JSONObject(c(strA, this.c));
                        if (jSONObject2.has("data")) {
                            List<com.github.catvod.spider.merge.p028c.e> listB = b(jSONObject2.getJSONArray("data"));
                            int iOptInt = jSONObject2.optInt("page_count", 1);
                            com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                            cVar.i(Integer.parseInt(str2), iOptInt, 0, 0);
                            cVar.w(listB);
                            return cVar.toString();
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                }

                public String detailContent(List<String> list) {
                    String str = "\\D+";
                    String str2 = "1";
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    try {
                        HashMap map = new HashMap();
                        if (this.g.containsKey("player")) {
                            JSONObject jSONObject = (JSONObject) this.g.get("player");
                            Iterator<String> itKeys = jSONObject.keys();
                            while (itKeys.hasNext()) {
                                JSONObject jSONObject2 = jSONObject.getJSONObject(itKeys.next());
                                map.put(jSONObject2.optString("code").trim(), jSONObject2.optString("name").trim());
                            }
                        }
                        String strE = e();
                        String strValueOf = String.valueOf(System.currentTimeMillis());
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("id", list.get(0));
                        jSONObject3.put("eps", "1");
                        jSONObject3.put("v", "2.0.0");
                        jSONObject3.put("pl", 1);
                        jSONObject3.put("token", this.b);
                        jSONObject3.put("timestamp", strValueOf);
                        jSONObject3.put("nonce", strE);
                        String strD = d(jSONObject3.toString());
                        JSONObject jSONObject4 = new JSONObject(c(com.github.catvod.spider.merge.p036k.b.f(this.a + "/vod/detail", strD, g(strE, strValueOf, strD)).a(), this.c));
                        if (jSONObject4.has("data")) {
                            JSONObject jSONObject5 = jSONObject4.getJSONObject("data");
                            eVar.j(jSONObject5.optString("id"));
                            eVar.k(jSONObject5.optString("name"));
                            eVar.l(jSONObject5.optString("pic"));
                            eVar.o(jSONObject5.optString("remarks"));
                            eVar.q(jSONObject5.optString("year"));
                            eVar.g(jSONObject5.optString("area"));
                            eVar.f(jSONObject5.optString("actor"));
                            eVar.i(jSONObject5.optString("director"));
                            eVar.h(jSONObject5.optString("content"));
                            eVar.e(jSONObject5.optString("class"));
                            jSONObject5.optString("name");
                            String[] strArrSplit = jSONObject5.optString("play_from").split("\\$\\$\\$");
                            String[] strArrSplit2 = jSONObject5.optString("play_url").split("\\$\\$\\$");
                            StringBuilder sb = new StringBuilder();
                            StringBuilder sb2 = new StringBuilder();
                            for (String str3 : strArrSplit) {
                                String str4 = (String) map.get(str3);
                                if (str4 != null) {
                                    sb.append(str4);
                                } else {
                                    sb.append(str3);
                                }
                                sb.append("$$$");
                            }
                            if (sb.length() > 0) {
                                sb.delete(sb.length() - 3, sb.length());
                            }
                            int i = 0;
                            while (i < strArrSplit2.length) {
                                String str5 = i < strArrSplit.length ? strArrSplit[i] : "";
                                String[] strArrSplit3 = strArrSplit2[i].split("#");
                                StringBuilder sb3 = new StringBuilder();
                                String[] strArr = strArrSplit2;
                                String str6 = str2;
                                int i2 = 0;
                                while (i2 < strArrSplit3.length) {
                                    String[] strArr2 = strArrSplit;
                                    String[] strArrSplit4 = strArrSplit3[i2].split("\\$");
                                    String[] strArr3 = strArrSplit3;
                                    String str7 = strArrSplit4[0];
                                    if (!str7.replaceAll(str, "").isEmpty()) {
                                        str7.replaceAll(str, "");
                                    }
                                    String str8 = str;
                                    String str9 = str7 + "$" + strArrSplit4[1] + "@" + str5;
                                    if (sb3.length() > 0) {
                                        sb3.append("#");
                                    }
                                    sb3.append(str9);
                                    i2++;
                                    strArrSplit3 = strArr3;
                                    strArrSplit = strArr2;
                                    str = str8;
                                }
                                String str10 = str;
                                String[] strArr4 = strArrSplit;
                                if (sb2.length() > 0 && sb3.length() > 0) {
                                    sb2.append("$$$");
                                }
                                sb2.append((CharSequence) sb3);
                                i++;
                                strArrSplit2 = strArr;
                                str2 = str6;
                                strArrSplit = strArr4;
                                str = str10;
                            }
                            eVar.m(sb.toString());
                            eVar.n(sb2.toString());
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    String strProcessDetailResult = processDetailResult(com.github.catvod.spider.merge.p028c.c.m(eVar));
                    com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(strProcessDetailResult);
                    return strProcessDetailResult;
                }

                public String homeContent(boolean z) {
                    String str = "class";
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ArrayList arrayList = new ArrayList();
                    try {
                        if (this.g.containsKey("categories")) {
                            JSONArray jSONArray = (JSONArray) this.g.get("categories");
                            int i = 0;
                            while (i < jSONArray.length()) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i);
                                String strOptString = jSONObject.optString("id");
                                arrayList.add(new com.github.catvod.spider.merge.p028c.a(strOptString, jSONObject.optString("name")));
                                ArrayList arrayList2 = new ArrayList();
                                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("type_extend");
                                if (jSONObjectOptJSONObject != null) {
                                    arrayList2.add(new com.github.catvod.spider.merge.p028c.b(str, "类型", a(jSONObjectOptJSONObject.optJSONArray(str))));
                                    arrayList2.add(new com.github.catvod.spider.merge.p028c.b("area", "地区", a(jSONObjectOptJSONObject.optJSONArray("areas"))));
                                    arrayList2.add(new com.github.catvod.spider.merge.p028c.b("lang", "语言", a(jSONObjectOptJSONObject.optJSONArray("lang"))));
                                    arrayList2.add(new com.github.catvod.spider.merge.p028c.b("year", "年份", a(jSONObjectOptJSONObject.optJSONArray("years"))));
                                }
                                linkedHashMap.put(strOptString, arrayList2);
                                i++;
                                str = str;
                            }
                        }
                        String strE = e();
                        String strValueOf = String.valueOf(System.currentTimeMillis());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("kw", "");
                        jSONObject2.put("page", "1");
                        jSONObject2.put("limit", 21);
                        jSONObject2.put("pid", "1");
                        jSONObject2.put("orderBy", "time");
                        jSONObject2.put("isCategory", 1);
                        jSONObject2.put("token", "");
                        jSONObject2.put("timestamp", strValueOf);
                        jSONObject2.put("nonce", strE);
                        String strD = d(jSONObject2.toString());
                        JSONObject jSONObject3 = new JSONObject(c(com.github.catvod.spider.merge.p036k.b.f(this.a + "/vod/search", strD, g(strE, strValueOf, strD)).a(), this.c));
                        if (jSONObject3.has("data")) {
                            return com.github.catvod.spider.merge.p028c.c.q(arrayList, b(jSONObject3.getJSONArray("data")), linkedHashMap);
                        }
                    } catch (Exception unused) {
                    }
                    return com.github.catvod.spider.merge.p028c.c.p(arrayList, new ArrayList());
                }

                public void init(Context context, String str) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        String strOptString = jSONObject.optString("host");
                        String strOptString2 = jSONObject.optString("name");
                        String strOptString3 = jSONObject.optString("buildSignature");
                        String strOptString4 = jSONObject.optString("buildNumber");
                        String strOptString5 = jSONObject.optString("versionName");
                        String strOptString6 = jSONObject.optString("package");
                        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3) || TextUtils.isEmpty(strOptString4) || TextUtils.isEmpty(strOptString5) || TextUtils.isEmpty(strOptString6)) {
                            return;
                        }
                        this.a = strOptString;
                        this.c = jSONObject.optString("uuid", UUID.randomUUID().toString());
                        this.d = jSONObject.optString("ua", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        this.e = jSONObject.optString("version", strOptString5);
                        String strOptString7 = jSONObject.optString("LoginPath", "/app/userInfo");
                        String strE = e();
                        String strValueOf = String.valueOf(System.currentTimeMillis());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("v", strOptString5);
                        jSONObject2.put("n", strOptString2);
                        jSONObject2.put("s", strOptString3);
                        jSONObject2.put("pl", "1");
                        jSONObject2.put("apiVersion", "v2");
                        jSONObject2.put("token", "");
                        jSONObject2.put("timestamp", strValueOf);
                        jSONObject2.put("nonce", strE);
                        String strD = d(jSONObject2.toString());
                        String strA = com.github.catvod.spider.merge.p036k.b.f(this.a + "/app/systemInit", strD, g(strE, strValueOf, strD)).a();
                        if (!TextUtils.isEmpty(strA)) {
                            String strC = c(strA, this.c);
                            if (!TextUtils.isEmpty(strC)) {
                                JSONObject jSONObject3 = new JSONObject(strC);
                                if (jSONObject3.has("player")) {
                                    this.g.put("player", jSONObject3.getJSONObject("player"));
                                }
                                if (jSONObject3.has("parser_api")) {
                                    this.g.put("parses", jSONObject3.getJSONArray("parser_api"));
                                }
                                if (jSONObject3.has("categorys")) {
                                    JSONObject jSONObject4 = jSONObject3.getJSONObject("categorys");
                                    if (jSONObject4.has("data")) {
                                        this.g.put("categories", jSONObject4.getJSONArray("data"));
                                    }
                                }
                            }
                        }
                        if (TextUtils.isEmpty(this.b)) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            String string = UUID.randomUUID().toString();
                            String strE2 = e();
                            String strValueOf2 = String.valueOf(System.currentTimeMillis());
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("os", "android");
                            jSONObject5.put("name", "xiaomi");
                            jSONObject5.put("version", "15");
                            jSONObject5.put("sdkInt", 32);
                            jSONObject5.put("device", "xiaomi");
                            jSONObject5.put("brand", "xiaomi");
                            jSONObject5.put("manufacturer", "xiaomi");
                            jSONObject5.put("product", "b0q");
                            jSONObject5.put("hardware", "xiaomi");
                            jSONObject5.put("isPhysicalDevice", true);
                            jSONObject5.put("androidId", "V417IR");
                            jSONObject5.put("bootloader", "unknown");
                            jSONObject5.put("display", "V417IR release-keys");
                            jSONObject5.put("host", "a11-gz01-test");
                            jSONObject5.put("tags", "release-keys");
                            jSONObject5.put("type", "user");
                            jSONObject5.put("finger", "xiaomi/b0q/b0q:15/V619IR/613:user/release-keys");
                            JSONObject jSONObject6 = new JSONObject();
                            jSONObject6.put("version", strOptString5);
                            jSONObject6.put("name", strOptString2);
                            jSONObject6.put("package", strOptString6);
                            jSONObject6.put("buildNumber", strOptString4);
                            jSONObject6.put("buildSignature", strOptString3);
                            jSONObject6.put("install", jCurrentTimeMillis);
                            jSONObject6.put("update", jCurrentTimeMillis);
                            jSONObject5.put("app", jSONObject6);
                            jSONObject5.put("did", string);
                            jSONObject5.put("apiVersion", "v2");
                            jSONObject5.put("channel", "");
                            jSONObject5.put("token", "");
                            jSONObject5.put("timestamp", strValueOf2);
                            jSONObject5.put("nonce", strE2);
                            String strD2 = d(jSONObject5.toString());
                            String strA2 = com.github.catvod.spider.merge.p036k.b.f(this.a + strOptString7, strD2, g(strE2, strValueOf2, strD2)).a();
                            if (TextUtils.isEmpty(strA2)) {
                                return;
                            }
                            String strC2 = c(strA2, this.c);
                            if (TextUtils.isEmpty(strC2)) {
                                return;
                            }
                            JSONObject jSONObject7 = new JSONObject(strC2);
                            if (jSONObject7.has("userInfo")) {
                                JSONObject jSONObject8 = jSONObject7.getJSONObject("userInfo");
                                if (jSONObject8.has("user_token")) {
                                    this.b = jSONObject8.optString("user_token");
                                }
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                /* JADX WARN: Code duplicated, block: B:27:0x007e  */
                /* JADX WARN: Code duplicated, block: B:29:0x00dd  */
                /* JADX WARN: Code duplicated, block: B:45:0x00fe A[SYNTHETIC] */
                /* JADX WARN: Instruction removed from duplicated block: B:27:0x007e, please report this as an issue */
                public String playerContent$EasyParse(String str, String str2, List<String> list) throws JSONException, BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException {
                    String strA;
                    String strOptString;
                    boolean z;
                    com.github.catvod.spider.merge.p026a.a.V(str2);
                    try {
                        String[] strArrSplit = str2.split("@");
                        String str3 = strArrSplit[0];
                        JSONObject jSONObject = ((JSONObject) this.g.get("player")).getJSONObject(strArrSplit[1]);
                        if (jSONObject.optInt("type") != 0) {
                            if (this.g.containsKey("parses")) {
                                JSONArray jSONArray = (JSONArray) this.g.get("parses");
                                String strOptString2 = jSONObject.optString("parseUrl", "");
                                String[] strArrSplit2 = TextUtils.isEmpty(strOptString2) ? new String[0] : strOptString2.split(",");
                                for (int i = 0; i < jSONArray.length(); i++) {
                                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                                    String strValueOf = String.valueOf(jSONObject2.optInt("id"));
                                    if (strArrSplit2.length > 0) {
                                        int length = strArrSplit2.length;
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 >= length) {
                                                z = false;
                                                break;
                                            }
                                            if (strValueOf.equals(strArrSplit2[i2])) {
                                                z = true;
                                                break;
                                            }
                                            i2++;
                                        }
                                        if (z) {
                                            int i3 = jSONObject2.getInt("id");
                                            JSONObject jSONObject3 = new JSONObject();
                                            jSONObject3.put("id", i3);
                                            jSONObject3.put("url", str3);
                                            jSONObject3.put("token", this.b);
                                            String strE = e();
                                            String strValueOf2 = String.valueOf(System.currentTimeMillis());
                                            jSONObject3.put("timestamp", strValueOf2);
                                            jSONObject3.put("nonce", strE);
                                            String strD = d(jSONObject3.toString());
                                            strA = com.github.catvod.spider.merge.p036k.b.f(this.a + "/app/vodParser", strD, g(strE, strValueOf2, strD)).a();
                                            if (TextUtils.isEmpty(strA)) {
                                                continue;
                                            } else {
                                                strOptString = new JSONObject(c(strA, this.c)).optString("data");
                                                if (!TextUtils.isEmpty(strOptString) && strOptString.startsWith("http")) {
                                                    str3 = strOptString;
                                                }
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        int i4 = jSONObject2.getInt("id");
                                        JSONObject jSONObject4 = new JSONObject();
                                        jSONObject4.put("id", i4);
                                        jSONObject4.put("url", str3);
                                        jSONObject4.put("token", this.b);
                                        String strE2 = e();
                                        String strValueOf3 = String.valueOf(System.currentTimeMillis());
                                        jSONObject4.put("timestamp", strValueOf3);
                                        jSONObject4.put("nonce", strE2);
                                        String strD2 = d(jSONObject4.toString());
                                        strA = com.github.catvod.spider.merge.p036k.b.f(this.a + "/app/vodParser", strD2, g(strE2, strValueOf3, strD2)).a();
                                        if (TextUtils.isEmpty(strA)) {
                                            strOptString = new JSONObject(c(strA, this.c)).optString("data");
                                            if (!TextUtils.isEmpty(strOptString)) {
                                                continue;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                                str3 = "";
                            } else {
                                str3 = "";
                            }
                        }
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.u(str3);
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(cVar.toString());
                    } catch (Exception e) {
                        e.printStackTrace();
                        return com.github.catvod.spider.merge.p028c.c.f("播放链接解析失败,请更换其他源播放");
                    }
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0085  */
                public String searchContent(String str, boolean z) throws JSONException, BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException {
                    List<com.github.catvod.spider.merge.p028c.e> arrayList;
                    String strE = e();
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("kw", str);
                    jSONObject.put("page", 1);
                    jSONObject.put("limit", 21);
                    jSONObject.put("orderBy", "vod_hits_month");
                    jSONObject.put("sort", "desc");
                    jSONObject.put("token", this.b);
                    jSONObject.put("timestamp", strValueOf);
                    jSONObject.put("nonce", strE);
                    String strD = d(jSONObject.toString());
                    String strA = com.github.catvod.spider.merge.p036k.b.f(h.b(new StringBuilder(), this.a, "/vod/search"), strD, g(strE, strValueOf, strD)).a();
                    if (TextUtils.isEmpty(strA)) {
                        arrayList = new ArrayList<>();
                    } else {
                        JSONObject jSONObject2 = new JSONObject(c(strA, this.c));
                        if (jSONObject2.has("data")) {
                            arrayList = b(jSONObject2.getJSONArray("data"));
                        } else {
                            arrayList = new ArrayList<>();
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }
            }
