            package com.github.catvod.spider.merge.p027b;

            import android.app.Dialog;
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
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.Collections;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.List;
            import java.util.Map;
            import java.util.concurrent.ScheduledExecutorService;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class G {
                private Dialog a;
                private ScheduledExecutorService b;
                public b d;
                private final d e;
                public String f;
                private final HashMap l;
                private final HashMap m;
                private static final String o = "aMe_SVSlkrbQXpUT";
                private static final Integer n = 50;
                private final HashMap c = new HashMap();
                private final String g = "";
                private final String h = "";
                private final ArrayList i = new ArrayList();
                private final HashMap j = new HashMap();
                private final HashMap k = new HashMap();

                public class a {
                    static volatile G a = new G();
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
                        Init.execute(new Runnable() { // from class: com.github.catvod.spider.merge.b.Gg
                            @Override // java.lang.Runnable
                            public final void run() {
                                Object obj = str;
                                G.r().getClass();
                                k.c(G.v(), (String) obj);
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
                        this.g = Gf.d(l);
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

                    @SerializedName("fileId")
                    private String a;

                    @SerializedName("fileName")
                    private String b;

                    @SerializedName("parentId")
                    private String c;

                    @SerializedName("depth")
                    private Integer d;

                    @SerializedName("resType")
                    private Integer e;

                    @SerializedName("ctime")
                    private long f;

                    @SerializedName("utime")
                    private long g;

                    @SerializedName("fileSize")
                    private Double h;

                    @SerializedName("thumbnail")
                    private String i;
                    private String j;
                    private String k;
                    private String l;

                    public e(String str) {
                        this.a = str;
                    }

                    public final String a() {
                        if (!Ga.d(this.j)) {
                            return TextUtils.join("", Arrays.asList(i(), this.b)).trim().replace("$", "").replace("#", "");
                        }
                        String strI = i();
                        return TextUtils.join("", Arrays.asList("[", l.getFirstFiveOrDefault(this.j.replaceAll("\\{[^{}]*\\}|\\[[^\\[\\]]*\\]|\\([^()]*\\)|（[^（）]*）", "")), "]", l.format(this.b, ""), strI)).trim().replace("$", "").replace("#", "");
                    }

                    public final String b() {
                        return this.k;
                    }

                    public final String c() {
                        return this.a;
                    }

                    @Override // java.lang.Comparable
                    public final int compareTo(e eVar) {
                        return j().compareTo(eVar.j());
                    }

                    public final String d() {
                        return this.b;
                    }

                    public final String e() {
                        String strSubstring;
                        int iIndexOf;
                        int i = 0;
                        if (Gf.b((CharSequence) this.l) && Ga.d(this.i) && this.i.contains("screenshot-thumbnails")) {
                            String str = this.i;
                            Object[] objArr = {str, "/screenshot-thumbnails/", "/"};
                            while (true) {
                                strSubstring = null;
                                if (i >= 3) {
                                    int iIndexOf2 = str.indexOf("/screenshot-thumbnails/");
                                    if (iIndexOf2 != -1 && (iIndexOf = str.indexOf("/", "/screenshot-thumbnails/".length() + iIndexOf2)) != -1) {
                                        strSubstring = str.substring("/screenshot-thumbnails/".length() + iIndexOf2, iIndexOf);
                                        break;
                                    }
                                    break;
                                    break;
                                }
                                if (objArr[i] == null) {
                                    break;
                                }
                                i++;
                            }
                            if (Ga.d(strSubstring)) {
                                this.l = strSubstring;
                            }
                        }
                        return this.l;
                    }

                    public final String f() {
                        return this.c;
                    }

                    public final String g() {
                        return e();
                    }

                    public final Integer h() {
                        return this.e;
                    }

                    public final String i() {
                        if (this.h.doubleValue() == 0.0d) {
                            return "";
                        }
                        return "[" + Gf.l(this.h.doubleValue()) + "]";
                    }

                    public final String j() {
                        return Ga.d(this.j) ? TextUtils.join(" ", Arrays.asList(this.j, l.format(this.b, ""))).trim() : TextUtils.join(" ", Collections.singletonList(l.format(this.b, ""))).trim();
                    }

                    public final String k() {
                        return this.i;
                    }

                    public final long l() {
                        return this.g;
                    }

                    public final void m(String str) {
                        this.j = str;
                    }

                    public final void n(String str) {
                        this.k = str;
                    }

                    public final void o(String str) {
                        this.a = str;
                    }

                    public final void p(String str) {
                        this.b = str;
                    }

                    public final void q(String str) {
                        this.c = str;
                    }

                    public final void r(Integer num) {
                        this.e = num;
                    }

                    public final void s(Double d) {
                        this.h = d;
                    }

                    public final void t(String str) {
                        this.i = str;
                    }

                    public final void u(long j) {
                        this.g = j;
                    }

                    public final String z() {
                        return this.j;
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

                public G() {
                    b bVar;
                    d dVar = (d) new GsonBuilder().disableHtmlEscaping().create().fromJson(k.a(u()), d.class);
                    this.e = dVar == null ? new d() : dVar;
                    try {
                        bVar = (b) new Gson().fromJson(k.a(v()), b.class);
                    } catch (Exception unused) {
                        bVar = null;
                    }
                    this.d = bVar == null ? new b() : bVar;
                    this.f = x();
                    this.i.add("9uJNVj/wLmdwKrJaVj/omlQ");
                    this.i.add("Oz64Lp0GigmChHMf/6TNfxx7O9PyopcczMsnf");
                    this.i.add("Eb+L7Ce+Ej48u");
                    this.i.add("jKY0");
                    this.i.add("ASr0zCl6v8W4aidjPK5KHd1Lq3t+vBFf41dqv5+fnOd");
                    this.i.add("wQlozdg6r1qxh0eRmt3QgNXOvSZO6q/GXK");
                    this.i.add("gmirk+ciAvIgA/cxUUCema47jr/YToixTT+Q6O");
                    this.i.add("5IiCoM9B1/788ntB");
                    this.i.add("P07JH0h6qoM6TSUAK2aL9T5s2QBVeY9JWvalf");
                    this.i.add("+oK0AN");
                    this.l = new HashMap();
                    this.m = new HashMap();
                    P();
                }

                private void K(String str, e eVar, ArrayList arrayList, ArrayList arrayList2, Integer num, boolean z, boolean z2, boolean z3) {
                    try {
                        HashMap<String, String> mapT = t();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("accessToken", str);
                        int i = 1;
                        int iIntValue = num.intValue() - 1;
                        Integer num2 = n;
                        jSONObject.put("cursor", iIntValue * num2.intValue());
                        jSONObject.put("orderBy", 0);
                        jSONObject.put("pageSize", num2);
                        jSONObject.put("parentId", eVar.c());
                        jSONObject.put("sortType", 0);
                        String strH = com.github.catvod.spider.merge.p036k.b.h("https://api.guangyapan.com/userres/v1/get_share_page_files_list", jSONObject.toString(), mapT);
                        SpiderDebug.log("detailStr:" + strH);
                        JSONObject jSONObject2 = new JSONObject(strH);
                        if (jSONObject2.getString("msg").equalsIgnoreCase("success")) {
                            JSONObject jSONObject3 = jSONObject2.getJSONObject("data");
                            JSONArray jSONArray = jSONObject3.getJSONArray("list");
                            ArrayList arrayList3 = new ArrayList();
                            int i2 = 0;
                            while (i2 < jSONArray.length()) {
                                JSONObject jSONObject4 = jSONArray.getJSONObject(i2);
                                int iOptInt = jSONObject4.optInt("resType");
                                boolean z4 = iOptInt == 2;
                                boolean z5 = iOptInt == i;
                                String strOptString = jSONObject4.optString("parentId");
                                String strOptString2 = jSONObject4.optString("fileId");
                                String strOptString3 = jSONObject4.optString("fileName");
                                String strOptString4 = jSONObject4.optString("thumbnail");
                                JSONArray jSONArray2 = jSONArray;
                                long jOptLong = jSONObject4.optLong("utime");
                                double dOptDouble = jSONObject4.optDouble("fileSize");
                                e eVar2 = new e(strOptString);
                                eVar2.o(strOptString2);
                                eVar2.p(strOptString3);
                                eVar2.s(Double.valueOf(dOptDouble));
                                eVar2.q(strOptString);
                                eVar2.r(Integer.valueOf(iOptInt));
                                eVar2.t(strOptString4);
                                eVar2.u(jOptLong);
                                if (z4) {
                                    if (z2) {
                                        arrayList.add(eVar2);
                                    }
                                    if (z) {
                                        arrayList3.add(eVar2);
                                    }
                                } else if (!z5) {
                                    if (Gf.o(Gf.i(strOptString3))) {
                                        eVar2.n(Gf.i(strOptString3));
                                        arrayList2.add(eVar2);
                                    }
                                    i2++;
                                    jSONArray = jSONArray2;
                                    i = 1;
                                } else if (Gf.n(strOptString3)) {
                                    eVar2.m(eVar.d());
                                    arrayList.add(eVar2);
                                }
                                i2++;
                                jSONArray = jSONArray2;
                                i = 1;
                            }
                            if (z3 && jSONObject3.optBoolean("hasMore")) {
                                K(str, eVar, arrayList, arrayList2, Integer.valueOf(num.intValue() + 1), z, z2, z3);
                            }
                            if (z) {
                                Iterator it = arrayList3.iterator();
                                while (it.hasNext()) {
                                    K(str, (e) it.next(), arrayList, arrayList2, 1, z, z2, z3);
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                }

                private String createDir() {
                    try {
                        HashMap<String, String> mapT = t();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("sortType", (Object) 1);
                        jSONObject.put("resType", (Object) 0);
                        jSONObject.put("orderBy", (Object) 0);
                        jSONObject.put("pageSize", (Object) 50);
                        jSONObject.put("page", (Object) 0);
                        jSONObject.put("dirType", (Object) 0);
                        jSONObject.put("parentId", "");
                        jSONObject.put("fileTypes", new JSONArray());
                        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.h("https://api.guangyapan.com/userres/v1/file/get_file_list", jSONObject.toString(), mapT));
                        if (!jSONObject2.optString("msg").equalsIgnoreCase("success")) {
                            return "";
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObject2.getJSONObject("data").optJSONArray("list");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i);
                                if (jSONObject3.optString("fileName").equals("GuangYa")) {
                                    String strOptString = jSONObject3.optString("fileId");
                                    if (!Gf.b((CharSequence) strOptString) && "null".equalsIgnoreCase(strOptString)) {
                                        break;
                                    }
                                    return strOptString;
                                }
                            }
                        }
                        return createDirInternal();
                    } catch (Exception unused) {
                        return "";
                    }
                }

                private String createDirInternal() {
                    try {
                        HashMap<String, String> mapT = t();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("parentId", "");
                        jSONObject.put("dirName", "GuangYa");
                        jSONObject.put("fileName", "GuangYa");
                        jSONObject.put("failIfNameExist", false);
                        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.h("https://api.guangyapan.com/userres/v1/file/create_dir", jSONObject.toString(), mapT));
                        return !jSONObject2.optString("msg").equalsIgnoreCase("success") ? "" : jSONObject2.getJSONObject("data").optString("fileId");
                    } catch (Exception unused) {
                        return "";
                    }
                }

                public static void g(long j) {
                    try {
                        Thread.sleep(j);
                    } catch (Exception unused) {
                    }
                }

                private String getDownloadUrl(String str) {
                    try {
                        HashMap<String, String> mapT = t();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("fileId", str);
                        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.h("https://api.guangyapan.com/userres/v1/get_res_download_url", jSONObject.toString(), mapT));
                        return !jSONObject2.optString("msg").equalsIgnoreCase("success") ? "" : jSONObject2.getJSONObject("data").optString("signedURL");
                    } catch (Exception unused) {
                        return "";
                    }
                }

                private boolean getFileList(String str) {
                    try {
                        HashMap<String, String> mapT = t();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("parentId", str);
                        jSONObject.put("page", (Object) 0);
                        jSONObject.put("pageSize", (Object) 50);
                        jSONObject.put("orderBy", (Object) 3);
                        jSONObject.put("sortType", (Object) 1);
                        return new JSONObject(com.github.catvod.spider.merge.p036k.b.h("https://api.guangyapan.com/userres/v1/file/get_file_list", jSONObject.toString(), mapT)).optString("msg").equalsIgnoreCase("success");
                    } catch (Exception unused) {
                        return false;
                    }
                }

                private String getFileListByParentId(String str, String str2) {
                    JSONArray jSONArray;
                    try {
                        HashMap<String, String> mapT = t();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("parentId", str);
                        jSONObject.put("page", (Object) 0);
                        jSONObject.put("pageSize", (Object) 50);
                        jSONObject.put("orderBy", (Object) 3);
                        jSONObject.put("sortType", (Object) 1);
                        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.h("https://api.guangyapan.com/userres/v1/file/get_file_list", jSONObject.toString(), mapT));
                        if (jSONObject2.optString("msg").equalsIgnoreCase("success") && (jSONArray = jSONObject2.getJSONObject("data").getJSONArray("list")) != null && jSONArray.length() > 0) {
                            for (int i = 0; i < jSONArray.length(); i++) {
                                JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                                if (jSONObject3.optString("gcid").equals(str2)) {
                                    return jSONObject3.optString("fileId");
                                }
                            }
                        }
                        return "";
                    } catch (Exception unused) {
                        return "";
                    }
                }

                private boolean getTaskInfo(String str) {
                    try {
                        HashMap<String, String> mapT = t();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("taskId", str);
                        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.h("https://api.guangyapan.com/userres/v1/get_task_status", jSONObject.toString(), mapT));
                        return jSONObject2.optString("msg").equalsIgnoreCase("success") && jSONObject2.getJSONObject("data").optInt("status") == 2;
                    } catch (Exception unused) {
                        return false;
                    }
                }

                public static G r() {
                    return a.a;
                }

                private String r(String str) {
                    try {
                        return new JSONObject(k.a(v())).optString(str);
                    } catch (Exception unused) {
                        return "";
                    }
                }

                private String restoreShare(String str, String str2) {
                    try {
                        f fVarA = this.e.a();
                        if (fVarA == null) {
                            I.i("获取accessToken失败");
                            return "";
                        }
                        String strA = fVarA.a();
                        if (Gf.b((CharSequence) strA)) {
                            I.i("accessToken为空");
                            return "";
                        }
                        HashMap<String, String> mapT = t();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("accessToken", strA);
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(str);
                        jSONObject.put("fileIds", jSONArray);
                        jSONObject.put("parentId", str2);
                        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.h("https://api.guangyapan.com/userres/v1/restore_share", jSONObject.toString(), mapT));
                        if (jSONObject2.optString("msg").equalsIgnoreCase("success")) {
                            return jSONObject2.getJSONObject("data").optString("taskId");
                        }
                        I.i("转存失败");
                        return "";
                    } catch (Exception unused) {
                        return "";
                    }
                }

                public static File u() {
                    return k.b("free_guangya");
                }

                public static File v() {
                    return k.b("/guangya.txt");
                }

                private f x(String str, String str2) {
                    d dVar = this.e;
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
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("shareId", str);
                        jSONObject.put("code", str2);
                        String strH = com.github.catvod.spider.merge.p036k.b.h("https://api.guangyapan.com/userres/v1/get_share_access_token", jSONObject.toString(), t());
                        SpiderDebug.log("detailStr:" + strH);
                        JSONObject jSONObject2 = new JSONObject(strH);
                        if (!jSONObject2.getString("msg").equalsIgnoreCase("success")) {
                            return null;
                        }
                        String string = jSONObject2.getJSONObject("data").getString("accessToken");
                        if (Gf.b((CharSequence) string)) {
                            return null;
                        }
                        f fVar = new f();
                        fVar.d(string);
                        fVar.f(Long.valueOf(System.currentTimeMillis() + 7200000));
                        fVar.e(str);
                        dVar.b(fVar);
                        Init.execute(new Gi(dVar));
                        return fVar;
                    } catch (Exception unused) {
                        return null;
                    }
                }

                private String y(String str, String str2) {
                    try {
                        String strRestoreShare = restoreShare(str, "");
                        if (Gf.b((CharSequence) strRestoreShare)) {
                            I.i("转存文件失败");
                            return "";
                        }
                        g(1000L);
                        if (!getTaskInfo(strRestoreShare)) {
                            g(1000L);
                            if (!getTaskInfo(strRestoreShare)) {
                                I.i("任务超时");
                                return "";
                            }
                        }
                        final String fileListByParentId = getFileListByParentId("", str2);
                        if (Gf.b((CharSequence) fileListByParentId)) {
                            I.i("获取文件列表失败");
                            return "";
                        }
                        String downloadUrl = getDownloadUrl(fileListByParentId);
                        if (!Gf.b((CharSequence) downloadUrl)) {
                            com.github.catvod.spider.merge.A.a.b(new Runnable() { // from class: com.github.catvod.spider.merge.b.Gh
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Object obj = this;
                                    String str3 = (String) fileListByParentId;
                                    G g = (G) obj;
                                    try {
                                        g.o(str3);
                                        G.g(1000L);
                                        g.o(str3);
                                    } catch (Exception unused) {
                                    }
                                }
                            });
                            return downloadUrl;
                        }
                        I.i("获取下载链接失败");
                        com.github.catvod.spider.merge.A.a.b(new Runnable() { // from class: com.github.catvod.spider.merge.b.Gh
                            @Override // java.lang.Runnable
                            public final void run() {
                                Object obj = this;
                                String str3 = (String) fileListByParentId;
                                G g = (G) obj;
                                try {
                                    g.o(str3);
                                    G.g(1000L);
                                    g.o(str3);
                                } catch (Exception unused) {
                                }
                            }
                        });
                        return "";
                    } catch (Exception unused) {
                        return "";
                    }
                }

                public final com.github.catvod.spider.merge.p028c.e F(String str, String str2) {
                    f fVarX = x(str, str2);
                    if (fVarX == null) {
                        return new com.github.catvod.spider.merge.p028c.e();
                    }
                    String strA = fVarX.a();
                    ArrayList<e> arrayList = new ArrayList();
                    K(strA, new e(""), arrayList, new ArrayList(), 1, true, false, true);
                    Collections.sort(arrayList);
                    List listAsList = Arrays.asList("光鸭原画");
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    String strZ = "";
                    for (e eVar : arrayList) {
                        strZ = eVar.z();
                        arrayList2.add(eVar.a() + "$" + eVar.a() + "__" + eVar.c() + "+" + eVar.g());
                        this.c.put(eVar.c(), eVar.d());
                    }
                    for (int i = 0; i < listAsList.size(); i++) {
                        arrayList3.add(TextUtils.join("#", arrayList2));
                    }
                    com.github.catvod.spider.merge.p028c.e eVar2 = new com.github.catvod.spider.merge.p028c.e();
                    eVar2.j(str);
                    eVar2.l("https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260625/kqrL/1200X800/guangya.jpg/webp");
                    if (strZ == null) {
                        strZ = "";
                    }
                    eVar2.k(strZ);
                    eVar2.n(TextUtils.join("$$$", arrayList3));
                    eVar2.m(TextUtils.join("$$$", listAsList));
                    return eVar2;
                }

                public final String N(String[] strArr, String str) {
                    if (TextUtils.isEmpty(r().j())) {
                        I.i("还未登录光鸭账号,请前往【配置中心】登录");
                        return com.github.catvod.spider.merge.p028c.c.l("还未登录光鸭账号,请前往【配置中心】登录");
                    }
                    String str2 = strArr[0];
                    if (str2.contains("__")) {
                        String[] strArrSplit = str2.split("__");
                        com.github.catvod.spider.merge.p038m.l.c("danmuvodindex", strArrSplit[0]);
                        str2 = strArrSplit[1];
                    }
                    String strY = y(str2, strArr[1]);
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    cVar.s(strY);
                    cVar.m19e((Map) t());
                    return cVar.toString();
                }

                public void P() {
                    b bVar = this.d;
                    try {
                        c cVarB = bVar.b();
                        String strC = cVarB.c();
                        if (Gf.b((CharSequence) strC)) {
                            return;
                        }
                        if (System.currentTimeMillis() / 1000 < cVarB.b().longValue()) {
                            return;
                        }
                        SpiderDebug.log("光鸭token已过期，准备刷新");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("client_id", o);
                        jSONObject.put("grant_type", "refresh_token");
                        jSONObject.put("refresh_token", strC);
                        String strH = com.github.catvod.spider.merge.p036k.b.h("https://account.guangyapan.com/v1/auth/token", jSONObject.toString(), w());
                        if (Gf.b((CharSequence) strH)) {
                            return;
                        }
                        JSONObject jSONObject2 = new JSONObject(strH);
                        if (jSONObject2.has("error")) {
                            SpiderDebug.log("光鸭token已过期，请重新扫码");
                            return;
                        }
                        String string = jSONObject2.getString("token_type");
                        String string2 = jSONObject2.getString("access_token");
                        String string3 = jSONObject2.getString("refresh_token");
                        String string4 = jSONObject2.getString("sub");
                        long j = jSONObject2.getLong("expires_in");
                        if (!Ga.d(string) || !Ga.d(string2)) {
                            I.i("光鸭token已过期，请重新扫码");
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
                        k.c(v(), bVar.toString());
                    } catch (Exception unused) {
                    }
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

                public final void o(String str) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(str);
                    jSONObject.put("fileIds", jSONArray);
                    SpiderDebug.log("删除文件响应信息=" + com.github.catvod.spider.merge.p036k.b.h("https://api.guangyapan.com/userres/v1/file/delete_file", jSONObject.toString(), t()));
                }

                public final HashMap<String, String> t() {
                    HashMap<String, String> map = new HashMap<>();
                    String str = Build.MODEL;
                    map.put("User-Agent", "ANDROID-com.guangshanyun.pan/1.12.0 networktype/WIFI appname/android-com.guangshanyun.pan devicename/" + Build.BRAND + "_" + str + " devicemodel/" + str);
                    map.put("Authorization", l());
                    StringBuilder sb = new StringBuilder();
                    sb.append("auth headers>>>>");
                    sb.append(map);
                    SpiderDebug.log(sb.toString());
                    return map;
                }

                public final boolean t(String str) {
                    y yVar;
                    try {
                        if (TextUtils.isEmpty(str) || (yVar = (y) new Gson().fromJson(str, y.class)) == null || !yVar.d()) {
                            return false;
                        }
                        HashMap map = new HashMap();
                        map.put("Authorization", yVar.a());
                        map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        String strL = com.github.catvod.spider.merge.p036k.b.l("https://account.guangyapan.com/v1/user/me", map);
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
                        jSONObject2.put("deviceid", this.f);
                        if (!TextUtils.isEmpty(strOptString)) {
                            jSONObject2.put("username", strOptString);
                        }
                        k.c(k.b("/guangya.txt"), jSONObject2.toString());
                        return true;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return false;
                    }
                }

                public final HashMap<String, String> w() {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("accept", "application/json, text/plain, */*");
                    map.put("accept-language", "zh_CN");
                    map.put("user-agent", "GuangShanYun/1.1.3 versionCode/1011 Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/140.0.7339.41 Electron/38.0.0 Safari/537.36");
                    map.put("content-type", "application/json; charset=utf-8");
                    map.put("accept-encoding", "gzip");
                    map.put("x-device-name", "PC-Windows");
                    map.put("x-device-model", "Windows");
                    map.put("x-provider-name", "None");
                    map.put("x-platform-version", "0");
                    map.put("x-client-id", o);
                    map.put("x-protocol-version", "301");
                    map.put("x-net-work-type", "None");
                    map.put("x-os-version", "10.0.26200");
                    map.put("x-sdk-version", "0.2.1");
                    map.put("x-client-version", "");
                    map.put("traceparent", Gb.genTraceparent());
                    map.put("x-device-id", this.f);
                    SpiderDebug.log("headers>>>>" + map);
                    return map;
                }

                public final String x() {
                    return r("deviceid");
                }
            }
