            package com.github.catvod.spider;

            import android.content.Context;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.crawler.SpiderDebug;
            import java.io.ByteArrayOutputStream;
            import java.io.InputStream;
            import java.io.OutputStream;
            import java.net.HttpURLConnection;
            import java.net.URL;
            import java.net.URLEncoder;
            import java.nio.charset.StandardCharsets;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.List;
            import java.util.Map;
            import java.util.concurrent.Callable;
            import java.util.concurrent.ExecutorService;
            import java.util.concurrent.Executors;
            import java.util.concurrent.Future;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
/* 43 */    public class AppBJ extends Spider {
                private static final String DOMAIN_CFG = "http://osstexll.oss-rg-china-mainland.aliyuncs.com/domainPath.json";
                private static final String PLAY_UA = "Mozilla/5.0 (iPhone; CPU iPhone OS 13_2_3 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/13.0.3 Mobile/15E148 Safari/604.1";
                private static final String UA = "okhttp/4.12.0";
                private String host = "";
                private String userid = "";
                private String token = "";
                private final String deviceId = "2d590b9842d064a1";

                public void destroy() {
                }

                public boolean isVideoFormat(String str) {
                    return false;
                }

                public boolean manualVideoCheck() {
                    return false;
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

/* 44 */        private HashMap<String, String> baseHeaders() {
/* 45 */            HashMap<String, String> map = new HashMap<>();
/* 46 */            map.put("User-Agent", UA);
/* 47 */            map.put("Connection", "Keep-Alive");
/* 48 */            map.put("Content-Type", "application/json;charset=UTF-8");
/* 49 */            map.put("Cache-Control", "no-cache");
/* 50 */            map.put("token", this.token);
/* 51 */            map.put("deviceId", "2d590b9842d064a1");
/* 52 */            map.put("client", "app");
/* 53 */            map.put("deviceType", "Android");
                    return map;
                }

/* 57 */        private String httpReq(String str, String str2, String str3, HashMap<String, String> map) {
                    InputStream errorStream;
                    ByteArrayOutputStream byteArrayOutputStream;
                    byte[] bArr;
                    try {
/* 60 */                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
/* 61 */                httpURLConnection.setRequestMethod(str);
/* 62 */                httpURLConnection.setConnectTimeout(15000);
/* 63 */                httpURLConnection.setReadTimeout(15000);
                        if (map != null) {
                            for (Map.Entry<String, String> entry : map.entrySet()) {
/* 66 */                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                            }
                        }
/* 69 */                httpURLConnection.setDoInput(true);
                        if (str3 != null) {
/* 71 */                    httpURLConnection.setDoOutput(true);
/* 72 */                    byte[] bytes = str3.getBytes(StandardCharsets.UTF_8);
/* 73 */                    OutputStream outputStream = httpURLConnection.getOutputStream();
/* 74 */                    outputStream.write(bytes, 0, bytes.length);
/* 75 */                    outputStream.flush();
/* 76 */                    outputStream.close();
                        }
                        try {
/* 80 */                    errorStream = httpURLConnection.getInputStream();
                            while (true) {
/* 88 */                        int i = errorStream.read(bArr);
                                if (i == -1) {
/* 89 */                            errorStream.close();
/* 90 */                            return new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                                }
                                byteArrayOutputStream.write(bArr, 0, i);
                            }
                        } catch (Exception unused) {
/* 82 */                    errorStream = httpURLConnection.getErrorStream();
                            if (errorStream == null) {
/* 58 */                        return "";
                            }
                        }
/* 85 */                byteArrayOutputStream = new ByteArrayOutputStream();
/* 86 */                bArr = new byte[8192];
                    } catch (Throwable th) {
                        SpiderDebug.log("AppBJ http error: " + String.valueOf(th));
/* 58 */                return "";
                    }
                }

/* 97 */        private String httpGet(String str, HashMap<String, String> map) {
/* 98 */            return httpReq("GET", str, null, map);
                }

/* 101 */       private String httpGet(String str) {
/* 102 */           return httpGet(str, baseHeaders());
                }

/* 105 */       private String httpPost(String str, String str2, HashMap<String, String> map) {
                    if (str2 == null) {
/* 106 */               str2 = "";
                    }
                    return httpReq("POST", str, str2, map);
                }

                /* JADX INFO: Access modifiers changed from: private */
/* 109 */       public String httpPost(String str, String str2) {
/* 110 */           return httpPost(str, str2, baseHeaders());
                }

/* 113 */       private static String join(List<String> list, String str) {
/* 114 */           StringBuilder sb = new StringBuilder();
/* 115 */           for (int i = 0; i < list.size(); i++) {
                        if (i > 0) {
/* 116 */                   sb.append(str);
                        }
/* 117 */               sb.append(list.get(i));
                    }
/* 119 */           return sb.toString();
                }

/* 126 */       public void init(Context context, String str) {
                    int iOptInt;
                    try {
/* 127 */               HashMap<String, String> map = new HashMap<>();
/* 128 */               map.put("User-Agent", UA);
/* 129 */               map.put("Connection", "Keep-Alive");
/* 130 */               JSONObject jSONObject = new JSONObject(httpGet(DOMAIN_CFG, map));
/* 131 */               if (jSONObject.has("status") && ((iOptInt = jSONObject.optInt("status", 0)) == 403 || iOptInt == 401 || iOptInt == 400)) {
/* 134 */                   SpiderDebug.log("AppBJ domainPath denied(status=" + iOptInt + ")");
                            return;
                        }
/* 138 */               JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("url");
/* 139 */               if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
/* 143 */                   this.host = jSONArrayOptJSONArray.getString(0);
/* 144 */                   JSONObject jSONObject2 = new JSONObject(httpGet(this.host + "/api/v1/app/user/visitorInfo")).getJSONObject("data");
/* 145 */                   this.userid = jSONObject2.getString("id");
/* 146 */                   this.token = jSONObject2.getString("token");
                            SpiderDebug.log("AppBJ init ok: host=" + this.host);
                            return;
                        }
/* 140 */               SpiderDebug.log("AppBJ domainPath: no url field");
                    } catch (Throwable th) {
                        SpiderDebug.log("AppBJ init error: " + String.valueOf(th));
                    }
                }

/* 155 */       public String homeContent(boolean z) {
                    try {
/* 157 */               JSONArray jSONArray = new JSONObject(httpPost(this.host + "/api/v1/app/screen/screenType", "")).getJSONArray("data");
/* 158 */               JSONArray jSONArray2 = new JSONArray();
/* 159 */               for (int i = 0; i < jSONArray.length(); i++) {
/* 160 */                   JSONObject jSONObject = jSONArray.getJSONObject(i);
/* 161 */                   JSONObject jSONObject2 = new JSONObject();
/* 162 */                   jSONObject2.put("type_id", jSONObject.opt("id"));
/* 163 */                   jSONObject2.put("type_name", jSONObject.optString("name"));
/* 164 */                   jSONArray2.put(jSONObject2);
                        }
/* 166 */               JSONObject jSONObject3 = new JSONObject();
/* 167 */               jSONObject3.put("class", jSONArray2);
/* 168 */               return jSONObject3.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppBJ homeContent error: " + String.valueOf(th));
/* 156 */               return "";
                    }
                }

/* 176 */       public String homeVideoContent() {
                    ExecutorService executorServiceNewFixedThreadPool = null;
                    try {
/* 180 */               JSONArray jSONArray = new JSONObject(httpPost(this.host + "/api/v1/app/recommend/recommendList", "")).getJSONArray("data");
/* 181 */               ArrayList<String> arrayList = new ArrayList();
/* 182 */               for (int i = 0; i < jSONArray.length(); i++) {
/* 183 */                   arrayList.add(jSONArray.getJSONObject(i).optString("id"));
                        }
/* 185 */               executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(8);
/* 186 */               ArrayList arrayList2 = new ArrayList();
                        for (final String str : arrayList) {
/* 188 */                   arrayList2.add(executorServiceNewFixedThreadPool.submit(new Callable<String>(this) { // from class: com.github.catvod.spider.AppBJ.1
                                final /* synthetic */ AppBJ this$0;

                                {
                                    this.this$0 = this;
                                }

                                @Override // java.util.concurrent.Callable
/* 190 */                       public String call() {
                                    try {
/* 191 */                               JSONObject jSONObject = new JSONObject();
/* 192 */                               jSONObject.put("condition", str);
/* 193 */                               jSONObject.put("pageNum", 1);
/* 194 */                               jSONObject.put("pageSize", 6);
/* 195 */                               AppBJ appBJ = this.this$0;
                                        return appBJ.httpPost(appBJ.host + "/api/v1/app/recommend/recommendSubList", jSONObject.toString());
                                    } catch (Throwable unused) {
/* 197 */                               return "";
                                    }
                                }
                            }));
                        }
/* 202 */               JSONArray jSONArray2 = new JSONArray();
/* 203 */               Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            try {
/* 206 */                       JSONArray jSONArray3 = new JSONObject((String) ((Future) it.next()).get()).getJSONObject("data").getJSONArray("records");
/* 207 */                       for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
/* 208 */                           JSONObject jSONObject = jSONArray3.getJSONObject(i2);
/* 209 */                           JSONObject jSONObject2 = new JSONObject();
/* 210 */                           jSONObject2.put("vod_id", jSONObject.opt("id"));
/* 211 */                           jSONObject2.put("vod_name", jSONObject.optString("name"));
/* 212 */                           jSONObject2.put("vod_pic", jSONObject.optString("cover"));
/* 213 */                           jSONArray2.put(jSONObject2);
                                }
                            } catch (Throwable th) {
                                SpiderDebug.log("AppBJ recommend item failed: " + String.valueOf(th));
                            }
                        }
/* 219 */               JSONObject jSONObject3 = new JSONObject();
/* 220 */               jSONObject3.put("list", jSONArray2);
/* 221 */               String string = jSONObject3.toString();
                        if (executorServiceNewFixedThreadPool != null) {
/* 226 */                   executorServiceNewFixedThreadPool.shutdown();
                        }
                        return string;
                    } catch (Throwable th2) {
                        try {
                            SpiderDebug.log("AppBJ homeVideoContent error: " + String.valueOf(th2));
                            return "";
                        } finally {
                            if (executorServiceNewFixedThreadPool != null) {
                                executorServiceNewFixedThreadPool.shutdown();
                            }
                        }
                    }
                }

