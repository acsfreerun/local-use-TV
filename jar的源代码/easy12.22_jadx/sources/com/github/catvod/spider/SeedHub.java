            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import android.util.Base64;
            import com.github.catvod.spider.merge.G.f;
            import com.github.catvod.spider.merge.G.i;
            import com.github.catvod.spider.merge.H.g;
            import com.github.catvod.spider.merge.p027b.Ga;
            import com.github.catvod.spider.merge.p038m.I;
            import com.github.catvod.spider.merge.p038m.k;
            import com.google.gson.Gson;
            import com.google.gson.JsonElement;
            import com.google.gson.JsonObject;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.Collections;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            import java.util.Objects;
            import java.util.concurrent.TimeUnit;
            import okhttp3.Request;
            import okhttp3.Response;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class SeedHub extends Pan {
                private HashMap y = new HashMap();
                private String vodactor = "";
                private String vodcontent = "";
                private String voddirector = "";
                private String vodpic = "";
                private String x = "";

                private HashMap d() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Referer", this.x + "/");
                    map.put("Origin", this.x);
                    map.put("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/jxl,image/avif,image/webp,image/apng,*/*;q=0.8");
                    map.put("Accept-Language", "zh-CN,zh;q=0.9,en-US;q=0.8,en;q=0.7,zh-TW;q=0.6");
                    map.put("Accept-Encoding", "deflate, br");
                    map.put("sec-fetch-site", "none");
                    map.put("sec-fetch-mode", "navigate");
                    map.put("sec-fetch-dest", "document");
                    map.put("sec-ch-ua", "\"Chromium\";v=\"158\", \"Google Chrome\";v=\"158\", \"Not:A-Brand\";v=\"99\"");
                    map.put("sec-ch-ua-mobile", "?0");
                    map.put("sec-ch-ua-platform", "\"Windows\"");
                    return map;
                }

                private String e(String str) {
                    i iVarF0;
                    i iVarB;
                    HashMap map = this.y;
                    try {
                        f fVarD = g.d(com.github.catvod.spider.merge.p036k.b.l(String.format("%s%s", this.x, str), d()));
                        i iVarB2 = fVarD.n0("li:contains(导演:)").b();
                        if (iVarB2 != null && (iVarB = iVarB2.n0("a").b()) != null) {
                            this.voddirector = iVarB.t0().trim();
                        }
                        i iVarB3 = fVarD.n0("li:contains(主演:)").b();
                        if (iVarB3 != null) {
                            com.github.catvod.spider.merge.I.c cVarN0 = iVarB3.n0("a");
                            StringBuilder sb = new StringBuilder();
                            for (int i = 0; i < cVarN0.size(); i++) {
                                String strTrim = cVarN0.get(i).t0().trim();
                                if (sb.length() > 0) {
                                    sb.append(" / ");
                                }
                                sb.append(strTrim);
                            }
                            this.vodactor = sb.toString();
                        }
                        com.github.catvod.spider.merge.I.c cVarN1 = fVarD.n0(".cover-container img");
                        if (cVarN1 != null) {
                            this.vodpic = cVarN1.a("src");
                        }
                        i iVarB4 = fVarD.n0("h2#description").b();
                        if (iVarB4 != null && (iVarF0 = iVarB4.f0()) != null) {
                            this.vodcontent = iVarF0.t0().trim();
                        }
                        ArrayList arrayList = new ArrayList();
                        try {
                            com.github.catvod.spider.merge.I.c cVarN2 = fVarD.n0(".pan-links li");
                            HashMap map2 = new HashMap();
                            for (int i2 = 0; i2 < cVarN2.size(); i2++) {
                                try {
                                    com.github.catvod.spider.merge.I.c cVarN3 = cVarN2.get(i2).n0("a");
                                    if (cVarN3 != null) {
                                        String strA = cVarN3.a("data-link");
                                        String strA2 = cVarN3.a("href");
                                        try {
                                            String strA3 = cVarN3.a("title");
                                            String strH = h(strA);
                                            String cloudIcon = getCloudIcon(strH);
                                            if (!Ga.b(strH)) {
                                                if (map2.containsKey(strH)) {
                                                    ((List) map2.get(strH)).add(new com.github.catvod.spider.merge.p028c.e(strA2, strA3, cloudIcon, "", com.github.catvod.spider.merge.c.e.a.c()));
                                                } else {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(new com.github.catvod.spider.merge.p028c.e(strA2, strA3, cloudIcon, "", com.github.catvod.spider.merge.c.e.a.c()));
                                                    map2.put(strH, arrayList2);
                                                }
                                            }
                                        } catch (Exception unused) {
                                        }
                                    }
                                } catch (Exception unused2) {
                                }
                            }
                            if (!map2.isEmpty()) {
                                for (Map.Entry entry : map2.entrySet()) {
                                    String str2 = (String) entry.getKey();
                                    List list = (List) entry.getValue();
                                    String str3 = String.format("categoryDetail_%s_%s", str2, str);
                                    String str4 = String.format("%s (%s个)", str2, Integer.valueOf(list.size()));
                                    arrayList.add(new com.github.catvod.spider.merge.p028c.e(str3, str4, getCloudIcon(str4), "", com.github.catvod.spider.merge.c.e.a.c(), true));
                                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                                    cVar.z(list);
                                    cVar.r(1, 1, 1, 1);
                                    map.put(str3, cVar.toString());
                                }
                            }
                        } catch (Exception unused3) {
                        }
                        com.github.catvod.spider.merge.p028c.c cVar2 = new com.github.catvod.spider.merge.p028c.c();
                        cVar2.z(arrayList);
                        cVar2.r(1, 1, 1, 1);
                        return cVar2.toString();
                    } catch (Exception unused4) {
                        return "";
                    }
                }

                private static ArrayList f(f fVar) {
                    String str;
                    String strA;
                    ArrayList arrayList = new ArrayList();
                    try {
                        com.github.catvod.spider.merge.I.c cVarN0 = fVar.n0(".cover");
                        for (int i = 0; i < cVarN0.size(); i++) {
                            try {
                                i iVar = cVarN0.get(i);
                                com.github.catvod.spider.merge.I.c cVarN1 = iVar.n0("a");
                                if (cVarN1 != null) {
                                    String strA2 = cVarN1.a("href");
                                    com.github.catvod.spider.merge.I.c cVarN2 = iVar.n0("img");
                                    if (cVarN2 != null) {
                                        String strA3 = cVarN2.a("alt");
                                        strA = cVarN2.a("src");
                                        str = strA3;
                                    } else {
                                        str = "";
                                        strA = str;
                                    }
                                    arrayList.add(new com.github.catvod.spider.merge.p028c.e(strA2, str, strA, "", true));
                                }
                            } catch (Exception unused) {
                            }
                        }
                    } catch (Exception unused2) {
                    }
                    return arrayList;
                }

                private String g(String str, String str2) {
                    int i;
                    try {
                        f fVarD = g.d(com.github.catvod.spider.merge.p036k.b.l(String.format("%s/s/%s/?page=%s", this.x, URLEncoder.encode(str), str2), d()));
                        ArrayList arrayListF = f(fVarD);
                        int i2 = Integer.parseInt(str2);
                        int iMax = Math.max(arrayListF.size(), 1);
                        com.github.catvod.spider.merge.I.c cVarN0 = fVarD.n0(".page-nav .page a");
                        if (cVarN0.isEmpty()) {
                            i = Integer.MAX_VALUE;
                        } else {
                            try {
                                i = Integer.parseInt(((com.github.catvod.spider.merge.I.c) cVarN0.get(cVarN0.size() - 1)).c());
                            } catch (Exception unused) {
                                i = Integer.MAX_VALUE;
                            }
                        }
                        int i3 = i * iMax;
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.z(arrayListF);
                        cVar.r(i2, i, iMax, i3);
                        return cVar.toString();
                    } catch (Exception unused2) {
                        return "";
                    }
                }

                private static String getCloudIcon(String str) {
                    if (str.contains("阿里")) {
                        return "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/8Yr6/1200X800/aliyun.jpg/webp";
                    }
                    if (str.contains("夸克")) {
                        return "https://img.51shazhu.com/autoupload/g1b6f/20260807/bsds/1200X800/quark.jpg/webp";
                    }
                    if (str.contains("UC")) {
                        return "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/kbEn/1200X800/uc.jpg/webp";
                    }
                    if (str.contains("百度")) {
                        return "https://img.51shazhu.com/autoupload/g1b6f/20260806/V6JN/1200X800/baidu.jpg/webp";
                    }
                    return str.contains("迅雷") ? "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260623/4oPO/1200X800/xunlei.jpg/webp" : "";
                }

                private static String h(String str) {
                    if (str.contains("quark")) {
                        return "夸克";
                    }
                    if (str.contains("uc")) {
                        return "UC";
                    }
                    if (str.contains("baidu")) {
                        return "百度";
                    }
                    if (str.contains("xunlei")) {
                        return "迅雷";
                    }
                    return str.contains("ali") ? "阿里" : "";
                }

                private String i(String str) {
                    i iVarF0;
                    i iVarB;
                    try {
                        f fVarD = g.d(com.github.catvod.spider.merge.p036k.b.l(String.format("%s%s", this.x, str), d()));
                        i iVarB2 = fVarD.n0("li:contains(导演:)").b();
                        if (iVarB2 != null && (iVarB = iVarB2.n0("a").b()) != null) {
                            this.voddirector = iVarB.t0().trim();
                        }
                        i iVarB3 = fVarD.n0("li:contains(主演:)").b();
                        if (iVarB3 != null) {
                            com.github.catvod.spider.merge.I.c cVarN0 = iVarB3.n0("a");
                            StringBuilder sb = new StringBuilder();
                            for (int i = 0; i < cVarN0.size(); i++) {
                                String strTrim = cVarN0.get(i).t0().trim();
                                if (sb.length() > 0) {
                                    sb.append(" / ");
                                }
                                sb.append(strTrim);
                            }
                            this.vodactor = sb.toString();
                        }
                        com.github.catvod.spider.merge.I.c cVarN1 = fVarD.n0(".cover-container img");
                        if (cVarN1 != null) {
                            this.vodpic = cVarN1.a("src");
                        }
                        i iVarB4 = fVarD.n0("h2#description").b();
                        if (iVarB4 != null && (iVarF0 = iVarB4.f0()) != null) {
                            this.vodcontent = iVarF0.t0().trim();
                        }
                        ArrayList arrayList = new ArrayList();
                        com.github.catvod.spider.merge.I.c cVarN2 = fVarD.n0(".pan-links li");
                        for (int i2 = 0; i2 < cVarN2.size(); i2++) {
                            com.github.catvod.spider.merge.I.c cVarN3 = cVarN2.get(i2).n0("a");
                            if (cVarN3 != null) {
                                String strA = cVarN3.a("data-link");
                                String strA2 = cVarN3.a("href");
                                String strA3 = cVarN3.a("title");
                                String strH = h(strA);
                                String cloudIcon = getCloudIcon(strH);
                                if (!Ga.b(strH)) {
                                    arrayList.add(new com.github.catvod.spider.merge.p028c.e(strA2, strA3, cloudIcon, "", com.github.catvod.spider.merge.c.e.a.c()));
                                }
                            }
                        }
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.z(arrayList);
                        cVar.r(1, 1, 1, 1);
                        return cVar.toString();
                    } catch (Exception unused) {
                        return "";
                    }
                }

                private boolean isFileListView() {
                    String asString = "";
                    try {
                        JsonElement jsonElement = ((JsonObject) new Gson().fromJson(k.a(k.d("/config.json")), JsonObject.class)).get("panView");
                        if (jsonElement != null) {
                            asString = jsonElement.getAsString();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return "文件列表视图".equals(asString);
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    int i;
                    String str3;
                    if (str.contains("categoryDetail_")) {
                        return (String) this.y.get(str);
                    }
                    if (!"1".equals(str) && !"2".equals(str) && !"3".equals(str)) {
                        return isFileListView() ? i(str) : e(str);
                    }
                    String str4 = "";
                    if (map != null && map.containsKey("tags") && (str3 = map.get("tags")) != null) {
                        str4 = str3;
                    }
                    f fVarD = g.d(com.github.catvod.spider.merge.p036k.b.l(String.format("%s/categories/%s%s/movies/?page=%s", this.x, str, str4, str2), d()));
                    ArrayList arrayListF = f(fVarD);
                    int i2 = Integer.parseInt(str2);
                    int iMax = Math.max(arrayListF.size(), 1);
                    com.github.catvod.spider.merge.I.c cVarN0 = fVarD.n0(".page-nav .page a");
                    if (cVarN0.isEmpty()) {
                        i = Integer.MAX_VALUE;
                    } else {
                        try {
                            i = Integer.parseInt(((com.github.catvod.spider.merge.I.c) cVarN0.get(cVarN0.size() - 1)).c());
                        } catch (Exception unused) {
                            i = Integer.MAX_VALUE;
                        }
                    }
                    int i3 = i * iMax;
                    try {
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.z(arrayListF);
                        cVar.r(i2, i, i3, i3);
                        return cVar.toString();
                    } catch (Exception unused2) {
                        return "";
                    }
                }

                /* JADX WARN: Code duplicated, block: B:8:0x004f A[Catch: Exception -> 0x0155, TryCatch #0 {Exception -> 0x0155, blocks: (B:3:0x0009, B:5:0x003d, B:7:0x004b, B:9:0x005c, B:13:0x0073, B:17:0x0093, B:20:0x009a, B:21:0x00b8, B:23:0x00be, B:25:0x00d0, B:26:0x00d4, B:28:0x00e0, B:29:0x00e4, B:31:0x00f0, B:32:0x00f4, B:34:0x0100, B:35:0x0104, B:37:0x0110, B:39:0x0115, B:42:0x011c, B:44:0x0130, B:45:0x0135, B:8:0x004f), top: B:49:0x0009 }] */
                @Override // com.github.catvod.spider.Pan
                public String detailContent(List<String> list) {
                    String str;
                    try {
                        String str2 = list.get(0);
                        String strL = com.github.catvod.spider.merge.p036k.b.l(String.format("%s%s", this.x, str2), d());
                        f fVarD = g.d(strL);
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.j(str2);
                        i iVarB = fVarD.n0(".active.sidebar-link").b();
                        if (iVarB != null) {
                            String strTrim = iVarB.t0().trim();
                            if (Ga.b(strTrim)) {
                                eVar.k(fVarD.n0("title").c());
                            } else {
                                eVar.k(strTrim);
                            }
                        } else {
                            eVar.k(fVarD.n0("title").c());
                        }
                        new HashMap();
                        try {
                            str = strL.split("var panLink = \"")[1].split("\"")[0];
                        } catch (Exception unused) {
                            str = "";
                        }
                        if (Ga.b(str)) {
                            try {
                                str = strL.split("const data = \"")[1].split("\"")[0];
                                str = new String(Base64.decode(str, 0));
                            } catch (Exception unused2) {
                            }
                        }
                        if (Ga.b(str)) {
                            return "";
                        }
                        ArrayList arrayList = new ArrayList();
                        Object[] objArr = {str};
                        ArrayList arrayList2 = new ArrayList(1);
                        Object obj = objArr[0];
                        Objects.requireNonNull(obj);
                        arrayList2.add(obj);
                        for (String str3 : Collections.unmodifiableList(arrayList2)) {
                            if (Pan.f5a.matcher(str3).find()) {
                                arrayList.add(str3);
                            } else if (Pan.b.matcher(str3).find()) {
                                arrayList.add(str3);
                            } else if (Pan.c.matcher(str3).find()) {
                                arrayList.add(str3);
                            } else if (Pan.f.matcher(str3).find()) {
                                arrayList.add(str3);
                            } else if (Pan.g.matcher(str3).find()) {
                                arrayList.add(str3);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            return "";
                        }
                        PanOrder.sort(arrayList);
                        eVar.m(detailContentVodPlayFrom(arrayList));
                        String strDetailContentVodPlayUrl = detailContentVodPlayUrl(arrayList);
                        if (TextUtils.isEmpty(strDetailContentVodPlayUrl)) {
                            I.i("来晚啦，该分享已失效！");
                        }
                        eVar.n(strDetailContentVodPlayUrl);
                        eVar.i(this.voddirector);
                        eVar.f(this.vodactor);
                        eVar.l(this.vodpic);
                        eVar.h(this.vodcontent);
                        return com.github.catvod.spider.merge.p026a.a.processVodData(com.github.catvod.spider.merge.p028c.c.m(eVar));
                    } catch (Exception unused3) {
                        return "";
                    }
                }

                public String homeContent(boolean z) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new com.github.catvod.spider.merge.p028c.a("1", "电影", null));
                        arrayList.add(new com.github.catvod.spider.merge.p028c.a("3", "剧集", null));
                        arrayList.add(new com.github.catvod.spider.merge.p028c.a("2", "动漫", null));
                        return com.github.catvod.spider.merge.p028c.c.s(arrayList, new JSONObject("{\"1\":[{\"key\":\"tags\",\"name\":\"标签\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"剧情\",\"v\":\"/types/7\"},{\"n\":\"喜剧\",\"v\":\"/types/8\"},{\"n\":\"惊悚\",\"v\":\"/types/4\"},{\"n\":\"动作\",\"v\":\"/types/1\"},{\"n\":\"爱情\",\"v\":\"/types/10\"},{\"n\":\"犯罪\",\"v\":\"/types/12\"},{\"n\":\"恐怖\",\"v\":\"/types/3\"},{\"n\":\"悬疑\",\"v\":\"/types/13\"},{\"n\":\"冒险\",\"v\":\"/types/6\"},{\"n\":\"科幻\",\"v\":\"/types/2\"},{\"n\":\"奇幻\",\"v\":\"/types/5\"},{\"n\":\"纪录片\",\"v\":\"/types/43\"},{\"n\":\"传记\",\"v\":\"/types/14\"},{\"n\":\"家庭\",\"v\":\"/types/9\"},{\"n\":\"战争\",\"v\":\"/types/16\"},{\"n\":\"历史\",\"v\":\"/types/15\"},{\"n\":\"音乐\",\"v\":\"/types/19\"},{\"n\":\"运动\",\"v\":\"/types/23\"},{\"n\":\"同性\",\"v\":\"/types/11\"},{\"n\":\"歌舞\",\"v\":\"/types/28\"},{\"n\":\"西部\",\"v\":\"/types/24\"},{\"n\":\"短片\",\"v\":\"/types/35\"},{\"n\":\"古装\",\"v\":\"/types/22\"},{\"n\":\"灾难\",\"v\":\"/types/17\"},{\"n\":\"武侠\",\"v\":\"/types/21\"},{\"n\":\"英语\",\"v\":\"/tags/9937\"},{\"n\":\"汉语普通话\",\"v\":\"/tags/64347\"},{\"n\":\"法语\",\"v\":\"/tags/838\"},{\"n\":\"日语\",\"v\":\"/tags/11358\"},{\"n\":\"西班牙语\",\"v\":\"/tags/3222\"},{\"n\":\"德语\",\"v\":\"/tags/2722\"},{\"n\":\"粤语\",\"v\":\"/tags/3194\"},{\"n\":\"意大利语\",\"v\":\"/tags/41930\"},{\"n\":\"韩语\",\"v\":\"/tags/11871\"},{\"n\":\"俄语\",\"v\":\"/tags/8938\"},{\"n\":\"2025\",\"v\":\"/tags/64935\"},{\"n\":\"2024\",\"v\":\"/tags/64427\"},{\"n\":\"2023\",\"v\":\"/tags/64344\"},{\"n\":\"2022\",\"v\":\"/tags/63723\"},{\"n\":\"2021\",\"v\":\"/tags/47104\"},{\"n\":\"2020\",\"v\":\"/tags/2708\"},{\"n\":\"2019\",\"v\":\"/tags/247\"},{\"n\":\"2018\",\"v\":\"/tags/232\"},{\"n\":\"2017\",\"v\":\"/tags/113\"},{\"n\":\"2016\",\"v\":\"/tags/387\"},{\"n\":\"2015\",\"v\":\"/tags/120\"},{\"n\":\"2014\",\"v\":\"/tags/87\"},{\"n\":\"2013\",\"v\":\"/tags/29\"},{\"n\":\"2012\",\"v\":\"/tags/61\"},{\"n\":\"2011\",\"v\":\"/tags/24\"},{\"n\":\"2010\",\"v\":\"/tags/62\"},{\"n\":\"2009\",\"v\":\"/tags/67\"},{\"n\":\"2008\",\"v\":\"/tags/90\"},{\"n\":\"2007\",\"v\":\"/tags/7\"},{\"n\":\"2006\",\"v\":\"/tags/230\"},{\"n\":\"2005\",\"v\":\"/tags/156\"},{\"n\":\"2004\",\"v\":\"/tags/71\"},{\"n\":\"2003\",\"v\":\"/tags/20\"},{\"n\":\"2002\",\"v\":\"/tags/46\"},{\"n\":\"2001\",\"v\":\"/tags/26\"},{\"n\":\"2000\",\"v\":\"/tags/272\"}]}],\"2\":[{\"key\":\"tags\",\"name\":\"标签\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"动画\",\"v\":\"/types/25\"},{\"n\":\"喜剧\",\"v\":\"/types/29\"},{\"n\":\"奇幻\",\"v\":\"/types/26\"},{\"n\":\"剧情\",\"v\":\"/types/30\"},{\"n\":\"冒险\",\"v\":\"/types/27\"},{\"n\":\"动作\",\"v\":\"/types/50\"},{\"n\":\"科幻\",\"v\":\"/types/53\"},{\"n\":\"爱情\",\"v\":\"/types/48\"},{\"n\":\"家庭\",\"v\":\"/types/31\"},{\"n\":\"悬疑\",\"v\":\"/types/54\"},{\"n\":\"短片\",\"v\":\"/types/51\"},{\"n\":\"惊悚\",\"v\":\"/types/59\"},{\"n\":\"运动\",\"v\":\"/types/62\"},{\"n\":\"音乐\",\"v\":\"/types/47\"},{\"n\":\"犯罪\",\"v\":\"/types/69\"},{\"n\":\"恐怖\",\"v\":\"/types/67\"},{\"n\":\"古装\",\"v\":\"/types/94\"},{\"n\":\"儿童\",\"v\":\"/types/32\"},{\"n\":\"战争\",\"v\":\"/types/70\"},{\"n\":\"武侠\",\"v\":\"/types/71\"},{\"n\":\"歌舞\",\"v\":\"/types/49\"},{\"n\":\"历史\",\"v\":\"/types/68\"},{\"n\":\"同性\",\"v\":\"/types/90\"},{\"n\":\"灾难\",\"v\":\"/types/105\"},{\"n\":\"传记\",\"v\":\"/types/80\"},{\"n\":\"日语\",\"v\":\"/tags/24476\"},{\"n\":\"英语\",\"v\":\"/tags/64425\"},{\"n\":\"汉语普通话\",\"v\":\"/tags/64433\"},{\"n\":\"法语\",\"v\":\"/tags/22281\"},{\"n\":\"西班牙语\",\"v\":\"/tags/64470\"},{\"n\":\"意大利语\",\"v\":\"/tags/64473\"},{\"n\":\"德语\",\"v\":\"/tags/50478\"},{\"n\":\"粤语\",\"v\":\"/tags/26475\"},{\"n\":\"俄语\",\"v\":\"/tags/64768\"},{\"n\":\"葡萄牙语\",\"v\":\"/tags/64474\"},{\"n\":\"2025\",\"v\":\"/tags/64919\"},{\"n\":\"2024\",\"v\":\"/tags/64424\"},{\"n\":\"2023\",\"v\":\"/tags/64422\"},{\"n\":\"2022\",\"v\":\"/tags/64471\"},{\"n\":\"2021\",\"v\":\"/tags/48778\"},{\"n\":\"2020\",\"v\":\"/tags/12981\"},{\"n\":\"2019\",\"v\":\"/tags/2683\"},{\"n\":\"2018\",\"v\":\"/tags/3071\"},{\"n\":\"2017\",\"v\":\"/tags/4812\"},{\"n\":\"2016\",\"v\":\"/tags/2632\"},{\"n\":\"2015\",\"v\":\"/tags/740\"},{\"n\":\"2014\",\"v\":\"/tags/1482\"},{\"n\":\"2013\",\"v\":\"/tags/2620\"},{\"n\":\"2012\",\"v\":\"/tags/2662\"},{\"n\":\"2011\",\"v\":\"/tags/2676\"},{\"n\":\"2010\",\"v\":\"/tags/5603\"},{\"n\":\"2009\",\"v\":\"/tags/2718\"},{\"n\":\"2008\",\"v\":\"/tags/2316\"},{\"n\":\"2007\",\"v\":\"/tags/2226\"},{\"n\":\"2006\",\"v\":\"/tags/1193\"},{\"n\":\"2005\",\"v\":\"/tags/1247\"},{\"n\":\"2004\",\"v\":\"/tags/2630\"},{\"n\":\"2003\",\"v\":\"/tags/1127\"},{\"n\":\"2002\",\"v\":\"/tags/7092\"},{\"n\":\"2001\",\"v\":\"/tags/6376\"},{\"n\":\"2000\",\"v\":\"/tags/5833\"}]}],\"3\":[{\"key\":\"tags\",\"name\":\"标签\",\"value\":[{\"n\":\"全部\",\"v\":\"\"},{\"n\":\"剧情\",\"v\":\"/types/33\"},{\"n\":\"喜剧\",\"v\":\"/types/39\"},{\"n\":\"爱情\",\"v\":\"/types/58\"},{\"n\":\"犯罪\",\"v\":\"/types/34\"},{\"n\":\"悬疑\",\"v\":\"/types/38\"},{\"n\":\"惊悚\",\"v\":\"/types/37\"},{\"n\":\"动作\",\"v\":\"/types/36\"},{\"n\":\"奇幻\",\"v\":\"/types/41\"},{\"n\":\"科幻\",\"v\":\"/types/55\"},{\"n\":\"古装\",\"v\":\"/types/88\"},{\"n\":\"纪录片\",\"v\":\"/types/63\"},{\"n\":\"冒险\",\"v\":\"/types/42\"},{\"n\":\"恐怖\",\"v\":\"/types/56\"},{\"n\":\"历史\",\"v\":\"/types/60\"},{\"n\":\"同性\",\"v\":\"/types/75\"},{\"n\":\"家庭\",\"v\":\"/types/57\"},{\"n\":\"真人秀\",\"v\":\"/types/66\"},{\"n\":\"战争\",\"v\":\"/types/61\"},{\"n\":\"传记\",\"v\":\"/types/40\"},{\"n\":\"运动\",\"v\":\"/types/87\"},{\"n\":\"武侠\",\"v\":\"/types/99\"},{\"n\":\"音乐\",\"v\":\"/types/65\"},{\"n\":\"短片\",\"v\":\"/types/64\"},{\"n\":\"西部\",\"v\":\"/types/76\"},{\"n\":\"歌舞\",\"v\":\"/types/79\"},{\"n\":\"英语\",\"v\":\"/tags/8783\"},{\"n\":\"汉语普通话\",\"v\":\"/tags/64362\"},{\"n\":\"日语\",\"v\":\"/tags/26544\"},{\"n\":\"韩语\",\"v\":\"/tags/22290\"},{\"n\":\"西班牙语\",\"v\":\"/tags/4962\"},{\"n\":\"粤语\",\"v\":\"/tags/13567\"},{\"n\":\"泰语\",\"v\":\"/tags/45186\"},{\"n\":\"法语\",\"v\":\"/tags/25453\"},{\"n\":\"德语\",\"v\":\"/tags/18156\"},{\"n\":\"意大利语\",\"v\":\"/tags/64464\"},{\"n\":\"2025\",\"v\":\"/tags/64938\"},{\"n\":\"2024\",\"v\":\"/tags/64343\"},{\"n\":\"2023\",\"v\":\"/tags/64419\"},{\"n\":\"2022\",\"v\":\"/tags/64257\"},{\"n\":\"2021\",\"v\":\"/tags/46828\"},{\"n\":\"2020\",\"v\":\"/tags/7176\"},{\"n\":\"2019\",\"v\":\"/tags/3289\"},{\"n\":\"2018\",\"v\":\"/tags/3059\"},{\"n\":\"2017\",\"v\":\"/tags/3364\"},{\"n\":\"2016\",\"v\":\"/tags/2891\"},{\"n\":\"2015\",\"v\":\"/tags/1676\"},{\"n\":\"2014\",\"v\":\"/tags/1673\"},{\"n\":\"2013\",\"v\":\"/tags/1670\"},{\"n\":\"2012\",\"v\":\"/tags/1687\"},{\"n\":\"2011\",\"v\":\"/tags/3182\"},{\"n\":\"2010\",\"v\":\"/tags/3185\"},{\"n\":\"2009\",\"v\":\"/tags/3136\"},{\"n\":\"2008\",\"v\":\"/tags/1694\"},{\"n\":\"2007\",\"v\":\"/tags/6085\"},{\"n\":\"2006\",\"v\":\"/tags/4630\"},{\"n\":\"2005\",\"v\":\"/tags/3483\"},{\"n\":\"2004\",\"v\":\"/tags/2930\"},{\"n\":\"2003\",\"v\":\"/tags/3611\"},{\"n\":\"2002\",\"v\":\"/tags/1680\"},{\"n\":\"2001\",\"v\":\"/tags/4377\"},{\"n\":\"2000\",\"v\":\"/tags/4337\"}]}]}"));
                    } catch (Exception unused) {
                        return "";
                    }
                }

                public String homeVideoContent() {
                    try {
                        return com.github.catvod.spider.merge.p028c.c.n(f(g.d(com.github.catvod.spider.merge.p036k.b.l(this.x, d()))));
                    } catch (Exception unused) {
                        return "";
                    }
                }

                @Override // com.github.catvod.spider.Pan
                public void init(Context context, String str) {
                    JSONArray jSONArray;
                    int length;
                    if (str.isEmpty() || (length = (jSONArray = new JSONObject(str).getJSONArray("site")).length()) == 0) {
                        return;
                    }
                    for (int i = 0; i < length; i++) {
                        String strTrim = jSONArray.getString(i).trim();
                        if (!strTrim.isEmpty()) {
                            try {
                                Response responseExecute = com.github.catvod.spider.merge.p036k.b.a().newBuilder().connectTimeout(5L, TimeUnit.SECONDS).readTimeout(5L, TimeUnit.SECONDS).writeTimeout(3L, TimeUnit.SECONDS).build().newCall(new Request.Builder().url(strTrim + "/cdn-cgi/speculation").head().build()).execute();
                                int iCode = responseExecute.code();
                                if (iCode >= 200 && iCode < 400) {
                                    this.x = strTrim;
                                    responseExecute.close();
                                    return;
                                }
                                responseExecute.close();
                            } catch (Exception unused) {
                                continue;
                            }
                        }
                    }
                }

                public String searchContent(String str, boolean z) {
                    return g(str, "1");
                }

                public String searchContent(String str, boolean z, String str2) {
                    return g(str, str2);
                }
            }
