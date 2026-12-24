            package com.github.catvod.spider;

            import android.content.Context;
            import android.content.SharedPreferences;
            import android.text.TextUtils;
            import android.util.Base64;
            import com.github.catvod.crawler.Spider;
            import java.io.ByteArrayOutputStream;
            import java.io.InputStream;
            import java.net.HttpURLConnection;
            import java.net.URL;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import java.util.UUID;
            import java.util.zip.GZIPInputStream;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class AppMN extends Spider {
                private static final String[] i = {"1", "2", "3", "4", "20", "21", "22", "23"};
                private static final String[] j = {"电影", "连续剧", "综艺", "动漫", "短剧", "少儿", "漫剧", "纪录片"};
                private static final LinkedHashMap<String, Integer> k = new LinkedHashMap<>();
                private static final LinkedHashMap<String, List<String>> l = new LinkedHashMap<>();
                private static final LinkedHashMap<String, String[]> m = new LinkedHashMap<>();
                private SharedPreferences a;
                private String b = "http://43.248.128.122:578";
                private String c = "";
                private String d = "";
                private long e = 0;
                private int f = 20;
                private int g = 1;
                private int h = 1;

                private JSONObject a(String str, String str2, Map<String, String> map) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("type_id", str);
                    linkedHashMap.put("page", str2);
                    linkedHashMap.put("page_size", String.valueOf(this.f));
                    if (map != null) {
                        String[] strArr = {"sort", "area", "year", "lang", "class"};
                        for (int i2 = 0; i2 < 5; i2++) {
                            String str3 = strArr[i2];
                            String str4 = map.get(str3);
                            if (!TextUtils.isEmpty(str4) && !"全部".equals(str4)) {
                                linkedHashMap.put(str3, str4);
                            }
                        }
                    }
                    JSONObject jSONObjectOptJSONObject = new JSONObject(d("/api/v1/category/videos", linkedHashMap, f(null))).optJSONObject("data");
                    return jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
                }

                private synchronized boolean b(boolean z) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (!z && !TextUtils.isEmpty(this.d) && jCurrentTimeMillis < this.e) {
                        return true;
                    }
                    this.d = "";
                    this.e = 0L;
                    try {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(h("/api/v1/security/init", String.format("{\"platform\":\"android\",\"version\":\"1.0.13\",\"device_id\":\"%s\",\"client_pub\":\"%s\",\"device_brand\":\"Xiaomi\",\"device_manufacturer\":\"Xiaomi\",\"device_model\":\"MI 8\",\"sig_src\":\"java\",\"so_version\":13}", this.c, "BKoFI/euhNNGp/2y5LJqWrIY5B7pdTG9Py/guJivmOLyQ7Dm6lJg8Fkpg5K7ePjCt7AQD1BUO3HEWKJD7tV9DDc="), f(null))).optJSONObject("data");
                        if (jSONObjectOptJSONObject == null) {
                            return false;
                        }
                        String strOptString = jSONObjectOptJSONObject.optString("session_id", "");
                        if (TextUtils.isEmpty(strOptString)) {
                            return false;
                        }
                        this.d = strOptString;
                        this.e = (((long) Math.max(60, jSONObjectOptJSONObject.optInt("expires_in", 600) - 30)) * 1000) + jCurrentTimeMillis;
                        return true;
                    } catch (Exception unused) {
                        return false;
                    }
                }

                private static JSONObject c(String str, String str2, String[][] strArr) {
                    JSONArray jSONArray = new JSONArray();
                    for (String[] strArr2 : strArr) {
                        try {
                            jSONArray.put(new JSONObject().put("n", strArr2[1]).put("v", strArr2[0]));
                        } catch (Exception unused) {
                        }
                    }
                    try {
                        return new JSONObject().put("key", str).put("name", str2).put("value", jSONArray);
                    } catch (Exception unused2) {
                        return new JSONObject();
                    }
                }

                private String d(String str, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
                    String strEncode;
                    StringBuilder sb = new StringBuilder(this.b);
                    sb.append(str);
                    if (!linkedHashMap.isEmpty()) {
                        sb.append(str.contains("?") ? '&' : '?');
                        boolean z = true;
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            if (entry.getValue() != null) {
                                if (!z) {
                                    sb.append('&');
                                }
                                String str2 = (String) entry.getKey();
                                String strEncode2 = "";
                                if (str2 == null) {
                                    str2 = "";
                                }
                                try {
                                    strEncode = URLEncoder.encode(str2, "UTF-8");
                                } catch (Exception unused) {
                                    strEncode = "";
                                }
                                sb.append(strEncode);
                                sb.append('=');
                                String str3 = (String) entry.getValue();
                                if (str3 == null) {
                                    str3 = "";
                                }
                                try {
                                    strEncode2 = URLEncoder.encode(str3, "UTF-8");
                                } catch (Exception unused2) {
                                }
                                sb.append(strEncode2);
                                z = false;
                            }
                        }
                    }
                    return e(sb.toString(), null, linkedHashMap2);
                }

                private static String e(String str, String str2, LinkedHashMap linkedHashMap) throws Throwable {
                    Throwable th;
                    HttpURLConnection httpURLConnection;
                    try {
                        httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                        try {
                            httpURLConnection.setConnectTimeout(15000);
                            httpURLConnection.setReadTimeout(20000);
                            httpURLConnection.setInstanceFollowRedirects(true);
                            httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                            }
                            if (str2 != null) {
                                httpURLConnection.setRequestMethod("POST");
                                httpURLConnection.setDoOutput(true);
                                byte[] bytes = str2.getBytes("UTF-8");
                                httpURLConnection.setRequestProperty("Content-Length", String.valueOf(bytes.length));
                                httpURLConnection.getOutputStream().write(bytes);
                            }
                            InputStream errorStream = httpURLConnection.getResponseCode() >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                            if (errorStream == null) {
                                httpURLConnection.disconnect();
                                return "";
                            }
                            String contentEncoding = httpURLConnection.getContentEncoding();
                            if (contentEncoding != null && contentEncoding.toLowerCase().contains("gzip")) {
                                errorStream = new GZIPInputStream(errorStream);
                            }
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                byte[] bArr = new byte[8192];
                                while (true) {
                                    int i2 = errorStream.read(bArr);
                                    if (i2 == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i2);
                                }
                                String str3 = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                                try {
                                    errorStream.close();
                                } catch (Exception unused) {
                                }
                                httpURLConnection.disconnect();
                                return str3;
                            } catch (Throwable th2) {
                                try {
                                    errorStream.close();
                                } catch (Exception unused2) {
                                }
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        httpURLConnection = null;
                    }
                }

                private LinkedHashMap f(String str) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("User-Agent", "okhttp/4.12.0");
                    if (!TextUtils.isEmpty(this.c)) {
                        linkedHashMap.put("X-Device-Id", this.c);
                    }
                    if (!TextUtils.isEmpty(str)) {
                        linkedHashMap.put("X-Session-Id", str);
                    }
                    return linkedHashMap;
                }

                private String g() {
                    String strSubstring = UUID.randomUUID().toString().replace("-", "").substring(0, 16);
                    SharedPreferences sharedPreferences = this.a;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString("device_id", strSubstring).apply();
                    }
                    return strSubstring;
                }

                private String h(String str, String str2, LinkedHashMap linkedHashMap) {
                    linkedHashMap.put("Content-Type", "application/json");
                    try {
                        String str3 = this.b + str;
                        if (str2 == null) {
                            str2 = "";
                        }
                        return e(str3, str2, linkedHashMap);
                    } catch (Exception unused) {
                        return "";
                    }
                }

                private static void i(String str, String str2) {
                    long jMin;
                    LinkedHashMap<String, String[]> linkedHashMap = m;
                    if (linkedHashMap.size() >= 400) {
                        linkedHashMap.clear();
                    }
                    String[] strArr = new String[2];
                    strArr[0] = str2;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j2 = 600;
                    try {
                        int iIndexOf = str2.indexOf(63);
                        if (iIndexOf >= 0) {
                            for (String str3 : str2.substring(iIndexOf + 1).split("&")) {
                                int iIndexOf2 = str3.indexOf(61);
                                if (iIndexOf2 > 0) {
                                    String strSubstring = str3.substring(0, iIndexOf2);
                                    String strSubstring2 = str3.substring(iIndexOf2 + 1);
                                    if ("auth_key".equals(strSubstring)) {
                                        long j3 = Long.parseLong(strSubstring2.split("-")[0]);
                                        long jCurrentTimeMillis2 = System.currentTimeMillis() / 1000;
                                        if (j3 > jCurrentTimeMillis2) {
                                            jMin = Math.min((j3 - jCurrentTimeMillis2) - 60, 43200L);
                                            j2 = jMin;
                                        }
                                    } else if ("X-Amz-Expires".equalsIgnoreCase(strSubstring)) {
                                        jMin = Math.min(Long.parseLong(strSubstring2) - 120, 43200L);
                                        j2 = jMin;
                                    }
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                    long jMax = Math.max(120L, j2);
                    Long.signum(jMax);
                    strArr[1] = String.valueOf((jMax * 1000) + jCurrentTimeMillis);
                    linkedHashMap.put(str, strArr);
                }

                /* JADX WARN: Code duplicated, block: B:41:0x0101 A[Catch: Exception -> 0x0121, TryCatch #0 {Exception -> 0x0121, blocks: (B:14:0x0037, B:15:0x004f, B:17:0x0057, B:18:0x0069, B:21:0x0080, B:23:0x009e, B:26:0x00a6, B:28:0x00ae, B:29:0x00b8, B:36:0x00d9, B:38:0x00e8, B:39:0x00ec, B:41:0x0101, B:43:0x0110, B:46:0x0115, B:48:0x011d, B:30:0x00c0, B:32:0x00c6, B:33:0x00cb, B:35:0x00d3, B:37:0x00dd), top: B:52:0x0037 }] */
                /* JADX WARN: Code duplicated, block: B:43:0x0110 A[Catch: Exception -> 0x0121, TryCatch #0 {Exception -> 0x0121, blocks: (B:14:0x0037, B:15:0x004f, B:17:0x0057, B:18:0x0069, B:21:0x0080, B:23:0x009e, B:26:0x00a6, B:28:0x00ae, B:29:0x00b8, B:36:0x00d9, B:38:0x00e8, B:39:0x00ec, B:41:0x0101, B:43:0x0110, B:46:0x0115, B:48:0x011d, B:30:0x00c0, B:32:0x00c6, B:33:0x00cb, B:35:0x00d3, B:37:0x00dd), top: B:52:0x0037 }] */
                /* JADX WARN: Code duplicated, block: B:45:0x0114 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:46:0x0115 A[Catch: Exception -> 0x0121, TryCatch #0 {Exception -> 0x0121, blocks: (B:14:0x0037, B:15:0x004f, B:17:0x0057, B:18:0x0069, B:21:0x0080, B:23:0x009e, B:26:0x00a6, B:28:0x00ae, B:29:0x00b8, B:36:0x00d9, B:38:0x00e8, B:39:0x00ec, B:41:0x0101, B:43:0x0110, B:46:0x0115, B:48:0x011d, B:30:0x00c0, B:32:0x00c6, B:33:0x00cb, B:35:0x00d3, B:37:0x00dd), top: B:52:0x0037 }] */
                /* JADX WARN: Code duplicated, block: B:48:0x011d A[Catch: Exception -> 0x0121, TRY_LEAVE, TryCatch #0 {Exception -> 0x0121, blocks: (B:14:0x0037, B:15:0x004f, B:17:0x0057, B:18:0x0069, B:21:0x0080, B:23:0x009e, B:26:0x00a6, B:28:0x00ae, B:29:0x00b8, B:36:0x00d9, B:38:0x00e8, B:39:0x00ec, B:41:0x0101, B:43:0x0110, B:46:0x0115, B:48:0x011d, B:30:0x00c0, B:32:0x00c6, B:33:0x00cb, B:35:0x00d3, B:37:0x00dd), top: B:52:0x0037 }] */
                private String j(String str) {
                    StringBuilder sb;
                    String strReplace;
                    String strTrim;
                    String strOptString;
                    if (TextUtils.isEmpty(str)) {
                        return "";
                    }
                    String[] strArr = m.get(str);
                    if (strArr != null && Long.parseLong(strArr[1]) > System.currentTimeMillis()) {
                        return strArr[0];
                    }
                    String strK = k(str, true);
                    if (TextUtils.isEmpty(strK)) {
                        return "";
                    }
                    try {
                        String strReplace2 = strK.split("\\.")[0].replace('-', '+').replace('_', '/');
                        while (strReplace2.length() % 4 != 0) {
                            strReplace2 = strReplace2 + "=";
                        }
                        JSONObject jSONObjectOptJSONObject = new JSONObject(new String(Base64.decode(strReplace2, 0), "UTF-8")).optJSONObject("data");
                        if (jSONObjectOptJSONObject == null) {
                            return "";
                        }
                        String strReplace3 = jSONObjectOptJSONObject.optString("parse_api", "").replace("\\u00026", "&").replace("\u0002", "");
                        String strOptString2 = jSONObjectOptJSONObject.optString("url", "");
                        if (!TextUtils.isEmpty(strReplace3) && !TextUtils.isEmpty(strOptString2)) {
                            if (strReplace3.startsWith("/")) {
                                sb = new StringBuilder();
                                sb.append(this.b);
                            } else {
                                if (strReplace3.contains("{md5}")) {
                                    strReplace = strReplace3.replace("{md5}", strOptString2);
                                } else {
                                    if (strReplace3.contains("url=")) {
                                        sb = new StringBuilder();
                                    } else {
                                        sb = new StringBuilder();
                                        sb.append(strReplace3);
                                        sb.append(strOptString2);
                                    }
                                    strReplace = sb.toString();
                                }
                                strTrim = e(strReplace, null, f(null)).trim();
                                if (strTrim.startsWith("{")) {
                                    strOptString = new JSONObject(strTrim).optString("url", "");
                                    if (!TextUtils.isEmpty(strOptString)) {
                                        return "";
                                    }
                                    i(str, strOptString);
                                    return strOptString;
                                }
                                if (strTrim.startsWith("http")) {
                                    i(str, strTrim);
                                    return strTrim;
                                }
                            }
                            sb.append(strReplace3);
                            sb.append(URLEncoder.encode(strOptString2, "UTF-8"));
                            strReplace = sb.toString();
                            strTrim = e(strReplace, null, f(null)).trim();
                            if (strTrim.startsWith("{")) {
                                strOptString = new JSONObject(strTrim).optString("url", "");
                                if (!TextUtils.isEmpty(strOptString)) {
                                    return "";
                                }
                                i(str, strOptString);
                                return strOptString;
                            }
                            if (strTrim.startsWith("http")) {
                                i(str, strTrim);
                                return strTrim;
                            }
                        }
                        return "";
                    } catch (Exception unused) {
                    }
                }

                private String k(String str, boolean z) {
                    try {
                        JSONObject jSONObject = new JSONObject(h("/api/v1/vod/ticket", com.github.catvod.spider.merge.A.a.j("{\"token\":\"", str, "\"}"), f(this.d)));
                        if (jSONObject.optInt("code", 0) == 1) {
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                            return jSONObjectOptJSONObject == null ? "" : jSONObjectOptJSONObject.optString("ticket", "");
                        }
                        if (z && jSONObject.optInt("code", 0) == 4805 && this.h == 1 && this.g == 1) {
                            this.c = g();
                            this.d = "";
                            this.e = 0L;
                            if (b(true)) {
                                return k(str, false);
                            }
                        }
                        return "";
                    } catch (Exception unused) {
                    }
                }

                private static JSONArray l(JSONArray jSONArray) {
                    JSONArray jSONArray2 = new JSONArray();
                    if (jSONArray == null) {
                        return jSONArray2;
                    }
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                        if (jSONObjectOptJSONObject != null) {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("vod_id", jSONObjectOptJSONObject.optString("vod_id", ""));
                                jSONObject.put("vod_name", jSONObjectOptJSONObject.optString("vod_name", ""));
                                jSONObject.put("vod_pic", jSONObjectOptJSONObject.optString("vod_pic", ""));
                                jSONObject.put("vod_remarks", jSONObjectOptJSONObject.optString("vod_remarks", ""));
                                jSONObject.put("vod_year", jSONObjectOptJSONObject.optString("vod_year", ""));
                                jSONObject.put("vod_area", jSONObjectOptJSONObject.optString("vod_area", ""));
                                jSONObject.put("vod_actor", jSONObjectOptJSONObject.optString("vod_actor", ""));
                                String strOptString = jSONObjectOptJSONObject.optString("type_name", "");
                                if (TextUtils.isEmpty(strOptString)) {
                                    strOptString = jSONObjectOptJSONObject.optString("vod_class", "");
                                }
                                jSONObject.put("type_name", strOptString);
                                jSONArray2.put(jSONObject);
                            } catch (Exception unused) {
                            }
                        }
                    }
                    return jSONArray2;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException {
                    b(false);
                    int iMax = 1;
                    try {
                        iMax = Math.max(1, Integer.parseInt(str2));
                    } catch (Exception unused) {
                    }
                    JSONObject jSONObjectA = a(str, String.valueOf(iMax), map);
                    JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject("pagination");
                    int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("total", 0) : 0;
                    int iMax2 = jSONObjectOptJSONObject == null ? iMax : Math.max(iMax, jSONObjectOptJSONObject.optInt("total_pages", iMax));
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("page", iMax);
                    jSONObject.put("pagecount", iMax2);
                    jSONObject.put("limit", this.f);
                    jSONObject.put("total", iOptInt);
                    jSONObject.put("list", l(jSONObjectA.optJSONArray("videos")));
                    return jSONObject.toString();
                }

                public String detailContent(List<String> list) throws JSONException {
                    String str;
                    JSONObject jSONObject;
                    JSONArray jSONArray;
                    String str2;
                    JSONArray jSONArray2;
                    String[] strArr;
                    int i2;
                    String str3;
                    String str4 = "list";
                    if (list == null || list.isEmpty()) {
                        str = "list";
                        jSONObject = new JSONObject();
                        jSONArray = new JSONArray();
                    } else {
                        b(false);
                        String str5 = list.get(0).split(",")[0];
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("id", str5);
                        JSONObject jSONObjectOptJSONObject = new JSONObject(d("/api/v1/video/detail", linkedHashMap, f(null))).optJSONObject("data");
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("vod_info") : null;
                        if (jSONObjectOptJSONObject2 == null) {
                            return new JSONObject().put("list", new JSONArray()).toString();
                        }
                        LinkedHashMap<String, Integer> linkedHashMap2 = k;
                        linkedHashMap2.clear();
                        LinkedHashMap<String, List<String>> linkedHashMap3 = l;
                        linkedHashMap3.clear();
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = new StringBuilder();
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("vod_url_with_player");
                        int i3 = 0;
                        while (jSONArrayOptJSONArray != null && i3 < jSONArrayOptJSONArray.length()) {
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i3);
                            if (jSONObjectOptJSONObject3 == null) {
                                str2 = str4;
                                jSONArray2 = jSONArrayOptJSONArray;
                            } else {
                                String strOptString = jSONObjectOptJSONObject3.optString("code", "");
                                String strOptString2 = jSONObjectOptJSONObject3.optString("name", "");
                                if (TextUtils.isEmpty(strOptString2)) {
                                    strOptString2 = strOptString;
                                }
                                ArrayList arrayList = new ArrayList();
                                StringBuilder sb3 = new StringBuilder();
                                String[] strArrSplit = jSONObjectOptJSONObject3.optString("url", "").split("#");
                                int length = strArrSplit.length;
                                int i4 = 0;
                                while (i4 < length) {
                                    JSONArray jSONArray3 = jSONArrayOptJSONArray;
                                    String str6 = strArrSplit[i4];
                                    if (TextUtils.isEmpty(str6)) {
                                        strArr = strArrSplit;
                                        str3 = str4;
                                        i2 = length;
                                    } else {
                                        strArr = strArrSplit;
                                        i2 = length;
                                        int iIndexOf = str6.indexOf(36);
                                        str3 = str4;
                                        if (iIndexOf > 0) {
                                            String strSubstring = str6.substring(0, iIndexOf);
                                            String strSubstring2 = str6.substring(iIndexOf + 1);
                                            if (!TextUtils.isEmpty(strSubstring) && !TextUtils.isEmpty(strSubstring2)) {
                                                if (sb3.length() > 0) {
                                                    sb3.append('#');
                                                }
                                                sb3.append(strSubstring);
                                                sb3.append('$');
                                                sb3.append(strOptString);
                                                sb3.append('|');
                                                sb3.append(strSubstring2);
                                                linkedHashMap2.put(strSubstring2, Integer.valueOf(arrayList.size()));
                                                arrayList.add(strSubstring2);
                                            }
                                        }
                                    }
                                    i4++;
                                    jSONArrayOptJSONArray = jSONArray3;
                                    str4 = str3;
                                    strArrSplit = strArr;
                                    length = i2;
                                }
                                str2 = str4;
                                jSONArray2 = jSONArrayOptJSONArray;
                                if (!arrayList.isEmpty()) {
                                    linkedHashMap3.put(strOptString, arrayList);
                                    if (sb.length() > 0) {
                                        sb.append("$$$");
                                    }
                                    if (!TextUtils.isEmpty(strOptString2)) {
                                        strOptString = strOptString2;
                                    }
                                    sb.append(strOptString);
                                    if (sb2.length() > 0) {
                                        sb2.append("$$$");
                                    }
                                    sb2.append((CharSequence) sb3);
                                }
                            }
                            i3++;
                            jSONArrayOptJSONArray = jSONArray2;
                            str4 = str2;
                        }
                        str = str4;
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("vod_id", str5);
                        jSONObject2.put("vod_name", jSONObjectOptJSONObject2.optString("vod_name", ""));
                        jSONObject2.put("vod_pic", jSONObjectOptJSONObject2.optString("vod_pic", ""));
                        jSONObject2.put("vod_remarks", jSONObjectOptJSONObject2.optString("vod_remarks", ""));
                        jSONObject2.put("vod_actor", jSONObjectOptJSONObject2.optString("vod_actor", ""));
                        jSONObject2.put("vod_director", jSONObjectOptJSONObject2.optString("vod_director", ""));
                        jSONObject2.put("vod_year", jSONObjectOptJSONObject2.optString("vod_year", ""));
                        jSONObject2.put("vod_area", jSONObjectOptJSONObject2.optString("vod_area", ""));
                        jSONObject2.put("type_name", jSONObjectOptJSONObject2.optString("vod_class", ""));
                        String strOptString3 = jSONObjectOptJSONObject2.optString("vod_blurb", "");
                        if (TextUtils.isEmpty(strOptString3)) {
                            strOptString3 = jSONObjectOptJSONObject2.optString("vod_content", "");
                        }
                        jSONObject2.put("vod_content", strOptString3);
                        jSONObject2.put("vod_play_from", sb.toString());
                        jSONObject2.put("vod_play_url", sb2.toString());
                        jSONArray = new JSONArray();
                        jSONArray.put(jSONObject2);
                        jSONObject = new JSONObject();
                    }
                    String string = jSONObject.put(str, jSONArray).toString();
                    com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(string);
                    return string;
                }

                public String homeContent(boolean z) throws JSONException {
                    b(false);
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    for (int i2 = 0; i2 < 8; i2++) {
                        jSONArray.put(new JSONObject().put("type_id", i[i2]).put("type_name", j[i2]));
                    }
                    jSONObject.put("class", jSONArray);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("sort", c("sort", "排序", new String[][]{new String[]{"", "默认"}, new String[]{"hits", "最热"}, new String[]{"score", "评分"}}));
                    jSONObject2.put("area", c("area", "地区", new String[][]{new String[]{"", "全部"}, new String[]{"内地", "内地"}, new String[]{"中国香港", "中国香港"}, new String[]{"中国台湾", "中国台湾"}, new String[]{"美国", "美国"}, new String[]{"韩国", "韩国"}, new String[]{"日本", "日本"}, new String[]{"英国", "英国"}, new String[]{"法国", "法国"}, new String[]{"泰国", "泰国"}, new String[]{"印度", "印度"}}));
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new String[]{"", "全部"});
                    for (int i3 = 2026; i3 >= 2010; i3--) {
                        String strValueOf = String.valueOf(i3);
                        arrayList.add(new String[]{strValueOf, strValueOf});
                    }
                    jSONObject2.put("year", c("year", "年份", (String[][]) arrayList.toArray(new String[0][])));
                    jSONObject2.put("lang", c("lang", "语言", new String[][]{new String[]{"国语", "国语"}, new String[]{"英语", "英语"}, new String[]{"日语", "日语"}, new String[]{"韩语", "韩语"}, new String[]{"粤语", "粤语"}}));
                    jSONObject.put("filters", jSONObject2);
                    try {
                        jSONObject.put("list", l(a("2", "1", null).optJSONArray("videos")));
                    } catch (Exception unused) {
                        jSONObject.put("list", new JSONArray());
                    }
                    return jSONObject.toString();
                }

                public String homeVideoContent() {
                    JSONObject jSONObject;
                    b(false);
                    try {
                        jSONObject = a("2", "1", null);
                    } catch (Exception unused) {
                        jSONObject = new JSONObject();
                    }
                    return new JSONObject().put("list", l(jSONObject.optJSONArray("videos"))).toString();
                }

                public void init(Context context, String str) {
                    if (context != null) {
                        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("mino_spider", 0);
                        this.a = sharedPreferences;
                        this.c = sharedPreferences.getString("device_id", "");
                    }
                    if (!TextUtils.isEmpty(str) && str.trim().startsWith("{")) {
                        JSONObject jSONObject = new JSONObject(str);
                        this.b = jSONObject.optString("base", "").replaceAll("/+$", "");
                        String strOptString = jSONObject.optString("device_id", "");
                        if (!TextUtils.isEmpty(strOptString)) {
                            this.c = strOptString;
                        }
                        this.g = jSONObject.optInt("rotate_device", 1);
                        this.h = jSONObject.optInt("auto_fallback", 1);
                        this.f = Math.max(5, jSONObject.optInt("page_size", 20));
                    }
                    if (TextUtils.isEmpty(this.b)) {
                        this.b = "http://43.248.128.122:578";
                    }
                    if (TextUtils.isEmpty(this.c)) {
                        this.c = g();
                    }
                    b(false);
                }

                public boolean isVideoFormat(String str) {
                    if (str == null) {
                        return false;
                    }
                    String lowerCase = str.toLowerCase();
                    return lowerCase.contains(".m3u8") || lowerCase.contains(".mp4") || lowerCase.contains(".flv") || lowerCase.contains("cmecloud");
                }

                public boolean manualVideoCheck() {
                    return false;
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) throws JSONException {
                    String strSubstring;
                    Integer num;
                    com.github.catvod.spider.merge.p026a.a.V(str2);
                    b(false);
                    if (str2 == null) {
                        str2 = "";
                    }
                    int iIndexOf = str2.indexOf(124);
                    if (iIndexOf >= 0) {
                        strSubstring = str2.substring(0, iIndexOf);
                        str2 = str2.substring(iIndexOf + 1);
                    } else {
                        strSubstring = "";
                    }
                    String strJ = j(str2);
                    if (TextUtils.isEmpty(strJ) && this.h == 1 && (num = k.get(str2)) != null) {
                        for (Map.Entry<String, List<String>> entry : l.entrySet()) {
                            if (!entry.getKey().equals(strSubstring)) {
                                List<String> value = entry.getValue();
                                if (num.intValue() < value.size()) {
                                    strJ = j(value.get(num.intValue()));
                                    if (!TextUtils.isEmpty(strJ)) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("parse", 0);
                    jSONObject.put("jx", 0);
                    jSONObject.put("url", strJ != null ? strJ : "");
                    jSONObject.put("header", "{\"User-Agent\":\"okhttp/4.12.0\"}");
                    return com.github.catvod.spider.merge.p026a.a.addDanmaku(jSONObject.toString());
                }

                public String searchContent(String str, boolean z) {
                    return searchContent(str, z, "1");
                }

                public String searchContent(String str, boolean z, String str2) throws JSONException, InterruptedException {
                    int iMax;
                    b(false);
                    try {
                        iMax = Math.max(1, Integer.parseInt(str2));
                    } catch (Exception unused) {
                        iMax = 1;
                    }
                    int[] iArr = {0, 2, 4, 8, 12};
                    JSONObject jSONObject = null;
                    for (int i2 = 0; i2 < 5; i2++) {
                        int i3 = iArr[i2];
                        if (i3 > 0) {
                            Thread.sleep(((long) i3) * 1000);
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("wd", str);
                        linkedHashMap.put("page", String.valueOf(iMax));
                        try {
                            jSONObject = new JSONObject(d("/api/v1/search", linkedHashMap, f(null)));
                        } catch (Exception unused2) {
                            jSONObject = null;
                        }
                        if (jSONObject != null) {
                            if (jSONObject.optInt("code", 0) == 1) {
                                break;
                            }
                            String strOptString = jSONObject.optString("msg", "");
                            if (!strOptString.contains("频繁") && !strOptString.toLowerCase().contains("rate")) {
                                break;
                            }
                        }
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject == null ? null : jSONObject.optJSONObject("data");
                    int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("total", 0) : 0;
                    int iMax2 = jSONObjectOptJSONObject == null ? iMax : Math.max(iMax, jSONObjectOptJSONObject.optInt("total_pages", iMax));
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("hits") : null;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("page", iMax);
                    jSONObject2.put("pagecount", iMax2);
                    jSONObject2.put("limit", this.f);
                    jSONObject2.put("total", iOptInt);
                    jSONObject2.put("list", l(jSONArrayOptJSONArray));
                    return jSONObject2.toString();
                }
            }
