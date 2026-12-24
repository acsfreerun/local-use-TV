            package com.github.catvod.spider;

            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.h;
            import com.github.catvod.spider.merge.p027b.u;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Locale;
            import java.util.Map;
            import java.util.regex.Pattern;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Kuwo extends Spider {
                private static final Pattern a = Pattern.compile("<[^>]+>");
                private static final Pattern b = Pattern.compile("[$#]");

                private String a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("vod_id", str);
                        jSONObject.put("vod_name", str2);
                        if (!TextUtils.isEmpty(str3)) {
                            jSONObject.put("vod_pic", str3);
                        }
                        if (!TextUtils.isEmpty(str4)) {
                            jSONObject.put("vod_remarks", str4);
                        }
                        if (!TextUtils.isEmpty(str5)) {
                            jSONObject.put("vod_actor", str5);
                        }
                        if (!TextUtils.isEmpty(str6)) {
                            jSONObject.put("vod_content", str6);
                        }
                        jSONObject.put("vod_play_from", "酷我音乐");
                        jSONObject.put("vod_play_url", str7);
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(jSONObject);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("list", jSONArray);
                        return jSONObject2.toString();
                    } catch (JSONException unused) {
                        return "{}";
                    }
                }

                private JSONArray c(String str) {
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 1; i <= 10; i++) {
                        try {
                            JSONObject jSONObjectI = i("http://wapi.kuwo.cn/api/www/artist/artistMusic?artistid=" + str + "&pn=" + i + "&rn=30");
                            JSONArray jSONArrayOptJSONArray = jSONObjectI != null ? jSONObjectI.optJSONArray("list") : null;
                            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                                break;
                                break;
                            }
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i2);
                                if (!TextUtils.isEmpty(jSONObject.optString("name", "").trim())) {
                                    jSONArray.put(jSONObject);
                                    if (jSONArray.length() >= 300) {
                                        return jSONArray;
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                    return jSONArray;
                }

                private String d(JSONArray jSONArray) {
                    ArrayList arrayList = new ArrayList();
                    int iMin = Math.min(jSONArray.length(), 300);
                    for (int i = 0; i < iMin; i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString("name");
                            String strTrim = TextUtils.isEmpty(strOptString) ? "" : b.matcher(strOptString).replaceAll("").trim();
                            String strOptString2 = jSONObjectOptJSONObject.optString("rid");
                            if (!TextUtils.isEmpty(strTrim) && !TextUtils.isEmpty(strOptString2)) {
                                String strOptString3 = jSONObjectOptJSONObject.optString("album");
                                arrayList.add(TextUtils.isEmpty(strOptString3) ? u.a(strTrim, "$", strOptString2) : strTrim + " - " + strOptString3 + "$" + strOptString2);
                            }
                        }
                    }
                    return TextUtils.join("#", arrayList);
                }

                private Map<String, String> f() {
                    return h.c("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36", "Referer", "http://www.kuwo.cn/");
                }

                private JSONObject i(String str) {
                    return new JSONObject(com.github.catvod.spider.merge.p036k.b.l(str, f())).optJSONObject("data");
                }

                private String j(String str) {
                    StringBuilder sbA;
                    if (TextUtils.isEmpty(str)) {
                        return "";
                    }
                    if (str.startsWith("//")) {
                        sbA = com.github.catvod.spider.merge.p026a.a.a("https:");
                    } else {
                        if (!str.startsWith("http://")) {
                            return str;
                        }
                        sbA = com.github.catvod.spider.merge.p026a.a.a("https://");
                        str = str.substring(7);
                    }
                    sbA.append(str);
                    return sbA.toString();
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    int iMax = 1;
                    try {
                        iMax = Math.max(1, Integer.parseInt(str2));
                    } catch (Exception unused) {
                    }
                    try {
                        JSONObject jSONObjectI = i("http://wapi.kuwo.cn/api/www/artist/artistInfo?category=" + str + "&prefix=&pn=" + iMax + "&rn=30");
                        JSONArray jSONArrayOptJSONArray = jSONObjectI != null ? jSONObjectI.optJSONArray("artistList") : null;
                        ArrayList arrayList = new ArrayList();
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i);
                                String strOptString = jSONObject.optString("id");
                                String strOptString2 = jSONObject.optString("name");
                                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                                    String strOptString3 = jSONObject.optString("pic300");
                                    if (TextUtils.isEmpty(strOptString3)) {
                                        strOptString3 = jSONObject.optString("pic");
                                    }
                                    if (TextUtils.isEmpty(strOptString3)) {
                                        strOptString3 = jSONObject.optString("pic120");
                                    }
                                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e(strOptString, strOptString2, j(strOptString3), "");
                                    eVar.d(com.github.catvod.spider.merge.c.e.a.a());
                                    arrayList.add(eVar);
                                }
                            }
                        }
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.w(arrayList);
                        cVar.i(iMax, 9999, 30, 999999);
                        return cVar.toString();
                    } catch (Exception unused2) {
                        com.github.catvod.spider.merge.p028c.c cVar2 = new com.github.catvod.spider.merge.p028c.c();
                        cVar2.w(new ArrayList());
                        return cVar2.toString();
                    }
                }

                /* JADX WARN: Code duplicated, block: B:17:0x008d  */
                public String detailContent(List<String> list) {
                    String str;
                    if (list == null || list.isEmpty()) {
                        return "{}";
                    }
                    String str2 = list.get(0);
                    try {
                        JSONObject jSONObjectI = i("http://wapi.kuwo.cn/api/www/artist/artist?artistid=" + str2);
                        if (jSONObjectI == null) {
                            return a(str2, "加载失败", "", "加载失败", "未知", "加载歌手信息失败", "");
                        }
                        String strOptString = jSONObjectI.optString("name");
                        String strJ = j(jSONObjectI.optString("pic300", jSONObjectI.optString("pic")));
                        String strOptString2 = jSONObjectI.optString("info");
                        if (TextUtils.isEmpty(strOptString2)) {
                            str = "暂无歌手简介";
                        } else {
                            String strTrim = a.matcher(strOptString2).replaceAll("").replace("&nbsp;", " ").replace("\r\n", "\n").replace("\r", "\n").trim();
                            if (TextUtils.isEmpty(strTrim)) {
                                str = "暂无歌手简介";
                            } else {
                                str = strTrim;
                            }
                        }
                        JSONArray jSONArrayC = c(str2);
                        return a(str2, strOptString, strJ, "歌曲 :   " + Math.min(jSONArrayC.length(), 300) + "首", strOptString, str, d(jSONArrayC));
                    } catch (Exception e) {
                        StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("错误: ");
                        sbA.append(e.getMessage());
                        return a(str2, "加载失败", "", "加载失败", "未知", sbA.toString(), "");
                    }
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new com.github.catvod.spider.merge.p028c.a("1", "华语男"));
                    arrayList.add(new com.github.catvod.spider.merge.p028c.a("2", "华语女"));
                    arrayList.add(new com.github.catvod.spider.merge.p028c.a("3", "华语组合"));
                    arrayList.add(new com.github.catvod.spider.merge.p028c.a("4", "日韩男"));
                    arrayList.add(new com.github.catvod.spider.merge.p028c.a("5", "日韩女"));
                    arrayList.add(new com.github.catvod.spider.merge.p028c.a("6", "日韩组合"));
                    arrayList.add(new com.github.catvod.spider.merge.p028c.a("7", "欧美男"));
                    arrayList.add(new com.github.catvod.spider.merge.p028c.a("8", "欧美女"));
                    arrayList.add(new com.github.catvod.spider.merge.p028c.a("9", "欧美组合"));
                    arrayList.add(new com.github.catvod.spider.merge.p028c.a("0", "其他"));
                    return com.github.catvod.spider.merge.p028c.c.p(arrayList, new ArrayList());
                }

                public String homeVideoContent() {
                    return categoryContent("1", "1", false, new HashMap<>());
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    String strOptString;
                    JSONObject jSONObjectOptJSONObject;
                    String strSubstring = str2;
                    try {
                        if (strSubstring.contains("$")) {
                            strSubstring = strSubstring.substring(strSubstring.lastIndexOf(36) + 1);
                        }
                        if (strSubstring.startsWith("MUSIC_")) {
                            strSubstring = strSubstring.substring(6);
                        }
                        String strTrim = strSubstring.trim();
                        if (TextUtils.isEmpty(strTrim)) {
                            com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                            cVar.k(0);
                            cVar.u("");
                            return cVar.toString();
                        }
                        String str3 = "https://nmobi.kuwo.cn/mobi.s?f=web&user=0&source=kwplayer_ar_4.4.2.7_B_nuoweida_vh.apk&type=convert_url_with_sign&rid=" + strTrim + "&bitrate=128&format=mp3";
                        HashMap map = new HashMap();
                        map.put("User-Agent", "Mozilla/5.0 (Linux; Android 10)");
                        map.put("Referer", "https://www.kuwo.cn/");
                        try {
                            JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(str3, map));
                            strOptString = (jSONObject.optInt("code", 0) != 200 || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) ? "" : jSONObjectOptJSONObject.optString("url");
                        } catch (Exception unused) {
                        }
                        if (!TextUtils.isEmpty(strOptString) && strOptString.startsWith("http")) {
                            HashMap map2 = new HashMap();
                            map2.put("User-Agent", "Mozilla/5.0 (Linux; Android 10)");
                            map2.put("Accept", "*/*");
                            com.github.catvod.spider.merge.p028c.c cVar2 = new com.github.catvod.spider.merge.p028c.c();
                            cVar2.k(0);
                            cVar2.u(strOptString);
                            cVar2.h();
                            cVar2.e((Map<String, String>) map2);
                            try {
                                JSONObject jSONObjectOptJSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://kuwo.cn/openapi/v1/www/lyric/getlyric?musicId=" + strTrim, f())).optJSONObject("data");
                                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONArray("lrclist") : null;
                                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                                    StringBuilder sb = new StringBuilder();
                                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                                        if (jSONObjectOptJSONObject3 != null) {
                                            double dOptDouble = jSONObjectOptJSONObject3.optDouble("time", 0.0d);
                                            String strOptString2 = jSONObjectOptJSONObject3.optString("lineLyric", "");
                                            if (sb.length() > 0) {
                                                sb.append('\n');
                                            }
                                            sb.append(String.format(Locale.US, "[%02d:%05.2f]%s", Integer.valueOf((int) (dOptDouble / 60.0d)), Double.valueOf(dOptDouble % 60.0d), strOptString2));
                                        }
                                    }
                                    if (sb.length() > 0) {
                                        cVar2.n(sb.toString());
                                    }
                                }
                            } catch (Exception unused2) {
                            }
                            return cVar2.toString();
                        }
                        com.github.catvod.spider.merge.p028c.c cVar3 = new com.github.catvod.spider.merge.p028c.c();
                        cVar3.k(0);
                        cVar3.u("");
                        return cVar3.toString();
                    } catch (Exception unused3) {
                        com.github.catvod.spider.merge.p028c.c cVar4 = new com.github.catvod.spider.merge.p028c.c();
                        cVar4.k(0);
                        cVar4.u("");
                        return cVar4.toString();
                    }
                }

                public String searchContent(String str, boolean z) {
                    return searchContent(str, z, "1");
                }

                public String searchContent(String str, boolean z, String str2) {
                    if (TextUtils.isEmpty(str)) {
                        return "{}";
                    }
                    int iMax = 1;
                    try {
                        iMax = Math.max(1, Integer.parseInt(str2));
                    } catch (Exception unused) {
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://search.kuwo.cn/r.s?client=kt&pn=" + ((iMax - 1) * 30) + "&rn=30&all=" + URLEncoder.encode(str.trim(), "UTF-8") + "&vipver=1&ft=artist&encoding=utf8&rformat=json&mobi=1", f()));
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("abslist");
                        ArrayList arrayList = new ArrayList();
                        if (jSONArrayOptJSONArray != null) {
                            String strOptString = jSONObject.optString("BASEPICPATH", "http://img1.kuwo.cn/star/starheads/");
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                                String strOptString2 = jSONObject2.optString("ARTISTID", jSONObject2.optString("DC_TARGETID"));
                                if (!TextUtils.isEmpty(strOptString2)) {
                                    String strOptString3 = jSONObject2.optString("hts_PICPATH");
                                    if (TextUtils.isEmpty(strOptString3) && !TextUtils.isEmpty(jSONObject2.optString("PICPATH"))) {
                                        strOptString3 = strOptString + jSONObject2.optString("PICPATH");
                                    }
                                    String strOptString4 = jSONObject2.optString("ARTIST");
                                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e(strOptString2, strOptString4, j(strOptString3), "歌曲 :  " + jSONObject2.optString("SONGNUM", "0") + "首");
                                    eVar.d(com.github.catvod.spider.merge.c.e.a.a());
                                    arrayList.add(eVar);
                                }
                            }
                        }
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.w(arrayList);
                        cVar.i(iMax, 9999, 30, 999999);
                        return cVar.toString();
                    } catch (Exception unused2) {
                        return "{}";
                    }
                }
            }
