            package com.github.catvod.spider.merge.p027b;

            import android.text.TextUtils;
            import android.util.Log;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.Config;
            import com.github.catvod.spider.Init;
            import com.github.catvod.spider.merge.A.z;
            import com.github.catvod.spider.merge.p028c.e;
            import com.github.catvod.spider.merge.p038m.I;
            import com.github.catvod.spider.merge.p038m.k;
            import com.github.catvod.spider.merge.p038m.l;
            import com.google.gson.Gson;
            import com.google.gson.JsonObject;
            import java.io.File;
            import java.io.UnsupportedEncodingException;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.Collections;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.List;
            import java.util.Map;
            import java.util.concurrent.ConcurrentHashMap;
            import java.util.concurrent.TimeUnit;
            import okhttp3.Response;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class w {
                private static String e;
                private static HashMap f = new HashMap();
                private static boolean t;
                public static boolean u;
                public static boolean v;
                private Boolean a;
                private com.github.catvod.spider.merge.p034i.c b;
                private com.github.catvod.spider.merge.p034i.d c;
                private final ArrayList d = new ArrayList();
                private String fid = "";
                private String q = "";
                private ConcurrentHashMap<String, b> s;

                /* JADX INFO: renamed from: t, reason: collision with other field name */
                private ConcurrentHashMap<String, c> f19t;
                private Map tokenMap;

                /* JADX INFO: renamed from: u, reason: collision with other field name */
                private ConcurrentHashMap<String, c> f20u;

                private static class a {
                    static volatile w a = new w();
                }

                class b {
                    String a = null;
                    long b = 0;
                    boolean c = false;

                    b() {
                    }
                }

                class c {
                    public List<String> a;
                    public long b;
                }

                class d implements Runnable {
                    d() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Thread.sleep(3000L);
                        } catch (InterruptedException unused) {
                        }
                        try {
                            w.this.deleteQuarkTempAsync();
                        } catch (Exception e) {
                            Log.e("QuarkCleanup", e.getMessage());
                        }
                    }
                }

                w() {
                }

                private void G(String str, String str2, String str3) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("req_id", str);
                        jSONObject.put("app_ver", "1.8.8.3");
                        jSONObject.put("device_id", str2);
                        jSONObject.put("device_brand", z.device_brand);
                        jSONObject.put("platform", "tv");
                        jSONObject.put("device_name", z.device_name);
                        jSONObject.put("device_model", z.device_model);
                        jSONObject.put("build_device", z.build_device);
                        jSONObject.put("build_product", z.build_product);
                        jSONObject.put("activity_rect", "{}");
                        jSONObject.put("channel", "GENERAL");
                        String strA = k.a(k.b("/quark_token.txt"));
                        if (!TextUtils.isEmpty(strA)) {
                            throw new Exception("empty tvquark");
                        }
                        jSONObject.put("refresh_token", new JSONObject(strA).optString("refresh_token"));
                        HashMap map = new HashMap();
                        map.put("User-Agent", z.a());
                        map.put("Content-Type", "application/json; charset=utf-8");
                        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("http://api.extscreen.com/quarkdrive/token", jSONObject.toString(), map).a());
                        if (jSONObject2.optInt("code") == 200) {
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("data");
                            jSONObjectOptJSONObject.put("start_time", System.currentTimeMillis() / 1000);
                            jSONObjectOptJSONObject.put("device_id", str2);
                            k.c(k.b("/quark_token.txt"), jSONObjectOptJSONObject.toString());
                        }
                    } catch (Exception e2) {
                        SpiderDebug.log("getRefreshTokenByTV e:" + e2);
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public boolean d(String str, boolean z) {
                    return true;
                }

                private void deleteQuarkTemp() {
                    try {
                        String str = this.fid;
                        if (str == null || str.isEmpty()) {
                            return;
                        }
                        com.github.catvod.spider.merge.p036k.b.f("https://drive-pc.quark.cn/1/clouddrive/file/delete?pr=ucpro&fr=pc&uc_param_str=", "{\"action_type\":2,\"filelist\":[\"" + str + "\"],\"exclude_fids\":[]}", g());
                        this.fid = "";
                    } catch (Exception e2) {
                        Log.e("QuarkTempDelete", "Error deleting file: " + e2.getMessage());
                    }
                }

                public static w e() {
                    return a.a;
                }

                private String f(String str, Map<String, String> map) {
                    try {
                        Response responseD = com.github.catvod.spider.merge.p036k.b.d(str, map);
                        List listHeaders = responseD.headers("set-cookie");
                        if (listHeaders.size() > 0) {
                            com.github.catvod.spider.merge.p034i.d dVarO = o();
                            String strQ = I.q(dVarO.a(), (String) listHeaders.get(0));
                            dVarO.f(strQ);
                            this.q = strQ;
                        }
                        return responseD.body().string();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return "";
                    }
                }

                private Map<String, String> g() {
                    HashMap mapB = v.b("Referer", "https://pan.quark.cn/");
                    String strA = this.q;
                    if (TextUtils.isEmpty(strA)) {
                        strA = o().a();
                    }
                    mapB.put("Cookie", strA);
                    mapB.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) quark-cloud-drive/2.5.20 Chrome/100.0.4896.160 Electron/18.3.5.4-b478491100 Safari/537.36 Channel/pckk_other_ch");
                    return mapB;
                }

                private String i(String str) {
                    return new JSONObject(f(u.a("https://drive-pc.quark.cn/1/clouddrive/file/info?pr=ucpro&fr=pc&uc_param_str=&fid=", str, "&_fetch_full_path=0&need_profile_tags=1"), g())).optJSONObject("data").optString("file_name");
                }

                private String k(String str, String str2, String str3) {
                    if (TextUtils.isEmpty(str)) {
                        return str2;
                    }
                    u(str, str2);
                    String strC = c(str, str2, str3, true);
                    if (!TextUtils.isEmpty(strC)) {
                        this.d.add(0, strC);
                    }
                    return strC;
                }

                private String m() {
                    try {
                        Map<String, String> mapG = g();
                        ((HashMap) mapG).put("Cookie", o().a());
                        JSONArray jSONArray = new JSONObject(f("https://drive-pc.quark.cn/1/clouddrive/file/sort?pr=ucpro&fr=pc&uc_param_str=&pdir_fid=0&_page=1&_size=50&_fetch_total=1&_fetch_sub_dirs=0&_sort=file_type:asc,file_name:asc", mapG)).getJSONObject("data").getJSONArray("list");
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            if ("Quarktemp".equals(jSONObject.getString("file_name"))) {
                                return jSONObject.getString("fid");
                            }
                        }
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("pdir_fid", "0");
                        jsonObject.addProperty("file_name", "Quarktemp");
                        jsonObject.addProperty("dir_path", "");
                        jsonObject.addProperty("dir_init_lock", Boolean.FALSE);
                        String string = jsonObject.toString();
                        Map<String, String> mapG2 = g();
                        ((HashMap) mapG2).put("Cookie", o().a());
                        String strOptString = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://drive-pc.quark.cn/1/clouddrive/file?pr=ucpro&fr=pc", string, mapG2).a()).optJSONObject("data").optString("fid");
                        return !TextUtils.isEmpty(strOptString) ? strOptString : "0";
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        Log.e("Quark_temp_folder_error", "Quark_temp_folder_error");
                        return "0";
                    }
                }

                private void q(String str, int i, List<com.github.catvod.spider.merge.p034i.a> list) {
                    Map<String, String> mapG = g();
                    ((HashMap) mapG).put("Cookie", o().a());
                    com.github.catvod.spider.merge.p034i.b bVarC = com.github.catvod.spider.merge.p034i.b.c(f("https://drive-pc.quark.cn/1/clouddrive/file/sort?pr=ucpro&fr=pc&uc_param_str=&pdir_fid=" + str + "&_page=" + i + "&_size=100&_fetch_total=1&_fetch_sub_dirs=0&_sort=file_type:asc,file_name:asc", mapG));
                    list.addAll(bVarC.a().a());
                    if (bVarC.b().a()) {
                        q(str, i + 1, list);
                    }
                }

                private String r(String str) {
                    try {
                        return new JSONObject(k.a(a.a.i())).optString(str);
                    } catch (Exception unused) {
                        return "";
                    }
                }

                private String t(String str, Map<String, Object> map) {
                    return com.github.catvod.spider.merge.p036k.b.f(str, new JSONObject(map).toString(), g()).a();
                }

                public final boolean Q() {
                    try {
                        String strA = k.a(k.b("/quark_token.txt"));
                        if (TextUtils.isEmpty(strA)) {
                            SpiderDebug.log("empty tvquark");
                            return false;
                        }
                        JSONObject jSONObject = new JSONObject(strA);
                        if ((jSONObject.optLong("start_time") + jSONObject.optLong("expires_in")) - (System.currentTimeMillis() / 1000) > 7200) {
                            return true;
                        }
                        try {
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            String string = sb.toString();
                            String strOptString = jSONObject.optString("device_id");
                            G(I.a(strOptString + string), strOptString, "");
                            return true;
                        } catch (Exception e2) {
                            SpiderDebug.log("refresh token e:" + e2);
                            return true;
                        }
                    } catch (Exception e3) {
                        SpiderDebug.log("setTvObject e:" + e3);
                        return false;
                    }
                }

                public final String c(String str, String str2, String str3, boolean z) {
                    try {
                        if ("0".equals(str2)) {
                            throw new RuntimeException();
                        }
                        if (TextUtils.isEmpty(e)) {
                            e = m();
                        }
                        HashMap map = new HashMap();
                        String str4 = "https://drive-pc.quark.cn/1/clouddrive/share/sharepage/save?pr=ucpro&fr=pc&uc_param_str=&__t=" + System.currentTimeMillis();
                        map.put("pdir_fid", "0");
                        map.put("pwd_id", str);
                        map.put("scene", "link");
                        map.put("stoken", this.b.c().a());
                        map.put("to_pdir_fid", e);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(str2);
                        map.put("fid_list", arrayList);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(str3);
                        map.put("fid_token_list", arrayList2);
                        JSONObject jSONObject = new JSONObject(t(str4, map));
                        if (jSONObject.optInt("status") > 200) {
                            String strOptString = jSONObject.optString("message");
                            if (!strOptString.contains("转存文件token校验异常") || !z) {
                                I.i(strOptString);
                                return "";
                            }
                            String strJ = j(str, str2);
                            if (!TextUtils.isEmpty(strJ)) {
                                return c(str, str2, strJ, false);
                            }
                            I.i(strOptString);
                            return "";
                        }
                        String strOptString2 = jSONObject.optJSONObject("data").optString("task_id");
                        for (int i = 1; i < 6; i++) {
                            JSONObject jSONObject2 = new JSONObject(f("https://drive-pc.quark.cn/1/clouddrive/task?pr=ucpro&fr=pc&uc_param_str=&task_id=" + strOptString2 + "&retry_index=" + i + "&__t=" + System.currentTimeMillis(), g()));
                            if (jSONObject2.optInt("status") > 200) {
                                if (jSONObject2.optInt("code") == 41013 && z) {
                                    e = "";
                                    return c(str, str2, str3, false);
                                }
                                String str5 = jSONObject2.optString("message") + "[" + jSONObject2.optInt("code") + "]";
                                if (str5.contains("capacity limit")) {
                                    str5 = "云盘容量不足,转存失败,请清理云盘后再试试";
                                }
                                I.i(str5);
                                return "";
                            }
                            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONObject("data").optJSONObject("save_as").optJSONArray("save_as_top_fids");
                            if (jSONArrayOptJSONArray.length() > 0) {
                                String strOptString3 = jSONArrayOptJSONArray.optString(0);
                                this.fid = strOptString3;
                                return strOptString3;
                            }
                            TimeUnit.SECONDS.sleep(1L);
                        }
                        return "";
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }

                public void deleteQuarkTempAsync() {
                    deleteQuarkTemp();
                }

                public final String h(String str, String str2, String str3) {
                    try {
                        if (this.s == null) {
                            this.s = new ConcurrentHashMap<>();
                        }
                        b bVar = this.s.get(str2);
                        if (bVar != null && System.currentTimeMillis() - bVar.b < 120000) {
                            String str4 = bVar.a;
                            if (!TextUtils.isEmpty(str4)) {
                                t = bVar.c;
                                return str4;
                            }
                        }
                        String strZ = z(str2);
                        if (!TextUtils.isEmpty(strZ)) {
                            return strZ;
                        }
                        String strK = k(str, str2, str3);
                        if (TextUtils.isEmpty(strK)) {
                            return "";
                        }
                        HashMap map = new HashMap();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(strK);
                        map.put("fids", arrayList);
                        String strN = n();
                        if (!TextUtils.isEmpty(strN)) {
                            map.put("token", strN);
                        }
                        JSONObject jSONObject = new JSONObject(t("https://drive-pc.quark.cn/1/clouddrive/file/download?pr=ucpro&fr=pc", map));
                        if (jSONObject.optString("message").contains("file not found")) {
                            return "";
                        }
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONArray("data").optJSONObject(0);
                        String strOptString = jSONObjectOptJSONObject.optString("download_url");
                        String lowerCase = jSONObjectOptJSONObject.optString("format_type").toLowerCase();
                        boolean zContains = lowerCase.contains("iso");
                        t = zContains;
                        boolean zContains2 = lowerCase.contains("png");
                        u = zContains2;
                        boolean zContains3 = lowerCase.contains("jpeg");
                        v = zContains3;
                        if (strOptString != null && !strOptString.isEmpty()) {
                            b bVar2 = new b();
                            bVar2.a = strOptString;
                            bVar2.b = System.currentTimeMillis();
                            bVar2.c = zContains;
                            this.s.put(str2, bVar2);
                        }
                        y(str2, strOptString, zContains, zContains2, zContains3);
                        return strOptString;
                    } catch (Exception unused) {
                        return "";
                    }
                }

                public final String hh(String str, String str2, String str3) {
                    JSONObject jSONObjectOptJSONObject;
                    String str4;
                    try {
                        HashMap map = new HashMap();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(str2);
                        map.put("fids", arrayList);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(str3);
                        map.put("fids_token", arrayList2);
                        map.put("pwd_id", str);
                        Map map2 = this.tokenMap;
                        map.put("stoken", (map2 == null || (str4 = (String) map2.get(str)) == null) ? "" : str4);
                        map.put("speedup_session", "");
                        String strN = n();
                        if (!TextUtils.isEmpty(strN)) {
                            map.put("token", strN);
                        }
                        JSONArray jSONArrayOptJSONArray = new JSONObject(t("https://drive-pc.quark.cn/1/clouddrive/file/download?pr=ucpro&fr=pc", map)).optJSONArray("data");
                        if (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                            return "";
                        }
                        String strOptString = jSONObjectOptJSONObject.optString("download_url");
                        String lowerCase = jSONObjectOptJSONObject.optString("format_type").toLowerCase();
                        t = lowerCase.contains("iso");
                        u = lowerCase.contains("png");
                        v = lowerCase.contains("jpeg");
                        return strOptString;
                    } catch (Exception e2) {
                        return "";
                    }
                }

                public final File i() {
                    return k.b("/quark_cookie.txt");
                }

                public final String j() {
                    return r("cookie");
                }

                public final String j(String str, String str2) {
                    List<com.github.catvod.spider.merge.p034i.a> arrayList = (List) f.get(str);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        x(str, "", arrayList, "");
                    }
                    for (com.github.catvod.spider.merge.p034i.a aVar : arrayList) {
                        if (str2.equals(aVar.b())) {
                            return aVar.d();
                        }
                    }
                    if (!f.containsKey(str)) {
                        f.put(str, arrayList);
                    }
                    return "";
                }

                public final List<String> l(String str, String str2, String str3) {
                    List<String> list;
                    try {
                        if (this.f19t == null) {
                            this.f19t = new ConcurrentHashMap<>();
                        }
                        c cVar = this.f19t.get(str2);
                        if (cVar != null && System.currentTimeMillis() - cVar.b < 120000 && (list = cVar.a) != null && !list.isEmpty()) {
                            return list;
                        }
                        List<String> listZNormal = zNormal(str2);
                        if (listZNormal != null && !listZNormal.isEmpty()) {
                            return listZNormal;
                        }
                        String strK = k(str, str2, str3);
                        HashMap map = new HashMap();
                        map.put("fid", strK);
                        map.put("resolutions", "normal,low,high,super,2k,4k");
                        map.put("supports", "fmp4,m3u8");
                        JSONObject jSONObject = new JSONObject(t("https://drive-pc.quark.cn/1/clouddrive/file/v2/play?pr=ucpro&fr=pc&uc_param_str=", map));
                        if (jSONObject.optString("message").contains("file not found")) {
                            ArrayList arrayList = new ArrayList();
                            c cVar2 = new c();
                            cVar2.a = arrayList;
                            cVar2.b = System.currentTimeMillis();
                            this.f19t.put(str2, cVar2);
                            return arrayList;
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONObject("data").optJSONArray("video_list");
                        ArrayList arrayList2 = new ArrayList();
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject.optBoolean("accessable")) {
                                arrayList2.add(jSONObjectOptJSONObject.optString("resolution"));
                                arrayList2.add(jSONObjectOptJSONObject.optJSONObject("video_info").optString("url"));
                            }
                        }
                        c cVar3 = new c();
                        cVar3.a = arrayList2;
                        cVar3.b = System.currentTimeMillis();
                        this.f19t.put(str2, cVar3);
                        yNormal(str2, arrayList2);
                        return arrayList2;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        ArrayList arrayList3 = new ArrayList();
                        c cVar4 = new c();
                        cVar4.a = arrayList3;
                        cVar4.b = System.currentTimeMillis();
                        this.f19t.put(str2, cVar4);
                        return arrayList3;
                    }
                }

                public final List<String> ll(String str, String str2, String str3) {
                    List<String> list;
                    try {
                        if (this.f20u == null) {
                            this.f20u = new ConcurrentHashMap<>();
                        }
                        c cVar = this.f20u.get(str2);
                        if (cVar != null && System.currentTimeMillis() - cVar.b < 120000 && (list = cVar.a) != null && !list.isEmpty()) {
                            return list;
                        }
                        List<String> listZTV = zTV(str2);
                        if (listZTV != null && !listZTV.isEmpty()) {
                            return listZTV;
                        }
                        String strK = k(str, str2, str3);
                        String strA = k.a(k.b("/quark_token.txt"));
                        if (TextUtils.isEmpty(strA)) {
                            return new ArrayList();
                        }
                        JSONObject jSONObject = new JSONObject(strA);
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        String string = sb.toString();
                        String strOptString = jSONObject.optString("device_id");
                        String strA2 = I.a(strOptString + string);
                        String strOptString2 = jSONObject.optString("access_token");
                        String strB = com.github.catvod.spider.merge.A.a.b(String.format("GET&/file&%s&kw2dvtd7p4t3pjl2d9ed9yc8yej8kw2d", string));
                        String str4 = "https://open-api-drive.quark.cn/file?req_id=" + strA2 + "&access_token=" + strOptString2 + "&app_ver=1.8.8.3&device_id=" + strOptString + z.d() + strK + "&resolution=low,normal,high,super,2k,4k&support=dolby_vision";
                        HashMap map = new HashMap();
                        map.put("User-Agent", z.a());
                        map.put("x-pan-tm", string);
                        map.put("x-pan-token", strB);
                        map.put("content-type", "text/plain;charset=UTF-8");
                        map.put("x-pan-client-id", "d3194e61504e493eb6222857bccfed94");
                        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(str4, map));
                        if (jSONObject2.optInt("status") != 0) {
                            I.i(jSONObject2.optString("error_info"));
                            ArrayList arrayList = new ArrayList();
                            c cVar2 = new c();
                            cVar2.a = arrayList;
                            cVar2.b = System.currentTimeMillis();
                            this.f20u.put(str2, cVar2);
                            return arrayList;
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONObject("data").optJSONArray("video_info");
                        ArrayList arrayList2 = new ArrayList();
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject.optInt("accessable") == 1) {
                                arrayList2.add(jSONObjectOptJSONObject.optString("resolution"));
                                arrayList2.add(jSONObjectOptJSONObject.optString("url"));
                            }
                        }
                        c cVar3 = new c();
                        cVar3.a = arrayList2;
                        cVar3.b = System.currentTimeMillis();
                        this.f20u.put(str2, cVar3);
                        yTV(str2, arrayList2);
                        return arrayList2;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        ArrayList arrayList3 = new ArrayList();
                        c cVar4 = new c();
                        cVar4.a = arrayList3;
                        cVar4.b = System.currentTimeMillis();
                        this.f20u.put(str2, cVar4);
                        return arrayList3;
                    }
                }

                public final String n() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject("{\"conversation_id\":\"" + ("300000" + jCurrentTimeMillis) + "\",\"conversation_type\":3,\"msg_id\":\"" + (jCurrentTimeMillis + "000") + "\"}");
                    Map<String, String> mapG = g();
                    ((HashMap) mapG).put("Content-Type", "application/json");
                    JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://drive-social-api.quark.cn/1/clouddrive/chat/conv/file/acquire_dl_token?pr=ucpro&fr=pc&sys=darwin&ve=3.19", jSONObject.toString(), mapG).a());
                    return (jSONObject2.optInt("status") == 200 && jSONObject2.optInt("code") == 0) ? jSONObject2.optJSONObject("data").optString("token") : "";
                }

                public final String nickname() {
                    return r("nickname");
                }

                public final com.github.catvod.spider.merge.p034i.d o() {
                    String strA = k.a(k.b("/quark_cookie.txt"));
                    return strA.startsWith("{") ? com.github.catvod.spider.merge.p034i.d.e(strA) : new com.github.catvod.spider.merge.p034i.d(strA);
                }

                public final e p(String str, String str2) {
                    u(str, str2);
                    ArrayList<com.github.catvod.spider.merge.p034i.a> arrayList = new ArrayList();
                    x(str, "", arrayList, "");
                    Collections.sort(arrayList);
                    List<String> quarkOptions = Config.getQuarkOptions();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (com.github.catvod.spider.merge.p034i.a aVar : arrayList) {
                        arrayList2.add(aVar.c() + "$" + (aVar.c() + "__" + aVar.b()) + "+" + str + "+" + aVar.d());
                    }
                    if (!arrayList2.isEmpty() && this.b.c() != null) {
                        for (int i = 0; i < quarkOptions.size(); i++) {
                            arrayList3.add(TextUtils.join("#", arrayList2));
                        }
                        e eVar = new e();
                        eVar.j(str);
                        eVar.h(str + "/" + str2);
                        eVar.l("https://img.51shazhu.com/autoupload/g1b6f/20260807/bsds/1200X800/quark.jpg/webp");
                        eVar.k(this.b.c().b());
                        eVar.n(TextUtils.join("$$$", arrayList3));
                        eVar.m(TextUtils.join("$$$", quarkOptions));
                        return eVar;
                    }
                    return new e();
                }

                public final void r(String str, List<com.github.catvod.spider.merge.p034i.a> list) {
                    q(str, 1, list);
                }

                public final String s(String[] strArr, String str) {
                    if (!o().d()) {
                        I.i("还未登录夸克账号,请前往【配置中心】登录");
                        return com.github.catvod.spider.merge.p028c.c.l("还未登录夸克账号,请前往【配置中心】登录");
                    }
                    f("https://drive-pc.quark.cn/1/clouddrive/config?pr=ucpro&fr=pc&uc_param_str=", g());
                    String str2 = strArr[0];
                    String str3 = strArr.length > 1 ? strArr[1] : "";
                    String str4 = strArr.length > 2 ? strArr[2] : "";
                    String str5 = str.split("#")[0];
                    if (str2.contains("__")) {
                        l.c("danmuvodindex", str2.split("__")[0]);
                        str2 = str2.split("__")[1];
                    }
                    if (str5.contains("无限")) {
                        String strB = com.github.catvod.spider.merge.F.a.b("quark", str3, str2, str4);
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.u(strB);
                        if (t) {
                            cVar.hh();
                        } else {
                            cVar.h();
                        }
                        cVar.e(g());
                        return cVar.toString();
                    }
                    String strA = com.github.catvod.spider.merge.F.a.a("quark", str3, str2, str4);
                    List<String> listLl = Q() ? ll(str3, str2, str4) : l(str3, str2, str4);
                    new Thread(new d()).start();
                    if (str5.contains("原画")) {
                        com.github.catvod.spider.merge.p028c.c cVar2 = new com.github.catvod.spider.merge.p028c.c();
                        cVar2.u(strA);
                        if (t) {
                            cVar2.hh();
                        } else {
                            cVar2.h();
                        }
                        cVar2.e(g());
                        return cVar2.toString();
                    }
                    if (Q()) {
                        com.github.catvod.spider.merge.p028c.c cVar3 = new com.github.catvod.spider.merge.p028c.c();
                        cVar3.v(listLl);
                        cVar3.h();
                        return cVar3.toString();
                    }
                    com.github.catvod.spider.merge.p028c.c cVar4 = new com.github.catvod.spider.merge.p028c.c();
                    cVar4.v(listLl);
                    cVar4.e(g());
                    return cVar4.toString();
                }

                public final String ss(String[] strArr, String str) throws JSONException, UnsupportedEncodingException {
                    f("https://drive-pc.quark.cn/1/clouddrive/config?pr=ucpro&fr=pc&uc_param_str=", g());
                    String strA = com.github.catvod.spider.merge.F.a.a("quark", strArr.length > 1 ? strArr[1] : "", strArr[0], strArr.length > 2 ? strArr[2] : "");
                    Map<String, String> mapG = g();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("Referer", mapG.get("Referer"));
                    jSONObject.put("Cookie", mapG.get("Cookie"));
                    jSONObject.put("User-Agent", mapG.get("User-Agent"));
                    String str2 = strA + "&header=" + URLEncoder.encode(jSONObject.toString(), "UTF-8");
                    new Thread(new d()).start();
                    return str2;
                }

                public final void u(String str, String str2) {
                    try {
                        com.github.catvod.spider.merge.p034i.c cVar = this.b;
                        if (cVar == null || !cVar.a(str)) {
                            String str3 = "https://drive-pc.quark.cn/1/clouddrive/share/sharepage/token?__t=" + System.currentTimeMillis();
                            JsonObject jsonObject = new JsonObject();
                            jsonObject.addProperty("pwd_id", str);
                            jsonObject.addProperty("passcode", str2);
                            String strA = com.github.catvod.spider.merge.p036k.b.f(str3, jsonObject.toString(), g()).a();
                            JSONObject jSONObjectOptJSONObject = new JSONObject(strA).optJSONObject("data");
                            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("stoken") : null;
                            if (strOptString == null) {
                                strOptString = "";
                            }
                            Map map = this.tokenMap;
                            if (map == null) {
                                map = new HashMap();
                                this.tokenMap = map;
                            }
                            map.put(str, strOptString);
                            com.github.catvod.spider.merge.p034i.c cVar2 = (com.github.catvod.spider.merge.p034i.c) new Gson().fromJson(strA, com.github.catvod.spider.merge.p034i.c.class);
                            cVar2.f(str);
                            cVar2.g();
                            this.b = cVar2;
                            if (cVar2.c() == null) {
                                this.b.e(new JSONObject(strA).optString("message"));
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }

                public final boolean v(String str) {
                    try {
                        if (str.startsWith("http")) {
                            str = com.github.catvod.spider.merge.p036k.b.l(str, null).trim();
                        }
                        if (TextUtils.isEmpty(str)) {
                            return false;
                        }
                        Map<String, String> mapG = g();
                        HashMap map = (HashMap) mapG;
                        map.put("Cookie", str);
                        map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        JSONObject jSONObject = new JSONObject(f("https://drive-pc.quark.cn/1/clouddrive/member?pr=ucpro&fr=pc&uc_param_str=&fetch_subscribe=true&_ch=home&fetch_identity=true", mapG));
                        if (!"200".equals(jSONObject.optString("status"))) {
                            throw new Exception();
                        }
                        com.github.catvod.spider.merge.p034i.d dVar = new com.github.catvod.spider.merge.p034i.d(str);
                        dVar.g(jSONObject.optJSONObject("data").optString("member_type"));
                        JSONObject jSONObject2 = new JSONObject(f("https://pan.quark.cn/account/info?fr=pc&platform=pc", mapG));
                        StringBuilder sb = new StringBuilder();
                        sb.append("->");
                        int i = 1;
                        sb.append(!jSONObject2.optBoolean("success"));
                        SpiderDebug.log(sb.toString());
                        dVar.h(!jSONObject2.optBoolean("success") ? "获取用户名异常" : jSONObject2.optJSONObject("data").optString("nickname"));
                        Init.run(new RunnableC0294p(dVar, k.b("/quark_cookie.txt"), i));
                        return dVar.d();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return false;
                    }
                }

                public final void w(String str, String str2, int i, List<com.github.catvod.spider.merge.p034i.a> list) {
                    int i2;
                    if (this.b.b(str)) {
                        String strF = f("https://drive-pc.quark.cn/1/clouddrive/share/sharepage/detail?pr=ucpro&fr=pc&pwd_id=" + str + "&stoken=" + URLEncoder.encode(this.b.c().a()) + "&pdir_fid=" + str2 + "&force=0&_page=" + i + "&_size=100&_sort=file_type:asc,file_name:asc", g());
                        com.github.catvod.spider.merge.p034i.b bVarC = com.github.catvod.spider.merge.p034i.b.c(strF);
                        list.addAll(bVarC.a().a());
                        boolean zA = bVarC.b().a();
                        boolean z = false;
                        try {
                            JSONObject jSONObject = new JSONObject(strF).getJSONObject("metadata");
                            int i3 = jSONObject.getInt("_total");
                            int i4 = jSONObject.getInt("_count");
                            if (i3 > 100 && (i2 = i * 100) < i3 && i4 == i2) {
                                z = true;
                            }
                            zA = z;
                        } catch (Exception unused) {
                        }
                        if (zA) {
                            w(str, str2, i + 1, list);
                        }
                    }
                }

                public final void x(String str, String str2, List<com.github.catvod.spider.merge.p034i.a> list, String str3) {
                    int iA;
                    ArrayList<com.github.catvod.spider.merge.p034i.a> arrayList = new ArrayList();
                    w(str, str2, 1, arrayList);
                    ArrayList<com.github.catvod.spider.merge.p034i.a> arrayList2 = new ArrayList();
                    for (com.github.catvod.spider.merge.p034i.a aVar : arrayList) {
                        if (aVar.f()) {
                            arrayList2.add(aVar);
                        } else if (aVar.g() && ((iA = aVar.a()) == 1 || iA == 2 || (iA == 7 && aVar.cc().toLowerCase().endsWith(".iso")))) {
                            aVar.h(str3);
                            list.add(aVar);
                        }
                    }
                    for (com.github.catvod.spider.merge.p034i.a aVar2 : arrayList2) {
                        x(str, aVar2.b(), list, aVar2.c());
                    }
                }

                public final void y(String str, String str2, boolean z, boolean z2, boolean z3) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("fid", str);
                    jSONObject.put("url", str2);
                    jSONObject.put("isIso", z);
                    jSONObject.put("isPng", z2);
                    jSONObject.put("isJpeg", z3);
                    k.c(k.d("quark_url_cache"), jSONObject.toString());
                }

                public final void yNormal(String str, List list) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("fid", str);
                    JSONArray jSONArray = new JSONArray();
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            jSONArray.put((String) it.next());
                        }
                    }
                    jSONObject.put("urls", jSONArray);
                    k.c(k.d("quark_normal_url_cache"), jSONObject.toString());
                }

                public final void yTV(String str, List list) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("fid", str);
                    JSONArray jSONArray = new JSONArray();
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            jSONArray.put((String) it.next());
                        }
                    }
                    jSONObject.put("urls", jSONArray);
                    k.c(k.d("quark_tv_url_cache"), jSONObject.toString());
                }

                public final String z(String str) {
                    try {
                        File fileD = k.d("quark_url_cache");
                        if (!fileD.exists()) {
                            return "";
                        }
                        if (System.currentTimeMillis() - fileD.lastModified() > 120000) {
                            return "";
                        }
                        String strA = k.a(fileD);
                        if (TextUtils.isEmpty(strA)) {
                            return "";
                        }
                        JSONObject jSONObject = new JSONObject(strA);
                        if (!jSONObject.optString("fid").equals(str)) {
                            return "";
                        }
                        t = jSONObject.optBoolean("isIso", false);
                        u = jSONObject.optBoolean("isPng", false);
                        v = jSONObject.optBoolean("isJpeg", false);
                        return jSONObject.optString("url");
                    } catch (Throwable unused) {
                        return "";
                    }
                }

                public final List<String> zNormal(String str) {
                    JSONArray jSONArrayOptJSONArray;
                    try {
                        File fileD = k.d("quark_normal_url_cache");
                        if (!fileD.exists()) {
                            return null;
                        }
                        if (System.currentTimeMillis() - fileD.lastModified() > 120000) {
                            return null;
                        }
                        String strA = k.a(fileD);
                        if (TextUtils.isEmpty(strA)) {
                            return null;
                        }
                        JSONObject jSONObject = new JSONObject(strA);
                        if (!jSONObject.optString("fid").equals(str) || (jSONArrayOptJSONArray = jSONObject.optJSONArray("urls")) == null) {
                            return null;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            arrayList.add(jSONArrayOptJSONArray.optString(i));
                        }
                        return arrayList;
                    } catch (Throwable unused) {
                        return null;
                    }
                }

                public final List<String> zTV(String str) {
                    JSONArray jSONArrayOptJSONArray;
                    try {
                        File fileD = k.d("quark_tv_url_cache");
                        if (!fileD.exists()) {
                            return null;
                        }
                        if (System.currentTimeMillis() - fileD.lastModified() > 120000) {
                            return null;
                        }
                        String strA = k.a(fileD);
                        if (TextUtils.isEmpty(strA)) {
                            return null;
                        }
                        JSONObject jSONObject = new JSONObject(strA);
                        if (!jSONObject.optString("fid").equals(str) || (jSONArrayOptJSONArray = jSONObject.optJSONArray("urls")) == null) {
                            return null;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            arrayList.add(jSONArrayOptJSONArray.optString(i));
                        }
                        return arrayList;
                    } catch (Throwable unused) {
                        return null;
                    }
                }
            }
