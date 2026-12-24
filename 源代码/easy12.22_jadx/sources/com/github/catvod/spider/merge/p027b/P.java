            package com.github.catvod.spider.merge.p027b;

            import android.text.TextUtils;
            import android.util.Base64;
            import com.github.catvod.spider.Config;
            import com.github.catvod.spider.merge.p028c.c;
            import com.github.catvod.spider.merge.p028c.e;
            import com.github.catvod.spider.merge.p036k.b;
            import com.github.catvod.spider.merge.p038m.I;
            import com.github.catvod.spider.merge.p038m.l;
            import java.nio.charset.Charset;
            import java.nio.charset.StandardCharsets;
            import java.security.InvalidAlgorithmParameterException;
            import java.security.InvalidKeyException;
            import java.security.NoSuchAlgorithmException;
            import java.security.SecureRandom;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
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
            public class P {
                private static String vodname;

                private static final class a {
                    static volatile P a = new P();
                }

                P() {
                }

                public static P a() {
                    return a.a;
                }

                private static Map<String, String> f() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Content-Type", "application/json;charset=UTF-8");
                    map.put("Referer", "https://yun.139.com/");
                    map.put("x-deviceinfo", "||3|12.27.0|chrome|131.0.0.0|1||windows 10|546X902|zh-CN|||");
                    map.put("hcy-cool-flag", "1");
                    map.put("authorization", "");
                    return map;
                }

                public static List<String[]> fetchJsonData(String str, String str2) throws JSONException {
                    ArrayList arrayList = new ArrayList();
                    j(str, str2, "", 0, "", arrayList);
                    return arrayList;
                }

                private static String g(Object obj) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    byte[] bArrDoFinal;
                    SecretKeySpec secretKeySpec = new SecretKeySpec("PVGDwmcvfs1uV3d1".getBytes(StandardCharsets.UTF_8), "AES");
                    byte[] bArr = new byte[16];
                    new SecureRandom().nextBytes(bArr);
                    IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
                    cipher.init(1, secretKeySpec, ivParameterSpec);
                    if (obj instanceof String) {
                        bArrDoFinal = cipher.doFinal(((String) obj).getBytes(StandardCharsets.UTF_8));
                    } else {
                        if (!(obj instanceof Object)) {
                            throw new IllegalArgumentException("Unsupported data type");
                        }
                        bArrDoFinal = cipher.doFinal(new String(Base64.encode(obj.toString().getBytes(StandardCharsets.UTF_8), 0)).getBytes(StandardCharsets.UTF_8));
                    }
                    byte[] bArr2 = new byte[bArrDoFinal.length + 16];
                    System.arraycopy(bArr, 0, bArr2, 0, 16);
                    System.arraycopy(bArrDoFinal, 0, bArr2, 16, bArrDoFinal.length);
                    return Base64.encodeToString(bArr2, 0);
                }

                private static Map<String, String> i() {
                    return h.c("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36", "Referer", "https://yun.139.com/");
                }

                private static void j(String str, String str2, String str3, int i, String str4, List<String[]> list) throws JSONException {
                    String str5;
                    StringBuilder sbA = k.a("{\"getOutLinkInfoReq\":{\"account\":\"\",\"linkID\":\"", str2);
                    if (i == 0) {
                        sbA.append("\",\"passwd\":\"\",\"caSrt\":1,\"coSrt\":1,\"srtDr\":0,\"bNum\":1,\"pCaID\":\"root\",\"eNum\":200}}");
                    } else {
                        sbA.append("\",\"passwd\":\"\",\"caSrt\":1,\"coSrt\":1,\"srtDr\":0,\"bNum\":1,\"pCaID\":\"");
                        sbA.append(str4);
                        sbA.append("\",\"eNum\":200}}");
                    }
                    String strA = b.f(str, g(sbA.toString()).replaceAll("[\\r\\n]", ""), f()).a();
                    if (strA == null) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(k(strA, "PVGDwmcvfs1uV3d1"));
                    JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                    if (jSONObject2.has("coLst") && !jSONObject2.isNull("coLst")) {
                        JSONArray jSONArray = jSONObject2.getJSONArray("coLst");
                        int i2 = 0;
                        while (true) {
                            int i3 = i2;
                            if (i3 >= jSONArray.length()) {
                                break;
                            }
                            JSONObject jSONObject3 = jSONArray.getJSONObject(i3);
                            String string = jSONObject3.getString("path");
                            String string2 = jSONObject3.getString("coName");
                            String string3 = jSONObject3.getString("coID");
                            long j = jSONObject3.getLong("coSize");
                            if (I.m27i(string2)) {
                                String strA2 = h.a(str2, "+", string, "+", string3);
                                if (j >= 1073741824) {
                                    double d = 1073741824L;
                                    double d2 = j;
                                    Double.isNaN(d2);
                                    Double.isNaN(d);
                                    str5 = String.format("%.2f GB", Double.valueOf(d2 / d));
                                } else {
                                    double d3 = 1048576L;
                                    double d4 = j;
                                    Double.isNaN(d4);
                                    Double.isNaN(d3);
                                    str5 = String.format("%.2f MB", Double.valueOf(d4 / d3));
                                }
                                StringBuilder sbA2 = com.github.catvod.spider.merge.p026a.a.a("");
                                if (!str3.isEmpty()) {
                                    sbA2.append("[");
                                    sbA2.append(str3);
                                    sbA2.append("]");
                                }
                                sbA2.append(string2);
                                sbA2.append("[");
                                sbA2.append(str5);
                                sbA2.append("]");
                                list.add(new String[]{strA2, sbA2.toString()});
                            }
                            i2 = i3 + 1;
                        }
                    }
                    JSONObject jSONObject4 = jSONObject.getJSONObject("data");
                    if (!jSONObject4.has("caLst") || jSONObject4.isNull("caLst")) {
                        return;
                    }
                    JSONArray jSONArray2 = jSONObject4.getJSONArray("caLst");
                    int i4 = 0;
                    while (true) {
                        int i5 = i4;
                        if (i5 >= jSONArray2.length()) {
                            return;
                        }
                        JSONObject jSONObject5 = jSONArray2.getJSONObject(i5);
                        j(str, str2, jSONObject5.getString("caName"), 1, jSONObject5.getString("path"), list);
                        i4 = i5 + 1;
                    }
                }

                private static String k(String str, String str2) throws Exception {
                    Charset charset = StandardCharsets.UTF_8;
                    byte[] bArrDecode = Base64.decode(str, 0);
                    int length = bArrDecode.length - 16;
                    byte[] bArr = new byte[16];
                    System.arraycopy(bArrDecode, 0, bArr, 0, 16);
                    byte[] bArr2 = new byte[length];
                    System.arraycopy(bArrDecode, 16, bArr2, 0, length);
                    SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(charset), "AES");
                    IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
                    cipher.init(2, secretKeySpec, ivParameterSpec);
                    return new String(cipher.doFinal(bArr2), charset);
                }

                private static JSONObject makeApiRequest(String str, String str2) throws Exception {
                    return new JSONObject(b.f(str, str2, i()).a());
                }

                /* JADX WARN: Code duplicated, block: B:11:0x0055  */
                /* JADX WARN: Code duplicated, block: B:17:0x006f  */
                /* JADX WARN: Code duplicated, block: B:19:0x0078  */
                /* JADX WARN: Code duplicated, block: B:22:0x0082  */
                /* JADX WARN: Code duplicated, block: B:23:0x0085  */
                public e a(String str, String str2) throws JSONException {
                    JSONArray jSONArrayOptJSONArray;
                    JSONObject jSONObjectOptJSONObject;
                    String strOptString;
                    int iLastIndexOf;
                    String strSubstring;
                    JSONObject jSONObjectOptJSONObject2;
                    JSONObject jSONObject = new JSONObject(k(b.f("https://share-kd-njs.yun.139.com/yun-share/richlifeApp/devapp/IOutLink/getOutLinkInfoV6", g(u.a("{\"getOutLinkInfoReq\":{\"account\":\"\",\"linkID\":\"", str, "\",\"passwd\":\"\",\"caSrt\":0,\"coSrt\":0,\"srtDr\":1,\"bNum\":1,\"pCaID\":\"root\",\"eNum\":200}}")).replaceAll("[\\r\\n]", ""), f()).a(), "PVGDwmcvfs1uV3d1"));
                    JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject3 != null) {
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("caLst");
                        if (jSONArrayOptJSONArray2 == null || (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(0)) == null) {
                            jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("coLst");
                            if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                                strOptString = jSONObjectOptJSONObject.optString("coName");
                                if (!strOptString.isEmpty()) {
                                    iLastIndexOf = strOptString.lastIndexOf(46);
                                    if (iLastIndexOf != -1) {
                                        strSubstring = strOptString.substring(0, iLastIndexOf);
                                    } else {
                                        strSubstring = strOptString.substring(0, iLastIndexOf);
                                    }
                                    if (!strSubstring.isEmpty()) {
                                        vodname = strSubstring;
                                    }
                                }
                            }
                        } else {
                            String strOptString2 = jSONObjectOptJSONObject2.optString("caName");
                            if (strOptString2.isEmpty()) {
                                jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("coLst");
                                if (jSONArrayOptJSONArray != null) {
                                    strOptString = jSONObjectOptJSONObject.optString("coName");
                                    if (!strOptString.isEmpty()) {
                                        iLastIndexOf = strOptString.lastIndexOf(46);
                                        if (iLastIndexOf != -1) {
                                            strSubstring = strOptString.substring(0, iLastIndexOf);
                                        } else {
                                            strSubstring = strOptString.substring(0, iLastIndexOf);
                                        }
                                        if (!strSubstring.isEmpty()) {
                                            vodname = strSubstring;
                                        }
                                    }
                                }
                            } else {
                                vodname = strOptString2;
                            }
                        }
                    }
                    if (jSONObject.optInt("resultCode") != 0) {
                        return new e();
                    }
                    List<String[]> listFetchJsonData = fetchJsonData("https://share-kd-njs.yun.139.com/yun-share/richlifeApp/devapp/IOutLink/getOutLinkInfoV6", str);
                    e eVar = new e();
                    if (listFetchJsonData.isEmpty()) {
                        return eVar;
                    }
                    if (TextUtils.isEmpty(vodname)) {
                        return new e();
                    }
                    ArrayList arrayList = new ArrayList();
                    for (String[] strArr : listFetchJsonData) {
                        arrayList.add(strArr[1] + "$" + strArr[1] + "__" + strArr[0]);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    String strJoin = TextUtils.join("#", arrayList);
                    for (int i = 0; i < 1; i++) {
                        arrayList2.add(strJoin);
                    }
                    eVar.n(TextUtils.join("$$$", arrayList2));
                    eVar.m(TextUtils.join("$$$", Config.getMobileOptions()));
                    eVar.k(vodname);
                    eVar.l("https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/D9nT/1200X800/139.jpg/webp");
                    return eVar;
                }

                public String q(String[] strArr) throws JSONException {
                    if (strArr == null || strArr.length < 3) {
                        return "";
                    }
                    String str = strArr[0];
                    if (str.contains("__")) {
                        String[] strArrSplit = str.split("__");
                        l.c("danmuvodindex", strArrSplit[0]);
                        str = strArrSplit[1];
                    }
                    String str2 = strArr[1];
                    String string = makeApiRequest("https://share-kd-njs.yun.139.com/yun-share/richlifeApp/devapp/IOutLink/getContentInfoFromOutLink", "{\"getContentInfoFromOutLinkReq\":{\"contentId\":\"" + strArr[2] + "\",\"linkID\":\"" + str + "\",\"account\":\"\"},\"commonAccountInfo\":{\"account\":\"\",\"accountType\":1}}").getJSONObject("data").getJSONObject("contentInfo").getString("presentURL");
                    int iIndexOf = string.indexOf("playlist.m3u8");
                    if (iIndexOf >= 0) {
                        string = string.substring(0, iIndexOf);
                    }
                    String str3 = string;
                    String[] strArrSplit2 = b.l(string, i()).split("\n");
                    ArrayList arrayList = new ArrayList();
                    String[] strArr2 = {"2160", "1080", "720", "480"};
                    int length = strArr2.length;
                    for (int i = 0; i < length; i++) {
                        String str4 = strArr2[i] + "/index.m3u8";
                        int length2 = strArrSplit2.length;
                        String str5 = "";
                        for (int i2 = 0; i2 < length2; i2++) {
                            if (strArrSplit2[i2].contains(str4)) {
                                str5 = strArrSplit2[i2];
                                break;
                            }
                        }
                        if (!TextUtils.isEmpty(str5)) {
                            arrayList.add(strArr2[i]);
                            arrayList.add(str3 + str5);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return "";
                    }
                    c cVarV = new c().v(arrayList);
                    cVarV.e(i());
                    return cVarV.toString();
                }
            }
