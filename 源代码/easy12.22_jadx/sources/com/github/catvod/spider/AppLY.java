            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.h;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class AppLY extends Spider {
                private String a(String str, Map<String, Object> map) {
                    try {
                        HashMap map2 = new HashMap();
                        map2.put("Content-Type", "application/json;charset=utf-8");
                        map2.put("User-Agent", "okhttp/3.9.1");
                        map2.put("md5", "SkvyrWqK9QHTdCT12Rhxunjx+WwMTe9y4KwgeASFDhbYabRSPskR0Q==");
                        return com.github.catvod.spider.merge.p036k.b.f(str, new JSONObject(map).toString(), map2).a();
                    } catch (Exception unused) {
                        return "";
                    }
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    HashMap mapC = h.c("cur", str2, "free", "0");
                    mapC.put("item", "o5");
                    mapC.put("pageSize", "20");
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str);
                    mapC.put("sect", arrayList);
                    JSONObject jSONObjectOptJSONObject = new JSONObject(a("https://fly.daoran.tv/API_ROP/search/album/list", mapC)).optJSONObject("pb");
                    int iOptInt = jSONObjectOptJSONObject.optInt("totalPage");
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("pageSize");
                    int iOptInt3 = jSONObjectOptJSONObject.optInt("totalCount");
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("dataList");
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.j(jSONObjectOptJSONObject2.optString("code"));
                        eVar.k(jSONObjectOptJSONObject2.optString("name"));
                        StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("https://ottphoto.daoran.tv/HD/");
                        sbA.append(jSONObjectOptJSONObject2.optString("img"));
                        eVar.l(sbA.toString());
                        eVar.o(jSONObjectOptJSONObject2.optString("publishTime"));
                        arrayList2.add(eVar);
                    }
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    cVar.i(Integer.parseInt(str2), iOptInt, iOptInt2, iOptInt3);
                    cVar.w(arrayList2);
                    return cVar.toString();
                }

                public String detailContent(List<String> list) {
                    HashMap map = new HashMap();
                    map.put("albumCode", list.get(0));
                    map.put("cur", "1");
                    map.put("project", "lyhxcx");
                    map.put("pageSize", "2147483647");
                    map.put("selectFlag", "0");
                    map.put("userId", "yszyz");
                    JSONObject jSONObject = new JSONObject(a("https://fly.daoran.tv/API_ROP/album/res/list", map));
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("album");
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    eVar.j(list.get(0));
                    eVar.k(jSONObjectOptJSONObject.optString("name"));
                    eVar.l("https://ottphoto.daoran.tv/HD/" + jSONObjectOptJSONObject.optString("img"));
                    eVar.e(jSONObjectOptJSONObject.optString("sect"));
                    eVar.h(jSONObjectOptJSONObject.optString("des"));
                    eVar.f(jSONObjectOptJSONObject.optString("artistName"));
                    eVar.i(jSONObjectOptJSONObject.optString("vod_director"));
                    eVar.q(jSONObjectOptJSONObject.optString("publishTime"));
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add("在线播放");
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONObject("pb").optJSONArray("dataList");
                    ArrayList arrayList3 = new ArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                        arrayList3.add(jSONObjectOptJSONObject2.optString("name") + "$" + jSONObjectOptJSONObject2.optString("code"));
                    }
                    arrayList.add(TextUtils.join("#", arrayList3));
                    eVar.m(TextUtils.join("$$$", arrayList2));
                    eVar.n(TextUtils.join("$$$", arrayList));
                    return com.github.catvod.spider.merge.p028c.c.m(eVar);
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        HashMap map = new HashMap();
                        map.put("leastNum", "0");
                        map.put("memberId", "yszyz");
                        map.put("project", "lyhxcx");
                        map.put("userId", "yszyz");
                        JSONArray jSONArrayOptJSONArray = new JSONObject(a("https://fly.daoran.tv/API_ROP/page/setinf/get", map)).optJSONArray("sects");
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                            arrayList.add(new com.github.catvod.spider.merge.p028c.a(jSONObjectOptJSONObject.optString("code"), jSONObjectOptJSONObject.optString("name"), null));
                        }
                    } catch (Exception unused) {
                    }
                    return com.github.catvod.spider.merge.p028c.c.p(arrayList, arrayList2);
                }

                public void init(Context context, String str) {
                    super.init(context, str);
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    HashMap mapC = h.c("item", "y9", "nodeCode", "001000");
                    mapC.put("project", "lyhxcx");
                    mapC.put("px", "2");
                    mapC.put("resCode", str2);
                    mapC.put("userId", "92315ec6e58a45ba7f47fd143b3d7956");
                    String strOptString = new JSONObject(a("https://fly.daoran.tv/API_ROP/play/get/playurl", mapC)).optJSONObject("playres").optString("playurl");
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    cVar.k(0);
                    cVar.u(strOptString);
                    return cVar.toString();
                }

                public String searchContent(String str, boolean z) {
                    return super.searchContent(str, z);
                }
            }
