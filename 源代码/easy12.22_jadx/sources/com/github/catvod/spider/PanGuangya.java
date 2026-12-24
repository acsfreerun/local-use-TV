            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.spider.merge.p026a.h;
            import com.github.catvod.spider.merge.p027b.G;
            import com.github.catvod.spider.merge.p038m.I;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class PanGuangya extends Pan {
                private static Map auth() {
                    try {
                        return G.r().t();
                    } catch (Throwable th) {
                        return new HashMap();
                    }
                }

                private List<JSONObject> listDir(String str) {
                    JSONArray jSONArrayOptJSONArray;
                    ArrayList arrayList = new ArrayList();
                    try {
                        Map mapAuth = auth();
                        for (int i = 0; i < 40; i++) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("parentId", str);
                            jSONObject.put("page", i);
                            jSONObject.put("pageSize", 50);
                            jSONObject.put("orderBy", 3);
                            jSONObject.put("sortType", 1);
                            JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.h("https://api.guangyapan.com/userres/v1/file/get_file_list", jSONObject.toString(), mapAuth));
                            if (!"success".equalsIgnoreCase(jSONObject2.optString("msg")) || (jSONArrayOptJSONArray = jSONObject2.getJSONObject("data").optJSONArray("list")) == null || jSONArrayOptJSONArray.length() == 0) {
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
                            if (jSONArrayOptJSONArray.length() < 50) {
                                break;
                            }
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    return arrayList;
                }

                private String signedUrl(String str) {
                    try {
                        Map mapAuth = auth();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("fileId", str);
                        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.h("https://api.guangyapan.com/userres/v1/get_res_download_url", jSONObject.toString(), mapAuth));
                        return !"success".equalsIgnoreCase(jSONObject2.optString("msg")) ? "" : jSONObject2.getJSONObject("data").optString("signedURL");
                    } catch (Throwable th) {
                        return "";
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
                            String strOptString = jSONObject.optString("fileId");
                            String strOptString2 = jSONObject.optString("fileName");
                            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                                if (jSONObject.optInt("resType") == 2) {
                                    arrayList2.add(new String[]{strOptString2, strOptString, ""});
                                } else if (h.isVideo(strOptString2)) {
                                    arrayList3.add(new String[]{strOptString2, strOptString, I.e(jSONObject.optDouble("fileSize"))});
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
                                if (jSONObject.optInt("resType") != 2) {
                                    String strOptString = jSONObject.optString("fileId");
                                    String strOptString2 = jSONObject.optString("fileName");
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
                        List<String> guangyaOptions = Config.getGuangyaOptions();
                        String strJoin = TextUtils.join("#", arrayList2);
                        ArrayList arrayList3 = new ArrayList();
                        for (int i3 = 0; i3 < guangyaOptions.size(); i3++) {
                            arrayList3.add(strJoin);
                        }
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.j(list.get(0));
                        eVar.k("");
                        eVar.l("https://images.cnblogs.com/cnblogs_com/blogs/815326/galleries/2404886/o_240619005852_v.png");
                        eVar.p("file");
                        eVar.m(TextUtils.join("$$$", guangyaOptions));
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
                        if (TextUtils.isEmpty(G.r().j())) {
                            arrayList.add(new com.github.catvod.spider.merge.p028c.a("0", "还未登录光鸭账号,请前往【配置中心】登录", "1"));
                        } else {
                            arrayList.add(new com.github.catvod.spider.merge.p028c.a("", "我的光鸭云盘", "1"));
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
                        String strSignedUrl = signedUrl(str3);
                        if (TextUtils.isEmpty(strSignedUrl)) {
                            return com.github.catvod.spider.merge.p028c.c.l("获取播放地址失败");
                        }
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.s(strSignedUrl);
                        if (h.wasIso(str3) || h.wasIso(str2)) {
                            cVar.hh();
                        }
                        cVar.m19e(auth());
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(cVar.toString());
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return "";
                    }
                }
            }
