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
            public class KuLe extends Pan {
                public static String E(String str) {
                    String str2 = "https://api.kuleu.com/api/action?text=" + URLEncoder.encode(str);
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    String strL = com.github.catvod.spider.merge.p036k.b.l(str2, map);
                    ArrayList arrayList = new ArrayList();
                    JsonObject asJsonObject = JsonParser.parseString(strL).getAsJsonObject();
                    if (asJsonObject.get("code").getAsInt() != 200) {
                        return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                    }
                    Iterator it = asJsonObject.getAsJsonArray("data").iterator();
                    while (it.hasNext()) {
                        JsonObject asJsonObject2 = ((JsonElement) it.next()).getAsJsonObject();
                        String asString = asJsonObject2.get("name").getAsString();
                        String asString2 = asJsonObject2.get("viewlink").getAsString();
                        String asString3 = asJsonObject2.get("addtime").getAsString();
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.k(asString);
                        eVar.o(asString3);
                        eVar.j(asString2);
                        eVar.l("https://img.51shazhu.com/autoupload/g1b6f/20260807/bsds/1200X800/quark.jpg/webp");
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
