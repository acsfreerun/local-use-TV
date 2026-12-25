            package com.github.catvod.spider;

            import com.github.catvod.spider.merge.p038m.I;
            import com.github.catvod.spider.merge.p038m.k;
            import java.io.ByteArrayInputStream;
            import java.io.ByteArrayOutputStream;
            import java.io.File;
            import java.io.InputStream;
            import java.net.HttpURLConnection;
            import java.net.URL;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
/* 46 */    public final class ParseFix {
                private static final String CFG = "/config.json";
                private static final String UA_BROWSER = "Mozilla/5.0 (Linux; Android 12; Pixel 4) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/110.0.0.0 Mobile Safari/537.36";
                private static final String UA_OKHTTP = "okhttp/3.12.13";
                private static final String[] OFFICIAL = {"v.qq.com", "m.v.qq.com", "film.qq.com", "vv.video.qq.com", "mgtv.com", "m.mgtv.com", "www.mgtv.com", "youku.com", "v.youku.com", "m.youku.com", "iqiyi.com", "m.iqiyi.com", "www.iqiyi.com", "v.qq.com", "sohu.com", "tv.sohu.com", "m.tv.sohu.com", "film.sohu.com", "bilibili.com", "m.bilibili.com", "www.bilibili.com", "pptv.com", "le.com", "wasu.cn", "m.wasu.cn"};
                private static final String[] MEDIA_EXT = {".m3u8", ".mp4", ".flv", ".mkv", ".avi", ".ts", ".mp3", ".m4a", ".webm"};

/* 47 */        private ParseFix() {
                }

/* 52 */        public static String resolve(String str) {
                    String strOptString;
                    if (str != null) {
                        try {
/* 53 */                    if (str.length() != 0) {
/* 58 */                        JSONObject jSONObject = new JSONObject(str);
/* 62 */                        if ((jSONObject.optInt("parse", -1) != 1 && jSONObject.optInt("jx", -1) != 1) || (strOptString = jSONObject.optString("url", "")) == null) {
                                    return str;
                                }
/* 69 */                        String strTrim = strOptString.trim();
/* 70 */                        if (!strTrim.startsWith("http") || strTrim.indexOf(35) >= 0 || !isOfficial(strTrim) || isDirect(strTrim)) {
                                    return str;
                                }
/* 82 */                        List<String> listBases = bases();
/* 83 */                        if (listBases.isEmpty()) {
                                    return str;
                                }
/* 87 */                        long jCurrentTimeMillis = System.currentTimeMillis() + 12000;
                                int i = 0;
                                int i2 = 0;
/* 88 */                        while (i < listBases.size() && System.currentTimeMillis() <= jCurrentTimeMillis) {
/* 92 */                            String str2 = listBases.get(i);
                                    i++;
                                    try {
/* 95 */                                String strBuild = build(str2, strTrim);
/* 97 */                                String strPick = pick(get(strBuild, UA_OKHTTP));
                                        if (strPick == null && System.currentTimeMillis() < jCurrentTimeMillis) {
/* 100 */                                   strPick = pick(get(strBuild, UA_BROWSER));
                                        }
                                        if (strPick != null) {
/* 105 */                                   jSONObject.put("url", strPick);
/* 106 */                                   jSONObject.put("parse", 0);
/* 107 */                                   jSONObject.put("jx", 0);
/* 108 */                                   jSONObject.remove("playUrl");
/* 109 */                                   jSONObject.remove("js");
/* 110 */                                   jSONObject.remove("header");
/* 111 */                                   I.i("自定义解析：第 " + i + " 条成功");
/* 112 */                                   return jSONObject.toString();
                                        }
                                    } catch (Throwable unused) {
                                    }
                                    i2 = i;
                                }
/* 116 */                       I.i("自定义解析：全部失败（共 " + i2 + " 条）");
                                return str;
                            }
                        } catch (Throwable unused2) {
                        }
                    }
                    return str;
                }

/* 123 */       private static List<String> bases() {
                    String strA;
/* 124 */           ArrayList arrayList = new ArrayList();
                    try {
/* 126 */               File fileD = k.d(CFG);
/* 127 */               if (fileD != null && fileD.exists() && fileD.length() > 0 && (strA = k.a(fileD)) != null && strA.length() != 0) {
/* 134 */                   JSONObject jSONObject = new JSONObject(strA);
/* 135 */                   JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("parses");
                            if (jSONArrayOptJSONArray != null) {
                                String str = null;
                                int i = 0;
/* 139 */                       for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
/* 140 */                           JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                                    if (jSONObjectOptJSONObject != null) {
/* 144 */                               String strTrim = jSONObjectOptJSONObject.optString("url", "").trim();
/* 145 */                               if (strTrim.startsWith("http") && jSONObjectOptJSONObject.optInt("type", 0) == 1) {
                                            i++;
/* 153 */                                   String strOptString = jSONObjectOptJSONObject.optString("name", "");
/* 154 */                                   if (strOptString.indexOf("自定义") >= 0 || strOptString.indexOf("自定") >= 0) {
/* 155 */                                       add(arrayList, strTrim);
                                            }
                                            str = strTrim;
                                        }
                                    }
                                }
/* 158 */                       if (arrayList.isEmpty() && i == 1 && str != null) {
/* 159 */                           add(arrayList, str);
                                }
                            }
/* 162 */                   String strOptString2 = jSONObject.optString("user_jiexi", "");
/* 163 */                   if (strOptString2.length() > 0) {
                                for (String str2 : strOptString2.split("\\+\\+\\+")) {
                                    if (str2 != null) {
/* 166 */                               add(arrayList, str2.trim());
                                    }
                                }
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    return arrayList;
                }

/* 178 */       private static void add(List<String> list, String str) {
                    if (str == null) {
                        return;
                    }
/* 179 */           String strTrim = str.trim();
/* 180 */           if (!strTrim.startsWith("http") || list.contains(strTrim)) {
                        return;
                    }
/* 183 */           list.add(strTrim);
                }

/* 186 */       private static boolean isOfficial(String str) {
/* 187 */           String strHost = host(str);
                    if (strHost == null) {
                        return false;
                    }
                    for (String str2 : OFFICIAL) {
/* 192 */               if (strHost.equals(str2) || strHost.endsWith("." + str2)) {
                            return true;
                        }
                    }
                    return false;
                }

/* 199 */       private static boolean isDirect(String str) {
/* 200 */           String lowerCase = str.toLowerCase();
/* 201 */           int iIndexOf = lowerCase.indexOf(63);
                    if (iIndexOf >= 0) {
/* 203 */               lowerCase = lowerCase.substring(0, iIndexOf);
                    }
/* 205 */           int iIndexOf2 = lowerCase.indexOf(35);
                    if (iIndexOf2 >= 0) {
/* 207 */               lowerCase = lowerCase.substring(0, iIndexOf2);
                    }
                    for (String str2 : MEDIA_EXT) {
/* 210 */               if (lowerCase.endsWith(str2)) {
                            return true;
                        }
                    }
                    return false;
                }

/* 218 */       private static String host(String str) {
                    try {
/* 219 */               return new URL(str).getHost().toLowerCase();
                    } catch (Throwable unused) {
                        return null;
                    }
                }

/* 225 */       private static String build(String str, String str2) throws Exception {
/* 226 */           String strReplace = URLEncoder.encode(str2, "UTF-8").replace("%3A", ":").replace("%2F", "/");
/* 227 */           if (str.contains("{url}")) {
/* 228 */               return str.replace("{url}", strReplace);
                    }
/* 230 */           if (str.contains("url=")) {
/* 231 */               return String.valueOf(str) + strReplace;
                    }
/* 233 */           if (str.contains("?")) {
/* 234 */               return String.valueOf(str) + "&url=" + strReplace;
                    }
/* 236 */           return String.valueOf(str) + "?url=" + strReplace;
                }

/* 242 */       private static String get(String str, String str2) {
                    HttpURLConnection httpURLConnection;
                    InputStream inputStream;
                    try {
/* 243 */               httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                        try {
/* 244 */                   httpURLConnection.setConnectTimeout(8000);
/* 245 */                   httpURLConnection.setReadTimeout(8000);
/* 246 */                   httpURLConnection.setRequestMethod("GET");
/* 247 */                   httpURLConnection.setInstanceFollowRedirects(true);
/* 248 */                   httpURLConnection.setRequestProperty("User-Agent", str2);
/* 249 */                   httpURLConnection.setRequestProperty("Accept", "*/*");
/* 250 */                   int responseCode = httpURLConnection.getResponseCode();
                            if (responseCode >= 200 && responseCode < 300) {
/* 254 */                       inputStream = httpURLConnection.getInputStream();
                                try {
/* 255 */                           ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    byte[] bArr = new byte[4096];
/* 260 */                           do {
/* 258 */                               int i = inputStream.read(bArr);
                                        if (i == -1) {
                                            break;
                                        }
/* 259 */                               byteArrayOutputStream.write(bArr, 0, i);
/* 260 */                           } while (byteArrayOutputStream.size() <= 1048576);
/* 264 */                           String str3 = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                                    if (inputStream != null) {
                                        try {
/* 270 */                                   inputStream.close();
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    if (httpURLConnection != null) {
                                        try {
/* 276 */                                   httpURLConnection.disconnect();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    return str3;
                                } catch (Throwable unused3) {
                                    if (inputStream != null) {
                                        try {
/* 270 */                                   inputStream.close();
                                        } catch (Throwable unused4) {
                                        }
                                    }
                                    if (httpURLConnection != null) {
                                        try {
/* 276 */                                   httpURLConnection.disconnect();
                                        } catch (Throwable unused5) {
                                        }
                                    }
                                    return null;
                                }
                            }
                            if (httpURLConnection != null) {
                                try {
                                    httpURLConnection.disconnect();
                                } catch (Throwable unused6) {
                                }
                            }
                            return null;
                        } catch (Throwable unused7) {
                            inputStream = null;
                        }
                    } catch (Throwable unused8) {
                        httpURLConnection = null;
                        inputStream = null;
                    }
                }

/* 286 */       private static String pick(String str) {
                    if (str == null) {
                        return null;
                    }
/* 287 */           String strTrim = str.trim();
/* 288 */           if (strTrim.startsWith("//")) {
/* 289 */               strTrim = "https:" + strTrim;
                    }
/* 291 */           if (strTrim.startsWith("http")) {
/* 292 */               int iIndexOf = strTrim.indexOf(10);
/* 294 */               String strClean = clean((iIndexOf > 0 ? strTrim.substring(0, iIndexOf) : strTrim).trim());
                        if (strClean != null) {
                            return strClean;
                        }
                    }
/* 299 */           int iIndexOf2 = strTrim.indexOf(123);
/* 300 */           int iLastIndexOf = strTrim.lastIndexOf(125);
                    if (iIndexOf2 >= 0 && iLastIndexOf > iIndexOf2) {
                        try {
/* 304 */                   String strFirst = first(new JSONObject(strTrim.substring(iIndexOf2, iLastIndexOf + 1)));
                            if (strFirst != null) {
                                return strFirst;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    return null;
                }

/* 314 */       private static String first(JSONObject jSONObject) {
                    String strFirst;
/* 315 */           String[] strArr = {"url", "playUrl", "play_url", "video", "src"};
                    for (int i = 0; i < 5; i++) {
/* 317 */               String strClean = clean(jSONObject.optString(strArr[i], ""));
                        if (strClean != null) {
                            return strClean;
                        }
                    }
/* 322 */           String[] strArr2 = {"data", "result", "detail", "info", "content"};
                    for (int i2 = 0; i2 < 5; i2++) {
/* 323 */               String str = strArr2[i2];
/* 324 */               JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
                        if (jSONObjectOptJSONObject != null && (strFirst = first(jSONObjectOptJSONObject)) != null) {
                            return strFirst;
                        }
/* 331 */               String strOptString = jSONObject.optString(str, "");
/* 332 */               if (strOptString.startsWith("{")) {
                            try {
/* 334 */                       String strFirst2 = first(new JSONObject(strOptString));
                                if (strFirst2 != null) {
                                    return strFirst2;
                                }
                            } catch (Throwable unused) {
                                continue;
                            }
                        }
                    }
                    return null;
                }

/* 348 */       private static String clean(String str) {
                    if (str == null) {
                        return null;
                    }
/* 349 */           String strReplace = str.trim().replace("\\/", "/");
/* 350 */           if (strReplace.startsWith("//")) {
/* 351 */               strReplace = "https:" + strReplace;
                    }
/* 353 */           if (strReplace.startsWith("http://") || strReplace.startsWith("https://")) {
                        return strReplace;
                    }
                    return null;
                }

/* 363 */       public static Object[] proxyParse(Map<String, String> map) {
                    int iOptInt;
                    byte[] bytes;
/* 364 */           String str = map != null ? map.get("url") : null;
                    String strOptString = "";
                    if (str != null) {
/* 368 */               String strTrim = str.trim();
                        try {
/* 370 */                   JSONObject jSONObject = new JSONObject();
/* 371 */                   jSONObject.put("url", strTrim);
/* 372 */                   jSONObject.put("parse", 1);
/* 373 */                   jSONObject.put("jx", 1);
/* 374 */                   JSONObject jSONObject2 = new JSONObject(resolve(jSONObject.toString()));
/* 375 */                   strOptString = jSONObject2.optString("url", "");
/* 376 */                   iOptInt = jSONObject2.optInt("parse", 1);
                        } catch (Throwable unused) {
                            iOptInt = 1;
                        }
                    } else {
                        iOptInt = 1;
                    }
/* 380 */           JSONObject jSONObject3 = new JSONObject();
                    try {
/* 382 */               jSONObject3.put("parse", iOptInt);
/* 383 */               jSONObject3.put("url", strOptString);
                    } catch (Throwable unused2) {
                    }
                    try {
/* 388 */               bytes = jSONObject3.toString().getBytes("UTF-8");
                    } catch (Throwable unused3) {
/* 390 */               bytes = "{}".getBytes();
                    }
                    return new Object[]{200, "application/json; charset=utf-8", new ByteArrayInputStream(bytes)};
                }
            }
