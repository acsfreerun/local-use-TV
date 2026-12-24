            package com.github.catvod.spider;

            import android.content.Context;
            import android.os.Build;
            import android.provider.Settings;
            import android.text.TextUtils;
            import android.util.Base64;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.h;
            import com.google.gson.annotations.SerializedName;
            import java.io.ByteArrayOutputStream;
            import java.nio.charset.StandardCharsets;
            import java.security.InvalidAlgorithmParameterException;
            import java.security.InvalidKeyException;
            import java.security.KeyFactory;
            import java.security.MessageDigest;
            import java.security.NoSuchAlgorithmException;
            import java.security.PrivateKey;
            import java.security.PublicKey;
            import java.security.spec.InvalidKeySpecException;
            import java.security.spec.PKCS8EncodedKeySpec;
            import java.security.spec.X509EncodedKeySpec;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.Collections;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import java.util.Random;
            import java.util.UUID;
            import java.util.concurrent.TimeUnit;
            import javax.crypto.Cipher;
            import javax.crypto.Mac;
            import javax.crypto.NoSuchPaddingException;
            import javax.crypto.spec.IvParameterSpec;
            import javax.crypto.spec.SecretKeySpec;
            import okhttp3.Request;
            import okhttp3.Response;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Gz360 extends Spider {
                private static AuthData e;
                private static final char[] g = "0123456789ABCDEF".toCharArray();
                private Context a;
                private String b;
                private String c;
                private String d;

                /* JADX INFO: renamed from: e, reason: collision with other field name */
                private String f3e;
                private String f;

                /* JADX INFO: renamed from: g, reason: collision with other field name */
                private String f4g;

                private static class AuthData {

                    @SerializedName("token")
                    public String a = "";

                    @SerializedName("app_user_id")
                    public String b = "";

                    AuthData() {
                    }
                }

                public Gz360() {
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("@User-Agent=Dalvik/2.1.0 (Linux; U; Android ");
                    sbA.append(Build.VERSION.RELEASE);
                    sbA.append("; ");
                    sbA.append(Build.MODEL);
                    sbA.append(" Build/");
                    this.c = h.b(sbA, Build.ID, ")");
                    StringBuilder sbA2 = com.github.catvod.spider.merge.p026a.a.a("Dalvik/2.1.0 (Linux; U; Android ");
                    sbA2.append(Build.VERSION.RELEASE);
                    sbA2.append("; ");
                    sbA2.append(Build.MODEL);
                    sbA2.append(" Build/");
                    this.f4g = h.b(sbA2, Build.ID, ")");
                    this.f3e = "";
                    this.f = "";
                }

                private List<com.github.catvod.spider.merge.p028c.e> a(JSONObject jSONObject) throws JSONException {
                    ArrayList arrayList = new ArrayList();
                    if (!jSONObject.has("list")) {
                        return arrayList;
                    }
                    JSONArray jSONArray = jSONObject.getJSONArray("list");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        String strOptString = jSONObject2.optString("tags");
                        if (!(!TextUtils.isEmpty(strOptString) && (strOptString.contains("伦理") || strOptString.contains("成人") || strOptString.contains("三级")))) {
                            com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                            eVar.j(jSONObject2.optString("vod_id"));
                            eVar.k(jSONObject2.optString("vod_name"));
                            StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a(jSONObject2.optString("vod_pic"));
                            sbA.append(this.c);
                            eVar.l(sbA.toString());
                            String strOptString2 = jSONObject2.optString("new_continue");
                            if (strOptString2.isEmpty()) {
                                StringBuilder sbA2 = com.github.catvod.spider.merge.p026a.a.a("评分:");
                                sbA2.append(jSONObject2.optString("vod_scroe"));
                                strOptString2 = sbA2.toString();
                            }
                            eVar.o(strOptString2);
                            arrayList.add(eVar);
                        }
                    }
                    return arrayList;
                }

                private static String b(byte[] bArr) {
                    char[] cArr = new char[bArr.length * 2];
                    for (int i = 0; i < bArr.length; i++) {
                        int i2 = bArr[i] & 255;
                        int i3 = i * 2;
                        char[] cArr2 = g;
                        cArr[i3] = cArr2[i2 >>> 4];
                        cArr[i3 + 1] = cArr2[i2 & 15];
                    }
                    return new String(cArr);
                }

                public static String checkSite(String str) throws JSONException {
                    String string = null;
                    if (str != null && !str.isEmpty()) {
                        JSONArray jSONArray = new JSONObject(str).getJSONArray("site");
                        int length = jSONArray.length();
                        if (length == 0) {
                            return null;
                        }
                        string = jSONArray.getString(0);
                        for (int i = 0; i < length; i++) {
                            String string2 = jSONArray.getString(i);
                            if (string2 != null) {
                                String strTrim = string2.trim();
                                if (strTrim.isEmpty()) {
                                    continue;
                                } else {
                                    try {
                                        Response responseExecute = com.github.catvod.spider.merge.p036k.b.a().newBuilder().connectTimeout(5L, TimeUnit.SECONDS).readTimeout(5L, TimeUnit.SECONDS).writeTimeout(3L, TimeUnit.SECONDS).build().newCall(new Request.Builder().url(strTrim).head().build()).execute();
                                        int iCode = responseExecute.code();
                                        if (iCode >= 200 && iCode < 500) {
                                            responseExecute.close();
                                            return strTrim;
                                        }
                                        responseExecute.close();
                                    } catch (Exception e2) {
                                    }
                                }
                            }
                        }
                    }
                    if (string != null) {
                        return string;
                    }
                    return null;
                }

                private JSONObject f(JSONObject jSONObject) throws JSONException, InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                    String string = jSONObject2.getString("response_key");
                    String string2 = jSONObject2.getString("keys");
                    PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode("-----BEGIN RSA PRIVATE KEY-----\nMIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGAe6hKrWLi1zQmjTT1ozbE4QdFeJGNxubxld6GrFGximxfMsMB6BpJhpcTouAqywAFppiKetUBBbXwYsYU1wNr648XVmPmCMCy4rY8vdliFnbMUj086DU6Z+/oXBdWU3/b1G0DN3E9wULRSwcKZT3wj/cCI1vsCm3gj2R5SqkA9Y0CAwEAAQKBgAJH+4CxV0/zBVcLiBCHvSANm0l7HetybTh/j2p0Y1sTXro4ALwAaCTUeqdBjWiLSo9lNwDHFyq8zX90+gNxa7c5EqcWV9FmlVXr8VhfBzcZo1nXeNdXFT7tQ2yah/odtdcx+vRMSGJd1t/5k5bDd9wAvYdIDblMAg+wiKKZ5KcdAkEA1cCakEN4NexkF5tHPRrR6XOY/XHfkqXxEhMqmNbB9U34saTJnLWIHC8IXys6Qmzz30TtzCjuOqKRRy+FMM4TdwJBAJQZFPjsGC+RqcG5UvVMiMPhnwe/bXEehShK86yJK/g/UiKrO87h3aEu5gcJqBygTq3BBBoH2md3pr/W+hUMWBsCQQChfhTIrdDinKi6lRxrdBnn0Ohjg2cwuqK5zzU9p/N+S9x7Ck8wUI53DKm8jUJE8WAG7WLj/oCOWEh+ic6NIwTdAkEAj0X8nhx6AXsgCYRql1klbqtVmL8+95KZK7PnLWG/IfjQUy3pPGoSaZ7fdquG8bq8oyf5+dzjE/oTXcByS+6XRQJAP/5ciy1bL3NhUhsaOVy55MHXnPjdcTX0FaLi+ybXZIfIQ2P4rb19mVq1feMbCXhz+L1rG8oat5lYKfpe8k83ZA==\n-----END RSA PRIVATE KEY-----".replace("-----BEGIN RSA PRIVATE KEY-----", "").replace("-----END RSA PRIVATE KEY-----", "").replace("\n", "").replace("\r", ""), 0)));
                    Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                    cipher.init(2, privateKeyGeneratePrivate);
                    JSONObject jSONObject3 = new JSONObject(new String(cipher.doFinal(Base64.decode(string2, 0)), StandardCharsets.UTF_8));
                    String string3 = jSONObject3.getString("key");
                    String string4 = jSONObject3.getString("iv");
                    int length = string.length();
                    byte[] bArr = new byte[length / 2];
                    for (int i = 0; i < length; i += 2) {
                        bArr[i / 2] = (byte) (Character.digit(string.charAt(i + 1), 16) + (Character.digit(string.charAt(i), 16) << 4));
                    }
                    byte[] bytes = string3.getBytes(StandardCharsets.UTF_8);
                    byte[] bytes2 = string4.getBytes(StandardCharsets.UTF_8);
                    Cipher cipher2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    cipher2.init(2, new SecretKeySpec(bytes, "AES"), new IvParameterSpec(bytes2));
                    return new JSONObject(new String(cipher2.doFinal(bArr), StandardCharsets.UTF_8));
                }

                private JSONObject g(String str, Map<String, String> map) {
                    return f(i(str, map));
                }

                private String h(HashMap<String, String> map, String str, String str2) {
                    return (map == null || !map.containsKey(str) || TextUtils.isEmpty(map.get(str))) ? str2 : map.get(str);
                }

                private JSONObject i(String str, Map<String, String> map) throws JSONException, NoSuchPaddingException, InvalidKeySpecException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    String strK = k();
                    String strK2 = k();
                    byte[] bytes = new JSONObject(map).toString().getBytes(StandardCharsets.UTF_8);
                    byte[] bytes2 = strK.getBytes(StandardCharsets.UTF_8);
                    byte[] bytes3 = strK2.getBytes(StandardCharsets.UTF_8);
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    cipher.init(1, new SecretKeySpec(bytes2, "AES"), new IvParameterSpec(bytes3));
                    String upperCase = b(cipher.doFinal(bytes)).toUpperCase();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", strK);
                    jSONObject.put("iv", strK2);
                    String string = jSONObject.toString();
                    PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("-----BEGIN PUBLIC KEY-----\nMIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDUM5+/y8sPsWkd1/RQS64X259E\nUwxFXFE5HlA65MqrxnPs0JqoSRojSDy5QhwvROlaD6TwRQHKMY2OAZ6SnQeUJsCh\nTEFIR9qUkwrs3/MVUMxjsv6JS6Oe/juclyJGTgVmDhB55EafXsD0SQYVj/QXXsxR\n6ewR5E2kL52yAAD4yQIDAQAB\n-----END PUBLIC KEY-----".replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", "").replace("\n", "").replace("\r", ""), 0)));
                    Cipher cipher2 = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                    cipher2.init(1, publicKeyGeneratePublic);
                    String strEncodeToString = Base64.encodeToString(cipher2.doFinal(string.getBytes(StandardCharsets.UTF_8)), 2);
                    String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("token_id", "");
                    linkedHashMap.put("token", e.a);
                    linkedHashMap.put("phone_type", "1");
                    linkedHashMap.put("request_key", upperCase);
                    linkedHashMap.put("app_id", "1");
                    linkedHashMap.put("time", strValueOf);
                    linkedHashMap.put("keys", strEncodeToString);
                    StringBuilder sb = new StringBuilder();
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        if (sb.length() > 0) {
                            sb.append(",");
                        }
                        sb.append((String) entry.getKey());
                        sb.append("=");
                        sb.append((String) entry.getValue());
                    }
                    linkedHashMap.put("signature", b(MessageDigest.getInstance("MD5").digest((((Object) sb) + "*&zvdvdvddbfikkkumtmdwqppp?|4Y!s!2br").getBytes(StandardCharsets.UTF_8))).toUpperCase());
                    linkedHashMap.put("phone_model", (Build.MANUFACTURER + "-" + Build.MODEL).toLowerCase());
                    linkedHashMap.put("ad_version", "1");
                    String strB = h.b(new StringBuilder(), this.b, str);
                    HashMap mapC = h.c("lang", "zh_cn", "User-Agent", this.d);
                    mapC.put("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
                    mapC.put("cache-control", "no-cache");
                    mapC.put("code", "GZ0001");
                    mapC.put("version", "2611020");
                    mapC.put("packagename", "com.h96b899f2e.cd1ebe776a.k155fcb0ef20261220");
                    mapC.put("ver", "3.0.6.5");
                    mapC.put("api-ver", "3.0.6.5");
                    mapC.put("referer", this.b);
                    return new JSONObject(com.github.catvod.spider.merge.p036k.b.g(strB, linkedHashMap, mapC).a());
                }

                private byte[] j(int i) {
                    return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
                }

                private String k() {
                    Random random = new Random();
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < 16; i++) {
                        sb.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt(62)));
                    }
                    return sb.toString();
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    HashMap map2 = new HashMap();
                    map2.put("area", h(map, "area", "0"));
                    map2.put("year", h(map, "year", "0"));
                    map2.put("pageSize", "30");
                    map2.put("sort", h(map, "sort", "d_id"));
                    map2.put("sub", h(map, "sub", "0"));
                    map2.put("page", str2);
                    map2.put("tid", str);
                    return com.github.catvod.spider.merge.p028c.c.n(a(g("/App/IndexList/indexList", map2)));
                }

                public String detailContent(List<String> list) throws JSONException {
                    String str;
                    String strOptString;
                    int i = 0;
                    String str2 = list.get(0);
                    HashMap map = new HashMap();
                    map.put("token_id", e.b);
                    map.put("vod_id", str2);
                    map.put("mobile_time", String.valueOf(System.currentTimeMillis() / 1000));
                    map.put("token", e.a);
                    HashMap map2 = new HashMap();
                    map2.put("vurl_cloud_id", "2");
                    map2.put("vod_d_id", str2);
                    JSONObject jSONObjectG = g("/App/IndexPlay/playInfo", map);
                    JSONObject jSONObjectG2 = g("/App/Resource/Vurl/show", map2);
                    JSONObject jSONObject = jSONObjectG.getJSONObject("vodInfo");
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    eVar.j(str2);
                    eVar.k(jSONObject.optString("vod_name"));
                    eVar.l(jSONObject.optString("vod_pic") + this.c);
                    eVar.o(jSONObject.optString("new_continue"));
                    eVar.q(jSONObject.optString("vod_addtime"));
                    eVar.g(jSONObject.optString("vod_area"));
                    eVar.f(jSONObject.optString("vod_actor"));
                    eVar.i(jSONObject.optString("vod_director"));
                    eVar.h(jSONObject.optString("vod_use_content"));
                    JSONArray jSONArray = jSONObjectG2.getJSONArray("list");
                    List listAsList = Arrays.asList("3840", "2160", "1080", "720", "480", "360", "240");
                    ArrayList arrayList = new ArrayList();
                    while (i < jSONArray.length()) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("play");
                        Iterator it = listAsList.iterator();
                        while (true) {
                            str = "";
                            if (!it.hasNext()) {
                                strOptString = "";
                                break;
                            }
                            str = (String) it.next();
                            if (jSONObject3.has(str)) {
                                strOptString = jSONObject3.getJSONObject(str).optString("param");
                                if (!strOptString.isEmpty()) {
                                    break;
                                }
                            }
                        }
                        i++;
                        String strOptString2 = jSONObject2.optString("title", String.valueOf(i));
                        if (!str.isEmpty()) {
                            this.f3e = str;
                        }
                        arrayList.add(strOptString2 + "$" + Base64.encodeToString(strOptString.getBytes(StandardCharsets.UTF_8), 2));
                    }
                    eVar.m("瓜子视频");
                    eVar.n(TextUtils.join("#", arrayList));
                    String strM = com.github.catvod.spider.merge.p028c.c.m(eVar);
                    com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(strM);
                    return strM;
                }

                public String homeContent(boolean z) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(new JSONObject().put("type_id", "1").put("type_name", "电影"));
                    jSONArray.put(new JSONObject().put("type_id", "2").put("type_name", "剧集"));
                    jSONArray.put(new JSONObject().put("type_id", "3").put("type_name", "综艺"));
                    jSONArray.put(new JSONObject().put("type_id", "4").put("type_name", "动漫"));
                    jSONArray.put(new JSONObject().put("type_id", "64").put("type_name", "短剧"));
                    jSONObject.put("class", jSONArray);
                    if (z) {
                        jSONObject.put("filters", new JSONObject("{\"1\":[{\"key\":\"sub\",\"name\":\"类型\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"动作片\",\"v\":\"动作\"},{\"n\":\"喜剧片\",\"v\":\"喜剧\"},{\"n\":\"爱情片\",\"v\":\"爱情\"},{\"n\":\"科幻片\",\"v\":\"科幻\"},{\"n\":\"恐怖片\",\"v\":\"恐怖\"},{\"n\":\"剧情片\",\"v\":\"剧情\"},{\"n\":\"战争片\",\"v\":\"战争\"},{\"n\":\"纪录片\",\"v\":\"纪录\"}]},{\"key\":\"area\",\"name\":\"地区\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"大陆\",\"v\":\"大陆\"},{\"n\":\"香港\",\"v\":\"香港\"},{\"n\":\"台湾\",\"v\":\"台湾\"},{\"n\":\"美国\",\"v\":\"美国\"},{\"n\":\"日本\",\"v\":\"日本\"},{\"n\":\"韩国\",\"v\":\"韩国\"},{\"n\":\"欧洲\",\"v\":\"欧洲\"}]},{\"key\":\"year\",\"name\":\"年份\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"2027\",\"v\":\"2027\"},{\"n\":\"2026\",\"v\":\"2026\"},{\"n\":\"2025\",\"v\":\"2025\"},{\"n\":\"2024\",\"v\":\"2024\"},{\"n\":\"2023\",\"v\":\"2023\"},{\"n\":\"2022\",\"v\":\"2022\"},{\"n\":\"2021\",\"v\":\"2021\"},{\"n\":\"2020\",\"v\":\"2020\"},{\"n\":\"2019\",\"v\":\"2019\"},{\"n\":\"2018\",\"v\":\"2018\"}]},{\"key\":\"sort\",\"name\":\"排序\",\"value\":[{\"n\":\"最新\",\"v\":\"d_id\"},{\"n\":\"最热\",\"v\":\"hits\"},{\"n\":\"评分\",\"v\":\"score\"}]}],\"2\":[{\"key\":\"sub\",\"name\":\"类型\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"国产剧\",\"v\":\"国产剧\"},{\"n\":\"港台剧\",\"v\":\"港台剧\"},{\"n\":\"日韩剧\",\"v\":\"日韩剧\"},{\"n\":\"欧美剧\",\"v\":\"欧美剧\"},{\"n\":\"海外剧\",\"v\":\"海外剧\"}]},{\"key\":\"area\",\"name\":\"地区\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"内地\",\"v\":\"内地\"},{\"n\":\"韩国\",\"v\":\"韩国\"},{\"n\":\"香港\",\"v\":\"香港\"},{\"n\":\"台湾\",\"v\":\"台湾\"},{\"n\":\"日本\",\"v\":\"日本\"},{\"n\":\"美国\",\"v\":\"美国\"},{\"n\":\"泰国\",\"v\":\"泰国\"},{\"n\":\"英国\",\"v\":\"英国\"}]},{\"key\":\"year\",\"name\":\"年份\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"2027\",\"v\":\"2027\"},{\"n\":\"2026\",\"v\":\"2026\"},{\"n\":\"2025\",\"v\":\"2025\"},{\"n\":\"2024\",\"v\":\"2024\"},{\"n\":\"2023\",\"v\":\"2023\"},{\"n\":\"2022\",\"v\":\"2022\"},{\"n\":\"2021\",\"v\":\"2021\"},{\"n\":\"2020\",\"v\":\"2020\"},{\"n\":\"2019\",\"v\":\"2019\"},{\"n\":\"2018\",\"v\":\"2018\"}]},{\"key\":\"sort\",\"name\":\"排序\",\"value\":[{\"n\":\"最新\",\"v\":\"d_id\"},{\"n\":\"最热\",\"v\":\"hits\"},{\"n\":\"评分\",\"v\":\"score\"}]}],\"3\":[{\"key\":\"area\",\"name\":\"地区\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"内地\",\"v\":\"内地\"},{\"n\":\"港台\",\"v\":\"港台\"},{\"n\":\"日韩\",\"v\":\"日韩\"},{\"n\":\"欧美\",\"v\":\"欧美\"}]},{\"key\":\"year\",\"name\":\"年份\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"2027\",\"v\":\"2027\"},{\"n\":\"2026\",\"v\":\"2026\"},{\"n\":\"2025\",\"v\":\"2025\"},{\"n\":\"2024\",\"v\":\"2024\"},{\"n\":\"2023\",\"v\":\"2023\"},{\"n\":\"2022\",\"v\":\"2022\"},{\"n\":\"2021\",\"v\":\"2021\"},{\"n\":\"2020\",\"v\":\"2020\"},{\"n\":\"2019\",\"v\":\"2019\"},{\"n\":\"2018\",\"v\":\"2018\"}]},{\"key\":\"sort\",\"name\":\"排序\",\"value\":[{\"n\":\"最新\",\"v\":\"d_id\"},{\"n\":\"最热\",\"v\":\"hits\"},{\"n\":\"评分\",\"v\":\"score\"}]}],\"4\":[{\"key\":\"area\",\"name\":\"地区\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"国产\",\"v\":\"国产\"},{\"n\":\"日本\",\"v\":\"日本\"},{\"n\":\"欧美\",\"v\":\"欧美\"}]},{\"key\":\"year\",\"name\":\"年份\",\"value\":[{\"n\":\"全部\",\"v\":\"0\"},{\"n\":\"2027\",\"v\":\"2027\"},{\"n\":\"2026\",\"v\":\"2026\"},{\"n\":\"2025\",\"v\":\"2025\"},{\"n\":\"2024\",\"v\":\"2024\"},{\"n\":\"2023\",\"v\":\"2023\"},{\"n\":\"2022\",\"v\":\"2022\"},{\"n\":\"2021\",\"v\":\"2021\"},{\"n\":\"2020\",\"v\":\"2020\"},{\"n\":\"2019\",\"v\":\"2019\"},{\"n\":\"2018\",\"v\":\"2018\"},{\"n\":\"2017\",\"v\":\"2017\"},{\"n\":\"2016\",\"v\":\"2016\"}]},{\"key\":\"sort\",\"name\":\"排序\",\"value\":[{\"n\":\"最新\",\"v\":\"d_id\"},{\"n\":\"最热\",\"v\":\"hits\"},{\"n\":\"评分\",\"v\":\"score\"}]}],\"64\":[{\"key\":\"sort\",\"name\":\"排序\",\"value\":[{\"n\":\"最新\",\"v\":\"d_id\"},{\"n\":\"最热\",\"v\":\"hits\"},{\"n\":\"评分\",\"v\":\"score\"}]}]}"));
                    }
                    return jSONObject.toString();
                }

                public String homeVideoContent() throws JSONException {
                    JSONObject jSONObjectG = g("/App/IndexList/choiceList", Collections.singletonMap("pid", "1"));
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = jSONObjectG.getJSONArray("list");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.j(jSONObject.optString("vod_id"));
                        eVar.k(jSONObject.optString("c_name"));
                        StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a(jSONObject.optString("c_pic"));
                        sbA.append(this.c);
                        eVar.l(sbA.toString());
                        String strOptString = jSONObject.optString("new_continue");
                        if (strOptString.isEmpty()) {
                            StringBuilder sbA2 = com.github.catvod.spider.merge.p026a.a.a("评分:");
                            sbA2.append(jSONObject.optString("vod_douban_score"));
                            strOptString = sbA2.toString();
                        }
                        eVar.o(strOptString);
                        arrayList.add(eVar);
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                public void init(Context context, String str) throws JSONException, NoSuchPaddingException, InvalidKeySpecException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    String strCheckSite;
                    super.init(context, str);
                    this.a = context;
                    if (TextUtils.isEmpty(str) || (strCheckSite = checkSite(str)) == null) {
                        return;
                    }
                    this.b = strCheckSite;
                    this.d = com.github.catvod.spider.merge.A.a.ad(18);
                    AuthData authData = e;
                    if (authData != null && !TextUtils.isEmpty(authData.a)) {
                        JSONObject jSONObjectI = i("/App/Authentication/Authenticator/refresh", new HashMap());
                        if (jSONObjectI.optInt("code") == 200) {
                            JSONObject jSONObjectF = f(jSONObjectI);
                            if (jSONObjectF.has("token")) {
                                e.a = jSONObjectF.optString("token");
                                e.b = jSONObjectF.optString("app_user_id");
                                return;
                            }
                            return;
                        }
                    }
                    if (e == null) {
                        e = new AuthData();
                    }
                    String upperCase = b(MessageDigest.getInstance("SHA-1").digest(UUID.randomUUID().toString().getBytes(StandardCharsets.UTF_8))).toUpperCase();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    int iNextInt = new Random().nextInt();
                    byteArrayOutputStream.write(j(iCurrentTimeMillis), 0, 4);
                    byteArrayOutputStream.write(j(iNextInt), 0, 4);
                    byteArrayOutputStream.write(3);
                    byteArrayOutputStream.write(0);
                    Context context2 = this.a;
                    String str2 = "1a2b3c4d5e6f7g8h";
                    if (context2 != null) {
                        String string = Settings.Secure.getString(context2.getContentResolver(), "android_id");
                        if (!TextUtils.isEmpty(string)) {
                            str2 = string;
                        }
                    }
                    byteArrayOutputStream.write(j(str2.hashCode()), 0, 4);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byte[] bytes = "d6fc3a4a06adbde89223bvefedc24fecde188aaa9161".getBytes();
                    Mac mac = Mac.getInstance("HmacSHA1");
                    mac.init(new SecretKeySpec(bytes, "HmacSHA1"));
                    byteArrayOutputStream.write(j(Base64.encodeToString(mac.doFinal(byteArray), 2).hashCode()), 0, 4);
                    String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("new_key", upperCase);
                    linkedHashMap.put("old_key", strEncodeToString);
                    JSONObject jSONObjectI2 = i("/App/Authentication/Device/signIn", linkedHashMap);
                    if (jSONObjectI2.optInt("code") == 403) {
                        linkedHashMap.put("recommend_id", "");
                        jSONObjectI2 = i("/App/Authentication/Device/signUp", linkedHashMap);
                    }
                    if (jSONObjectI2.optInt("code") == 200) {
                        JSONObject jSONObjectF2 = f(jSONObjectI2);
                        if (jSONObjectF2.has("token")) {
                            e.a = jSONObjectF2.optString("token");
                            e.b = jSONObjectF2.optString("app_user_id");
                        }
                    }
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) throws JSONException {
                    com.github.catvod.spider.merge.p026a.a.V(str2);
                    String[] strArrSplit = new String(Base64.decode(str2, 0), StandardCharsets.UTF_8).split("&");
                    HashMap map = new HashMap();
                    for (String str3 : strArrSplit) {
                        String[] strArrSplit2 = str3.split("=");
                        if (strArrSplit2.length == 2) {
                            map.put(strArrSplit2[0].equals("vod_d_id") ? "vod_id" : strArrSplit2[0], strArrSplit2[1]);
                        }
                    }
                    JSONObject jSONObjectG = g("/App/Resource/VurlDetail/showOne", map);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("parse", 0);
                    jSONObject.put("playUrl", "");
                    String str4 = this.f3e;
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(str4);
                    jSONArray.put(jSONObjectG.optString("url"));
                    jSONObject.put("url", jSONArray);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("User-Agent", "Lavf/57.83.100");
                    jSONObject2.put("Referer", "http://WJiZxLXA2.com/");
                    jSONObject.put("header", jSONObject2.toString());
                    return com.github.catvod.spider.merge.p026a.a.addDanmaku(jSONObject.toString());
                }

                public String searchContent(String str, boolean z) {
                    return com.github.catvod.spider.merge.p028c.c.n(a(g("/App/Index/findMoreVod", h.c("keywords", str, "order_val", "1"))));
                }
            }
