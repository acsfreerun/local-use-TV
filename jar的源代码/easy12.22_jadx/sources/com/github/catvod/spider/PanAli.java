            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.spider.merge.p027b.i;
            import com.github.catvod.spider.merge.p029d.g;
            import com.github.catvod.spider.merge.p038m.I;
            import com.google.gson.Gson;
            import com.google.gson.JsonObject;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.List;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class PanAli extends Pan {
                private i i;

                private void b(g gVar, List<com.github.catvod.spider.merge.p028c.e> list, String str, boolean z) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("drive_id", i.d().g().a().a());
                    jsonObject.addProperty("limit", 100);
                    jsonObject.addProperty("parent_file_id", gVar.c());
                    jsonObject.addProperty("order_by", "name_enhanced");
                    jsonObject.addProperty("order_direction", "ASC");
                    jsonObject.addProperty("category", "video");
                    if (str.length() > 0) {
                        jsonObject.addProperty("marker", str);
                    }
                    HashMap map = new HashMap();
                    map.put("Authorization", i.d().g().b().a());
                    String strA = com.github.catvod.spider.merge.p036k.b.f("https://openapi.alipan.com/adrive/v1.0/openFile/list", jsonObject.toString(), map).a();
                    if (strA.contains("AccessTokenExpired") || strA.contains("AccessTokenInvalid") || strA.contains("TokenVerifyFailed")) {
                        i.d().s();
                        b(gVar, list, str, z);
                        return;
                    }
                    g gVar2 = (g) new Gson().fromJson(strA, g.class);
                    for (g gVar3 : gVar2.e()) {
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.j(I.n("", gVar3.c(), ""));
                        eVar.k(Pan.a(gVar3.b()));
                        eVar.l("folder".equals(gVar3.k()) ? "https://images.cnblogs.com/cnblogs_com/blogs/815326/galleries/2404886/o_240619005852_f.png" : "https://images.cnblogs.com/cnblogs_com/blogs/815326/galleries/2404886/o_240619005852_v.png");
                        eVar.o(gVar3.i());
                        eVar.p(gVar3.k());
                        if (!z || "file".equals(gVar3.k())) {
                            list.add(eVar);
                        }
                    }
                    if (gVar2.g().length() > 0) {
                        b(gVar, list, gVar2.g(), z);
                    }
                }

                private void c(String str, String str2, g gVar, List<com.github.catvod.spider.merge.p028c.e> list, String str3, boolean z) {
                    String string;
                    g gVarL = this.i.l(str, gVar, str3);
                    for (g gVar2 : gVarL.e()) {
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.j(I.n(str, gVar2.c(), str2));
                        eVar.k(Pan.a(gVar2.b()));
                        eVar.l("folder".equals(gVar2.k()) ? "https://images.cnblogs.com/cnblogs_com/blogs/815326/galleries/2404886/o_240619005852_f.png" : "https://images.cnblogs.com/cnblogs_com/blogs/815326/galleries/2404886/o_240619005852_v.png");
                        StringBuilder sb = new StringBuilder();
                        sb.append(gVar2.l().split("T")[0]);
                        if ("folder".equals(gVar2.k())) {
                            string = "";
                        } else {
                            StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("|");
                            sbA.append(gVar2.i());
                            string = sbA.toString();
                        }
                        sb.append(string);
                        eVar.o(sb.toString());
                        eVar.p(gVar2.k());
                        if (!z || "file".equals(gVar2.k())) {
                            list.add(eVar);
                        }
                    }
                    if (gVarL.g().length() > 0) {
                        c(str, str2, gVar, list, gVarL.g(), z);
                    }
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        JSONArray jSONArray = new JSONArray(str);
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                            String strOptString = jSONObjectOptJSONObject.optString("shareId");
                            String strOptString2 = jSONObjectOptJSONObject.optString("folder");
                            String strOptString3 = jSONObjectOptJSONObject.optString("sharePwd");
                            if (TextUtils.isEmpty(strOptString)) {
                                b(new g(strOptString2), arrayList, "", false);
                            } else {
                                this.i.v(strOptString, strOptString3);
                                c(strOptString, strOptString3, new g(strOptString2), arrayList, "", false);
                            }
                        }
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.i(1, 1, 0, 0);
                        cVar.w(arrayList);
                        return cVar.toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                @Override // com.github.catvod.spider.Pan
                public String detailContent(List<String> list) {
                    JSONObject jSONObjectOptJSONObject = new JSONArray(list.get(0)).optJSONObject(0);
                    String strOptString = jSONObjectOptJSONObject.optString("shareId");
                    String strOptString2 = jSONObjectOptJSONObject.optString("folder");
                    String strOptString3 = jSONObjectOptJSONObject.optString("sharePwd");
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    eVar.j(list.get(0));
                    eVar.k("");
                    eVar.l("https://inews.gtimg.com/newsapp_bt/0/13263837859/1000");
                    eVar.m(TextUtils.join("$$$", Config.getAliOptions()));
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<com.github.catvod.spider.merge.p028c.e> arrayList3 = new ArrayList();
                    if (TextUtils.isEmpty(strOptString)) {
                        b(new g(this.i.o(strOptString2)), arrayList3, "", true);
                    } else {
                        c(strOptString, strOptString3, new g(this.i.w(strOptString, strOptString2)), arrayList3, "", true);
                    }
                    for (com.github.catvod.spider.merge.p028c.e eVar2 : arrayList3) {
                        arrayList2.add(eVar2.b() + "$" + new JSONArray(eVar2.a()).optJSONObject(0).optString("folder") + "+" + strOptString);
                    }
                    for (int i = 0; i < Config.getAliOptions().size(); i++) {
                        arrayList.add(TextUtils.join("#", arrayList2));
                    }
                    eVar.n(TextUtils.join("$$$", arrayList));
                    return com.github.catvod.spider.merge.p026a.a.processVodData(com.github.catvod.spider.merge.p028c.c.m(eVar));
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    try {
                        JSONArray jSONArray = new JSONArray("[{\"name\":\"我的阿里云盘\",\"folders\":[{\"shareId\":\"\",\"folder\":\"root\"}]}]");
                        com.github.catvod.spider.merge.p029d.b bVarG = this.i.g();
                        if (bVarG == null || TextUtils.isEmpty(bVarG.c().b())) {
                            arrayList.add(new com.github.catvod.spider.merge.p028c.a("0", "还未登录阿里账号,请前往【配置中心】登录", "1"));
                        } else {
                            for (int i = 0; i < jSONArray.length(); i++) {
                                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                                arrayList.add(new com.github.catvod.spider.merge.p028c.a(jSONObjectOptJSONObject.optString("folders"), jSONObjectOptJSONObject.optString("name"), "1"));
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return com.github.catvod.spider.merge.p028c.c.p(arrayList, new ArrayList());
                }

                @Override // com.github.catvod.spider.Pan
                public void init(Context context, String str) {
                    try {
                        this.i = i.d();
                    } catch (Exception unused) {
                    }
                }
            }
