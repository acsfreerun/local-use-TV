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
            import java.util.Arrays;
            import java.util.Collections;
            import java.util.HashMap;
            import java.util.HashSet;
            import java.util.IdentityHashMap;
            import java.util.Iterator;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Set;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
/* 60 */    public class AppDODO extends Spider {
                private static final String HOST = "https://dodotv25.com";
                private static String SITE = "https://dodotv25.com";
                private static final int TIMEOUT = 20000;
                private static final String UA = "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36";
                private static final String[] CAT_IDS = {"1", "40", "41", "2", "42", "43", "3", "4", "5"};
                private static final String[] CAT_NAMES = {"电影", "韩国电影", "海外电影", "剧集", "韩剧", "海外剧", "综艺", "纪录片", "动漫"};
                private static final Pattern RE_VID = Pattern.compile("id=([0-9a-f]{32,64})");
                private static final Pattern RE_EP = Pattern.compile("(shplay\\.php\\?id=[0-9a-f]{32,64}(?:&idd=\\d+)?)");
                private static final Pattern RE_PAGE = Pattern.compile("page=(\\d+)");
                private static final Pattern RE_IFRAME_ID = Pattern.compile("<iframe[^>]*id=[\"']view_iframe[\"'][^>]*src=[\"']([^\"']+)[\"']", 2);
                private static final Pattern RE_IFRAME_ANY = Pattern.compile("<iframe[^>]*src=[\"']([^\"']*onet\\.php[^\"']*)[\"']", 2);
                private static final Pattern RE_PS_KEY = Pattern.compile("phpsitekey\\d*\\s*=\\s*[\"']([^\"']+)[\"']");
                private static final Pattern RE_PS_EC = Pattern.compile("phpsiteEc\\d*\\s*=\\s*[\"']([^\"']+)[\"']");
                private static final Pattern RE_WS = Pattern.compile("\\s+");
                private static final char[] B64C = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
                private static final Set<String> VOID_TAGS = Collections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", "br", "col", "embed", "hr", "img", "input", "link", "meta", "param", "source", "track", "wbr")));

                private static boolean isBlankChar(char c) {
                    return c <= ' ' || c == 160 || c == 12288 || c == 8203;
                }

                private static String u(String str) {
                    return str.replace("https://dodotv24.com", SITE);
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

/* 61 */        public boolean isVideoFormat(String str) {
/* 62 */            String lowerCase = str == null ? "" : str.toLowerCase();
                    return lowerCase.contains(".m3u8") || lowerCase.contains(".mp4") || lowerCase.contains(".m3u");
                }

/* 74 */        private static void sleep(long j) {
                    try {
/* 75 */                Thread.sleep(j);
                    } catch (Throwable unused) {
                    }
                }

/* 81 */        private static String enc(String str) {
                    if (str == null) {
/* 82 */                str = "";
                    }
                    try {
                        return URLEncoder.encode(str, "UTF-8");
                    } catch (Throwable unused) {
/* 82 */                return "";
                    }
                }

/* 88 */        private static byte[] readAll(InputStream inputStream) throws Exception {
/* 89 */            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/* 90 */            byte[] bArr = new byte[8192];
                    while (true) {
/* 92 */                int i = inputStream.read(bArr);
                        if (i == -1) {
/* 93 */                    inputStream.close();
/* 94 */                    return byteArrayOutputStream.toByteArray();
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                }

/* 98 */        private String fetch(String str, String str2) {
                    HttpURLConnection httpURLConnection;
                    Object th;
/* 99 */            if (str2 == null || str2.length() == 0) {
                        str2 = u("https://dodotv24.com/");
                    }
                    int i = 0;
                    while (true) {
/* 100 */               String str3 = "";
                        if (i >= 3) {
/* 100 */                   return "";
                        }
                        try {
/* 103 */                   httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                            try {
/* 104 */                       httpURLConnection.setConnectTimeout(TIMEOUT);
/* 105 */                       httpURLConnection.setReadTimeout(TIMEOUT);
/* 106 */                       httpURLConnection.setInstanceFollowRedirects(true);
/* 107 */                       httpURLConnection.setRequestProperty("User-Agent", UA);
/* 108 */                       httpURLConnection.setRequestProperty("Referer", str2);
/* 109 */                       httpURLConnection.setRequestProperty("Accept", "text/html,application/xhtml+xml,*/*;q=0.8");
/* 110 */                       httpURLConnection.setRequestProperty("Accept-Language", "ko-KR,ko;q=0.9,zh-CN;q=0.8");
/* 111 */                       int responseCode = httpURLConnection.getResponseCode();
/* 112 */                       InputStream errorStream = responseCode >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                                if (errorStream != null) {
/* 113 */                           str3 = new String(readAll(errorStream), StandardCharsets.UTF_8);
                                }
/* 114 */                       if (responseCode < 400 && str3.length() > 0) {
                                    if (httpURLConnection != null) {
                                        try {
/* 120 */                                   httpURLConnection.disconnect();
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    return str3;
                                }
/* 115 */                       SpiderDebug.log("AppDODO http " + responseCode + " " + str);
                                if (httpURLConnection != null) {
                                    try {
/* 120 */                               httpURLConnection.disconnect();
                                    } catch (Throwable unused2) {
                                    }
                                }
/* 124 */                       sleep(900L);
                                i++;
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    SpiderDebug.log("AppDODO http err(" + i + "): " + String.valueOf(th));
                                    if (httpURLConnection != null) {
                                    }
/* 124 */                           sleep(900L);
                                    i++;
                                } catch (Throwable th3) {
                                    if (httpURLConnection != null) {
                                        try {
/* 120 */                                   httpURLConnection.disconnect();
                                        } catch (Throwable unused3) {
                                        }
                                    }
/* 123 */                           throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            httpURLConnection = null;
                            th = th4;
                        }
                    }
                }

/* 134 */       private static byte[] b64decode(byte[] bArr) {
                    if (bArr == null) {
/* 135 */               return new byte[0];
                    }
/* 136 */           StringBuilder sb = new StringBuilder(bArr.length);
                    for (byte b : bArr) {
                        int i = b & 255;
                        if (i > 32 && i != 13 && i != 10) {
/* 139 */                   sb.append((char) i);
                        }
                    }
/* 141 */           return b64decode(sb.toString());
                }

/* 144 */       private static byte[] b64decode(String str) {
                    if (str == null) {
/* 145 */               return new byte[0];
                    }
/* 146 */           StringBuilder sb = new StringBuilder(str.length());
/* 147 */           for (int i = 0; i < str.length(); i++) {
/* 148 */               char cCharAt = str.charAt(i);
                        if (cCharAt > ' ' && cCharAt != '\r' && cCharAt != '\n') {
/* 149 */                   sb.append(cCharAt);
                        }
                    }
/* 151 */           String strReplace = sb.toString().replace('-', '+').replace('_', '/');
/* 152 */           int iIndexOf = strReplace.indexOf(61);
                    if (iIndexOf >= 0) {
/* 153 */               strReplace = strReplace.substring(0, iIndexOf);
                    }
/* 154 */           int[] iArr = new int[128];
                    for (int i2 = 0; i2 < 128; i2++) {
/* 155 */               iArr[i2] = -1;
                    }
                    int i3 = 0;
                    while (true) {
/* 156 */               char[] cArr = B64C;
                        if (i3 >= cArr.length) {
                            break;
                        }
                        iArr[cArr[i3]] = i3;
                        i3++;
                    }
/* 157 */           int length = (strReplace.length() * 3) / 4;
/* 158 */           if (strReplace.length() % 4 == 2) {
                        length++;
                    } else if (strReplace.length() % 4 == 3) {
                        length += 2;
                    }
/* 160 */           byte[] bArr = new byte[length];
                    int i4 = 0;
                    int i5 = 0;
                    int i6 = 0;
/* 162 */           for (int i7 = 0; i7 < strReplace.length(); i7++) {
/* 163 */               char cCharAt2 = strReplace.charAt(i7);
/* 164 */               int i8 = cCharAt2 < 128 ? iArr[cCharAt2] : -1;
                        if (i8 >= 0) {
                            i5 = (i5 << 6) | i8;
                            int i9 = i6 + 6;
                            if (i9 >= 8) {
                                i6 -= 2;
/* 170 */                       bArr[i4] = (byte) ((i5 >> i6) & 255);
                                i4++;
                            } else {
                                i6 = i9;
                            }
                        }
                    }
                    if (i4 == length) {
                        return bArr;
                    }
/* 174 */           byte[] bArr2 = new byte[i4];
/* 175 */           System.arraycopy(bArr, 0, bArr2, 0, i4);
                    return bArr2;
                }

/* 186 */       static final class Node {
                    final LinkedHashMap<String, String> attrs = new LinkedHashMap<>();
                    final List<Node> kids = new ArrayList();
                    Node parent;
                    String tag;
                    String text;

/* 187 */           Node(String str) {
/* 189 */               this.tag = str;
                    }

/* 192 */           String attr(String str) {
/* 193 */               String str2 = this.attrs.get(str);
                        return str2 == null ? "" : str2;
                    }
                }

/* 203 */       private static Node parseHtml(String str) {
                    int iIndexOf;
/* 204 */           Node node = new Node("#root");
/* 207 */           int length = str.length();
                    Node node2 = node;
                    int i = 0;
                    while (i < length) {
/* 209 */               int iIndexOf2 = str.indexOf(60, i);
                        if (iIndexOf2 < 0) {
/* 211 */                   addText(node2, str.substring(i));
                            break;
                        }
                        if (iIndexOf2 > i) {
/* 214 */                   addText(node2, str.substring(i, iIndexOf2));
                        }
/* 215 */               if (str.startsWith("<!--", iIndexOf2)) {
/* 216 */                   int iIndexOf3 = str.indexOf("-->", iIndexOf2 + 4);
                            i = iIndexOf3 < 0 ? length : iIndexOf3 + 3;
                        } else if (str.startsWith("<!", iIndexOf2) || str.startsWith("<?", iIndexOf2)) {
/* 221 */                   iIndexOf = str.indexOf(62, iIndexOf2);
                            if (iIndexOf >= 0) {
                                i = iIndexOf + 1;
                            }
                        } else {
/* 225 */                   int iTagEnd = tagEnd(str, iIndexOf2);
                            if (iTagEnd < 0) {
/* 227 */                       addText(node2, str.substring(iIndexOf2));
                                break;
                            }
/* 230 */                   String strTrim = str.substring(iIndexOf2 + 1, iTagEnd).trim();
                            i = iTagEnd + 1;
/* 232 */                   if (!strTrim.isEmpty()) {
/* 233 */                       if (strTrim.charAt(0) == '/') {
/* 234 */                           String lowerCase = strTrim.substring(1).trim().toLowerCase();
                                    Node node3 = node2;
/* 236 */                           while (node3 != null && !node3.tag.equals(lowerCase)) {
                                        node3 = node3.parent;
                                    }
/* 237 */                           if (node3 != null && node3.parent != null) {
                                        node2 = node3.parent;
                                    }
                                } else {
/* 240 */                           boolean zEndsWith = strTrim.endsWith("/");
                                    if (zEndsWith) {
/* 241 */                               strTrim = strTrim.substring(0, strTrim.length() - 1).trim();
                                    }
                                    int i2 = 0;
                                    while (true) {
/* 243 */                               if (i2 >= strTrim.length()) {
                                            i2 = -1;
                                            break;
                                        }
/* 244 */                               char cCharAt = strTrim.charAt(i2);
                                        if (cCharAt == ' ' || cCharAt == '\t' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '/' || cCharAt == '>') {
                                            break;
                                        }
                                        i2++;
                                    }
                                    String lowerCase2 = (i2 < 0 ? strTrim : strTrim.substring(0, i2)).trim().toLowerCase();
/* 251 */                           if (!lowerCase2.isEmpty()) {
/* 252 */                               Node node4 = new Node(lowerCase2);
                                        if (i2 >= 0) {
/* 253 */                                   parseAttrs(strTrim.substring(i2), node4);
                                        }
/* 254 */                               node4.parent = node2;
/* 255 */                               node2.kids.add(node4);
/* 256 */                               if (!zEndsWith && !VOID_TAGS.contains(lowerCase2)) {
/* 257 */                                   if (lowerCase2.equals("script") || lowerCase2.equals("style")) {
/* 258 */                                       int iIndexOfIgnoreCase = indexOfIgnoreCase(str, "</" + lowerCase2, i);
                                                if (iIndexOfIgnoreCase < 0) {
                                                    iIndexOfIgnoreCase = length;
                                                }
/* 260 */                                       String strSubstring = str.substring(i, iIndexOfIgnoreCase);
/* 261 */                                       if (!strSubstring.isEmpty()) {
                                                    addText(node4, strSubstring);
                                                }
/* 262 */                                       iIndexOf = str.indexOf(62, iIndexOfIgnoreCase);
                                                if (iIndexOf >= 0) {
                                                    i = iIndexOf + 1;
                                                }
                                            } else {
                                                node2 = node4;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return node;
                }

/* 272 */       private static int tagEnd(String str, int i) {
                    char c = 0;
/* 273 */           for (int i2 = i + 1; i2 < str.length(); i2++) {
/* 274 */               char cCharAt = str.charAt(i2);
                        if (c != 0) {
                            if (cCharAt == c) {
                                c = 0;
                            }
                        } else if (cCharAt == '\"' || cCharAt == '\'') {
                            c = cCharAt;
                        } else if (cCharAt == '>') {
                            return i2;
                        }
                    }
                    return -1;
                }

/* 288 */       private static int indexOfIgnoreCase(String str, String str2, int i) {
/* 289 */           int length = str.length() - str2.length();
                    for (int iMax = Math.max(0, i); iMax <= length; iMax++) {
/* 291 */               if (str.regionMatches(true, iMax, str2, 0, str2.length())) {
                            return iMax;
                        }
                    }
                    return -1;
                }

/* 297 */       private static void parseAttrs(String str, Node node) {
                    String strSubstring;
/* 298 */           int length = str.length();
                    int i = 0;
                    while (i < length) {
/* 300 */               while (i < length && Character.isWhitespace(str.charAt(i))) {
                            i++;
                        }
                        if (i >= length) {
                            return;
                        }
                        int i2 = i;
/* 303 */               while (i2 < length && !Character.isWhitespace(str.charAt(i2)) && str.charAt(i2) != '=') {
                            i2++;
                        }
/* 304 */               String lowerCase = str.substring(i, i2).toLowerCase();
/* 305 */               while (i2 < length && Character.isWhitespace(str.charAt(i2))) {
                            i2++;
                        }
/* 307 */               if (i2 < length && str.charAt(i2) == '=') {
/* 309 */                   do {
                                i2++;
                                if (i2 >= length) {
                                    break;
                                }
/* 309 */                   } while (Character.isWhitespace(str.charAt(i2)));
/* 310 */                   if (i2 < length && (str.charAt(i2) == '\"' || str.charAt(i2) == '\'')) {
                                int i3 = i2 + 1;
/* 311 */                       char cCharAt = str.charAt(i2);
                                int i4 = i3;
/* 313 */                       while (i4 < length && str.charAt(i4) != cCharAt) {
                                    i4++;
                                }
/* 314 */                       String strSubstring2 = str.substring(i3, Math.min(i4, length));
                                if (i4 < length) {
                                    i4++;
                                }
                                strSubstring = strSubstring2;
                                i2 = i4;
                            } else {
                                int i5 = i2;
/* 318 */                       while (i5 < length && !Character.isWhitespace(str.charAt(i5))) {
                                    i5++;
                                }
                                int i6 = i5;
/* 319 */                       strSubstring = str.substring(i2, i5);
                                i2 = i6;
                            }
                        } else {
/* 322 */                   strSubstring = "";
                        }
                        if (!lowerCase.isEmpty()) {
                            node.attrs.put(lowerCase, strSubstring);
                        }
                        i = i2;
                    }
                }

/* 326 */       private static void addText(Node node, String str) {
/* 327 */           if (str == null || str.isEmpty()) {
                        return;
                    }
/* 328 */           int size = node.kids.size() - 1;
/* 329 */           if (size >= 0 && "#text".equals(node.kids.get(size).tag)) {
                        node.kids.get(size).text += str;
                    } else {
/* 333 */               Node node2 = new Node("#text");
/* 334 */               node2.text = str;
/* 335 */               node2.parent = node;
/* 336 */               node.kids.add(node2);
                    }
                }

/* 338 */       static final class Sel {
                    String tag = "";
                    String id = "";
                    final List<String> classes = new ArrayList();
                    final List<String[]> attrs = new ArrayList();

/* 339 */           Sel() {
                    }
                }

/* 347 */       private static Sel parseSel(String str) {
                    int iIndexOf;
                    int i;
                    int iIndexOf2;
                    String strTrim;
                    String str2;
                    int i2;
                    char cCharAt;
/* 348 */           Sel sel = new Sel();
/* 349 */           String strTrim2 = str.trim();
/* 350 */           int iIndexOf3 = strTrim2.indexOf(91);
/* 351 */           String strSubstring = iIndexOf3 < 0 ? strTrim2 : strTrim2.substring(0, iIndexOf3);
                    int i3 = 0;
/* 353 */           while (i3 < strSubstring.length() && strSubstring.charAt(i3) != '.' && strSubstring.charAt(i3) != '#') {
                        i3++;
                    }
                    if (i3 > 0) {
/* 354 */               sel.tag = strSubstring.substring(0, i3).toLowerCase();
                    }
/* 355 */           while (i3 < strSubstring.length()) {
                        int i4 = i3 + 1;
/* 356 */               char cCharAt2 = strSubstring.charAt(i3);
                        int i5 = i4;
/* 358 */               while (i5 < strSubstring.length() && strSubstring.charAt(i5) != '.' && strSubstring.charAt(i5) != '#') {
                            i5++;
                        }
/* 359 */               String strSubstring2 = strSubstring.substring(i4, i5);
                        if (cCharAt2 == '.') {
/* 361 */                   if (!strSubstring2.isEmpty()) {
                                sel.classes.add(strSubstring2);
                            }
                        } else {
/* 363 */                   sel.id = strSubstring2;
                        }
                        i3 = i5;
                    }
                    if (iIndexOf3 >= 0) {
/* 368 */               while (iIndexOf3 < strTrim2.length() && (iIndexOf = strTrim2.indexOf(91, iIndexOf3)) >= 0 && (iIndexOf2 = strTrim2.indexOf(93, (i = iIndexOf + 1))) >= 0) {
/* 373 */                   String strTrim3 = strTrim2.substring(i, iIndexOf2).trim();
                            int i6 = iIndexOf2 + 1;
/* 375 */                   if (!strTrim3.isEmpty()) {
                                int i7 = 0;
                                while (true) {
                                    strTrim = "";
/* 380 */                           if (i7 >= strTrim3.length()) {
                                        i7 = -1;
                                        str2 = "";
                                        break;
                                    }
/* 381 */                           if (strTrim3.charAt(i7) == '=') {
/* 383 */                               str2 = "=";
                                        if (i7 <= 0 || ((cCharAt = strTrim3.charAt((i2 = i7 - 1))) != '^' && cCharAt != '*' && cCharAt != '$' && cCharAt != '~' && cCharAt != '|')) {
                                            break;
                                            break;
                                        }
/* 383 */                               str2 = String.valueOf(cCharAt) + "=";
                                        i7 = i2;
                                        break;
                                    }
                                    i7++;
                                }
                                if (i7 >= 0) {
/* 400 */                           String strTrim4 = strTrim3.substring(0, i7).trim();
/* 401 */                           int length = i7 + str2.length();
/* 402 */                           strTrim = length <= strTrim3.length() ? strTrim3.substring(length).trim() : "";
/* 403 */                           if (strTrim.length() >= 2 && ((strTrim.charAt(0) == '\"' || strTrim.charAt(0) == '\'') && strTrim.charAt(strTrim.length() - 1) == strTrim.charAt(0))) {
/* 406 */                               strTrim = strTrim.substring(1, strTrim.length() - 1);
                                    }
                                    strTrim3 = strTrim4;
                                }
/* 409 */                       if (!strTrim3.isEmpty()) {
                                    sel.attrs.add(new String[]{strTrim3.toLowerCase(), str2, strTrim});
                                }
                            }
                            iIndexOf3 = i6;
                        }
                    }
                    return sel;
                }

/* 415 */       private static boolean match(Node node, Sel sel) {
/* 416 */           if (node.tag.startsWith("#")) {
                        return false;
                    }
/* 417 */           if (!sel.tag.isEmpty() && !sel.tag.equals("*") && !sel.tag.equals(node.tag)) {
                        return false;
                    }
/* 418 */           if (!sel.id.isEmpty() && !sel.id.equals(node.attr("id"))) {
                        return false;
                    }
/* 419 */           if (!sel.classes.isEmpty()) {
                        String str = " " + node.attr("class").replace('\t', ' ').replace('\n', ' ').replace('\r', ' ') + " ";
/* 422 */               Iterator<String> it = sel.classes.iterator();
                        while (it.hasNext()) {
/* 423 */                   if (!str.contains(" " + it.next() + " ")) {
                                return false;
                            }
                        }
                    }
                    for (String[] strArr : sel.attrs) {
/* 427 */               String str2 = strArr[1];
/* 428 */               String str3 = strArr[2];
/* 429 */               if (str2.length() == 0) {
/* 430 */                   if (!node.attrs.containsKey(strArr[0])) {
                                return false;
                            }
                        } else {
/* 433 */                   String strAttr = node.attr(strArr[0]);
/* 434 */                   if (str2.equals("=")) {
/* 435 */                       if (!strAttr.equals(str3)) {
                                    return false;
                                }
                            } else if (str2.equals("^=")) {
/* 437 */                       if (!strAttr.startsWith(str3)) {
                                    return false;
                                }
                            } else if (str2.equals("*=")) {
/* 439 */                       if (strAttr.indexOf(str3) < 0) {
                                    return false;
                                }
                            } else if (str2.equals("$=") && !strAttr.endsWith(str3)) {
                                return false;
                            }
                        }
                    }
                    return true;
                }

/* 447 */       private static void collect(Node node, Sel sel, List<Node> list, Set<Node> set) {
                    for (Node node2 : node.kids) {
/* 449 */               if (!node2.tag.startsWith("#")) {
/* 450 */                   if (match(node2, sel) && set.add(node2)) {
                                list.add(node2);
                            }
/* 451 */                   collect(node2, sel, list, set);
                        }
                    }
                }

/* 455 */       private static List<Node> selectAll(Node node, String str) {
/* 456 */           ArrayList arrayList = new ArrayList();
/* 457 */           arrayList.add(node);
                    for (String str2 : str.trim().split("\\s+")) {
/* 459 */               if (!str2.isEmpty()) {
/* 460 */                   Sel sel = parseSel(str2);
/* 461 */                   ArrayList arrayList2 = new ArrayList();
/* 462 */                   Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
/* 463 */                   Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                collect((Node) it.next(), sel, arrayList2, setNewSetFromMap);
                            }
/* 465 */                   if (arrayList2.isEmpty()) {
                                return arrayList2;
                            }
                            arrayList = arrayList2;
                        }
                    }
                    return arrayList;
                }

/* 470 */       private static Node selectOne(Node node, String str) {
/* 471 */           List<Node> listSelectAll = selectAll(node, str);
/* 472 */           if (listSelectAll.isEmpty()) {
                        return null;
                    }
                    return listSelectAll.get(0);
                }

/* 475 */       private static void textWalk(Node node, StringBuilder sb, boolean z, List<String> list) {
                    for (Node node2 : node.kids) {
/* 477 */               if ("#text".equals(node2.tag)) {
/* 478 */                   String strUnescapeHtml = unescapeHtml(node2.text);
                            if (z) {
/* 479 */                       strUnescapeHtml = trimBlank(strUnescapeHtml);
                            }
/* 480 */                   if (!strUnescapeHtml.isEmpty()) {
                                if (list != null) {
/* 481 */                           list.add(strUnescapeHtml);
                                } else {
/* 482 */                           sb.append(strUnescapeHtml);
                                }
                            }
                        } else if (!"script".equals(node2.tag) && !"style".equals(node2.tag)) {
/* 487 */                   textWalk(node2, sb, z, list);
                        }
                    }
                }

/* 497 */       private static String trimBlank(String str) {
/* 498 */           int length = str.length();
                    int i = 0;
/* 499 */           while (i < length && isBlankChar(str.charAt(i))) {
                        i++;
                    }
/* 500 */           while (length > i && isBlankChar(str.charAt(length - 1))) {
                        length--;
                    }
/* 501 */           return str.substring(i, length);
                }

/* 505 */       private static String gtext(Node node) {
                    if (node == null) {
/* 506 */               return "";
                    }
/* 507 */           StringBuilder sb = new StringBuilder();
/* 508 */           textWalk(node, sb, true, null);
/* 509 */           return sb.toString();
                }

/* 513 */       private static String gtextSpaced(Node node) {
                    if (node == null) {
/* 514 */               return "";
                    }
/* 515 */           ArrayList<String> arrayList = new ArrayList();
/* 516 */           textWalk(node, new StringBuilder(), true, arrayList);
/* 517 */           StringBuilder sb = new StringBuilder();
                    for (String str : arrayList) {
/* 519 */               if (sb.length() > 0) {
                            sb.append(' ');
                        }
/* 520 */               sb.append(str);
                    }
/* 522 */           return RE_WS.matcher(sb.toString()).replaceAll(" ").trim();
                }

/* 525 */       private static String attrOf(Node node, String str) {
                    return node == null ? "" : unescapeHtml(node.attr(str));
                }

/* 529 */       private static String unescapeHtml(String str) {
                    int i;
/* 530 */           if (str == null || str.indexOf(38) < 0) {
                        return str == null ? "" : str;
                    }
/* 534 */           String strReplace = str.replace("&amp;", "&").replace("&lt;", "<").replace("&gt;", ">").replace("&quot;", "\"").replace("&apos;", "'").replace("&nbsp;", " ").replace("&nbsp", " ").replace("&emsp;", " ").replace("&ensp;", " ").replace("&thinsp;", " ");
/* 536 */           if (strReplace.indexOf("&#") < 0) {
                        return strReplace;
                    }
/* 537 */           StringBuilder sb = new StringBuilder();
                    int i2 = 0;
/* 539 */           while (i2 < strReplace.length()) {
/* 540 */               int iIndexOf = strReplace.indexOf("&#", i2);
                        if (iIndexOf < 0) {
/* 542 */                   sb.append((CharSequence) strReplace, i2, strReplace.length());
                            break;
                        }
/* 545 */               sb.append((CharSequence) strReplace, i2, iIndexOf);
/* 546 */               int iIndexOf2 = strReplace.indexOf(59, iIndexOf);
                        if (iIndexOf2 < 0 || iIndexOf2 - iIndexOf > 10) {
                            i2 = iIndexOf + 2;
/* 548 */                   sb.append((CharSequence) strReplace, iIndexOf, Math.min(i2, strReplace.length()));
                        } else {
/* 552 */                   String strSubstring = strReplace.substring(iIndexOf + 2, iIndexOf2);
                            try {
/* 555 */                       if (strSubstring.startsWith("x") || strSubstring.startsWith("X")) {
/* 555 */                           i = Integer.parseInt(strSubstring.substring(1), 16);
                                } else {
/* 556 */                           i = Integer.parseInt(strSubstring);
                                }
                            } catch (Throwable unused) {
                                i = -1;
                            }
                            if (i > 0) {
/* 559 */                       sb.appendCodePoint(i);
                            }
                            i2 = iIndexOf2 + 1;
                        }
                    }
/* 562 */           return sb.toString();
                }

/* 567 */       private JSONArray parseVItems(Node node) {
/* 568 */           JSONArray jSONArray = new JSONArray();
/* 569 */           HashSet hashSet = new HashSet();
                    for (Node node2 : selectAll(node, "a.v-item[href^=\"shplay.php?id=\"]")) {
/* 573 */               Matcher matcher = RE_VID.matcher(node2.attr("href"));
/* 574 */               if (matcher.find()) {
/* 575 */                   String strGroup = matcher.group(1);
/* 576 */                   if (hashSet.add(strGroup)) {
/* 577 */                       Node nodeSelectOne = selectOne(node2, "img.lazy-img");
/* 578 */                       Node nodeSelectOne2 = selectOne(node2, ".v-item-title");
/* 579 */                       Node nodeSelectOne3 = selectOne(node2, ".v-item-stars");
/* 580 */                       String strAttrOf = nodeSelectOne == null ? "" : attrOf(nodeSelectOne, "data-src");
/* 581 */                       if (strAttrOf.length() == 0 && nodeSelectOne != null) {
                                    strAttrOf = attrOf(nodeSelectOne, "src");
                                }
                                try {
/* 583 */                           JSONObject jSONObject = new JSONObject();
/* 584 */                           jSONObject.put("vod_id", strGroup);
/* 585 */                           jSONObject.put("vod_name", gtext(nodeSelectOne2));
/* 586 */                           jSONObject.put("vod_pic", strAttrOf);
/* 587 */                           jSONObject.put("vod_remarks", gtext(nodeSelectOne3));
/* 588 */                           jSONArray.put(jSONObject);
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    }
                    return jSONArray;
                }

/* 599 */       public String homeContent(boolean z) {
                    try {
/* 600 */               JSONArray jSONArray = new JSONArray();
                        int i = 0;
                        while (true) {
/* 601 */                   String[] strArr = CAT_IDS;
                            if (i < strArr.length) {
/* 602 */                       JSONObject jSONObject = new JSONObject();
/* 603 */                       jSONObject.put("type_id", strArr[i]);
/* 604 */                       jSONObject.put("type_name", CAT_NAMES[i]);
/* 605 */                       jSONArray.put(jSONObject);
                                i++;
                            } else {
/* 607 */                       JSONObject jSONObject2 = new JSONObject();
/* 608 */                       jSONObject2.put("class", jSONArray);
/* 609 */                       return jSONObject2.toString();
                            }
                        }
                    } catch (Throwable unused) {
/* 611 */               return "{\"class\":[]}";
                    }
                }

/* 617 */       public String homeVideoContent() {
/* 618 */           String strU = u("https://dodotv24.com/");
                    try {
                        String strFetch = fetch(strU, strU);
/* 619 */               if (strFetch.length() > 0) {
/* 620 */                   JSONArray vItems = parseVItems(parseHtml(strFetch));
/* 621 */                   JSONArray jSONArray = new JSONArray();
/* 622 */                   for (int i = 0; i < vItems.length() && i < 24; i++) {
                                jSONArray.put(vItems.getJSONObject(i));
                            }
/* 623 */                   JSONObject jSONObject = new JSONObject();
/* 624 */                   jSONObject.put("list", jSONArray);
/* 625 */                   return jSONObject.toString();
                        }
/* 630 */               return "{\"list\":[]}";
                    } catch (Throwable th) {
                        SpiderDebug.log("AppDODO homeVideoContent: " + String.valueOf(th));
/* 630 */               return "{\"list\":[]}";
                    }
                }

/* 636 */       public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    String strTrim;
                    int i;
                    String str3;
                    int i2;
                    if (str2 == null) {
/* 637 */               strTrim = "1";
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
                    String strU = u("https://dodotv24.com/show.php?tid=");
                    try {
                        if (i <= 1) {
/* 644 */                   str3 = strU + str + "&order_type=";
                        } else {
/* 646 */                   str3 = strU + str + "&order_type=&limit=24&page=" + i;
                        }
/* 648 */               String strFetch = fetch(str3, u("https://dodotv24.com/"));
/* 649 */               JSONArray jSONArray = new JSONArray();
/* 651 */               if (strFetch.length() > 0) {
/* 652 */                   Node html = parseHtml(strFetch);
/* 653 */                   jSONArray = parseVItems(html);
/* 655 */                   Iterator<Node> it = selectAll(html, "ul.pagination li a[href*=\"page=\"]").iterator();
                            i2 = 0;
                            while (it.hasNext()) {
/* 656 */                       Matcher matcher = RE_PAGE.matcher(it.next().attr("href"));
/* 657 */                       while (matcher.find()) {
/* 659 */                           int i3 = Integer.parseInt(matcher.group(1));
                                    if (i3 > i2) {
                                        i2 = i3;
                                    }
                                }
                            }
                            if (i2 <= 0) {
                                i2 = 1;
                            }
                            if (i2 < i) {
                                i2 = i;
                            }
                        } else {
                            i2 = 1;
                        }
/* 668 */               JSONObject jSONObject = new JSONObject();
/* 669 */               jSONObject.put("list", jSONArray);
/* 670 */               jSONObject.put("page", i);
/* 671 */               jSONObject.put("pagecount", i2);
/* 672 */               jSONObject.put("limit", 24);
/* 673 */               jSONObject.put("total", i2 * 24);
/* 674 */               return jSONObject.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppDODO categoryContent: " + String.valueOf(th));
                        try {
/* 678 */                   JSONObject jSONObject2 = new JSONObject();
/* 679 */                   jSONObject2.put("list", new JSONArray());
/* 680 */                   jSONObject2.put("page", i);
/* 681 */                   jSONObject2.put("pagecount", 1);
/* 682 */                   jSONObject2.put("limit", 24);
/* 683 */                   jSONObject2.put("total", 0);
/* 684 */                   return jSONObject2.toString();
                        } catch (Throwable unused2) {
/* 686 */                   return "{\"list\":[]}";
                        }
                    }
                }

/* 693 */       public String detailContent(List<String> list) {
                    String strAttrOf;
                    String str = "";
                    String strU = u("https://dodotv24.com/shplay.php?id=");
                    try {
/* 694 */               String strTrim = list.get(0).trim();
                        try {
/* 696 */                   String strFetch = fetch(strU + strTrim, u("https://dodotv24.com/"));
/* 697 */                   if (strFetch.length() == 0) {
/* 694 */                       return "{\"list\":[]}";
                            }
/* 698 */                   Node html = parseHtml(strFetch);
/* 700 */                   Node nodeSelectOne = selectOne(html, "strong.detail-title");
                            if (nodeSelectOne == null) {
/* 701 */                       nodeSelectOne = selectOne(html, "strong");
                            }
/* 703 */                   String strTrim2 = gtext(nodeSelectOne).replaceAll("\\s*제\\s*\\d+\\s*화\\s*$", "").trim();
/* 706 */                   Node nodeSelectOne2 = selectOne(html, "div.detail-box img.lazy-img");
                            if (nodeSelectOne2 != null) {
/* 708 */                       strAttrOf = attrOf(nodeSelectOne2, "data-src");
/* 709 */                       if (strAttrOf.length() == 0) {
                                    strAttrOf = attrOf(nodeSelectOne2, "src");
                                }
                            } else {
                                strAttrOf = "";
                            }
/* 712 */                   LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Node node : selectAll(html, "div.detail-info-row")) {
/* 714 */                       Node nodeSelectOne3 = selectOne(node, "div.detail-info-row-side");
/* 715 */                       Node nodeSelectOne4 = selectOne(node, "div.detail-info-row-main");
                                if (nodeSelectOne3 != null && nodeSelectOne4 != null) {
/* 717 */                           String strTrim3 = gtext(nodeSelectOne3).replaceAll("[:：]+$", "").trim();
/* 718 */                           String strGtext = gtext(nodeSelectOne4);
/* 719 */                           if (strTrim3.length() > 0 && strGtext.length() > 0) {
                                        linkedHashMap.put(strTrim3, strGtext);
                                    }
                                }
                            }
/* 722 */                   String strDef = def((String) linkedHashMap.get("국가"));
/* 723 */                   String strDef2 = def((String) linkedHashMap.get("장르"));
/* 724 */                   String strDef3 = def((String) linkedHashMap.get("감독"));
/* 725 */                   String strDef4 = def((String) linkedHashMap.get("출연"));
/* 726 */                   String strGtextSpaced = gtextSpaced(selectOne(html, "div.detail-desc"));
/* 728 */                   ArrayList<String[]> arrayList = new ArrayList();
                            for (Node node2 : selectAll(html, "a.episode-item[href*=\"shplay.php?id=\"]")) {
/* 730 */                       String strTrim4 = gtext(node2).replaceAll("\\s*VIP\\s*$", str).trim();
/* 731 */                       if (strTrim4.length() != 0) {
                                    String str2 = str;
/* 733 */                           Matcher matcher = RE_EP.matcher(attrOf(node2, "href").replace("&amp;", "&"));
/* 734 */                           if (matcher.find()) {
                                        arrayList.add(new String[]{strTrim4, matcher.group(1)});
                                    }
                                    str = str2;
                                }
                            }
                            String str3 = str;
/* 737 */                   for (int i = 1; i < arrayList.size(); i++) {
/* 738 */                       String[] strArr = (String[]) arrayList.get(i);
                                int i2 = i - 1;
/* 740 */                       while (i2 >= 0 && epNum(((String[]) arrayList.get(i2))[0]) > epNum(strArr[0])) {
/* 741 */                           arrayList.set(i2 + 1, (String[]) arrayList.get(i2));
                                    i2--;
                                }
/* 744 */                       arrayList.set(i2 + 1, strArr);
                            }
/* 747 */                   StringBuilder sb = new StringBuilder();
                            for (String[] strArr2 : arrayList) {
/* 749 */                       if (sb.length() > 0) {
                                    sb.append('#');
                                }
/* 750 */                       sb.append(strArr2[0]).append('$').append(strArr2[1]);
                            }
/* 753 */                   if (strTrim2.length() == 0 && sb.length() == 0) {
/* 694 */                       return "{\"list\":[]}";
                            }
/* 755 */                   JSONObject jSONObject = new JSONObject();
/* 756 */                   jSONObject.put("vod_id", strTrim);
/* 757 */                   jSONObject.put("vod_name", strTrim2);
/* 758 */                   jSONObject.put("vod_pic", strAttrOf);
/* 759 */                   jSONObject.put("type_name", strDef2);
/* 760 */                   jSONObject.put("vod_director", strDef3);
/* 761 */                   jSONObject.put("vod_actor", strDef4);
/* 762 */                   jSONObject.put("vod_area", strDef);
/* 763 */                   jSONObject.put("vod_content", strGtextSpaced);
/* 764 */                   jSONObject.put("vod_remarks", arrayList.isEmpty() ? str3 : arrayList.size() + "集");
/* 765 */                   jSONObject.put("vod_play_from", "dodotv");
/* 766 */                   jSONObject.put("vod_play_url", sb.toString());
/* 767 */                   JSONObject jSONObject2 = new JSONObject();
/* 768 */                   jSONObject2.put("list", new JSONArray().put(jSONObject));
/* 769 */                   return jSONObject2.toString();
                        } catch (Throwable th) {
                            th = th;
                            SpiderDebug.log("AppDODO detailContent: " + String.valueOf(th));
/* 694 */                   return "{\"list\":[]}";
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }

/* 776 */       private static String def(String str) {
                    return str == null ? "" : str;
                }

/* 780 */       private static int epNum(String str) {
/* 781 */           Pattern patternCompile = Pattern.compile("(\\d+)");
                    if (str == null) {
                        str = "";
                    }
                    Matcher matcher = patternCompile.matcher(str);
/* 782 */           if (!matcher.find()) {
                        return Integer.MAX_VALUE;
                    }
                    try {
/* 784 */               return Integer.parseInt(matcher.group(1));
                    } catch (Throwable unused) {
                        return Integer.MAX_VALUE;
                    }
                }

/* 794 */       private static String unscramble(String str, String str2) {
                    if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
/* 795 */               return "";
                    }
                    try {
/* 797 */               byte[] bArrB64decode = b64decode(str);
/* 798 */               if (bArrB64decode.length == 0) {
/* 795 */                   return "";
                        }
/* 799 */               byte[] bArr = new byte[bArrB64decode.length];
/* 800 */               for (int i = 0; i < bArrB64decode.length; i++) {
/* 801 */                   bArr[i] = (byte) ((bArrB64decode[i] & 255) ^ (str2.charAt(i % str2.length()) & 255));
                        }
/* 803 */               String strTrim = new String(b64decode(bArr), StandardCharsets.UTF_8).trim();
                        return strTrim.startsWith("http") ? strTrim : "";
                    } catch (Throwable unused) {
/* 795 */               return "";
                    }
                }

/* 811 */       private static String cleanM3u8(String str) {
                    if (str == null) {
/* 812 */               str = "";
                    }
/* 812 */           return urlDecode(str).trim().replaceAll("\\?srt.*$", "");
                }

/* 817 */       private static String urlDecode(String str) {
                    try {
/* 818 */               return URLDecoder.decode(str, "UTF-8");
                    } catch (Throwable unused) {
                        return str;
                    }
                }

/* 826 */       public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    String strTrim;
                    int iIndexOf;
                    if (str2 == null) {
                        strTrim = "";
                    } else {
                        try {
                            strTrim = str2.trim();
                        } catch (Throwable th) {
                            SpiderDebug.log("AppDODO playerContent: " + String.valueOf(th));
                            return "{\"parse\":1,\"url\":\"\",\"header\":\"\"}";
                        }
                    }
/* 828 */           while (strTrim.startsWith("/")) {
                        strTrim = strTrim.substring(1);
                    }
/* 829 */           boolean zStartsWith = strTrim.startsWith("http://");
                    String strU = u("https://dodotv24.com/");
                    if (!zStartsWith && !strTrim.startsWith("https://")) {
/* 830 */               strTrim = strU + strTrim;
                    }
/* 832 */           String strFetch = fetch(strTrim, strU);
/* 834 */           Matcher matcher = RE_IFRAME_ID.matcher(strFetch);
/* 835 */           boolean zFind = matcher.find();
                    if (!zFind) {
/* 837 */               matcher = RE_IFRAME_ANY.matcher(strFetch);
/* 838 */               zFind = matcher.find();
                    }
                    if (!zFind) {
/* 841 */               SpiderDebug.log("AppDODO player: iframe not found");
                        return "{\"parse\":1,\"url\":\"\",\"header\":\"\"}";
                    }
/* 844 */           String strReplace = matcher.group(1).replace("&amp;", "&");
/* 845 */           if (strReplace.startsWith("//")) {
                        strReplace = "https:" + strReplace;
                    } else if (strReplace.startsWith("/")) {
                        strReplace = u("https://dodotv24.com") + strReplace;
                    }
/* 849 */           String strFetch2 = fetch(strReplace, strTrim);
/* 852 */           ArrayList arrayList = new ArrayList();
/* 853 */           Matcher matcher2 = RE_PS_KEY.matcher(strFetch2);
/* 854 */           while (matcher2.find()) {
                        arrayList.add(matcher2.group(1));
                    }
/* 855 */           if (!arrayList.contains("phpsite03")) {
/* 827 */               arrayList.add("phpsite03");
                    }
/* 856 */           Matcher matcher3 = RE_PS_EC.matcher(strFetch2);
                    String strCleanM3u8 = "";
/* 857 */           while (matcher3.find() && strCleanM3u8.length() == 0) {
/* 858 */               String strGroup = matcher3.group(1);
/* 859 */               Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
/* 860 */                   strCleanM3u8 = unscramble(strGroup, (String) it.next());
/* 861 */                   if (strCleanM3u8.length() > 0) {
                                break;
                            }
                        }
                    }
/* 865 */           String str3 = "https://xiaoca.top/";
                    try {
/* 867 */               URL url = new URL(strReplace);
                        str3 = url.getProtocol() + "://" + url.getHost() + "/";
                    } catch (Throwable unused) {
                    }
/* 872 */           if (strCleanM3u8.length() == 0 && (iIndexOf = strReplace.indexOf(63)) > 0) {
                        for (String str4 : strReplace.substring(iIndexOf + 1).split("&")) {
/* 877 */                   if (str4.startsWith("url=")) {
/* 878 */                       strCleanM3u8 = cleanM3u8(str4.substring(4));
                                break;
                            }
                        }
                    }
/* 884 */           if (strCleanM3u8.length() == 0) {
/* 885 */               SpiderDebug.log("AppDODO player: unscramble failed");
/* 886 */               JSONObject jSONObject = new JSONObject();
/* 887 */               jSONObject.put("parse", 1);
/* 888 */               jSONObject.put("url", strReplace);
/* 889 */               jSONObject.put("header", "");
/* 890 */               return jSONObject.toString();
                    }
/* 893 */           JSONObject jSONObject2 = new JSONObject();
/* 894 */           jSONObject2.put("User-Agent", UA);
/* 895 */           jSONObject2.put("Referer", str3);
/* 896 */           JSONObject jSONObject3 = new JSONObject();
/* 897 */           jSONObject3.put("parse", 0);
/* 898 */           jSONObject3.put("url", strCleanM3u8);
/* 899 */           jSONObject3.put("header", jSONObject2);
/* 900 */           jSONObject3.put("playUrl", "");
/* 901 */           return jSONObject3.toString();
                }

/* 911 */       public String searchContent(String str, boolean z) {
/* 912 */           return searchContent(str, z, "1");
                }

/* 917 */       public String searchContent(String str, boolean z, String str2) {
                    String strTrim;
                    int i;
                    String strU = u("https://dodotv24.com/search.php?keyword=");
                    if (!z && str != null) {
                        try {
                            if (str.trim().length() != 0) {
                                String strFetch = fetch(strU + enc(str.trim()), u("https://dodotv24.com/"));
/* 920 */                       if (strFetch.length() == 0) {
/* 918 */                           return "{\"list\":[]}";
                                }
/* 921 */                       JSONObject jSONObject = new JSONObject();
/* 922 */                       jSONObject.put("list", parseVItems(parseHtml(strFetch)));
                                if (str2 == null) {
/* 925 */                           strTrim = "1";
                                } else {
                                    try {
                                        strTrim = str2.trim();
                                    } catch (Throwable unused) {
                                        i = 1;
                                    }
                                }
                                i = Integer.parseInt(strTrim);
/* 928 */                       jSONObject.put("page", i);
/* 929 */                       return jSONObject.toString();
                            }
                        } catch (Throwable th) {
                            SpiderDebug.log("AppDODO searchContent: " + String.valueOf(th));
                        }
                    }
/* 918 */           return "{\"list\":[]}";
                }
            }
