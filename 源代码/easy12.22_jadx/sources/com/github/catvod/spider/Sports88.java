            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import android.util.Base64;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.FM.A.l;
            import com.github.catvod.spider.merge.FM.K.m;
            import com.github.catvod.spider.merge.FM.L.P;
            import com.github.catvod.spider.merge.FM.M.C0164g;
            import com.github.catvod.spider.merge.FM.p002b.v;
            import com.github.catvod.spider.merge.FM.p003c.g;
            import com.github.catvod.spider.merge.FM.p003c.j;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Sports88 extends Spider {
                private static String a = "http://www.88kanqiu.la";

                private Map<String, String> a() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    return map;
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    if (map.get("cateId") != null) {
                        str = map.get("cateId");
                    }
                    C0164g c0164gO0 = l.g(com.github.catvod.spider.merge.FM.p013m.c.n(v.b(new StringBuilder(), a, (str == null || str.isEmpty()) ? "" : String.format("/match/%s/live", str)), a())).o0(".list-group-item");
                    ArrayList arrayList = new ArrayList();
                    for (m mVar : c0164gO0) {
                        String str3 = a + mVar.o0(".btn.btn-primary").a("href").replace("play", "source");
                        String strI = mVar.o0(".row.d-none").i();
                        if (strI.isEmpty()) {
                            strI = mVar.v0();
                        }
                        String strA = mVar.o0(".col-xs-1").d(0).h("img").a("src");
                        if (strA.isEmpty()) {
                            strA = "https://pic.imgdb.cn/item/657673d6c458853aeff94ab9.jpg";
                        }
                        if (!strA.startsWith("http")) {
                            strA = v.b(new StringBuilder(), a, strA);
                        }
                        com.github.catvod.spider.merge.FM.p014n.b.a(str3, strI, strA, mVar.o0(".btn.btn-primary").i(), arrayList);
                    }
                    g gVar = new g();
                    gVar.k(1, 1, 0, c0164gO0.size());
                    gVar.z(arrayList);
                    return gVar.toString();
                }

                public String detailContent(List<String> list) throws JSONException {
                    if (list.get(0).equals(a)) {
                        return g.c("比赛尚未开始");
                    }
                    String strSubstring = new JSONObject(com.github.catvod.spider.merge.FM.p013m.c.n(list.get(0), a())).optString("data").substring(6);
                    JSONArray jSONArray = new JSONObject(new String(Base64.decode(strSubstring.substring(0, strSubstring.length() + (-2)), 0))).getJSONArray("links");
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        String strOptString = jSONObject.optString("name");
                        String strReplace = jSONObject.optString("url").replace("#", "***");
                        StringBuilder sbB = P.b(strOptString);
                        sbB.append("$");
                        sbB.append(strReplace);
                        arrayList.add(sbB.toString());
                    }
                    j jVar = new j();
                    jVar.g(list.get(0));
                    jVar.j("Qile");
                    jVar.k(TextUtils.join("#", arrayList));
                    return g.p(jVar);
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    List listAsList = Arrays.asList("", "4", "23", "21");
                    List listAsList2 = Arrays.asList("全部直播", "篮球直播", "足球直播", "其他直播");
                    for (int i = 0; i < listAsList.size(); i++) {
                        arrayList.add(new com.github.catvod.spider.merge.FM.p003c.a((String) listAsList.get(i), (String) listAsList2.get(i)));
                    }
                    return g.v(arrayList, new JSONObject("{\"1\": [{\"key\": \"cateId\", \"name\": \"类型\", \"value\": [{\"n\": \"NBA\", \"v\": \"1\"}, {\"n\": \"CBA\", \"v\": \"2\"}, {\"n\": \"篮球综合\", \"v\": \"4\"}, {\"n\": \"纬来体育\", \"v\": \"21\"}]}],\"8\": [{\"key\": \"cateId\", \"name\": \"类型\", \"value\": [{\"n\": \"英超\", \"v\": \"8\"}, {\"n\": \"西甲\", \"v\": \"9\"}, {\"n\": \"意甲\", \"v\": \"10\"}, {\"n\": \"欧冠\", \"v\": \"12\"}, {\"n\": \"欧联\", \"v\": \"13\"}, {\"n\": \"德甲\", \"v\": \"14\"}, {\"n\": \"法甲\", \"v\": \"15\"}, {\"n\": \"欧国联\", \"v\": \"16\"}, {\"n\": \"足总杯\", \"v\": \"27\"}, {\"n\": \"国王杯\", \"v\": \"33\"}, {\"n\": \"中超\", \"v\": \"7\"}, {\"n\": \"亚冠\", \"v\": \"11\"}, {\"n\": \"足球综合\", \"v\": \"23\"}, {\"n\": \"欧协联\", \"v\": \"28\"}, {\"n\": \"美职联\", \"v\": \"26\"}]}], \"29\": [{\"key\": \"cateId\", \"name\": \"类型\", \"value\": [{\"n\": \"网球\", \"v\": \"29\"}, {\"n\": \"斯洛克\", \"v\": \"30\"}, {\"n\": \"MLB\", \"v\": \"38\"}, {\"n\": \"UFC\", \"v\": \"32\"}, {\"n\": \"NFL\", \"v\": \"25\"}, {\"n\": \"CCTV5\", \"v\": \"18\"}]}]}"));
                }

                public void init(Context context, String str) {
                    if (str.isEmpty()) {
                        return;
                    }
                    a = str;
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    g gVar = new g();
                    gVar.x(str2.replace("***", "#"));
                    gVar.l();
                    gVar.f(a());
                    return gVar.toString();
                }
            }
