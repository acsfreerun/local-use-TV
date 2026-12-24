            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.spider.merge.p026a.h;
            import com.github.catvod.spider.merge.p027b.X;
            import com.github.catvod.spider.merge.p038m.I;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class PanXunlei extends Pan {
                private static Map<String, String> auth(String str) {
                    try {
                        X xM = X.m();
                        String strL = xM.l(xM.i(str));
                        if (TextUtils.isEmpty(strL)) {
                            return null;
                        }
                        HashMap<String, String> mapO = xM.o();
                        mapO.put("x-captcha-token", strL);
                        return mapO;
                    } catch (Throwable th) {
                        return null;
                    }
                }

                private String link(String str) {
                    try {
                        Map<String, String> mapAuth = auth("GET:/drive/v1/files/" + str);
                        if (mapAuth == null) {
                            return "";
                        }
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://api-pan.xunlei.com/drive/v1/files/" + str + "?space=&usage=PLAY&thumbnail_size=SIZE_LARGE", mapAuth));
                        return jSONObject.has("error") ? "" : jSONObject.optString("web_content_link");
                    } catch (Throwable th) {
                        return "";
                    }
                }

                private List<JSONObject> listDir(String str) {
                    JSONArray jSONArrayOptJSONArray;
                    ArrayList arrayList = new ArrayList();
                    try {
                        Map<String, String> mapAuth = auth("GET:/drive/v1/files");
                        if (mapAuth == null) {
                            return arrayList;
                        }
                        String strOptString = "";
                        for (int i = 0; i < 20; i++) {
                            StringBuilder sb = new StringBuilder("https://api-pan.xunlei.com/drive/v1/files");
                            sb.append("?space=&thumbnail_size=SIZE_LARGE");
                            sb.append("&limit=").append(200);
                            sb.append("&parent_id=").append(str);
                            sb.append("&filters=%7B%22trashed%22%3A%7B%22eq%22%3Afalse%7D%7D");
                            if (!TextUtils.isEmpty(strOptString)) {
                                sb.append("&page_token=").append(strOptString);
                            }
                            JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(sb.toString(), mapAuth));
                            if (jSONObject.has("error") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("files")) == null || jSONArrayOptJSONArray.length() == 0) {
                                break;
                                break;
                                break;
                            }
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                                if (jSONObjectOptJSONObject != null) {
                                    arrayList.add(jSONObjectOptJSONObject);
                                }
                            }
                            strOptString = jSONObject.optString("next_page_token");
                            if (TextUtils.isEmpty(strOptString)) {
                                break;
                            }
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    return arrayList;
                }

                private static double parseSize(String str) {
                    try {
                        return Double.parseDouble(str);
                    } catch (Throwable th) {
                        return 0.0d;
                    }
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    ArrayList arrayList = new ArrayList();
                    try {
                        List<JSONObject> listListDir = listDir(str);
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        for (int i = 0; i < listListDir.size(); i++) {
                            JSONObject jSONObject = listListDir.get(i);
                            String strOptString = jSONObject.optString("id");
                            String strOptString2 = jSONObject.optString("name");
                            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                                if ("drive#folder".equals(jSONObject.optString("kind"))) {
                                    arrayList2.add(new String[]{strOptString2, strOptString, ""});
                                } else if (h.isVideo(strOptString2)) {
                                    arrayList3.add(new String[]{strOptString2, strOptString, I.e(parseSize(jSONObject.optString("size")))});
                                }
                            }
                        }
                        h.sort(arrayList2);
                        h.sort(arrayList3);
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            String[] strArr = (String[]) arrayList2.get(i2);
                            com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                            eVar.j(strArr[1]);
                            eVar.k(h.clean(strArr[0]));
                            eVar.l("https://images.cnblogs.com/cnblogs_com/blogs/815326/galleries/2404886/o_240619005852_f.png");
                            eVar.o("");
                            eVar.p("folder");
                            arrayList.add(eVar);
                        }
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            String[] strArr2 = (String[]) arrayList3.get(i3);
                            com.github.catvod.spider.merge.p028c.e eVar2 = new com.github.catvod.spider.merge.p028c.e();
                            eVar2.j(h.pack(str, strArr2[1], strArr2[0]));
                            eVar2.k(h.clean(strArr2[0]));
                            eVar2.l("https://images.cnblogs.com/cnblogs_com/blogs/815326/galleries/2404886/o_240619005852_v.png");
                            eVar2.o(strArr2[2]);
                            eVar2.p("file");
                            arrayList.add(eVar2);
                        }
                        return com.github.catvod.spider.merge.p028c.c.empty(arrayList);
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return com.github.catvod.spider.merge.p028c.c.empty(arrayList);
                    }
                }

                @Override // com.github.catvod.spider.Pan
                public String detailContent(List<String> list) {
                    try {
                        String[] strArrUnpack = h.unpack(list.get(0));
                        String str = strArrUnpack[0];
                        String str2 = strArrUnpack[1];
                        String str3 = strArrUnpack[2];
                        ArrayList arrayList = new ArrayList();
                        if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                            List<JSONObject> listListDir = listDir(str);
                            for (int i = 0; i < listListDir.size(); i++) {
                                JSONObject jSONObject = listListDir.get(i);
                                if (!"drive#folder".equals(jSONObject.optString("kind"))) {
                                    String strOptString = jSONObject.optString("id");
                                    String strOptString2 = jSONObject.optString("name");
                                    if (!TextUtils.isEmpty(strOptString) && h.isVideo(strOptString2)) {
                                        arrayList.add(new String[]{strOptString2, strOptString});
                                    }
                                }
                            }
                        }
                        h.sort(arrayList);
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            arrayList2.add(h.clean(((String[]) arrayList.get(i2))[0]) + "$" + ((String[]) arrayList.get(i2))[1]);
                            if (h.isIso(((String[]) arrayList.get(i2))[0])) {
                                h.rememberIso(((String[]) arrayList.get(i2))[1]);
                            }
                        }
                        if (arrayList2.isEmpty() && !TextUtils.isEmpty(str2)) {
                            arrayList2.add(h.clean(TextUtils.isEmpty(str3) ? h.tail(str2) : str3) + "$" + str2);
                        }
                        List<String> xunleiOptions = Config.getXunleiOptions();
                        String strJoin = TextUtils.join("#", arrayList2);
                        ArrayList arrayList3 = new ArrayList();
                        for (int i3 = 0; i3 < xunleiOptions.size(); i3++) {
                            arrayList3.add(strJoin);
                        }
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.j(list.get(0));
                        eVar.k("");
                        eVar.l("https://images.cnblogs.com/cnblogs_com/blogs/815326/galleries/2404886/o_240619005852_v.png");
                        eVar.p("file");
                        eVar.m(TextUtils.join("$$$", xunleiOptions));
                        eVar.n(TextUtils.join("$$$", arrayList3));
                        return com.github.catvod.spider.merge.p026a.a.processVodData(com.github.catvod.spider.merge.p028c.c.m(eVar));
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return "";
                    }
                }

                public String homeContent(boolean z) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        if (TextUtils.isEmpty(X.m().j())) {
                            arrayList.add(new com.github.catvod.spider.merge.p028c.a("0", "还未登录迅雷账号,请前往【配置中心】登录", "1"));
                        } else {
                            arrayList.add(new com.github.catvod.spider.merge.p028c.a("", "我的迅雷云盘", "1"));
                        }
                        return com.github.catvod.spider.merge.p028c.c.p(arrayList, new ArrayList());
                    } catch (Throwable th) {
                        ArrayList arrayList2 = new ArrayList();
                        return com.github.catvod.spider.merge.p028c.c.p(arrayList2, arrayList2);
                    }
                }

                @Override // com.github.catvod.spider.Pan
                public void init(Context context, String str) {
                    try {
                        super.init(context, str);
                    } catch (Throwable th) {
                    }
                }

                @Override // com.github.catvod.spider.Pan
                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                @Override // com.github.catvod.spider.Pan
                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    try {
                        com.github.catvod.spider.merge.p026a.a.V(str2);
                        String str3 = str2.indexOf("+") >= 0 ? h.unpack(str2)[1] : str2;
                        String strLink = link(str3);
                        if (TextUtils.isEmpty(strLink)) {
                            return com.github.catvod.spider.merge.p028c.c.l("获取播放地址失败");
                        }
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.s(strLink);
                        if (h.wasIso(str3) || h.wasIso(str2)) {
                            cVar.hh();
                        }
                        cVar.m19e((Map) X.m().r());
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(cVar.toString());
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return "";
                    }
                }
            }
