            package com.github.catvod.spider.merge.p027b;

            import android.text.TextUtils;
            import android.util.Base64;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.debug.MainActivity;
            import com.github.catvod.spider.Config;
            import com.github.catvod.spider.Init;
            import com.github.catvod.spider.merge.p029d.c;
            import com.github.catvod.spider.merge.p029d.e;
            import com.github.catvod.spider.merge.p029d.f;
            import com.github.catvod.spider.merge.p029d.g;
            import com.github.catvod.spider.merge.p029d.h;
            import com.github.catvod.spider.merge.p029d.j;
            import com.github.catvod.spider.merge.p029d.k;
            import com.github.catvod.spider.merge.p036k.b;
            import com.github.catvod.spider.merge.p036k.d;
            import com.github.catvod.spider.merge.p038m.I;
            import com.github.catvod.spider.merge.p038m.l;
            import com.google.gson.Gson;
            import com.google.gson.JsonArray;
            import com.google.gson.JsonObject;
            import com.google.protobuf.DescriptorProtos;
            import java.io.BufferedReader;
            import java.io.File;
            import java.io.FileInputStream;
            import java.io.FileOutputStream;
            import java.io.InputStreamReader;
            import java.io.OutputStreamWriter;
            import java.util.ArrayList;
            import java.util.Collections;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class i {
                private final ArrayList a = new ArrayList();
                private k b;

                private static class a {
                    static volatile i a = new i();
                }

                i() {
                }

                public static void a(i iVar) {
                    JSONObject jSONObjectOptJSONObject;
                    iVar.getClass();
                    for (String str : new ArrayList(iVar.a)) {
                        String strA = iVar.g().a().a();
                        JsonObject jsonObject = new JsonObject();
                        JsonArray jsonArray = new JsonArray();
                        JsonObject jsonObject2 = new JsonObject();
                        JsonObject jsonObject3 = new JsonObject();
                        jsonObject3.addProperty("drive_id", strA);
                        jsonObject3.addProperty("file_id", str);
                        jsonObject2.add("body", jsonObject3);
                        JsonObject jsonObject4 = new JsonObject();
                        jsonObject4.addProperty("Content-Type", "application/json");
                        jsonObject2.add("headers", jsonObject4);
                        jsonObject2.addProperty("id", str);
                        jsonObject2.addProperty("method", "POST");
                        jsonObject2.addProperty("url", "/file/delete");
                        jsonArray.add(jsonObject2);
                        jsonObject.add("requests", jsonArray);
                        jsonObject.addProperty("resource", "file");
                        HashMap<String, String> mapE = iVar.e();
                        mapE.put("authorization", iVar.g().c().a());
                        mapE.put("Referer", "https://www.aliyundrive.com/");
                        mapE.put("Content-Type", "application/json");
                        JSONArray jSONArrayOptJSONArray = new JSONObject(b.f("https://api.aliyundrive.com/adrive/v2/batch", jsonObject.toString(), mapE).a()).optJSONArray("responses");
                        boolean z = false;
                        if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null && jSONObjectOptJSONObject.optInt("status") == 204) {
                            z = true;
                        }
                        if (z) {
                            iVar.a.remove(str);
                        }
                    }
                }

                private String b(String str, String str2, boolean z) {
                    try {
                        if (!str.startsWith("https")) {
                            str = "https://api.aliyundrive.com/" + str;
                        }
                        HashMap<String, String> mapE = e();
                        mapE.put("X-Canary", "client=Android,app=adrive,version=v4.3.1");
                        k kVar = this.b;
                        if (!(kVar == null)) {
                            mapE.put("x-share-token", kVar.c());
                        }
                        if (g().c().d()) {
                            mapE.put("authorization", g().c().a());
                        }
                        d dVarF = b.f(str, str2, mapE);
                        if (z && dVarF.b() == 401 && s()) {
                            return b(str, str2, false);
                        }
                        return (z && dVarF.b() == 429) ? b(str, str2, false) : dVarF.a();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                private String c(String str, String str2) {
                    if (TextUtils.isEmpty(g().a().a())) {
                        i();
                        return "";
                    }
                    j.a aVarA = ((j) new Gson().fromJson(b("adrive/v2/batch", String.format("{\"requests\":[{\"body\":{\"file_id\":\"%s\",\"share_id\":\"%s\",\"auto_rename\":true,\"to_parent_file_id\":\"root\",\"to_drive_id\":\"%s\"},\"headers\":{\"Content-Type\":\"application/json\"},\"id\":\"0\",\"method\":\"POST\",\"url\":\"/file/copy\"}],\"resource\":\"file\"}", str2, str, g().a().a()), true), j.class)).b().a();
                    String strA = aVarA.a();
                    if (!TextUtils.isEmpty(strA)) {
                        return strA;
                    }
                    if (!aVarA.b().contains("limit")) {
                        return "";
                    }
                    I.i("云盘容量不足,转存失败,请清理云盘后再试试");
                    return "";
                }

                public static i d() {
                    return a.a;
                }

                private void n(String str, g gVar, List<g> list, String str2) {
                    ArrayList arrayList = new ArrayList();
                    g gVarL = l(str, gVar, str2);
                    for (g gVar2 : gVarL.e()) {
                        if (gVar2.k().equals("folder")) {
                            arrayList.add(gVar2);
                        } else if (gVar2.a().equals("video") || gVar2.a().equals("audio")) {
                            if (gVar2.d().doubleValue() >= 5242880.0d) {
                                gVar2.m(gVar.f());
                                list.add(gVar2);
                            }
                        }
                    }
                    if (gVarL.g().length() > 0) {
                        n(str, gVar, list, gVarL.g());
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        m(str, (g) it.next(), list);
                    }
                }

                private String q(String str, JsonObject jsonObject) {
                    if (!str.startsWith("https")) {
                        str = com.github.catvod.spider.merge.A.b.a("https://api.aliyundrive.com/", str);
                    }
                    return b.f(str, jsonObject.toString(), e()).a();
                }

                private boolean q(String str) {
                    if (!str.contains("Too Many Requests")) {
                        return false;
                    }
                    I.i("授权频率超过限定数,请稍候再试!");
                    g().f(h.d(""));
                    return true;
                }

                private String r(String str, JsonObject jsonObject, k kVar, Boolean bool) {
                    if (!str.startsWith("https")) {
                        str = com.github.catvod.spider.merge.A.b.a("https://api.aliyundrive.com/", str);
                    }
                    HashMap<String, String> mapE = e();
                    mapE.put("x-share-token", kVar.c());
                    mapE.put("X-Canary", "client=Android,app=adrive,version=v4.3.1");
                    d dVarF = b.f(str, jsonObject.toString(), mapE);
                    return (bool.booleanValue() && dVarF.b() == 429) ? r(str, jsonObject, kVar, Boolean.FALSE) : dVarF.a();
                }

                public final HashMap<String, String> e() {
                    return h.c("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36", "Referer", "https://www.aliyundrive.com/");
                }

                public final File f() {
                    return com.github.catvod.spider.merge.p038m.k.b("/aliyun.txt");
                }

                public final com.github.catvod.spider.merge.p029d.b g() {
                    com.github.catvod.spider.merge.p029d.b bVar = (com.github.catvod.spider.merge.p029d.b) new Gson().fromJson(com.github.catvod.spider.merge.p038m.k.a(f()), com.github.catvod.spider.merge.p029d.b.class);
                    return bVar == null ? new com.github.catvod.spider.merge.p029d.b() : bVar;
                }

                public final String h(String str, String str2) {
                    final int i = 0;
                    try {
                        try {
                            if (!TextUtils.isEmpty(str)) {
                                u(str);
                                str2 = c(str, str2);
                                this.a.add(0, str2);
                            }
                            JsonObject jsonObject = new JsonObject();
                            jsonObject.addProperty("file_id", str2);
                            jsonObject.addProperty("expire_sec", Integer.valueOf(DescriptorProtos.Edition.EDITION_LEGACY_VALUE));
                            jsonObject.addProperty("drive_id", g().a().a());
                            HashMap<String, String> mapE = e();
                            mapE.put("authorization", g().c().a());
                            mapE.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                            mapE.put("Referer", "https://www.aliyundrive.com/");
                            mapE.put("Content-Type", "application/json; charset=utf-8");
                            String strA = b.f("https://bj29.api.aliyunpds.com/v2/file/get_download_url", jsonObject.toString(), mapE).a();
                            SpiderDebug.log("json:" + strA);
                            if (!strA.contains("AccessTokenExpired") && !strA.contains("TokenVerifyFailed") && !strA.contains("AccessTokenInvalid")) {
                                String strA2 = ((e) new Gson().fromJson(strA, e.class)).a();
                                if (!TextUtils.isEmpty(str)) {
                                    Init.execute(new RunnableC0293g(this, 0));
                                }
                                return strA2;
                            }
                            String strH = p() ? h(str, str2) : "";
                            if (!TextUtils.isEmpty(str)) {
                                Init.execute(new c(this));
                            }
                            return strH;
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (!TextUtils.isEmpty(str)) {
                                Init.execute(new d(this, 0));
                            }
                            return "";
                        }
                    } catch (Throwable th) {
                        if (!TextUtils.isEmpty(str)) {
                            Init.execute(new Runnable() { // from class: com.github.catvod.spider.merge.b.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (i) {
                                        case 0:
                                            i.a((i) this);
                                            break;
                                        default:
                                            ((MainActivity) this).i();
                                            break;
                                    }
                                }
                            });
                        }
                        throw th;
                    }
                }

                public final boolean i() {
                    HashMap<String, String> mapE = e();
                    mapE.put("authorization", g().c().a());
                    mapE.put("X-Canary", "client=Android,app=adrive,version=v4.3.1");
                    f fVar = (f) new Gson().fromJson(b.f("https://user.aliyundrive.com/v2/user/get", "{}", mapE).a(), f.class);
                    if (fVar == null) {
                        fVar = new f();
                    }
                    if (fVar.a().isEmpty()) {
                        return false;
                    }
                    g().e(fVar);
                    return true;
                }

                public final List j(String str, String str2) {
                    List arrayList = new ArrayList();
                    final int i = 0;
                    try {
                        try {
                            if (!TextUtils.isEmpty(str)) {
                                u(str);
                                str2 = c(str, str2);
                                this.a.add(0, str2);
                            }
                            JsonObject jsonObject = new JsonObject();
                            jsonObject.addProperty("file_id", str2);
                            jsonObject.addProperty("category", "live_transcoding");
                            jsonObject.addProperty("drive_id", g().a().a());
                            HashMap<String, String> mapE = e();
                            mapE.put("authorization", g().b().a());
                            mapE.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                            mapE.put("Referer", "https://www.aliyundrive.com/");
                            mapE.put("Content-Type", "application/json; charset=utf-8");
                            String strA = b.f("https://open.aliyundrive.com/adrive/v1.0/openFile/getVideoPreviewPlayInfo", jsonObject.toString(), mapE).a();
                            if (!strA.contains("AccessTokenExpired") && !strA.contains("TokenVerifyFailed") && !strA.contains("AccessTokenInvalid")) {
                                List<com.github.catvod.spider.merge.d.i.b> listA = ((com.github.catvod.spider.merge.p029d.i) new Gson().fromJson(strA, com.github.catvod.spider.merge.p029d.i.class)).a().a();
                                ArrayList arrayList2 = new ArrayList();
                                for (int size = listA.size() - 1; size >= 0; size--) {
                                    if (!TextUtils.isEmpty(listA.get(size).b())) {
                                        arrayList2.add(listA.get(size).a());
                                        arrayList2.add(listA.get(size).b());
                                    }
                                }
                                ArrayList arrayList3 = new ArrayList();
                                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                    arrayList3.add((String) arrayList2.get(i2));
                                }
                                if (!TextUtils.isEmpty(str)) {
                                    Init.execute(new Runnable() { // from class: com.github.catvod.spider.merge.b.f
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i) {
                                                case 0:
                                                    i.a((i) this);
                                                    break;
                                                case 1:
                                                    com.github.catvod.spider.merge.p029d.b bVar = (com.github.catvod.spider.merge.p029d.b) this;
                                                    bVar.getClass();
                                                    com.github.catvod.spider.merge.p038m.k.c(com.github.catvod.spider.merge.p038m.k.b("/aliyun.txt"), bVar.toString());
                                                    break;
                                            }
                                        }
                                    });
                                }
                                return arrayList3;
                            }
                            if (p()) {
                                arrayList = j(str, str2);
                            }
                            if (!TextUtils.isEmpty(str)) {
                                Init.execute(new Runnable() { // from class: com.github.catvod.spider.merge.b.e
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (i) {
                                            case 0:
                                                i.a((i) this);
                                                break;
                                            default:
                                                ((MainActivity) this).getClass();
                                                try {
                                                    MainActivity.q(Init.getConfigActivity());
                                                } catch (Exception e) {
                                                    e.printStackTrace();
                                                    return;
                                                }
                                                break;
                                        }
                                    }
                                });
                            }
                            return arrayList;
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (!TextUtils.isEmpty(str)) {
                                Init.execute(new Runnable() { // from class: com.github.catvod.spider.merge.b.b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (i) {
                                            case 0:
                                                i.a((i) this);
                                                break;
                                            default:
                                                ((MainActivity) this).n();
                                                break;
                                        }
                                    }
                                });
                            }
                            return arrayList;
                        }
                    } catch (Throwable th) {
                        if (!TextUtils.isEmpty(str)) {
                            Init.execute(new c(this));
                        }
                        throw th;
                    }
                }

                public final com.github.catvod.spider.merge.p028c.e k(String str, String str2) {
                    u(str);
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("share_id", str);
                    k kVarD = k.d(q("adrive/v3/share_link/get_share_by_anonymous", jsonObject));
                    ArrayList<g> arrayList = new ArrayList();
                    n(str, new g(TextUtils.isEmpty(str2) ? "root" : str2), arrayList, "");
                    Collections.sort(arrayList);
                    List<String> aliOptions = Config.getAliOptions();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (g gVar : arrayList) {
                        arrayList2.add(gVar.b() + "$" + (gVar.b() + "__" + gVar.c()) + "+" + str);
                    }
                    if (arrayList2.isEmpty()) {
                        return new com.github.catvod.spider.merge.p028c.e();
                    }
                    for (int i = 0; i < aliOptions.size(); i++) {
                        arrayList3.add(TextUtils.join("#", arrayList2));
                    }
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    eVar.j(str);
                    eVar.h(str + "/" + str2);
                    eVar.l("https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/8Yr6/1200X800/aliyun.jpg/webp");
                    eVar.k(kVarD.b());
                    eVar.n(TextUtils.join("$$$", arrayList3));
                    eVar.m(TextUtils.join("$$$", aliOptions));
                    return eVar;
                }

                public final g l(String str, g gVar, String str2) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("limit", 200);
                    jsonObject.addProperty("share_id", str);
                    jsonObject.addProperty("parent_file_id", gVar.c());
                    jsonObject.addProperty("order_by", "name");
                    jsonObject.addProperty("order_direction", "ASC");
                    if (str2.length() > 0) {
                        jsonObject.addProperty("marker", str2);
                    }
                    return (g) new Gson().fromJson(r("adrive/v3/file/list", jsonObject, this.b, Boolean.TRUE), g.class);
                }

                public final void m(String str, g gVar, List<g> list) {
                    n(str, gVar, list, "");
                }

                public final String o(String str) {
                    try {
                        String strA = g().a().a();
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("drive_id", strA);
                        jsonObject.addProperty("file_id", str);
                        HashMap map = new HashMap();
                        map.put("Authorization", g().c().a());
                        String strA2 = b.f("https://api.aliyundrive.com/adrive/v1/file/get_path", jsonObject.toString(), map).a();
                        if (!strA2.contains("AccessTokenExpired") && !strA2.contains("TokenVerifyFailed") && !strA2.contains("AccessTokenInvalid")) {
                            return new JSONObject(strA2).getJSONArray("items").getJSONObject(0).optString("parent_file_id");
                        }
                        return t() ? o(str) : "";
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                public final boolean p() {
                    String strB = g().b().b();
                    if (!strB.isEmpty()) {
                        try {
                            HashMap map = new HashMap();
                            map.put("Cookie", "driver_txt=alicloud_go; server_use=true");
                            String strL = b.l("https://api.oplist.org/alicloud/renewapi?client_uid=&client_key=&driver_txt=alicloud_go&server_use=true&refresh_ui=" + strB, map);
                            if (q(strL)) {
                                return true;
                            }
                            h hVarD = h.d(strL);
                            if (hVarD.d()) {
                                g().f(hVarD);
                            }
                            return true;
                        } catch (Exception e) {
                            return false;
                        }
                    }
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("authorize", 1);
                    jsonObject.addProperty("scope", "user:base,file:all:read,file:all:write");
                    try {
                        String str = "https://api.oplist.org/alicloud/callback?code=" + ((c) new Gson().fromJson(b("https://open.aliyundrive.com/oauth/users/authorize?client_id=c78079b71f42427b8c899f81fbe36961&redirect_uri=https%3A%2F%2Fapi.oplist.org%2Falicloud%2Fcallback&scope=user:base,file:all:read,file:all:write&response_type=code", jsonObject.toString(), true), c.class)).a();
                        HashMap map2 = new HashMap();
                        map2.put("Cookie", "driver_txt=alicloud_go; server_use=true");
                        String str2 = new String(Base64.decode(b.b(str, map2).split("#")[1], 2));
                        if (q(str2)) {
                            return true;
                        }
                        h hVarD2 = h.d(str2);
                        if (hVarD2.d()) {
                            g().f(hVarD2);
                        }
                        return true;
                    } catch (Exception e2) {
                        return false;
                    }
                }

                public String q(String[] strArr, String str) {
                    String str2;
                    if (!g().c().d()) {
                        I.i("还未登录阿里账号,请前往【配置中心】登录");
                        return com.github.catvod.spider.merge.p028c.c.l("还未登录阿里账号,请前往【配置中心】登录");
                    }
                    String str3 = strArr[0];
                    String str4 = strArr.length > 1 ? strArr[1] : "";
                    if (str3.contains("__")) {
                        String[] strArrSplit = str3.split("__");
                        l.c("danmuvodindex", strArrSplit[0]);
                        str2 = strArrSplit[1];
                    } else {
                        str2 = str3;
                    }
                    if (str.split("#")[0].contains("原画")) {
                        return new com.github.catvod.spider.merge.p028c.c().u(com.github.catvod.spider.merge.F.a.a("ali", str4, str2, "")).h().e((Map<String, String>) e()).toString();
                    }
                    return new com.github.catvod.spider.merge.p028c.c().v(j(str4, str2)).g().e((Map<String, String>) e()).toString();
                }

                public final boolean s() {
                    String strC = g().c().c();
                    if (TextUtils.isEmpty(strC)) {
                        return false;
                    }
                    return t(strC);
                }

                public final boolean t() {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("refresh_token", g().c().c());
                    jsonObject.addProperty("grant_type", "refresh_token");
                    com.github.catvod.spider.merge.p029d.l lVar = (com.github.catvod.spider.merge.p029d.l) new Gson().fromJson(q("https://auth.aliyundrive.com/v2/account/token", jsonObject), com.github.catvod.spider.merge.p029d.l.class);
                    if (lVar == null) {
                        lVar = new com.github.catvod.spider.merge.p029d.l();
                    }
                    if (!lVar.d()) {
                        return false;
                    }
                    g().g(lVar);
                    return true;
                }

                public final boolean t(String str) {
                    JsonObject jsonObject = new JsonObject();
                    if (str.startsWith("http")) {
                        str = b.l(str, null).trim();
                    }
                    jsonObject.addProperty("refresh_token", str);
                    jsonObject.addProperty("grant_type", "refresh_token");
                    com.github.catvod.spider.merge.p029d.l lVar = (com.github.catvod.spider.merge.p029d.l) new Gson().fromJson(q("https://auth.aliyundrive.com/v2/account/token", jsonObject), com.github.catvod.spider.merge.p029d.l.class);
                    if (lVar == null) {
                        lVar = new com.github.catvod.spider.merge.p029d.l();
                    }
                    if (!lVar.d()) {
                        return false;
                    }
                    g().g(lVar);
                    p();
                    i();
                    com.github.catvod.spider.merge.p029d.b bVarG = g();
                    return bVarG.c().d() && bVarG.b().d() && !bVarG.a().a().isEmpty();
                }

                public final void u(String str) {
                    k kVar = this.b;
                    if (kVar == null || !kVar.a(str)) {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("share_id", str);
                        jsonObject.addProperty("share_pwd", "");
                        k kVarD = k.d(q("v2/share_link/get_share_token", jsonObject));
                        kVarD.e(str);
                        kVarD.f();
                        this.b = kVarD;
                    }
                }

                public final void v(String str, String str2) {
                    k kVar = this.b;
                    if (kVar == null || !kVar.a(str)) {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("share_id", str);
                        jsonObject.addProperty("share_pwd", str2);
                        k kVarD = k.d(q("v2/share_link/get_share_token", jsonObject));
                        kVarD.e(str);
                        kVarD.f();
                        this.b = kVarD;
                    }
                }

                public final String w(String str, String str2) {
                    try {
                        u(str);
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("drive_id", "");
                        jsonObject.addProperty("share_id", str);
                        jsonObject.addProperty("file_id", str2);
                        jsonObject.addProperty("fields", "*");
                        return new JSONObject(r("adrive/v2/file/get_by_share", jsonObject, this.b, Boolean.TRUE)).optString("parent_file_id");
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                public final boolean x(String str) {
                    try {
                        if (TextUtils.isEmpty(str)) {
                            return false;
                        }
                        File fileB = com.github.catvod.spider.merge.p038m.k.b("/diy_cookie.txt");
                        if (!fileB.getParentFile().exists()) {
                            fileB.getParentFile().mkdirs();
                        }
                        JSONObject jSONObject = new JSONObject();
                        if (fileB.exists()) {
                            FileInputStream fileInputStream = new FileInputStream(fileB);
                            InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, "UTF-8");
                            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                            StringBuilder sb = new StringBuilder();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb.append(line);
                            }
                            bufferedReader.close();
                            inputStreamReader.close();
                            fileInputStream.close();
                            jSONObject = new JSONObject(sb.toString());
                        }
                        jSONObject.put("123panfx_cookie", str);
                        FileOutputStream fileOutputStream = new FileOutputStream(fileB);
                        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, "UTF-8");
                        outputStreamWriter.write(jSONObject.toString());
                        outputStreamWriter.close();
                        fileOutputStream.close();
                        return true;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return false;
                    }
                }
            }
