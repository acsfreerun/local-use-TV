            package com.github.catvod.spider;

            import android.content.Context;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.crawler.SpiderDebug;
            import java.io.ByteArrayOutputStream;
            import java.io.InputStream;
            import java.net.HttpURLConnection;
            import java.net.URL;
            import java.net.URLEncoder;
            import java.security.SecureRandom;
            import java.security.cert.X509Certificate;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.HashSet;
            import java.util.Iterator;
            import java.util.List;
            import java.util.Map;
            import java.util.Set;
            import java.util.UUID;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import javax.net.ssl.HostnameVerifier;
            import javax.net.ssl.HttpsURLConnection;
            import javax.net.ssl.SSLContext;
            import javax.net.ssl.SSLSession;
            import javax.net.ssl.SSLSocketFactory;
            import javax.net.ssl.TrustManager;
            import javax.net.ssl.X509TrustManager;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
/* 52 */    public class AppCarHome extends Spider {
                private static final String HOST = "https://v.autohome.com.cn";
                private static final String MOBILE_UA = "Mozilla/5.0 (Linux; Android 13; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36";
                private static final String M_HOST = "https://v.m.autohome.com.cn";
                private static final String PC_UA = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";
                private static final String SEARCH_API = "https://sou.api.autohome.com.cn/v1/search";
                private static final SSLSocketFactory TRUST_ALL;
                private static final String[][] CLASSES = {new String[]{"全部", "0"}, new String[]{"原创", "23"}, new String[]{"聊车评车", "1"}, new String[]{"新车", "5"}, new String[]{"汽车展示", "37"}, new String[]{"到店实拍", "21"}, new String[]{"美女", "2"}, new String[]{"街拍", "13"}, new String[]{"越野", "16"}, new String[]{"改装/性能", "28"}, new String[]{"用车养车", "29"}, new String[]{"游记", "7"}, new String[]{"车展", "24"}, new String[]{"带你懂行业", "42"}, new String[]{"摩托车", "19"}, new String[]{"二手车", "30"}, new String[]{"汽车金融", "35"}, new String[]{"自测数据", "34"}, new String[]{"正能量", "25"}, new String[]{"其他", "22"}};
                private static final Pattern P_INITIAL = Pattern.compile("<script[^>]*>\\s*window\\.__INITIAL_STATE__\\s*=\\s*(.*?);\\s*</script>", 32);
                private static final Pattern P_NUXT = Pattern.compile("<script[^>]*id=[\"']__NUXT_DATA__[\"'][^>]*>(.*?)</script>", 32);
                private static final Pattern P_A = Pattern.compile("<a[^>]*href=[\"']([^\"']+)[\"'][^>]*>(.*?)</a>", 34);
                private static final Pattern P_IMG = Pattern.compile("<img[^>]+(?:data-src|src)=[\"']([^\"']+)[\"']", 2);
                private static final Pattern P_DATA_SRC = Pattern.compile("data-src=[\"']([^\"']+)[\"']", 2);
                private static final Pattern P_TITLE_H4 = Pattern.compile("<h[1-6][^>]*class=[\"']?title[\"']?[^>]*>(.*?)</h[1-6]>", 34);
                private static final Pattern P_TITLE_P = Pattern.compile("<p[^>]*class=[\"']?video-title[\"']?[^>]*>(.*?)</p>", 34);
                private static final Pattern P_TITLE_DIV = Pattern.compile("<div[^>]*class=[\"']?title[\"']?[^>]*>(.*?)</div>", 34);
                private static final Pattern P_TAG = Pattern.compile("<[^>]+>");
                private static final Pattern P_TITLE_DETAIL = Pattern.compile("<title>(.*?)</title>", 34);
                private static final Pattern P_POSTER = Pattern.compile("poster=[\"']([^\"']+)[\"']", 2);
                private static final Pattern P_AUTHOR = Pattern.compile("<div[^>]*class=[\"']?author-name[\"']?[^>]*>(.*?)</div>", 34);
                private static final Pattern P_DESC = Pattern.compile("<meta[^>]*name=[\"']description[\"'][^>]*content=[\"']([^\"']+)[\"']", 34);
                private static final Pattern P_QUALITIES = Pattern.compile("\"qualities\"\\s*:\\s*\\[(.*?)\\]", 32);
                private static final Pattern P_COPY = Pattern.compile("\"desc\"\\s*:\\s*[\"']([^\"']+)[\"'].*?\"copy\"\\s*:\\s*[\"']([^\"']+)[\"']", 32);
                private static final Pattern P_PLAYURL = Pattern.compile("[\"']playurl[\"']\\s*:\\s*[\"']([^\"']+?\\.mp4[^\"']*)[\"']", 2);
                private static final Pattern P_MEDIA = Pattern.compile("[\"'](https?://[^\"']+\\.(?:mp4|m3u8)[^\"']*)[\"']", 2);
                private static final Pattern P_VIDEO_HREF = Pattern.compile("(/v_|\\.html|/j/|/video)", 2);
                private static final Pattern P_DIRECT = Pattern.compile("\\.(mp4|m3u8)", 2);
                private static final Pattern P_NEWSID = Pattern.compile("newsid=(\\d+)");
                private static final Map<String, String> BRIEF_PICS = new HashMap();
                private static final HostnameVerifier ALLOW_ALL = new HostnameVerifier() { // from class: com.github.catvod.spider.AppCarHome.1
                    @Override // javax.net.ssl.HostnameVerifier
                    public boolean verify(String str, SSLSession sSLSession) {
                        return true;
                    }
                };

                public void init(Context context, String str) {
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

                static {
                    SSLSocketFactory socketFactory = null;
                    try {
/* 95 */                SSLContext sSLContext = SSLContext.getInstance("TLS");
/* 96 */                sSLContext.init(null, new TrustManager[]{new X509TrustManager() { // from class: com.github.catvod.spider.AppCarHome.2
                            @Override // javax.net.ssl.X509TrustManager
                            public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
                            }

                            @Override // javax.net.ssl.X509TrustManager
                            public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
                            }

                            @Override // javax.net.ssl.X509TrustManager
/* 98 */                    public X509Certificate[] getAcceptedIssuers() {
/* 99 */                        return new X509Certificate[0];
                            }
                        }}, new SecureRandom());
/* 101 */               socketFactory = sSLContext.getSocketFactory();
                    } catch (Throwable unused) {
                    }
/* 104 */           TRUST_ALL = socketFactory;
                }

