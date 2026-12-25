            package com.github.catvod.spider.merge.p027b;

            import android.app.AlertDialog;
            import android.os.Build;
            import android.text.TextUtils;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.Init;
            import com.github.catvod.spider.merge.A.l;
            import com.github.catvod.spider.merge.p029d.y;
            import com.github.catvod.spider.merge.p038m.I;
            import com.github.catvod.spider.merge.p038m.k;
            import com.google.gson.Gson;
            import com.google.gson.GsonBuilder;
            import com.google.gson.annotations.SerializedName;
            import java.io.File;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.Calendar;
            import java.util.Collections;
            import java.util.Date;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.List;
            import java.util.Map;
            import java.util.concurrent.ScheduledExecutorService;
            import java.util.regex.Pattern;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class X {
                public static final /* synthetic */ int o = 0;
                private AlertDialog a;
                private ScheduledExecutorService b;
                public b c;
                CacheEntry cacheEntry;
                private final d d;
                private final String e;
                private final String f = "com.xunlei.downloadprovider";
                private final String g = "8.31.0.9726";
                private final ArrayList h = new ArrayList();
                private final HashMap i = new HashMap();
                private final HashMap j = new HashMap();
                private final HashMap k;
                private final HashMap l;
                private static final String n = "Xp6vsxz_7IYVw2BB";
                private static final Integer m = 200;

                class CacheEntry {
                    public String key;
                    public long timestamp = System.currentTimeMillis();
                    public String value;

                    CacheEntry(String str, String str2) {
                        this.key = str;
                        this.value = str2;
                    }
                }

                final class a {
                    static volatile X a = new X();
                }

                public final class b {

                    @SerializedName("username")
                    private String a;

                    @SerializedName("password")
                    private String b;

                    @SerializedName("captcha_token")
                    private String c;

                    @SerializedName("deviceid")
                    private String d;

                    @SerializedName("invite_code")
                    private String e;

                    @SerializedName("token_resp")
                    private c f;

                    @SerializedName("pdir_fid")
                    private String g;

                    @SerializedName("drive_about")
                    private String h;

                    @SerializedName("vip_expire")
                    private String i;

                    public static void c(final String str) {
                        Init.execute(new Runnable() { // from class: com.github.catvod.spider.merge.b.Xg
                            @Override // java.lang.Runnable
                            public final void run() {
                                Object obj = str;
                                X.m().getClass();
                                k.c(X.x(), (String) obj);
                            }
                        });
                    }

                    public final String a() {
                        return this.d;
                    }

                    public final c b() {
                        return this.f;
                    }

                    public final void d(String str) {
                        this.d = str;
                    }

                    public final void e(c cVar) {
                        this.f = cVar;
                    }

                    public final String f() {
                        return this.a;
                    }

                    public final void g(String str) {
                        this.a = str;
                    }

                    public final String toString() {
                        return new GsonBuilder().disableHtmlEscaping().create().toJson(this);
                    }
                }

                public final class c {

                    @SerializedName("token_type")
                    private String a;

                    @SerializedName("access_token")
                    private String b;

                    @SerializedName("refresh_token")
                    private String c;

                    @SerializedName("expires_in")
                    private Long d;

                    @SerializedName("sub")
                    private String e;

                    @SerializedName("expires_end")
                    private Long f;

                    @SerializedName("expires_at")
                    private String g;

                    @SerializedName("ua")
                    private String h;

                    public final String a() {
                        return this.b;
                    }

                    public final Long b() {
                        return this.f;
                    }

                    public final String c() {
                        return this.c;
                    }

                    public final String d() {
                        return this.e;
                    }

                    public final String e() {
                        return this.a;
                    }

                    public final String f() {
                        return this.h;
                    }

                    public final void g(String str) {
                        this.b = str;
                    }

                    public final void h(Long l) {
                        this.f = l;
                    }

                    public final void i(Long l) {
                        this.d = l;
                        Pattern pattern = Xf.a;
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(date);
                        calendar.add(13, l.intValue());
                        this.g = Xf.e.format(calendar.getTime());
                    }

                    public final void j(String str) {
                        this.c = str;
                    }

                    public final void k(String str) {
                        this.e = str;
                    }

                    public final void l(String str) {
                        this.a = str;
                    }

                    public final void m(String str) {
                        this.h = str;
                    }

                    public final String toString() {
                        return new GsonBuilder().disableHtmlEscaping().create().toJson(this);
                    }
                }

                public final class d {

                    @SerializedName("passCodeToken")
                    private f a;

                    public final f a() {
                        return this.a;
                    }

                    public final void b(f fVar) {
                        this.a = fVar;
                    }

                    public final String toString() {
                        return new GsonBuilder().disableHtmlEscaping().create().toJson(this);
                    }
                }

                public final class e implements Comparable<e> {

                    @SerializedName("kind")
                    private String a;

                    @SerializedName("id")
                    private String b;

                    @SerializedName("parent_id")
                    private String c;

                    @SerializedName("name")
                    private String d;

                    @SerializedName("size")
                    private Double e;
                    private String f;
                    private String g;
                    private String h;
                    private String i;
                    private String j;
                    private String k;
                    private String l;

                    public e(String str) {
                        this.b = str;
                    }

                    public final String a() {
                        if (!Xa.e(this.f)) {
                            return TextUtils.join("", Arrays.asList(this.d, j())).trim().replace("$", "").replace("#", "");
                        }
                        String strJ = j();
                        return TextUtils.join("", Arrays.asList("[", l.getFirstFiveOrDefault(this.f.replaceAll("\\{[^{}]*\\}|\\[[^\\[\\]]*\\]|\\([^()]*\\)|（[^（）]*）", "")), "]", l.format(this.d, ""), strJ)).trim().replace("$", "").replace("#", "");
                    }

                    public final String b() {
                        return this.g;
                    }

                    public final String c() {
                        return this.b;
                    }

                    @Override // java.lang.Comparable
                    public final int compareTo(e eVar) {
                        return k().compareTo(eVar.k());
                    }

                    public final String d() {
                        return this.j;
                    }

                    public final String e() {
                        return this.a;
                    }

                    public final String f() {
                        return this.k;
                    }

                    public final String g() {
                        return this.d;
                    }

                    public final String h() {
                        return this.c;
                    }

                    public final String i() {
                        return "Thunder://" + this.d + "|" + String.format("%.0f", this.e) + "|" + this.h;
                    }

                    public final String j() {
                        if (this.e.doubleValue() == 0.0d) {
                            return "";
                        }
                        return "[" + Xf.l(this.e.doubleValue()) + "]";
                    }

                    public final String k() {
                        return Xa.e(this.f) ? TextUtils.join(" ", Arrays.asList(this.f, l.format(this.d, ""))).trim() : TextUtils.join(" ", Collections.singletonList(l.format(this.d, ""))).trim();
                    }

                    public final String l() {
                        return this.i;
                    }

                    public final void m(String str) {
                        this.f = str;
                    }

                    public final void n(String str) {
                        this.g = str;
                    }

                    public final void o(String str) {
                        this.b = str;
                    }

                    public final void p(String str) {
                        this.h = str;
                    }

                    public final void q(String str) {
                        this.j = str;
                    }

                    public final void r(String str) {
                        this.a = str;
                    }

                    public final void s(String str) {
                        this.k = str;
                    }

                    public final void t(String str) {
                        this.d = str;
                    }

                    public final void u(String str) {
                        this.c = str;
                    }

                    public final void v(Double d) {
                        this.e = d;
                    }

                    public final void w(String str) {
                        this.i = str;
                    }

                    public final String x() {
                        return this.l;
                    }

                    public final void y(String str) {
                        this.l = str;
                    }

                    public final String z() {
                        return this.f;
                    }
                }

                public final class f {

                    @SerializedName("pass_code_token")
                    private String a;
                    private String b;
                    private Long c;

                    public final String a() {
                        return this.a;
                    }

                    public final String b() {
                        return this.b;
                    }

                    public final Long c() {
                        return this.c;
                    }

                    public final void d(String str) {
                        this.a = str;
                    }

                    public final void e(String str) {
                        this.b = str;
                    }

                    public final void f(Long l) {
                        this.c = l;
                    }
                }

                public X() {
                    b bVar;
                    d dVar = (d) new GsonBuilder().disableHtmlEscaping().create().fromJson(k.a(p()), d.class);
                    this.d = dVar == null ? new d() : dVar;
                    try {
                        bVar = (b) new Gson().fromJson(k.a(x()), b.class);
                    } catch (Exception unused) {
                        bVar = null;
                    }
                    this.c = bVar == null ? new b() : bVar;
                    this.e = k();
                    this.h.add("9uJNVj/wLmdwKrJaVj/omlQ");
                    this.h.add("Oz64Lp0GigmChHMf/6TNfxx7O9PyopcczMsnf");
                    this.h.add("Eb+L7Ce+Ej48u");
                    this.h.add("jKY0");
                    this.h.add("ASr0zCl6v8W4aidjPK5KHd1Lq3t+vBFf41dqv5+fnOd");
                    this.h.add("wQlozdg6r1qxh0eRmt3QgNXOvSZO6q/GXK");
                    this.h.add("gmirk+ciAvIgA/cxUUCema47jr/YToixTT+Q6O");
                    this.h.add("5IiCoM9B1/788ntB");
                    this.h.add("P07JH0h6qoM6TSUAK2aL9T5s2QBVeY9JWvalf");
                    this.h.add("+oK0AN");
                    this.k = new HashMap();
                    this.l = new HashMap();
                    P();
                }

                private void G(String str, String str2, e eVar, ArrayList arrayList, ArrayList arrayList2, String str3, boolean z, boolean z2) {
                    int i = 0;
                    try {
                        String strL = l(i("GET:/drive/v1/share/detail"));
                        if (Xa.c(strL)) {
                            return;
                        }
                        HashMap<String, String> mapR = r();
                        mapR.put("x-captcha-token", strL);
                        String strL2 = com.github.catvod.spider.merge.p036k.b.l(String.format("https://api-pan.xunlei.com/drive/v1/share/detail?limit=%s&thumbnail_size=SIZE_LARGE&share_id=%s&parent_id=%s&page_token=%s&pass_code_token=%s", m, str, eVar.c(), str3, URLEncoder.encode(str2)), mapR);
                        SpiderDebug.log("detailStr:" + strL2);
                        JSONObject jSONObject = new JSONObject(strL2);
                        if (jSONObject.has("error")) {
                            com.github.catvod.spider.merge.A.a.b(new Xd(jSONObject, 0));
                            return;
                        }
                        if (!jSONObject.getString("share_status").equalsIgnoreCase("OK")) {
                            com.github.catvod.spider.merge.A.a.b(new Xd(jSONObject, 2));
                            return;
                        }
                        JSONArray jSONArray = jSONObject.getJSONArray("files");
                        ArrayList arrayList3 = new ArrayList();
                        while (i < jSONArray.length()) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            jSONObject2.optString("mime_type");
                            String strOptString = jSONObject2.optString("kind");
                            boolean zContains = strOptString.contains("folder");
                            boolean zContains2 = strOptString.contains("file");
                            String strOptString2 = jSONObject2.optString("parent_id");
                            String strOptString3 = jSONObject2.optString("id");
                            String strOptString4 = jSONObject2.optString("name");
                            String strOptString5 = jSONObject2.optString("hash");
                            JSONArray jSONArray2 = jSONArray;
                            String strOptString6 = jSONObject2.optString("thumbnail_link");
                            String strOptString7 = jSONObject2.optString("icon_link");
                            JSONObject jSONObject3 = jSONObject;
                            String strOptString8 = jSONObject2.optString("modified_time");
                            int i2 = i;
                            double d2 = jSONObject2.getDouble("size");
                            e eVar2 = new e(strOptString2);
                            eVar2.o(strOptString3);
                            eVar2.t(strOptString4);
                            eVar2.v(Double.valueOf(d2));
                            eVar2.u(strOptString2);
                            eVar2.p(strOptString5);
                            eVar2.r(strOptString);
                            eVar2.w(strOptString6);
                            eVar2.q(strOptString7);
                            eVar2.s(strOptString8);
                            if (zContains) {
                                eVar2.y(strOptString4);
                                if (z2) {
                                    arrayList.add(eVar2);
                                }
                                if (z) {
                                    arrayList3.add(eVar2);
                                }
                            } else if (zContains2) {
                                if (Xf.m(strOptString4)) {
                                    eVar2.y(eVar.x());
                                    eVar2.m(eVar.g());
                                    arrayList.add(eVar2);
                                }
                            } else if (Xf.n(Xf.i(strOptString4))) {
                                eVar2.n(Xf.i(strOptString4));
                                arrayList2.add(eVar2);
                            }
                            i = i2 + 1;
                            jSONArray = jSONArray2;
                            jSONObject = jSONObject3;
                        }
                        JSONObject jSONObject4 = jSONObject;
                        if (Xa.e(jSONObject4.getString("next_page_token"))) {
                            G(str, str2, eVar, arrayList, arrayList2, jSONObject4.getString("next_page_token"), z, z2);
                        }
                        if (z) {
                            Iterator it = arrayList3.iterator();
                            while (it.hasNext()) {
                                G(str, str2, (e) it.next(), arrayList, arrayList2, "", z, z2);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }

                public static String a() {
                    return "ANDROID-com.xunlei.downloadprovider/25.0.6.30 netWorkType/WIFI appid/40 deviceName/" + b(Build.MANUFACTURER) + "_" + b(Build.DEVICE) + " deviceModel/" + b(Build.MODEL) + " OSVersion/" + b(Build.VERSION.RELEASE) + " protocolVersion/301 platformVersion/10 sdkVersion/513006 Oauth2Client/0.9 (Linux 4_14_186-g844fd19c60e0) (JAVA 0)";
                }

                public static String b(String str) {
                    return TextUtils.isEmpty(str) ? "Android" : str;
                }

                public static X m() {
                    return a.a;
                }

                public static File p() {
                    return k.b("free_thunder");
                }

                private String r(String str) {
                    try {
                        return new JSONObject(k.a(x())).optString(str);
                    } catch (Exception unused) {
                        return "";
                    }
                }

                private f s(String str, String str2) {
                    final d dVar = this.d;
                    f fVarA = dVar.a();
                    if (fVarA != null && str.equals(fVarA.b())) {
                        Long lC = fVarA.c();
                        if (lC == null) {
                            lC = 0L;
                        }
                        if (System.currentTimeMillis() <= lC.longValue()) {
                            return fVarA;
                        }
                    }
                    try {
                        String strL = l(i("GET:/drive/v1/share"));
                        if (Xa.c(strL)) {
                            return null;
                        }
                        HashMap<String, String> mapR = r();
                        mapR.put("x-captcha-token", strL);
                        String strL2 = com.github.catvod.spider.merge.p036k.b.l(String.format("https://api-pan.xunlei.com/drive/v1/share?limit=%s&thumbnail_size=SIZE_LARGE&share_id=%s&parent_id=%s&page_token=%s&pass_code=%s", m, str, "", "", str2), mapR);
                        SpiderDebug.log("detailStr:" + strL2);
                        JSONObject jSONObject = new JSONObject(strL2);
                        if (jSONObject.has("error")) {
                            com.github.catvod.spider.merge.A.a.b(new Xd(jSONObject, 0));
                            return null;
                        }
                        if (!jSONObject.getString("share_status").equalsIgnoreCase("OK")) {
                            com.github.catvod.spider.merge.A.a.b(new Xd(jSONObject, 1));
                            return null;
                        }
                        String string = jSONObject.getString("pass_code_token");
                        if (Xa.c(string)) {
                            return null;
                        }
                        f fVar = new f();
                        fVar.d(string);
                        fVar.f(Long.valueOf(System.currentTimeMillis() + 7200000));
                        fVar.e(str);
                        dVar.b(fVar);
                        Init.execute(new Runnable() { // from class: com.github.catvod.spider.merge.b.Xi
                            @Override // java.lang.Runnable
                            public final void run() {
                                X.d dVar2 = (X.d) dVar;
                                dVar2.getClass();
                                X.m().getClass();
                                k.c(X.p(), dVar2.toString());
                            }
                        });
                        return fVar;
                    } catch (Exception unused) {
                        return null;
                    }
                }

                private String u(String str, String str2) {
                    try {
                        String strL = l(i("GET:/drive/v1/tasks/" + str));
                        if (Xa.c(strL)) {
                            return null;
                        }
                        HashMap<String, String> mapO = o();
                        mapO.put("x-captcha-token", strL);
                        String strL2 = com.github.catvod.spider.merge.p036k.b.l("https://api-pan.xunlei.com/drive/v1/tasks/" + str, mapO);
                        SpiderDebug.log("taskStr:" + strL2);
                        JSONObject jSONObject = new JSONObject(strL2);
                        if (jSONObject.getString("phase").equalsIgnoreCase("PHASE_TYPE_COMPLETE")) {
                            return new JSONObject(jSONObject.getJSONObject("params").getString("trace_file_ids")).getString(str2);
                        }
                    } catch (Exception unused) {
                    }
                    return null;
                }

                private String v(String str, String str2, String str3) {
                    try {
                        f fVarS = s(str, str3);
                        if (fVarS == null) {
                            return null;
                        }
                        String strA = fVarS.a();
                        String strL = l(i("POST:/drive/v1/share/restore"));
                        if (Xa.c(strL)) {
                            return null;
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("pass_code_token", strA);
                        jSONObject.put("share_id", str);
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(str2);
                        jSONObject.put("file_ids", jSONArray);
                        jSONObject.put("parent_id", "");
                        jSONObject.put("specify_parent_id", true);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("trace_file_ids", str2);
                        jSONObject.put("params", jSONObject2);
                        jSONObject.put("ancestor_ids", new JSONArray());
                        String string = jSONObject.toString();
                        HashMap<String, String> mapO = o();
                        mapO.put("x-captcha-token", strL);
                        String strH = com.github.catvod.spider.merge.p036k.b.h("https://api-pan.xunlei.com/drive/v1/share/restore", string, mapO);
                        SpiderDebug.log("restoreStr:" + strH);
                        JSONObject jSONObject3 = new JSONObject(strH);
                        if (jSONObject3.has("error")) {
                            com.github.catvod.spider.merge.A.a.b(new Xd(jSONObject3, 0));
                            return null;
                        }
                        if (jSONObject3.getString("share_status").equalsIgnoreCase("OK")) {
                            return jSONObject3.getString("restore_task_id");
                        }
                        com.github.catvod.spider.merge.A.a.b(new Xd(jSONObject3, 1));
                        return null;
                    } catch (Exception unused) {
                        return null;
                    }
                }

                public static File x() {
                    return k.b("/xunlei.txt");
                }

                private String z(String str) {
                    try {
                        JSONObject jSONObject = new JSONObject(F(str));
                        if (jSONObject.has("error")) {
                            return null;
                        }
                        return jSONObject.getString("web_content_link");
                    } catch (Exception unused) {
                        return null;
                    }
                }

                public final com.github.catvod.spider.merge.p028c.e A(String str, String str2) {
                    f fVarS = s(str, str2);
                    if (fVarS == null) {
                        return new com.github.catvod.spider.merge.p028c.e();
                    }
                    String strA = fVarS.a();
                    ArrayList<e> arrayList = new ArrayList();
                    G(str, strA, new e(""), arrayList, new ArrayList(), "", true, false);
                    Collections.sort(arrayList);
                    List listAsList = Arrays.asList("迅雷原画");
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    String strZ = "";
                    for (e eVar : arrayList) {
                        strZ = eVar.z();
                        arrayList2.add(eVar.a() + "$" + eVar.a() + "__" + str + "+" + eVar.c() + "+" + eVar.h() + "+" + eVar.i() + "+" + str2);
                    }
                    for (int i = 0; i < listAsList.size(); i++) {
                        arrayList3.add(TextUtils.join("#", arrayList2));
                    }
                    com.github.catvod.spider.merge.p028c.e eVar2 = new com.github.catvod.spider.merge.p028c.e();
                    eVar2.j(str);
                    eVar2.l("https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260623/4oPO/1200X800/xunlei.jpg/webp");
                    if (strZ == null) {
                        strZ = "";
                    }
                    eVar2.k(strZ);
                    eVar2.n(TextUtils.join("$$$", arrayList3));
                    eVar2.m(TextUtils.join("$$$", listAsList));
                    return eVar2;
                }

                public final String F(String str) {
                    String strL = l(i("GET:/drive/v1/files/" + str));
                    if (Xa.c(strL)) {
                        return null;
                    }
                    HashMap<String, String> mapO = o();
                    mapO.put("x-captcha-token", strL);
                    return com.github.catvod.spider.merge.p036k.b.l("https://api-pan.xunlei.com/drive/v1/files/" + str + "?_magic=2021&usage=PLAY&thumbnail_size=SIZE_LARGE", mapO);
                }

                public final String J(String[] strArr, String str) {
                    if (TextUtils.isEmpty(m().j())) {
                        I.i("还未登录迅雷账号,请前往【配置中心】登录");
                        return com.github.catvod.spider.merge.p028c.c.l("还未登录迅雷账号,请前往【配置中心】登录");
                    }
                    String str2 = strArr[0];
                    String str3 = strArr[1];
                    String str4 = strArr[2];
                    String str5 = strArr[3];
                    String str6 = strArr[4];
                    if (str2.contains("__")) {
                        String[] strArrSplit = str2.split("__");
                        com.github.catvod.spider.merge.p038m.l.c("danmuvodindex", strArrSplit[0]);
                        str2 = strArrSplit[1];
                    }
                    String strA = com.github.catvod.spider.merge.F.a.a("xunlei", str2, str3, str6 == null ? "" : str6);
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    cVar.u(strA);
                    cVar.h();
                    cVar.m19e((Map) r());
                    return cVar.toString();
                }

                public void P() {
                    b bVar = this.c;
                    try {
                        c cVarB = bVar.b();
                        String strC = cVarB.c();
                        if (Xa.c(strC)) {
                            return;
                        }
                        if (System.currentTimeMillis() / 1000 < cVarB.b().longValue()) {
                            return;
                        }
                        SpiderDebug.log("迅雷token已过期，准备刷新");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("client_id", n);
                        jSONObject.put("grant_type", "refresh_token");
                        jSONObject.put("refresh_token", strC);
                        String strH = com.github.catvod.spider.merge.p036k.b.h("https://xluser-ssl.xunlei.com/v1/auth/token", jSONObject.toString(), r());
                        if (Xa.c(strH)) {
                            return;
                        }
                        JSONObject jSONObject2 = new JSONObject(strH);
                        if (jSONObject2.has("error")) {
                            SpiderDebug.log("迅雷token已过期，请重新扫码");
                            return;
                        }
                        String string = jSONObject2.getString("token_type");
                        String string2 = jSONObject2.getString("access_token");
                        String string3 = jSONObject2.getString("refresh_token");
                        String string4 = jSONObject2.getString("sub");
                        long j = jSONObject2.getLong("expires_in");
                        if (!Xa.e(string) || !Xa.e(string2)) {
                            I.i("迅雷token已过期，请重新扫码");
                            return;
                        }
                        c cVarB2 = bVar.b();
                        if (cVarB2 == null) {
                            cVarB2 = new c();
                        }
                        cVarB2.l(string);
                        cVarB2.g(string2);
                        cVarB2.j(string3);
                        cVarB2.k(string4);
                        cVarB2.i(Long.valueOf(j));
                        cVarB2.h(Long.valueOf(((System.currentTimeMillis() / 1000) + j) - 1800));
                        bVar.e(cVarB2);
                        k.c(x(), bVar.toString());
                    } catch (Exception unused) {
                    }
                }

                public final JSONObject i(String str) throws JSONException {
                    c cVarB;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("action", str);
                    String str2 = n;
                    jSONObject.put("client_id", str2);
                    String str3 = this.e;
                    jSONObject.put("device_id", str3);
                    JSONObject jSONObject2 = new JSONObject();
                    Long lValueOf = Long.valueOf(System.currentTimeMillis());
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a(str2);
                    String str4 = this.g;
                    sbA.append(str4);
                    String str5 = this.f;
                    sbA.append(str5);
                    sbA.append(str3);
                    sbA.append(lValueOf);
                    String string = sbA.toString();
                    Iterator it = this.h.iterator();
                    while (it.hasNext()) {
                        string = I.a(string + ((String) it.next()));
                    }
                    jSONObject2.put("captcha_sign", "1." + string);
                    jSONObject2.put("client_version", str4);
                    jSONObject2.put("package_name", str5);
                    jSONObject2.put("timestamp", String.valueOf(lValueOf));
                    b bVar = this.c;
                    String strD = (bVar == null || (cVarB = bVar.b()) == null) ? null : cVarB.d();
                    if (strD == null) {
                        strD = "";
                    }
                    jSONObject2.put("user_id", strD);
                    jSONObject.put("meta", jSONObject2);
                    return jSONObject;
                }

                public final String j() {
                    String strR = r("token_resp");
                    if (TextUtils.isEmpty(strR)) {
                        return "";
                    }
                    try {
                        return TextUtils.isEmpty(new JSONObject(strR).optString("access_token")) ? "" : strR;
                    } catch (Exception e2) {
                        return "";
                    }
                }

                public final void j(String str) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(str);
                    jSONObject.put("ids", jSONArray);
                    String string = jSONObject.toString();
                    HashMap<String, String> mapO = o();
                    String strL = l(i("POST:/drive/v1/files:batchDelete"));
                    if (Xa.c(strL)) {
                        return;
                    }
                    mapO.put("x-captcha-token", strL);
                    SpiderDebug.log("删除文件响应信息=" + com.github.catvod.spider.merge.p036k.b.h("https://api-pan.xunlei.com/drive/v1/files:batchDelete", string, mapO));
                }

                public final String k() {
                    return r("deviceid");
                }

                public final String l() {
                    String strR = r("token_resp");
                    if (TextUtils.isEmpty(strR)) {
                        return "";
                    }
                    try {
                        String strOptString = new JSONObject(strR).optString("access_token");
                        if (TextUtils.isEmpty(strOptString)) {
                            return "";
                        }
                        return "Bearer " + strOptString;
                    } catch (Exception e2) {
                        return "";
                    }
                }

                public final String l(JSONObject jSONObject) {
                    Long l;
                    try {
                        String string = jSONObject.getString("action");
                        HashMap map = this.i;
                        boolean zContainsKey = map.containsKey(string);
                        HashMap map2 = this.j;
                        if (zContainsKey && map2.containsKey(string) && (l = (Long) map.get(string)) != null && System.currentTimeMillis() <= l.longValue()) {
                            return (String) map2.get(string);
                        }
                        String strH = com.github.catvod.spider.merge.p036k.b.h("https://xluser-ssl.xunlei.com/v1/shield/captcha/init", jSONObject.toString(), r());
                        if (Xa.c(strH)) {
                            return null;
                        }
                        JSONObject jSONObject2 = new JSONObject(strH);
                        String string2 = jSONObject2.getString("captcha_token");
                        map.put(string, Long.valueOf((((long) (jSONObject2.getInt("expires_in") - 30)) * 1000) + System.currentTimeMillis()));
                        map2.put(string, string2);
                        return string2;
                    } catch (Exception unused) {
                        return null;
                    }
                }

                public final HashMap<String, String> o() {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("User-Agent", a());
                    map.put("Referer", "https://pan.xunlei.com/");
                    map.put("Origin", "https://pan.xunlei.com");
                    map.put("X-Client-Id", n);
                    map.put("X-Device-Id", this.e);
                    map.put("Authorization", l());
                    SpiderDebug.log("auth headers>>>>" + map);
                    return map;
                }

                public final String q(String str, String str2, String str3) {
                    try {
                        CacheEntry cacheEntry = this.cacheEntry;
                        if (cacheEntry != null && cacheEntry.key.equals(str2)) {
                            String str4 = cacheEntry.value;
                            if (Xa.e(str4)) {
                                if (System.currentTimeMillis() - cacheEntry.timestamp < 120000) {
                                    return str4;
                                }
                                this.cacheEntry = null;
                            }
                        }
                        String strV = v(str, str2, str3);
                        if (Xa.c(strV)) {
                            return null;
                        }
                        final String strU = "";
                        for (int i = 50; i >= 0; i--) {
                            strU = u(strV, str2);
                            if (Xa.e(strU)) {
                                break;
                            }
                            Thread.sleep(200L);
                        }
                        if (Xa.c(strU)) {
                            return null;
                        }
                        String strZ = z(strU);
                        if (strZ == null) {
                            return "";
                        }
                        if (Xa.e(strZ)) {
                            this.cacheEntry = new CacheEntry(str2, strZ);
                        }
                        com.github.catvod.spider.merge.A.a.b(new Runnable() { // from class: com.github.catvod.spider.merge.b.Xh
                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    ((X) this).j((String) strU);
                                } catch (Exception unused) {
                                }
                            }
                        });
                        return strZ;
                    } catch (Exception unused) {
                        return "";
                    }
                }

                public final HashMap<String, String> r() {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("User-Agent", a());
                    map.put("Referer", "https://pan.xunlei.com/");
                    map.put("Origin", "https://pan.xunlei.com");
                    map.put("X-Client-Id", n);
                    map.put("X-Device-Id", this.e);
                    SpiderDebug.log("headers>>>>" + map);
                    return map;
                }

                public final boolean t(String str) {
                    y yVar;
                    try {
                        if (TextUtils.isEmpty(str) || (yVar = (y) new Gson().fromJson(str, y.class)) == null || !yVar.d()) {
                            return false;
                        }
                        String lowerCase = Xb.b("a0A0b1B2c1C3d2D1e3E2f4F3g5G7h4H6i5Ij4J9k5K6l6Lm7M7n8N8o9Op0PqQrRsStTuUv9VwWxXy8YzZ").toLowerCase();
                        this.e = lowerCase;
                        HashMap map = new HashMap();
                        map.put("Authorization", yVar.a());
                        map.put("User-Agent", a());
                        String strL = com.github.catvod.spider.merge.p036k.b.l("https://xluser-ssl.xunlei.com/v1/user/me", map);
                        String strOptString = null;
                        if (!TextUtils.isEmpty(strL)) {
                            JSONObject jSONObject = new JSONObject(strL);
                            yVar.k(jSONObject.optString("sub"));
                            strOptString = jSONObject.optString("name");
                        }
                        yVar.p((System.currentTimeMillis() / 1000) + 7200);
                        String strE = yVar.e();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("token_resp", new JSONObject(strE));
                        jSONObject2.put("deviceid", lowerCase);
                        if (!TextUtils.isEmpty(strOptString)) {
                            jSONObject2.put("username", strOptString);
                        }
                        k.c(k.b("/xunlei.txt"), jSONObject2.toString());
                        return true;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return false;
                    }
                }
            }
