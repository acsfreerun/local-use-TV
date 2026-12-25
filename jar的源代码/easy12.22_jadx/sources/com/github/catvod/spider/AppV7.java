            package com.github.catvod.spider;

            import android.content.Context;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p038m.C0298c;
            import java.io.ByteArrayOutputStream;
            import java.io.InputStream;
            import java.net.HttpURLConnection;
            import java.net.URL;
            import java.security.MessageDigest;
            import java.util.ArrayList;
            import java.util.Collections;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import javax.crypto.Cipher;
            import javax.crypto.spec.IvParameterSpec;
            import javax.crypto.spec.SecretKeySpec;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class AppV7 extends Spider {
                private static final String[] VIDEO_EXT = {".m3u8", ".mp4", ".mkv", ".mov", ".flv", ".avi", ".ts"};
                private static final Map<String, JSONObject> ROUTES = new LinkedHashMap();
                private byte[] aesKey = null;
                private String a = "";
                private String b = "";
                private String c = "";
                private String d = "";
                private String e = "";
                private String f = "";
                private String g = "";
                private String h = "";
                private String i = "";
                private String j = "";
                private String k = "";

                private HashMap<String, String> a() {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("User-Agent", this.j);
                    map.put("Content-Type", "text/plain");
                    map.put("version", this.b);
                    map.put("version-number", this.c);
                    map.put("pk-id", this.d);
                    map.put("build-time", this.e);
                    map.put("platform", this.h);
                    map.put("platform-version", this.i);
                    return map;
                }

                private static byte[] aesEncrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) throws Exception {
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    cipher.init(1, new SecretKeySpec(bArr, "AES"), new IvParameterSpec(bArr2));
                    return cipher.doFinal(bArr3);
                }

                private JSONObject api(String str, JSONObject jSONObject) throws Exception {
                    String strRequestBody = requestBody(str, jSONObject);
                    HashMap<String, String> mapA = a();
                    String str2 = new String(com.github.catvod.spider.merge.p036k.b.b(this.a + "/v7/logs", strRequestBody.getBytes("UTF-8"), mapA).a, "UTF-8");
                    if (str2 == null) {
                        str2 = "";
                    }
                    String strTrim = str2.trim();
                    if (!strTrim.startsWith("{") && !strTrim.startsWith("[")) {
                        if (strTrim.isEmpty()) {
                            throw new Exception("empty body");
                        }
                        strTrim = rsaDecrypt(strTrim);
                    }
                    JSONObject jSONObject2 = new JSONObject(strTrim);
                    if ("1".equals(String.valueOf(jSONObject2.opt("code")))) {
                        return jSONObject2;
                    }
                    throw new Exception("code=" + String.valueOf(jSONObject2.opt("code")));
                }

                private static String b64url(byte[] bArr) {
                    StringBuilder sb = new StringBuilder();
                    int i = 0;
                    while (true) {
                        int i2 = i + 2;
                        if (i2 >= bArr.length) {
                            break;
                        }
                        int i3 = (bArr[i2] & 255) | ((bArr[i] & 255) << 16) | ((bArr[i + 1] & 255) << 8);
                        sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".charAt((i3 >> 18) & 63));
                        sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".charAt((i3 >> 12) & 63));
                        sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".charAt((i3 >> 6) & 63));
                        sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".charAt(i3 & 63));
                        i += 3;
                    }
                    int length = bArr.length - i;
                    if (length == 1) {
                        int i4 = (bArr[i] & 255) << 16;
                        sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".charAt((i4 >> 18) & 63));
                        sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".charAt((i4 >> 12) & 63));
                    } else if (length == 2) {
                        int i5 = ((bArr[i + 1] & 255) << 8) | ((bArr[i] & 255) << 16);
                        sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".charAt((i5 >> 18) & 63));
                        sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".charAt((i5 >> 12) & 63));
                        sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".charAt((i5 >> 6) & 63));
                    }
                    return sb.toString();
                }

                private static String extractPlayUrl(Object obj) {
                    int i;
                    if (obj != null && obj != JSONObject.NULL) {
                        if (obj instanceof JSONArray) {
                            JSONArray jSONArray = (JSONArray) obj;
                            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                String strExtractPlayUrl = extractPlayUrl(jSONArray.opt(i2));
                                if (!strExtractPlayUrl.isEmpty()) {
                                    return strExtractPlayUrl;
                                }
                            }
                            return "";
                        }
                        if (obj instanceof String) {
                            String str = (String) obj;
                            return !str.startsWith("http") ? "" : str;
                        }
                        if (!(obj instanceof JSONObject)) {
                            return "";
                        }
                        JSONObject jSONObject = (JSONObject) obj;
                        if (jSONObject.has("code")) {
                            try {
                                i = Integer.parseInt(String.valueOf(jSONObject.opt("code")).trim());
                            } catch (Throwable th) {
                                i = -1;
                            }
                            if (i != 1 && i != 200) {
                                return "";
                            }
                        }
                        String strOptString = jSONObject.optString("url", "");
                        if (strOptString.startsWith("http")) {
                            return strOptString;
                        }
                        if (jSONObject.has("data")) {
                            return extractPlayUrl(jSONObject.opt("data"));
                        }
                    }
                    return "";
                }

                private String get(String str, int i, int[] iArr) throws Exception {
                    HttpURLConnection httpURLConnection;
                    Throwable th;
                    try {
                        HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                        try {
                            httpURLConnection2.setRequestMethod("GET");
                            httpURLConnection2.setConnectTimeout(i);
                            httpURLConnection2.setReadTimeout(i);
                            httpURLConnection2.setInstanceFollowRedirects(true);
                            httpURLConnection2.setRequestProperty("User-Agent", this.j);
                            int responseCode = httpURLConnection2.getResponseCode();
                            iArr[0] = responseCode;
                            if (responseCode < 200 || responseCode >= 300) {
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                }
                                return "";
                            }
                            String all = readAll(httpURLConnection2.getInputStream());
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            return all;
                        } catch (Throwable th2) {
                            httpURLConnection = httpURLConnection2;
                            th = th2;
                            if (httpURLConnection == null) {
                                throw th;
                            }
                            httpURLConnection.disconnect();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        httpURLConnection = null;
                        th = th3;
                    }
                }

                private static String join(List<String> list, String str) {
                    StringBuilder sb = new StringBuilder();
                    int i = 0;
                    while (true) {
                        int i2 = i;
                        if (i2 >= list.size()) {
                            return sb.toString();
                        }
                        if (i2 > 0) {
                            sb.append(str);
                        }
                        sb.append(list.get(i2));
                        i = i2 + 1;
                    }
                }

                private byte[] key() throws Exception {
                    if (this.aesKey == null) {
                        this.aesKey = MessageDigest.getInstance("MD5").digest((this.e + "^~!@#[-" + this.d).getBytes("UTF-8"));
                    }
                    return this.aesKey;
                }

                private static JSONObject optObject(JSONObject jSONObject, String str) {
                    if (jSONObject == null) {
                        return null;
                    }
                    Object objOpt = jSONObject.opt(str);
                    return objOpt instanceof JSONObject ? (JSONObject) objOpt : null;
                }

                private static String readAll(InputStream inputStream) throws Exception {
                    if (inputStream == null) {
                        return "";
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i <= 0) {
                            inputStream.close();
                            return new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                }

                private String requestBody(String str, JSONObject jSONObject) throws Exception {
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = jSONObject == null ? new JSONObject() : new JSONObject(jSONObject.toString());
                    jSONObject3.put("token", "");
                    jSONObject2.put("method", str);
                    jSONObject2.put("data", jSONObject3);
                    jSONObject2.put("csrf", System.currentTimeMillis());
                    byte[] bArr = new byte[16];
                    for (int i = 0; i < 16; i++) {
                        bArr[i] = (byte) (Math.random() * 256.0d);
                    }
                    byte[] bArrAesEncrypt = aesEncrypt(key(), bArr, jSONObject2.toString().getBytes("UTF-8"));
                    byte[] bArr2 = new byte[bArrAesEncrypt.length + 16];
                    System.arraycopy(bArr, 0, bArr2, 0, 16);
                    System.arraycopy(bArrAesEncrypt, 0, bArr2, 16, bArrAesEncrypt.length);
                    return b64url(bArr2);
                }

                private String resolveViaParse(JSONObject jSONObject, String str) {
                    String strOptString = jSONObject.optString("parse_api", "");
                    String strOptString2 = jSONObject.optString("extra_parse_api", "");
                    String strUrlEncode = urlEncode(str);
                    ArrayList arrayList = new ArrayList();
                    String[] strArrSplit = (strOptString + "\n" + strOptString2).split("\n");
                    int length = strArrSplit.length;
                    for (int i = 0; i < length; i++) {
                        String str2 = strArrSplit[i];
                        String strTrim = str2 == null ? "" : str2.trim();
                        if (!strTrim.isEmpty() && strTrim.startsWith("http") && !arrayList.contains(strTrim)) {
                            arrayList.add(strTrim.contains("{url}") ? strTrim.replace("{url}", strUrlEncode) : strTrim + strUrlEncode);
                            if (arrayList.size() >= 3) {
                                break;
                            }
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str3 = get((String) it.next(), 12000, new int[1]);
                        String strTrim2 = str3 == null ? "" : str3.trim();
                        if (strTrim2.isEmpty()) {
                            continue;
                        } else if (strTrim2.startsWith("{")) {
                            String strExtractPlayUrl = extractPlayUrl(new JSONObject(strTrim2));
                            if (!strExtractPlayUrl.isEmpty()) {
                                return strExtractPlayUrl;
                            }
                        } else if (strTrim2.startsWith("[")) {
                            String strExtractPlayUrl2 = extractPlayUrl(new JSONArray(strTrim2));
                            if (!strExtractPlayUrl2.isEmpty()) {
                                return strExtractPlayUrl2;
                            }
                        } else {
                            if (strTrim2.startsWith("http")) {
                                return strTrim2;
                            }
                            String strTrim3 = rsaDecrypt(strTrim2).trim();
                            if (strTrim3.startsWith("{")) {
                                String strExtractPlayUrl3 = extractPlayUrl(new JSONObject(strTrim3));
                                if (!strExtractPlayUrl3.isEmpty()) {
                                    return strExtractPlayUrl3;
                                }
                            } else if (strTrim3.startsWith("[")) {
                                String strExtractPlayUrl4 = extractPlayUrl(new JSONArray(strTrim3));
                                if (!strExtractPlayUrl4.isEmpty()) {
                                    return strExtractPlayUrl4;
                                }
                            } else if (strTrim3.startsWith("http")) {
                                return strTrim3;
                            }
                        }
                    }
                    return "";
                }

                private String rsaDecrypt(String str) {
                    return C0298c.b(str, this.k);
                }

                private JSONObject searchList(String str, String str2, String str3) throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("text", str);
                    int i = 1;
                    try {
                        i = Integer.parseInt(str2);
                    } catch (Exception e) {
                    }
                    jSONObject.put("pg", i);
                    if (str3 != null && !str3.trim().isEmpty()) {
                        jSONObject.put("tid", str3.trim());
                    }
                    return api("search", jSONObject);
                }

                private static boolean truthy(Object obj) {
                    if (obj == null || obj == JSONObject.NULL) {
                        return false;
                    }
                    if (obj instanceof Boolean) {
                        return ((Boolean) obj).booleanValue();
                    }
                    String lowerCase = String.valueOf(obj).trim().toLowerCase();
                    return "true".equals(lowerCase) || "1".equals(lowerCase);
                }

                private static String urlEncode(String str) {
                    byte[] bytes;
                    StringBuilder sb = new StringBuilder();
                    try {
                        bytes = str.getBytes("UTF-8");
                    } catch (Throwable th) {
                        bytes = str.getBytes();
                    }
                    for (byte b : bytes) {
                        int i = b & 255;
                        char c = (char) i;
                        if ((i < 97 || i > 122) && ((i < 65 || i > 90) && ((i < 48 || i > 57) && "-_.!~*'()".indexOf(c) < 0))) {
                            String upperCase = Integer.toHexString(i).toUpperCase();
                            if (upperCase.length() < 2) {
                                upperCase = "0" + upperCase;
                            }
                            sb.append('%');
                            sb.append(upperCase);
                        } else {
                            sb.append(c);
                        }
                    }
                    return sb.toString();
                }

                public String categoryContent(String str, String str2, boolean z, HashMap map) {
                    String strTrim;
                    if (str == null) {
                        strTrim = "";
                    } else {
                        try {
                            strTrim = str.trim();
                        } catch (Exception e) {
                            com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                            cVar.w(new ArrayList());
                            cVar.i(1, 1, 20, 0);
                            return cVar.toString();
                        }
                    }
                    JSONObject jSONObjectSearchList = searchList(" ", str2, strTrim);
                    JSONArray jSONArrayOptJSONArray = jSONObjectSearchList.optJSONArray("data");
                    ArrayList arrayList = new ArrayList();
                    if (jSONArrayOptJSONArray != null) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject != null) {
                                String strOptString = jSONObjectOptJSONObject.optString("vod_id");
                                String strOptString2 = jSONObjectOptJSONObject.optString("vod_name");
                                if (!strOptString.isEmpty() && !strOptString2.isEmpty()) {
                                    String strOptString3 = jSONObjectOptJSONObject.optString("vod_remarks");
                                    if (strOptString3.isEmpty()) {
                                        strOptString3 = jSONObjectOptJSONObject.optString("vod_year");
                                    }
                                    arrayList.add(new com.github.catvod.spider.merge.p028c.e(strOptString, strOptString2, jSONObjectOptJSONObject.optString("vod_pic"), strOptString3));
                                }
                            }
                        }
                    }
                    int iOptInt = jSONObjectSearchList.optInt("page");
                    int iOptInt2 = jSONObjectSearchList.optInt("pagecount");
                    int iOptInt3 = jSONObjectSearchList.optInt("limit");
                    int iOptInt4 = jSONObjectSearchList.optInt("total");
                    com.github.catvod.spider.merge.p028c.c cVar2 = new com.github.catvod.spider.merge.p028c.c();
                    cVar2.w(arrayList);
                    cVar2.i(iOptInt, iOptInt2, iOptInt3, iOptInt4);
                    return cVar2.toString();
                }

                public String detailContent(List<String> list) {
                    String str;
                    String strTrim = "";
                    if (list != null && !list.isEmpty() && list.get(0) != null) {
                        strTrim = list.get(0).trim();
                    }
                    if (strTrim.isEmpty()) {
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.w(Collections.emptyList());
                        return cVar.toString();
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", strTrim);
                        jSONObject.put("sign_md5", this.f);
                        jSONObject.put("apk_path", "");
                        jSONObject.put("apk_length", this.g);
                        JSONObject jSONObjectOptObject = optObject(optObject(api("video_detail", jSONObject), "data"), "vod_info");
                        if (jSONObjectOptObject == null || jSONObjectOptObject.length() == 0) {
                            com.github.catvod.spider.merge.p028c.c cVar2 = new com.github.catvod.spider.merge.p028c.c();
                            cVar2.w(Collections.emptyList());
                            return cVar2.toString();
                        }
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e(jSONObjectOptObject.optString("vod_id", strTrim), jSONObjectOptObject.optString("vod_name", ""), jSONObjectOptObject.optString("vod_pic", ""));
                        eVar.h(jSONObjectOptObject.optString("vod_content", ""));
                        String strOptString = jSONObjectOptObject.optString("vod_remarks", "");
                        if (strOptString.isEmpty()) {
                            strOptString = jSONObjectOptObject.optString("vod_state", "");
                        }
                        eVar.o(strOptString);
                        eVar.q(jSONObjectOptObject.optString("vod_year", ""));
                        eVar.g(jSONObjectOptObject.optString("vod_area", ""));
                        eVar.f(jSONObjectOptObject.optString("vod_actor", ""));
                        eVar.i(jSONObjectOptObject.optString("vod_director", ""));
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptObject.optJSONArray("vod_url_with_player");
                        JSONArray jSONArray = jSONArrayOptJSONArray == null ? new JSONArray() : jSONArrayOptJSONArray;
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        HashMap map = new HashMap();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject != null) {
                                String strOptString2 = jSONObjectOptJSONObject.optString("code", "");
                                if (strOptString2.isEmpty()) {
                                    strOptString2 = jSONObjectOptJSONObject.optString("name", "");
                                }
                                String str2 = strOptString2.isEmpty() ? "线路" : strOptString2;
                                String strTrim2 = jSONObjectOptJSONObject.optString("name", "").replace("$", "").replace("#", "").trim();
                                if (strTrim2.isEmpty()) {
                                    strTrim2 = str2;
                                }
                                String strOptString3 = jSONObjectOptJSONObject.optString("url", "");
                                String strOptString4 = strOptString3.isEmpty() ? jSONObjectOptJSONObject.optString("urls", "") : strOptString3;
                                if (strOptString4.isEmpty()) {
                                    continue;
                                } else {
                                    ArrayList arrayList3 = new ArrayList();
                                    for (String str3 : strOptString4.split("#")) {
                                        int iIndexOf = str3.indexOf(36);
                                        if (iIndexOf >= 1) {
                                            String strTrim3 = str3.substring(0, iIndexOf).trim();
                                            String strTrim4 = str3.substring(iIndexOf + 1).trim();
                                            if (!strTrim3.isEmpty() && !strTrim4.isEmpty()) {
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(strTrim3);
                                                sb.append("$");
                                                sb.append(strTrim4);
                                                arrayList3.add(sb.toString());
                                            }
                                        }
                                    }
                                    if (arrayList3.isEmpty() && strOptString4.startsWith("http")) {
                                        arrayList3.add("播放$" + strOptString4);
                                    }
                                    if (arrayList3.isEmpty()) {
                                        continue;
                                    } else {
                                        Integer num = (Integer) map.get(strTrim2);
                                        if (num == null) {
                                            map.put(strTrim2, 1);
                                            str = strTrim2;
                                        } else {
                                            int iIntValue = num.intValue() + 1;
                                            map.put(strTrim2, Integer.valueOf(iIntValue));
                                            str = strTrim2 + "_" + iIntValue;
                                        }
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("code", str2);
                                        jSONObject2.put("parse_api", jSONObjectOptJSONObject.optString("parse_api", ""));
                                        jSONObject2.put("extra_parse_api", jSONObjectOptJSONObject.optString("extra_parse_api", ""));
                                        jSONObject2.put("parse_secret", truthy(jSONObjectOptJSONObject.opt("parse_secret")));
                                        Map<String, JSONObject> map2 = ROUTES;
                                        synchronized (map2) {
                                            map2.put(str, jSONObject2);
                                        }
                                        arrayList.add(str);
                                        arrayList2.add(join(arrayList3, "#"));
                                    }
                                }
                            }
                        }
                        if (arrayList.isEmpty()) {
                            com.github.catvod.spider.merge.p028c.c cVar3 = new com.github.catvod.spider.merge.p028c.c();
                            cVar3.w(Collections.emptyList());
                            return cVar3.toString();
                        }
                        eVar.m(join(arrayList, "$$$"));
                        eVar.n(join(arrayList2, "$$$"));
                        String strE = com.github.catvod.spider.merge.p028c.e.e(eVar);
                        com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(strE);
                        return strE;
                    } catch (Throwable th) {
                        com.github.catvod.spider.merge.p028c.c cVar4 = new com.github.catvod.spider.merge.p028c.c();
                        cVar4.w(Collections.emptyList());
                        return cVar4.toString();
                    }
                }

                public String homeContent(boolean z) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONArray jSONArray = new JSONArray();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("type_id", "1");
                        jSONObject2.put("type_name", "电影");
                        jSONArray.put(jSONObject2);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("type_id", "2");
                        jSONObject3.put("type_name", "电视剧");
                        jSONArray.put(jSONObject3);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("type_id", "3");
                        jSONObject4.put("type_name", "综艺");
                        jSONArray.put(jSONObject4);
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("type_id", "4");
                        jSONObject5.put("type_name", "动漫");
                        jSONArray.put(jSONObject5);
                        jSONObject.put("class", jSONArray);
                        if (z) {
                            jSONObject.put("filters", new JSONObject());
                        }
                    } catch (Throwable th) {
                        try {
                            jSONObject.put("list", new JSONArray());
                        } catch (Throwable th2) {
                        }
                    }
                    return jSONObject.toString();
                }

                public String homeVideoContent() {
                    try {
                        JSONArray jSONArrayOptJSONArray = searchList(" ", "1", "").optJSONArray("data");
                        ArrayList arrayList = new ArrayList();
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null) {
                                    String strOptString = jSONObjectOptJSONObject.optString("vod_id");
                                    String strOptString2 = jSONObjectOptJSONObject.optString("vod_name");
                                    if (!strOptString.isEmpty() && !strOptString2.isEmpty()) {
                                        String strOptString3 = jSONObjectOptJSONObject.optString("vod_remarks");
                                        if (strOptString3.isEmpty()) {
                                            strOptString3 = jSONObjectOptJSONObject.optString("vod_year");
                                        }
                                        arrayList.add(new com.github.catvod.spider.merge.p028c.e(strOptString, strOptString2, jSONObjectOptJSONObject.optString("vod_pic"), strOptString3));
                                    }
                                }
                            }
                        }
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.w(arrayList);
                        cVar.i(1, 1, arrayList.size(), 0);
                        return cVar.toString();
                    } catch (Throwable th) {
                        com.github.catvod.spider.merge.p028c.c cVar2 = new com.github.catvod.spider.merge.p028c.c();
                        cVar2.w(new ArrayList());
                        cVar2.i(1, 1, 20, 0);
                        return cVar2.toString();
                    }
                }

                public void init(Context context, String str) {
                    try {
                        super.init(context, str);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        this.a = jSONObject.optString("host");
                        this.b = jSONObject.optString("version");
                        this.c = jSONObject.optString("version_number");
                        this.d = jSONObject.optString("pk_id");
                        this.e = jSONObject.optString("build_time");
                        this.f = jSONObject.optString("sign_md5");
                        this.g = jSONObject.optString("apk_length");
                        this.h = jSONObject.optString("platform");
                        this.i = jSONObject.optString("platform_version");
                        this.j = jSONObject.optString("user_agent");
                        this.k = jSONObject.optString("private_key");
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }

                public boolean isVideoFormat(String str) {
                    if (str == null) {
                        return false;
                    }
                    String lowerCase = str.toLowerCase();
                    for (String str2 : VIDEO_EXT) {
                        if (lowerCase.contains(str2)) {
                            return true;
                        }
                    }
                    return false;
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    String strTrim;
                    JSONObject jSONObject;
                    String strResolveViaParse;
                    if (str2 == null) {
                        strTrim = "";
                    } else {
                        com.github.catvod.spider.merge.p026a.a.V(str2);
                        strTrim = str2.trim();
                    }
                    Map<String, JSONObject> map = ROUTES;
                    synchronized (map) {
                        if (str == null) {
                            str = "";
                        }
                        jSONObject = map.get(str);
                    }
                    if (jSONObject == null || strTrim.isEmpty()) {
                        strResolveViaParse = "";
                    } else {
                        try {
                            if (jSONObject.optBoolean("parse_secret", false)) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("url", strTrim);
                                jSONObject2.put("player_code", jSONObject.optString("code", ""));
                                strResolveViaParse = extractPlayUrl(api("secret_parse_api_url", jSONObject2).opt("data"));
                            } else {
                                strResolveViaParse = resolveViaParse(jSONObject, strTrim);
                            }
                        } catch (Throwable th) {
                            strResolveViaParse = "";
                        }
                    }
                    if (!strResolveViaParse.isEmpty() || !isVideoFormat(strTrim)) {
                        strTrim = strResolveViaParse;
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        if (strTrim.isEmpty()) {
                            jSONObject3.put("parse", 0);
                            jSONObject3.put("url", "");
                            jSONObject3.put("header", "{}");
                            return jSONObject3.toString();
                        }
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("User-Agent", this.j);
                        try {
                            URL url = new URL(strTrim);
                            if (url.getProtocol() != null && url.getHost() != null) {
                                jSONObject4.put("Referer", url.getProtocol() + "://" + url.getHost() + "/");
                            }
                        } catch (Throwable th2) {
                        }
                        jSONObject3.put("parse", 0);
                        jSONObject3.put("url", strTrim);
                        jSONObject3.put("header", jSONObject4.toString());
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(jSONObject3.toString());
                    } catch (Throwable th3) {
                    }
                }

                public String searchContent(String str, boolean z) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        JSONArray jSONArrayOptJSONArray = searchList(str, "1", "").optJSONArray("data");
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null) {
                                    String strOptString = jSONObjectOptJSONObject.optString("vod_id");
                                    String strOptString2 = jSONObjectOptJSONObject.optString("vod_name");
                                    if (!strOptString.isEmpty() && !strOptString2.isEmpty()) {
                                        String strOptString3 = jSONObjectOptJSONObject.optString("vod_remarks");
                                        if (strOptString3.isEmpty()) {
                                            strOptString3 = jSONObjectOptJSONObject.optString("vod_year");
                                        }
                                        arrayList.add(new com.github.catvod.spider.merge.p028c.e(strOptString, strOptString2, jSONObjectOptJSONObject.optString("vod_pic"), strOptString3));
                                    }
                                }
                            }
                        }
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.w(arrayList);
                        cVar.i(1, 1, arrayList.size(), 0);
                        return cVar.toString();
                    } catch (Throwable th) {
                        com.github.catvod.spider.merge.p028c.c cVar2 = new com.github.catvod.spider.merge.p028c.c();
                        cVar2.w(new ArrayList());
                        cVar2.i(1, 1, 20, 0);
                        return cVar2.toString();
                    }
                }
            }