/* 114 */       private static String readAll(InputStream inputStream) {
                    try {
/* 115 */               ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/* 116 */               byte[] bArr = new byte[8192];
                        while (true) {
/* 118 */                   int i = inputStream.read(bArr);
                            if (i <= 0) {
/* 119 */                       return new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                    } catch (Throwable unused) {
/* 121 */               return "";
                    }
                }

/* 125 */       private static String fetch(String str, String str2, String str3, int i) {
                    HttpURLConnection httpURLConnection = null;
                    try {
/* 129 */               HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                        try {
/* 130 */                   if (httpURLConnection2 instanceof HttpsURLConnection) {
/* 131 */                       HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection2;
/* 132 */                       SSLSocketFactory sSLSocketFactory = TRUST_ALL;
                                if (sSLSocketFactory != null) {
                                    httpsURLConnection.setSSLSocketFactory(sSLSocketFactory);
                                }
/* 133 */                       httpsURLConnection.setHostnameVerifier(ALLOW_ALL);
                            }
/* 135 */                   httpURLConnection2.setRequestMethod("GET");
/* 136 */                   httpURLConnection2.setConnectTimeout(i);
/* 137 */                   httpURLConnection2.setReadTimeout(i);
/* 138 */                   httpURLConnection2.setInstanceFollowRedirects(true);
                            if (str2 == null) {
                                str2 = MOBILE_UA;
                            }
/* 139 */                   httpURLConnection2.setRequestProperty("User-Agent", str2);
/* 140 */                   httpURLConnection2.setRequestProperty("Accept", "*/*");
/* 141 */                   if (str3 != null && str3.length() > 0) {
                                httpURLConnection2.setRequestProperty("Referer", str3);
                            }
/* 142 */                   if (httpURLConnection2.getResponseCode() != 200) {
                                SpiderDebug.log("AppCarHome HTTP " + httpURLConnection2.getResponseCode() + " " + str);
                                if (httpURLConnection2 != null) {
                                    try {
/* 154 */                               httpURLConnection2.disconnect();
                                    } catch (Throwable unused) {
                                    }
                                }
/* 126 */                       return "";
                            }
/* 146 */                   String all = readAll(httpURLConnection2.getInputStream());
                            try {
/* 147 */                       httpURLConnection2.getInputStream().close();
                            } catch (Throwable unused2) {
                            }
                            if (httpURLConnection2 != null) {
                                try {
/* 154 */                           httpURLConnection2.disconnect();
                                } catch (Throwable unused3) {
                                }
                            }
                            return all;
                        } catch (Throwable th) {
                            th = th;
                            httpURLConnection = httpURLConnection2;
                            try {
                                SpiderDebug.log("AppCarHome fetch " + String.valueOf(th));
/* 126 */                       return "";
                            } finally {
                                if (httpURLConnection != null) {
                                    try {
                                        httpURLConnection.disconnect();
                                    } catch (Throwable unused4) {
                                    }
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }

/* 159 */       private static String enc(String str) {
                    try {
                        return URLEncoder.encode(str == null ? "" : str, "UTF-8");
                    } catch (Throwable unused) {
                        return str == null ? "" : str;
                    }
                }

/* 164 */       private static String stripTags(String str) {
                    return str == null ? "" : P_TAG.matcher(str).replaceAll("").replace(" ", " ").trim();
                }

/* 169 */       private static String fixUrl(String str, String str2) {
                    if (str == null) {
/* 170 */               return "";
                    }
/* 171 */           String strTrim = str.trim();
/* 172 */           if (strTrim.startsWith("//")) {
                        return "https:" + strTrim;
                    }
/* 173 */           if (strTrim.startsWith("http://") || strTrim.startsWith("https://")) {
                        return strTrim;
                    }
                    return strTrim.startsWith("/") ? str2 + strTrim : str2 + "/" + strTrim;
                }

/* 179 */       private static String m1(Matcher matcher) {
                    return matcher == null ? "" : matcher.group(1);
                }

/* 182 */       private static String str(JSONObject jSONObject, String str) {
                    String strOptString;
                    return (jSONObject == null || (strOptString = jSONObject.optString(str, "")) == null || "null".equals(strOptString)) ? "" : strOptString;
                }

/* 188 */       private static String first(JSONObject jSONObject, String... strArr) {
/* 189 */           for (String str : strArr) {
/* 190 */               String str2 = str(jSONObject, str);
/* 191 */               if (str2.length() > 0) {
                            return str2;
                        }
                    }
/* 193 */           return "";
                }

/* 196 */       private static void put(JSONObject jSONObject, String str, String str2) {
                    if (str2 == null) {
/* 197 */               str2 = "";
                    }
                    try {
                        jSONObject.put(str, str2);
                    } catch (Throwable unused) {
                    }
                }

/* 200 */       private static void put(JSONObject jSONObject, String str, Object obj) {
                    try {
/* 201 */               jSONObject.put(str, obj);
                    } catch (Throwable unused) {
                    }
                }

/* 205 */       private static void style(JSONObject jSONObject) {
                    try {
/* 206 */               JSONObject jSONObject2 = new JSONObject();
/* 207 */               put(jSONObject2, "type", "rect");
/* 208 */               jSONObject2.put("ratio", 1.77d);
/* 209 */               put(jSONObject, "style", jSONObject2);
                    } catch (Throwable unused) {
                    }
                }

/* 213 */       private static String join(List<String> list, String str) {
/* 214 */           StringBuilder sb = new StringBuilder();
/* 215 */           for (int i = 0; i < list.size(); i++) {
                        if (i > 0) {
/* 216 */                   sb.append(str);
                        }
/* 217 */               sb.append(list.get(i));
                    }
/* 219 */           return sb.toString();
                }

/* 226 */       public String homeContent(boolean z) {
                    try {
/* 227 */               JSONArray jSONArray = new JSONArray();
/* 228 */               JSONObject jSONObject = new JSONObject();
                        int i = 0;
                        while (true) {
/* 229 */                   String[][] strArr = CLASSES;
                            if (i < strArr.length) {
/* 230 */                       JSONObject jSONObject2 = new JSONObject();
/* 231 */                       put(jSONObject2, "type_name", strArr[i][0]);
/* 232 */                       put(jSONObject2, "type_id", strArr[i][1]);
/* 233 */                       jSONArray.put(jSONObject2);
/* 235 */                       JSONArray jSONArray2 = new JSONArray();
/* 236 */                       jSONArray2.put(nv("最新", "1"));
/* 237 */                       jSONArray2.put(nv("最热", "2"));
/* 238 */                       jSONArray2.put(nv("评论最多", "3"));
/* 239 */                       JSONObject jSONObject3 = new JSONObject();
/* 240 */                       put(jSONObject3, "key", "sort");
/* 241 */                       put(jSONObject3, "name", "排序");
/* 242 */                       put(jSONObject3, "value", jSONArray2);
/* 243 */                       JSONArray jSONArray3 = new JSONArray();
/* 244 */                       jSONArray3.put(jSONObject3);
/* 245 */                       put(jSONObject, strArr[i][1], jSONArray3);
                                i++;
                            } else {
/* 247 */                       JSONObject jSONObject4 = new JSONObject();
/* 248 */                       put(jSONObject4, "class", jSONArray);
/* 249 */                       put(jSONObject4, "filters", jSONObject);
/* 250 */                       return jSONObject4.toString();
                            }
                        }
                    } catch (Throwable th) {
                        SpiderDebug.log("AppCarHome home " + String.valueOf(th));
/* 253 */               return "";
                    }
                }

/* 257 */       private static JSONObject nv(String str, String str2) {
/* 258 */           JSONObject jSONObject = new JSONObject();
/* 259 */           put(jSONObject, "n", str);
/* 260 */           put(jSONObject, "v", str2);
                    return jSONObject;
                }

/* 265 */       public String homeVideoContent() {
/* 266 */           return categoryContent("0", "1", false, new HashMap<>());
                }

/* 272 */       public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    String strGroup;
                    String str3;
                    ArrayList arrayList = new ArrayList();
/* 274 */           HashSet hashSet = new HashSet();
/* 278 */           String strTrim = (map == null || (str3 = map.get("sort")) == null || str3.trim().length() <= 0) ? "1" : str3.trim();
/* 280 */           String str4 = str == null ? "0" : str;
/* 276 */           String str5 = str2 != null ? str2 : "1";
                    try {
/* 284 */               String strFetch = fetch("https://v.m.autohome.com.cn/general/" + str4 + "-" + str5 + "-" + strTrim, MOBILE_UA, null, 5000);
/* 285 */               if (strFetch.length() > 0) {
/* 287 */                   Matcher matcher = P_INITIAL.matcher(strFetch);
/* 288 */                   if (matcher.find()) {
                                strGroup = matcher.group(1);
                            } else {
/* 290 */                       Matcher matcher2 = P_NUXT.matcher(strFetch);
/* 291 */                       strGroup = matcher2.find() ? matcher2.group(1) : "";
                            }
/* 293 */                   if (strGroup.length() > 0) {
                                try {
/* 294 */                           walk(new JSONObject(strGroup), arrayList, hashSet);
                                } catch (Throwable unused) {
                                }
                            }
/* 297 */                   if (arrayList.isEmpty()) {
                                parseHtmlList(strFetch, arrayList, hashSet);
                            }
                        }
/* 299 */               JSONObject jSONObject = new JSONObject();
/* 300 */               JSONArray jSONArray = new JSONArray();
/* 301 */               for (int i = 0; i < arrayList.size(); i++) {
                            jSONArray.put(arrayList.get(i));
                        }
/* 302 */               put(jSONObject, "list", jSONArray);
/* 303 */               jSONObject.put("page", Integer.parseInt(str5));
/* 304 */               jSONObject.put("pagecount", 99);
/* 305 */               jSONObject.put("limit", 20);
/* 306 */               jSONObject.put("total", 999);
/* 307 */               return jSONObject.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppCarHome category " + String.valueOf(th));
                        try {
/* 311 */                   JSONObject jSONObject2 = new JSONObject();
/* 312 */                   put(jSONObject2, "list", new JSONArray());
/* 313 */                   jSONObject2.put("page", 1);
/* 314 */                   jSONObject2.put("pagecount", 99);
/* 315 */                   jSONObject2.put("limit", 20);
/* 316 */                   jSONObject2.put("total", 999);
/* 317 */                   return jSONObject2.toString();
                        } catch (Throwable unused2) {
                            return "";
                        }
                    }
                }

/* 323 */       private static void walk(Object obj, List<JSONObject> list, Set<String> set) {
                    String strFirst;
                    String strFirst2;
                    String strFirst3;
                    String str;
                    String strFirst4;
/* 324 */           if (obj instanceof JSONObject) {
/* 325 */               JSONObject jSONObject = (JSONObject) obj;
/* 326 */               JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("show");
                        if (jSONObjectOptJSONObject != null) {
/* 329 */                   JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("other");
/* 330 */                   JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("hot");
/* 331 */                   String strFirst5 = first(jSONObjectOptJSONObject, "title", "videotitle", "Title");
/* 332 */                   strFirst = first(jSONObjectOptJSONObject, "img_url", "vertical_img_url", "cover", "pic");
/* 333 */                   strFirst2 = first(jSONObjectOptJSONObject, "item_key", "vid", "id");
/* 334 */                   if (strFirst2.length() == 0 && jSONObjectOptJSONObject2 != null) {
                                strFirst2 = str(jSONObjectOptJSONObject2, "item_key");
                            }
/* 335 */                   strFirst3 = first(jSONObjectOptJSONObject2, "duration");
/* 336 */                   if (strFirst3.length() == 0) {
                                strFirst3 = str(jSONObjectOptJSONObject, "duration");
                            }
/* 337 */                   String strFirst6 = first(jSONObjectOptJSONObject3, "play");
/* 338 */                   if (strFirst6.length() == 0 && jSONObjectOptJSONObject2 != null) {
/* 328 */                       strFirst6 = str(jSONObjectOptJSONObject2, "playcount");
                            }
                            strFirst4 = strFirst6;
                            str = strFirst5;
                        } else {
/* 340 */                   String strFirst7 = first(jSONObject, "title", "videotitle", "Title");
/* 341 */                   strFirst = first(jSONObject, "cover", "img", "pic", "image", "Cover");
/* 342 */                   strFirst2 = first(jSONObject, "videoid", "vid", "id", "url", "VideoId");
/* 343 */                   strFirst3 = first(jSONObject, "duration", "Duration");
                            str = strFirst7;
/* 344 */                   strFirst4 = first(jSONObject, "playcount", "playCount", "PlayCount");
                        }
                        String str2 = strFirst3;
                        String str3 = strFirst2;
                        String str4 = strFirst;
/* 346 */               if (str.length() > 0 && str4.length() > 0 && str3.length() > 0) {
/* 347 */                   addVideo(list, set, str, str4, str3, str2, strFirst4);
                        }
/* 349 */               Iterator<String> itKeys = jSONObject.keys();
/* 350 */               while (itKeys != null && itKeys.hasNext()) {
/* 352 */                   walk(jSONObject.opt(itKeys.next()), list, set);
                        }
                        return;
                    }
/* 354 */           if (obj instanceof JSONArray) {
/* 355 */               JSONArray jSONArray = (JSONArray) obj;
/* 356 */               for (int i = 0; i < jSONArray.length(); i++) {
                            walk(jSONArray.opt(i), list, set);
                        }
                    }
                }

/* 361 */       private static void addVideo(List<JSONObject> list, Set<String> set, String str, String str2, String str3, String str4, String str5) {
                    String str6;
/* 362 */           String strValueOf = String.valueOf(str3);
/* 363 */           String strValueOf2 = String.valueOf(str2);
/* 364 */           if (strValueOf.length() < 3 || isAllAlpha(strValueOf) || strValueOf2.indexOf("usercenter") >= 0) {
                        return;
                    }
/* 365 */           int iLastIndexOf = strValueOf.lastIndexOf(45);
/* 366 */           String strSubstring = iLastIndexOf >= 0 ? strValueOf.substring(iLastIndexOf + 1) : strValueOf;
/* 367 */           if (set.contains(strSubstring)) {
                        return;
                    }
/* 368 */           set.add(strSubstring);
/* 369 */           if (!strValueOf2.startsWith("http")) {
                        strValueOf2 = fixUrl(strValueOf2, M_HOST);
                    }
/* 372 */           if (strValueOf.indexOf("autohome.com.cn") < 0) {
/* 374 */               strValueOf = strSubstring.length() == 32 ? "https://v.m.autohome.com.cn/j/" + strSubstring : "https://v.m.autohome.com.cn/v-" + strSubstring + ".html";
                    }
/* 377 */           if (str4 != null && str4.length() > 0) {
                        try {
/* 379 */                   int i = Integer.parseInt(str4.trim());
                            if (i > 100) {
/* 380 */                       str6 = String.format("%02d:%02d", Integer.valueOf(i / 60), Integer.valueOf(i % 60));
                                str4 = str6;
                            }
                        } catch (Throwable unused) {
                        }
                    } else if (str5 != null && str5.length() > 0) {
                        try {
/* 385 */                   long j = Long.parseLong(str5.trim());
/* 386 */                   str6 = j > 10000 ? String.format("%.1f万次", Double.valueOf(j / 10000.0d)) : j + "次";
                            str4 = str6;
                        } catch (Throwable unused2) {
                            str4 = str5;
                        }
                    } else {
/* 390 */               str4 = "";
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
/* 391 */               put(jSONObject, "vod_id", strValueOf);
/* 392 */               put(jSONObject, "vod_name", stripTags(str));
/* 393 */               put(jSONObject, "vod_pic", strValueOf2);
/* 394 */               put(jSONObject, "vod_remarks", str4);
/* 395 */               style(jSONObject);
/* 396 */               list.add(jSONObject);
/* 397 */               BRIEF_PICS.put(strValueOf, strValueOf2);
                    } catch (Throwable unused3) {
                    }
                }

/* 401 */       private static boolean isAllAlpha(String str) {
/* 402 */           for (int i = 0; i < str.length(); i++) {
/* 403 */               char cCharAt = str.charAt(i);
                        if ((cCharAt < 'a' || cCharAt > 'z') && (cCharAt < 'A' || cCharAt > 'Z')) {
                            return false;
                        }
                    }
                    return str.length() > 0;
                }

/* 410 */       private static void parseHtmlList(String str, List<JSONObject> list, Set<String> set) {
                    String strGroup;
                    String strStripTags;
/* 411 */           Matcher matcher = P_A.matcher(str);
/* 412 */           while (matcher.find()) {
/* 413 */               String strGroup2 = matcher.group(1);
/* 414 */               String strGroup3 = matcher.group(2);
/* 415 */               if (P_VIDEO_HREF.matcher(strGroup2).find()) {
/* 416 */                   String strFixUrl = fixUrl(strGroup2, M_HOST);
/* 417 */                   if (!set.contains(strFixUrl)) {
/* 419 */                       Matcher matcher2 = P_DATA_SRC.matcher(strGroup3);
/* 420 */                       Matcher matcher3 = P_IMG.matcher(strGroup3);
/* 422 */                       if (matcher2.find()) {
                                    strGroup = matcher2.group(1);
                                } else {
/* 423 */                           strGroup = matcher3.find() ? matcher3.group(1) : "";
                                }
/* 424 */                       if (strGroup.length() != 0) {
/* 425 */                           String strFixUrl2 = fixUrl(strGroup, M_HOST);
                                    int i = 0;
/* 428 */                           Matcher[] matcherArr = {P_TITLE_H4.matcher(strGroup3), P_TITLE_P.matcher(strGroup3), P_TITLE_DIV.matcher(strGroup3)};
                                    while (true) {
                                        if (i >= 3) {
                                            strStripTags = "";
                                            break;
                                        } else {
/* 430 */                                   if (matcherArr[i].find()) {
                                                strStripTags = stripTags(matcherArr[i].group(1));
                                                break;
                                            }
                                            i++;
                                        }
                                    }
/* 432 */                           if (strStripTags.length() == 0) {
                                        strStripTags = stripTags(strGroup3);
                                    }
/* 433 */                           if (strStripTags.length() != 0) {
/* 434 */                               set.add(strFixUrl);
                                        try {
/* 436 */                                   JSONObject jSONObject = new JSONObject();
/* 437 */                                   put(jSONObject, "vod_id", strFixUrl);
/* 438 */                                   put(jSONObject, "vod_name", strStripTags);
/* 439 */                                   put(jSONObject, "vod_pic", strFixUrl2);
/* 440 */                                   put(jSONObject, "vod_remarks", "");
/* 441 */                                   style(jSONObject);
/* 442 */                                   list.add(jSONObject);
/* 443 */                                   BRIEF_PICS.put(strFixUrl, strFixUrl2);
                                        } catch (Throwable unused) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

/* 451 */       private static final class Hit {
                    double dur;
                    String jump;
                    String pic;
                    String remarks;
                    String title;

/* 452 */           Hit(String str, String str2, String str3, String str4, double d) {
                        this.title = str;
                        this.pic = str2;
                        this.jump = str3;
                        this.remarks = str4;
                        this.dur = d;
                    }
                }

/* 457 */       public String searchContent(String str, boolean z) {
/* 458 */           return searchContent(str, z, "1");
                }

                /* JADX WARN: Code duplicated, block: B:117:0x02da  */
                /* JADX WARN: Code duplicated, block: B:126:0x0314 A[Catch: all -> 0x0395, LOOP:4: B:124:0x030e->B:126:0x0314, LOOP_END, TryCatch #2 {all -> 0x0395, blocks: (B:123:0x0308, B:124:0x030e, B:126:0x0314, B:127:0x034d, B:131:0x0363, B:135:0x0372, B:139:0x0384, B:138:0x0380, B:130:0x035d), top: B:149:0x0308 }] */
                /* JADX WARN: Code duplicated, block: B:129:0x035b  */
                /* JADX WARN: Code duplicated, block: B:130:0x035d A[Catch: all -> 0x0395, TryCatch #2 {all -> 0x0395, blocks: (B:123:0x0308, B:124:0x030e, B:126:0x0314, B:127:0x034d, B:131:0x0363, B:135:0x0372, B:139:0x0384, B:138:0x0380, B:130:0x035d), top: B:149:0x0308 }] */
                /* JADX WARN: Code duplicated, block: B:133:0x036e  */
                /* JADX WARN: Code duplicated, block: B:134:0x0370  */
                /* JADX WARN: Code duplicated, block: B:137:0x037d  */
                /* JADX WARN: Code duplicated, block: B:138:0x0380 A[Catch: all -> 0x0395, TryCatch #2 {all -> 0x0395, blocks: (B:123:0x0308, B:124:0x030e, B:126:0x0314, B:127:0x034d, B:131:0x0363, B:135:0x0372, B:139:0x0384, B:138:0x0380, B:130:0x035d), top: B:149:0x0308 }] */
/* 462 */       public String searchContent(String str, boolean z, String str2) {
                    int i;
                    JSONArray jSONArray;
                    int i2;
                    int i3;
                    int i4;
                    int size;
                    int i5;
                    JSONObject jSONObjectOptJSONObject;
                    int iOptInt;
                    double d;
                    Set set;
                    String str3;
                    String str4;
                    String str5;
                    double d2;
                    JSONArray jSONArrayOptJSONArray;
/* 463 */           String str6 = "play";
                    String str7 = "0";
                    String str8 = "pc";
                    ArrayList arrayList = new ArrayList();
/* 464 */           Set hashSet = new HashSet();
                    int i6 = 0;
/* 466 */           String str9 = str == null ? "" : str;
                    int i7 = 1;
                    while (i7 <= 15) {
                        int i8 = (i7 - 1) * 21;
                        try {
/* 469 */                   JSONObject jSONObject = new JSONObject();
/* 466 */                   put(jSONObject, "chl", "");
                            put(jSONObject, "plat", str8);
                            put(jSONObject, "pf", str8);
/* 466 */                   put(jSONObject, "bbsId", "");
                            put(jSONObject, "q", str9);
/* 472 */                   jSONObject.put("offset", i8);
                            jSONObject.put("size", 21);
/* 473 */                   put(jSONObject, "modify", str7);
                            jSONObject.put("cityid", 110100);
/* 474 */                   put(jSONObject, "version", "1.0.1");
                            jSONObject.put("box_count", i6);
/* 480 */                   String strFetch = fetch("https://sou.api.autohome.com.cn/v1/search?uuid=" + enc(UUID.randomUUID().toString()) + "&source=pc&is_base_exp=0&modify=0&q=" + enc(str9) + "&pid=90300022&offset=" + i8 + "&size=21&page=" + i7 + "&ext=" + enc(jSONObject.toString()), PC_UA, "https://sou.autohome.com.cn/", 8000);
/* 481 */                   if (strFetch.length() == 0) {
                                break;
                            }
/* 483 */                   JSONObject jSONObjectOptJSONObject2 = new JSONObject(strFetch).optJSONObject("result");
/* 484 */                   JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2 == null ? null : jSONObjectOptJSONObject2.optJSONArray("itemlist");
/* 485 */                   if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() == 0) {
                                break;
                                break;
                            }
                            int i9 = 0;
/* 487 */                   while (i9 < jSONArrayOptJSONArray2.length()) {
/* 488 */                       JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i9);
                                if (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("iteminfo")) == null || !((iOptInt = jSONObjectOptJSONObject.optInt("biz_type", -1)) == 3 || iOptInt == 14)) {
                                    str3 = str6;
                                    str7 = str7;
                                    str8 = str8;
                                    set = hashSet;
                                } else {
/* 494 */                           JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("data");
/* 495 */                           JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4 == null ? null : jSONObjectOptJSONObject4.optJSONObject("show");
                                    if (jSONObjectOptJSONObject5 != null) {
/* 497 */                               String strStripTags = stripTags(str(jSONObjectOptJSONObject5, "title"));
/* 498 */                               String str10 = str(jSONObjectOptJSONObject5, "img_url");
/* 499 */                               if (str10.length() == 0 && (jSONArrayOptJSONArray = jSONObjectOptJSONObject5.optJSONArray("graphic_img_list")) != null && jSONArrayOptJSONArray.length() > 0) {
                                            str10 = jSONArrayOptJSONArray.optString(i6);
                                        }
/* 503 */                               if (strStripTags.length() != 0 && str10.length() != 0) {
/* 504 */                                   String strFirst = first(jSONObjectOptJSONObject5, "jump_url2", "jump_url");
/* 505 */                                   if (strFirst.startsWith("autohome://")) {
/* 506 */                                       Matcher matcher = P_NEWSID.matcher(strFirst);
/* 507 */                                       if (matcher.find()) {
                                                    strFirst = "https://chejiahao.m.autohome.com.cn/info/" + matcher.group(1);
                                                }
                                            }
/* 509 */                                   if (strFirst.startsWith("http") && !hashSet.contains(strFirst)) {
/* 510 */                                       hashSet.add(strFirst);
                                                try {
/* 514 */                                           String str11 = str(jSONObjectOptJSONObject, "rank_info");
/* 515 */                                           JSONObject jSONObject2 = str11.length() > 0 ? new JSONObject(str11) : null;
                                                    if (jSONObject2 != null) {
                                                        try {
/* 517 */                                                   d2 = Double.parseDouble(String.valueOf(jSONObject2.opt("video_duration")));
                                                        } catch (Throwable unused) {
                                                            d2 = 0.0d;
                                                        }
                                                    } else {
                                                        d2 = 0.0d;
                                                    }
                                                    d = d2;
                                                } catch (Throwable unused2) {
                                                    d = 0.0d;
                                                }
                                                if (d > 0.0d) {
                                                    int i10 = (int) d;
                                                    set = hashSet;
                                                    str3 = str6;
/* 523 */                                           str4 = String.format("%02d:%02d", Integer.valueOf(i10 / 60), Integer.valueOf(i10 % 60));
                                                } else {
                                                    set = hashSet;
                                                    try {
/* 526 */                                               JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject4.optJSONObject("hot");
/* 527 */                                               long j = Long.parseLong(str(jSONObjectOptJSONObject6, str6).trim().length() > 0 ? str(jSONObjectOptJSONObject6, str6).trim() : str7);
                                                        if (j <= 10000) {
                                                            str3 = str6;
                                                            try {
                                                                str5 = j + "次";
                                                            } catch (Throwable unused3) {
/* 466 */                                                       str4 = "";
                                                            }
                                                        } else {
                                                            try {
                                                                str3 = str6;
                                                                try {
                                                                    Object[] objArr = new Object[1];
                                                                    try {
                                                                        objArr[0] = Double.valueOf(j / 10000.0d);
/* 528 */                                                               str5 = String.format("%.1f万次", objArr);
                                                                    } catch (Throwable unused4) {
/* 466 */                                                               str4 = "";
                                                                    }
                                                                } catch (Throwable unused5) {
/* 466 */                                                           str4 = "";
/* 532 */                                                           arrayList.add(new Hit(strStripTags, str10.replace("120x90_0_", ""), strFirst, str4, d));
                                                                    i9++;
                                                                    str6 = str3;
                                                                    str7 = str7;
                                                                    str8 = str8;
                                                                    hashSet = set;
                                                                    i6 = 0;
                                                                }
                                                            } catch (Throwable unused6) {
                                                                str3 = str6;
                                                            }
                                                        }
                                                        str4 = str5;
                                                    } catch (Throwable unused7) {
                                                        str3 = str6;
                                                    }
                                                }
                                                try {
/* 532 */                                           arrayList.add(new Hit(strStripTags, str10.replace("120x90_0_", ""), strFirst, str4, d));
                                                } catch (Throwable th) {
                                                    th = th;
                                                    SpiderDebug.log("AppCarHome search " + String.valueOf(th));
/* 539 */                                           for (i = 1; i < arrayList.size(); i++) {
/* 540 */                                               Hit hit = (Hit) arrayList.get(i);
                                                        i5 = i - 1;
                                                        while (i5 >= 0) {
/* 543 */                                                   arrayList.set(i5 + 1, (Hit) arrayList.get(i5));
                                                            i5--;
                                                        }
/* 546 */                                               arrayList.set(i5 + 1, hit);
                                                    }
/* 549 */                                           jSONArray = new JSONArray();
/* 550 */                                           for (i2 = 0; i2 < arrayList.size(); i2++) {
/* 551 */                                               Hit hit2 = (Hit) arrayList.get(i2);
/* 552 */                                               JSONObject jSONObject3 = new JSONObject();
/* 553 */                                               put(jSONObject3, "vod_id", hit2.jump);
/* 554 */                                               put(jSONObject3, "vod_name", hit2.title);
/* 555 */                                               put(jSONObject3, "vod_pic", hit2.pic);
/* 556 */                                               put(jSONObject3, "vod_remarks", hit2.remarks);
/* 557 */                                               style(jSONObject3);
/* 558 */                                               jSONArray.put(jSONObject3);
/* 559 */                                               BRIEF_PICS.put(hit2.jump, hit2.pic);
                                                    }
/* 561 */                                           JSONObject jSONObject4 = new JSONObject();
/* 562 */                                           put(jSONObject4, "list", jSONArray);
                                                    if (str2 == null) {
                                                        i3 = 1;
                                                    } else {
                                                        i3 = Integer.parseInt(str2);
                                                    }
/* 563 */                                           jSONObject4.put("page", i3);
                                                    if (arrayList.isEmpty()) {
                                                        i4 = 1;
                                                    } else {
                                                        i4 = 99;
                                                    }
/* 564 */                                           jSONObject4.put("pagecount", i4);
                                                    if (arrayList.isEmpty()) {
                                                        size = 20;
                                                    } else {
                                                        size = arrayList.size();
                                                    }
/* 565 */                                           jSONObject4.put("limit", size);
/* 566 */                                           jSONObject4.put("total", arrayList.size());
/* 567 */                                           return jSONObject4.toString();
                                                }
                                            }
                                        }
                                    }
                                    str3 = str6;
                                    str7 = str7;
                                    str8 = str8;
                                    set = hashSet;
                                }
                                i9++;
                                str6 = str3;
                                str7 = str7;
                                str8 = str8;
                                hashSet = set;
                                i6 = 0;
                            }
                            i7++;
                            hashSet = hashSet;
                            i6 = 0;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
/* 539 */           while (i < arrayList.size()) {
/* 540 */               Hit hit3 = (Hit) arrayList.get(i);
                        i5 = i - 1;
                        while (i5 >= 0 && ((Hit) arrayList.get(i5)).dur < hit3.dur) {
/* 543 */                   arrayList.set(i5 + 1, (Hit) arrayList.get(i5));
                            i5--;
                        }
/* 546 */               arrayList.set(i5 + 1, hit3);
                    }
                    try {
/* 549 */               jSONArray = new JSONArray();
/* 550 */               while (i2 < arrayList.size()) {
/* 551 */                   Hit hit4 = (Hit) arrayList.get(i2);
/* 552 */                   JSONObject jSONObject5 = new JSONObject();
/* 553 */                   put(jSONObject5, "vod_id", hit4.jump);
/* 554 */                   put(jSONObject5, "vod_name", hit4.title);
/* 555 */                   put(jSONObject5, "vod_pic", hit4.pic);
/* 556 */                   put(jSONObject5, "vod_remarks", hit4.remarks);
/* 557 */                   style(jSONObject5);
/* 558 */                   jSONArray.put(jSONObject5);
/* 559 */                   BRIEF_PICS.put(hit4.jump, hit4.pic);
                        }
/* 561 */               JSONObject jSONObject6 = new JSONObject();
/* 562 */               put(jSONObject6, "list", jSONArray);
                        if (str2 == null) {
                            i3 = 1;
                        } else {
                            i3 = Integer.parseInt(str2);
                        }
/* 563 */               jSONObject6.put("page", i3);
                        if (arrayList.isEmpty()) {
                            i4 = 1;
                        } else {
                            i4 = 99;
                        }
/* 564 */               jSONObject6.put("pagecount", i4);
                        if (arrayList.isEmpty()) {
                            size = 20;
                        } else {
                            size = arrayList.size();
                        }
/* 565 */               jSONObject6.put("limit", size);
/* 566 */               jSONObject6.put("total", arrayList.size());
/* 567 */               return jSONObject6.toString();
                    } catch (Throwable unused8) {
/* 466 */               return "";
                    }
                }

                /* JADX WARN: Code duplicated, block: B:79:0x01c7  */
                /* JADX WARN: Code duplicated, block: B:81:0x01d1  */
                /* JADX WARN: Code duplicated, block: B:83:0x01da  */
/* 574 */       public String detailContent(List<String> list) {
                    String strFixUrl;
                    String strStripTags;
                    String strStripTags2;
                    Map<String, String> map;
                    String str;
                    String strTrim;
/* 575 */           String str2 = (list == null || list.isEmpty()) ? "" : list.get(0);
/* 576 */           String str3 = str2.split("#")[0].split("\\?")[0];
/* 577 */           String str4 = "汽车之家视频";
/* 579 */           ArrayList arrayList = new ArrayList();
                    try {
/* 582 */               String strFetch = fetch(str3.replace("www.autohome.com.cn", "m.autohome.com.cn"), MOBILE_UA, "https://v.m.autohome.com.cn/", 3000);
/* 583 */               if (strFetch.length() <= 0) {
/* 575 */                   strFixUrl = "";
                            strStripTags = strFixUrl;
                            strStripTags2 = strStripTags;
                        } else {
/* 584 */                   Matcher matcher = P_TITLE_DETAIL.matcher(strFetch);
                            char c = 1;
/* 585 */                   if (matcher.find()) {
/* 588 */                       String[] strArrSplit = stripTags(matcher.group(1)).split("\\|");
/* 590 */                       if (strArrSplit.length <= 1 || strArrSplit[1].trim().length() <= 0) {
/* 591 */                           strTrim = strArrSplit.length > 0 ? strArrSplit[0].split("-")[0].trim() : "";
                                } else {
                                    strTrim = strArrSplit[1].trim();
                                }
/* 592 */                       if (strTrim.length() > 0) {
                                    str4 = strTrim;
                                }
                            }
/* 594 */                   Matcher matcher2 = P_POSTER.matcher(strFetch);
/* 595 */                   strFixUrl = matcher2.find() ? fixUrl(matcher2.group(1), M_HOST) : "";
                            try {
/* 596 */                       Matcher matcher3 = P_AUTHOR.matcher(strFetch);
/* 597 */                       strStripTags = matcher3.find() ? stripTags(matcher3.group(1)) : "";
                                try {
/* 598 */                           Matcher matcher4 = P_DESC.matcher(strFetch);
/* 599 */                           strStripTags2 = matcher4.find() ? stripTags(matcher4.group(1)) : "";
                                    try {
/* 601 */                               Matcher matcher5 = P_QUALITIES.matcher(strFetch);
/* 602 */                               if (matcher5.find()) {
/* 603 */                                   ArrayList arrayList2 = new ArrayList();
/* 604 */                                   Matcher matcher6 = P_COPY.matcher(matcher5.group(1));
/* 605 */                                   while (matcher6.find()) {
                                                arrayList2.add(new String[]{matcher6.group(1), matcher6.group(2)});
                                            }
/* 606 */                                   int size = arrayList2.size() - 1;
                                            while (size >= 0) {
                                                arrayList.add(((String[]) arrayList2.get(size))[0] + "(秒播)$" + ((String[]) arrayList2.get(size))[c]);
                                                size--;
                                                c = 1;
                                            }
                                        }
/* 610 */                               if (arrayList.isEmpty()) {
/* 612 */                                   Matcher matcher7 = P_PLAYURL.matcher(strFetch);
/* 613 */                                   String strReplace = matcher7.find() ? matcher7.group(1).replace("\\/", "/") : "";
/* 614 */                                   if (strReplace.length() == 0) {
/* 615 */                                       Matcher matcher8 = P_MEDIA.matcher(strFetch);
/* 616 */                                       if (matcher8.find()) {
                                                    strReplace = matcher8.group(1);
                                                }
                                            }
/* 618 */                                   if (strReplace.length() > 0) {
/* 620 */                                       arrayList.add("标清极速(0秒起播)$" + fixUrl(strReplace, M_HOST));
                                            }
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        SpiderDebug.log("AppCarHome detail " + String.valueOf(th));
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
/* 575 */                           strStripTags2 = "";
                                }
                            } catch (Throwable th3) {
                                th = th3;
/* 575 */                       strStripTags = "";
                                strStripTags2 = strStripTags;
                                SpiderDebug.log("AppCarHome detail " + String.valueOf(th));
/* 627 */                       if (strFixUrl.length() == 0) {
/* 628 */                           map = BRIEF_PICS;
                                    str = map.get(str3);
                                    if (str == null) {
/* 629 */                               str = map.get(str2);
                                    }
                                    if (str != null) {
                                        strFixUrl = str;
                                    }
                                }
/* 632 */                       arrayList.add("1080P$" + str3);
/* 634 */                       JSONObject jSONObject = new JSONObject();
/* 635 */                       put(jSONObject, "vod_id", str3);
/* 636 */                       put(jSONObject, "vod_name", str4);
/* 637 */                       put(jSONObject, "vod_pic", strFixUrl);
/* 638 */                       put(jSONObject, "vod_actor", strStripTags);
/* 639 */                       put(jSONObject, "vod_content", strStripTags2);
/* 640 */                       put(jSONObject, "vod_play_from", "汽车之家");
/* 641 */                       put(jSONObject, "vod_play_url", join(arrayList, "#"));
/* 642 */                       JSONArray jSONArray = new JSONArray();
/* 643 */                       jSONArray.put(jSONObject);
/* 644 */                       JSONObject jSONObject2 = new JSONObject();
/* 645 */                       put(jSONObject2, "list", jSONArray);
/* 646 */                       return jSONObject2.toString();
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
/* 575 */               strFixUrl = "";
                        strStripTags = strFixUrl;
                    }
/* 627 */           if (strFixUrl.length() == 0) {
/* 628 */               map = BRIEF_PICS;
                        str = map.get(str3);
                        if (str == null) {
/* 629 */                   str = map.get(str2);
                        }
                        if (str != null) {
                            strFixUrl = str;
                        }
                    }
/* 632 */           arrayList.add("1080P$" + str3);
                    try {
/* 634 */               JSONObject jSONObject3 = new JSONObject();
/* 635 */               put(jSONObject3, "vod_id", str3);
/* 636 */               put(jSONObject3, "vod_name", str4);
/* 637 */               put(jSONObject3, "vod_pic", strFixUrl);
/* 638 */               put(jSONObject3, "vod_actor", strStripTags);
/* 639 */               put(jSONObject3, "vod_content", strStripTags2);
/* 640 */               put(jSONObject3, "vod_play_from", "汽车之家");
/* 641 */               put(jSONObject3, "vod_play_url", join(arrayList, "#"));
/* 642 */               JSONArray jSONArray2 = new JSONArray();
/* 643 */               jSONArray2.put(jSONObject3);
/* 644 */               JSONObject jSONObject4 = new JSONObject();
/* 645 */               put(jSONObject4, "list", jSONArray2);
/* 646 */               return jSONObject4.toString();
                    } catch (Throwable unused) {
/* 575 */               return "";
                    }
                }

/* 653 */       public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    if (str2 == null) {
                        str2 = "";
                    }
                    try {
/* 656 */               JSONObject jSONObject = new JSONObject();
/* 657 */               put(jSONObject, "User-Agent", MOBILE_UA);
/* 654 */               put(jSONObject, "Referer", "https://v.m.autohome.com.cn/");
/* 659 */               String str3 = str2.split("\\?")[0];
/* 660 */               if (str2.startsWith("http") && P_DIRECT.matcher(str3).find()) {
/* 661 */                   JSONObject jSONObject2 = new JSONObject();
/* 662 */                   jSONObject2.put("parse", 0);
/* 663 */                   put(jSONObject2, "url", str2);
/* 664 */                   put(jSONObject2, "header", jSONObject);
/* 665 */                   return jSONObject2.toString();
                        }
/* 667 */               JSONObject jSONObject3 = new JSONObject();
/* 668 */               put(jSONObject3, "User-Agent", PC_UA);
/* 654 */               put(jSONObject3, "Referer", "https://v.autohome.com.cn/");
/* 670 */               String strReplace = str2.replace("v.m.autohome.com.cn", "v.autohome.com.cn");
/* 671 */               JSONObject jSONObject4 = new JSONObject();
/* 672 */               jSONObject4.put("parse", 1);
/* 673 */               jSONObject4.put("jx", 0);
/* 674 */               put(jSONObject4, "url", strReplace);
/* 676 */               put(jSONObject4, "header", jSONObject3);
/* 677 */               return jSONObject4.toString();
                    } catch (Throwable unused) {
                        return "";
                    }
                }
            }
