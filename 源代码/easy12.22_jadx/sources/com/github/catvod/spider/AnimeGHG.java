            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import android.util.Base64;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.J.s;
            import com.github.catvod.spider.merge.p027b.h;
            import com.github.catvod.spider.merge.p027b.k;
            import java.net.URLEncoder;
            import java.nio.charset.Charset;
            import java.nio.charset.StandardCharsets;
            import java.security.InvalidAlgorithmParameterException;
            import java.security.InvalidKeyException;
            import java.security.KeyFactory;
            import java.security.MessageDigest;
            import java.security.NoSuchAlgorithmException;
            import java.security.PrivateKey;
            import java.security.SecureRandom;
            import java.security.spec.PKCS8EncodedKeySpec;
            import java.util.ArrayList;
            import java.util.Collections;
            import java.util.Comparator;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Locale;
            import java.util.Map;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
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
            public class AnimeGHG extends Spider {
                public static final byte[] d;
                public static final byte[] e;
                public static final SecureRandom f;
                public static final Pattern g;
                public volatile PrivateKey a;
                public volatile ArrayList b;
                public volatile long c;

                static {
                    Charset charset = StandardCharsets.UTF_8;
                    d = "ziISjqkXPsGUMRNGyWigxDGtJbfTdcGv".getBytes(charset);
                    e = "WonrnVkxeIxDcFbv".getBytes(charset);
                    f = new SecureRandom();
                    g = Pattern.compile("(?:new-)?[a-fA-F0-9]{32}");
                }

                public static void a(ArrayList arrayList, String str, String str2, JSONArray jSONArray) {
                    if (jSONArray == null || jSONArray.length() == 0) {
                        return;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new com.github.catvod.spider.merge.c.b.a("全部", ""));
                    ArrayList arrayList3 = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String strOptString = jSONArray.optString(i);
                        if (strOptString == null) {
                            strOptString = "";
                        }
                        String strTrim = strOptString.trim();
                        if (!TextUtils.isEmpty(strTrim) && !arrayList3.contains(strTrim)) {
                            arrayList3.add(strTrim);
                            arrayList2.add(new com.github.catvod.spider.merge.c.b.a(strTrim, strTrim));
                        }
                    }
                    if (arrayList2.size() > 1) {
                        arrayList.add(new com.github.catvod.spider.merge.p028c.b(str, str2, arrayList2));
                    }
                }

                public static String c(byte[] bArr, byte[] bArr2, String str) {
                    if (TextUtils.isEmpty(str)) {
                        return "";
                    }
                    try {
                        byte[] bArrDecode = Base64.decode(str, 0);
                        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                        cipher.init(2, new SecretKeySpec(bArr, "AES"), new IvParameterSpec(bArr2));
                        return new String(cipher.doFinal(bArrDecode), StandardCharsets.UTF_8).trim();
                    } catch (Throwable unused) {
                        return str;
                    }
                }

                public static String d(String str) {
                    if (str == null) {
                        str = "";
                    }
                    return URLEncoder.encode(str, "UTF-8").replace("+", "%20");
                }

                public static String g(String str, String str2) {
                    Matcher matcher = Pattern.compile("\\b" + Pattern.quote(str2) + "\\s*=\\s*\\{([\\s\\S]*?)\\}").matcher(str);
                    if (matcher.find()) {
                        return matcher.group(1);
                    }
                    throw new IllegalStateException("播放规则缺少配置 ".concat(str2));
                }

                public static String h(String str, String str2) {
                    Matcher matcher = Pattern.compile("\\b" + Pattern.quote(str2) + "\\s*=\\s*\"([^\"\\r\\n]*)\"").matcher(str);
                    if (matcher.find()) {
                        return matcher.group(1);
                    }
                    throw new IllegalStateException("播放规则缺少参数 ".concat(str2));
                }

                public static String i(String str) {
                    byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes(StandardCharsets.UTF_8));
                    StringBuilder sb = new StringBuilder(32);
                    for (byte b : bArrDigest) {
                        sb.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(b & 255)));
                    }
                    return sb.toString();
                }

                public static String j(int i) {
                    int i2 = (i + 1) / 2;
                    byte[] bArr = new byte[i2];
                    f.nextBytes(bArr);
                    StringBuilder sb = new StringBuilder(i2 * 2);
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(bArr[i3] & 255)));
                    }
                    return sb.substring(0, i);
                }

                public static String k(String str, List list, String str2, String str3, String str4, int i) {
                    String str5;
                    long jCurrentTimeMillis = i > 0 ? (System.currentTimeMillis() / 1000) + ((long) i) : 0L;
                    String strJ = j(20);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str2);
                    arrayList.add(str3);
                    arrayList.add(str4);
                    if (jCurrentTimeMillis > 0) {
                        arrayList.add(String.valueOf(jCurrentTimeMillis));
                    }
                    if (list != null) {
                        arrayList.addAll(list);
                    }
                    arrayList.add(strJ);
                    arrayList.add(str);
                    StringBuilder sb = new StringBuilder("v1:");
                    if (jCurrentTimeMillis > 0) {
                        str5 = jCurrentTimeMillis + ":";
                    } else {
                        str5 = "";
                    }
                    sb.append(str5);
                    sb.append(strJ);
                    sb.append(":");
                    sb.append(i(TextUtils.join("|", arrayList)));
                    return sb.toString();
                }

                public static com.github.catvod.spider.merge.p028c.e l(JSONObject jSONObject) {
                    if (jSONObject == null) {
                        return null;
                    }
                    String strOptString = jSONObject.optString("id");
                    String strOptString2 = jSONObject.optString("name");
                    if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                        return null;
                    }
                    String strOptString3 = jSONObject.optString("pic");
                    if (!TextUtils.isEmpty(strOptString3) && !strOptString3.startsWith("http://") && !strOptString3.startsWith("https://")) {
                        strOptString3 = "";
                    }
                    return new com.github.catvod.spider.merge.p028c.e(strOptString, strOptString2, strOptString3, jSONObject.optString("continu"));
                }

                public final JSONObject b(String str, LinkedHashMap linkedHashMap) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    JSONObject jSONObject;
                    StringBuilder sb = new StringBuilder("https://bkbfdm.cenmo.fun");
                    sb.append(str);
                    boolean z = str.indexOf(63) < 0;
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        if (!TextUtils.isEmpty((CharSequence) entry.getValue())) {
                            sb.append(z ? '?' : '&');
                            sb.append(d((String) entry.getKey()));
                            sb.append('=');
                            sb.append(d((String) entry.getValue()));
                            z = false;
                        }
                    }
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    String strJ = com.github.catvod.spider.merge.A.a.j("0.1.0-", strValueOf, "-3-1.0.0-win32");
                    Charset charset = StandardCharsets.UTF_8;
                    byte[] bytes = Base64.encodeToString(strJ.getBytes(charset), 2).getBytes(charset);
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    cipher.init(1, new SecretKeySpec(d, "AES"), new IvParameterSpec(e));
                    String strEncodeToString = Base64.encodeToString(cipher.doFinal(bytes), 2);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("Accept", "application/json");
                    linkedHashMap2.put("Content-Type", "application/json");
                    linkedHashMap2.put("x-version", "2024-09-24");
                    linkedHashMap2.put("appid", "4150439554430627");
                    linkedHashMap2.put("system", "3");
                    linkedHashMap2.put("requrl", "https://bkbfdm.cenmo.fun");
                    linkedHashMap2.put("ts", strValueOf);
                    linkedHashMap2.put("authentication", strEncodeToString);
                    linkedHashMap2.put("User-Agent", "Mozilla/5.0");
                    String strL = com.github.catvod.spider.merge.p036k.b.l(sb.toString(), linkedHashMap2);
                    if (TextUtils.isEmpty(strL)) {
                        throw new IllegalStateException("接口请求失败，请检查网络");
                    }
                    if (strL == null) {
                        strL = "";
                    }
                    String strTrim = strL.trim();
                    if (strTrim.startsWith("{")) {
                        jSONObject = new JSONObject(strTrim);
                    } else {
                        int i = -1;
                        String[] strArrSplit = strTrim.split("\\.", -1);
                        if (strArrSplit.length != 2) {
                            throw new IllegalStateException("无效密文");
                        }
                        byte[] bArrDecode = Base64.decode(strArrSplit[0], 0);
                        Cipher cipher2 = Cipher.getInstance("RSA/ECB/NoPadding");
                        cipher2.init(2, f());
                        byte[] bArrDoFinal = cipher2.doFinal(bArrDecode);
                        for (int i2 = 2; i2 < bArrDoFinal.length; i2++) {
                            if (bArrDoFinal[i2] == 0) {
                                i = i2;
                                break;
                            }
                        }
                        if (bArrDoFinal.length < 2 || bArrDoFinal[0] != 0 || bArrDoFinal[1] != 2 || i < 10 || (bArrDoFinal.length - i) - 1 != 16) {
                            throw new IllegalStateException("无效密文");
                        }
                        byte[] bArr = new byte[16];
                        System.arraycopy(bArrDoFinal, i + 1, bArr, 0, 16);
                        byte[] bArr2 = new byte[16];
                        for (int i3 = 0; i3 < 16; i3++) {
                            bArr2[i3] = bArr[15 - i3];
                        }
                        byte[] bArrDecode2 = Base64.decode(strArrSplit[1], 0);
                        Cipher cipher3 = Cipher.getInstance("AES/CBC/PKCS5Padding");
                        cipher3.init(2, new SecretKeySpec(bArr, "AES"), new IvParameterSpec(bArr2));
                        jSONObject = new JSONObject(new String(cipher3.doFinal(bArrDecode2), StandardCharsets.UTF_8).trim());
                    }
                    if (jSONObject.optInt("code", 0) == 20000) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        return jSONObjectOptJSONObject == null ? jSONObject : jSONObjectOptJSONObject;
                    }
                    String strOptString = jSONObject.optString("message");
                    String strOptString2 = jSONObject.optString("msg");
                    if (TextUtils.isEmpty(strOptString)) {
                        strOptString = strOptString2 == null ? "" : strOptString2;
                    }
                    StringBuilder sb2 = new StringBuilder("接口请求未成功（code ");
                    sb2.append(jSONObject.optInt("code", 0));
                    throw new IllegalStateException(h.b(sb2, TextUtils.isEmpty(strOptString) ? "" : com.github.catvod.spider.merge.A.a.d("：", strOptString), "）"));
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    int i = 1;
                    try {
                        int i2 = Integer.parseInt(str2);
                        if (i2 > 0) {
                            i = i2;
                        }
                    } catch (Throwable unused) {
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("channel", str);
                    linkedHashMap.put("page", String.valueOf(i));
                    linkedHashMap.put("limit", String.valueOf(24));
                    if (map != null) {
                        String str3 = map.get("type");
                        String str4 = map.get("class");
                        if (TextUtils.isEmpty(str3)) {
                            str3 = str4 == null ? "" : str4;
                        }
                        linkedHashMap.put("type", str3);
                        linkedHashMap.put("area", map.get("area"));
                        linkedHashMap.put("year", map.get("year"));
                        String str5 = map.get("sort");
                        if (TextUtils.isEmpty(str5)) {
                            str5 = "default";
                        }
                        linkedHashMap.put("sort", str5);
                    }
                    return e("/pc/video/list", linkedHashMap, i);
                }

                /* JADX WARN: Code duplicated, block: B:24:0x009b  */
                public String detailContent(List<String> list) throws BadPaddingException, JSONException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    Iterator<String> it;
                    JSONArray jSONArray;
                    int i;
                    ArrayList arrayList;
                    String str;
                    ArrayList arrayList2 = new ArrayList();
                    if (list == null) {
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.z(arrayList2);
                        return cVar.toString();
                    }
                    Iterator<String> it2 = list.iterator();
                    while (it2.hasNext()) {
                        String next = it2.next();
                        if (next == null) {
                            next = "";
                        }
                        String strTrim = next.trim();
                        if (strTrim.matches("\\d+")) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("id", strTrim);
                            JSONObject jSONObjectB = b("/pc/video/detail", linkedHashMap);
                            com.github.catvod.spider.merge.p028c.e eVarL = l(jSONObjectB);
                            if (eVarL != null) {
                                eVarL.q(jSONObjectB.optString("year"));
                                eVarL.g(jSONObjectB.optString("area"));
                                eVarL.f(jSONObjectB.optString("actor"));
                                eVarL.i(jSONObjectB.optString("director"));
                                eVarL.h(jSONObjectB.optString("content"));
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList arrayList4 = new ArrayList();
                                JSONArray jSONArrayOptJSONArray = jSONObjectB.optJSONArray("parts");
                                int i2 = 0;
                                while (jSONArrayOptJSONArray != null && i2 < jSONArrayOptJSONArray.length()) {
                                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                                    if (jSONObjectOptJSONObject == null) {
                                        arrayList = arrayList2;
                                        it = it2;
                                        str = strTrim;
                                        jSONArray = jSONArrayOptJSONArray;
                                        i = i2;
                                    } else {
                                        String strOptString = jSONObjectOptJSONObject.optString("play");
                                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("part");
                                        if (TextUtils.isEmpty(strOptString) || jSONArrayOptJSONArray2 == null) {
                                            arrayList = arrayList2;
                                            it = it2;
                                            str = strTrim;
                                            jSONArray = jSONArrayOptJSONArray;
                                            i = i2;
                                        } else {
                                            it = it2;
                                            ArrayList arrayList5 = new ArrayList();
                                            jSONArray = jSONArrayOptJSONArray;
                                            int i3 = 0;
                                            while (true) {
                                                i = i2;
                                                arrayList = arrayList2;
                                                if (i3 >= jSONArrayOptJSONArray2.length()) {
                                                    break;
                                                }
                                                String strOptString2 = jSONArrayOptJSONArray2.optString(i3);
                                                if (strOptString2 == null) {
                                                    strOptString2 = "";
                                                }
                                                String strTrim2 = strOptString2.trim();
                                                if (!TextUtils.isEmpty(strTrim2)) {
                                                    JSONObject jSONObjectE = com.github.catvod.spider.merge.A.b.e("id", strTrim, "play", strOptString);
                                                    jSONObjectE.put("part", strTrim2);
                                                    String strEncodeToString = Base64.encodeToString(jSONObjectE.toString().getBytes(StandardCharsets.UTF_8), 11);
                                                    StringBuilder sb = new StringBuilder();
                                                    if (strTrim2 == null) {
                                                        strTrim2 = "";
                                                    }
                                                    sb.append(strTrim2.replaceAll("[$#]", " ").trim());
                                                    sb.append("$dmghg:");
                                                    sb.append(strEncodeToString);
                                                    arrayList5.add(sb.toString());
                                                }
                                                i3++;
                                                i2 = i;
                                                arrayList2 = arrayList;
                                                strTrim = strTrim;
                                            }
                                            str = strTrim;
                                            if (!arrayList5.isEmpty()) {
                                                String strOptString3 = jSONObjectOptJSONObject.optString("play_zh");
                                                if (!TextUtils.isEmpty(strOptString3)) {
                                                    strOptString = strOptString3;
                                                } else if (strOptString == null) {
                                                    strOptString = "";
                                                }
                                                if (strOptString == null) {
                                                    strOptString = "";
                                                }
                                                arrayList3.add(strOptString.replaceAll("[$#]", " ").trim());
                                                arrayList4.add(TextUtils.join("#", arrayList5));
                                            }
                                        }
                                    }
                                    i2 = i + 1;
                                    it2 = it;
                                    jSONArrayOptJSONArray = jSONArray;
                                    arrayList2 = arrayList;
                                    strTrim = str;
                                }
                                ArrayList arrayList6 = arrayList2;
                                Iterator<String> it3 = it2;
                                if (arrayList3.isEmpty()) {
                                    arrayList3.add("播放");
                                    arrayList4.add("");
                                }
                                eVarL.m(TextUtils.join("$$$", arrayList3));
                                eVarL.n(TextUtils.join("$$$", arrayList4));
                                arrayList2 = arrayList6;
                                arrayList2.add(eVarL);
                                it2 = it3;
                            }
                        }
                    }
                    com.github.catvod.spider.merge.p028c.c cVar2 = new com.github.catvod.spider.merge.p028c.c();
                    cVar2.z(arrayList2);
                    String string = cVar2.toString();
                    com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(string);
                    return string;
                }

                public final String e(String str, LinkedHashMap linkedHashMap, int i) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    JSONObject jSONObjectB = b(str, linkedHashMap);
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayOptJSONArray = jSONObjectB.optJSONArray("items");
                    for (int i2 = 0; jSONArrayOptJSONArray != null && i2 < jSONArrayOptJSONArray.length(); i2++) {
                        com.github.catvod.spider.merge.p028c.e eVarL = l(jSONArrayOptJSONArray.optJSONObject(i2));
                        if (eVarL != null) {
                            arrayList.add(eVarL);
                        }
                    }
                    int iMax = Math.max(0, jSONObjectB.optInt("total", 0));
                    return com.github.catvod.spider.merge.A.a.y(arrayList, i, Math.max(1, (iMax + 23) / 24), 24, iMax);
                }

                public final PrivateKey f() {
                    PrivateKey privateKey;
                    if (this.a != null) {
                        return this.a;
                    }
                    synchronized (this) {
                        try {
                            if (this.a == null) {
                                this.a = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode("MIIEuwIBADANBgkqhkiG9w0BAQEFAASCBKUwggShAgEAAoIBAQC9seBMLsLkNymxzsY8Nm0Pln2pBeiE5vl0O/K3YDGQWcw0VKxMWu+zD/mOQFAQ2jEWUck24P+byyK01ZPx4IYS206rAiOqFN8svTxpJ5B4fA62PWHjO3g5oamTMnlVLYxHjAFsBux336KZYYG+F3i2fGQSlK8x0WbwW7SiRYtSyzbzoaymxc9DlPS77DITMvtx972p8TZOWwCNmIBVrJWIKPie5UPSJMRBi4c6Kr458/Vvgizneu/JEUDI3uC9+3Ez04xqKjGp1YjLVwZA5sGsXqwlZthb41GTPOl7jPkUmLKc/4us5DPfq7mYNLHotKtjBS6gk9H2PxZvASvKsnkdAgMBAAECggEAEbJgfHr4T5Yd26qwr7lcH1Io0vXsJUnvB7r3/8eHmDHobRFhKZZqOkhJPc4eKhRQ9AYZQXdoIT6oNDqgnLYXi/bNtgJzFVDxKRlWY3D/d14LeVDsquhHZQkB6uuQijO/nIUhNNTIhr5kSu7fzb4e0tdz9o/McFdaxR2pEmJuhwCo5ohE/z1Oo+PC2OGiXRuVoBm4GWckBdPi1XyK/5nINmcEkXN1A0DnLzqlSMBSyqFWz3klQcKXK9KFoDjLL0kha1Uqyz5Yv5YD/tGeC7jDZrLmfSrJOXOFXaHZXXh5yfkLrahRkz5iXEP0PqgVpu4LGtVRQtnfbFkLkNMyxjDCeQKBgQDCpAd7ChDT4rbempyH9aUmKpF02Y9aLXLhcjUdyczqIKUBFPtuKo6waMemYYqwToHjuh5cl7ER9O45jTn1pAP/JN2F8pJ8NXCNBHkAH1bIgnJyb3LIxTfvb11KZehbpKcQt+wNQ+2wtFboTysn2W/3lgI84IP+nmnGmFbuqa5EEwKBgQD5frNAn1+8xdgGsdSC5JyKgqH7+bLyR5l1uQRmpMvUmQoU1DEUbnpBu2D1DaaFjCQ2WogLJQCtvkr/FC8eLk2AxxXs/gjtu3WqbZ1BR+Ho8LbU9017L/hkWla+rxDB2KujdNyXTL5WgehZl5LdFubTay7SQZBGT9uuDdGyuokUDwKBgBIXxUo+qUnI7U7L+Hj68JsXoeXGw3iSePdT8nQOainpVu0+0hBvjEwBsW1Z69ZvtctBZckdoKwWpH5dDmIzGNwCxUTKQ6ugHBI/tC+6ugpxdcoFahoXmxd6tqVPy8WZDJ6VOjARfGrMmLeHhG9z2uCc5SBbjmmAuDxptMsCotxZAoGBALiJiFgyCYP86g35lm/CXC7u9JUFWeBuKQmz8ZdiKQl0sMo7MJomJPNdfxeCIzsALwCs8ZccpWXdLGeDLF6sbNLlbkg+lagRUbTfIsNYQbYj5Xeb+4k0MAs57pNXtZNLiZh7JXYbY2Vk7NDnlc9F0zFpQ9ZsfCQliR0yR3plEmLtAn9G1h4VRqeBI3CA55Ho7Sb8CxwNN1RUh2JjJd8nzv1PABmz6/ya2oAzSfuhlpTl0dcsR54chj+MIh8xVHNitpEZRb8wosoDdZE5fn92zUk54C8qEq874ffnq5r6VPfTpr8PVONxDF4TK7YlQUGIoIlhuiT3/5qCKjQe+GSkICSf", 0)));
                            }
                            privateKey = this.a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return privateKey;
                }

                public String homeContent(boolean z) {
                    ArrayList<JSONObject> arrayList;
                    ArrayList arrayList2 = new ArrayList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    synchronized (this) {
                        if (this.b == null || this.c <= System.currentTimeMillis()) {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            linkedHashMap2.put("top-level", "true");
                            JSONObject jSONObjectB = b("/pc/channel", linkedHashMap2);
                            JSONArray jSONArrayOptJSONArray = jSONObjectB.optJSONArray("data");
                            if (jSONArrayOptJSONArray == null) {
                                jSONArrayOptJSONArray = jSONObjectB.optJSONArray("list");
                            }
                            if (jSONArrayOptJSONArray == null) {
                                throw new IllegalStateException("分类数据格式异常");
                            }
                            arrayList = new ArrayList();
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null) {
                                    arrayList.add(jSONObjectOptJSONObject);
                                }
                            }
                            this.b = arrayList;
                            this.c = System.currentTimeMillis() + 1800000;
                        } else {
                            arrayList = this.b;
                        }
                    }
                    for (JSONObject jSONObject : arrayList) {
                        String strOptString = jSONObject.optString("id");
                        String strOptString2 = jSONObject.optString("name");
                        if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                            arrayList2.add(new com.github.catvod.spider.merge.p028c.a(strOptString, strOptString2, null));
                            if (z) {
                                ArrayList arrayList3 = new ArrayList();
                                a(arrayList3, "type", "类型", jSONObject.optJSONArray("types"));
                                a(arrayList3, "area", "地区", jSONObject.optJSONArray("areas"));
                                a(arrayList3, "year", "年份", jSONObject.optJSONArray("years"));
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(new com.github.catvod.spider.merge.c.b.a("综合排序", "default"));
                                arrayList4.add(new com.github.catvod.spider.merge.c.b.a("最新上线", "addtime"));
                                arrayList4.add(new com.github.catvod.spider.merge.c.b.a("热度最高", "hits"));
                                arrayList4.add(new com.github.catvod.spider.merge.c.b.a("最好评", "gold"));
                                arrayList4.add(new com.github.catvod.spider.merge.c.b.a("最多播放", "weight"));
                                arrayList3.add(new com.github.catvod.spider.merge.p028c.b("sort", "排序", arrayList4));
                                linkedHashMap.put(strOptString, arrayList3);
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.q(arrayList2, new ArrayList(), linkedHashMap);
                }

                public String homeVideoContent() {
                    return "{}";
                }

                public void init(Context context, String str) {
                    f();
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0053  */
                public String playerContent$EasyParse(String str, String str2, List<String> list) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    JSONObject jSONObject;
                    String str3;
                    String str4;
                    JSONArray jSONArray;
                    ArrayList arrayList;
                    int i;
                    JSONObject jSONObject2;
                    ArrayList<String> arrayList2;
                    String str5;
                    ArrayList arrayList3;
                    String strReplace;
                    SecureRandom secureRandom;
                    com.github.catvod.spider.merge.p026a.a.V(str2);
                    try {
                        if (TextUtils.isEmpty(str2) || !str2.startsWith("dmghg:")) {
                            jSONObject = null;
                        } else {
                            jSONObject = new JSONObject(new String(Base64.decode(str2.substring(6), 11), StandardCharsets.UTF_8));
                            if (!jSONObject.optString("id").matches("\\d+") || TextUtils.isEmpty(jSONObject.optString("play")) || TextUtils.isEmpty(jSONObject.optString("part"))) {
                                jSONObject = null;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    if (jSONObject == null) {
                        return com.github.catvod.spider.merge.p028c.c.c("播放 ID 无效，请重新打开详情");
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("id", jSONObject.optString("id"));
                    linkedHashMap.put("play", jSONObject.optString("play"));
                    linkedHashMap.put("part", jSONObject.optString("part"));
                    JSONObject jSONObjectB = b("/pc/video/play", linkedHashMap);
                    String str6 = "data";
                    JSONArray jSONArrayOptJSONArray = jSONObjectB.optJSONArray("data");
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = jSONObjectB.optJSONArray("list");
                    }
                    String str7 = "此剧集暂无可用线路";
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                        return com.github.catvod.spider.merge.p028c.c.c("此剧集暂无可用线路");
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int i2 = 0;
                    while (i2 < jSONArrayOptJSONArray.length()) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                        if (jSONObjectOptJSONObject == null) {
                            str3 = str7;
                            str4 = str6;
                            jSONArray = jSONArrayOptJSONArray;
                            arrayList3 = arrayList4;
                            i = i2;
                        } else {
                            ArrayList arrayList5 = new ArrayList();
                            String strOptString = jSONObjectOptJSONObject.optString("parse");
                            String strOptString2 = jSONObjectOptJSONObject.optString("url");
                            if (strOptString2 == null) {
                                strOptString2 = "";
                            }
                            String strTrim = strOptString2.trim();
                            if (TextUtils.isEmpty(strOptString) || !strOptString.contains("wrap_md5_id")) {
                                str3 = str7;
                                str4 = str6;
                                jSONArray = jSONArrayOptJSONArray;
                                arrayList = arrayList4;
                                i = i2;
                                jSONObject2 = jSONObjectOptJSONObject;
                                arrayList2 = arrayList5;
                                str5 = "";
                                if (strTrim.startsWith("http://") || strTrim.startsWith("https://")) {
                                    arrayList2.add(strTrim);
                                }
                            } else {
                                if (!g.matcher(strTrim).matches()) {
                                    throw new IllegalStateException("尚不支持此线路的播放解析规则");
                                }
                                String strH = h(strOptString, "MD5_AES_KEY");
                                Charset charset = StandardCharsets.UTF_8;
                                byte[] bytes = strH.getBytes(charset);
                                byte[] bytes2 = h(strOptString, "MD5_AES_IV").getBytes(charset);
                                str3 = str7;
                                if (bytes.length != 16 || bytes2.length != 16) {
                                    throw new IllegalStateException("播放规则的 AES 参数无效");
                                }
                                String strG = g(strOptString, "API_AUTH_CONFIG");
                                String strG2 = g(strOptString, "API_HEADER_AUTH");
                                jSONArray = jSONArrayOptJSONArray;
                                i = i2;
                                StringBuilder sb = new StringBuilder("/");
                                arrayList = arrayList4;
                                sb.append(h(strG, "PATH").replaceAll("^/+|/+$", ""));
                                String string = sb.toString();
                                Locale locale = Locale.US;
                                str5 = "";
                                SecureRandom secureRandom2 = f;
                                jSONObject2 = jSONObjectOptJSONObject;
                                String str8 = String.format(locale, "%04d", Integer.valueOf(secureRandom2.nextInt(10000)));
                                if (strTrim.startsWith("new-")) {
                                    strTrim = strTrim.substring(4);
                                }
                                String string2 = new StringBuilder(strTrim.toLowerCase(Locale.ROOT)).reverse().toString();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(str8);
                                sb2.append(":");
                                sb2.append(string2);
                                sb2.append(":");
                                ArrayList arrayList6 = arrayList5;
                                sb2.append(new String(bytes, charset));
                                sb2.append(":");
                                sb2.append(new String(bytes2, charset));
                                String strSubstring = i(sb2.toString()).substring(0, 2);
                                StringBuilder sbA = k.a(str8, "-");
                                String str9 = str6;
                                SecureRandom secureRandom3 = secureRandom2;
                                sbA.append(string2.substring(0, 16));
                                sbA.append(strSubstring);
                                sbA.append(string2.substring(16));
                                byte[] bytes3 = sbA.toString().getBytes(charset);
                                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                                cipher.init(1, new SecretKeySpec(bytes, "AES"), new IvParameterSpec(bytes2));
                                String strEncodeToString = Base64.encodeToString(cipher.doFinal(bytes3), 2);
                                Matcher matcher = Pattern.compile("\\b" + Pattern.quote("EXPIRE") + "\\s*=\\s*(\\d+)").matcher(strG);
                                int i3 = 600;
                                if (matcher.find()) {
                                    try {
                                        int i4 = Integer.parseInt(matcher.group(1));
                                        if (i4 > 0) {
                                            i3 = i4;
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                                long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) + ((long) i3);
                                String strJ = j(16);
                                String strI = i(string + "-" + jCurrentTimeMillis + "-" + strJ + "-0-" + h(strG, "KEY"));
                                StringBuilder sb3 = new StringBuilder("sign=");
                                sb3.append(jCurrentTimeMillis);
                                sb3.append("-");
                                sb3.append(strJ);
                                String strB = h.b(sb3, "-0-", strI);
                                String strK = k(h(strG2, "KEY"), null, string, strEncodeToString, strB, i3);
                                String strK2 = k(h(strG2, "EXTRA_KEY"), Collections.singletonList(strK), string, strEncodeToString, strB, 0);
                                ArrayList arrayList7 = new ArrayList();
                                arrayList7.add(strK);
                                arrayList7.add(strK2);
                                String strK3 = k(h(strG2, "CHECK_KEY"), arrayList7, string, strEncodeToString, strB, 0);
                                String str10 = h(strOptString, "API_ENDPOINT") + d(strEncodeToString) + "&" + strB;
                                if (!str10.startsWith("http://") && !str10.startsWith("https://")) {
                                    throw new IllegalStateException("播放解析地址无效");
                                }
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                linkedHashMap2.put("Accept", "*/*");
                                linkedHashMap2.put("Connection", "keep-alive");
                                linkedHashMap2.put("User-Agent", "Mozilla/5.0");
                                linkedHashMap2.put(h(strG2, "HEADER"), strK);
                                linkedHashMap2.put(h(strG2, "EXTRA_HEADER"), strK2);
                                linkedHashMap2.put(h(strG2, "PROBE_HEADER"), h(strG2, "PROBE_KEY"));
                                linkedHashMap2.put(h(strG2, "CHECK_HEADER"), strK3);
                                JSONObject jSONObject3 = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(str10, linkedHashMap2));
                                if (jSONObject3.optInt("code", -1) != 0) {
                                    throw new IllegalStateException("上游未返回可播放的媒体地址");
                                }
                                str4 = str9;
                                JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject(str4);
                                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2 == null ? null : jSONObjectOptJSONObject2.optJSONArray("playAddr");
                                if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() == 0) {
                                    throw new IllegalStateException("上游未返回可播放的媒体地址");
                                }
                                ArrayList<JSONObject> arrayList8 = new ArrayList();
                                for (int i5 = 0; i5 < jSONArrayOptJSONArray2.length(); i5++) {
                                    JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i5);
                                    if (jSONObjectOptJSONObject3 != null) {
                                        arrayList8.add(jSONObjectOptJSONObject3);
                                    }
                                }
                                Collections.sort(arrayList8, Comparator.comparing(new s()));
                                for (JSONObject jSONObject4 : arrayList8) {
                                    if (!TextUtils.isEmpty(jSONObject4.optString("addr")) && !TextUtils.isEmpty(jSONObject4.optString("m3u8FileDomain"))) {
                                        String strC = c(bytes2, bytes, jSONObject4.optString("m3u8FileDomain"));
                                        String strA = com.github.catvod.spider.merge.A.b.a(strC, c(bytes2, bytes, jSONObject4.optString("addr")));
                                        if (strA.startsWith("http://") || strA.startsWith("https://")) {
                                            if (TextUtils.isEmpty(strC) || !strC.contains("anixx.r2")) {
                                                strReplace = strA.replace("play.ddmm.hzhcbkj.cn", "m3bkbfdm.hzhcbkj.cn").replace("new.ddmm.hzhcbkj.cn", "m3bkbfdm.hzhcbkj.cn").replace("bdmov.a.yximgs.com", "v4-kling.kechuangai.com").replace("hwmov6.a.yximgs.com", "v4-kling.kechuangai.com");
                                                if (strReplace.matches(".*v[123]-ad\\.video\\.yximgs\\.com.*")) {
                                                    secureRandom = secureRandom3;
                                                    strReplace = strReplace.replaceAll("v[123]-ad\\.video\\.yximgs\\.com", new String[]{"v1-ad.video.yximgs.com", "alimov2.a.yximgs.com", "v4-kling.kechuangai.com", "h2.static.yximgs.com"}[secureRandom.nextInt(4)]);
                                                } else {
                                                    secureRandom = secureRandom3;
                                                }
                                                if (strReplace.contains("sns-video-default.xhscdn.com")) {
                                                    strReplace = strReplace.replace("sns-video-default.xhscdn.com", new String[]{"sns-video-bd.xhscdn.com", "sns-video-hw.xhscdn.com", "sns-video-hs.xhscdn.com"}[secureRandom.nextInt(3)]);
                                                }
                                            } else {
                                                strReplace = "https://sns-music.xhscdn.com/104002e031m0qe7o84s0m6saf3o";
                                                secureRandom = secureRandom3;
                                            }
                                            arrayList6.add(strReplace);
                                            arrayList6 = arrayList6;
                                            secureRandom3 = secureRandom;
                                        }
                                    }
                                }
                                arrayList2 = arrayList6;
                                if (arrayList2.isEmpty()) {
                                    throw new IllegalStateException("上游未返回可播放的媒体地址");
                                }
                            }
                            String strOptString3 = jSONObject2.optString("res");
                            String strTrim2 = (strOptString3 == null ? str5 : strOptString3).replaceAll("[$#]", " ").trim();
                            if (TextUtils.isEmpty(strTrim2)) {
                                strTrim2 = "默认";
                            }
                            for (String str11 : arrayList2) {
                                ArrayList arrayList9 = arrayList;
                                arrayList9.add(strTrim2);
                                arrayList9.add(str11);
                            }
                            arrayList3 = arrayList;
                        }
                        i2 = i + 1;
                        str6 = str4;
                        arrayList4 = arrayList3;
                        str7 = str3;
                        jSONArrayOptJSONArray = jSONArray;
                    }
                    String str12 = str7;
                    ArrayList arrayList10 = arrayList4;
                    if (arrayList10.isEmpty()) {
                        return com.github.catvod.spider.merge.p028c.c.c(str12);
                    }
                    if (arrayList10.size() == 2) {
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.s((String) arrayList10.get(1));
                        cVar.m21o();
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(cVar.toString());
                    }
                    com.github.catvod.spider.merge.p028c.c cVar2 = new com.github.catvod.spider.merge.p028c.c();
                    cVar2.y(arrayList10);
                    cVar2.m21o();
                    return com.github.catvod.spider.merge.p026a.a.addDanmaku(cVar2.toString());
                }

                public String searchContent(String str, boolean z) {
                    return searchContent(str, z, "1");
                }

                public String searchContent(String str, boolean z, String str2) {
                    int i;
                    if (str == null) {
                        str = "";
                    }
                    String strTrim = str.trim();
                    try {
                        i = Integer.parseInt(str2);
                        if (i <= 0) {
                            i = 1;
                        }
                    } catch (Throwable unused) {
                    }
                    if (TextUtils.isEmpty(strTrim)) {
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.z(new ArrayList());
                        cVar.r(1, 1, 24, 0);
                        return cVar.toString();
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("key", strTrim);
                    linkedHashMap.put("page", String.valueOf(i));
                    linkedHashMap.put("limit", String.valueOf(24));
                    return e("/pc/video/search", linkedHashMap, i);
                }
            }