/* 232 */       public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    try {
                        JSONObject jSONObject = new JSONObject();
/* 234 */               jSONObject.put("classify", "");
/* 235 */               jSONObject.put("region", "");
/* 236 */               jSONObject.put("sreecnTypeEnum", "NEWEST");
/* 237 */               jSONObject.put("typeId", str);
/* 238 */               jSONObject.put("year", "");
/* 239 */               JSONObject jSONObject2 = new JSONObject();
/* 240 */               jSONObject2.put("condition", jSONObject);
/* 241 */               jSONObject2.put("pageNum", str2);
/* 242 */               jSONObject2.put("pageSize", 40);
/* 244 */               JSONArray jSONArray = new JSONObject(httpPost(this.host + "/api/v1/app/screen/screenMovie", jSONObject2.toString())).getJSONObject("data").getJSONArray("records");
/* 245 */               JSONArray jSONArray2 = new JSONArray();
/* 246 */               for (int i = 0; i < jSONArray.length(); i++) {
/* 247 */                   JSONObject jSONObject3 = jSONArray.getJSONObject(i);
/* 248 */                   JSONObject jSONObject4 = new JSONObject();
/* 249 */                   jSONObject4.put("vod_id", jSONObject3.opt("id"));
/* 250 */                   jSONObject4.put("vod_name", jSONObject3.optString("name"));
/* 251 */                   jSONObject4.put("vod_pic", jSONObject3.optString("cover"));
/* 252 */                   jSONObject4.put("vod_remarks", jSONObject3.optString("area"));
/* 253 */                   jSONObject4.put("vod_year", jSONObject3.optString("year"));
/* 254 */                   jSONArray2.put(jSONObject4);
                        }
/* 256 */               JSONObject jSONObject5 = new JSONObject();
/* 257 */               jSONObject5.put("list", jSONArray2);
/* 258 */               jSONObject5.put("page", str2);
/* 259 */               return jSONObject5.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppBJ categoryContent error: " + String.valueOf(th));
                        return "";
                    }
                }

