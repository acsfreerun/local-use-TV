            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.merge.J.l;
            import com.github.catvod.spider.merge.J.m;
            import com.github.catvod.spider.merge.p027b.h;
            import java.net.URLEncoder;
            import java.security.SecureRandom;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.List;
            import java.util.Map;
            import javax.crypto.Mac;
            import javax.crypto.spec.SecretKeySpec;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class DongPian extends Spider {
                private static final SecureRandom f = new SecureRandom();
                public static final /* synthetic */ int g = 0;
                private String a = "https://dongpian18.com";
                private String b = "懂片帝";
                private final ArrayList c = new ArrayList();
                private volatile String d = "";
                private final ArrayList e = new ArrayList();

                private void a(String str) {
                    if (str == null) {
                        return;
                    }
                    String strReplaceAll = str.trim().replaceAll("/+$", "");
                    if (strReplaceAll.isEmpty() || !strReplaceAll.startsWith("http")) {
                        return;
                    }
                    ArrayList arrayList = this.c;
                    if (arrayList.contains(strReplaceAll)) {
                        return;
                    }
                    arrayList.add(strReplaceAll);
                }

                private JSONObject b(String str, String str2, String str3, String str4) {
                    String strL;
                    try {
                        HashMap mapG = g(str2, str3);
                        if (!this.d.isEmpty()) {
                            mapG.put("Cookie", this.d);
                        }
                        if ("POST".equals(str2)) {
                            strL = com.github.catvod.spider.merge.p036k.b.f(str + str3, str4, mapG).a();
                        } else {
                            strL = com.github.catvod.spider.merge.p036k.b.l(str + str3, mapG);
                        }
                        if (!TextUtils.isEmpty(strL) && strL.startsWith("{")) {
                            JSONObject jSONObject = new JSONObject(strL);
                            if (jSONObject.has("error") || jSONObject.has("errorCode")) {
                                return null;
                            }
                            return jSONObject;
                        }
                        return null;
                    } catch (Exception unused) {
                        return null;
                    }
                }

                private JSONObject c(String str) {
                    JSONObject jSONObjectB;
                    JSONObject jSONObjectB2 = b(this.a, "GET", str, null);
                    if (jSONObjectB2 != null) {
                        return jSONObjectB2;
                    }
                    for (String str2 : this.c) {
                        if (!str2.equals(this.a) && (jSONObjectB = b(str2, "GET", str, null)) != null) {
                            SpiderDebug.log("[DongPian] 站点失效，已切换到 ".concat(str2));
                            this.a = str2;
                            return jSONObjectB;
                        }
                    }
                    return null;
                }

                private boolean d(String str) {
                    ArrayList<String> arrayList = this.e;
                    if (arrayList.isEmpty() || TextUtils.isEmpty(str)) {
                        return false;
                    }
                    String lowerCase = str.toLowerCase();
                    for (String str2 : arrayList) {
                        if (!TextUtils.isEmpty(str2) && lowerCase.contains(str2.toLowerCase())) {
                            return true;
                        }
                    }
                    return false;
                }

                private void e(Object obj) {
                    ArrayList arrayList = this.e;
                    arrayList.clear();
                    int i = 0;
                    if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        while (i < jSONArray.length()) {
                            String strTrim = jSONArray.optString(i).trim();
                            if (!strTrim.isEmpty()) {
                                arrayList.add(strTrim);
                            }
                            i++;
                        }
                        return;
                    }
                    if (obj instanceof String) {
                        String str = (String) obj;
                        if (TextUtils.isEmpty(str)) {
                            return;
                        }
                        String[] strArrSplit = str.split("[,，]");
                        int length = strArrSplit.length;
                        while (i < length) {
                            String strTrim2 = strArrSplit[i].trim();
                            if (!strTrim2.isEmpty()) {
                                arrayList.add(strTrim2);
                            }
                            i++;
                        }
                    }
                }

                private static com.github.catvod.spider.merge.p028c.e f(JSONObject jSONObject) {
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    eVar.j(jSONObject.optString("id"));
                    eVar.k(jSONObject.optString("title"));
                    eVar.l(jSONObject.optString("poster_url"));
                    eVar.o(jSONObject.optString("remarks"));
                    return eVar;
                }

                private static HashMap g(String str, String str2) {
                    String strH;
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    byte[] bArr = new byte[16];
                    f.nextBytes(bArr);
                    String strH2 = h(bArr);
                    String str3 = str.toUpperCase() + "\n" + str2 + "\n" + strValueOf + "\n" + strH2;
                    HashMap mapC = h.c("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36", "x-ai-movie-timestamp", strValueOf);
                    mapC.put("x-ai-movie-nonce", strH2);
                    try {
                        Mac mac = Mac.getInstance("HmacSHA256");
                        mac.init(new SecretKeySpec("8b9a908a05eac640e1ee06f52acaa741bfe4ba9e004eeffdbeb635e532e06666".getBytes("UTF-8"), "HmacSHA256"));
                        strH = h(mac.doFinal(str3.getBytes("UTF-8")));
                    } catch (Exception unused) {
                        strH = "";
                    }
                    mapC.put("x-ai-movie-signature", strH);
                    mapC.put("x-ai-movie-client-name", "movie-search-frontend");
                    mapC.put("x-ai-movie-client-version", "1.0.0");
                    mapC.put("x-ai-movie-protocol-version", "2026-07-05.library-v2.playback-v1");
                    return mapC;
                }

                private static String h(byte[] bArr) {
                    StringBuilder sb = new StringBuilder(bArr.length * 2);
                    for (byte b : bArr) {
                        sb.append(Character.forDigit((b >> 4) & 15, 16));
                        sb.append(Character.forDigit(b & 15, 16));
                    }
                    return sb.toString();
                }

                private static ArrayList i(JSONArray jSONArray) {
                    ArrayList arrayList = new ArrayList();
                    if (jSONArray == null) {
                        return arrayList;
                    }
                    for (int i = 0; i < jSONArray.length() && i < 6; i++) {
                        String strOptString = jSONArray.optString(i);
                        if (!strOptString.isEmpty()) {
                            arrayList.add(strOptString);
                        }
                    }
                    return arrayList;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    int i;
                    int iCeil;
                    ArrayList arrayList = new ArrayList();
                    try {
                        i = Integer.parseInt(str2.trim());
                    } catch (Exception unused) {
                        i = 1;
                    }
                    try {
                        JSONObject jSONObjectC = c("/v1/browse/catalog?sort=trending&window=week&kind=" + URLEncoder.encode(str, "UTF-8") + "&page=" + i + "&limit=24");
                        JSONObject jSONObjectOptJSONObject = null;
                        JSONArray jSONArrayOptJSONArray = jSONObjectC == null ? null : jSONObjectC.optJSONArray("cards");
                        if (jSONArrayOptJSONArray != null) {
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                arrayList.add(f(jSONArrayOptJSONArray.optJSONObject(i2)));
                            }
                        }
                        if (jSONObjectC != null) {
                            jSONObjectOptJSONObject = jSONObjectC.optJSONObject("pagination");
                        }
                        if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.optInt("total", 0) <= 0) {
                            iCeil = 1;
                        } else {
                            double dOptInt = jSONObjectOptJSONObject.optInt("total");
                            Double.isNaN(dOptInt);
                            Double.isNaN(dOptInt);
                            Double.isNaN(dOptInt);
                            iCeil = (int) Math.ceil(dOptInt / 24.0d);
                        }
                    } catch (Exception e) {
                        com.github.catvod.spider.merge.A.a.r(e, new StringBuilder("[DongPian] categoryContent error: "));
                    }
                    return com.github.catvod.spider.merge.p028c.c.b(Integer.valueOf(i), Integer.valueOf(i + 1), 24, Integer.valueOf(iCeil), arrayList);
                }

                public String detailContent(List<String> list) {
                    String strJoin;
                    String str;
                    String str2 = list.get(0);
                    JSONObject jSONObjectC = c(com.github.catvod.spider.merge.A.a.j("/v1/catalog/", str2, "/detail"));
                    if (jSONObjectC == null) {
                        str = "详情获取失败";
                    } else {
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.j(str2);
                        eVar.k(jSONObjectC.optString("title"));
                        eVar.l(jSONObjectC.optString("poster_url"));
                        eVar.o(jSONObjectC.optString("remarks"));
                        eVar.h(jSONObjectC.optString("description"));
                        eVar.q(String.valueOf(jSONObjectC.optInt("year")));
                        eVar.g(jSONObjectC.optString("area"));
                        eVar.f(TextUtils.join("/", i(jSONObjectC.optJSONArray("actors"))));
                        eVar.i(TextUtils.join("/", i(jSONObjectC.optJSONArray("directors"))));
                        ArrayList arrayList = new ArrayList();
                        JSONArray jSONArrayOptJSONArray = jSONObjectC.optJSONArray("episodes");
                        JSONArray jSONArrayOptJSONArray2 = null;
                        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                            JSONObject jSONObjectC2 = c(com.github.catvod.spider.merge.A.a.j("/v1/catalog/", str2, "/episodes?limit=500&offset=0"));
                            jSONArrayOptJSONArray = jSONObjectC2 == null ? null : jSONObjectC2.optJSONArray("episodes");
                        }
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null) {
                                    String strOptString = jSONObjectOptJSONObject.optString("token");
                                    if (!strOptString.isEmpty()) {
                                        String strOptString2 = jSONObjectOptJSONObject.optString("title");
                                        if (strOptString2.isEmpty()) {
                                            strOptString2 = "第" + jSONObjectOptJSONObject.optInt("number", i + 1) + "集";
                                        }
                                        arrayList.add(strOptString2 + "$" + strOptString);
                                    }
                                }
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            String str3 = (String) arrayList.get(0);
                            String strSubstring = str3.substring(str3.lastIndexOf(36) + 1);
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                JSONObject jSONObjectC3 = c("/v1/playback/resolve/" + strSubstring + "?view=compact");
                                if (jSONObjectC3 != null) {
                                    jSONArrayOptJSONArray2 = jSONObjectC3.optJSONArray("line_options");
                                }
                                if (jSONArrayOptJSONArray2 != null) {
                                    ArrayList<JSONObject> arrayList3 = new ArrayList();
                                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                                        if (jSONObjectOptJSONObject2 != null) {
                                            arrayList3.add(jSONObjectOptJSONObject2);
                                        }
                                    }
                                    arrayList3.sort(new m(0));
                                    for (JSONObject jSONObject : arrayList3) {
                                        String strOptString3 = jSONObject.optString("label");
                                        if (strOptString3.isEmpty()) {
                                            strOptString3 = jSONObject.optString("id");
                                        }
                                        if (!strOptString3.isEmpty() && !arrayList2.contains(strOptString3) && !d(strOptString3)) {
                                            arrayList2.add(strOptString3);
                                        }
                                    }
                                    if (arrayList2.isEmpty() && !this.e.isEmpty()) {
                                        for (JSONObject jSONObject2 : arrayList3) {
                                            String strOptString4 = jSONObject2.optString("label");
                                            if (strOptString4.isEmpty()) {
                                                strOptString4 = jSONObject2.optString("id");
                                            }
                                            if (!strOptString4.isEmpty()) {
                                                arrayList2.add(strOptString4);
                                                break;
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                com.github.catvod.spider.merge.A.a.r(e, new StringBuilder("[DongPian] fetchLineNames error: "));
                            }
                            if (arrayList2.size() > 1) {
                                eVar.m(TextUtils.join("$$$", arrayList2));
                                ArrayList arrayList4 = new ArrayList();
                                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                    arrayList4.add(TextUtils.join("#", arrayList));
                                }
                                strJoin = TextUtils.join("$$$", arrayList4);
                            } else {
                                eVar.m(arrayList2.isEmpty() ? this.b : (String) arrayList2.get(0));
                                strJoin = TextUtils.join("#", arrayList);
                            }
                            eVar.n(strJoin);
                            String strM = com.github.catvod.spider.merge.p028c.c.m(eVar);
                            com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(strM);
                            return strM;
                        }
                        str = "该影片暂无可播放集数";
                    }
                    return com.github.catvod.spider.merge.p028c.c.c(str);
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    List listAsList = Arrays.asList("series", "movie", "short_drama", "anime", "variety", "documentary", "sports");
                    List listAsList2 = Arrays.asList("剧集", "电影", "短剧", "动漫", "综艺", "纪录片", "体育");
                    for (int i = 0; i < listAsList.size(); i++) {
                        arrayList.add(new com.github.catvod.spider.merge.p028c.a((String) listAsList.get(i), (String) listAsList2.get(i), null));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    HashMap map = new HashMap();
                    try {
                        JSONObject jSONObjectC = c("/v1/feed/home?scope=public&mode=preview&sections=8&cards=12");
                        JSONArray jSONArrayOptJSONArray = jSONObjectC == null ? null : jSONObjectC.optJSONArray("sections");
                        if (jSONArrayOptJSONArray != null) {
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.optJSONObject(i2) == null ? null : jSONArrayOptJSONArray.optJSONObject(i2).optJSONArray("cards");
                                if (jSONArrayOptJSONArray2 != null) {
                                    for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i3);
                                        if (jSONObjectOptJSONObject != null) {
                                            String strOptString = jSONObjectOptJSONObject.optString("id");
                                            if (!strOptString.isEmpty() && !map.containsKey(strOptString)) {
                                                map.put(strOptString, Boolean.TRUE);
                                                arrayList2.add(f(jSONObjectOptJSONObject));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Exception e) {
                        com.github.catvod.spider.merge.A.a.r(e, new StringBuilder("[DongPian] homeContent error: "));
                    }
                    return com.github.catvod.spider.merge.p028c.c.p(arrayList, arrayList2);
                }

                public void init(Context context, String str) {
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            String strTrim = str.trim();
                            if (strTrim.startsWith("{")) {
                                JSONObject jSONObject = new JSONObject(strTrim);
                                Object objOpt = jSONObject.opt("site");
                                if (objOpt instanceof JSONArray) {
                                    JSONArray jSONArray = (JSONArray) objOpt;
                                    for (int i = 0; i < jSONArray.length(); i++) {
                                        a(jSONArray.optString(i));
                                    }
                                } else {
                                    String strOptString = jSONObject.optString("site");
                                    if (strOptString != null) {
                                        for (String str2 : strOptString.split("[,;]")) {
                                            a(str2);
                                        }
                                    }
                                }
                                if (!jSONObject.optString("name").isEmpty()) {
                                    this.b = jSONObject.optString("name");
                                }
                                e(jSONObject.opt("blockedFroms"));
                            } else {
                                for (String str3 : strTrim.split("[,;]")) {
                                    a(str3);
                                }
                            }
                        } catch (Exception e) {
                            SpiderDebug.log(e);
                        }
                    }
                    ArrayList arrayList = this.c;
                    if (!arrayList.contains(this.a)) {
                        arrayList.add(this.a);
                    }
                    this.a = (String) arrayList.get(0);
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    String str3;
                    JSONObject jSONObjectB;
                    com.github.catvod.spider.merge.p026a.a.V(str2);
                    int i = 0;
                    if (this.d.isEmpty()) {
                        synchronized (this) {
                            if (this.d.isEmpty()) {
                                try {
                                    for (Map.Entry<String, List<String>> entry : com.github.catvod.spider.merge.p036k.b.f(this.a + "/v1/users/anonymous", "{}", g("POST", "/v1/users/anonymous")).c().entrySet()) {
                                        if ("set-cookie".equalsIgnoreCase(entry.getKey())) {
                                            for (String str4 : entry.getValue()) {
                                                if (str4.startsWith("ai_movie_session=") && !str4.startsWith("ai_movie_session=;")) {
                                                    this.d = str4.substring(0, str4.indexOf(59));
                                                }
                                            }
                                        }
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("[DongPian] 匿名会话: ");
                                    sb.append(this.d.isEmpty() ? "获取失败" : "OK");
                                    SpiderDebug.log(sb.toString());
                                } catch (Exception e) {
                                    SpiderDebug.log("[DongPian] 匿名会话异常: " + e.getMessage());
                                }
                            }
                        }
                    }
                    JSONObject jSONObjectC = c(com.github.catvod.spider.merge.A.a.j("/v1/playback/resolve/", str2, "?view=compact"));
                    JSONArray jSONArrayOptJSONArray = jSONObjectC == null ? null : jSONObjectC.optJSONArray("line_options");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                        str3 = "播放解析失败：无可用线路";
                    } else {
                        ArrayList<JSONObject> arrayList = new ArrayList();
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                            if (jSONObjectOptJSONObject != null) {
                                arrayList.add(jSONObjectOptJSONObject);
                            }
                        }
                        arrayList.sort(new l());
                        if (!TextUtils.isEmpty(str)) {
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                if (str.equals(((JSONObject) arrayList.get(i3)).optString("label"))) {
                                    arrayList.add(0, (JSONObject) arrayList.remove(i3));
                                    break;
                                }
                            }
                        }
                        for (JSONObject jSONObject : arrayList) {
                            if (!d(jSONObject.optString("label"))) {
                                i++;
                                if (i > 6) {
                                    break;
                                }
                                String strOptString = jSONObject.optString("url");
                                String strOptString2 = jSONObject.optString("url_kind");
                                if (strOptString.startsWith("resolve://")) {
                                    String strJ = com.github.catvod.spider.merge.A.a.j("{\"ticket\":\"", strOptString.substring(10), "\"}");
                                    JSONObject jSONObjectB2 = b(this.a, "POST", "/v1/playback/resolve-line?view=compact", strJ);
                                    if (jSONObjectB2 == null) {
                                        Iterator it = this.c.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                jSONObjectB2 = null;
                                                break;
                                            }
                                            String str5 = (String) it.next();
                                            if (!str5.equals(this.a) && (jSONObjectB = b(str5, "POST", "/v1/playback/resolve-line?view=compact", strJ)) != null) {
                                                SpiderDebug.log("[DongPian] 站点失效，已切换到 ".concat(str5));
                                                this.a = str5;
                                                jSONObjectB2 = jSONObjectB;
                                                break;
                                            }
                                        }
                                    }
                                    JSONObject jSONObjectOptJSONObject2 = jSONObjectB2 == null ? null : jSONObjectB2.optJSONObject("line");
                                    if (jSONObjectOptJSONObject2 == null) {
                                        continue;
                                    } else {
                                        strOptString = jSONObjectOptJSONObject2.optString("url");
                                        strOptString2 = jSONObjectOptJSONObject2.optString("url_kind");
                                    }
                                }
                                if (!strOptString.isEmpty() && strOptString.startsWith("http") && !strOptString.contains(".jpg") && !strOptString.contains(".png")) {
                                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                                    cVar.s(strOptString);
                                    if (strOptString.contains(".m3u8") || "m3u8".equals(strOptString2)) {
                                        cVar.m20g();
                                    }
                                    return com.github.catvod.spider.merge.p026a.a.addDanmaku(cVar.toString());
                                }
                            }
                        }
                        str3 = "播放地址获取失败";
                    }
                    return com.github.catvod.spider.merge.p028c.c.c(str3);
                }

                /* JADX WARN: Code duplicated, block: B:23:0x005e  */
                /* JADX WARN: Code duplicated, block: B:24:0x005f A[Catch: Exception -> 0x0088, TryCatch #0 {Exception -> 0x0088, blocks: (B:3:0x0007, B:9:0x002a, B:11:0x0030, B:25:0x0085, B:14:0x0037, B:16:0x0043, B:18:0x004b, B:20:0x0052, B:21:0x0058, B:24:0x005f, B:6:0x0021), top: B:30:0x0007 }] */
                public String searchContent(String str, boolean z) {
                    JSONObject jSONObjectOptJSONObject;
                    ArrayList arrayList = new ArrayList();
                    try {
                        JSONObject jSONObjectC = c("/v1/browse/catalog?page=1&limit=20&intent=catalog_search&search_fields=all&query_mode=fast_v3&q=" + URLEncoder.encode(str, "UTF-8"));
                        JSONArray jSONArrayOptJSONArray = jSONObjectC == null ? null : jSONObjectC.optJSONArray("cards");
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject2 != null) {
                                    String strOptString = jSONObjectOptJSONObject2.optString("selected_variant_id");
                                    if (strOptString.isEmpty()) {
                                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("seasons");
                                        if (jSONArrayOptJSONArray2 != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(0)) != null) {
                                            strOptString = jSONObjectOptJSONObject.optString("variant_id");
                                            if (strOptString.isEmpty()) {
                                                com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                                                eVar.j(strOptString);
                                                eVar.k(jSONObjectOptJSONObject2.optString("title"));
                                                eVar.l(jSONObjectOptJSONObject2.optString("poster_url"));
                                                eVar.o(jSONObjectOptJSONObject2.optString("year"));
                                                arrayList.add(eVar);
                                            }
                                        }
                                    } else if (strOptString.isEmpty()) {
                                        com.github.catvod.spider.merge.p028c.e eVar2 = new com.github.catvod.spider.merge.p028c.e();
                                        eVar2.j(strOptString);
                                        eVar2.k(jSONObjectOptJSONObject2.optString("title"));
                                        eVar2.l(jSONObjectOptJSONObject2.optString("poster_url"));
                                        eVar2.o(jSONObjectOptJSONObject2.optString("year"));
                                        arrayList.add(eVar2);
                                    }
                                }
                            }
                        }
                    } catch (Exception e) {
                        com.github.catvod.spider.merge.A.a.r(e, new StringBuilder("[DongPian] searchContent error: "));
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }
            }
