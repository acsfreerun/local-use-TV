            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.spider.merge.p026a.h;
            import com.github.catvod.spider.merge.p027b.l;
            import com.github.catvod.spider.merge.p038m.I;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class PanTianyi extends Pan {
                private void collect(String str, List<String[]> list, List<String[]> list2) {
                    JSONObject jSONObjectOptJSONObject;
                    try {
                        Map<String, String> mapHead = head();
                        for (int i = 1; i <= 30; i++) {
                            StringBuilder sb = new StringBuilder("https://cloud.189.cn/api/open/file/listFiles.action");
                            sb.append("?folderId=").append(str);
                            sb.append("&fileType=0&mediaType=0&iconOption=5");
                            sb.append("&orderBy=filename&descending=false");
                            sb.append("&pageNum=").append(i);
                            sb.append("&pageSize=").append(100);
                            String strL = com.github.catvod.spider.merge.p036k.b.l(sb.toString(), mapHead);
                            if (!TextUtils.isEmpty(strL) && (jSONObjectOptJSONObject = new JSONObject(strL).optJSONObject("fileListAO")) != null) {
                                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("folderList");
                                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("fileList");
                                int i2 = 0;
                                for (int i3 = 0; jSONArrayOptJSONArray != null && i3 < jSONArrayOptJSONArray.length(); i3++) {
                                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i3);
                                    if (jSONObjectOptJSONObject2 != null) {
                                        String strOptString = jSONObjectOptJSONObject2.optString("id");
                                        String strOptString2 = jSONObjectOptJSONObject2.optString("name");
                                        if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                                            list.add(new String[]{strOptString2, strOptString, ""});
                                        }
                                        i2++;
                                    }
                                }
                                for (int i4 = 0; jSONArrayOptJSONArray2 != null && i4 < jSONArrayOptJSONArray2.length(); i4++) {
                                    JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i4);
                                    if (jSONObjectOptJSONObject3 != null) {
                                        String strOptString3 = jSONObjectOptJSONObject3.optString("id");
                                        String strOptString4 = jSONObjectOptJSONObject3.optString("name");
                                        if (TextUtils.isEmpty(strOptString3) || TextUtils.isEmpty(strOptString4)) {
                                            i2++;
                                        } else {
                                            if (h.isVideo(strOptString4)) {
                                                list2.add(new String[]{strOptString4, strOptString3, I.e(jSONObjectOptJSONObject3.optDouble("size"))});
                                            }
                                            i2++;
                                        }
                                    }
                                }
                                if (i2 < 100) {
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
                    map.put("Accept", "application/json;charset=UTF-8");
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    try {
                        String strM16k = l.c().m16k();
                        if (!TextUtils.isEmpty(strM16k)) {
                            map.put("Cookie", strM16k);
                        }
                    } catch (Throwable th) {
                    }
                    return map;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    ArrayList arrayList = new ArrayList();
                    try {
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        collect(str, arrayList2, arrayList3);
                        h.sort(arrayList2);
                        h.sort(arrayList3);
                        for (int i = 0; i < arrayList2.size(); i++) {
                            String[] strArr = arrayList2.get(i);
                            com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                            eVar.j(strArr[1]);
                            eVar.k(h.clean(strArr[0]));
                            eVar.l("https://images.cnblogs.com/cnblogs_com/blogs/815326/galleries/2404886/o_240619005852_f.png");
                            eVar.o("");
                            eVar.p("folder");
                            arrayList.add(eVar);
                        }
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            String[] strArr2 = arrayList3.get(i2);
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
                        ArrayList arrayList2 = new ArrayList();
                        if (!TextUtils.isEmpty(str)) {
                            collect(str, arrayList, arrayList2);
                        }
                        h.sort(arrayList2);
                        ArrayList arrayList3 = new ArrayList();
                        for (int i = 0; i < arrayList2.size(); i++) {
                            StringBuilder sbAppend = new StringBuilder().append(h.clean(arrayList2.get(i)[0])).append("$").append(arrayList2.get(i)[1]);
                            sbAppend.append("+");
                            sbAppend.append("");
                            arrayList3.add(sbAppend.toString());
                            if (h.isIso(arrayList2.get(i)[0])) {
                                h.rememberIso(arrayList2.get(i)[1]);
                            }
                        }
                        if (arrayList3.isEmpty() && !TextUtils.isEmpty(str2)) {
                            arrayList3.add(h.clean(TextUtils.isEmpty(str3) ? h.tail(str2) : str3) + "$" + str2);
                        }
                        List<String> tianyiOptions = Config.getTianyiOptions();
                        String strJoin = TextUtils.join("#", arrayList3);
                        ArrayList arrayList4 = new ArrayList();
                        for (int i2 = 0; i2 < tianyiOptions.size(); i2++) {
                            arrayList4.add(strJoin);
                        }
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.j(list.get(0));
                        eVar.k("");
                        eVar.l("https://images.cnblogs.com/cnblogs_com/blogs/815326/galleries/2404886/o_240619005852_v.png");
                        eVar.p("file");
                        eVar.m(TextUtils.join("$$$", tianyiOptions));
                        eVar.n(TextUtils.join("$$$", arrayList4));
                        return com.github.catvod.spider.merge.p026a.a.processVodData(com.github.catvod.spider.merge.p028c.c.m(eVar));
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return "";
                    }
                }

                public String homeContent(boolean z) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        if (TextUtils.isEmpty(l.c().n())) {
                            arrayList.add(new com.github.catvod.spider.merge.p028c.a("0", "还未登录天翼账号,请前往【配置中心】登录", "1"));
                        } else {
                            arrayList.add(new com.github.catvod.spider.merge.p028c.a("-11", "我的天翼云盘", "1"));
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
            }
