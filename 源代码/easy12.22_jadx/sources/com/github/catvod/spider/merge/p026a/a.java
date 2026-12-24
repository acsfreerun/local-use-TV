            package com.github.catvod.spider.merge.p026a;

            import android.text.TextUtils;
            import com.github.catvod.spider.Danmu;
            import com.github.catvod.spider.Proxy;
            import com.github.catvod.spider.merge.p038m.k;
            import com.github.catvod.spider.merge.p038m.l;
            import java.io.File;
            import java.util.HashMap;
            import java.util.regex.Pattern;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class a {
                private static HashMap<String, String> epMap;
                private static String vodIndex;
                private static String vodName;

                public static void V(String str) {
                    HashMap<String, String> map;
                    String str2 = null;
                    if (str != null && (map = epMap) != null) {
                        str2 = map.get(str);
                    }
                    vodIndex = str2;
                }

                public static StringBuilder a(String str) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    return sb;
                }

                public static String addDanmaku(String str) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        StringBuilder sb = new StringBuilder();
                        sb.append(Proxy.getUrl());
                        sb.append("?do=danmu");
                        String str2 = vodName;
                        if (str2 != null) {
                            sb.append("&vodName=");
                            sb.append(str2);
                        }
                        String str3 = vodIndex;
                        if (str3 != null) {
                            String strReplaceAll = str3.replaceAll("\\[[^\\[\\]]*\\]", "");
                            sb.append("&vodIndex=");
                            sb.append(strReplaceAll);
                        }
                        jSONObject.put("danmaku", sb.toString());
                        return jSONObject.toString();
                    } catch (Exception e) {
                        return str;
                    }
                }

                public static String filterCloudDiskLinks(String str) {
                    String strA;
                    String strA2;
                    String strA3;
                    String strA4;
                    String strA5;
                    String strA6;
                    String strA7;
                    String strA8;
                    if (str == null || str.trim().isEmpty()) {
                        return str;
                    }
                    if (Pattern.compile("pan\\.quark\\.cn").matcher(str).find()) {
                        File fileB = k.b("/quark_cookie.txt");
                        if (!fileB.exists() || (strA8 = k.a(fileB)) == null || strA8.trim().isEmpty()) {
                            return "quark";
                        }
                    }
                    if (Pattern.compile("drive\\.uc\\.cn").matcher(str).find()) {
                        File fileB2 = k.b("/uc_cookie.txt");
                        if (!fileB2.exists() || (strA7 = k.a(fileB2)) == null || strA7.trim().isEmpty()) {
                            return "uc";
                        }
                    }
                    if (Pattern.compile("pan\\.baidu\\.com").matcher(str).find()) {
                        File fileB3 = k.b("/baidu.txt");
                        if (!fileB3.exists() || (strA6 = k.a(fileB3)) == null || strA6.trim().isEmpty()) {
                            return "baidu";
                        }
                    }
                    if (Pattern.compile("123(?:pan)?[0-9]*\\.(?:com|cn)").matcher(str).find()) {
                        File fileB4 = k.b("/cloud123.txt");
                        if (!fileB4.exists() || (strA5 = k.a(fileB4)) == null || strA5.trim().isEmpty()) {
                            return "123";
                        }
                    }
                    if (Pattern.compile("cloud\\.189\\.cn").matcher(str).find()) {
                        File fileB5 = k.b("/cloud189.txt");
                        if (!fileB5.exists() || (strA4 = k.a(fileB5)) == null || strA4.trim().isEmpty()) {
                            return "189";
                        }
                    }
                    if (Pattern.compile("(www\\.aliyundrive\\.com|www\\.alipan\\.com)").matcher(str).find()) {
                        File fileB6 = k.b("/aliyun.txt");
                        if (!fileB6.exists() || (strA3 = k.a(fileB6)) == null || strA3.trim().isEmpty()) {
                            return "ali";
                        }
                    }
                    if (Pattern.compile("pan\\.xunlei\\.com").matcher(str).find()) {
                        File fileB7 = k.b("/xunlei.txt");
                        if (!fileB7.exists() || (strA2 = k.a(fileB7)) == null || strA2.trim().isEmpty()) {
                            return "xunlei";
                        }
                    }
                    if (Pattern.compile("www\\.guangyapan\\.com/").matcher(str).find()) {
                        File fileB8 = k.b("/guangya.txt");
                        if (!fileB8.exists() || (strA = k.a(fileB8)) == null || strA.trim().isEmpty()) {
                            return "guangya";
                        }
                    }
                    return str;
                }

                public static String filterSearchResult(String str) {
                    if (str == null) {
                        return str;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        JSONArray jSONArray = jSONObject.getJSONArray("list");
                        if (jSONArray == null) {
                            return str;
                        }
                        for (int length = jSONArray.length() - 1; length >= 0; length--) {
                            if (filterCloudDiskLinks(jSONArray.getJSONObject(length).getString("vod_id")).isEmpty()) {
                                jSONArray.remove(length);
                            }
                        }
                        return jSONObject.toString();
                    } catch (Exception unused) {
                        return str;
                    }
                }

                public static JSONObject g(String str) {
                    try {
                        return new JSONObject(str);
                    } catch (Throwable unused) {
                        return new JSONObject();
                    }
                }

                public static void parseJsonAndSave(String str) {
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONArray("list").getJSONObject(0);
                        if (jSONObject.has("vod_name")) {
                            String strOptString = jSONObject.optString("vod_name");
                            if (!TextUtils.isEmpty(strOptString)) {
                                saveName(strOptString);
                                vodName = strOptString;
                            }
                        }
                        if (jSONObject.has("vod_play_url")) {
                            String strOptString2 = jSONObject.optString("vod_play_url");
                            if (TextUtils.isEmpty(strOptString2)) {
                                return;
                            }
                            saveEpMap(strOptString2);
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }

                public static String processVodData(String str) throws JSONException {
                    JSONObject jSONObject = new JSONObject(str);
                    JSONArray jSONArray = jSONObject.getJSONArray("list");
                    JSONObject jSONObject2 = jSONArray.getJSONObject(0);
                    if (jSONObject2.has("vod_name")) {
                        String string = jSONObject2.getString("vod_name");
                        saveName(string);
                        vodName = string;
                        l.a("danmuvodname", string);
                    }
                    if (jSONObject2.has("vod_content")) {
                        jSONObject2.put("vod_content", jSONObject2.getString("vod_content").replaceAll("\\[.*?\\]", "").replace(" ", ""));
                    }
                    if (jSONObject2.has("vod_play_url")) {
                        String strReplaceAll = jSONObject2.getString("vod_play_url").replaceAll("\\[\\d{4,8}\\]", "");
                        saveEpMap(strReplaceAll);
                        jSONObject2.put("vod_play_url", strReplaceAll);
                    }
                    jSONArray.put(0, jSONObject2);
                    jSONObject.put("list", jSONArray);
                    return jSONObject.toString();
                }

                public static void saveEpMap(String str) {
                    if (str == null || str.length() == 0) {
                        return;
                    }
                    HashMap<String, String> map = epMap;
                    if (map == null) {
                        epMap = new HashMap<>();
                    } else {
                        map.clear();
                    }
                    for (String str2 : str.split("\\$\\$\\$")) {
                        for (String str3 : str2.split("#")) {
                            String[] strArrSplit = str3.split("\\$");
                            if (strArrSplit.length >= 2) {
                                epMap.put(strArrSplit[1], strArrSplit[0]);
                            }
                        }
                    }
                }

                public static void saveName(String str) {
                    String string;
                    boolean z;
                    boolean z2;
                    try {
                        String strB = l.b("historyvodname");
                        JSONArray jSONArray = new JSONArray();
                        if (str != null && !str.isEmpty()) {
                            String realName = Danmu.getRealName(str);
                            int i = 0;
                            while (true) {
                                if (i >= jSONArray.length()) {
                                    z2 = false;
                                    break;
                                } else {
                                    if (realName.equals(jSONArray.get(i))) {
                                        z2 = true;
                                        break;
                                    }
                                    i++;
                                }
                            }
                            if (!z2) {
                                jSONArray.put(realName);
                            }
                        }
                        if (strB != null && !strB.isEmpty() && !strB.equals("[]")) {
                            JSONArray jSONArray2 = new JSONArray(strB);
                            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                                Object obj = jSONArray2.get(i2);
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= jSONArray.length()) {
                                        z = false;
                                        break;
                                    } else {
                                        if (obj.equals(jSONArray.get(i3))) {
                                            z = true;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                if (!z) {
                                    jSONArray.put(obj);
                                }
                            }
                        }
                        while (jSONArray.length() > 10) {
                            jSONArray.remove(jSONArray.length() - 1);
                        }
                        string = jSONArray.toString();
                    } catch (JSONException e) {
                        e.printStackTrace();
                        string = "[]";
                    }
                    l.a("historyvodname", string);
                }

                public static void setVodName(String str) {
                    vodName = str;
                }
            }
