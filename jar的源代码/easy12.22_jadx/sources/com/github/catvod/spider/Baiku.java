            package com.github.catvod.spider;

            import android.content.Context;
            import com.github.catvod.spider.merge.p038m.l;
            import com.google.gson.JsonElement;
            import com.google.gson.JsonObject;
            import com.google.gson.JsonParser;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.Iterator;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Baiku extends Pan {
                public static String E(String str) {
                    String str2 = "https://api.kuleu.com/api/bddj?text=" + URLEncoder.encode(str);
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    String strL = com.github.catvod.spider.merge.p036k.b.l(str2, map);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = JsonParser.parseString(strL).getAsJsonObject().getAsJsonArray("data").iterator();
                    while (it.hasNext()) {
                        JsonObject asJsonObject = ((JsonElement) it.next()).getAsJsonObject();
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.k(asJsonObject.get("name").getAsString());
                        eVar.j(asJsonObject.get("viewlink").getAsString());
                        eVar.o(asJsonObject.get("addtime").getAsString());
                        eVar.l("https://img.51shazhu.com/autoupload/g1b6f/20260806/V6JN/1200X800/baidu.jpg/webp");
                        arrayList.add(eVar);
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                @Override // com.github.catvod.spider.Pan
                public void init(Context context, String str) {
                    try {
                        super.init(context, str);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                public String searchContent(String str, boolean z) {
                    l.a("searchvodname", str);
                    return E(str);
                }

                public String searchContent(String str, boolean z, String str2) {
                    return E(str);
                }
            }
