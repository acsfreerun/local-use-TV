            package com.github.catvod.spider.merge.p027b;

            import android.text.TextUtils;
            import com.github.catvod.spider.Config;
            import com.github.catvod.spider.crawler.SpiderDebug;
            import com.github.catvod.spider.merge.p028c.c;
            import com.github.catvod.spider.merge.p028c.e;
            import com.github.catvod.spider.merge.p036k.b;
            import com.github.catvod.spider.merge.p038m.C0298c;
            import com.github.catvod.spider.merge.p038m.I;
            import com.github.catvod.spider.merge.p038m.k;
            import com.google.gson.Gson;
            import java.io.File;
            import java.net.URLDecoder;
            import java.security.InvalidKeyException;
            import java.security.NoSuchAlgorithmException;
            import java.text.SimpleDateFormat;
            import java.util.ArrayList;
            import java.util.Collections;
            import java.util.Date;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import javax.crypto.BadPaddingException;
            import javax.crypto.IllegalBlockSizeException;
            import javax.crypto.NoSuchPaddingException;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class l {
                private static String b;
                private static String c;
                private static String d;
                private static String e;
                private static String f;
                private static String g;
                private static String h;
                private static String i;
                private static Boolean j;
                private static String k;
                private static String l;
                private static String m;
                private static String n;
                private String a = "";

                private static final class a {
                    static volatile l a = new l();
                }

                public l() throws Exception {
                    a();
                }

                public static l c() {
                    return a.a;
                }

                private static String e(String str, String str2) {
                    HashMap map = new HashMap();
                    map.put("Accept", "application/json;charset=UTF-8");
                    map.put("appkey", "600100422");
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Cookie", str2);
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    map.put("timestamp", strValueOf);
                    map.put("sign-type", "1");
                    map.put("signature", I.a("AppKey=600100422&Timestamp=" + strValueOf + "&sessionKey=" + str));
                    return b.l("https://api.cloud.189.cn/open/oauth2/getAccessTokenBySsKey.action?sessionKey=" + str, map);
                }

                private Map f() {
                    HashMap map = new HashMap();
                    map.put("Accept", "application/json;charset=UTF-8");
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    return map;
                }

                public static boolean k() {
                    String strB;
                    HashMap map = new HashMap();
                    map.put("user-agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("referer", "https://cloud.189.cn/web/login.html");
                    String strB2 = b.b("https://cloud.189.cn/api/portal/loginUrl.action?redirectURL=https%3A%2F%2Fcloud.189.cn%2Fweb%2Fredirect.html&defaultSaveName=3&defaultSaveNameCheck=uncheck&browserId=be49bf790869632e336aac2d9c7877b8", map);
                    if (strB2 == null || (strB = b.b(strB2, map)) == null) {
                        return false;
                    }
                    int iIndexOf = strB.indexOf("lt=") + 3;
                    String strSubstring = strB.substring(iIndexOf, strB.indexOf("&", iIndexOf));
                    int iIndexOf2 = strB.indexOf("reqId=") + 6;
                    String strSubstring2 = strB.substring(iIndexOf2, strB.indexOf("&", iIndexOf2));
                    HashMap map2 = new HashMap();
                    map2.put("user-agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map2.put("referer", strB);
                    map2.put("lt", strSubstring);
                    map2.put("reqId", strSubstring2);
                    HashMap map3 = new HashMap();
                    map3.put("appKey", "cloud");
                    map3.put("version", "2.0");
                    String strA = b.g("https://open.e.189.cn/api/logbox/oauth2/appConf.do", map3, map2).a();
                    c = u(strA, "\"reqId\":\"(.+?)\"");
                    d = u(strA, "\"paramId\":\"(.+?)\"");
                    String str = c;
                    HashMap map4 = new HashMap();
                    map4.put("user-agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map4.put("referer", strB);
                    map4.put("lt", strSubstring);
                    map4.put("reqId", str);
                    HashMap map5 = new HashMap();
                    map5.put("appKey", "cloud");
                    map5.put("version", "2.0");
                    String strA2 = b.g("https://open.e.189.cn/api/logbox/oauth2/getUUID.do", map5, map4).a();
                    e = u(strA2, "\"encryuuid\":\"(.+?)\"");
                    f = u(strA2, "\"uuid\":\"(.+?)\"");
                    b = URLDecoder.decode(u(strA2, "\"encodeuuid\":\"(.+?)\""), "UTF-8");
                    return u(strA2, "\"result\":(.+?),").equals("0");
                }

                public static boolean n(String str, String str2, String str3) throws JSONException {
                    if (str == null || str.isEmpty()) {
                        return false;
                    }
                    HashMap map = new HashMap();
                    map.put("Accept", "application/json;charset=UTF-8");
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Cookie", str);
                    String strL = b.l("https://cloud.189.cn/api/portal/v2/getUserBriefInfo.action", map);
                    if (strL.equals("{}")) {
                        return false;
                    }
                    JSONObject jSONObject = new JSONObject(strL);
                    String string = jSONObject.getString("sessionKey");
                    String string2 = jSONObject.getString("nickname");
                    String string3 = jSONObject.getString("userAccount");
                    String strE = e(string, str);
                    if (strE.equals("{}")) {
                        return false;
                    }
                    JSONObject jSONObject2 = new JSONObject(strE);
                    if (!jSONObject2.has("accessToken")) {
                        return false;
                    }
                    String string4 = jSONObject2.getString("accessToken");
                    long j2 = jSONObject2.getLong("expiresIn");
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("Cookie", str);
                    jSONObject3.put("sessionKey", string);
                    jSONObject3.put("nickName", string2);
                    jSONObject3.put("userAccount", string3);
                    jSONObject3.put("accessToken", string4);
                    jSONObject3.put("expiresIn", Long.valueOf(j2));
                    jSONObject3.put("userName", str2);
                    jSONObject3.put("passWord", str3);
                    k.c(k.b("/cloud189.txt"), jSONObject3.toString());
                    return true;
                }

                private String r(String str) {
                    try {
                        return new JSONObject(k.a(a.a.h())).optString(str);
                    } catch (Exception unused) {
                        return "";
                    }
                }

                public static void t() throws Exception {
                    l lVarC = c();
                    File fileH = lVarC.h();
                    if (!fileH.exists()) {
                        SpiderDebug.log("cloud189.txt 文件不存在");
                    } else {
                        JSONObject jSONObject = new JSONObject(k.a(fileH));
                        com.github.catvod.crawler.SpiderDebug.log(lVarC.b(jSONObject.getString("userName"), jSONObject.getString("passWord")) ? "天翼云盘登录成功" : "天翼云盘登录失败");
                    }
                }

                public static String u(String str, String str2) {
                    Matcher matcher = Pattern.compile(str2).matcher(str);
                    return matcher.find() ? matcher.group(1) : "";
                }

                public static boolean u() {
                    String string;
                    Date date = new Date();
                    String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(date);
                    String strValueOf = String.valueOf(date.getTime());
                    HashMap map = new HashMap();
                    map.put("date", str);
                    map.put("timeStamp", strValueOf);
                    map.put("isOauth2", "false");
                    map.put("clientType", "appId");
                    map.put("appId", "cloud");
                    map.put("cb_SaveName", "3");
                    map.put("state", "");
                    map.put("returnUrl", "https://cloud.189.cn/api/portal/callbackUnify.action?browserId=be49bf790869632e336aac2d9c7877b8&redirectURL=https%3A%2F%2Fcloud.189.cn%2Fweb%2Fredirect.html");
                    map.put("paramId", d);
                    map.put("uuid", f);
                    map.put("encryuuid", e);
                    HashMap map2 = new HashMap();
                    map2.put("user-agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map2.put("referer", "https://open.e.189.cn");
                    map2.put("reqid", c);
                    JSONObject jSONObject = new JSONObject(b.g("https://open.e.189.cn/api/logbox/oauth2/qrcodeLoginState.do", map, map2).a());
                    if (jSONObject.getInt("status") != 0 || !jSONObject.has("redirectUrl") || (string = jSONObject.getString("redirectUrl")) == null || string.isEmpty()) {
                        return false;
                    }
                    HashMap map3 = new HashMap();
                    map3.put("user-agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map3.put("referer", "https://open.e.189.cn");
                    map3.put("reqid", c);
                    String strO = b.o(string, map3);
                    if (strO == null || strO.isEmpty()) {
                        return false;
                    }
                    return n(strO, "", "");
                }

                public final void a() throws Exception {
                    File fileH = h();
                    if (!fileH.exists()) {
                        com.github.catvod.crawler.SpiderDebug.log("cloud189.txt 文件不存在");
                        return;
                    }
                    String strA = k.a(fileH);
                    if (strA == null || strA.trim().isEmpty()) {
                        com.github.catvod.crawler.SpiderDebug.log("cloud189.txt 文件内容为空");
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(strA);
                        if (jSONObject.has("expiresIn") && jSONObject.getLong("expiresIn") > System.currentTimeMillis()) {
                            com.github.catvod.crawler.SpiderDebug.log("天翼云盘Token未失效");
                            return;
                        }
                        String string = jSONObject.getString("userName");
                        String string2 = jSONObject.getString("passWord");
                        if (string.isEmpty() || string2.isEmpty()) {
                            I.i("天翼云盘Token已失效，请重新登录");
                        } else if (b(string, string2)) {
                            com.github.catvod.crawler.SpiderDebug.log("天翼云盘Token刷新成功");
                        } else {
                            I.i("天翼云盘Token已失效，请重新登录");
                        }
                    } catch (JSONException e2) {
                        com.github.catvod.crawler.SpiderDebug.log("天翼云盘Token刷新失败");
                    }
                }

                public final boolean b(String str, String str2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
                    String strU = u(b.l("https://m.cloud.189.cn/udb/udb_login.jsp?pageId=1&pageKey=default&clientType=wap&redirectURL=https://m.cloud.189.cn/zhuanti/2021/shakeLottery/index.html", f()), "location.href = '(.+?)'");
                    if (TextUtils.isEmpty(strU)) {
                        return false;
                    }
                    String strReplace = strU.replace("&amp;", "&");
                    b.l(b.b(strReplace, f()), f());
                    String strL = b.l(strReplace + "&pageKey=normal", f());
                    String strU2 = u(strL, "lt = \"(.+?)\"");
                    if (TextUtils.isEmpty(strU2)) {
                        return false;
                    }
                    String strU3 = u(strL, "paramId = \"(.+?)\"");
                    if (TextUtils.isEmpty(strU3)) {
                        return false;
                    }
                    String strU4 = u(strL, "returnUrl= '(.+?)'");
                    if (TextUtils.isEmpty(strU4)) {
                        return false;
                    }
                    String strU5 = u(strL, "RSA_KEY = '(.+?)'");
                    if (TextUtils.isEmpty(strU5)) {
                        return false;
                    }
                    String strU6 = u(strL, "picCaptcha.do\\?token=(.+?)&");
                    if (TextUtils.isEmpty(strU6)) {
                        return false;
                    }
                    String strA = C0298c.a(str, strU5);
                    String strA2 = C0298c.a(str2, strU5);
                    HashMap map = new HashMap();
                    map.put("userName", "{RSA}" + strA);
                    map.put("password", "{RSA}" + strA2);
                    map.put("accountType", "01");
                    map.put("validateCode", "");
                    map.put("appKey", "cloud");
                    map.put("mailSuffix", "@189.cn");
                    map.put("captchaToken", strU6);
                    map.put("returnUrl", strU4);
                    map.put("paramId", strU3);
                    Map mapF = f();
                    mapF.put("lt", strU2);
                    mapF.put("Referer", "https://open.e.189.cn/");
                    String strA3 = b.g("https://open.e.189.cn/api/logbox/oauth2/loginSubmit.do", map, mapF).a();
                    if (!strA3.contains("\"result\":0")) {
                        this.a = u(strA3, "\"msg\":\"(.+?)\"");
                        return false;
                    }
                    String strU7 = u(strA3, "\"toUrl\":\"(.+?)\"");
                    if (TextUtils.isEmpty(strU7)) {
                        return false;
                    }
                    Map mapF2 = f();
                    mapF2.put("lt", strU2);
                    mapF2.put("Referer", "https://open.e.189.cn/");
                    if (n(b.o(strU7, mapF2), str, str2)) {
                        return true;
                    }
                    this.a = "请稍后重试";
                    return false;
                }

                public final File h() {
                    return k.b("/cloud189.txt");
                }

                public final String h(String str, String str2) throws JSONException {
                    Map mapF = f();
                    JSONObject jSONObject = new JSONObject(k.a(h()));
                    String string = jSONObject.getString("accessToken");
                    mapF.put("Cookie", jSONObject.getString("Cookie"));
                    String str3 = "https://api.cloud.189.cn/open/file/getFileDownloadUrl.action?fileId=" + str + "&dt=1&shareId=" + str2;
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    String strA = I.a("AccessToken=" + string + "&Timestamp=" + strValueOf + "&dt=1&fileId=" + str + "&shareId=" + str2);
                    HashMap map = new HashMap();
                    map.put("accesstoken", string);
                    map.put("accept", "application/json;charset=UTF-8");
                    map.put("user-agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("signature", strA);
                    map.put("timestamp", strValueOf);
                    map.put("sign-type", "1");
                    try {
                        JSONObject jSONObject2 = new JSONObject(b.l(str3, map));
                        return jSONObject2.getInt("res_code") != 0 ? "" : b.b(jSONObject2.getString("fileDownloadUrl"), mapF);
                    } catch (JSONException | Exception e2) {
                        return "";
                    }
                }

                public final String i() {
                    return this.a;
                }

                public final String j() {
                    return b;
                }

                /* JADX INFO: renamed from: k, reason: collision with other method in class */
                public final String m16k() {
                    return r("Cookie");
                }

                public final void l(String str, List list) {
                    String strL = b.l("https://cloud.189.cn/api/open/share/listShareDir.action?pageNum=1&pageSize=60&fileId=" + str + "&shareDirFileId=" + str + "&isFolder=" + j.toString() + "&shareId=" + h + "&shareMode=" + i + "&iconOption=5&orderBy=lastOpTime&descending=true&accessCode=" + l, f());
                    if (strL == null || strL.equals("")) {
                        return;
                    }
                    try {
                        List<com.github.catvod.spider.merge.p032g.a> listA = ((com.github.catvod.spider.merge.p032g.b) new Gson().fromJson(strL, com.github.catvod.spider.merge.p032g.b.class)).a().a();
                        if (listA == null || listA.isEmpty()) {
                            return;
                        }
                        for (com.github.catvod.spider.merge.p032g.a aVar : listA) {
                            if (aVar.d()) {
                                g = aVar.f();
                                l(aVar.a(), list);
                            } else if (aVar.c()) {
                                list.add(aVar);
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }

                public final void m(String str, String str2) {
                    l = str2;
                    String strL = b.l("https://cloud.189.cn/api/open/share/getShareInfoByCodeV2.action?shareCode=" + str, f());
                    if (strL == null || strL.equals("")) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(strL);
                    if (jSONObject.getInt("res_code") == 0) {
                        i = String.valueOf(jSONObject.getInt("shareMode"));
                        j = Boolean.valueOf(jSONObject.getBoolean("isFolder"));
                        k = jSONObject.getString("fileId");
                        m = jSONObject.getString("fileName");
                        n = jSONObject.getString("res_message");
                        String strL2 = b.l("https://cloud.189.cn/api/open/share/checkAccessCode.action?shareCode=" + str + "&accessCode=" + str2, f());
                        if (strL2 == null || strL2.equals("")) {
                            return;
                        }
                        JSONObject jSONObject2 = new JSONObject(strL2);
                        if (jSONObject2.getInt("res_code") == 0) {
                            h = jSONObject2.getString("shareId");
                        }
                    }
                }

                public final String n() {
                    return r("accessToken");
                }

                public final String p(String str) {
                    try {
                        return new JSONObject(k.a(h())).optString(str);
                    } catch (Exception unused) {
                        return "";
                    }
                }

                public final e q(String str, String str2) {
                    ArrayList<com.github.catvod.spider.merge.p032g.a> arrayList = new ArrayList();
                    m(str, str2);
                    String str3 = k;
                    if (TextUtils.isEmpty(str3)) {
                        return new e();
                    }
                    l(str3, arrayList);
                    Collections.sort(arrayList);
                    List<String> tianyiOptions = Config.getTianyiOptions();
                    ArrayList arrayList2 = new ArrayList();
                    for (com.github.catvod.spider.merge.p032g.a aVar : arrayList) {
                        arrayList2.add(aVar.b() + "$" + aVar.b() + "__" + aVar.a() + "+" + h);
                    }
                    if (arrayList2.isEmpty()) {
                        return new e();
                    }
                    String strJoin = TextUtils.join("#", arrayList2);
                    ArrayList arrayList3 = new ArrayList();
                    for (int i2 = 0; i2 < tianyiOptions.size(); i2++) {
                        arrayList3.add(strJoin);
                    }
                    e eVar = new e();
                    eVar.j(str);
                    eVar.h(str);
                    eVar.l("https://img.51shazhu.com/autoupload/g1b6f/20260807/kltE/1200X800/189.jpg/webp");
                    eVar.k(g);
                    eVar.n(TextUtils.join("$$$", arrayList3));
                    eVar.m(TextUtils.join("$$$", tianyiOptions));
                    return eVar;
                }

                public final String s(String[] strArr, String str) throws JSONException {
                    if (TextUtils.isEmpty(c().n())) {
                        I.i("还未登录天翼账号,请前往【配置中心】登录");
                        return c.l("还未登录天翼账号,请前往【配置中心】登录");
                    }
                    String str2 = strArr[0];
                    String str3 = strArr.length == 1 ? "" : strArr[1];
                    if (str2.contains("__")) {
                        String[] strArrSplit = str2.split("__");
                        com.github.catvod.spider.merge.p038m.l.c("danmuvodindex", strArrSplit[0]);
                        str2 = strArrSplit[1];
                    }
                    String strH = h(str2, str3);
                    c cVar = new c();
                    cVar.u(strH);
                    cVar.h();
                    cVar.e(f());
                    return cVar.toString();
                }
            }
