            package com.github.catvod.spider;

            import android.content.Context;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.J.j;
            import java.io.ByteArrayOutputStream;
            import java.io.IOException;
            import java.net.URLEncoder;
            import java.nio.charset.StandardCharsets;
            import java.security.MessageDigest;
            import java.security.SecureRandom;
            import java.security.cert.X509Certificate;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.HashSet;
            import java.util.Iterator;
            import java.util.List;
            import java.util.Map;
            import java.util.concurrent.TimeUnit;
            import javax.net.ssl.SSLContext;
            import javax.net.ssl.SSLSocketFactory;
            import javax.net.ssl.TrustManager;
            import javax.net.ssl.X509TrustManager;
            import okhttp3.MediaType;
            import okhttp3.OkHttpClient;
            import okhttp3.Request;
            import okhttp3.RequestBody;
            import okhttp3.Response;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class YunDuo extends Spider {
                private String a = "";
                private String b = "";
                private String c = "com.web.player";
                private String d = "WF-2c064bc5b3400788f31b848849bc3a60f835423ba2dfe69d7ea93974c216e4f2";
                private String e = "WEB-50a8e9c84a1dc05669a692ded99a2dac46527229e607a7be15db88dbc59059d1";
                private String f = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36";
                private String g = "ddtvf65f3a83d8d9ad6f";
                private String h = "8f3d2a1c7b6e5d4c9a0b1f2e3d4c5b6a";
                private boolean i = false;
                private String j = "";
                private String k = "";
                private String l = null;
                private OkHttpClient m;

                private String b(String str, String str2) {
                    int i;
                    int i2;
                    char c = 0;
                    int i3 = 0;
                    while (i3 < 3) {
                        try {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            byte[] bArr = new byte[16];
                            new SecureRandom().nextBytes(bArr);
                            StringBuilder sb = new StringBuilder();
                            for (int i4 = 0; i4 < 16; i4++) {
                                Object[] objArr = new Object[1];
                                objArr[c] = Byte.valueOf(bArr[i4]);
                                sb.append(String.format("%02x", objArr));
                            }
                            String string = sb.toString();
                            Object[] objArr2 = new Object[5];
                            objArr2[c] = this.d;
                            objArr2[1] = this.c;
                            objArr2[2] = string;
                            objArr2[3] = this.e;
                            objArr2[4] = Long.valueOf(jCurrentTimeMillis);
                            String strJ = j(String.format("finger=%s&id=%s&nonce=%s&sk=%s&time=%d&v=1", objArr2));
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byteArrayOutputStream.write(g(1, str.getBytes(StandardCharsets.UTF_8)));
                            try {
                                byteArrayOutputStream.write(g(2, str2.getBytes(StandardCharsets.UTF_8)));
                                byteArrayOutputStream.write(i(3, jCurrentTimeMillis));
                                byteArrayOutputStream.write(g(4, string.getBytes(StandardCharsets.UTF_8)));
                                byteArrayOutputStream.write(g(5, strJ.getBytes(StandardCharsets.UTF_8)));
                                byteArrayOutputStream.write(g(6, this.c.getBytes(StandardCharsets.UTF_8)));
                                byteArrayOutputStream.write(i(7, 1L));
                                Request.Builder builderAddHeader = new Request.Builder().url(this.b + "/decode/url").post(RequestBody.create(MediaType.parse("application/x-protobuf"), byteArrayOutputStream.toByteArray())).addHeader("Content-Type", "application/x-protobuf").addHeader("Accept", "application/x-protobuf").addHeader("User-Agent", this.f).addHeader("X-Client", this.h).addHeader("web-sign", this.g);
                                if (this.i) {
                                    String strE = e();
                                    if (!strE.isEmpty()) {
                                        builderAddHeader.addHeader("Cookie", strE);
                                    }
                                }
                                Response responseExecute = this.m.newCall(builderAddHeader.build()).execute();
                                if (responseExecute.isSuccessful()) {
                                    byte[] bArrBytes = responseExecute.body().bytes();
                                    responseExecute.close();
                                    int length = bArrBytes.length;
                                    int i5 = 0;
                                    while (i5 < length) {
                                        long j = 0;
                                        int i6 = 0;
                                        while (true) {
                                            i = i5 + 1;
                                            byte b = bArrBytes[i5];
                                            j |= ((long) (b & 127)) << i6;
                                            i6 += 7;
                                            if ((b & 128) == 0) {
                                                break;
                                            }
                                            i5 = i;
                                        }
                                        int i7 = (int) (j >> 3);
                                        int i8 = (int) (7 & j);
                                        if (i8 == 0) {
                                            while (true) {
                                                i5 = i + 1;
                                                if ((bArrBytes[i] & 128) == 0) {
                                                    break;
                                                }
                                                i = i5;
                                            }
                                        } else if (i8 == 2) {
                                            int i9 = 0;
                                            int i10 = 0;
                                            while (true) {
                                                i2 = i + 1;
                                                byte b2 = bArrBytes[i];
                                                i9 |= (b2 & 127) << i10;
                                                i10 += 7;
                                                if ((b2 & 128) == 0) {
                                                    break;
                                                }
                                                i = i2;
                                            }
                                            if (i7 == 3) {
                                                String str3 = new String(Arrays.copyOfRange(bArrBytes, i2, i2 + i9), StandardCharsets.UTF_8);
                                                if (str3.startsWith("http")) {
                                                    return str3;
                                                }
                                            }
                                            i5 = i2 + i9;
                                        } else if (i8 != 1) {
                                            if (i8 != 5) {
                                                break;
                                            }
                                            i5 = i + 4;
                                        } else {
                                            i5 = i + 8;
                                        }
                                    }
                                    try {
                                        Thread.sleep(500L);
                                    } catch (Exception unused) {
                                    }
                                } else {
                                    responseExecute.close();
                                }
                            } catch (Exception unused2) {
                            }
                        } catch (Exception unused3) {
                        }
                        i3++;
                        c = 0;
                    }
                    return "";
                }

                private String c(String str) {
                    for (int i = 0; i < 3; i++) {
                        try {
                            Request.Builder builderAddHeader = new Request.Builder().url(str).get().addHeader("User-Agent", this.f).addHeader("Accept", "application/json").addHeader("X-Client", this.h).addHeader("web-sign", this.g);
                            if (this.i) {
                                String strE = e();
                                if (!strE.isEmpty()) {
                                    builderAddHeader.addHeader("Cookie", strE);
                                }
                            }
                            Response responseExecute = this.m.newCall(builderAddHeader.build()).execute();
                            if (!responseExecute.isSuccessful() || responseExecute.body() == null) {
                                responseExecute.close();
                                try {
                                    Thread.sleep(500L);
                                } catch (Exception unused) {
                                }
                            } else {
                                String strString = responseExecute.body().string();
                                responseExecute.close();
                                if (!this.i || (!strString.contains("\"code\":401") && !strString.contains("未登录"))) {
                                    return strString;
                                }
                                this.l = null;
                            }
                        } catch (Exception unused2) {
                        }
                    }
                    return "";
                }

                private void d(String str) {
                    try {
                        Response responseExecute = this.m.newCall(new Request.Builder().url(str).get().addHeader("User-Agent", this.f).build()).execute();
                        if (responseExecute.isSuccessful() && responseExecute.body() != null) {
                            f(new JSONArray(responseExecute.body().string()));
                        }
                        responseExecute.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                private synchronized String e() {
                    if (!this.i) {
                        return "";
                    }
                    String str = this.l;
                    if (str != null) {
                        return str;
                    }
                    if (this.j.isEmpty() || this.k.isEmpty()) {
                        return "";
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("username", this.j);
                        jSONObject.put("password", this.k);
                        Response responseExecute = this.m.newCall(new Request.Builder().url(this.b + "/account/login").post(RequestBody.create(MediaType.parse("application/json"), jSONObject.toString())).addHeader("Content-Type", "application/json").addHeader("Accept", "application/json").addHeader("X-Client", this.h).addHeader("web-sign", this.g).addHeader("User-Agent", this.f).build()).execute();
                        for (String str2 : responseExecute.headers("Set-Cookie")) {
                            if (str2.contains("yunduo_web_session") || str2.contains("session")) {
                                this.l = str2.split(";")[0];
                                break;
                            }
                        }
                        responseExecute.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    String str3 = this.l;
                    if (str3 == null) {
                        str3 = "";
                    }
                    return str3;
                }

                private void f(JSONArray jSONArray) {
                    try {
                        if (jSONArray.length() > 0) {
                            JSONObject jSONObject = jSONArray.getJSONObject(new SecureRandom().nextInt(jSONArray.length()));
                            this.j = jSONObject.optString("username");
                            this.k = jSONObject.optString("password");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                private byte[] g(int i, byte[] bArr) throws IOException {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byteArrayOutputStream.write(h((i << 3) | 2));
                    byteArrayOutputStream.write(h(bArr.length));
                    byteArrayOutputStream.write(bArr);
                    return byteArrayOutputStream.toByteArray();
                }

                private byte[] h(long j) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int i = (int) (127 & j);
                        j >>>= 7;
                        if (j == 0) {
                            byteArrayOutputStream.write(i);
                            return byteArrayOutputStream.toByteArray();
                        }
                        byteArrayOutputStream.write(i | 128);
                    }
                }

                private byte[] i(int i, long j) throws IOException {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byteArrayOutputStream.write(h(i << 3));
                    byteArrayOutputStream.write(h(j));
                    return byteArrayOutputStream.toByteArray();
                }

                private String j(String str) {
                    try {
                        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8));
                        StringBuilder sb = new StringBuilder();
                        for (byte b : bArrDigest) {
                            sb.append(String.format("%02x", Byte.valueOf(b)));
                        }
                        return sb.toString().toUpperCase();
                    } catch (Exception unused) {
                        return "";
                    }
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    int i;
                    if (str2 != null) {
                        try {
                            i = str2.isEmpty() ? 1 : Integer.parseInt(str2);
                        } catch (Exception unused) {
                            return "";
                        }
                    }
                    String str3 = this.b + "/filter/vod?type_name=" + URLEncoder.encode(str, "UTF-8") + "&page=" + i + "&sort=hits";
                    if (map != null && map.size() > 0) {
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            if (!entry.getValue().equals("全部")) {
                                str3 = str3 + "&" + entry.getKey() + "=" + URLEncoder.encode(entry.getValue(), "UTF-8");
                            }
                        }
                    }
                    JSONObject jSONObject = new JSONObject(c(str3));
                    JSONObject jSONObject2 = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    if (jSONObject.optInt("code") == 200) {
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                        if (jSONArrayOptJSONArray != null) {
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i2);
                                JSONObject jSONObject4 = new JSONObject();
                                jSONObject4.put("vod_id", jSONObject3.optString("vod_id"));
                                jSONObject4.put("vod_name", jSONObject3.optString("vod_name"));
                                jSONObject4.put("vod_pic", jSONObject3.optString("vod_pic"));
                                jSONObject4.put("vod_remarks", jSONObject3.optString("vod_remarks"));
                                jSONArray.put(jSONObject4);
                            }
                        }
                        jSONObject2.put("page", i);
                        int iOptInt = jSONObject.optInt("pageCount", 0);
                        if (iOptInt <= 0) {
                            iOptInt = 1 + i;
                        }
                        jSONObject2.put("pagecount", iOptInt);
                        jSONObject2.put("limit", 24);
                        jSONObject2.put("total", jSONObject.optInt("total", jSONArray.length()));
                    }
                    jSONObject2.put("list", jSONArray);
                    return jSONObject2.toString();
                }

                /* JADX WARN: Code duplicated, block: B:132:0x0544  */
                /* JADX WARN: Code duplicated, block: B:72:0x02b9  */
                public String detailContent(List<String> list) {
                    String str;
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    String str6;
                    JSONArray jSONArray;
                    CharSequence charSequence;
                    String str7;
                    String str8;
                    String str9;
                    String str10;
                    String str11;
                    String str12;
                    String str13;
                    String str14;
                    String str15;
                    String str16;
                    String str17;
                    String str18;
                    String str19;
                    JSONObject jSONObject;
                    String[] strArr;
                    String str20;
                    String str21;
                    HashMap map;
                    String str22;
                    String str23 = "";
                    try {
                        String str24 = list.get(0);
                        JSONObject jSONObject2 = new JSONObject();
                        JSONArray jSONArray2 = new JSONArray();
                        JSONObject jSONObject3 = new JSONObject(c(this.b + "/vod/get_detail?vod_id=" + str24));
                        String str25 = "from";
                        String str26 = "vod_director";
                        CharSequence charSequence2 = "$$$";
                        String str27 = "vod_pic";
                        String str28 = "vod_name";
                        String str29 = "vod_area";
                        String str30 = "vod_actor";
                        if (jSONObject3.optInt("code") == 200 && jSONObject3.has("data")) {
                            Object objOpt = jSONObject3.opt("data");
                            if (!(objOpt instanceof JSONArray) || ((JSONArray) objOpt).length() <= 0) {
                                jSONObject = objOpt instanceof JSONObject ? (JSONObject) objOpt : null;
                            } else {
                                jSONObject = ((JSONArray) objOpt).getJSONObject(0);
                            }
                            if (jSONObject == null || jSONObject.optString("vod_play_from", "").isEmpty()) {
                                str = "";
                                str2 = "vod_name";
                                str3 = "vod_play_from";
                                str4 = "from";
                                str5 = "vod_play_url";
                                str6 = "vod_pic";
                                jSONArray = jSONArray2;
                                charSequence = charSequence2;
                                str7 = "vod_remarks";
                                str8 = "vod_content";
                                str9 = "vod_year";
                            } else {
                                String strOptString = jSONObject.optString("vod_play_from", "");
                                String strOptString2 = jSONObject.optString("vod_play_url", "");
                                HashMap map2 = new HashMap();
                                JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("vodplayer");
                                if (jSONArrayOptJSONArray != null) {
                                    int i = 0;
                                    while (i < jSONArrayOptJSONArray.length()) {
                                        JSONObject jSONObject4 = jSONArrayOptJSONArray.getJSONObject(i);
                                        JSONArray jSONArray3 = jSONArrayOptJSONArray;
                                        String strOptString3 = jSONObject4.optString(str25, "");
                                        String str31 = str25;
                                        String strOptString4 = jSONObject4.optString("show", strOptString3);
                                        if (strOptString4.isEmpty()) {
                                            strOptString4 = strOptString3;
                                        }
                                        map2.put(strOptString3, strOptString4);
                                        i++;
                                        jSONArrayOptJSONArray = jSONArray3;
                                        str25 = str31;
                                    }
                                }
                                str4 = str25;
                                String[] strArrSplit = strOptString.split("\\$\\$\\$");
                                String[] strArrSplit2 = strOptString2.split("\\$\\$\\$");
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                int i2 = 0;
                                while (i2 < strArrSplit.length) {
                                    String str32 = strArrSplit[i2];
                                    String str33 = map2.containsKey(str32) ? (String) map2.get(str32) : str32;
                                    if (i2 >= strArrSplit2.length || strArrSplit2[i2].isEmpty()) {
                                        strArr = strArrSplit2;
                                        str20 = str23;
                                        str21 = str28;
                                        map = map2;
                                        str22 = str27;
                                    } else {
                                        String[] strArrSplit3 = strArrSplit2[i2].split("#");
                                        strArr = strArrSplit2;
                                        ArrayList arrayList3 = new ArrayList();
                                        map = map2;
                                        int length = strArrSplit3.length;
                                        str22 = str27;
                                        int i3 = 0;
                                        while (i3 < length) {
                                            int i4 = length;
                                            String[] strArr2 = strArrSplit3;
                                            String[] strArrSplit4 = strArrSplit3[i3].split("\\$");
                                            str10 = str23;
                                            if (strArrSplit4.length == 2) {
                                                try {
                                                    arrayList3.add(strArrSplit4[0] + "$" + ("token@" + strArrSplit4[1] + "@" + str32));
                                                } catch (Exception e) {
                                                    e = e;
                                                    str = str10;
                                                    e.printStackTrace();
                                                    return str;
                                                }
                                            }
                                            i3++;
                                            length = i4;
                                            strArrSplit3 = strArr2;
                                            str23 = str10;
                                            str28 = str28;
                                        }
                                        str20 = str23;
                                        str21 = str28;
                                        if (!arrayList3.isEmpty()) {
                                            arrayList.add(str33);
                                            StringBuilder sb = new StringBuilder();
                                            Iterator it = arrayList3.iterator();
                                            if (it.hasNext()) {
                                                while (true) {
                                                    sb.append((CharSequence) it.next());
                                                    if (!it.hasNext()) {
                                                        break;
                                                    }
                                                    sb.append((CharSequence) "#");
                                                }
                                            }
                                            arrayList2.add(sb.toString());
                                        }
                                    }
                                    i2++;
                                    strArrSplit = strArrSplit;
                                    strArrSplit2 = strArr;
                                    map2 = map;
                                    str27 = str22;
                                    str23 = str20;
                                    str28 = str21;
                                }
                                String str34 = str23;
                                String str35 = str28;
                                String str36 = str27;
                                JSONObject jSONObject5 = new JSONObject();
                                jSONObject5.put("vod_id", jSONObject.optString("vod_id", str24));
                                str = str34;
                                str2 = str35;
                                try {
                                    jSONObject5.put(str2, jSONObject.optString(str2, str));
                                    str6 = str36;
                                    jSONObject5.put(str6, jSONObject.optString(str6, str));
                                    str26 = "vod_director";
                                    jSONObject5.put(str26, jSONObject.optString(str26, str));
                                    jSONObject5.put(str30, jSONObject.optString(str30, str));
                                    str9 = "vod_year";
                                    jSONObject5.put(str9, jSONObject.optString(str9, str));
                                    jSONObject5.put(str29, jSONObject.optString(str29, str));
                                    str30 = str30;
                                    str8 = "vod_content";
                                    str29 = str29;
                                    jSONObject5.put(str8, jSONObject.optString(str8, str).replaceAll("<[^>]+>", str).trim());
                                    str7 = "vod_remarks";
                                    jSONObject5.put(str7, jSONObject.optString(str7, str));
                                    StringBuilder sb2 = new StringBuilder();
                                    Iterator it2 = arrayList.iterator();
                                    if (it2.hasNext()) {
                                        while (true) {
                                            sb2.append((CharSequence) it2.next());
                                            if (!it2.hasNext()) {
                                                break;
                                            }
                                            CharSequence charSequence3 = charSequence2;
                                            sb2.append(charSequence3);
                                            charSequence2 = charSequence3;
                                        }
                                    }
                                    charSequence = charSequence2;
                                    String string = sb2.toString();
                                    String str37 = "vod_play_from";
                                    jSONObject5.put(str37, string);
                                    StringBuilder sb3 = new StringBuilder();
                                    Iterator it3 = arrayList2.iterator();
                                    if (it3.hasNext()) {
                                        while (true) {
                                            str3 = str37;
                                            sb3.append((CharSequence) it3.next());
                                            if (!it3.hasNext()) {
                                                break;
                                            }
                                            sb3.append(charSequence);
                                            str37 = str3;
                                        }
                                    } else {
                                        str3 = str37;
                                    }
                                    str5 = "vod_play_url";
                                    jSONObject5.put(str5, sb3.toString());
                                    jSONArray = jSONArray2;
                                    jSONArray.put(jSONObject5);
                                } catch (Exception e2) {
                                    e = e2;
                                    e.printStackTrace();
                                    return str;
                                }
                            }
                        } else {
                            str = "";
                            str2 = "vod_name";
                            str3 = "vod_play_from";
                            str4 = "from";
                            str5 = "vod_play_url";
                            str6 = "vod_pic";
                            jSONArray = jSONArray2;
                            charSequence = charSequence2;
                            str7 = "vod_remarks";
                            str8 = "vod_content";
                            str9 = "vod_year";
                        }
                        if (jSONArray.length() == 0) {
                            StringBuilder sb4 = new StringBuilder();
                            JSONArray jSONArray4 = jSONArray;
                            String str38 = str5;
                            String str39 = str30;
                            sb4.append(this.b);
                            sb4.append("/vod/detail_v2?vod_id=");
                            sb4.append(str24);
                            JSONObject jSONObject6 = new JSONObject(c(sb4.toString()));
                            if (jSONObject6.optInt("code") == 200 && jSONObject6.has("data")) {
                                JSONObject jSONObject7 = jSONObject6.getJSONObject("data");
                                JSONObject jSONObjectOptJSONObject = jSONObject7.optJSONObject("detail");
                                JSONObject jSONObjectOptJSONObject2 = jSONObject7.optJSONObject("playback");
                                if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject2 == null) {
                                    jSONArray = jSONArray4;
                                } else {
                                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("sources");
                                    ArrayList arrayList4 = new ArrayList();
                                    CharSequence charSequence4 = charSequence;
                                    ArrayList arrayList5 = new ArrayList();
                                    if (jSONArrayOptJSONArray2 != null) {
                                        int i5 = 0;
                                        while (i5 < jSONArrayOptJSONArray2.length()) {
                                            JSONObject jSONObject8 = jSONArrayOptJSONArray2.getJSONObject(i5);
                                            JSONArray jSONArray5 = jSONArrayOptJSONArray2;
                                            String str40 = str39;
                                            String str41 = str9;
                                            String str42 = str4;
                                            String strOptString5 = jSONObject8.optString("display_name", jSONObject8.optString(str42, str));
                                            JSONArray jSONArrayOptJSONArray3 = jSONObject8.optJSONArray("episodes");
                                            if (jSONArrayOptJSONArray3 == null || jSONArrayOptJSONArray3.length() == 0) {
                                                str4 = str42;
                                                int iOptInt = jSONObject8.optInt("episode_count", 0);
                                                if (iOptInt > 0) {
                                                    JSONArray jSONArray6 = new JSONArray();
                                                    int i6 = 1;
                                                    while (i6 <= iOptInt) {
                                                        int i7 = iOptInt;
                                                        JSONObject jSONObject9 = new JSONObject();
                                                        String str43 = str26;
                                                        String str44 = str6;
                                                        String str45 = str;
                                                        String str46 = str2;
                                                        jSONObject9.put("title", String.format("第%02d集", Integer.valueOf(i6)));
                                                        jSONArray6.put(jSONObject9);
                                                        i6++;
                                                        iOptInt = i7;
                                                        str26 = str43;
                                                        str6 = str44;
                                                        str = str45;
                                                        str2 = str46;
                                                    }
                                                    str16 = str;
                                                    str17 = str2;
                                                    str18 = str6;
                                                    str19 = str26;
                                                    jSONArrayOptJSONArray3 = jSONArray6;
                                                } else {
                                                    str16 = str;
                                                    str17 = str2;
                                                    str18 = str6;
                                                    str19 = str26;
                                                }
                                                i5++;
                                                jSONArrayOptJSONArray2 = jSONArray5;
                                                str9 = str41;
                                                str39 = str40;
                                                str26 = str19;
                                                str6 = str18;
                                                str = str16;
                                                str2 = str17;
                                            } else {
                                                str16 = str;
                                                str17 = str2;
                                                str18 = str6;
                                                str19 = str26;
                                                str4 = str42;
                                            }
                                            ArrayList arrayList6 = new ArrayList();
                                            int i8 = 0;
                                            while (i8 < jSONArrayOptJSONArray3.length()) {
                                                JSONObject jSONObject10 = jSONArrayOptJSONArray3.getJSONObject(i8);
                                                i8++;
                                                arrayList6.add(jSONObject10.optString("title", String.valueOf(i8)) + "$" + ("v2@" + str24 + "@" + i8 + "@" + i5));
                                            }
                                            if (!arrayList6.isEmpty()) {
                                                arrayList4.add(strOptString5);
                                                StringBuilder sb5 = new StringBuilder();
                                                Iterator it4 = arrayList6.iterator();
                                                if (it4.hasNext()) {
                                                    while (true) {
                                                        sb5.append((CharSequence) it4.next());
                                                        if (!it4.hasNext()) {
                                                            break;
                                                        }
                                                        sb5.append((CharSequence) "#");
                                                    }
                                                }
                                                arrayList5.add(sb5.toString());
                                            }
                                            i5++;
                                            jSONArrayOptJSONArray2 = jSONArray5;
                                            str9 = str41;
                                            str39 = str40;
                                            str26 = str19;
                                            str6 = str18;
                                            str = str16;
                                            str2 = str17;
                                        }
                                        str10 = str;
                                        str11 = str39;
                                        str12 = str2;
                                        str13 = str6;
                                        str14 = str26;
                                        str15 = str9;
                                    } else {
                                        str10 = str;
                                        str11 = str39;
                                        str12 = str2;
                                        str13 = str6;
                                        str14 = str26;
                                        str15 = str9;
                                    }
                                    JSONObject jSONObject11 = new JSONObject();
                                    jSONObject11.put("vod_id", jSONObjectOptJSONObject.optString("vod_id", str24));
                                    str = str10;
                                    String str47 = str12;
                                    jSONObject11.put(str47, jSONObjectOptJSONObject.optString(str47, str));
                                    String str48 = str13;
                                    jSONObject11.put(str48, jSONObjectOptJSONObject.optString(str48, str));
                                    String str49 = str14;
                                    jSONObject11.put(str49, jSONObjectOptJSONObject.optString(str49, str));
                                    String str50 = str11;
                                    jSONObject11.put(str50, jSONObjectOptJSONObject.optString(str50, str));
                                    String str51 = str15;
                                    jSONObject11.put(str51, jSONObjectOptJSONObject.optString(str51, str));
                                    String str52 = str29;
                                    jSONObject11.put(str52, jSONObjectOptJSONObject.optString(str52, str));
                                    String str53 = str8;
                                    jSONObject11.put(str53, jSONObjectOptJSONObject.optString(str53, str).replaceAll("<[^>]+>", str).trim());
                                    String str54 = str7;
                                    jSONObject11.put(str54, jSONObjectOptJSONObject.optString(str54, str));
                                    StringBuilder sb6 = new StringBuilder();
                                    Iterator it5 = arrayList4.iterator();
                                    if (it5.hasNext()) {
                                        while (true) {
                                            sb6.append((CharSequence) it5.next());
                                            if (!it5.hasNext()) {
                                                break;
                                            }
                                            CharSequence charSequence5 = charSequence4;
                                            sb6.append(charSequence5);
                                            charSequence4 = charSequence5;
                                        }
                                    }
                                    CharSequence charSequence6 = charSequence4;
                                    jSONObject11.put(str3, sb6.toString());
                                    StringBuilder sb7 = new StringBuilder();
                                    Iterator it6 = arrayList5.iterator();
                                    if (it6.hasNext()) {
                                        while (true) {
                                            sb7.append((CharSequence) it6.next());
                                            if (!it6.hasNext()) {
                                                break;
                                            }
                                            sb7.append(charSequence6);
                                        }
                                    }
                                    jSONObject11.put(str38, sb7.toString());
                                    jSONArray = jSONArray4;
                                    jSONArray.put(jSONObject11);
                                }
                            } else {
                                jSONArray = jSONArray4;
                            }
                        }
                        jSONObject2.put("list", jSONArray);
                        String string2 = jSONObject2.toString();
                        com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(string2);
                        return string2;
                    } catch (Exception e3) {
                        e = e3;
                        str = str23;
                    }
                }

                public String homeContent(boolean z) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        JSONArray jSONArray2 = new JSONArray();
                        JSONObject jSONObject2 = new JSONObject(c(this.b + "/index/home"));
                        if (jSONObject2.optInt("code") == 200 && jSONObject2.has("data")) {
                            JSONArray jSONArrayOptJSONArray = jSONObject2.getJSONObject("data").optJSONArray("categories");
                            HashSet hashSet = new HashSet();
                            if (jSONArrayOptJSONArray != null) {
                                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                    JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i);
                                    String strOptString = jSONObject3.optString("type_name", "");
                                    JSONObject jSONObject4 = new JSONObject();
                                    jSONObject4.put("type_name", strOptString);
                                    jSONObject4.put("type_id", strOptString);
                                    jSONArray.put(jSONObject4);
                                    JSONArray jSONArrayOptJSONArray2 = jSONObject3.optJSONArray("videos");
                                    if (jSONArrayOptJSONArray2 != null) {
                                        int i2 = 0;
                                        while (i2 < jSONArrayOptJSONArray2.length()) {
                                            JSONObject jSONObject5 = jSONArrayOptJSONArray2.getJSONObject(i2);
                                            String strOptString2 = jSONObject5.optString("vod_id");
                                            if (!strOptString2.isEmpty() && hashSet.add(strOptString2)) {
                                                JSONObject jSONObject6 = new JSONObject();
                                                jSONObject6.put("vod_id", strOptString2);
                                                jSONObject6.put("vod_name", jSONObject5.optString("vod_name"));
                                                jSONObject6.put("vod_pic", jSONObject5.optString("vod_pic"));
                                                jSONObject6.put("vod_remarks", jSONObject5.optString("vod_remarks"));
                                                jSONArray2.put(jSONObject6);
                                            }
                                            i2++;
                                            jSONArrayOptJSONArray2 = jSONArrayOptJSONArray2;
                                        }
                                    }
                                }
                            }
                        }
                        jSONObject.put("class", jSONArray);
                        jSONObject.put("list", jSONArray2);
                        return jSONObject.toString();
                    } catch (Exception unused) {
                        return "";
                    }
                }

                public void init(Context context, String str) {
                    JSONObject jSONObject;
                    super.init(context, str);
                    try {
                        TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: com.github.catvod.spider.YunDuo.1
                            @Override // javax.net.ssl.X509TrustManager
                            public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str2) {
                            }

                            @Override // javax.net.ssl.X509TrustManager
                            public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str2) {
                            }

                            @Override // javax.net.ssl.X509TrustManager
                            public X509Certificate[] getAcceptedIssuers() {
                                return new X509Certificate[0];
                            }
                        }};
                        SSLContext sSLContext = SSLContext.getInstance("SSL");
                        sSLContext.init(null, trustManagerArr, new SecureRandom());
                        SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
                        OkHttpClient.Builder builder = new OkHttpClient.Builder();
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        this.m = builder.connectTimeout(15L, timeUnit).readTimeout(15L, timeUnit).sslSocketFactory(socketFactory, (X509TrustManager) trustManagerArr[0]).hostnameVerifier(j.a).build();
                    } catch (Exception unused) {
                        OkHttpClient.Builder builder2 = new OkHttpClient.Builder();
                        TimeUnit timeUnit2 = TimeUnit.SECONDS;
                        this.m = builder2.connectTimeout(15L, timeUnit2).readTimeout(15L, timeUnit2).build();
                    }
                    if (str != null) {
                        try {
                            if (str.trim().isEmpty()) {
                                return;
                            }
                            String strTrim = str.trim();
                            if (strTrim.startsWith("http://") || strTrim.startsWith("https://")) {
                                Response responseExecute = this.m.newCall(new Request.Builder().url(strTrim).get().addHeader("User-Agent", this.f).build()).execute();
                                if (!responseExecute.isSuccessful() || responseExecute.body() == null) {
                                    return;
                                } else {
                                    jSONObject = new JSONObject(responseExecute.body().string());
                                }
                            } else {
                                jSONObject = new JSONObject(strTrim);
                            }
                            this.a = jSONObject.optString("host", this.a);
                            this.b = jSONObject.optString("api", this.a + "/api.php/web");
                            this.c = jSONObject.optString("dev", this.c);
                            this.d = jSONObject.optString("id", this.d);
                            this.e = jSONObject.optString("sk", this.e);
                            this.g = jSONObject.optString("web_sign", this.g);
                            this.h = jSONObject.optString("x_client", this.h);
                            this.f = jSONObject.optString("ua", this.f);
                            boolean zOptBoolean = jSONObject.optBoolean("need_login", false);
                            this.i = zOptBoolean;
                            if (zOptBoolean) {
                                String strOptString = jSONObject.optString("account_url", "");
                                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("accounts");
                                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                                    f(jSONArrayOptJSONArray);
                                } else if (!strOptString.isEmpty()) {
                                    d(strOptString);
                                } else {
                                    this.j = jSONObject.optString("username", "");
                                    this.k = jSONObject.optString("password", "");
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                /* JADX WARN: Code duplicated, block: B:100:0x027e A[Catch: Exception -> 0x0307, TryCatch #2 {Exception -> 0x0307, blocks: (B:57:0x015b, B:59:0x0169, B:74:0x01c9, B:76:0x01cf, B:78:0x01df, B:80:0x01e5, B:83:0x01f2, B:85:0x01fc, B:90:0x0240, B:92:0x0252, B:94:0x025c, B:96:0x0270, B:99:0x027a, B:101:0x0283, B:103:0x0287, B:105:0x0291, B:106:0x0296, B:97:0x0276, B:100:0x027e, B:86:0x0200, B:88:0x020e, B:89:0x0213, B:112:0x02bd, B:63:0x0173, B:65:0x01a4, B:67:0x01aa, B:69:0x01b4, B:71:0x01ba), top: B:126:0x015b }] */
                /* JADX WARN: Code duplicated, block: B:103:0x0287 A[Catch: Exception -> 0x0307, TryCatch #2 {Exception -> 0x0307, blocks: (B:57:0x015b, B:59:0x0169, B:74:0x01c9, B:76:0x01cf, B:78:0x01df, B:80:0x01e5, B:83:0x01f2, B:85:0x01fc, B:90:0x0240, B:92:0x0252, B:94:0x025c, B:96:0x0270, B:99:0x027a, B:101:0x0283, B:103:0x0287, B:105:0x0291, B:106:0x0296, B:97:0x0276, B:100:0x027e, B:86:0x0200, B:88:0x020e, B:89:0x0213, B:112:0x02bd, B:63:0x0173, B:65:0x01a4, B:67:0x01aa, B:69:0x01b4, B:71:0x01ba), top: B:126:0x015b }] */
                /* JADX WARN: Code duplicated, block: B:105:0x0291 A[Catch: Exception -> 0x0307, TryCatch #2 {Exception -> 0x0307, blocks: (B:57:0x015b, B:59:0x0169, B:74:0x01c9, B:76:0x01cf, B:78:0x01df, B:80:0x01e5, B:83:0x01f2, B:85:0x01fc, B:90:0x0240, B:92:0x0252, B:94:0x025c, B:96:0x0270, B:99:0x027a, B:101:0x0283, B:103:0x0287, B:105:0x0291, B:106:0x0296, B:97:0x0276, B:100:0x027e, B:86:0x0200, B:88:0x020e, B:89:0x0213, B:112:0x02bd, B:63:0x0173, B:65:0x01a4, B:67:0x01aa, B:69:0x01b4, B:71:0x01ba), top: B:126:0x015b }] */
                /* JADX WARN: Code duplicated, block: B:78:0x01df A[Catch: Exception -> 0x0307, TryCatch #2 {Exception -> 0x0307, blocks: (B:57:0x015b, B:59:0x0169, B:74:0x01c9, B:76:0x01cf, B:78:0x01df, B:80:0x01e5, B:83:0x01f2, B:85:0x01fc, B:90:0x0240, B:92:0x0252, B:94:0x025c, B:96:0x0270, B:99:0x027a, B:101:0x0283, B:103:0x0287, B:105:0x0291, B:106:0x0296, B:97:0x0276, B:100:0x027e, B:86:0x0200, B:88:0x020e, B:89:0x0213, B:112:0x02bd, B:63:0x0173, B:65:0x01a4, B:67:0x01aa, B:69:0x01b4, B:71:0x01ba), top: B:126:0x015b }] */
                /* JADX WARN: Code duplicated, block: B:80:0x01e5 A[Catch: Exception -> 0x0307, TryCatch #2 {Exception -> 0x0307, blocks: (B:57:0x015b, B:59:0x0169, B:74:0x01c9, B:76:0x01cf, B:78:0x01df, B:80:0x01e5, B:83:0x01f2, B:85:0x01fc, B:90:0x0240, B:92:0x0252, B:94:0x025c, B:96:0x0270, B:99:0x027a, B:101:0x0283, B:103:0x0287, B:105:0x0291, B:106:0x0296, B:97:0x0276, B:100:0x027e, B:86:0x0200, B:88:0x020e, B:89:0x0213, B:112:0x02bd, B:63:0x0173, B:65:0x01a4, B:67:0x01aa, B:69:0x01b4, B:71:0x01ba), top: B:126:0x015b }] */
                /* JADX WARN: Code duplicated, block: B:82:0x01ed  */
                /* JADX WARN: Code duplicated, block: B:84:0x01f6  */
                /* JADX WARN: Code duplicated, block: B:86:0x0200 A[Catch: Exception -> 0x0307, TryCatch #2 {Exception -> 0x0307, blocks: (B:57:0x015b, B:59:0x0169, B:74:0x01c9, B:76:0x01cf, B:78:0x01df, B:80:0x01e5, B:83:0x01f2, B:85:0x01fc, B:90:0x0240, B:92:0x0252, B:94:0x025c, B:96:0x0270, B:99:0x027a, B:101:0x0283, B:103:0x0287, B:105:0x0291, B:106:0x0296, B:97:0x0276, B:100:0x027e, B:86:0x0200, B:88:0x020e, B:89:0x0213, B:112:0x02bd, B:63:0x0173, B:65:0x01a4, B:67:0x01aa, B:69:0x01b4, B:71:0x01ba), top: B:126:0x015b }] */
                /* JADX WARN: Code duplicated, block: B:88:0x020e A[Catch: Exception -> 0x0307, TryCatch #2 {Exception -> 0x0307, blocks: (B:57:0x015b, B:59:0x0169, B:74:0x01c9, B:76:0x01cf, B:78:0x01df, B:80:0x01e5, B:83:0x01f2, B:85:0x01fc, B:90:0x0240, B:92:0x0252, B:94:0x025c, B:96:0x0270, B:99:0x027a, B:101:0x0283, B:103:0x0287, B:105:0x0291, B:106:0x0296, B:97:0x0276, B:100:0x027e, B:86:0x0200, B:88:0x020e, B:89:0x0213, B:112:0x02bd, B:63:0x0173, B:65:0x01a4, B:67:0x01aa, B:69:0x01b4, B:71:0x01ba), top: B:126:0x015b }] */
                /* JADX WARN: Code duplicated, block: B:89:0x0213 A[Catch: Exception -> 0x0307, TryCatch #2 {Exception -> 0x0307, blocks: (B:57:0x015b, B:59:0x0169, B:74:0x01c9, B:76:0x01cf, B:78:0x01df, B:80:0x01e5, B:83:0x01f2, B:85:0x01fc, B:90:0x0240, B:92:0x0252, B:94:0x025c, B:96:0x0270, B:99:0x027a, B:101:0x0283, B:103:0x0287, B:105:0x0291, B:106:0x0296, B:97:0x0276, B:100:0x027e, B:86:0x0200, B:88:0x020e, B:89:0x0213, B:112:0x02bd, B:63:0x0173, B:65:0x01a4, B:67:0x01aa, B:69:0x01b4, B:71:0x01ba), top: B:126:0x015b }] */
                /* JADX WARN: Instruction removed from duplicated block: B:89:0x0213, please report this as an issue */
                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    String str3;
                    String str4;
                    String str5;
                    String strOptString;
                    JSONArray jSONArrayOptJSONArray;
                    JSONArray jSONArray;
                    JSONArray jSONArrayOptJSONArray2;
                    JSONArray jSONArrayOptJSONArray3;
                    String strOptString2;
                    JSONObject jSONObject;
                    String strSubstring;
                    String strE;
                    int i;
                    String strSubstring2;
                    com.github.catvod.spider.merge.p026a.a.V(str2);
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            if (str2.startsWith("token@")) {
                                String[] strArrSplit = str2.split("@");
                                String str6 = strArrSplit.length > 1 ? strArrSplit[1] : "";
                                String str7 = strArrSplit.length > 2 ? strArrSplit[2] : "";
                                String strB = b(str6, str7);
                                if (strB.isEmpty()) {
                                    jSONObject2.put("parse", 1);
                                    jSONObject2.put("url", this.a + "/play/unknown?source=" + URLEncoder.encode(str7, "UTF-8"));
                                } else {
                                    jSONObject2.put("parse", 0);
                                    jSONObject2.put("url", strB);
                                }
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("User-Agent", this.f);
                                if (jSONObject2.optInt("parse") == 0 && jSONObject2.optString("url").startsWith("http")) {
                                    String strOptString3 = jSONObject2.optString("url");
                                    int iIndexOf = strOptString3.indexOf("/", strOptString3.indexOf("://") + 3);
                                    strSubstring2 = iIndexOf > 0 ? strOptString3.substring(0, iIndexOf) : this.a;
                                } else {
                                    strSubstring2 = this.a;
                                }
                                jSONObject3.put("Referer", strSubstring2);
                                if (this.i) {
                                    String strE2 = e();
                                    if (!strE2.isEmpty()) {
                                        jSONObject3.put("Cookie", strE2);
                                    }
                                }
                                jSONObject2.put("header", jSONObject3);
                                return com.github.catvod.spider.merge.p026a.a.addDanmaku(jSONObject2.toString());
                            }
                            if (!str2.startsWith("v2@")) {
                                return "";
                            }
                            String[] strArrSplit2 = str2.split("@");
                            String str8 = strArrSplit2[1];
                            int i2 = strArrSplit2.length > 2 ? Integer.parseInt(strArrSplit2[2]) : 1;
                            int i3 = strArrSplit2.length > 3 ? Integer.parseInt(strArrSplit2[3]) : 0;
                            JSONObject jSONObject4 = new JSONObject(c(this.b + "/vod/playback_v2?vod_id=" + str8));
                            if (jSONObject4.optInt("code") != 200 || !jSONObject4.has("data") || (jSONArrayOptJSONArray = jSONObject4.getJSONObject("data").optJSONArray("sources")) == null || i3 >= jSONArrayOptJSONArray.length()) {
                                str4 = "User-Agent";
                                str5 = "parse";
                                strOptString = "";
                            } else {
                                JSONObject jSONObject5 = jSONArrayOptJSONArray.getJSONObject(i3);
                                String str9 = "parse";
                                str3 = "";
                                try {
                                    strOptString = jSONObject5.optString("from", str3);
                                    JSONObject jSONObject6 = jSONObject2;
                                    JSONArray jSONArrayOptJSONArray4 = jSONObject5.optJSONArray("episodes");
                                    if (jSONArrayOptJSONArray4 == null || jSONArrayOptJSONArray4.length() == 0) {
                                        StringBuilder sb = new StringBuilder();
                                        jSONArray = jSONArrayOptJSONArray4;
                                        sb.append(this.b);
                                        sb.append("/vod/playback_v2?vod_id=");
                                        sb.append(str8);
                                        sb.append("&source=");
                                        sb.append(URLEncoder.encode(strOptString, "UTF-8"));
                                        JSONObject jSONObject7 = new JSONObject(c(sb.toString()));
                                        if (jSONObject7.optInt("code") == 200 && jSONObject7.has("data") && (jSONArrayOptJSONArray2 = jSONObject7.getJSONObject("data").optJSONArray("sources")) != null && i3 < jSONArrayOptJSONArray2.length()) {
                                            jSONArrayOptJSONArray3 = jSONArrayOptJSONArray2.getJSONObject(i3).optJSONArray("episodes");
                                        }
                                        if (jSONArrayOptJSONArray3 != null && i2 <= jSONArrayOptJSONArray3.length()) {
                                            strOptString2 = jSONArrayOptJSONArray3.getJSONObject(i2 - 1).optString("url", str3);
                                            if (!strOptString2.isEmpty()) {
                                                if (strOptString2.startsWith("http")) {
                                                    if (strOptString2.matches("(?i).*\\.(m3u8|mp4|flv|ts|mkv|webm|m4s)(\\?.*)?$")) {
                                                        i = 0;
                                                    } else {
                                                        i = 1;
                                                    }
                                                    jSONObject6.put(str9, i);
                                                } else {
                                                    jSONObject6 = jSONObject6;
                                                    str9 = str9;
                                                    strOptString2 = b(strOptString2, strOptString);
                                                    if (strOptString2.isEmpty()) {
                                                        jSONObject6.put(str9, 1);
                                                        strOptString2 = this.a + "/play/" + str8 + "?ep=" + i2 + "&source=" + URLEncoder.encode(strOptString, "UTF-8");
                                                    } else {
                                                        jSONObject6.put(str9, 0);
                                                    }
                                                }
                                                jSONObject6.put("url", strOptString2);
                                                jSONObject = new JSONObject();
                                                jSONObject.put("User-Agent", this.f);
                                                if (jSONObject6.optInt(str9) == 0 || !jSONObject6.optString("url").startsWith("http")) {
                                                    strSubstring = this.a;
                                                } else {
                                                    String strOptString4 = jSONObject6.optString("url");
                                                    int iIndexOf2 = strOptString4.indexOf("/", strOptString4.indexOf("://") + 3);
                                                    strSubstring = iIndexOf2 > 0 ? strOptString4.substring(0, iIndexOf2) : this.a;
                                                }
                                                jSONObject.put("Referer", strSubstring);
                                                if (this.i) {
                                                    strE = e();
                                                    if (!strE.isEmpty()) {
                                                        jSONObject.put("Cookie", strE);
                                                    }
                                                }
                                                jSONObject6.put("header", jSONObject);
                                                return com.github.catvod.spider.merge.p026a.a.addDanmaku(jSONObject6.toString());
                                            }
                                        }
                                        jSONObject2 = jSONObject6;
                                        str4 = "User-Agent";
                                        str5 = str9;
                                    } else {
                                        jSONArray = jSONArrayOptJSONArray4;
                                    }
                                    jSONArrayOptJSONArray3 = jSONArray;
                                    if (jSONArrayOptJSONArray3 != null) {
                                        strOptString2 = jSONArrayOptJSONArray3.getJSONObject(i2 - 1).optString("url", str3);
                                        if (!strOptString2.isEmpty()) {
                                            if (strOptString2.startsWith("http")) {
                                                if (strOptString2.matches("(?i).*\\.(m3u8|mp4|flv|ts|mkv|webm|m4s)(\\?.*)?$")) {
                                                    i = 0;
                                                } else {
                                                    i = 1;
                                                }
                                                jSONObject6.put(str9, i);
                                            } else {
                                                jSONObject6 = jSONObject6;
                                                str9 = str9;
                                                strOptString2 = b(strOptString2, strOptString);
                                                if (strOptString2.isEmpty()) {
                                                    jSONObject6.put(str9, 0);
                                                } else {
                                                    jSONObject6.put(str9, 1);
                                                    strOptString2 = this.a + "/play/" + str8 + "?ep=" + i2 + "&source=" + URLEncoder.encode(strOptString, "UTF-8");
                                                }
                                            }
                                            jSONObject6.put("url", strOptString2);
                                            jSONObject = new JSONObject();
                                            jSONObject.put("User-Agent", this.f);
                                            if (jSONObject6.optInt(str9) == 0) {
                                                strSubstring = this.a;
                                            } else {
                                                strSubstring = this.a;
                                            }
                                            jSONObject.put("Referer", strSubstring);
                                            if (this.i) {
                                                strE = e();
                                                if (!strE.isEmpty()) {
                                                    jSONObject.put("Cookie", strE);
                                                }
                                            }
                                            jSONObject6.put("header", jSONObject);
                                            return com.github.catvod.spider.merge.p026a.a.addDanmaku(jSONObject6.toString());
                                        }
                                    }
                                    jSONObject2 = jSONObject6;
                                    str4 = "User-Agent";
                                    str5 = str9;
                                } catch (Exception e) {
                                    e = e;
                                    e.printStackTrace();
                                    return str3;
                                }
                            }
                            jSONObject2.put(str5, 1);
                            jSONObject2.put("url", this.a + "/play/" + str8 + "?ep=" + i2 + "&source=" + URLEncoder.encode(strOptString, "UTF-8"));
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put(str4, this.f);
                            jSONObject8.put("Referer", this.a);
                            jSONObject2.put("header", jSONObject8);
                            return com.github.catvod.spider.merge.p026a.a.addDanmaku(jSONObject2.toString());
                        } catch (Exception e2) {
                            e = e2;
                            str3 = "";
                        }
                    } catch (Exception e3) {
                        e = e3;
                        str3 = "";
                    }
                }

                public String searchContent(String str, boolean z) {
                    JSONArray jSONArrayOptJSONArray;
                    try {
                        JSONObject jSONObject = new JSONObject(c(this.b + "/search/index?wd=" + URLEncoder.encode(str, "UTF-8") + "&pg=1"));
                        JSONObject jSONObject2 = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        if (jSONObject.optInt("code") == 200 && (jSONArrayOptJSONArray = jSONObject.optJSONArray("data")) != null) {
                            String lowerCase = str.toLowerCase();
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i);
                                String strOptString = jSONObject3.optString("vod_id", "");
                                String strTrim = jSONObject3.optString("vod_name", "").trim();
                                if (!strOptString.isEmpty() && !strTrim.isEmpty() && strTrim.toLowerCase().contains(lowerCase) && !strTrim.contains("http") && !strTrim.contains(".com")) {
                                    JSONObject jSONObject4 = new JSONObject();
                                    jSONObject4.put("vod_id", strOptString);
                                    jSONObject4.put("vod_name", strTrim);
                                    jSONObject4.put("vod_pic", jSONObject3.optString("vod_pic"));
                                    jSONObject4.put("vod_remarks", jSONObject3.optString("vod_remarks"));
                                    jSONArray.put(jSONObject4);
                                }
                            }
                        }
                        jSONObject2.put("list", jSONArray);
                        return jSONObject2.toString();
                    } catch (Exception unused) {
                        return "";
                    }
                }
            }
