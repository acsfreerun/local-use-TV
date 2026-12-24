            package com.github.catvod.spider;

            import android.text.TextUtils;
            import android.util.Base64;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.FM.K.m;
            import com.github.catvod.spider.merge.FM.p003c.g;
            import com.github.catvod.spider.merge.FM.p003c.j;
            import com.github.catvod.spider.merge.p038m.l;
            import java.io.ByteArrayInputStream;
            import java.io.ByteArrayOutputStream;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.List;
            import java.util.Map;
            import java.util.zip.Inflater;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Kugou extends Spider {
                private String a(String str) {
                    return com.github.catvod.spider.merge.FM.p013m.c.n(str, null);
                }

                public static String addLrc(String str) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        jSONObject.put("lrc", Proxy.getUrl() + "?do=kugou&site=lrc");
                        return jSONObject.toString();
                    } catch (Exception e) {
                        return str;
                    }
                }

                private Map<String, String> b() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    return map;
                }

                public static Object[] proxy(Map<String, String> map) {
                    int iInflate;
                    Object[] objArr = {200, "text/plain; charset=utf-8", new ByteArrayInputStream("".getBytes()), new HashMap()};
                    try {
                        if (!"lrc".equals(map.get("site"))) {
                            objArr[0] = 404;
                            return objArr;
                        }
                        String strB = l.b("lrchashid");
                        if (TextUtils.isEmpty(strB)) {
                            objArr[0] = 404;
                            return objArr;
                        }
                        JSONArray jSONArray = null;
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.FM.p013m.c.n("http://krcs.kugou.com/search?ver=1&man=yes&client=mobi&keyword=&duration=&hash=" + strB, null));
                        if (jSONObject.optInt("status") != 200) {
                            objArr[0] = 404;
                            return objArr;
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("candidates");
                        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() > 0) {
                            jSONArray = jSONArrayOptJSONArray;
                        }
                        if (jSONArray == null) {
                            objArr[0] = 404;
                            return objArr;
                        }
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(0);
                        if (jSONObjectOptJSONObject == null) {
                            objArr[0] = 404;
                            return objArr;
                        }
                        String strOptString = jSONObjectOptJSONObject.optString("id");
                        String strOptString2 = jSONObjectOptJSONObject.optString("accesskey");
                        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                            objArr[0] = 404;
                            return objArr;
                        }
                        String strOptString3 = new JSONObject(com.github.catvod.spider.merge.FM.p013m.c.n("http://lyrics.kugou.com/download?ver=1&client=pc&id=" + strOptString + "&accesskey=" + strOptString2 + "&fmt=krc&charset=utf8", null)).optString("content");
                        if (TextUtils.isEmpty(strOptString3)) {
                            objArr[0] = 404;
                            return objArr;
                        }
                        byte[] bArrDecode = Base64.decode(strOptString3, 2);
                        if (bArrDecode.length <= 4) {
                            objArr[0] = 404;
                            return objArr;
                        }
                        int[] iArr = {64, 71, 97, 119, 94, 50, 116, 71, 81, 54, 49, 45, 206, 210, 110, 105};
                        int length = bArrDecode.length - 4;
                        byte[] bArr = new byte[length];
                        for (int i = 0; i < length; i++) {
                            bArr[i] = (byte) (bArrDecode[i + 4] ^ iArr[i % 16]);
                        }
                        Inflater inflater = new Inflater();
                        inflater.setInput(bArr);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr2 = new byte[1024];
                        while (!inflater.finished() && (iInflate = inflater.inflate(bArr2)) != 0) {
                            byteArrayOutputStream.write(bArr2, 0, iInflate);
                        }
                        inflater.end();
                        objArr[2] = new ByteArrayInputStream(new String(byteArrayOutputStream.toByteArray(), "UTF-8").getBytes());
                        return objArr;
                    } catch (Exception e) {
                        objArr[1] = "text/plain";
                        objArr[2] = new ByteArrayInputStream(new byte[0]);
                        objArr[0] = 404;
                        return objArr;
                    }
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    return !"1".equals(str2) ? "" : getKuGouRank(str);
                }

                public String detailContent(List<String> list) {
                    String str = list.get(0);
                    if (str.startsWith("kugou")) {
                        return getKuGouMusicList(str.split("_")[1]);
                    }
                    return str.startsWith("aiting") ? getAiTingMusicList(str.split("_")[1]) : "";
                }

                public String getAiTingMusicList(String str) {
                    try {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(com.github.catvod.spider.merge.FM.p013m.c.n("https://catbox.n13.club/yy.php?ac=videolist&ids=" + str, null)).optJSONArray("list").optJSONObject(0);
                        j jVar = new j();
                        jVar.g(str);
                        jVar.h(jSONObjectOptJSONObject.optString("vod_name"));
                        jVar.l("爱音乐爱生活");
                        jVar.e("爱音乐爱生活");
                        jVar.j("爱音乐爱生活");
                        jVar.k(jSONObjectOptJSONObject.optString("vod_play_url").replace("$http", "$aiting-http"));
                        return g.p(jVar);
                    } catch (Exception e) {
                        return "";
                    }
                }

                public String getAiTingMusicPlayUrl(String str) {
                    g gVar = new g();
                    gVar.x(str);
                    gVar.l();
                    return gVar.toString();
                }

                public String getAiTingRank() {
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(com.github.catvod.spider.merge.FM.p013m.c.n("https://catbox.n13.club/yy.php?ac=videolist&t=djwuqu&pg=1", null)).optJSONArray("list");
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                            j jVar = new j();
                            jVar.g("aiting_" + jSONObjectOptJSONObject.optString("vod_id"));
                            jVar.h(jSONObjectOptJSONObject.optString("vod_name"));
                            jVar.i(jSONObjectOptJSONObject.optString("vod_pic"));
                            arrayList.add(jVar);
                        }
                        return g.q(arrayList);
                    } catch (Exception e) {
                        return "";
                    }
                }

                public String getKuGouMusicList(String str) {
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(a("http://mobilecdnbj.kugou.com/api/v3/rank/song?version=9108&ranktype=0&plat=0&pagesize=200&area_code=1&page=1&volid=35050&rankid=" + str + "&with_res_tag=0")).optJSONObject("data").optJSONArray("info");
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        new ArrayList();
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                            String strOptString = jSONObjectOptJSONObject.optString("filename");
                            String strOptString2 = jSONObjectOptJSONObject.optString("album_id");
                            String strOptString3 = jSONObjectOptJSONObject.optString("album_audio_id");
                            String strOptString4 = jSONObjectOptJSONObject.optString("sqhash");
                            if (TextUtils.isEmpty(strOptString4)) {
                                strOptString4 = jSONObjectOptJSONObject.optString("hash");
                            }
                            arrayList.add(strOptString + "$kugou-mp3_" + strOptString4 + "_" + strOptString2 + "_" + strOptString3);
                            String strOptString5 = jSONObjectOptJSONObject.optString("mvhash");
                            if (!TextUtils.isEmpty(strOptString5)) {
                                arrayList2.add(strOptString + "$kugou-mv_" + strOptString5);
                            }
                        }
                        j jVar = new j();
                        jVar.g(str);
                        jVar.h("酷狗音乐");
                        jVar.l("爱音乐爱生活");
                        jVar.e("爱音乐爱生活");
                        jVar.j("MP3$$$MV");
                        jVar.k(TextUtils.join("#", arrayList) + "$$$" + TextUtils.join("#", arrayList2));
                        return g.p(jVar);
                    } catch (Exception e) {
                        return "";
                    }
                }

                public String getKuGouRank(String str) {
                    j jVar;
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(a("http://mobilecdnbj.kugou.com/api/v3/rank/list?version=9108&plat=0&showtype=2&parentid=0&apiver=6&area_code=1&withsong=0&with_res_tag=0")).optJSONObject("data").optJSONArray("info");
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                            if ("hot".equals(str)) {
                                if ("1".equals(jSONObjectOptJSONObject.optString("classify")) || "2".equals(jSONObjectOptJSONObject.optString("classify"))) {
                                    jVar = new j();
                                    jVar.g("kugou_" + jSONObjectOptJSONObject.optString("rankid"));
                                    jVar.h(jSONObjectOptJSONObject.optString("rankname"));
                                    jVar.i(jSONObjectOptJSONObject.optString("imgurl").replace("{size}", "400"));
                                    arrayList.add(jVar);
                                }
                            } else if ("special".equals(str)) {
                                if ("3".equals(jSONObjectOptJSONObject.optString("classify")) || "5".equals(jSONObjectOptJSONObject.optString("classify"))) {
                                    jVar = new j();
                                    jVar.g("kugou_" + jSONObjectOptJSONObject.optString("rankid"));
                                    jVar.h(jSONObjectOptJSONObject.optString("rankname"));
                                    jVar.i(jSONObjectOptJSONObject.optString("imgurl").replace("{size}", "400"));
                                    arrayList.add(jVar);
                                }
                            } else if ("global".equals(str) && ("4".equals(jSONObjectOptJSONObject.optString("classify")) || "2".equals(jSONObjectOptJSONObject.optString("classify")))) {
                                j jVar2 = new j();
                                jVar2.g("kugou_" + jSONObjectOptJSONObject.optString("rankid"));
                                jVar2.h(jSONObjectOptJSONObject.optString("rankname"));
                                jVar2.i(jSONObjectOptJSONObject.optString("imgurl").replace("{size}", "400"));
                                arrayList.add(jVar2);
                            }
                        }
                        return g.q(arrayList);
                    } catch (Exception e) {
                        return "";
                    }
                }

                public String getKugouMusicPlayUrl(String str) {
                    String strOptString;
                    String strC;
                    if (!str.startsWith("mp3")) {
                        String str2 = str.split("_")[1];
                        l.a("lrchashid", str2);
                        JSONObject jSONObjectOptJSONObject = new JSONObject(com.github.catvod.spider.merge.FM.p013m.c.n("https://m.kugou.com/app/i/mv.php?cmd=100&hash=" + str2 + "&ismp3=1&ext=mp4", null)).optJSONObject("mvdata");
                        if (jSONObjectOptJSONObject.has("sq")) {
                            g gVar = new g();
                            gVar.x(jSONObjectOptJSONObject.optJSONObject("sq").optString("downurl"));
                            gVar.l();
                            gVar.f(b());
                            return gVar.toString();
                        }
                        if (!jSONObjectOptJSONObject.has("le")) {
                            return "";
                        }
                        g gVar2 = new g();
                        gVar2.x(jSONObjectOptJSONObject.optJSONObject("le").optString("downurl"));
                        gVar2.l();
                        gVar2.f(b());
                        return gVar2.toString();
                    }
                    String str3 = str.split("_")[1];
                    l.a("lrchashid", str3);
                    JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.FM.p013m.c.n("https://m.kugou.com/app/i/getSongInfo.php?cmd=playInfo&hash=" + str3, null));
                    if (jSONObject.optString("error").contains("要付费")) {
                        String strOptString2 = jSONObject.optString("songName");
                        String strOptString3 = jSONObject.optString("author_name");
                        Iterator<m> it = com.github.catvod.spider.merge.FM.A.l.g(com.github.catvod.spider.merge.FM.p013m.c.n("https://www.sq0527.cn/search?ac=" + URLEncoder.encode(strOptString2), null)).o0("ul.mul > li > a").iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                strC = "";
                                break;
                            }
                            m next = it.next();
                            String strV0 = next.v0();
                            if (strV0.contains(strOptString2) && strV0.contains(strOptString3)) {
                                strC = next.c("href");
                                break;
                            }
                        }
                        if (TextUtils.isEmpty(strC)) {
                            strOptString = "";
                        } else {
                            strOptString = com.github.catvod.spider.merge.FM.A.l.g(com.github.catvod.spider.merge.FM.p013m.c.n("https://www.sq0527.cn" + strC, null)).o0("#btn-download-mp3").a("href");
                        }
                    } else {
                        strOptString = !TextUtils.isEmpty(jSONObject.optString("url")) ? jSONObject.optString("url") : jSONObject.optJSONArray("backup_url").optString(0);
                    }
                    g gVar3 = new g();
                    gVar3.x(strOptString);
                    gVar3.l();
                    return addLrc(gVar3.toString());
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    JSONObject jSONObject = new JSONObject("{\"热门榜\":\"hot\",\"特色榜\":\"special\",\"全球榜\":\"global\"}");
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        arrayList.add(new com.github.catvod.spider.merge.FM.p003c.a(jSONObject.optString(next), next));
                    }
                    return g.s(arrayList, new ArrayList());
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    if (str2.startsWith("kugou")) {
                        return getKugouMusicPlayUrl(str2.split("-")[1]);
                    }
                    return str2.startsWith("aiting") ? getAiTingMusicPlayUrl(str2.split("-")[1]) : "";
                }
            }
