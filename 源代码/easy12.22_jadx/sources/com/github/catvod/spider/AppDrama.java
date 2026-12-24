            package com.github.catvod.spider;

            import android.content.Context;
            import android.os.Build;
            import android.provider.Settings;
            import android.text.TextUtils;
            import android.util.Base64;
            import com.base.model.proto.ApiResultProto;
            import com.base.model.proto.DramaDetailProto;
            import com.base.model.proto.DramaProto;
            import com.base.model.proto.DramaVideoProto;
            import com.base.model.proto.ParsePlayUrlProto;
            import com.base.model.proto.RSAPublicProto;
            import com.base.model.proto.RSARequestProto;
            import com.base.model.proto.SecureRequestProto;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p036k.h;
            import java.nio.charset.StandardCharsets;
            import java.security.InvalidAlgorithmParameterException;
            import java.security.InvalidKeyException;
            import java.security.KeyFactory;
            import java.security.NoSuchAlgorithmException;
            import java.security.PublicKey;
            import java.security.spec.InvalidKeySpecException;
            import java.security.spec.X509EncodedKeySpec;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import java.util.Random;
            import java.util.UUID;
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
            public class AppDrama extends Spider {
                public String a;
                public String b;
                public String c;
                public String d;
                public String e;

                /* JADX INFO: renamed from: e, reason: collision with other field name */
                public JSONObject f0e = new JSONObject();
                public String f;

                /* JADX INFO: renamed from: f, reason: collision with other field name */
                public final String[] f1f;
                public String g;

                public static String a(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
                    Cipher cipher = Cipher.getInstance("AES/ECB/PKCS7Padding");
                    cipher.init(2, new SecretKeySpec(str2.getBytes(), "AES"));
                    return new String(cipher.doFinal(Base64.decode(str, 0)), StandardCharsets.UTF_8);
                }

                public static String b(String str, String str2, String str3, String str4) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    Cipher cipher = Cipher.getInstance("AES/" + str3 + "/PKCS7Padding");
                    SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "AES");
                    if ("CBC".equals(str3)) {
                        cipher.init(1, secretKeySpec, new IvParameterSpec(str4.getBytes()));
                    } else {
                        cipher.init(1, secretKeySpec);
                    }
                    byte[] bArrDoFinal = cipher.doFinal(str.getBytes(StandardCharsets.UTF_8));
                    if (!"CBC".equals(str3)) {
                        return Base64.encodeToString(bArrDoFinal, 2);
                    }
                    StringBuilder sb = new StringBuilder();
                    for (byte b : bArrDoFinal) {
                        sb.append(String.format("%02x", Byte.valueOf(b)));
                    }
                    return sb.toString();
                }

                public static String f(int i) {
                    Random random = new Random();
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < i - 1; i2++) {
                        sb.append("1234567890ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".charAt(random.nextInt("1234567890ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".length())));
                    }
                    sb.append("=");
                    return sb.toString();
                }

                public static ArrayList h(byte[] bArr) {
                    DramaProto.DramaBeanPage from = DramaProto.DramaBeanPage.parseFrom(ApiResultProto.ApiResult.parseFrom(bArr).getData());
                    ArrayList arrayList = new ArrayList();
                    for (DramaProto.DramaBean dramaBean : from.getDramaBeanList()) {
                        arrayList.add(new com.github.catvod.spider.merge.p028c.e(String.valueOf(dramaBean.getId()), dramaBean.getName(), dramaBean.getCoverImage().getThumbnailPath(), dramaBean.getRemark()));
                    }
                    return arrayList;
                }

                public static String i(String str, String str2) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
                    PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str2, 0)));
                    Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                    cipher.init(1, publicKeyGeneratePublic);
                    return Base64.encodeToString(cipher.doFinal(str.getBytes()), 2);
                }

                private static String safeCategoryResp(String str) {
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("data");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                            return str;
                        }
                    } catch (Exception unused) {
                    }
                    return "{\"code\":200,\"msg\":\"success\",\"data\":[{\"id\":20,\"name\":\"电影\",\"converUrl\":\"{\\\"class\\\":\\\"喜剧,爱情,恐怖,动作,科幻,剧情,战争,警匪,犯罪,动画,奇幻,武侠,冒险,枪战,恐怖,悬疑,惊悚,经典,青春,文艺,微电影,古装,历史,运动,农村,儿童,网络电影\\\",\\\"area\\\":\\\"大陆,香港,台湾,美国,法国,英国,日本,韩国,德国,泰国,印度,意大利,西班牙,加拿大,其他\\\",\\\"lang\\\":\\\"国语,英语,粤语,闽南语,韩语,日语,法语,德语,其它\\\",\\\"year\\\":\\\"2027,2026,2025,2024,2023,2022,2021,2020,2019,2018,2017,2016,2015,2014,2013,2012,2011,2010\\\",\\\"extend_sort\\\":\\\"最新,最热,好评\\\"}\",\"typeMid\":1,\"typeSort\":2,\"typePid\":0},{\"id\":21,\"name\":\"剧集\",\"converUrl\":\"{\\\"class\\\":\\\"古装,战争,青春,偶像,喜剧,家庭,犯罪,动作,奇幻,剧情,历史,经典,乡村,情景,商战,网剧,其他\\\",\\\"area\\\":\\\"内地,韩国,香港,台湾,日本,美国,泰国,英国,新加坡,其他\\\",\\\"lang\\\":\\\"国语,英语,粤语,闽南语,韩语,日语,其它\\\",\\\"year\\\":\\\"2027,2026,2025,2024,2023,2022,2021,2020,2019,2018,2017,2016,2015,2014,2013,2012,2011,2010,2009,2008,2007,2006,2005,2004,2003,2002,2001,2000\\\",\\\"extend_sort\\\":\\\"最新,最热,好评\\\"}\",\"typeMid\":1,\"typeSort\":1,\"typePid\":0},{\"id\":22,\"name\":\"综艺\",\"converUrl\":\"{\\\"class\\\":\\\"选秀,情感,访谈,播报,旅游,音乐,美食,纪实,曲艺,生活,游戏互动,财经,求职\\\",\\\"area\\\":\\\"内地,港台,日韩,欧美\\\",\\\"lang\\\":\\\"国语,英语,粤语,闽南语,韩语,日语,其它\\\",\\\"year\\\":\\\"2027,2026,2025,2024,2023,2022,2021,2020,2019,2018,2017,2016,2015,2014,2013,2012,2011,2010\\\",\\\"extend_sort\\\":\\\"最新,最热,好评\\\"}\",\"typeMid\":1,\"typeSort\":3,\"typePid\":0},{\"id\":23,\"name\":\"动漫\",\"converUrl\":\"{\\\"year\\\":\\\"2027,2026,2025,2024,2023,2022,2021,2020,2019,2018,2017,2016\\\",\\\"extend_sort\\\":\\\"最新,最热,好评\\\"}\",\"typeMid\":1,\"typeSort\":6,\"typePid\":0},{\"id\":24,\"name\":\"短剧\",\"converUrl\":\"{\\\"class\\\":\\\"重生民国,穿越年代,现代言情,反转爽文,女恋总裁,闪婚离婚,都市脑洞,古装仙侠,其它\\\",\\\"year\\\":\\\"2027,2026,2025,2024,2023,2022,2021,2020,2019,2018,2017,2016\\\",\\\"extend_sort\\\":\\\"最新,最热,好评\\\"}\",\"typeMid\":1,\"typeSort\":4,\"typePid\":0},{\"id\":26,\"name\":\"漫剧\",\"converUrl\":\"{}\",\"typeMid\":1,\"typeSort\":5,\"typePid\":0}]}";
                }

                public final HashMap c() throws JSONException, BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    String str = this.d.isEmpty() ? this.b : this.d;
                    JSONObject jSONObjectD = d();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strF = f(16);
                    String strI = i(jCurrentTimeMillis + strF + jSONObjectD.optString("vApp", "3019"), str);
                    StringBuilder sb = new StringBuilder();
                    sb.append(jCurrentTimeMillis);
                    sb.append(strF);
                    String strB = b(sb.toString(), this.f1f[1], "ECB", null);
                    jSONObjectD.put("sig", strI);
                    jSONObjectD.put("random_str", strF);
                    jSONObjectD.put("timestamp", jCurrentTimeMillis);
                    jSONObjectD.put("sig2", strB.substring(0, 8));
                    jSONObjectD.put("sig3", strB.substring(8));
                    String string = jSONObjectD.toString();
                    String str2 = this.c;
                    String strB2 = b(string, str2, "CBC", str2);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("paramsData", strB2);
                    HashMap map = new HashMap();
                    map.put("User-Agent", "okhttp/3.12.1");
                    map.put("Accept", "application/x-protobuf");
                    map.put("Content-Type", "application/x-protobuf");
                    map.put("publicParams", jSONObject.toString());
                    return map;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    HashMap map2 = new HashMap();
                    map2.put("pagesize", "21");
                    map2.put("typeId1", str);
                    map2.put("page", str2);
                    map2.put("vodOrderBy", map.getOrDefault("extend_sort", "最新"));
                    map2.put("vodArea", map.getOrDefault("area", ""));
                    map2.put("vodLang", map.getOrDefault("lang", ""));
                    map2.put("vodClass", map.getOrDefault("class", ""));
                    map2.put("vodYear", map.getOrDefault("year", ""));
                    h hVarB = com.github.catvod.spider.merge.p036k.b.b(this.a + "/api/proto/v5/drama/category", g(map2), c());
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    cVar.z(h(hVarB.a));
                    cVar.c(Integer.parseInt(str2));
                    return cVar.toString();
                }

                public final JSONObject d() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    String upperCase = UUID.randomUUID().toString().replace("-", "").toUpperCase();
                    jSONObject.put("country", "CN");
                    jSONObject.put("vName", this.f0e.optString("version"));
                    jSONObject.put("cpuId", "MT6893Z%2FCZA");
                    jSONObject.put("young", 0);
                    jSONObject.put("facturer", Build.MANUFACTURER);
                    jSONObject.put("pkg", this.e);
                    jSONObject.put("uuid", upperCase);
                    jSONObject.put("resolution", "1080x2272");
                    jSONObject.put("mac", "02%3A00%3A00%3A00%3A00%3A00");
                    jSONObject.put("abid", "397");
                    jSONObject.put("model", Build.MODEL);
                    jSONObject.put("plat", "android");
                    jSONObject.put("udid", upperCase);
                    jSONObject.put("dpi", "440");
                    jSONObject.put("net", "1");
                    jSONObject.put("lang", "zh");
                    jSONObject.put("brand", Build.BRAND);
                    jSONObject.put("density", "2.75");
                    jSONObject.put("appName", this.f);
                    jSONObject.put("cpu", "arm64-v8a");
                    jSONObject.put("chid", "10000");
                    jSONObject.put("carrier", "%E8%81%94%E9%80%9A");
                    jSONObject.put("_vOsCode", Build.VERSION.SDK_INT);
                    jSONObject.put("vOs", Build.VERSION.RELEASE);
                    jSONObject.put("v", 1);
                    jSONObject.put("tenantId", "");
                    jSONObject.put("vApp", this.f0e.optString("version").replace(".", ""));
                    jSONObject.put("device", 0);
                    jSONObject.put("androidID", Settings.Secure.getString(Init.context().getContentResolver(), "android_id"));
                    return jSONObject;
                }

                public String detailContent(List<String> list) throws BadPaddingException, JSONException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    HashMap map = new HashMap();
                    map.put("id", list.get(0));
                    DramaDetailProto.DramaDetailBean from = DramaDetailProto.DramaDetailBean.parseFrom(ApiResultProto.ApiResult.parseFrom(com.github.catvod.spider.merge.p036k.b.b(this.a + "/api/proto/v5/drama/getDetail", g(map), c()).a).getData());
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    eVar.f(from.getActor());
                    eVar.i("");
                    eVar.p(from.getTag());
                    eVar.g(from.getArea());
                    eVar.q(String.valueOf(from.getYear()));
                    eVar.o(from.getRemark());
                    eVar.h(from.getIntro());
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (DramaVideoProto.DramaVideoBean dramaVideoBean : from.getVideosList()) {
                        String sourceCn = dramaVideoBean.getSourceCn();
                        if (sourceCn.isEmpty()) {
                            sourceCn = "橘汁";
                        }
                        if (!linkedHashMap.containsKey(sourceCn)) {
                            linkedHashMap.put(sourceCn, new ArrayList());
                        }
                        String path = dramaVideoBean.getPath();
                        if (!path.matches("(?i).*\\.(mp4|m3u8|flv|mkv|avi|ts|mov|mpd|m4a|wmv)(\\?.*)?$")) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("vodPlayFrom", dramaVideoBean.getSource());
                            jSONObject.put("playUrl", path);
                            path = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
                        }
                        ((List) linkedHashMap.get(sourceCn)).add(dramaVideoBean.getTitle() + "$" + path);
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        arrayList.add((String) entry.getKey());
                        arrayList2.add(TextUtils.join("#", (Iterable) entry.getValue()));
                    }
                    eVar.m(TextUtils.join("$$$", arrayList));
                    eVar.n(TextUtils.join("$$$", arrayList2));
                    String strM = com.github.catvod.spider.merge.p028c.c.m(eVar);
                    com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(strM);
                    return strM;
                }

                public final HashMap e() throws BadPaddingException, JSONException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    String string = d().toString();
                    String str = this.c;
                    String strB = b(string, str, "CBC", str);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("paramsData", strB);
                    HashMap map = new HashMap();
                    map.put("User-Agent", "okhttp/3.12.1");
                    map.put("Accept", "application/json");
                    map.put("Content-Type", "application/json; charset=utf-8");
                    map.put("publicParams", jSONObject.toString());
                    return map;
                }

                public final byte[] g(HashMap map) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strF = f(8);
                    String strF2 = f(20);
                    StringBuilder sb = new StringBuilder();
                    for (String str : map.keySet()) {
                        String str2 = (String) map.get(str);
                        if (str2 != null && !str2.isEmpty()) {
                            if (sb.length() > 0) {
                                sb.append("&");
                            }
                            sb.append(str);
                            sb.append("=");
                            sb.append(str2);
                        }
                    }
                    String str3 = strF + b(sb.toString() + jCurrentTimeMillis, this.f1f[0], "ECB", null);
                    return SecureRequestProto.SecureRequest.newBuilder().setAesEncrypt1(str3.substring(0, 20)).setAesEncrypt2(str3.substring(20)).setAesFakestr(strF2).setTimestamp(jCurrentTimeMillis).setRandomStr(strF).build().toByteArray();
                }

                public String homeContent(boolean z) throws JSONException {
                    int i = 1;
                    ArrayList arrayList = new ArrayList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    JSONArray jSONArrayOptJSONArray = new JSONObject(safeCategoryResp(com.github.catvod.spider.merge.p036k.b.l(this.a + "/api/v3/drama/getCategory?orderBy=type_id", e()))).optJSONArray("data");
                    if (jSONArrayOptJSONArray != null) {
                        List<String> listAsList = Arrays.asList("class", "lang", "area", "year", "extend_sort");
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2 += i) {
                            JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i2);
                            if (!jSONObject.optString("name").equals("公告")) {
                                String strOptString = jSONObject.optString("id");
                                arrayList.add(new com.github.catvod.spider.merge.p028c.a(strOptString, jSONObject.optString("name")));
                                String strOptString2 = jSONObject.optString("converUrl");
                                if (!strOptString2.isEmpty()) {
                                    JSONObject jSONObject2 = new JSONObject(strOptString2);
                                    ArrayList arrayList2 = new ArrayList();
                                    for (String str : listAsList) {
                                        if (jSONObject2.has(str)) {
                                            String strOptString3 = jSONObject2.optString(str);
                                            if (!strOptString3.isEmpty()) {
                                                ArrayList arrayList3 = new ArrayList();
                                                for (String str2 : strOptString3.split(",")) {
                                                    arrayList3.add(new com.github.catvod.spider.merge.c.b.a(str2, str2));
                                                }
                                                arrayList2.add(new com.github.catvod.spider.merge.p028c.b(str, str, arrayList3));
                                            }
                                        }
                                    }
                                    if (!arrayList2.isEmpty()) {
                                        linkedHashMap.put(strOptString, arrayList2);
                                    }
                                    i = 1;
                                }
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.o(arrayList, linkedHashMap);
                }

                public String homeVideoContent() throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
                    int i = 1;
                    String strOptString = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(this.a + "/api/ex/v3/security/tag/list", e())).optString("data");
                    if (strOptString.isEmpty()) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    int i2 = 0;
                    if (!this.g.equals("0")) {
                        String[] strArr = this.f1f;
                        i2 = 0;
                        strOptString = a(a(strOptString, strArr[0]), strArr[1]);
                    }
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = new JSONArray(strOptString);
                    int i3 = i2;
                    while (i3 < jSONArray.length()) {
                        JSONArray jSONArrayOptJSONArray = jSONArray.getJSONObject(i3).optJSONArray("sections");
                        if (jSONArrayOptJSONArray != null) {
                            int i4 = i2;
                            while (i4 < jSONArrayOptJSONArray.length()) {
                                JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.getJSONObject(i4).optJSONArray("vodList");
                                if (jSONArrayOptJSONArray2 != null) {
                                    for (int i5 = i2; i5 < jSONArrayOptJSONArray2.length(); i5++) {
                                        JSONObject jSONObject = jSONArrayOptJSONArray2.getJSONObject(i5);
                                        arrayList.add(new com.github.catvod.spider.merge.p028c.e(jSONObject.optString("id"), jSONObject.optString("name"), jSONObject.optJSONObject("coverImage").optString("path"), jSONObject.optString("remark")));
                                        i = 1;
                                    }
                                }
                                i4 += i;
                                i2 = 0;
                            }
                        }
                        i3 += i;
                        i2 = 0;
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                public void init(Context context, String str) throws JSONException, BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    super.init(context, str);
                    JSONObject jSONObject = new JSONObject(str);
                    this.f0e = jSONObject;
                    this.a = jSONObject.optString("host");
                    this.b = jSONObject.optString("publicKey");
                    this.c = "ed5fdsgucxumegqa";
                    this.d = "";
                    this.e = jSONObject.optString("pkg");
                    this.f = jSONObject.optString("appName");
                    this.g = jSONObject.optString("decrypt");
                    this.f1f = new String[]{jSONObject.optString("dataKey"), jSONObject.optString("dataIv")};
                    try {
                        String strOptString = jSONObject.optString("site");
                        if (!strOptString.isEmpty()) {
                            String strOptString2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(strOptString, null)).optString("domain");
                            if (!strOptString2.isEmpty()) {
                                this.a = strOptString2;
                            }
                        }
                    } catch (Exception unused) {
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strF = f(16);
                    RSARequestProto.RSARequest rSARequestBuild = RSARequestProto.RSARequest.newBuilder().setTimestamp(jCurrentTimeMillis).setRandomStr(strF).setSign(i(jCurrentTimeMillis + strF, this.b)).setFake1(f(16)).setFake2(f(16)).build();
                    HashMap mapC = c();
                    mapC.putAll(c());
                    RSAPublicProto.RSAPublic from = RSAPublicProto.RSAPublic.parseFrom(ApiResultProto.ApiResult.parseFrom(com.github.catvod.spider.merge.p036k.b.b(this.a + "/api/v5/find/app/zone", rSARequestBuild.toByteArray(), mapC).a).getData());
                    this.d = from.getStr2() + from.getStr3() + from.getStr4() + from.getStr5();
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    com.github.catvod.spider.merge.p026a.a.V(str2);
                    if (str2.matches("(?i).*\\.(mp4|m3u8|flv|mkv|avi|ts|mov|mpd|m4a|wmv)(\\?.*)?$")) {
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.s(str2);
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(cVar.toString());
                    }
                    JSONObject jSONObject = new JSONObject(new String(Base64.decode(str2, 0)));
                    HashMap map = new HashMap();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObject.optString(next));
                    }
                    ParsePlayUrlProto.ParsePlayUrlBean from = ParsePlayUrlProto.ParsePlayUrlBean.parseFrom(ApiResultProto.ApiResult.parseFrom(com.github.catvod.spider.merge.p036k.b.b(this.a + "/api/proto/v5/videoUsableUrl", g(map), c()).a).getData());
                    HashMap map2 = new HashMap();
                    if (from.getHeadersCount() > 0) {
                        map2.putAll(from.getHeadersMap());
                    }
                    com.github.catvod.spider.merge.p028c.c cVar2 = new com.github.catvod.spider.merge.p028c.c();
                    cVar2.s(from.getPlayUrl());
                    cVar2.m19e((Map) map2);
                    return com.github.catvod.spider.merge.p026a.a.addDanmaku(cVar2.toString());
                }

                public String searchContent(String str, boolean z) {
                    return searchContent(str, z, "1");
                }

                public String searchContent(String str, boolean z, String str2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    HashMap map = new HashMap();
                    map.put("searchKeys", str);
                    map.put("page", str2);
                    map.put("pagesize", "21");
                    return com.github.catvod.spider.merge.p028c.c.n(h(com.github.catvod.spider.merge.p036k.b.b(this.a + "/api/proto/v5/drama/search", g(map), c()).a));
                }
            }
