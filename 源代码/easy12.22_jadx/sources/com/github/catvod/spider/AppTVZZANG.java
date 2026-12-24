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
            import java.util.HashMap;
            import java.util.List;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
/* 43 */    public class AppTVZZANG extends Spider {
                private static final String API = "https://api.komovie.xyz/user_api2/";
                private static final String[] CAT_IDS = {"1", "2", "3", "4", "5", "6", "9"};
                private static final String[] CAT_NAMES = {"电影", "剧集", "综艺", "时事", "动画", "OTT综艺", "过往剧集"};
                private static final String REF = "https://tvzzang5.com/";
                private static String SITE = "https://tvzzang5.com";
                private static final int TIMEOUT = 20000;
                private static final String UA = "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36";

                private static String u(String str) {
                    return str.replace("https://tvzzang5.com", SITE);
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

/* 44 */        public boolean isVideoFormat(String str) {
/* 45 */            String lowerCase = str == null ? "" : str.toLowerCase();
                    return lowerCase.contains(".m3u8") || lowerCase.contains(".mp4") || lowerCase.contains(".m3u");
                }

/* 56 */        private static String fetch(String str) {
                    HttpURLConnection httpURLConnection = null;
                    try {
/* 59 */                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                        try {
/* 60 */                    httpURLConnection2.setConnectTimeout(TIMEOUT);
/* 61 */                    httpURLConnection2.setReadTimeout(TIMEOUT);
/* 62 */                    httpURLConnection2.setRequestProperty("User-Agent", UA);
/* 63 */                    httpURLConnection2.setRequestProperty("Referer", u(REF));
/* 64 */                    httpURLConnection2.setRequestProperty("Accept", "application/json,*/*");
/* 66 */                    InputStream errorStream = httpURLConnection2.getResponseCode() >= 400 ? httpURLConnection2.getErrorStream() : httpURLConnection2.getInputStream();
                            if (errorStream == null) {
                                if (httpURLConnection2 != null) {
                                    try {
/* 77 */                                httpURLConnection2.disconnect();
                                    } catch (Throwable unused) {
                                    }
                                }
/* 57 */                        return "";
                            }
/* 68 */                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/* 69 */                    byte[] bArr = new byte[8192];
                            while (true) {
/* 71 */                        int i = errorStream.read(bArr);
                                if (i > 0) {
                                    byteArrayOutputStream.write(bArr, 0, i);
                                } else {
                                    try {
                                        break;
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
/* 72 */                    errorStream.close();
/* 73 */                    String str2 = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                            if (httpURLConnection2 != null) {
                                try {
/* 77 */                            httpURLConnection2.disconnect();
                                } catch (Throwable unused3) {
                                }
                            }
                            return str2;
                        } catch (Throwable unused4) {
                            httpURLConnection = httpURLConnection2;
                            if (httpURLConnection != null) {
                                try {
                                    httpURLConnection.disconnect();
                                } catch (Throwable unused5) {
                                }
                            }
/* 57 */                    return "";
                        }
                    } catch (Throwable unused6) {
                    }
                }

/* 82 */        private static String enc(String str) {
                    try {
/* 83 */                return URLEncoder.encode(str, "UTF-8");
                    } catch (Throwable unused) {
                        return str;
                    }
                }

/* 90 */        private static JSONObject fetchJson(String str) {
                    try {
/* 91 */                String strFetch = fetch(str);
/* 92 */                if (strFetch.length() == 0) {
                            return null;
                        }
/* 93 */                return new JSONObject(strFetch);
                    } catch (Throwable unused) {
                        return null;
                    }
                }

/* 100 */       private static JSONArray dataList(JSONObject jSONObject) {
                    if (jSONObject != null) {
                        try {
/* 101 */                   if (jSONObject.optInt("code", -1) == 0) {
/* 102 */                       Object objOpt = jSONObject.opt("data");
/* 103 */                       if (objOpt instanceof JSONArray) {
                                    return (JSONArray) objOpt;
                                }
/* 104 */                       if (objOpt instanceof JSONObject) {
/* 105 */                           JSONObject jSONObject2 = (JSONObject) objOpt;
/* 106 */                           String[] strArr = {"list", "recommend", "top_list"};
                                    for (int i = 0; i < 3; i++) {
/* 107 */                               JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(strArr[i]);
                                        if (jSONArrayOptJSONArray != null) {
                                            return jSONArrayOptJSONArray;
                                        }
                                    }
                                }
/* 112 */                       return new JSONArray();
                            }
                        } catch (Throwable unused) {
                        }
                    }
/* 101 */           return new JSONArray();
                }

/* 115 */       private static JSONArray itemsOf(JSONArray jSONArray, String str) {
                    JSONArray jSONArray2 = new JSONArray();
/* 118 */           for (int i = 0; i < jSONArray.length(); i++) {
                        try {
/* 119 */                   JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject != null) {
/* 121 */                       String strOptString = jSONObjectOptJSONObject.optString(str, "");
/* 116 */                       String strOptString2 = jSONObjectOptJSONObject.optString("title", "");
/* 123 */                       if (strOptString.length() != 0 && strOptString2.length() != 0) {
/* 124 */                           JSONObject jSONObject = new JSONObject();
/* 125 */                           jSONObject.put("vod_id", strOptString);
/* 126 */                           jSONObject.put("vod_name", strOptString2);
/* 127 */                           jSONObject.put("vod_pic", jSONObjectOptJSONObject.optString("image", ""));
/* 116 */                           String strOptString3 = jSONObjectOptJSONObject.optString("star", "");
/* 129 */                           if (strOptString3.length() > 0) {
                                        jSONObject.put("vod_remarks", strOptString3);
                                    }
/* 130 */                           jSONArray2.put(jSONObject);
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    return jSONArray2;
                }

/* 140 */       public String homeContent(boolean z) {
                    try {
/* 141 */               JSONArray jSONArray = new JSONArray();
                        int i = 0;
                        while (true) {
/* 142 */                   String[] strArr = CAT_IDS;
                            if (i < strArr.length) {
/* 143 */                       JSONObject jSONObject = new JSONObject();
/* 144 */                       jSONObject.put("type_id", strArr[i]);
/* 145 */                       jSONObject.put("type_name", CAT_NAMES[i]);
/* 146 */                       jSONArray.put(jSONObject);
                                i++;
                            } else {
/* 148 */                       JSONObject jSONObject2 = new JSONObject();
/* 149 */                       jSONObject2.put("class", jSONArray);
/* 150 */                       return jSONObject2.toString();
                            }
                        }
                    } catch (Throwable unused) {
/* 152 */               return "{\"class\":[]}";
                    }
                }

/* 158 */       public String homeVideoContent() {
                    try {
/* 160 */               JSONArray jSONArrayDataList = dataList(fetchJson("https://api.komovie.xyz/user_api2/index?mark=tvzzang"));
/* 161 */               JSONObject jSONObject = new JSONObject();
/* 162 */               JSONArray jSONArrayItemsOf = itemsOf(jSONArrayDataList, "id");
/* 163 */               JSONArray jSONArray = new JSONArray();
/* 164 */               for (int i = 0; i < jSONArrayItemsOf.length() && i < 24; i++) {
                            jSONArray.put(jSONArrayItemsOf.getJSONObject(i));
                        }
/* 165 */               jSONObject.put("list", jSONArray);
/* 166 */               return jSONObject.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppTVZZANG homeVideoContent: " + String.valueOf(th));
/* 170 */               return "{\"list\":[]}";
                    }
                }

/* 174 */       public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    String strTrim;
                    int i;
                    int iMax = 1;
                    if (str2 == null) {
/* 177 */               strTrim = "1";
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
/* 182 */               JSONObject jSONObjectFetchJson = fetchJson("https://api.komovie.xyz/user_api2/type?mark=tvzzang&type0=" + str + "&type1=0&type2=0&type3=0&type4=0&order=0&limit=30&page=" + i);
/* 183 */               JSONArray jSONArrayDataList = dataList(jSONObjectFetchJson);
                        try {
/* 186 */                   iMax = Math.max(1, jSONObjectFetchJson.optInt("pagecount", 1));
                        } catch (Throwable unused2) {
                        }
/* 188 */               JSONObject jSONObject = new JSONObject();
/* 189 */               jSONObject.put("list", itemsOf(jSONArrayDataList, "id"));
/* 190 */               jSONObject.put("page", i);
/* 191 */               jSONObject.put("pagecount", iMax);
/* 192 */               jSONObject.put("limit", 30);
/* 193 */               jSONObject.put("total", iMax * 30);
/* 194 */               return jSONObject.toString();
                    } catch (Throwable th) {
                        SpiderDebug.log("AppTVZZANG categoryContent: " + String.valueOf(th));
/* 198 */               return "{\"list\":[]}";
                    }
                }

/* 203 */       public String detailContent(List<String> list) {
                    String string;
                    try {
/* 204 */               String strTrim = list.get(0).trim();
/* 205 */               JSONObject jSONObjectFetchJson = fetchJson("https://api.komovie.xyz/user_api2/detail?mark=tvzzang&top=8&id=" + strTrim);
/* 206 */               if (jSONObjectFetchJson != null && jSONObjectFetchJson.optInt("code", -1) == 0) {
                            try {
/* 209 */                       JSONObject jSONObject = jSONObjectFetchJson.getJSONObject("data").getJSONObject("detail");
/* 214 */                       StringBuilder sb = new StringBuilder();
/* 215 */                       StringBuilder sb2 = new StringBuilder();
                                for (int i = 1; i <= 8; i++) {
/* 217 */                           JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("play" + i);
/* 218 */                           if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
/* 219 */                               if (sb.length() > 0) {
/* 220 */                                   sb.append('#');
/* 221 */                                   sb2.append('#');
                                        }
/* 223 */                               sb.append("티비짱").append(i);
/* 224 */                               StringBuilder sb3 = new StringBuilder();
/* 225 */                               for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
/* 226 */                                   JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                                            if (jSONObjectOptJSONObject != null) {
/* 216 */                                       String strOptString = jSONObjectOptJSONObject.optString("tit", "");
/* 216 */                                       String strOptString2 = jSONObjectOptJSONObject.optString("url", "");
/* 230 */                                       if (strOptString2.length() != 0) {
/* 231 */                                           if (strOptString.length() == 0) {
                                                        strOptString = "제" + (i2 + 1) + "회";
                                                    }
/* 232 */                                           if (sb3.length() > 0) {
                                                        sb3.append('#');
                                                    }
/* 233 */                                           sb3.append(strOptString).append('$').append(strOptString2);
                                                }
                                            }
                                        }
/* 235 */                               sb2.append((CharSequence) sb3);
                                    }
                                }
/* 237 */                       if (sb2.length() == 0) {
/* 204 */                           return "{\"list\":[]}";
                                }
/* 239 */                       JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("tags");
/* 240 */                       StringBuilder sb4 = new StringBuilder();
                                if (jSONArrayOptJSONArray2 != null) {
/* 242 */                           for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length() && i3 < 6; i3++) {
                                        try {
/* 245 */                                   string = jSONArrayOptJSONArray2.getString(i3);
                                        } catch (Throwable unused) {
/* 216 */                                   string = "";
                                        }
/* 247 */                               if (string.length() != 0) {
/* 248 */                                   if (sb4.length() > 0) {
                                                sb4.append(",");
                                            }
/* 249 */                                   sb4.append(string);
                                        }
                                    }
                                }
/* 253 */                       JSONObject jSONObject2 = new JSONObject();
/* 254 */                       jSONObject2.put("vod_id", strTrim);
/* 255 */                       jSONObject2.put("vod_name", jSONObject.optString("title", ""));
/* 256 */                       jSONObject2.put("vod_pic", jSONObject.optString("image", ""));
/* 257 */                       jSONObject2.put("type_name", sb4.toString());
/* 258 */                       jSONObject2.put("vod_director", jSONObject.optString("director", ""));
/* 259 */                       jSONObject2.put("vod_actor", jSONObject.optString("star", ""));
/* 260 */                       jSONObject2.put("vod_year", jSONObject.optString("year", ""));
/* 261 */                       jSONObject2.put("vod_area", jSONObject.optString("country", ""));
/* 262 */                       jSONObject2.put("vod_content", jSONObject.optString("intor", ""));
/* 263 */                       jSONObject2.put("vod_play_from", sb.toString());
/* 264 */                       jSONObject2.put("vod_play_url", sb2.toString());
/* 265 */                       JSONObject jSONObject3 = new JSONObject();
/* 266 */                       jSONObject3.put("list", new JSONArray().put(jSONObject2));
/* 267 */                       return jSONObject3.toString();
                            } catch (Throwable unused2) {
                            }
                        }
/* 204 */               return "{\"list\":[]}";
                    } catch (Throwable th) {
                        SpiderDebug.log("AppTVZZANG detailContent: " + String.valueOf(th));
/* 204 */               return "{\"list\":[]}";
                    }
                }

/* 276 */       public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    String strTrim;
                    if (str2 == null) {
/* 277 */               strTrim = "";
                    } else {
                        try {
                            strTrim = str2.trim();
                        } catch (Throwable th) {
                            SpiderDebug.log("AppTVZZANG playerContent: " + String.valueOf(th));
/* 290 */                   return "{\"parse\":1,\"url\":\"\",\"header\":\"\"}";
                        }
                    }
/* 278 */           if (!strTrim.startsWith("http")) {
                        return "{\"parse\":1,\"url\":\"\"}";
                    }
/* 279 */           JSONObject jSONObject = new JSONObject();
/* 280 */           jSONObject.put("User-Agent", UA);
/* 281 */           jSONObject.put("Referer", u(REF));
/* 282 */           JSONObject jSONObject2 = new JSONObject();
/* 283 */           jSONObject2.put("parse", 0);
/* 284 */           jSONObject2.put("url", strTrim);
/* 285 */           jSONObject2.put("header", jSONObject);
/* 277 */           jSONObject2.put("playUrl", "");
/* 287 */           return jSONObject2.toString();
                }

/* 297 */       public String searchContent(String str, boolean z) {
/* 298 */           return searchContent(str, z, "1");
                }

/* 303 */       public String searchContent(String str, boolean z, String str2) {
                    String strTrim;
                    int i;
                    if (!z && str != null) {
                        try {
                            if (str.trim().length() != 0) {
                                if (str2 == null) {
/* 307 */                           strTrim = "1";
                                } else {
                                    try {
                                        strTrim = str2.trim();
                                    } catch (Throwable unused) {
                                        i = 1;
                                    }
                                }
                                i = Integer.parseInt(strTrim);
                                int i2 = i >= 1 ? i : 1;
/* 313 */                       JSONArray jSONArrayDataList = dataList(fetchJson("https://api.komovie.xyz/user_api2/disp?type=search&mark=tvzzang&keys=" + enc(str.trim()) + "&type0=0&type1=0&type2=0&type3=0&type4=0&limit=30&page=" + i2));
/* 314 */                       JSONObject jSONObject = new JSONObject();
/* 315 */                       jSONObject.put("list", itemsOf(jSONArrayDataList, "id"));
/* 316 */                       jSONObject.put("page", i2);
/* 317 */                       return jSONObject.toString();
                            }
                        } catch (Throwable th) {
                            SpiderDebug.log("AppTVZZANG searchContent: " + String.valueOf(th));
                        }
                    }
/* 304 */           return "{\"list\":[]}";
                }
            }
