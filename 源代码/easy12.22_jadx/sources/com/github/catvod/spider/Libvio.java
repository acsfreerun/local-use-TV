            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.spider.merge.G.f;
            import com.github.catvod.spider.merge.G.i;
            import com.github.catvod.spider.merge.H.g;
            import com.github.catvod.spider.merge.p027b.k;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.HashSet;
            import java.util.Iterator;
            import java.util.List;
            import java.util.Map;
            import java.util.concurrent.TimeUnit;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import okhttp3.Request;
            import okhttp3.Response;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Libvio extends Pan {
                private String a;
                private String b = "";

                private HashMap<String, String> buildHeaderWithCookie(List<String> list) {
                    String setCookie = parseSetCookie(list);
                    String str = this.b;
                    StringBuilder sb = new StringBuilder();
                    if (!TextUtils.isEmpty(str)) {
                        sb.append(str);
                    }
                    if (!TextUtils.isEmpty(setCookie)) {
                        if (sb.length() > 0) {
                            sb.append("; ");
                        }
                        sb.append(setCookie);
                    }
                    String string = sb.toString();
                    HashMap<String, String> mapD = d();
                    if (!TextUtils.isEmpty(string)) {
                        mapD.put("Cookie", string);
                    }
                    return mapD;
                }

                public static String checkSite(String str) throws JSONException {
                    String string = null;
                    if (str != null && !str.isEmpty()) {
                        JSONArray jSONArray = new JSONObject(str).getJSONArray("site");
                        int length = jSONArray.length();
                        if (length == 0) {
                            return null;
                        }
                        string = jSONArray.getString(0);
                        for (int i = 0; i < length; i++) {
                            String string2 = jSONArray.getString(i);
                            if (string2 != null) {
                                String strTrim = string2.trim();
                                if (strTrim.isEmpty()) {
                                    continue;
                                } else {
                                    try {
                                        Response responseExecute = com.github.catvod.spider.merge.p036k.b.a().newBuilder().connectTimeout(5L, TimeUnit.SECONDS).readTimeout(5L, TimeUnit.SECONDS).writeTimeout(3L, TimeUnit.SECONDS).build().newCall(new Request.Builder().url(strTrim).head().build()).execute();
                                        int iCode = responseExecute.code();
                                        if (iCode >= 200 && iCode < 500) {
                                            responseExecute.close();
                                            return strTrim;
                                        }
                                        responseExecute.close();
                                    } catch (Exception e) {
                                    }
                                }
                            }
                        }
                    }
                    if (string != null) {
                        return string;
                    }
                    return null;
                }

                private HashMap d() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Referer", this.a + "/");
                    map.put("Origin", this.a);
                    map.put("Accept-Language", "zh-CN,zh;q=0.9,en-US;q=0.8,en;q=0.7,zh-TW;q=0.6");
                    map.put("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/jxl,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7");
                    String str = this.b;
                    if (!str.isEmpty()) {
                        map.put("Cookie", str);
                    }
                    return map;
                }

                private String e(String str, String str2, String str3) {
                    for (int i = 0; i < 2097152; i++) {
                        String strSha256 = com.github.catvod.spider.merge.J.e.sha256(str2 + i);
                        if (!TextUtils.isEmpty(strSha256) && strSha256.startsWith(str3)) {
                            return String.valueOf(i);
                        }
                    }
                    return "";
                }

                private String f(String str) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("parse", 0);
                        jSONObject.put("playUrl", "");
                        jSONObject.put("url", str);
                        HashMap mapD = d();
                        JSONObject jSONObject2 = new JSONObject();
                        for (Map.Entry entry : mapD.entrySet()) {
                            jSONObject2.put((String) entry.getKey(), (String) entry.getValue());
                        }
                        jSONObject.put("header", jSONObject2);
                        return jSONObject.toString();
                    } catch (Exception e) {
                        return "";
                    }
                }

                private String parseSetCookie(List<String> list) {
                    StringBuilder sb = new StringBuilder();
                    if (list != null) {
                        Iterator<String> it = list.iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            int iIndexOf = next.indexOf(";");
                            if (iIndexOf > 0) {
                                next = next.substring(0, iIndexOf);
                            }
                            if (!TextUtils.isEmpty(next)) {
                                if (sb.length() > 0) {
                                    sb.append("; ");
                                }
                                sb.append(next);
                            }
                        }
                    }
                    return sb.toString();
                }

                public String categoryContent(String str, String str2, boolean z, HashMap map) {
                    String strL = com.github.catvod.spider.merge.p036k.b.l(this.a + "/type/" + str + "-" + str2 + ".html", d());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0("ul.stui-vodlist li")) {
                        String strA = iVar.n0("a.stui-vodlist__thumb").a("href");
                        if (!TextUtils.isEmpty(strA)) {
                            String strA2 = iVar.n0("a.stui-vodlist__thumb").a("title");
                            if (!TextUtils.isEmpty(strA2)) {
                                String strA3 = iVar.n0("a.stui-vodlist__thumb").a("data-original");
                                String strC = iVar.n0("span.pic-text").c();
                                if (TextUtils.isEmpty(strC)) {
                                    strC = "";
                                }
                                k.b(strA, strA2, strA3, strC, arrayList);
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                @Override // com.github.catvod.spider.Pan
                public String detailContent(List<String> list) {
                    String str = list.get(0);
                    if (TextUtils.isEmpty(str)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    String strL = com.github.catvod.spider.merge.p036k.b.l(this.a + str, d());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    com.github.catvod.spider.merge.p028c.e eVarS = com.github.catvod.spider.merge.p028c.e.s(str);
                    f fVarD = g.d(strL);
                    eVarS.k(fVarD.n0("h1.title").c().trim());
                    String strA = fVarD.n0("img#js-poster-img").a("data-original");
                    if (!TextUtils.isEmpty(strA)) {
                        eVarS.l(strA);
                    }
                    String strC = fVarD.n0("span.detail-content").c();
                    if (TextUtils.isEmpty(strC)) {
                        strC = fVarD.n0("span.detail-sketch").c();
                    }
                    if (!TextUtils.isEmpty(strC)) {
                        eVarS.h(strC);
                    }
                    for (i iVar : fVarD.n0("div.vod-spec-row")) {
                        String strTrim = iVar.n0("dt").c().trim();
                        String strTrim2 = iVar.n0("dd").c().trim();
                        if (strTrim.equals("导演")) {
                            eVarS.i(strTrim2);
                        } else if (strTrim.equals("主演")) {
                            eVarS.f(strTrim2);
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = new StringBuilder();
                    com.github.catvod.spider.merge.I.c cVarN0 = fVarD.n0("button.detail-source-tab");
                    com.github.catvod.spider.merge.I.c cVarN1 = fVarD.n0("div.detail-source-pane");
                    for (int i = 0; i < cVarN0.size(); i++) {
                        i iVar2 = cVarN0.get(i);
                        i iVar3 = cVarN1.get(i);
                        String strTrim3 = iVar2.t0().trim();
                        if (!TextUtils.isEmpty(strTrim3) && strTrim3.startsWith("BD")) {
                            StringBuilder sb3 = new StringBuilder();
                            for (i iVar4 : iVar3.n0("ul.stui-content__playlist li a")) {
                                String strD = iVar4.d("href");
                                if (!TextUtils.isEmpty(strD)) {
                                    String strTrim4 = iVar4.t0().trim();
                                    if (TextUtils.isEmpty(strTrim4)) {
                                        strTrim4 = "";
                                    }
                                    if (sb3.length() > 0) {
                                        sb3.append("#");
                                    }
                                    sb3.append(strTrim4);
                                    sb3.append("$");
                                    sb3.append(strD);
                                }
                            }
                            if (sb3.length() > 0) {
                                if (sb.length() > 0) {
                                    sb.append("$$$");
                                }
                                sb.append(strTrim3);
                                if (sb2.length() > 0) {
                                    sb2.append("$$$");
                                }
                                sb2.append(sb3.toString());
                            }
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator<i> it = fVarD.n0("#js-netdisk-card a.js-netdisk-link").iterator();
                    while (it.hasNext()) {
                        String strD2 = it.next().d("href");
                        if (!TextUtils.isEmpty(strD2)) {
                            arrayList.add(strD2);
                        }
                    }
                    String strDetailContentVodPlayUrl = "";
                    String strDetailContentVodPlayFrom = "";
                    if (!arrayList.isEmpty()) {
                        ArrayList arrayList2 = new ArrayList(new HashSet(arrayList));
                        PanOrder.sort(arrayList2);
                        strDetailContentVodPlayFrom = detailContentVodPlayFrom(arrayList2);
                        strDetailContentVodPlayUrl = detailContentVodPlayUrl(arrayList2);
                    }
                    if (!strDetailContentVodPlayFrom.isEmpty()) {
                        if (sb.length() > 0) {
                            sb.append("$$$");
                        }
                        sb.append(strDetailContentVodPlayFrom);
                        if (sb2.length() > 0) {
                            sb2.append("$$$");
                        }
                        sb2.append(strDetailContentVodPlayUrl);
                    }
                    if (sb.length() > 0) {
                        eVarS.m(sb.toString());
                    }
                    if (sb2.length() > 0) {
                        eVarS.n(sb2.toString());
                    }
                    return com.github.catvod.spider.merge.p026a.a.processVodData(com.github.catvod.spider.merge.p028c.c.m(eVarS));
                }

                public String homeContent(boolean z) throws JSONException {
                    JSONArray jSONArray = new JSONArray();
                    List listAsList = Arrays.asList("1", "2", "4", "15", "16");
                    List listAsList2 = Arrays.asList("电影", "剧集", "番剧", "日韩", "欧美");
                    for (int i = 0; i < listAsList.size(); i++) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type_id", listAsList.get(i));
                        jSONObject.put("type_name", listAsList2.get(i));
                        jSONArray.put(jSONObject);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("class", jSONArray);
                    jSONObject3.put("filters", jSONObject2);
                    return jSONObject3.toString();
                }

                public String homeVideoContent() {
                    String str = this.a;
                    if (TextUtils.isEmpty(str)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    String strL = com.github.catvod.spider.merge.p036k.b.l(str, d());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0("ul.stui-vodlist li")) {
                        String strA = iVar.n0("a.stui-vodlist__thumb").a("href");
                        if (!TextUtils.isEmpty(strA)) {
                            String strA2 = iVar.n0("a.stui-vodlist__thumb").a("title");
                            if (!TextUtils.isEmpty(strA2)) {
                                String strA3 = iVar.n0("a.stui-vodlist__thumb").a("data-original");
                                String strC = iVar.n0("span.pic-text").c();
                                if (TextUtils.isEmpty(strC)) {
                                    strC = "";
                                }
                                k.b(strA, strA2, strA3, strC, arrayList);
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                @Override // com.github.catvod.spider.Pan
                public void init(Context context, String str) {
                    String strCheckSite;
                    if (TextUtils.isEmpty(str) || (strCheckSite = checkSite(str)) == null) {
                        return;
                    }
                    this.a = strCheckSite;
                    String strL = com.github.catvod.spider.merge.p036k.b.l(strCheckSite, d());
                    if (TextUtils.isEmpty(strL)) {
                        return;
                    }
                    if (strL.contains("__cdn_pow") || strL.contains("正在验证您的浏览器")) {
                        Matcher matcher = Pattern.compile("TS\\s*=\\s*\"([^\"]+)\"").matcher(strL);
                        if (matcher.find()) {
                            String strTrim = matcher.group(1).trim();
                            Matcher matcher2 = Pattern.compile("SIG\\s*=\\s*\"([^\"]+)\"").matcher(strL);
                            if (matcher2.find()) {
                                String strTrim2 = matcher2.group(1).trim();
                                Matcher matcher3 = Pattern.compile("DIFF\\s*=\\s*\"([^\"]+)\"").matcher(strL);
                                if (matcher3.find()) {
                                    String strTrim3 = matcher3.group(1).trim();
                                    Matcher matcher4 = Pattern.compile("MODE\\s*=\\s*\"([^\"]+)\"").matcher(strL);
                                    if (matcher4.find()) {
                                        String strTrim4 = matcher4.group(1).trim();
                                        String strE = e(strTrim, strTrim2, strTrim3);
                                        if (TextUtils.isEmpty(strE)) {
                                            return;
                                        }
                                        this.b = "__cdn_pow=" + strTrim + "_" + strTrim4 + "_" + strE + "_" + strTrim2;
                                        String strO = com.github.catvod.spider.merge.p036k.b.o(strCheckSite, d());
                                        if (TextUtils.isEmpty(strO)) {
                                            this.b = "";
                                        } else {
                                            this.b = strO;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                @Override // com.github.catvod.spider.Pan
                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                @Override // com.github.catvod.spider.Pan
                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    int iIndexOf;
                    if (!TextUtils.isEmpty(str2) && str2.startsWith("/w/")) {
                        com.github.catvod.spider.merge.p026a.a.V(str2);
                        String strL = com.github.catvod.spider.merge.p036k.b.l(this.a + str2, d());
                        if (!TextUtils.isEmpty(strL) && (iIndexOf = strL.indexOf("player_aaaa")) != -1) {
                            String strSubstring = strL.substring(iIndexOf);
                            Matcher matcher = Pattern.compile("\"url\"\\s*:\\s*\"([^\"]+)\"").matcher(strSubstring);
                            if (!matcher.find()) {
                                return f("");
                            }
                            String strReplace = matcher.group(1).replace("\\/", "/");
                            if (!strReplace.startsWith("http")) {
                                Matcher matcher2 = Pattern.compile("\"id\"\\s*:\\s*\"?([0-9]+)").matcher(strSubstring);
                                if (!matcher2.find()) {
                                    return f("");
                                }
                                String strGroup = matcher2.group(1);
                                Matcher matcher3 = Pattern.compile("\"nid\"\\s*:\\s*\"?([0-9]+)").matcher(strSubstring);
                                if (!matcher3.find()) {
                                    return f("");
                                }
                                Response responseD = com.github.catvod.spider.merge.p036k.b.d(this.a + "/vid/ty4.php?url=" + strReplace + "&id=" + strGroup + "&nid=" + matcher3.group(1), d());
                                List<String> listHeaders = responseD.headers("Set-Cookie");
                                String strString = responseD.body().string();
                                responseD.close();
                                HashMap<String, String> mapBuildHeaderWithCookie = buildHeaderWithCookie(listHeaders);
                                if (TextUtils.isEmpty(strString)) {
                                    return f("");
                                }
                                Matcher matcher4 = Pattern.compile("\"parseUrl\"\\s*:\\s*\"([^\"]+)\"").matcher(strString);
                                if (!matcher4.find()) {
                                    return f("");
                                }
                                String strReplace2 = matcher4.group(1).replace("\\u0026", "&");
                                Matcher matcher5 = Pattern.compile("\"rawUrl\"\\s*:\\s*\"([^\"]+)\"").matcher(strString);
                                if (!matcher5.find()) {
                                    return f("");
                                }
                                String strGroup2 = matcher5.group(1);
                                Matcher matcher6 = Pattern.compile("\"ep\"\\s*:\\s*\"([^\"]+)\"").matcher(strString);
                                if (!matcher6.find()) {
                                    return f("");
                                }
                                String strGroup3 = matcher6.group(1);
                                String strA = com.github.catvod.spider.merge.p036k.b.f(this.a + strReplace2, "{\"url\":\"" + strGroup2 + "\",\"ep\":\"" + strGroup3 + "\"}", mapBuildHeaderWithCookie).a();
                                if (TextUtils.isEmpty(strA)) {
                                    return f("");
                                }
                                try {
                                    JSONObject jSONObject = new JSONObject(strA);
                                    if (jSONObject.optInt("code") != 200) {
                                        return f("");
                                    }
                                    strReplace = jSONObject.optString("url");
                                    if (TextUtils.isEmpty(strReplace)) {
                                        return f("");
                                    }
                                } catch (Exception e) {
                                    return f("");
                                }
                            }
                            return com.github.catvod.spider.merge.p026a.a.addDanmaku(f(strReplace));
                        }
                        return f("");
                    }
                    return super.playerContent(str, str2, list);
                }

                public String searchContent(String str, boolean z) {
                    String strL = com.github.catvod.spider.merge.p036k.b.l(this.a + "/search/-------------.html?wd=" + URLEncoder.encode(str) + "&submit=", d());
                    if (TextUtils.isEmpty(strL)) {
                        return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                    }
                    f fVarD = g.d(strL);
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarD.n0("ul.stui-vodlist li")) {
                        String strA = iVar.n0("a.stui-vodlist__thumb").a("href");
                        if (!TextUtils.isEmpty(strA)) {
                            String strA2 = iVar.n0("a.stui-vodlist__thumb").a("title");
                            if (!TextUtils.isEmpty(strA2)) {
                                String strA3 = iVar.n0("a.stui-vodlist__thumb").a("data-original");
                                String strC = iVar.n0("span.pic-text").c();
                                if (TextUtils.isEmpty(strC)) {
                                    strC = "";
                                }
                                k.b(strA, strA2, strA3, strC, arrayList);
                            }
                        }
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }
            }
