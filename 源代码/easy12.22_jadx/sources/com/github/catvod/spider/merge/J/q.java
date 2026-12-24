            package com.github.catvod.spider.merge.J;

            import android.net.Uri;
            import com.github.catvod.crawler.SpiderDebug;
            import java.util.ArrayList;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import okhttp3.Call;
            import okhttp3.OkHttpClient;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class q {
                public static final String[] a = {".m3u8", ".mp4", ".flv", ".avi", ".mkv", ".rm", ".wmv", ".mpg", "video/tos", ".mp3", ".m4a", "mime_type=video_mp4"};
                public static final String[] b = {"=http", ".html", "?http"};

                public static ArrayList a(String str, String str2, String str3) {
                    ArrayList arrayList = new ArrayList();
                    if (str2.isEmpty() && str3.isEmpty()) {
                        arrayList.add(str);
                        return arrayList;
                    }
                    try {
                        Matcher matcher = Pattern.compile(b(str2.replaceAll("＆＆", "&")) + "(.*?)" + b(str3.replaceAll("＆＆", "&"))).matcher(str);
                        while (matcher.find()) {
                            arrayList.add(matcher.group(1).trim());
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (arrayList.isEmpty()) {
                        arrayList.add("");
                    }
                    return arrayList;
                }

                public static String b(String str) {
                    if (str.isEmpty()) {
                        return str;
                    }
                    String[] strArr = {"/", "-", "$", "(", ")", "*", "+", ".", "[", "]", "?", "^", "{", "}", "|"};
                    String strReplace = str;
                    for (int i = 0; i < 15; i++) {
                        String str2 = strArr[i];
                        if (strReplace.contains(str2)) {
                            strReplace = strReplace.replace(str2, "\\" + str2);
                        }
                    }
                    return strReplace;
                }

                public static boolean c(String str) {
                    String lowerCase = str.toLowerCase();
                    if ((!lowerCase.contains("=http") && !lowerCase.contains(".html")) || (lowerCase.contains("m3u8.pw/Cache") && lowerCase.contains("from=https://banyung.pw"))) {
                        String[] strArr = a;
                        for (int i = 0; i < 12; i++) {
                            if (lowerCase.contains(strArr[i])) {
                                String[] strArr2 = b;
                                for (int i2 = 0; i2 < 3; i2++) {
                                    if (lowerCase.contains(strArr2[i2]) && (!lowerCase.contains("m3u8.pw/Cache") || !lowerCase.contains("from=https://banyung.pw") || !lowerCase.contains("getm3u8?url=http"))) {
                                        return false;
                                    }
                                }
                                return true;
                            }
                        }
                    }
                    return false;
                }

                public static boolean d(String str) {
                    try {
                        String host = Uri.parse(str).getHost();
                        String[] strArr = {"iqiyi.com", "v.qq.com", "youku.com", "le.com", "tudou.com", "mgtv.com", "sohu.com", "acfun.cn", "bilibili.com", "baofeng.com", "pptv.com", "www.miguvideo.com", "www.ixigua.com", "vip.1905.com", "www.fun.tv", "m.fun.tv"};
                        for (int i = 0; i < 16; i++) {
                            if (host.contains(strArr[i]) && (!"iqiyi.com".equals(strArr[i]) || str.contains("iqiyi.com/a_") || str.contains("iqiyi.com/w_") || str.contains("iqiyi.com/v_"))) {
                                return true;
                            }
                        }
                        return false;
                    } catch (Exception unused) {
                        return false;
                    }
                }

                public static JSONObject e(String str, String str2) throws JSONException {
                    JSONObject jSONObject = new JSONObject(str2);
                    String string = jSONObject.has("data") ? jSONObject.getJSONObject("data").getString("url") : jSONObject.getString("url");
                    if (string.startsWith("//")) {
                        string = "https:".concat(string);
                    }
                    if (!string.startsWith("http")) {
                        return null;
                    }
                    if ((string.equals(str) && (d(string) || !c(string))) || string.contains("973973.xyz") || string.contains(".fit:")) {
                        return null;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    String strOptString = jSONObject.optString("user-agent", "");
                    if (strOptString.trim().length() > 0) {
                        jSONObject2.put("User-Agent", " ".concat(strOptString));
                    }
                    String strOptString2 = jSONObject.optString("referer", "");
                    if (strOptString2.trim().length() > 0) {
                        jSONObject2.put("Referer", " ".concat(strOptString2));
                    }
                    if (str.contains("www.mgtv.com") || string.contains("titan.mgtv")) {
                        jSONObject2.put("Referer", " ");
                        jSONObject2.put("User-Agent", " Mozilla/5.0");
                    } else if (str.contains("bilibili")) {
                        jSONObject2.put("Referer", " https://www.bilibili.com/");
                        jSONObject2.put("User-Agent", " Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("header", jSONObject2);
                    jSONObject3.put("url", string);
                    return jSONObject3;
                }

                public static String f(String str, String str2) {
                    try {
                        if (str2.startsWith("//")) {
                            return Uri.parse(str).getScheme() + ":" + str2;
                        }
                        if (str2.startsWith("/") && str2.contains("=http")) {
                            Uri uri = Uri.parse(str);
                            return uri.getScheme() + "://" + uri.getHost() + str2;
                        }
                        if (str2.startsWith("mac://")) {
                            return str2.replace("mac://", Uri.parse(str).getScheme() + "://");
                        }
                        if (str2.contains("://")) {
                            return str2;
                        }
                        Uri uri2 = Uri.parse(str);
                        StringBuilder sb = new StringBuilder();
                        sb.append(uri2.getScheme());
                        sb.append("://");
                        sb.append(uri2.getHost());
                        sb.append(!str2.startsWith("/") ? "/".concat(str2) : str2);
                        return sb.toString();
                    } catch (Exception e) {
                        SpiderDebug.log(e);
                        return str2;
                    }
                }

                public static void g() {
                    OkHttpClient okHttpClientA = com.github.catvod.spider.merge.p036k.b.a();
                    if (okHttpClientA != null) {
                        for (Call call : okHttpClientA.dispatcher().queuedCalls()) {
                            if ("p_json_parse".equals(call.request().tag())) {
                                call.cancel();
                            }
                        }
                        for (Call call2 : okHttpClientA.dispatcher().runningCalls()) {
                            if ("p_json_parse".equals(call2.request().tag())) {
                                call2.cancel();
                            }
                        }
                    }
                }
            }
