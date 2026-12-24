            package com.github.catvod.spider;

            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.v;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class TingBokan extends Spider {
                public static final String[] a = {"故事会", "儿童文学", "少年读物", "文艺少年", "青春励志", "个人提升", "育儿心经", "心理哲学", "家庭健康", "历史小说", "科技科普", "经典必读", "商业财经", "红色岁月", "音乐戏剧", "社会观察", "相声评书", "国学经典"};
                public static final String[] b = {"1303", "1304", "1305", "1306", "1307", "1308", "1309", "1310", "1311", "1312", "1313", "1314", "1315", "1316", "1317", "1318", "1319", "1320"};

                public final Map<String, String> a() {
                    return v.b("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "1";
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://api.bookan.com.cn/voice/book/list?instance_id=25304&page=" + str2 + "&category_id=" + str + "&num=24", a()));
                        if (jSONObject.optInt("code", -1) != 0) {
                            return com.github.catvod.spider.merge.p028c.c.n(new ArrayList());
                        }
                        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                        JSONArray jSONArray = jSONObject2.getJSONArray("list");
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e(String.valueOf(jSONObject3.optInt("id")) + "@" + jSONObject3.optString("name"), jSONObject3.optString("name"), jSONObject3.optString("cover"), jSONObject3.optJSONObject("extra").optString("author")));
                        }
                        int i2 = Integer.parseInt(str2);
                        int iOptInt = jSONObject2.optInt("last_page", i2);
                        return com.github.catvod.spider.merge.p028c.c.e().i(i2, iOptInt, 24, iOptInt * 24).w(arrayList).toString();
                    } catch (Exception unused) {
                        return com.github.catvod.spider.merge.A.a.b();
                    }
                }

                public String detailContent(List<String> list) throws JSONException {
                    int iOptInt;
                    String[] strArrSplit = list.get(0).split("@");
                    String str = strArrSplit[0];
                    String str2 = strArrSplit[1];
                    StringBuilder sb = new StringBuilder();
                    String str3 = "";
                    int i = 1;
                    do {
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://api.bookan.com.cn/voice/album/units?album_id=" + str + "&page=" + i + "&num=200&order=1", a()));
                        if (jSONObject.optInt("code", -1) != 0) {
                            break;
                        }
                        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                        iOptInt = jSONObject2.optInt("last_page", 1);
                        JSONArray jSONArray = jSONObject2.getJSONArray("list");
                        if (i == 1 && jSONArray.length() > 0) {
                            str3 = "更新于 " + jSONArray.getJSONObject(0).optString("updated_at");
                        }
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
                            if (sb.length() > 0) {
                                sb.append("#");
                            }
                            sb.append(jSONObject3.optString("title"));
                            sb.append("$");
                            sb.append(jSONObject3.optString("file"));
                        }
                        i++;
                    } while (i <= iOptInt);
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e(str, str2, "", str3);
                    eVar.m("博看听书");
                    eVar.n(sb.toString());
                    return com.github.catvod.spider.merge.p028c.c.m(eVar);
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < 11; i++) {
                        arrayList.add(new com.github.catvod.spider.merge.p028c.a(b[i], a[i]));
                    }
                    return com.github.catvod.spider.merge.p028c.c.i(arrayList);
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    return (TextUtils.isEmpty(str2) ? com.github.catvod.spider.merge.p028c.c.e().u("") : com.github.catvod.spider.merge.p028c.c.e().u(str2).e(a())).k(0).toString();
                }

                public String searchContent(String str, boolean z) throws JSONException {
                    String strOptString;
                    ArrayList arrayList;
                    if (TextUtils.isEmpty(str)) {
                        arrayList = new ArrayList();
                    } else {
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://es.bookan.com.cn/api/v3/voice/book?instanceId=25304&keyword=" + URLEncoder.encode(str.trim(), "UTF-8") + "&pageNum=1&limitNum=20", a()));
                        if (jSONObject.optInt("code", -1) == 0) {
                            JSONArray jSONArray = jSONObject.getJSONObject("data").getJSONArray("list");
                            ArrayList arrayList2 = new ArrayList();
                            for (int i = 0; i < jSONArray.length(); i++) {
                                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                                String strValueOf = String.valueOf(jSONObject2.optInt("id"));
                                String strOptString2 = jSONObject2.optString("name");
                                String str2 = strValueOf + "@" + strOptString2;
                                String strOptString3 = jSONObject2.optString("cover");
                                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("extra");
                                if (jSONObjectOptJSONObject != null) {
                                    strOptString = jSONObjectOptJSONObject.optString("author");
                                    if (TextUtils.isEmpty(strOptString)) {
                                        strOptString = jSONObject2.optString("press");
                                    }
                                } else {
                                    strOptString = "";
                                }
                                arrayList2.add(new com.github.catvod.spider.merge.p028c.e(str2, strOptString2, strOptString3, strOptString));
                            }
                            return com.github.catvod.spider.merge.p028c.c.n(arrayList2);
                        }
                        arrayList = new ArrayList();
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }
            }
