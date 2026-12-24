            package com.github.catvod.spider;

            import android.content.Context;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.crawler.SpiderDebug;
            import java.io.ByteArrayOutputStream;
            import java.io.InputStream;
            import java.net.HttpURLConnection;
            import java.net.URL;
            import java.net.URLDecoder;
            import java.net.URLEncoder;
            import java.nio.charset.StandardCharsets;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.List;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
/* 67 */    public class AppSHOWTV extends Spider {
                private static final String B64C = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
                private static final String BASE = "https://showtv22.top/mobile";
                private static final String HOST = "https://showtv22.top";
                private static String SITE = "https://showtv22.top";
                private static final int TIMEOUT = 20000;
                private static final String UA = "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36";
                private static final String[] CAT_IDS = {"1", "2", "3", "4", "5"};
                private static final String[] CAT_NAMES = {"电影", "剧集", "综艺", "时事", "动漫"};
                private static final Pattern RE_ITEM = Pattern.compile("<a\\s+href=[\"']shplay\\.php\\?id=(\\d+)[\"'][^>]*>\\s*<img([^>]*)>", 2);
                private static final Pattern RE_IMG_SRC = Pattern.compile("src=[\"']([^\"']+)[\"']");
                private static final Pattern RE_IMG_ALT = Pattern.compile("alt=[\"']([^\"']*)[\"']");
                private static final Pattern RE_PAGE = Pattern.compile("page=(\\d+)");
                private static final Pattern RE_EP = Pattern.compile("<a\\s+href=[\"']shplay\\.php\\?id=(\\d+)(?:&(?:amp;)?idd=(\\d+))?[\"'][^>]*>([^<]+)</a>", 2);
                private static final Pattern RE_TITLE = Pattern.compile("class=[\"']tagline[\"'][^>]*>\\s*#?([^<]+)");
                private static final Pattern RE_DESC = Pattern.compile("og:description\"\\s+content=\"([^\"]+)\"");
                private static final Pattern RE_ACTOR = Pattern.compile("주연\\s*:\\s*<span>([^<]*)</span>");
                private static final Pattern RE_DIRECTOR = Pattern.compile("감독\\s*:\\s*<span>([^<]*)</span>");
                private static final Pattern RE_YEAR = Pattern.compile("년도\\s*:\\s*<span>([^<]*)</span>");
                private static final Pattern RE_AREA = Pattern.compile("지역\\s*:\\s*<span>([^<]*)</span>");
                private static final Pattern RE_IFRAME_ID = Pattern.compile("<iframe[^>]*id=[\"']view_iframe[\"'][^>]*src=[\"']([^\"']+)[\"']", 2);
                private static final Pattern RE_IFRAME_ANY = Pattern.compile("<iframe[^>]*src=[\"']([^\"']*onet\\.php[^\"']*)[\"']", 2);
                private static final Pattern RE_PS_KEY = Pattern.compile("phpsitekey\\d*\\s*=\\s*[\"']([^\"']+)[\"']");
                private static final Pattern RE_PS_EC = Pattern.compile("phpsiteEc\\d*\\s*=\\s*[\"']([^\"']+)[\"']");
                private static final Pattern RE_HTML_ENT = Pattern.compile("&#(\\d+);");

                private static String u(String str) {
                    return str.replace("https://showtv21.top", SITE);
                }

                public void init(Context context, String str) {
                    String strOptString;
                    if (str != null) {
                        try {
                            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("site");
                            if (jSONArrayOptJSONArray == null || (strOptString = jSONArrayOptJSONArray.optString(0)) == null) {
                                return;
                            }
                            String strTrim = strOptString.trim();
                            if (strTrim.length() == 0) {
                                if (strTrim.endsWith("/")) {
                                    strTrim = strTrim.substring(0, strTrim.length() - 1);
                                }
                                SITE = strTrim;
                            }
                        } catch (Exception unused) {
                        }
                    }
                }

                public boolean manualVideoCheck() {
                    return false;
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

/* 68 */        public boolean isVideoFormat(String str) {
/* 69 */            String lowerCase = str == null ? "" : str.toLowerCase();
                    return lowerCase.contains(".m3u8") || lowerCase.contains(".mp4") || lowerCase.contains(".m3u");
                }

/* 80 */        private static String fetch(String str, String str2) {
                    HttpURLConnection httpURLConnection = null;
                    try {
/* 83 */                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                        try {
/* 84 */                    httpURLConnection2.setConnectTimeout(TIMEOUT);
/* 85 */                    httpURLConnection2.setReadTimeout(TIMEOUT);
/* 86 */                    if (str2 == null || str2.length() == 0) {
                                str2 = u("https://showtv21.top/mobile/");
                            }
/* 87 */                    httpURLConnection2.setRequestProperty("User-Agent", UA);
/* 88 */                    httpURLConnection2.setRequestProperty("Referer", str2);
/* 89 */                    httpURLConnection2.setRequestProperty("Accept", "text/html,application/xhtml+xml,*/*;q=0.8");
/* 90 */                    httpURLConnection2.setRequestProperty("Accept-Language", "ko-KR,ko;q=0.9");
/* 92 */                    InputStream errorStream = httpURLConnection2.getResponseCode() >= 400 ? httpURLConnection2.getErrorStream() : httpURLConnection2.getInputStream();
                            if (errorStream == null) {
                                if (httpURLConnection2 != null) {
                                    try {
/* 103 */                               httpURLConnection2.disconnect();
                                    } catch (Throwable unused) {
                                    }
                                }
/* 81 */                        return "";
                            }
/* 94 */                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/* 95 */                    byte[] bArr = new byte[8192];
                            while (true) {
/* 97 */                        int i = errorStream.read(bArr);
                                if (i > 0) {
                                    byteArrayOutputStream.write(bArr, 0, i);
                                } else {
                                    try {
                                        break;
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
/* 98 */                    errorStream.close();
/* 99 */                    String str3 = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                            if (httpURLConnection2 != null) {
                                try {
/* 103 */                           httpURLConnection2.disconnect();
                                } catch (Throwable unused3) {
                                }
                            }
                            return str3;
                        } catch (Throwable unused4) {
                            httpURLConnection = httpURLConnection2;
                            if (httpURLConnection != null) {
                                try {
                                    httpURLConnection.disconnect();
                                } catch (Throwable unused5) {
                                }
                            }
/* 81 */                    return "";
                        }
                    } catch (Throwable unused6) {
                    }
                }

/* 108 */       private static String enc(String str) {
                    try {
/* 109 */               return URLEncoder.encode(str, "UTF-8");
                    } catch (Throwable unused) {
                        return str;
                    }
                }

/* 116 */       private static String unescape(String str) {
                    if (str == null) {
/* 117 */               return "";
                    }
/* 118 */           String strReplace = str.replace("&amp;", "&").replace("&quot;", "\"").replace("&#39;", "'").replace("&lt;", "<").replace("&gt;", ">").replace("&nbsp;", " ");
/* 119 */           if (!strReplace.contains("&#")) {
                        return strReplace;
                    }
/* 120 */           StringBuilder sb = new StringBuilder();
/* 121 */           Matcher matcher = RE_HTML_ENT.matcher(strReplace);
                    int iEnd = 0;
/* 123 */           while (matcher.find()) {
/* 124 */               sb.append((CharSequence) strReplace, iEnd, matcher.start());
                        try {
/* 126 */                   sb.appendCodePoint(Integer.parseInt(matcher.group(1)));
                        } catch (Throwable unused) {
                        }
/* 128 */               iEnd = matcher.end();
                    }
/* 130 */           sb.append(strReplace.substring(iEnd));
/* 131 */           return sb.toString();
                }

/* 134 */       private static String tag(String str) {
                    return str == null ? "" : str.replaceAll("<[^>]+>", " ").replaceAll("\\s+", " ").trim();
                }

/* 138 */       private static String group1(String str, Pattern pattern) {
/* 139 */           Matcher matcher = pattern.matcher(str);
                    return matcher.find() ? unescape(matcher.group(1)).trim() : "";
                }

/* 144 */       private static String def(String str) {
                    return str == null ? "" : str;
                }

/* 150 */       private JSONArray parseItems(String str) {
/* 151 */           JSONArray jSONArray = new JSONArray();
/* 152 */           ArrayList arrayList = new ArrayList();
/* 153 */           Matcher matcher = RE_ITEM.matcher(str);
/* 154 */           while (matcher.find()) {
/* 155 */               String strGroup = matcher.group(1);
/* 156 */               if (!arrayList.contains(strGroup)) {
/* 157 */                   arrayList.add(strGroup);
/* 158 */                   String strGroup2 = matcher.group(2);
/* 159 */                   Matcher matcher2 = RE_IMG_SRC.matcher(strGroup2);
/* 160 */                   String strUnescape = matcher2.find() ? unescape(matcher2.group(1)) : "";
/* 161 */                   Matcher matcher3 = RE_IMG_ALT.matcher(strGroup2);
/* 162 */                   String strTrim = matcher3.find() ? unescape(matcher3.group(1)).trim() : "";
/* 163 */                   if (strTrim.length() != 0) {
                                try {
/* 165 */                           JSONObject jSONObject = new JSONObject();
/* 166 */                           jSONObject.put("vod_id", strGroup);
/* 167 */                           jSONObject.put("vod_name", strTrim);
/* 168 */                           jSONObject.put("vod_pic", strUnescape);
/* 169 */                           jSONArray.put(jSONObject);
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    }
                    return jSONArray;
                }

/* 176 */       private static int maxPage(String str) {
/* 177 */           Matcher matcher = RE_PAGE.matcher(str);
                    int i = 0;
/* 178 */           while (matcher.find()) {
                        try {
/* 180 */                   int i2 = Integer.parseInt(matcher.group(1));
                            if (i2 > i) {
                                i = i2;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    return i + 1;
                }

/* 191 */       public String homeContent(boolean z) {
                    try {
/* 192 */               JSONArray jSONArray = new JSONArray();
                        int i = 0;
                        while (true) {
/* 193 */                   String[] strArr = CAT_IDS;
                            if (i < strArr.length) {
/* 194 */                       JSONObject jSONObject = new JSONObject();
/* 195 */                       jSONObject.put("type_id", strArr[i]);
/* 196 */                       jSONObject.put("type_name", CAT_NAMES[i]);
/* 197 */                       jSONArray.put(jSONObject);
                                i++;
                            } else {
/* 199 */                       JSONObject jSONObject2 = new JSONObject();
/* 200 */                       jSONObject2.put("class", jSONArray);
/* 201 */                       return jSONObject2.toString();
                            }
                        }
                    } catch (Throwable unused) {
/* 203 */               return "{\"class\":[]}";
                    }
                }

/* 209 */       public String homeVideoContent() {
/* 210 */           String strU = u("https://showtv21.top/mobile/");
                    try {
                        String strFetch = fetch(strU, strU);
/* 211 */               if (strFetch.length() > 0) {
/* 212 */                   JSONArray items = parseItems(strFetch);
/* 213 */                   JSONArray jSONArray = new JSONArray();
/* 214 */                   for (int i = 0; i < items.length() && i < 24; i++) {
                                jSONArray.put(items.getJSONObject(i));
                            }
/* 215 */                   JSONObject jSONObject = new JSONObject();
/* 216 */                   jSONObject.put("list", jSONArray);
/* 217 */                   return jSONObject.toString();
                        }
/* 222 */               return "{\"list\":[]}";
                    } catch (Throwable th) {
                        SpiderDebug.log("AppSHOWTV homeVideoContent: " + String.valueOf(th));
/* 222 */               return "{\"list\":[]}";
                    }
                }

/* 228 */       public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    String strTrim;
                    int i;
                    String strU = u("https://showtv21.top/mobile/show.php?tid=");
                    int iMax = 1;
                    if (str2 == null) {
/* 229 */               strTrim = "1";
                    } else {
                        try {
                            strTrim = str2.trim();
                        } catch (Throwable unused) {
                            i = 1;
                        }
                    }
                    i = Integer.parseInt(strTrim);
                    if (i < 1) {
                        i = 1;
                    }
                    try {
/* 234 */               String strFetch = fetch(strU + str + "&order_type=&limit=24&page=" + (i - 1), u("https://showtv21.top/mobile/"));
/* 235 */               JSONArray jSONArray = new JSONArray();
/* 237 */               if (strFetch.length() > 0) {
/* 238 */                   jSONArray = parseItems(strFetch);
/* 239 */                   iMax = Math.max(1, maxPage(strFetch));
                        }
/* 241 */               JSONObject jSONObject = new JSONObject();
/* 242 */               jSONObject.put("list", jSONArray);
/* 243 */               jSONObject.put("page", i);
/* 244 */               jSONObject.put("pagecount", iMax);
/* 245 */               jSONObject.put("limit", 24);
/* 246 */               jSONObject.put("total", iMax * 24);
/* 247 */               return jSONObject.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppSHOWTV categoryContent: " + String.valueOf(th));
/* 251 */               return "{\"list\":[]}";
                    }
                }

/* 256 */       public String detailContent(List<String> list) {
                    String strU = u("https://showtv21.top/mobile/shplay.php?id=");
                    try {
/* 257 */               String strTrim = list.get(0).trim();
/* 259 */               String strFetch = fetch(strU + strTrim, u("https://showtv21.top/mobile/"));
/* 260 */               if (strFetch.length() == 0) {
/* 257 */                   return "{\"list\":[]}";
                        }
/* 262 */               String strGroup1 = group1(strFetch, RE_TITLE);
                        int i = 1;
/* 263 */               if (strGroup1.length() == 0) {
/* 264 */                   Matcher matcher = Pattern.compile("<title>([^<]*)</title>").matcher(strFetch);
/* 265 */                   if (matcher.find()) {
                                strGroup1 = unescape(matcher.group(1)).trim();
                            }
                        }
/* 269 */               Matcher matcher2 = Pattern.compile("img[^>]+src=[\"']([^\"']*?(?:sj\\.xiaoca|img\\.smartnote)[^\"']*)[\"']").matcher(strFetch);
/* 270 */               String strUnescape = matcher2.find() ? unescape(matcher2.group(1)) : "";
/* 271 */               if (strUnescape.length() == 0) {
                            strUnescape = group1(strFetch, Pattern.compile("og:image\"\\s+content=\"(https?://[^\"]+)\""));
                        }
/* 273 */               String strGroup2 = group1(strFetch, RE_ACTOR);
/* 274 */               String strGroup3 = group1(strFetch, RE_DIRECTOR);
/* 275 */               String strGroup4 = group1(strFetch, RE_YEAR);
/* 276 */               String strGroup5 = group1(strFetch, RE_AREA);
/* 277 */               String strGroup6 = group1(strFetch, RE_DESC);
/* 279 */               ArrayList<String[]> arrayList = new ArrayList();
/* 280 */               Matcher matcher3 = RE_EP.matcher(strFetch);
/* 281 */               ArrayList arrayList2 = new ArrayList();
/* 282 */               while (matcher3.find()) {
                            String str = matcher3.group(i) + "_" + def(matcher3.group(2));
/* 284 */                   if (!arrayList2.contains(str)) {
/* 285 */                       arrayList2.add(str);
/* 287 */                       arrayList.add(new String[]{unescape(matcher3.group(3)).trim(), matcher3.group(1)});
                            }
                            i = 1;
                        }
/* 290 */               StringBuilder sb = new StringBuilder();
                        for (String[] strArr : arrayList) {
/* 292 */                   if (sb.length() > 0) {
                                sb.append('#');
                            }
/* 293 */                   sb.append(strArr[0]).append('$').append(strArr[1]);
                        }
/* 296 */               if (strGroup1.length() == 0 && sb.length() == 0) {
/* 257 */                   return "{\"list\":[]}";
                        }
/* 298 */               JSONObject jSONObject = new JSONObject();
/* 299 */               jSONObject.put("vod_id", strTrim);
/* 300 */               jSONObject.put("vod_name", strGroup1);
/* 301 */               jSONObject.put("vod_pic", strUnescape);
/* 302 */               jSONObject.put("vod_actor", strGroup2);
/* 303 */               jSONObject.put("vod_director", strGroup3);
/* 304 */               jSONObject.put("vod_area", strGroup5);
/* 305 */               jSONObject.put("vod_year", strGroup4);
/* 306 */               jSONObject.put("vod_content", strGroup6);
/* 307 */               jSONObject.put("vod_remarks", arrayList.size() > 1 ? arrayList.size() + "集" : "");
/* 308 */               jSONObject.put("vod_play_from", "showtv");
/* 309 */               jSONObject.put("vod_play_url", sb.toString());
/* 310 */               JSONObject jSONObject2 = new JSONObject();
/* 311 */               jSONObject2.put("list", new JSONArray().put(jSONObject));
/* 312 */               return jSONObject2.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppSHOWTV detailContent: " + String.valueOf(th));
/* 257 */               return "{\"list\":[]}";
                    }
                }

/* 322 */       private static String unscramble(String str, String str2) {
                    if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
/* 323 */               return "";
                    }
                    try {
/* 325 */               byte[] bArrB64decode = b64decode(str);
/* 326 */               if (bArrB64decode.length == 0) {
/* 323 */                   return "";
                        }
/* 327 */               byte[] bArr = new byte[bArrB64decode.length];
/* 328 */               for (int i = 0; i < bArrB64decode.length; i++) {
/* 329 */                   bArr[i] = (byte) ((bArrB64decode[i] & 255) ^ (str2.charAt(i % str2.length()) & 255));
                        }
/* 332 */               String strTrim = new String(b64decode(new String(bArr, StandardCharsets.ISO_8859_1)), StandardCharsets.UTF_8).trim();
                        return strTrim.startsWith("http") ? strTrim : "";
                    } catch (Throwable unused) {
/* 323 */               return "";
                    }
                }

/* 341 */       private static byte[] b64decode(String str) {
/* 342 */           if (str == null || str.length() == 0) {
/* 342 */               return new byte[0];
                    }
/* 343 */           StringBuilder sb = new StringBuilder(str.length());
/* 344 */           for (int i = 0; i < str.length(); i++) {
/* 345 */               char cCharAt = str.charAt(i);
                        if (cCharAt > ' ' && cCharAt != '\r' && cCharAt != '\n') {
/* 346 */                   sb.append(cCharAt);
                        }
                    }
/* 348 */           String strReplace = sb.toString().replace('-', '+').replace('_', '/');
/* 349 */           int iIndexOf = strReplace.indexOf(61);
                    if (iIndexOf >= 0) {
/* 350 */               strReplace = strReplace.substring(0, iIndexOf);
                    }
/* 351 */           int[] iArr = new int[128];
                    for (int i2 = 0; i2 < 128; i2++) {
/* 352 */               iArr[i2] = -1;
                    }
                    for (int i3 = 0; i3 < 64; i3++) {
/* 353 */               iArr[B64C.charAt(i3)] = i3;
                    }
/* 354 */           int length = strReplace.length();
/* 356 */           int iMax = Math.max(0, (length * 6) / 8);
                    byte[] bArr = new byte[iMax];
                    int i4 = 0;
                    int i5 = 0;
                    int i6 = 0;
                    for (int i7 = 0; i7 < length; i7++) {
/* 359 */               int i8 = strReplace.charAt(i7) < 128 ? iArr[strReplace.charAt(i7)] : -1;
                        if (i8 >= 0) {
                            i4 = (i4 << 6) | i8;
                            int i9 = i5 + 6;
                            if (i9 >= 8) {
                                i5 -= 2;
                                if (i6 < iMax) {
/* 365 */                           bArr[i6] = (byte) ((i4 >> i5) & 255);
                                    i6++;
                                }
                            } else {
                                i5 = i9;
                            }
                        }
                    }
                    return bArr;
                }

/* 372 */       private static String cleanM3u8(String str) {
/* 373 */           String strTrim = str == null ? "" : str.trim();
/* 374 */           if (strTrim.startsWith("https%3A") || strTrim.startsWith("http%3A")) {
                        strTrim = enc2dec(strTrim);
                    }
/* 375 */           int iIndexOf = strTrim.indexOf("?srt=");
                    if (iIndexOf > 0) {
/* 376 */               strTrim = strTrim.substring(0, iIndexOf);
                    }
                    return strTrim.startsWith("srthttps://") ? strTrim.substring(3) : strTrim;
                }

/* 382 */       private static String enc2dec(String str) {
                    try {
/* 383 */               return URLDecoder.decode(str, "UTF-8");
                    } catch (Throwable unused) {
                        return str;
                    }
                }

/* 391 */       public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    String strTrim;
                    int iIndexOf;
                    String strU = u("https://showtv21.top");
                    String strU2 = u("https://showtv21.top/mobile/shplay.php?id=");
                    if (str2 == null) {
                        strTrim = "";
                    } else {
                        try {
                            strTrim = str2.trim();
                        } catch (Throwable th) {
                            SpiderDebug.log("AppSHOWTV playerContent: " + String.valueOf(th));
/* 392 */                   return "{\"parse\":1,\"url\":\"\",\"header\":\"\"}";
                        }
                    }
/* 393 */           if (strTrim.startsWith("http")) {
/* 394 */               JSONObject jSONObject = new JSONObject();
/* 395 */               jSONObject.put("parse", 0);
/* 396 */               jSONObject.put("url", strTrim);
/* 397 */               jSONObject.put("header", "");
/* 398 */               return jSONObject.toString();
                    }
/* 400 */           String str3 = strU2 + strTrim;
/* 401 */           String strFetch = fetch(str3, u("https://showtv21.top/mobile/"));
/* 403 */           Matcher matcher = RE_IFRAME_ID.matcher(strFetch);
/* 404 */           boolean zFind = matcher.find();
                    if (!zFind) {
/* 406 */               matcher = RE_IFRAME_ANY.matcher(strFetch);
/* 407 */               zFind = matcher.find();
                    }
                    if (!zFind) {
/* 410 */               SpiderDebug.log("AppSHOWTV player: iframe not found");
/* 392 */               return "{\"parse\":1,\"url\":\"\",\"header\":\"\"}";
                    }
/* 413 */           String strReplace = matcher.group(1).replace("&amp;", "&");
/* 414 */           if (strReplace.startsWith("//")) {
                        strReplace = "https:" + strReplace;
                    } else if (strReplace.startsWith("/")) {
                        strReplace = strU + strReplace;
                    }
/* 418 */           String strFetch2 = fetch(strReplace, str3);
/* 421 */           ArrayList arrayList = new ArrayList();
/* 422 */           Matcher matcher2 = RE_PS_KEY.matcher(strFetch2);
/* 423 */           while (matcher2.find()) {
                        arrayList.add(matcher2.group(1));
                    }
/* 424 */           if (!arrayList.contains("phpsite03")) {
/* 392 */               arrayList.add("phpsite03");
                    }
/* 425 */           Matcher matcher3 = RE_PS_EC.matcher(strFetch2);
                    String strCleanM3u8 = "";
/* 426 */           while (matcher3.find() && strCleanM3u8.length() == 0) {
/* 427 */               String strGroup = matcher3.group(1);
/* 428 */               Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
/* 429 */                   strCleanM3u8 = unscramble(strGroup, (String) it.next());
/* 430 */                   if (strCleanM3u8.length() > 0) {
                                break;
                            }
                        }
                    }
/* 434 */           String str4 = "https://xiaoca.top/";
                    try {
/* 436 */               URL url = new URL(strReplace);
                        str4 = url.getProtocol() + "://" + url.getHost() + "/";
                    } catch (Throwable unused) {
                    }
/* 440 */           if (strCleanM3u8.length() == 0 && (iIndexOf = strReplace.indexOf(63)) > 0) {
                        for (String str5 : strReplace.substring(iIndexOf + 1).split("&")) {
/* 444 */                   if (str5.startsWith("url=")) {
/* 445 */                       strCleanM3u8 = cleanM3u8(str5.substring(4));
                                break;
                            }
                        }
                    }
/* 451 */           if (strCleanM3u8.length() == 0) {
/* 452 */               SpiderDebug.log("AppSHOWTV player: unscramble failed");
/* 453 */               JSONObject jSONObject2 = new JSONObject();
/* 454 */               jSONObject2.put("parse", 1);
/* 455 */               jSONObject2.put("url", strReplace);
/* 456 */               jSONObject2.put("header", "");
/* 457 */               return jSONObject2.toString();
                    }
/* 460 */           JSONObject jSONObject3 = new JSONObject();
/* 461 */           jSONObject3.put("User-Agent", UA);
/* 462 */           jSONObject3.put("Referer", str4);
/* 463 */           JSONObject jSONObject4 = new JSONObject();
/* 464 */           jSONObject4.put("parse", 0);
/* 465 */           jSONObject4.put("url", strCleanM3u8);
/* 466 */           jSONObject4.put("header", jSONObject3);
/* 467 */           jSONObject4.put("playUrl", "");
/* 468 */           return jSONObject4.toString();
                }

/* 478 */       public String searchContent(String str, boolean z) {
/* 479 */           return searchContent(str, z, "1");
                }

/* 484 */       public String searchContent(String str, boolean z, String str2) {
                    String strTrim;
                    int i;
                    String strU = u("https://showtv21.top/mobile/search.php?keyword=");
                    if (!z && str != null) {
                        try {
                            if (str.trim().length() != 0) {
                                String strFetch = fetch(strU + enc(str.trim()), u("https://showtv21.top/mobile/"));
/* 487 */                       if (strFetch.length() == 0) {
/* 485 */                           return "{\"list\":[]}";
                                }
/* 488 */                       JSONObject jSONObject = new JSONObject();
/* 489 */                       jSONObject.put("list", parseItems(strFetch));
                                if (str2 == null) {
/* 492 */                           strTrim = "1";
                                } else {
                                    try {
                                        strTrim = str2.trim();
                                    } catch (Throwable unused) {
                                        i = 1;
                                    }
                                }
                                i = Integer.parseInt(strTrim);
/* 494 */                       jSONObject.put("page", i);
/* 495 */                       return jSONObject.toString();
                            }
                        } catch (Throwable th) {
                            SpiderDebug.log("AppSHOWTV searchContent: " + String.valueOf(th));
                        }
                    }
/* 485 */           return "{\"list\":[]}";
                }
            }