/* 267 */       public String searchContent(String str, boolean z) {
/* 268 */           return searchContent(str, z, "1");
                }

/* 273 */       public String searchContent(String str, boolean z, String str2) {
                    try {
                        JSONObject jSONObject = new JSONObject();
/* 275 */               jSONObject.put("value", str);
/* 276 */               JSONObject jSONObject2 = new JSONObject();
/* 277 */               jSONObject2.put("condition", jSONObject);
/* 278 */               jSONObject2.put("pageNum", str2);
/* 279 */               jSONObject2.put("pageSize", 40);
/* 281 */               JSONArray jSONArray = new JSONObject(httpPost(this.host + "/api/v1/app/search/searchMovie", jSONObject2.toString())).getJSONObject("data").getJSONArray("records");
/* 282 */               JSONArray jSONArray2 = new JSONArray();
/* 283 */               for (int i = 0; i < jSONArray.length(); i++) {
/* 284 */                   JSONObject jSONObject3 = jSONArray.getJSONObject(i);
/* 285 */                   JSONObject jSONObject4 = new JSONObject();
/* 286 */                   jSONObject4.put("vod_id", jSONObject3.opt("id"));
/* 287 */                   jSONObject4.put("vod_name", jSONObject3.optString("name"));
/* 288 */                   jSONObject4.put("vod_pic", jSONObject3.optString("cover"));
/* 289 */                   jSONObject4.put("vod_remarks", jSONObject3.optString("area"));
/* 290 */                   jSONObject4.put("vod_year", jSONObject3.optString("year"));
/* 291 */                   jSONObject4.put("vod_area", jSONObject3.optString("area"));
/* 292 */                   jSONObject4.put("vod_content", jSONObject3.optString("desc"));
/* 293 */                   jSONArray2.put(jSONObject4);
                        }
/* 295 */               JSONObject jSONObject5 = new JSONObject();
/* 296 */               jSONObject5.put("list", jSONArray2);
/* 297 */               jSONObject5.put("page", str2);
/* 298 */               return jSONObject5.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppBJ searchContent error: " + String.valueOf(th));
/* 301 */               return "";
                    }
                }

