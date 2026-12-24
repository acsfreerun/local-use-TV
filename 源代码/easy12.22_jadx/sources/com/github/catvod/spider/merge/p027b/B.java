            package com.github.catvod.spider.merge.p027b;

            import android.text.TextUtils;
            import android.util.Log;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.Config;
            import com.github.catvod.spider.Init;
            import com.github.catvod.spider.merge.A.s;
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
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import okhttp3.Response;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class B {
                private static HashMap d = new HashMap();
                public static final /* synthetic */ int e = 0;

                /* JADX INFO: renamed from: e, reason: collision with other field name */
                private static String f16e;
                public static boolean t;
                private com.github.catvod.spider.merge.p034i.c a;
                private com.github.catvod.spider.merge.p034i.d b;
                private ConcurrentHashMap<String, b> s;

                /* JADX INFO: renamed from: t, reason: collision with other field name */
                private ConcurrentHashMap<String, c> f17t;
                private Map tokenMap;

                /* JADX INFO: renamed from: u, reason: collision with other field name */
                private ConcurrentHashMap<String, c> f18u;
                private final ArrayList c = new ArrayList();
                private String fid = "";
                private String u = "";
                private String url = "";

                private static class a {
                    static volatile B a = new B();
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
                            B.this.deleteUCTempAsync();
                        } catch (Exception e) {
                            Log.e("UCCleanup", e.getMessage());
                        }
                    }
                }

                B() {
                }

                private void G(String str, String str2, String str3) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("req_id", str);
                        jSONObject.put("app_ver", "1.7.8");
                        jSONObject.put("device_id", str2);
                        jSONObject.put("device_brand", s.device_brand);
                        jSONObject.put("platform", "tv");
                        jSONObject.put("device_name", s.device_name);
                        jSONObject.put("device_model", s.device_model);
                        jSONObject.put("build_device", s.build_device);
                        jSONObject.put("build_product", s.build_product);
                        jSONObject.put("activity_rect", "{}");
                        jSONObject.put("channel", "UCTVOFFICIALWEB");
                        String strA = k.a(k.b("/uc_token.txt"));
                        if (!TextUtils.isEmpty(strA)) {
                            throw new Exception("empty tvquark");
                        }
                        jSONObject.put("refresh_token", new JSONObject(strA).optString("refresh_token"));
                        HashMap map = new HashMap();
                        map.put("User-Agent", s.a());
                        map.put("Content-Type", "application/json; charset=utf-8");
                        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("http://api.extscreen.com/ucdrive/token", jSONObject.toString(), map).a());
                        if (jSONObject2.optInt("code") == 200) {
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("data");
                            jSONObjectOptJSONObject.put("start_time", System.currentTimeMillis() / 1000);
                            jSONObjectOptJSONObject.put("device_id", str2);
                            k.c(k.b("/uc_token.txt"), jSONObjectOptJSONObject.toString());
                        }
                    } catch (Exception e2) {
                        SpiderDebug.log("getRefreshTokenByTV e:" + e2);
                    }
                }

                public static B c() {
                    return a.a;
                }

                private String d(String str, Map<String, String> map) {
                    try {
                        Response responseD = com.github.catvod.spider.merge.p036k.b.d(str, map);
                        List listHeaders = responseD.headers("set-cookie");
                        if (listHeaders.size() > 0) {
                            com.github.catvod.spider.merge.p034i.d dVarL = l();
                            String strQ = I.q(dVarL.a(), (String) listHeaders.get(0));
                            dVarL.f(strQ);
                            this.u = strQ;
                        }
                        return responseD.body().string();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return "";
                    }
                }

                private void deleteUCTemp() {
                    try {
                        String str = this.fid;
                        if (str == null || str.isEmpty()) {
                            return;
                        }
                        com.github.catvod.spider.merge.p036k.b.f("https://pc-api.uc.cn/1/clouddrive/file/delete?pr=UCBrowser&fr=pc", "{\"action_type\":2,\"filelist\":[\"" + str + "\"],\"exclude_fids\":[]}", e());
                        this.fid = "";
                    } catch (Exception e2) {
                        Log.e("UCTempDelete", "delete error: " + e2.getMessage());
                    }
                }

                private Map<String, String> e() {
                    HashMap mapB = v.b("Referer", "https://drive.uc.cn/");
                    String strA = this.u;
                    if (TextUtils.isEmpty(strA)) {
                        strA = l().a();
                    }
                    mapB.put("Cookie", strA);
                    mapB.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) uc-cloud-drive/2.5.20 Chrome/100.0.4896.160 Electron/18.3.5.4-b478491100 Safari/537.36 Channel/pckk_other_ch");
                    return mapB;
                }

                private Map<String, String> f() {
                    String str;
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) uc-cloud-drive/2.5.20 Chrome/100.0.4896.160 Electron/18.3.5.4-b478491100 Safari/537.36 Channel/pckk_other_ch");
                    map.put("Accept-Encoding", "identity");
                    String strA = this.u;
                    if (TextUtils.isEmpty(strA)) {
                        strA = l().a();
                    }
                    map.put("Cookie", strA);
                    String str2 = this.url;
                    if (str2 == null || str2.isEmpty()) {
                        str = "https://drive.uc.cn/";
                    } else {
                        str = str2 + "\\";
                        this.url = "";
                    }
                    map.put("Referer", str);
                    return map;
                }

                private String h() {
                    String strA = k.a(i());
                    if (TextUtils.isEmpty(strA)) {
                        strA = com.github.catvod.spider.merge.p036k.b.l("https://pc-api.uc.cn/1/clouddrive/file", e());
                        if (TextUtils.isEmpty(strA)) {
                            return "";
                        }
                        k.c(i(), strA);
                    }
                    return strA;
                }

                private String j(String str, String str2, String str3) {
                    if (TextUtils.isEmpty(str)) {
                        return str2;
                    }
                    s(str, str2);
                    String strA = a(str, str2, str3, true);
                    if (!TextUtils.isEmpty(strA)) {
                        this.c.add(0, strA);
                    }
                    return strA;
                }

                private String m() {
                    try {
                        Map<String, String> mapE = e();
                        ((HashMap) mapE).put("Cookie", l().a());
                        JSONArray jSONArray = new JSONObject(d("https://pc-api.uc.cn/1/clouddrive/file/sort?pr=UCBrowser&fr=pc&pdir_fid=0&_page=1&_size=200&_fetch_total=1&_fetch_sub_dirs=0&_sort=file_type:asc,file_name:asc", mapE)).getJSONObject("data").getJSONArray("list");
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            if ("UCtemp".equals(jSONObject.getString("file_name"))) {
                                return jSONObject.getString("fid");
                            }
                        }
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("pdir_fid", "0");
                        jsonObject.addProperty("file_name", "UCtemp");
                        jsonObject.addProperty("dir_path", "");
                        jsonObject.addProperty("dir_init_lock", Boolean.FALSE);
                        String string = jsonObject.toString();
                        Map<String, String> mapE2 = e();
                        ((HashMap) mapE2).put("Cookie", l().a());
                        String strOptString = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://pc-api.uc.cn/1/clouddrive/file?pr=UCBrowser&fr=pc", string, mapE2).a()).optJSONObject("data").optString("fid");
                        return !TextUtils.isEmpty(strOptString) ? strOptString : "0";
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        Log.e("UC_temp_folder_error", "UC_temp_folder_error");
                        return "0";
                    }
                }

                private boolean n(String str) {
                    String str2;
                    try {
                        Map<String, String> mapE = e();
                        ((HashMap) mapE).put("Range", "bytes=0-1");
                        Response responseD = com.github.catvod.spider.merge.p036k.b.d(str, mapE);
                        if (responseD.body() != null) {
                            responseD.body().close();
                        }
                        int iCode = responseD.code();
                        if (iCode < 200 || iCode >= 300 || (str2 = responseD.headers().get("Content-Range")) == null) {
                            return true;
                        }
                        Matcher matcher = Pattern.compile(".*/(\\d+)").matcher(str2);
                        return !matcher.find() || Long.parseLong(matcher.group(1)) == 15340287;
                    } catch (Exception unused) {
                        return true;
                    }
                }

                private void o(String str, int i, List<com.github.catvod.spider.merge.p034i.a> list) {
                    Map<String, String> mapE = e();
                    ((HashMap) mapE).put("Cookie", l().a());
                    com.github.catvod.spider.merge.p034i.b bVarC = com.github.catvod.spider.merge.p034i.b.c(d("https://pc-api.uc.cn/1/clouddrive/file/sort?pr=UCBrowser&fr=pc&uc_param_str=&pdir_fid=" + str + "&_page=" + i + "&_size=100&_fetch_total=1&_fetch_sub_dirs=0&_sort=file_type:asc,file_name:asc", mapE));
                    if (bVarC.a() == null) {
                        return;
                    }
                    list.addAll(bVarC.a().a());
                    if (bVarC.b().a()) {
                        o(str, i + 1, list);
                    }
                }

                private String r(String str) {
                    try {
                        return new JSONObject(k.a(a.a.j())).optString(str);
                    } catch (Exception unused) {
                        return "";
                    }
                }

                private String r(String str, Map<String, Object> map) {
                    return com.github.catvod.spider.merge.p036k.b.f(str, new JSONObject(map).toString(), e()).a();
                }

                private String rr(String str, Map<String, Object> map) {
                    return com.github.catvod.spider.merge.p036k.b.f(str, new JSONObject(map).toString(), f()).a();
                }

                public final boolean Q() {
                    try {
                        String strA = k.a(k.b("/uc_token.txt"));
                        if (TextUtils.isEmpty(strA)) {
                            SpiderDebug.log("empty tvuc");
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

                public final String a(String str, String str2, String str3, boolean z) {
                    try {
                        if ("0".equals(str2)) {
                            throw new RuntimeException();
                        }
                        if (TextUtils.isEmpty(f16e)) {
                            f16e = m();
                        }
                        HashMap map = new HashMap();
                        String str4 = "https://pc-api.uc.cn/1/clouddrive/share/sharepage/save?pr=UCBrowser&fr=pc&uc_param_str=&__t=" + System.currentTimeMillis();
                        map.put("pdir_fid", "0");
                        map.put("pwd_id", str);
                        map.put("scene", "link");
                        map.put("stoken", this.a.c().a());
                        map.put("to_pdir_fid", f16e);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(str2);
                        map.put("fid_list", arrayList);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(str3);
                        map.put("fid_token_list", arrayList2);
                        JSONObject jSONObject = new JSONObject(r(str4, map));
                        if (jSONObject.optInt("status") > 200) {
                            String strOptString = jSONObject.optString("message");
                            if (!strOptString.contains("转存文件token校验异常") || !z) {
                                I.i(strOptString);
                                return "";
                            }
                            String strG = g(str, str2);
                            if (!TextUtils.isEmpty(strG)) {
                                return a(str, str2, strG, false);
                            }
                            I.i(strOptString);
                            return "";
                        }
                        String strOptString2 = jSONObject.optJSONObject("data").optString("task_id");
                        for (int i = 1; i < 6; i++) {
                            JSONObject jSONObject2 = new JSONObject(d("https://pc-api.uc.cn/1/clouddrive/task?pr=UCBrowser&fr=pc&uc_param_str=&task_id=" + strOptString2 + "&retry_index=" + i + "&__t=" + System.currentTimeMillis(), e()));
                            if (jSONObject2.optInt("status") > 200) {
                                if (jSONObject2.optInt("code") == 41013 && z) {
                                    f16e = "";
                                    return a(str, str2, str3, false);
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

                public final boolean b(String str, boolean z) {
                    return true;
                }

                public void deleteUCTempAsync() {
                    deleteUCTemp();
                }

                public final String f(String str, String str2, String str3) {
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
                        String strJ = j(str, str2, str3);
                        if (TextUtils.isEmpty(strJ)) {
                            return "";
                        }
                        String strH = h();
                        HashMap map = new HashMap();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(strJ);
                        map.put("fids", arrayList);
                        JSONObject jSONObject = new JSONObject(r("https://pc-api.uc.cn/1/clouddrive/file/download?pr=UCBrowser&fr=pc&sys=win32&ve=1.8.6&ut=" + strH, map));
                        if (jSONObject.optString("message").contains("file not found")) {
                            return "";
                        }
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONArray("data").optJSONObject(0);
                        String strOptString = jSONObjectOptJSONObject.optString("download_url");
                        boolean zContains = jSONObjectOptJSONObject.optString("format_type").toLowerCase().contains("iso");
                        t = zContains;
                        if (strOptString != null && !strOptString.isEmpty()) {
                            b bVar2 = new b();
                            bVar2.a = strOptString;
                            bVar2.b = System.currentTimeMillis();
                            bVar2.c = zContains;
                            this.s.put(str2, bVar2);
                            if (n(strOptString)) {
                                I.i("UC网盘客户端机器码[" + strH + "]无效,请退出重试");
                                k.c(i(), "");
                            }
                        }
                        y(str2, strOptString, zContains);
                        return strOptString;
                    } catch (Exception unused) {
                        return "";
                    }
                }

                public final String ff(String str, String str2, String str3) {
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
                        JSONArray jSONArrayOptJSONArray = new JSONObject(rr("https://pc-api.uc.cn/1/clouddrive/file/download?pr=UCBrowser&fr=pc&sys=win32&ve=1.8.6&ut=" + h(), map)).optJSONArray("data");
                        if (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                            return "";
                        }
                        String strOptString = jSONObjectOptJSONObject.optString("download_url");
                        this.url = strOptString;
                        t = jSONObjectOptJSONObject.optString("format_type").toLowerCase().contains("iso");
                        return strOptString;
                    } catch (Exception e2) {
                        return "";
                    }
                }

                public final String g(String str, String str2) {
                    List<com.github.catvod.spider.merge.p034i.a> arrayList = (List) d.get(str);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        v(str, "", arrayList, "");
                    }
                    for (com.github.catvod.spider.merge.p034i.a aVar : arrayList) {
                        if (str2.equals(aVar.b())) {
                            return aVar.d();
                        }
                    }
                    if (!d.containsKey(str)) {
                        d.put(str, arrayList);
                    }
                    return "";
                }

                public final File i() {
                    return k.b("/uc_machine_code.txt");
                }

                public final File j() {
                    return k.b("/uc_cookie.txt");
                }

                /* JADX INFO: renamed from: j, reason: collision with other method in class */
                public final String m12j() {
                    return r("cookie");
                }

                public final List<String> k(String str, String str2, String str3) {
                    List<String> list;
                    try {
                        if (this.f17t == null) {
                            this.f17t = new ConcurrentHashMap<>();
                        }
                        c cVar = this.f17t.get(str2);
                        if (cVar != null && System.currentTimeMillis() - cVar.b < 120000 && (list = cVar.a) != null && !list.isEmpty()) {
                            return list;
                        }
                        List<String> listZNormal = zNormal(str2);
                        if (listZNormal != null && !listZNormal.isEmpty()) {
                            return listZNormal;
                        }
                        String strJ = j(str, str2, str3);
                        HashMap map = new HashMap();
                        map.put("fid", strJ);
                        map.put("resolutions", "normal,low,high,super,2k,4k");
                        map.put("supports", "fmp4,m3u8");
                        JSONObject jSONObject = new JSONObject(r("https://pc-api.uc.cn/1/clouddrive/file/v2/play?pr=UCBrowser&fr=pc&uc_param_str=", map));
                        if (jSONObject.optString("message").contains("file not found")) {
                            ArrayList arrayList = new ArrayList();
                            c cVar2 = new c();
                            cVar2.a = arrayList;
                            cVar2.b = System.currentTimeMillis();
                            this.f17t.put(str2, cVar2);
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
                        this.f17t.put(str2, cVar3);
                        yNormal(str2, arrayList2);
                        return arrayList2;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        ArrayList arrayList3 = new ArrayList();
                        c cVar4 = new c();
                        cVar4.a = arrayList3;
                        cVar4.b = System.currentTimeMillis();
                        this.f17t.put(str2, cVar4);
                        return arrayList3;
                    }
                }

                public final List<String> kk(String str, String str2, String str3) {
                    List<String> list;
                    try {
                        if (this.f18u == null) {
                            this.f18u = new ConcurrentHashMap<>();
                        }
                        c cVar = this.f18u.get(str2);
                        if (cVar != null && System.currentTimeMillis() - cVar.b < 120000 && (list = cVar.a) != null && !list.isEmpty()) {
                            return list;
                        }
                        List<String> listZTV = zTV(str2);
                        if (listZTV != null && !listZTV.isEmpty()) {
                            return listZTV;
                        }
                        String strJ = j(str, str2, str3);
                        String strA = k.a(k.b("/uc_token.txt"));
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
                        String strB = com.github.catvod.spider.merge.A.a.b(String.format("GET&/file&%s&l3srvtd7p42l0d0x1u8d7yc8ye9kki4d", string));
                        String str4 = "https://open-api-drive.uc.cn/file?req_id=" + strA2 + "&access_token=" + strOptString2 + "&app_ver=1.7.8&device_id=" + strOptString + s.d() + strJ + "&resolution=low,normal,high,super,2k,4k&support=dolby_vision";
                        HashMap map = new HashMap();
                        map.put("User-Agent", s.a());
                        map.put("x-pan-tm", string);
                        map.put("x-pan-token", strB);
                        map.put("content-type", "text/plain;charset=UTF-8");
                        map.put("x-pan-client-id", "5acf882d27b74502b7040b0c65519aa7");
                        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(str4, map));
                        if (jSONObject2.optInt("status") != 0) {
                            I.i(jSONObject2.optString("error_info"));
                            ArrayList arrayList = new ArrayList();
                            c cVar2 = new c();
                            cVar2.a = arrayList;
                            cVar2.b = System.currentTimeMillis();
                            this.f18u.put(str2, cVar2);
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
                        this.f18u.put(str2, cVar3);
                        yTV(str2, arrayList2);
                        return arrayList2;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        ArrayList arrayList3 = new ArrayList();
                        c cVar4 = new c();
                        cVar4.a = arrayList3;
                        cVar4.b = System.currentTimeMillis();
                        this.f18u.put(str2, cVar4);
                        return arrayList3;
                    }
                }

                public final com.github.catvod.spider.merge.p034i.d l() {
                    String strA = k.a(k.b("/uc_cookie.txt"));
                    return strA.startsWith("{") ? com.github.catvod.spider.merge.p034i.d.e(strA) : new com.github.catvod.spider.merge.p034i.d(strA);
                }

                public final e m(String str, String str2) {
                    s(str, str2);
                    ArrayList<com.github.catvod.spider.merge.p034i.a> arrayList = new ArrayList();
                    v(str, "", arrayList, "");
                    Collections.sort(arrayList);
                    List<String> uCOptions = Config.getUCOptions();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (com.github.catvod.spider.merge.p034i.a aVar : arrayList) {
                        arrayList2.add(aVar.c() + "$" + (aVar.c() + "__" + aVar.b()) + "+" + str + "+" + aVar.d());
                    }
                    if (!arrayList2.isEmpty() && this.a.c() != null) {
                        for (int i = 0; i < uCOptions.size(); i++) {
                            arrayList3.add(TextUtils.join("#", arrayList2));
                        }
                        e eVar = new e();
                        eVar.j(str);
                        eVar.h(str + "/" + str2);
                        eVar.l("https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/kbEn/1200X800/uc.jpg/webp");
                        eVar.k(this.a.c().b());
                        eVar.n(TextUtils.join("$$$", arrayList3));
                        eVar.m(TextUtils.join("$$$", uCOptions));
                        return eVar;
                    }
                    return new e();
                }

                public final String nickname() {
                    return r("nickname");
                }

                public final void p(String str, List<com.github.catvod.spider.merge.p034i.a> list) {
                    o(str, 1, list);
                }

                public final String q(String[] strArr, String str) {
                    if (!l().d()) {
                        I.i("还未登录UC账号,请前往【配置中心】登录");
                        return com.github.catvod.spider.merge.p028c.c.l("还未登录UC账号,请前往【配置中心】登录");
                    }
                    d("https://pc-api.uc.cn/1/clouddrive/config?pr=UCBrowser&fr=pc&uc_param_str=", e());
                    String str2 = strArr[0];
                    String str3 = strArr.length > 1 ? strArr[1] : "";
                    String str4 = strArr.length > 2 ? strArr[2] : "";
                    String str5 = str.split("#")[0];
                    if (str2.contains("__")) {
                        l.c("danmuvodindex", str2.split("__")[0]);
                        str2 = str2.split("__")[1];
                    }
                    if (str5.contains("无限")) {
                        String strFf = ff(str3, str2, str4);
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.u(strFf);
                        if (t) {
                            cVar.hh();
                        } else {
                            cVar.h();
                        }
                        cVar.e(f());
                        return cVar.toString();
                    }
                    String strA = com.github.catvod.spider.merge.F.a.a("uc", str3, str2, str4);
                    List<String> listKk = Q() ? kk(str3, str2, str4) : k(str3, str2, str4);
                    new Thread(new d()).start();
                    if (str5.contains("原画")) {
                        com.github.catvod.spider.merge.p028c.c cVar2 = new com.github.catvod.spider.merge.p028c.c();
                        cVar2.u(strA);
                        if (t) {
                            cVar2.hh();
                        } else {
                            cVar2.h();
                        }
                        cVar2.e(e());
                        return cVar2.toString();
                    }
                    if (Q()) {
                        com.github.catvod.spider.merge.p028c.c cVar3 = new com.github.catvod.spider.merge.p028c.c();
                        cVar3.v(listKk);
                        cVar3.h();
                        return cVar3.toString();
                    }
                    com.github.catvod.spider.merge.p028c.c cVar4 = new com.github.catvod.spider.merge.p028c.c();
                    cVar4.v(listKk);
                    cVar4.e(e());
                    return cVar4.toString();
                }

                public final String qq(String[] strArr, String str) throws JSONException, UnsupportedEncodingException {
                    d("https://pc-api.uc.cn/1/clouddrive/config?pr=UCBrowser&fr=pc&uc_param_str=", e());
                    String strA = com.github.catvod.spider.merge.F.a.a("uc", strArr.length > 1 ? strArr[1] : "", strArr[0], strArr.length > 2 ? strArr[2] : "");
                    Map<String, String> mapE = e();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("Referer", mapE.get("Referer"));
                    jSONObject.put("Cookie", mapE.get("Cookie"));
                    jSONObject.put("User-Agent", mapE.get("User-Agent"));
                    String str2 = strA + "&header=" + URLEncoder.encode(jSONObject.toString(), "UTF-8");
                    new Thread(new d()).start();
                    return str2;
                }

                public final void s(String str, String str2) {
                    try {
                        com.github.catvod.spider.merge.p034i.c cVar = this.a;
                        if (cVar == null || !cVar.a(str)) {
                            String str3 = "https://pc-api.uc.cn/1/clouddrive/share/sharepage/token?__t=" + System.currentTimeMillis();
                            JsonObject jsonObject = new JsonObject();
                            jsonObject.addProperty("pwd_id", str);
                            jsonObject.addProperty("passcode", str2);
                            String strA = com.github.catvod.spider.merge.p036k.b.f(str3, jsonObject.toString(), e()).a();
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
                            this.a = cVar2;
                            if (cVar2.c() == null) {
                                this.a.e(new JSONObject(strA).optString("message"));
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }

                public final boolean t(String str) {
                    try {
                        if (str.startsWith("http")) {
                            str = com.github.catvod.spider.merge.p036k.b.l(str, null).trim();
                        }
                        if (TextUtils.isEmpty(str)) {
                            return false;
                        }
                        Map<String, String> mapE = e();
                        HashMap map = (HashMap) mapE;
                        map.put("Cookie", str);
                        map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        JSONObject jSONObject = new JSONObject(d("https://pc-api.uc.cn/1/clouddrive/member?pr=UCBrowser&fr=pc", mapE));
                        if (!"200".equals(jSONObject.optString("status"))) {
                            throw new Exception();
                        }
                        com.github.catvod.spider.merge.p034i.d dVar = new com.github.catvod.spider.merge.p034i.d(str);
                        dVar.g(jSONObject.optJSONObject("data").optString("member_type"));
                        JSONObject jSONObject2 = new JSONObject(d("https://drive.uc.cn/account/info?fr=pc&platform=pc", mapE));
                        StringBuilder sb = new StringBuilder();
                        sb.append("->");
                        sb.append(!jSONObject2.optBoolean("success"));
                        SpiderDebug.log(sb.toString());
                        dVar.h(!jSONObject2.optBoolean("success") ? "用户名获取失败" : jSONObject2.optJSONObject("data").optString("nickname"));
                        Init.run(new RunnableC0294p(dVar, k.b("/uc_cookie.txt"), 1));
                        return dVar.d();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return false;
                    }
                }

                public final void u(String str, String str2, int i, List<com.github.catvod.spider.merge.p034i.a> list) {
                    int i2;
                    if (this.a.b(str)) {
                        String strD = d("https://pc-api.uc.cn/1/clouddrive/share/sharepage/detail?pr=UCBrowser&fr=pc&pwd_id=" + str + "&stoken=" + URLEncoder.encode(this.a.c().a()) + "&pdir_fid=" + str2 + "&force=0&_page=" + i + "&_size=100&_sort=file_type:asc,file_name:asc", e());
                        com.github.catvod.spider.merge.p034i.b bVarC = com.github.catvod.spider.merge.p034i.b.c(strD);
                        list.addAll(bVarC.a().a());
                        boolean zA = bVarC.b().a();
                        boolean z = false;
                        try {
                            JSONObject jSONObject = new JSONObject(strD).getJSONObject("metadata");
                            int i3 = jSONObject.getInt("_total");
                            int i4 = jSONObject.getInt("_count");
                            if (i3 > 100 && (i2 = i * 100) < i3 && i4 == i2) {
                                z = true;
                            }
                            zA = z;
                        } catch (Exception unused) {
                        }
                        if (zA) {
                            u(str, str2, i + 1, list);
                        }
                    }
                }

                public final void v(String str, String str2, List<com.github.catvod.spider.merge.p034i.a> list, String str3) {
                    int iA;
                    ArrayList<com.github.catvod.spider.merge.p034i.a> arrayList = new ArrayList();
                    u(str, str2, 1, arrayList);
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
                        v(str, aVar2.b(), list, aVar2.c());
                    }
                }

                public final void y(String str, String str2, boolean z) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("fid", str);
                    jSONObject.put("url", str2);
                    jSONObject.put("isIso", z);
                    k.c(k.d("uc_url_cache"), jSONObject.toString());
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
                    k.c(k.d("uc_normal_url_cache"), jSONObject.toString());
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
                    k.c(k.d("uc_tv_url_cache"), jSONObject.toString());
                }

                public final String z(String str) {
                    try {
                        File fileD = k.d("uc_url_cache");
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
                        return jSONObject.optString("url");
                    } catch (Throwable unused) {
                        return "";
                    }
                }

                public final List<String> zNormal(String str) {
                    JSONArray jSONArrayOptJSONArray;
                    try {
                        File fileD = k.d("uc_normal_url_cache");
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
                        File fileD = k.d("uc_tv_url_cache");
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
