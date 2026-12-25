            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import android.util.Base64;
            import com.github.catvod.spider.merge.p026a.h;
            import com.github.catvod.spider.merge.p027b.m;
            import com.github.catvod.spider.merge.p038m.I;
            import java.net.URI;
            import java.nio.charset.StandardCharsets;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Pan123 extends Pan {
                private void collect(String str, List<String[]> list, List<JSONObject> list2) {
                    JSONObject jSONObjectOptJSONObject;
                    JSONArray jSONArrayOptJSONArray;
                    try {
                        Map<String, String> mapHead = head();
                        for (int i = 1; i <= 30; i++) {
                            StringBuilder sb = new StringBuilder("https://www.123pan.cn/b/api/file/list/new");
                            sb.append("?driveId=0&limit=").append(100);
                            sb.append("&next=0&orderBy=file_name&orderDirection=asc");
                            sb.append("&parentFileId=").append(str);
                            sb.append("&trashed=false&SearchData=&Page=").append(i);
                            sb.append("&OnlyLookAbnormalFile=0");
                            String strL = com.github.catvod.spider.merge.p036k.b.l(sb.toString(), mapHead);
                            if (TextUtils.isEmpty(strL)) {
                                return;
                            }
                            JSONObject jSONObject = new JSONObject(strL);
                            if (jSONObject.optInt("code", -1) == 0 && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("InfoList")) != null && jSONArrayOptJSONArray.length() != 0) {
                                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                                    if (jSONObjectOptJSONObject2 != null) {
                                        String strOptString = jSONObjectOptJSONObject2.optString("FileId");
                                        String strOptString2 = jSONObjectOptJSONObject2.optString("FileName");
                                        if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                                            if (jSONObjectOptJSONObject2.optInt("Type") == 1) {
                                                list.add(new String[]{strOptString2, strOptString, ""});
                                            } else if (h.isVideo(strOptString2)) {
                                                list2.add(jSONObjectOptJSONObject2);
                                            }
                                        }
                                    }
                                }
                                if (jSONArrayOptJSONArray.length() < 100) {
                                    return;
                                }
                            }
                            return;
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }

                private static Map<String, String> head() {
                    HashMap map = new HashMap();
                    map.put("referer", "https://yun.123pan.com/");
                    map.put("origin", "https://yun.123pan.com");
                    map.put("platform", "android");
                    map.put("user-agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) openlist-client");
                    map.put("app-version", "3");
                    try {
                        String strJ = m.a().j();
                        if (!TextUtils.isEmpty(strJ)) {
                            map.put("Authorization", "Bearer " + strJ);
                        }
                    } catch (Throwable th) {
                    }
                    return map;
                }

                private static String pick(JSONObject jSONObject, String... strArr) {
                    for (String str : strArr) {
                        String strOptString = jSONObject.optString(str, "");
                        if (!TextUtils.isEmpty(strOptString)) {
                            return strOptString;
                        }
                    }
                    return "";
                }

                private static String play(JSONObject jSONObject) {
                    String strOptString = jSONObject.optString("FileName");
                    return h.clean(strOptString) + "$" + pick(jSONObject, "FileId", "fileId") + "+" + strOptString + "+" + pick(jSONObject, "Etag", "etag", "ETag") + "+" + pick(jSONObject, "S3KeyFlag", "S3keyFlag", "s3KeyFlag", "s3keyFlag") + "+" + size(jSONObject) + "+" + h.pad(pick(jSONObject, "DownloadUrl", "downloadUrl"));
                }

                private static String size(JSONObject jSONObject) {
                    long jOptLong = jSONObject.optLong("Size", 0L);
                    if (jOptLong <= 0) {
                        jOptLong = jSONObject.optLong("size", 0L);
                    }
                    return String.valueOf(jOptLong);
                }

                private static String vid(String str, String str2) {
                    return h.join(new String[]{str, str2});
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    ArrayList arrayList = new ArrayList();
                    try {
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        collect(str, arrayList2, arrayList3);
                        h.sort(arrayList2);
                        ArrayList arrayList4 = new ArrayList();
                        for (int i = 0; i < arrayList3.size(); i++) {
                            JSONObject jSONObject = arrayList3.get(i);
                            String strOptString = jSONObject.optString("FileName");
                            arrayList4.add(new String[]{strOptString, vid(strOptString, str), I.e(jSONObject.optDouble("Size"))});
                        }
                        h.sort(arrayList4);
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            String[] strArr = arrayList2.get(i2);
                            com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                            eVar.j(strArr[1]);
                            eVar.k(h.clean(strArr[0]));
                            eVar.l("https://images.cnblogs.com/cnblogs_com/blogs/815326/galleries/2404886/o_240619005852_f.png");
                            eVar.o("");
                            eVar.p("folder");
                            arrayList.add(eVar);
                        }
                        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                            String[] strArr2 = (String[]) arrayList4.get(i3);
                            com.github.catvod.spider.merge.p028c.e eVar2 = new com.github.catvod.spider.merge.p028c.e();
                            eVar2.j(strArr2[1]);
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
                        String str = list.get(0);
                        String[] strArrSplit = h.split(str, 2);
                        String str2 = strArrSplit[0];
                        String strSubstring = strArrSplit[1];
                        int iLastIndexOf = strSubstring.lastIndexOf("+");
                        if (iLastIndexOf >= 0) {
                            strSubstring = strSubstring.substring(iLastIndexOf + "+".length());
                        }
                        ArrayList arrayList = new ArrayList();
                        if (!TextUtils.isEmpty(strSubstring)) {
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = new ArrayList();
                            collect(strSubstring, arrayList2, arrayList3);
                            for (int i = 0; i < arrayList3.size(); i++) {
                                JSONObject jSONObject = arrayList3.get(i);
                                arrayList.add(new String[]{jSONObject.optString("FileName"), play(jSONObject)});
                            }
                            h.sort(arrayList);
                        }
                        ArrayList arrayList4 = new ArrayList();
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            arrayList4.add(((String[]) arrayList.get(i2))[1]);
                            if (h.isIso(((String[]) arrayList.get(i2))[0])) {
                                h.rememberIso(h.addrOf(((String[]) arrayList.get(i2))[1]));
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            return com.github.catvod.spider.merge.p028c.c.l("目录内没有可播放的视频");
                        }
                        List<String> list2 = Config.get123Options();
                        String strJoin = TextUtils.join("#", arrayList4);
                        ArrayList arrayList5 = new ArrayList();
                        for (int i3 = 0; i3 < list2.size(); i3++) {
                            arrayList5.add(strJoin);
                        }
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.j(str);
                        eVar.k("");
                        eVar.l("https://images.cnblogs.com/cnblogs_com/blogs/815326/galleries/2404886/o_240619005852_v.png");
                        eVar.p("file");
                        eVar.m(TextUtils.join("$$$", list2));
                        eVar.n(TextUtils.join("$$$", arrayList5));
                        return com.github.catvod.spider.merge.p026a.a.processVodData(com.github.catvod.spider.merge.p028c.c.m(eVar));
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return "";
                    }
                }

                public String homeContent(boolean z) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        if (TextUtils.isEmpty(m.a().j())) {
                            arrayList.add(new com.github.catvod.spider.merge.p028c.a("0", "还未登录123账号,请前往【配置中心】登录", "1"));
                        } else {
                            arrayList.add(new com.github.catvod.spider.merge.p028c.a("0", "我的123云盘", "1"));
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
                public String playerContent$EasyParse(String str, String str2, List list) {
                    try {
                        com.github.catvod.spider.merge.p026a.a.V(str2);
                        String[] strArrSplit = str2.split("\\+", -1);
                        if (strArrSplit.length < 6) {
                            return "";
                        }
                        String str3 = strArrSplit[0];
                        String str4 = strArrSplit[1];
                        String str5 = strArrSplit[2];
                        String str6 = strArrSplit[3];
                        String str7 = strArrSplit[4];
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("FileID", str3);
                        jSONObject.put("FileName", str4);
                        jSONObject.put("Etag", str5);
                        jSONObject.put("S3KeyFlag", str6);
                        jSONObject.put("Size", str7);
                        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://yun.123pan.com/api/file/download_info", jSONObject.toString(), head()).a());
                        if (jSONObject2.getInt("code") != 0) {
                            return "";
                        }
                        String string = jSONObject2.getJSONObject("data").getString("DownloadUrl");
                        if (!TextUtils.isEmpty(string) && !string.contains("filename")) {
                            String query = new URI(string).getQuery();
                            if (!TextUtils.isEmpty(query)) {
                                String[] strArrSplit2 = query.split("=", 2);
                                if (strArrSplit2.length >= 2) {
                                    String strSubstring = strArrSplit2[1];
                                    int iIndexOf = strSubstring.indexOf(38);
                                    if (iIndexOf >= 0) {
                                        strSubstring = strSubstring.substring(0, iIndexOf);
                                    }
                                    string = new String(Base64.decode(strSubstring, 0), StandardCharsets.UTF_8);
                                }
                            }
                        }
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.u(string);
                        cVar.h();
                        cVar.e(head());
                        return com.github.catvod.spider.merge.p026a.a.addDanmaku(cVar.toString());
                    } catch (Throwable unused) {
                        return "";
                    }
                }
            }