/* 307 */       public String detailContent(List<String> list) {
                    String str;
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    String str6;
                    String str7;
                    AppBJ appBJ = this;
                    String str8 = "M17";
                    String str9 = "typeId";
                    String str10 = "episodeTotal";
                    try {
                        String str11 = list.get(0);
/* 309 */               JSONObject jSONObject = new JSONObject();
/* 310 */               jSONObject.put("id", str11);
/* 311 */               jSONObject.put("source", 0);
/* 312 */               jSONObject.put("typeId", "M17");
/* 313 */               jSONObject.put("userId", appBJ.userid);
/* 314 */               JSONObject jSONObject2 = new JSONObject(appBJ.httpPost(appBJ.host + "/api/v1/app/play/movieDetails", jSONObject.toString())).getJSONObject("data");
/* 315 */               String strOptString = jSONObject2.optString("playerId");
/* 317 */               ArrayList arrayList = new ArrayList();
/* 318 */               ArrayList arrayList2 = new ArrayList();
/* 321 */               JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("episodeList");
                        if (jSONArrayOptJSONArray != null) {
                            try {
/* 323 */                       StringBuilder sb = new StringBuilder();
                                str2 = "";
                                int i = 0;
/* 324 */                       while (i < jSONArrayOptJSONArray.length()) {
                                    try {
/* 325 */                               JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i);
                                        if (i > 0) {
                                            try {
/* 326 */                                       sb.append("#");
                                            } catch (Throwable th) {
                                                th = th;
                                                str = str2;
                                                SpiderDebug.log("AppBJ detailContent error: " + String.valueOf(th));
                                                return str;
                                            }
                                        }
                                        JSONArray jSONArray = jSONArrayOptJSONArray;
/* 329 */                               sb.append(jSONObject3.optString("episode")).append("$").append(str11).append("@").append(strOptString).append("@").append(jSONObject3.optString("id")).append("@episode");
                                        i++;
                                        appBJ = this;
                                        jSONArrayOptJSONArray = jSONArray;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        str = str2;
                                        SpiderDebug.log("AppBJ detailContent error: " + String.valueOf(th));
                                        return str;
                                    }
                                }
/* 331 */                       arrayList.add(sb.toString());
                            } catch (Throwable th3) {
                                th = th3;
                                str2 = "";
                                str = str2;
                                SpiderDebug.log("AppBJ detailContent error: " + String.valueOf(th));
                                return str;
                            }
                        } else {
                            str2 = "";
                        }
/* 335 */               JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("moviePlayerList");
                        if (jSONArrayOptJSONArray2 != null) {
                            int i2 = 0;
/* 337 */                   while (i2 < jSONArrayOptJSONArray2.length()) {
/* 338 */                       JSONObject jSONObject4 = jSONArrayOptJSONArray2.getJSONObject(i2);
/* 339 */                       String strOptString2 = jSONObject4.optString("id");
/* 340 */                       if (strOptString2.equals(strOptString) || !jSONObject4.has(str10) || jSONObject4.isNull(str10)) {
                                    str5 = str8;
                                } else {
                                    str5 = str8;
/* 342 */                           int iOptInt = jSONObject4.optInt(str10, 0);
                                    if (iOptInt > 0) {
/* 344 */                               StringBuilder sb2 = new StringBuilder();
                                        str6 = str10;
                                        int i3 = 1;
                                        str7 = str9;
                                        int i4 = 1;
                                        while (i4 <= iOptInt) {
                                            if (i4 > i3) {
/* 346 */                                       sb2.append("#");
                                            }
/* 348 */                                   sb2.append("第").append(i4).append("集$").append(i4).append("@").append(strOptString2).append("@").append(str11).append("@virtual");
                                            i4++;
                                            iOptInt = iOptInt;
                                            i3 = 1;
                                        }
/* 350 */                               arrayList.add(sb2.toString());
/* 351 */                               String strOptString3 = jSONObject4.optString("moviePlayerName");
/* 352 */                               if (!arrayList2.contains(strOptString3)) {
                                            arrayList2.add(strOptString3);
                                        }
                                    }
                                    i2++;
                                    str8 = str5;
                                    str10 = str6;
                                    str9 = str7;
                                }
                                str7 = str9;
                                str6 = str10;
                                i2++;
                                str8 = str5;
                                str10 = str6;
                                str9 = str7;
                            }
                            str3 = str8;
                            str4 = str9;
/* 355 */                   for (int i5 = 0; i5 < jSONArrayOptJSONArray2.length(); i5++) {
/* 356 */                       JSONObject jSONObject5 = jSONArrayOptJSONArray2.getJSONObject(i5);
/* 357 */                       if (jSONObject5.optString("id").equals(strOptString)) {
/* 358 */                           String strOptString4 = jSONObject5.optString("moviePlayerName");
/* 359 */                           arrayList2.remove(strOptString4);
/* 360 */                           arrayList2.add(0, strOptString4);
                                    break;
                                }
                            }
                        } else {
                            str3 = "M17";
                            str4 = "typeId";
                        }
/* 367 */               JSONObject jSONObject6 = new JSONObject();
/* 368 */               jSONObject6.put("id", str11);
/* 369 */               jSONObject6.put(str4, str3);
                        try {
/* 370 */                   JSONObject jSONObject7 = new JSONObject(httpPost(this.host + "/api/v1/app/play/movieDesc", jSONObject6.toString())).getJSONObject("data");
/* 372 */                   JSONObject jSONObject8 = new JSONObject();
/* 373 */                   jSONObject8.put("vod_id", jSONObject7.opt("id"));
/* 374 */                   jSONObject8.put("vod_name", jSONObject7.optString("name"));
/* 375 */                   jSONObject8.put("vod_pic", jSONObject7.optString("cover"));
/* 376 */                   jSONObject8.put("vod_content", jSONObject7.optString("introduce"));
/* 377 */                   jSONObject8.put("vod_year", jSONObject7.optString("year"));
/* 378 */                   jSONObject8.put("vod_area", jSONObject7.optString("area"));
                            str = str2;
                            try {
/* 379 */                       jSONObject8.put("vod_remarks", str);
/* 380 */                       jSONObject8.put("vod_score", jSONObject7.opt("score"));
/* 381 */                       jSONObject8.put("type_name", jSONObject7.optString("classify"));
/* 382 */                       jSONObject8.put("vod_director", jSONObject7.optString("director"));
/* 383 */                       jSONObject8.put("vod_play_from", join(arrayList2, "$$$"));
/* 384 */                       jSONObject8.put("vod_play_url", join(arrayList, "$$$"));
/* 386 */                       JSONArray jSONArray2 = new JSONArray();
/* 387 */                       jSONArray2.put(jSONObject8);
/* 388 */                       JSONObject jSONObject9 = new JSONObject();
/* 389 */                       jSONObject9.put("list", jSONArray2);
/* 390 */                       return jSONObject9.toString();
                            } catch (Throwable th4) {
                                th = th4;
                                SpiderDebug.log("AppBJ detailContent error: " + String.valueOf(th));
                                return str;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            str = str2;
                            SpiderDebug.log("AppBJ detailContent error: " + String.valueOf(th));
                            return str;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        str = "";
                    }
                }

/* 399 */       public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    try {
                        String[] strArrSplit = str2.split("@");
/* 401 */               if (strArrSplit.length < 4) {
                            return "";
                        }
/* 402 */               String str3 = strArrSplit[0];
/* 403 */               String str4 = strArrSplit[1];
/* 404 */               String str5 = strArrSplit[2];
/* 405 */               String str6 = strArrSplit[3];
/* 407 */               JSONObject jSONObject = new JSONObject();
/* 408 */               if (str6.equals("virtual")) {
/* 409 */                   jSONObject.put("episodeIndex", String.valueOf(Integer.parseInt(str3) - 1));
/* 410 */                   jSONObject.put("id", Integer.parseInt(str5));
                        } else {
/* 412 */                   jSONObject.put("episodeId", str5);
/* 413 */                   jSONObject.put("id", str3);
                        }
/* 415 */               jSONObject.put("playerId", str4);
/* 416 */               jSONObject.put("source", 0);
/* 417 */               jSONObject.put("typeId", "M16");
/* 418 */               jSONObject.put("userId", this.userid);
/* 420 */               JSONObject jSONObject2 = new JSONObject(httpPost(this.host + "/api/v1/app/play/movieDetails", jSONObject.toString())).getJSONObject("data");
/* 426 */               String strOptString = new JSONObject(httpGet(this.host + "/api/v1/app/play/analysisMovieUrl?playerUrl=" + URLEncoder.encode(jSONObject2.optString("url"), "UTF-8").replace("+", "%20") + "&playerId=" + jSONObject2.optString("playerId"))).optString("data");
/* 428 */               JSONObject jSONObject3 = new JSONObject();
/* 429 */               jSONObject3.put("User-Agent", PLAY_UA);
/* 430 */               JSONObject jSONObject4 = new JSONObject();
/* 400 */               jSONObject4.put("jx", "0");
/* 400 */               jSONObject4.put("parse", "0");
/* 433 */               jSONObject4.put("url", strOptString);
/* 434 */               jSONObject4.put("header", jSONObject3);
/* 435 */               return jSONObject4.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppBJ playerContent error: " + String.valueOf(th));
                        return "";
                    }
                }
            }
