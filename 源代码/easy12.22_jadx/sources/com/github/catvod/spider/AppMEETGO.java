            package com.github.catvod.spider;

            import android.content.Context;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.crawler.SpiderDebug;
            import java.io.ByteArrayOutputStream;
            import java.io.InputStream;
            import java.net.HttpURLConnection;
            import java.net.URL;
            import java.net.URLEncoder;
            import java.nio.charset.StandardCharsets;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
/* 70 */    public class AppMEETGO extends Spider {
                private static final String B64C = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
                private static final String HOST = "https://meetgo19.top";
                private static String SITE = "https://meetgo19.top";
                private static final int TIMEOUT = 20000;
                private static final String UA = "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36";
                private static final String[] CAT_IDS = {"1", "40", "41", "2", "42", "43", "3", "4", "5"};
                private static final String[] CAT_NAMES = {"电影", "韩国电影", "海外电影", "剧集", "韩剧", "海外剧", "综艺", "时事", "动漫"};
                private static final Pattern RE_ITEM = Pattern.compile("class=\"ewave-vodlist__thumb[^\"']*\"[^>]*title=\"([^\"]*)\"[^>]*data-original=\"([^\"]*)\"[\\s\\S]{0,400}?<a\\s+class=\"thumb-link\"\\s+href=\"([^\"]+)\"");
                private static final Pattern RE_ITEM2 = Pattern.compile("<a\\s+[^>]*href=\"(/index\\.php/vod/detail/id/[0-9a-f]{32,80})\\.html\"[^>]*title=\"([^\"]*)\"[^>]*data-original=\"([^\"]*)\"");
                private static final Pattern RE_TOTALPAGE = Pattern.compile("<span class=\"num\">\\s*\\d+/(\\d+)");
                private static final Pattern RE_DETAIL_ID = Pattern.compile("/index\\.php/vod/detail/id/([0-9a-f]{32,80})");
                private static final Pattern RE_PLAY_LINK = Pattern.compile("href=\"(/index\\.php/vod/play/id/[0-9a-f]{32,120}/sid/(\\d+)/nid/(\\d+)\\.html)\"[^>]*>([^<]*)</a>");
                private static final Pattern RE_PLAY_FOR_NID = Pattern.compile("href=\"(/index\\.php/vod/play/id/[0-9a-f]{32,120}/sid/(\\d+)/nid/(\\d+)\\.html)\"");
                private static final Pattern RE_TITLE_TAG = Pattern.compile("<title>《([^》]+)》");
                private static final Pattern RE_OG_IMAGE = Pattern.compile("og:image\"\\s+content=\"([^\"]+)\"");
                private static final Pattern RE_OG_DESC = Pattern.compile("og:description\"\\s+content=\"([^\"]+)\"");
                private static final Pattern RE_PLAYER_AAAA = Pattern.compile("player_aaaa\\s*=\\s*(\\{[\\s\\S]*?\\})\\s*</script>");
                private static final Pattern RE_IFRAME_ID = Pattern.compile("<iframe[^>]*id=[\"']view_iframe[\"'][^>]*src=[\"']([^\"']+)[\"']", 2);
                private static final Pattern RE_IFRAME_ANY = Pattern.compile("<iframe[^>]*src=[\"']([^\"']*onet\\.php[^\"']*)[\"']", 2);
                private static final Pattern RE_PS_KEY = Pattern.compile("phpsitekey\\d*\\s*=\\s*[\"']([^\"']+)[\"']");
                private static final Pattern RE_PS_EC = Pattern.compile("phpsiteEc\\d*\\s*=\\s*[\"']([^\"']+)[\"']");
                private static final Pattern RE_HTML_ENT = Pattern.compile("&#(\\d+);");

                private static String u(String str) {
                    return str.replace("https://meetgo18.top", SITE);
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

/* 71 */        public boolean isVideoFormat(String str) {
/* 72 */            String lowerCase = str == null ? "" : str.toLowerCase();
                    return lowerCase.contains(".m3u8") || lowerCase.contains(".mp4") || lowerCase.contains(".m3u");
                }

/* 83 */        private static String fetch(String str, String str2) {
                    HttpURLConnection httpURLConnection = null;
                    try {
/* 86 */                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                        try {
/* 87 */                    httpURLConnection2.setConnectTimeout(TIMEOUT);
/* 88 */                    httpURLConnection2.setReadTimeout(TIMEOUT);
/* 89 */                    if (str2 == null || str2.length() == 0) {
                                str2 = u("https://meetgo18.top/");
                            }
/* 90 */                    httpURLConnection2.setRequestProperty("User-Agent", UA);
/* 91 */                    httpURLConnection2.setRequestProperty("Referer", str2);
/* 92 */                    httpURLConnection2.setRequestProperty("Accept", "text/html,application/xhtml+xml,*/*;q=0.8");
/* 93 */                    httpURLConnection2.setRequestProperty("Accept-Language", "ko-KR,ko;q=0.9");
/* 95 */                    InputStream errorStream = httpURLConnection2.getResponseCode() >= 400 ? httpURLConnection2.getErrorStream() : httpURLConnection2.getInputStream();
                            if (errorStream == null) {
                                if (httpURLConnection2 != null) {
                                    try {
/* 106 */                               httpURLConnection2.disconnect();
                                    } catch (Throwable unused) {
                                    }
                                }
/* 84 */                        return "";
                            }
/* 97 */                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/* 98 */                    byte[] bArr = new byte[8192];
                            while (true) {
/* 100 */                       int i = errorStream.read(bArr);
                                if (i > 0) {
                                    byteArrayOutputStream.write(bArr, 0, i);
                                } else {
                                    try {
                                        break;
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
/* 101 */                   errorStream.close();
/* 102 */                   String str3 = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                            if (httpURLConnection2 != null) {
                                try {
/* 106 */                           httpURLConnection2.disconnect();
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
/* 84 */                    return "";
                        }
                    } catch (Throwable unused6) {
                    }
                }

/* 111 */       private static String enc(String str) {
                    try {
/* 112 */               return URLEncoder.encode(str, "UTF-8");
                    } catch (Throwable unused) {
                        return str;
                    }
                }

/* 118 */       private static String unescape(String str) {
                    if (str == null) {
/* 119 */               return "";
                    }
/* 120 */           String strReplace = str.replace("&amp;", "&").replace("&quot;", "\"").replace("&#39;", "'").replace("&lt;", "<").replace("&gt;", ">").replace("&nbsp;", " ");
/* 121 */           if (!strReplace.contains("&#")) {
                        return strReplace;
                    }
/* 122 */           StringBuilder sb = new StringBuilder();
/* 123 */           Matcher matcher = RE_HTML_ENT.matcher(strReplace);
                    int iEnd = 0;
/* 125 */           while (matcher.find()) {
/* 126 */               sb.append((CharSequence) strReplace, iEnd, matcher.start());
                        try {
/* 128 */                   sb.appendCodePoint(Integer.parseInt(matcher.group(1)));
                        } catch (Throwable unused) {
                        }
/* 130 */               iEnd = matcher.end();
                    }
/* 132 */           sb.append(strReplace.substring(iEnd));
/* 133 */           return sb.toString();
                }

/* 136 */       private static String def(String str) {
                    return str == null ? "" : str;
                }

/* 142 */       private JSONArray parseItems(String str) {
/* 143 */           JSONArray jSONArray = new JSONArray();
/* 144 */           ArrayList arrayList = new ArrayList();
/* 145 */           Matcher matcher = RE_ITEM.matcher(str);
/* 146 */           while (matcher.find()) {
/* 147 */               addItem(jSONArray, arrayList, unescape(matcher.group(1)).trim(), unescape(matcher.group(2)), matcher.group(3));
                    }
/* 149 */           Matcher matcher2 = RE_ITEM2.matcher(str);
/* 150 */           while (matcher2.find()) {
/* 151 */               addItem(jSONArray, arrayList, unescape(matcher2.group(2)).trim(), unescape(matcher2.group(3)), matcher2.group(1));
                    }
                    return jSONArray;
                }

/* 156 */       private static void addItem(JSONArray jSONArray, List<String> list, String str, String str2, String str3) {
/* 157 */           Matcher matcher = RE_DETAIL_ID.matcher(str3);
/* 158 */           if (matcher.find()) {
/* 159 */               String strGroup = matcher.group(1);
/* 160 */               if (list.contains(strGroup) || str.length() == 0) {
                            return;
                        }
/* 162 */               list.add(strGroup);
                        try {
/* 164 */                   JSONObject jSONObject = new JSONObject();
/* 165 */                   jSONObject.put("vod_id", strGroup);
/* 166 */                   jSONObject.put("vod_name", str);
/* 167 */                   jSONObject.put("vod_pic", str2);
/* 168 */                   jSONArray.put(jSONObject);
                        } catch (Throwable unused) {
                        }
                    }
                }

/* 172 */       private static int totalPages(String str) {
/* 173 */           Matcher matcher = RE_TOTALPAGE.matcher(str);
/* 174 */           if (matcher.find()) {
                        try {
/* 176 */                   return Math.max(1, Integer.parseInt(matcher.group(1)));
                        } catch (Throwable unused) {
                        }
                    }
                    return 1;
                }

/* 186 */       public String homeContent(boolean z) {
                    try {
/* 187 */               JSONArray jSONArray = new JSONArray();
                        int i = 0;
                        while (true) {
/* 188 */                   String[] strArr = CAT_IDS;
                            if (i < strArr.length) {
/* 189 */                       JSONObject jSONObject = new JSONObject();
/* 190 */                       jSONObject.put("type_id", strArr[i]);
/* 191 */                       jSONObject.put("type_name", CAT_NAMES[i]);
/* 192 */                       jSONArray.put(jSONObject);
                                i++;
                            } else {
/* 194 */                       JSONObject jSONObject2 = new JSONObject();
/* 195 */                       jSONObject2.put("class", jSONArray);
/* 196 */                       return jSONObject2.toString();
                            }
                        }
                    } catch (Throwable unused) {
/* 198 */               return "{\"class\":[]}";
                    }
                }

/* 204 */       public String homeVideoContent() {
/* 205 */           String strU = u("https://meetgo18.top/");
                    try {
                        String strFetch = fetch(strU, strU);
/* 206 */               if (strFetch.length() > 0) {
/* 207 */                   JSONArray items = parseItems(strFetch);
/* 208 */                   JSONArray jSONArray = new JSONArray();
/* 209 */                   for (int i = 0; i < items.length() && i < 24; i++) {
                                jSONArray.put(items.getJSONObject(i));
                            }
/* 210 */                   JSONObject jSONObject = new JSONObject();
/* 211 */                   jSONObject.put("list", jSONArray);
/* 212 */                   return jSONObject.toString();
                        }
/* 217 */               return "{\"list\":[]}";
                    } catch (Throwable th) {
                        SpiderDebug.log("AppMEETGO homeVideoContent: " + String.valueOf(th));
/* 217 */               return "{\"list\":[]}";
                    }
                }

/* 223 */       public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    String strTrim;
                    int i;
                    int i2 = 1;
                    if (str2 == null) {
/* 224 */               strTrim = "1";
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
                    String strU = u("https://meetgo18.top/index.php/vod/show/id/");
                    try {
/* 234 */               String strFetch = fetch(i <= 1 ? strU + str + ".html" : strU + str + "/page/" + i + ".html", u("https://meetgo18.top/"));
/* 235 */               JSONArray jSONArray = new JSONArray();
/* 237 */               if (strFetch.length() > 0) {
/* 238 */                   jSONArray = parseItems(strFetch);
/* 239 */                   i2 = totalPages(strFetch);
                        }
/* 241 */               JSONObject jSONObject = new JSONObject();
/* 242 */               jSONObject.put("list", jSONArray);
/* 243 */               jSONObject.put("page", i);
/* 244 */               jSONObject.put("pagecount", i2);
/* 245 */               jSONObject.put("limit", 20);
/* 246 */               jSONObject.put("total", i2 * 20);
/* 247 */               return jSONObject.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppMEETGO categoryContent: " + String.valueOf(th));
/* 251 */               return "{\"list\":[]}";
                    }
                }

/* 256 */       public String detailContent(List<String> list) {
                    String strU = u("https://meetgo18.top/index.php/vod/detail/id/");
                    try {
/* 257 */               String strTrim = list.get(0).trim();
/* 259 */               String strFetch = fetch(strU + strTrim + ".html", u("https://meetgo18.top/"));
/* 260 */               if (strFetch.length() == 0) {
/* 257 */                   return "{\"list\":[]}";
                        }
/* 263 */               Matcher matcher = RE_TITLE_TAG.matcher(strFetch);
/* 264 */               String strTrim2 = matcher.find() ? unescape(matcher.group(1)).trim() : "";
/* 265 */               if (strTrim2.length() == 0) {
/* 266 */                   Matcher matcher2 = Pattern.compile("<title>([^<]*)</title>").matcher(strFetch);
/* 267 */                   if (matcher2.find()) {
                                strTrim2 = unescape(matcher2.group(1)).replaceAll("\\s*-\\s*[^-]*$", "").trim();
                            }
                        }
/* 270 */               String strGroup1 = group1(strFetch, RE_OG_IMAGE);
/* 271 */               if (strGroup1.length() == 0) {
                            strGroup1 = group1(strFetch, Pattern.compile("data-original=\"(https?://[^\"]*?(?:sj\\.xiaoca|smartnote)[^\"]*)\""));
                        }
/* 272 */               String strGroup2 = group1(strFetch, RE_OG_DESC);
/* 273 */               if (strGroup2.length() == 0) {
/* 274 */                   Matcher matcher3 = Pattern.compile("<p[^>]*class=\"desc[^\"]*\"[\\s\\S]*?줄거리[：:]\\s*</span>([\\s\\S]*?)</p>").matcher(strFetch);
/* 275 */                   if (matcher3.find()) {
                                strGroup2 = stripTags(matcher3.group(1));
                            }
                        }
/* 277 */               String strKvField = kvField(strFetch, "주연");
/* 278 */               String strKvField2 = kvField(strFetch, "감독");
/* 279 */               String strKvField3 = kvField(strFetch, "년도");
/* 280 */               String strKvField4 = kvField(strFetch, "지역");
/* 283 */               LinkedHashMap linkedHashMap = new LinkedHashMap();
/* 284 */               Matcher matcher4 = RE_PLAY_LINK.matcher(strFetch);
/* 285 */               while (matcher4.find()) {
                            try {
/* 288 */                       int i = Integer.parseInt(matcher4.group(2));
/* 292 */                       String strGroup = matcher4.group(3);
/* 293 */                       String strTrim3 = unescape(matcher4.group(4)).trim();
/* 294 */                       if (strTrim3.length() == 0) {
                                    strTrim3 = "제" + strGroup + "회";
                                }
/* 295 */                       List arrayList = (List) linkedHashMap.get(Integer.valueOf(i));
                                if (arrayList == null) {
/* 297 */                           arrayList = new ArrayList();
/* 298 */                           linkedHashMap.put(Integer.valueOf(i), arrayList);
                                }
/* 300 */                       arrayList.add(new String[]{strTrim3, strGroup});
                            } catch (Throwable unused) {
                            }
                        }
/* 303 */               StringBuilder sb = new StringBuilder();
/* 304 */               StringBuilder sb2 = new StringBuilder();
/* 305 */               Iterator it = linkedHashMap.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
/* 306 */                   int iIntValue = ((Integer) entry.getKey()).intValue();
                            Iterator it2 = it;
                            char c = '#';
/* 307 */                   if (sb.length() > 0) {
/* 308 */                       sb.append('#');
/* 309 */                       sb2.append('#');
                            }
/* 311 */                   sb.append("미트고").append(iIntValue);
/* 312 */                   StringBuilder sb3 = new StringBuilder();
/* 313 */                   Iterator it3 = ((List) entry.getValue()).iterator();
                            while (it3.hasNext()) {
                                String[] strArr = (String[]) it3.next();
/* 314 */                       if (sb3.length() > 0) {
                                    sb3.append(c);
                                }
/* 315 */                       sb3.append(strArr[0]).append('$').append(strTrim).append('|').append(iIntValue).append('|').append(strArr[1]);
                                iIntValue = iIntValue;
                                it3 = it3;
                                c = '#';
                            }
/* 317 */                   sb2.append((CharSequence) sb3);
                            it = it2;
                        }
/* 320 */               if (strTrim2.length() == 0 && sb2.length() == 0) {
/* 257 */                   return "{\"list\":[]}";
                        }
/* 321 */               if (sb.length() == 0) {
/* 322 */                   sb.append("미트고");
/* 323 */                   sb2.append("바로보기$").append(strTrim).append("|1|1");
                        }
/* 326 */               JSONObject jSONObject = new JSONObject();
/* 327 */               jSONObject.put("vod_id", strTrim);
/* 328 */               jSONObject.put("vod_name", strTrim2);
/* 329 */               jSONObject.put("vod_pic", strGroup1);
/* 330 */               jSONObject.put("vod_actor", strKvField);
/* 331 */               jSONObject.put("vod_director", strKvField2);
/* 332 */               jSONObject.put("vod_area", strKvField4);
/* 333 */               jSONObject.put("vod_year", strKvField3);
/* 334 */               jSONObject.put("vod_content", strGroup2);
/* 335 */               jSONObject.put("vod_remarks", "");
/* 336 */               jSONObject.put("vod_play_from", sb.toString());
/* 337 */               jSONObject.put("vod_play_url", sb2.toString());
/* 338 */               JSONObject jSONObject2 = new JSONObject();
/* 339 */               jSONObject2.put("list", new JSONArray().put(jSONObject));
/* 340 */               return jSONObject2.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppMEETGO detailContent: " + String.valueOf(th));
/* 257 */               return "{\"list\":[]}";
                    }
                }

/* 347 */       private static String kvField(String str, String str2) {
/* 348 */           Matcher matcher = Pattern.compile(str2 + "\\s*[:：]</span>([^<]{1,120})<").matcher(str);
                    return matcher.find() ? unescape(matcher.group(1)).trim() : "";
                }

/* 353 */       private static String group1(String str, Pattern pattern) {
/* 354 */           Matcher matcher = pattern.matcher(str);
                    return matcher.find() ? unescape(matcher.group(1)).trim() : "";
                }

/* 359 */       private static String stripTags(String str) {
                    return unescape(str == null ? "" : str.replaceAll("<[^>]+>", " ").replaceAll("\\s+", " ").trim());
                }

/* 367 */       private static byte[] b64decode(String str) {
/* 368 */           if (str == null || str.length() == 0) {
/* 368 */               return new byte[0];
                    }
/* 369 */           StringBuilder sb = new StringBuilder(str.length());
/* 370 */           for (int i = 0; i < str.length(); i++) {
/* 371 */               char cCharAt = str.charAt(i);
                        if (cCharAt > ' ' && cCharAt != '\r' && cCharAt != '\n') {
/* 372 */                   sb.append(cCharAt);
                        }
                    }
/* 374 */           String strReplace = sb.toString().replace('-', '+').replace('_', '/');
/* 375 */           int iIndexOf = strReplace.indexOf(61);
                    if (iIndexOf >= 0) {
/* 376 */               strReplace = strReplace.substring(0, iIndexOf);
                    }
/* 377 */           int[] iArr = new int[128];
                    for (int i2 = 0; i2 < 128; i2++) {
/* 378 */               iArr[i2] = -1;
                    }
                    for (int i3 = 0; i3 < 64; i3++) {
/* 379 */               iArr[B64C.charAt(i3)] = i3;
                    }
/* 380 */           int length = strReplace.length();
/* 382 */           int iMax = Math.max(0, (length * 6) / 8);
                    byte[] bArr = new byte[iMax];
                    int i4 = 0;
                    int i5 = 0;
                    int i6 = 0;
                    for (int i7 = 0; i7 < length; i7++) {
/* 385 */               int i8 = strReplace.charAt(i7) < 128 ? iArr[strReplace.charAt(i7)] : -1;
                        if (i8 >= 0) {
                            i4 = (i4 << 6) | i8;
                            int i9 = i5 + 6;
                            if (i9 >= 8) {
                                i5 -= 2;
                                if (i6 < iMax) {
/* 391 */                           bArr[i6] = (byte) ((i4 >> i5) & 255);
                                    i6++;
                                }
                            } else {
                                i5 = i9;
                            }
                        }
                    }
                    return bArr;
                }

/* 397 */       private static String unscramble(String str, String str2) {
                    if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
/* 398 */               return "";
                    }
                    try {
/* 400 */               byte[] bArrB64decode = b64decode(str);
/* 401 */               if (bArrB64decode.length == 0) {
/* 398 */                   return "";
                        }
/* 402 */               byte[] bArr = new byte[bArrB64decode.length];
/* 403 */               for (int i = 0; i < bArrB64decode.length; i++) {
/* 404 */                   bArr[i] = (byte) ((bArrB64decode[i] & 255) ^ (str2.charAt(i % str2.length()) & 255));
                        }
/* 407 */               String strTrim = new String(b64decode(new String(bArr, StandardCharsets.ISO_8859_1)), StandardCharsets.UTF_8).trim();
                        return strTrim.startsWith("http") ? strTrim : "";
                    } catch (Throwable unused) {
/* 398 */               return "";
                    }
                }

/* 415 */       private static String decryptOnet(String str, String str2) {
/* 416 */           String strFetch = fetch(str, str2);
/* 417 */           ArrayList arrayList = new ArrayList();
/* 418 */           Matcher matcher = RE_PS_KEY.matcher(strFetch);
/* 419 */           while (matcher.find()) {
                        arrayList.add(matcher.group(1));
                    }
/* 420 */           if (!arrayList.contains("phpsite03")) {
/* 420 */               arrayList.add("phpsite03");
                    }
/* 421 */           Matcher matcher2 = RE_PS_EC.matcher(strFetch);
/* 422 */           while (matcher2.find()) {
/* 423 */               String strGroup = matcher2.group(1);
/* 424 */               Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
/* 425 */                   String strUnscramble = unscramble(strGroup, (String) it.next());
/* 426 */                   if (strUnscramble.length() > 0) {
                                return strUnscramble;
                            }
                        }
                    }
/* 429 */           return "";
                }

/* 434 */       private static String proxyRefOf(String str) {
                    try {
/* 435 */               URL url = new URL(str);
                        return url.getProtocol() + "://" + url.getHost() + "/";
                    } catch (Throwable unused) {
/* 437 */               return "https://xiaoca.top/";
                    }
                }

/* 442 */       private static JSONObject playResult(String str, String str2) {
                    try {
/* 443 */               JSONObject jSONObject = new JSONObject();
/* 444 */               jSONObject.put("User-Agent", UA);
/* 445 */               jSONObject.put("Referer", str2);
/* 446 */               JSONObject jSONObject2 = new JSONObject();
/* 447 */               jSONObject2.put("parse", 0);
/* 448 */               jSONObject2.put("url", str);
/* 449 */               jSONObject2.put("header", jSONObject);
/* 450 */               jSONObject2.put("playUrl", "");
                        return jSONObject2;
                    } catch (Throwable unused) {
                        return null;
                    }
                }

/* 460 */       public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    String strTrim;
                    String strGroup;
                    String strOptString;
                    String str3;
/* 461 */           String strU = u("https://meetgo18.top");
                    String strU2 = u("https://meetgo18.top/index.php/vod/detail/id/");
                    if (str2 == null) {
                        strTrim = "";
                    } else {
                        try {
                            strTrim = str2.trim();
                        } catch (Throwable th) {
                            SpiderDebug.log("AppMEETGO playerContent: " + String.valueOf(th));
/* 461 */                   return "{\"parse\":1,\"url\":\"\"}";
                        }
                    }
/* 462 */           if (strTrim.startsWith("http")) {
/* 463 */               JSONObject jSONObjectPlayResult = playResult(strTrim, "https://xiaoca.top/");
                        return jSONObjectPlayResult == null ? "{\"parse\":1,\"url\":\"\"}" : jSONObjectPlayResult.toString();
                    }
/* 466 */           String[] strArrSplit = strTrim.split("\\|");
/* 467 */           String str4 = strArrSplit.length > 0 ? strArrSplit[0] : "";
/* 468 */           String str5 = strArrSplit.length > 1 ? strArrSplit[1] : "1";
/* 469 */           String str6 = strArrSplit.length > 2 ? strArrSplit[2] : "1";
/* 471 */           if (str4.length() == 0) {
/* 461 */               return "{\"parse\":1,\"url\":\"\"}";
                    }
/* 474 */           String str7 = strU2 + str4 + ".html";
/* 475 */           String strFetch = fetch(str7, u("https://meetgo18.top/"));
/* 477 */           Matcher matcher = RE_PLAY_FOR_NID.matcher(strFetch);
                    while (true) {
/* 478 */               if (!matcher.find()) {
                            strGroup = "";
                            break;
                        }
/* 479 */               if (str5.equals(matcher.group(2)) && str6.equals(matcher.group(3))) {
/* 480 */                   strGroup = matcher.group(1);
                            break;
                        }
                    }
/* 484 */           if (strGroup.length() == 0) {
/* 486 */               Matcher matcher2 = RE_PLAY_FOR_NID.matcher(strFetch);
/* 487 */               while (matcher2.find()) {
/* 488 */                   if (str6.equals(matcher2.group(3))) {
/* 489 */                       strGroup = matcher2.group(1);
                                break;
                            }
                        }
                    }
/* 494 */           if (strGroup.length() == 0) {
/* 495 */               SpiderDebug.log("AppMEETGO player: play link not found");
/* 461 */               return "{\"parse\":1,\"url\":\"\"}";
                    }
/* 500 */           String str8 = strU + strGroup;
/* 501 */           String strFetch2 = fetch(str8, str7);
/* 503 */           Matcher matcher3 = RE_PLAYER_AAAA.matcher(strFetch2);
/* 504 */           if (matcher3.find()) {
                        try {
/* 508 */                   strOptString = new JSONObject(matcher3.group(1).replace("\\/", "/")).optString("url", "");
                        } catch (Throwable unused) {
                            strOptString = "";
                        }
                    } else {
                        strOptString = "";
                    }
/* 513 */           if (strOptString.startsWith("http")) {
/* 514 */               str3 = "https://xiaoca.top/one/onet.php?url=" + strOptString;
                    } else {
/* 517 */               Matcher matcher4 = RE_IFRAME_ID.matcher(strFetch2);
/* 518 */               boolean zFind = matcher4.find();
                        if (!zFind) {
/* 520 */                   matcher4 = RE_IFRAME_ANY.matcher(strFetch2);
/* 521 */                   zFind = matcher4.find();
                        }
                        if (zFind) {
/* 524 */                   String strReplace = matcher4.group(1).replace("&amp;", "&");
/* 525 */                   if (strReplace.startsWith("//")) {
                                str3 = "https:" + strReplace;
                            } else {
/* 526 */                       str3 = strReplace.startsWith("/") ? strU + strReplace : strReplace;
                            }
                        } else {
                            str3 = "";
                        }
                    }
/* 530 */           if (str3.length() == 0) {
/* 531 */               SpiderDebug.log("AppMEETGO player: target not found");
/* 461 */               return "{\"parse\":1,\"url\":\"\"}";
                    }
/* 536 */           String strDecryptOnet = decryptOnet(str3, str8);
/* 537 */           if (strDecryptOnet.length() != 0) {
/* 545 */               JSONObject jSONObjectPlayResult2 = playResult(strDecryptOnet, proxyRefOf(str3));
                        return jSONObjectPlayResult2 == null ? "{\"parse\":1,\"url\":\"\"}" : jSONObjectPlayResult2.toString();
                    }
/* 538 */           SpiderDebug.log("AppMEETGO player: unscramble failed");
/* 539 */           JSONObject jSONObject = new JSONObject();
/* 540 */           jSONObject.put("parse", 1);
/* 541 */           jSONObject.put("url", str3);
/* 542 */           jSONObject.put("header", "");
/* 543 */           return jSONObject.toString();
                }

/* 556 */       public String searchContent(String str, boolean z) {
/* 557 */           return searchContent(str, z, "1");
                }

/* 562 */       public String searchContent(String str, boolean z, String str2) {
                    String strTrim;
                    int i;
                    String strU = u("https://meetgo18.top/index.php/vod/search.html?wd=");
                    if (!z && str != null) {
                        try {
                            if (str.trim().length() != 0) {
                                String strFetch = fetch(strU + enc(str.trim()), u("https://meetgo18.top/"));
/* 565 */                       if (strFetch.length() == 0) {
/* 563 */                           return "{\"list\":[]}";
                                }
/* 566 */                       JSONObject jSONObject = new JSONObject();
/* 567 */                       jSONObject.put("list", parseItems(strFetch));
                                if (str2 == null) {
/* 570 */                           strTrim = "1";
                                } else {
                                    try {
                                        strTrim = str2.trim();
                                    } catch (Throwable unused) {
                                        i = 1;
                                    }
                                }
                                i = Integer.parseInt(strTrim);
/* 572 */                       jSONObject.put("page", i);
/* 573 */                       return jSONObject.toString();
                            }
                        } catch (Throwable th) {
                            SpiderDebug.log("AppMEETGO searchContent: " + String.valueOf(th));
                        }
                    }
/* 563 */           return "{\"list\":[]}";
                }
            }
