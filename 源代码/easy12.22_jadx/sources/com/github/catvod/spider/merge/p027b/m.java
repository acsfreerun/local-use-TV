            package com.github.catvod.spider.merge.p027b;

            import android.text.TextUtils;
            import android.util.Base64;
            import android.util.Log;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.Config;
            import com.github.catvod.spider.merge.p028c.c;
            import com.github.catvod.spider.merge.p028c.e;
            import com.github.catvod.spider.merge.p036k.b;
            import com.github.catvod.spider.merge.p038m.I;
            import com.github.catvod.spider.merge.p038m.k;
            import com.github.catvod.spider.merge.p038m.l;
            import com.google.gson.Gson;
            import java.io.File;
            import java.net.URI;
            import java.net.URLEncoder;
            import java.nio.charset.StandardCharsets;
            import java.util.ArrayList;
            import java.util.Collections;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class m {
                private String a = "";
                private String b = "";

                private static final class a {
                    static volatile m a = new m();
                }

                public m() throws Exception {
                    m17a();
                }

                public static m a() {
                    return a.a;
                }

                private String d(String str, String str2, String str3, String str4, String str5) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("FileID", str);
                        jSONObject.put("ShareKey", str2);
                        jSONObject.put("Etag", str3);
                        jSONObject.put("S3KeyFlag", str4);
                        jSONObject.put("Size", str5);
                        JSONObject jSONObject2 = new JSONObject(b.f("https://yun.123pan.com/b/api/share/download/info", jSONObject.toString(), e(true)).a());
                        if (jSONObject2.getInt("code") != 0) {
                            return "";
                        }
                        String string = jSONObject2.getJSONObject("data").getString("DownloadURL");
                        if (!TextUtils.isEmpty(string) && !string.contains("filename")) {
                            String query = new URI(string).getQuery();
                            if (!TextUtils.isEmpty(query)) {
                                String[] strArrSplit = query.split("=", 2);
                                if (strArrSplit.length >= 2) {
                                    String strSubstring = strArrSplit[1];
                                    int iIndexOf = strSubstring.indexOf(38);
                                    if (iIndexOf >= 0) {
                                        strSubstring = strSubstring.substring(0, iIndexOf);
                                    }
                                    return new String(Base64.decode(strSubstring, 0), StandardCharsets.UTF_8);
                                }
                            }
                        }
                        return string;
                    } catch (Exception e) {
                        return "";
                    }
                }

                private String e(String str, String str2, String str3, String str4, String str5) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("FileID", Long.parseLong(str));
                        jSONObject.put("ShareKey", str2);
                        jSONObject.put("Etag", str3);
                        jSONObject.put("S3KeyFlag", str4);
                        jSONObject.put("Size", Long.parseLong(str5));
                        JSONObject jSONObject2 = new JSONObject(b.f("https://www.share.123pan.cn/api/v2/share/download/info", jSONObject.toString(), e(true)).a());
                        if (jSONObject2.getInt("code") != 0) {
                            return "";
                        }
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("data");
                        String string = jSONObject3.getString("downloadPath");
                        JSONArray jSONArray = jSONObject3.getJSONArray("dispatchList");
                        if (jSONArray.length() <= 0) {
                            return "";
                        }
                        return jSONArray.getJSONObject(0).getString("prefix") + string;
                    } catch (Exception e) {
                        return "";
                    }
                }

                private Map e() {
                    HashMap map = new HashMap();
                    map.put("referer", "https://yun.123pan.com/");
                    map.put("origin", "https://yun.123pan.com");
                    map.put("platform", "web");
                    map.put("user-agent", "Dart/2.19(dart:io)-openlist");
                    map.put("app-version", "3");
                    return map;
                }

                private Map e(boolean z) {
                    HashMap map = new HashMap();
                    map.put("referer", "https://yun.123pan.com/");
                    map.put("origin", "https://yun.123pan.com");
                    map.put("platform", "android");
                    map.put("user-agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) openlist-client");
                    map.put("app-version", "3");
                    if (z) {
                        map.put("Authorization", "Bearer " + j());
                    }
                    return map;
                }

                private void i(String str, String str2, String str3, List<com.github.catvod.spider.merge.p033h.a> list) {
                    try {
                        List<com.github.catvod.spider.merge.p033h.a> listA = ((com.github.catvod.spider.merge.p033h.b) new Gson().fromJson(b.l("https://www.123pan.cn/b/api/share/get?limit=100&Page=1&next=-1&orderBy=file_name&orderDirection=asc&parentFileId=" + str3 + "&shareKey=" + str + "&SharePwd=" + str2, e(false)), com.github.catvod.spider.merge.p033h.b.class)).a().a();
                        if (listA.isEmpty()) {
                            return;
                        }
                        for (com.github.catvod.spider.merge.p033h.a aVar : listA) {
                            if (aVar.g()) {
                                list.add(aVar);
                            } else {
                                String strC = aVar.c();
                                if (TextUtils.isEmpty(this.b)) {
                                    this.b = strC;
                                }
                                i(str, str2, aVar.b(), list);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }

                private String r(String str) {
                    try {
                        return new JSONObject(k.a(a.a.c())).optString(str);
                    } catch (Exception unused) {
                        return "";
                    }
                }

                /* JADX INFO: renamed from: a, reason: collision with other method in class */
                public final void m17a() throws Exception {
                    File fileC = c();
                    if (!fileC.exists()) {
                        SpiderDebug.log("cloud123.txt 文件不存在");
                        return;
                    }
                    String strA = k.a(fileC);
                    if (strA == null || strA.trim().isEmpty()) {
                        SpiderDebug.log("cloud123.txt 文件内容为空");
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(strA);
                        if (jSONObject.has("refresh_token_expire_time") && jSONObject.getLong("refresh_token_expire_time") * 1000 > System.currentTimeMillis()) {
                            SpiderDebug.log("123云盘Token未失效");
                            return;
                        }
                        String string = jSONObject.getString("userName");
                        String string2 = jSONObject.getString("passWord");
                        if (string.isEmpty() || string2.isEmpty()) {
                            I.i("123云盘Token已失效，请重新登录");
                        } else if (j(string, string2)) {
                            SpiderDebug.log("123云盘Token刷新成功");
                        } else {
                            I.i("123云盘Token已失效，请重新登录");
                        }
                    } catch (JSONException e) {
                        SpiderDebug.log("123云盘Token刷新失败");
                    }
                }

                public final File c() {
                    return k.b("/cloud123.txt");
                }

                public final String f() {
                    return this.a;
                }

                public final e h(String str, String str2) {
                    ArrayList<com.github.catvod.spider.merge.p033h.a> arrayList = new ArrayList();
                    String str3 = this.b;
                    this.b = null;
                    i(str, str2, "0", arrayList);
                    Collections.sort(arrayList);
                    List<String> list = Config.get123Options();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (com.github.catvod.spider.merge.p033h.a aVar : arrayList) {
                        arrayList2.add(aVar.c() + aVar.f() + "$" + aVar.c() + "__" + aVar.b() + "+" + str + "+" + aVar.a() + "+" + aVar.d() + "+" + String.valueOf(aVar.e()) + "+" + URLEncoder.encode(aVar.getDownloadUrl(), "UTF-8"));
                    }
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(this.b)) {
                        for (int i = 0; i < list.size(); i++) {
                            arrayList3.add(TextUtils.join("#", arrayList2));
                        }
                        e eVar = new e();
                        eVar.j(str);
                        eVar.h(str);
                        eVar.l("https://img.51shazhu.com/autoupload/g1b6f/20260806/bp2h/1200X800/123.jpg/webp");
                        eVar.k(this.b);
                        eVar.n(TextUtils.join("$$$", arrayList3));
                        eVar.m(TextUtils.join("$$$", list));
                        return eVar;
                    }
                    return new e();
                }

                public final String j() {
                    return r("AccessToken");
                }

                public final boolean j(String str, String str2) throws JSONException {
                    boolean z;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("passport", str);
                    jSONObject.put("password", str2);
                    jSONObject.put("remember", true);
                    try {
                        JSONObject jSONObject2 = new JSONObject(b.f("https://login.123pan.com/api/user/sign_in", jSONObject.toString(), e()).a());
                        String strOptString = jSONObject2.optString("message");
                        if (strOptString.equals("success")) {
                            JSONObject jSONObject3 = jSONObject2.getJSONObject("data");
                            String string = jSONObject3.getString("token");
                            String string2 = jSONObject3.getString("expire");
                            long j = jSONObject3.getLong("refresh_token_expire_time");
                            Log.d("Token", string);
                            Map mapE = e();
                            mapE.put("Authorization", "Bearer " + string);
                            String strL = b.l("https://open-api.123pan.com/api/v1/user/info", mapE);
                            Log.d("UserInfo", strL);
                            JSONObject jSONObject4 = new JSONObject(strL);
                            String strOptString2 = jSONObject4.optString("message");
                            if (strOptString2.equals("ok")) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("data");
                                jSONObject5.put("AccessToken", string);
                                jSONObject5.put("userName", str);
                                jSONObject5.put("passWord", str2);
                                jSONObject5.put("expire", string2);
                                jSONObject5.put("refresh_token_expire_time", Long.valueOf(j));
                                k.c(k.b("/cloud123.txt"), jSONObject5.toString());
                                z = true;
                            } else {
                                this.a = strOptString2;
                                z = false;
                            }
                        } else {
                            this.a = strOptString;
                            z = false;
                        }
                        return z;
                    } catch (Exception e) {
                        Log.e("LoginError", e.getMessage());
                        return false;
                    }
                }

                public final String k(String[] strArr, String str) {
                    if (TextUtils.isEmpty(a().j())) {
                        I.i("还未登录123账号,请前往【配置中心】登录");
                        return c.l("还未登录123账号,请前往【配置中心】登录");
                    }
                    String str2 = strArr[0];
                    String str3 = strArr[1];
                    String str4 = strArr[2];
                    String str5 = strArr[3];
                    String str6 = strArr[4];
                    String str7 = strArr[5];
                    if (str2.contains("__")) {
                        String[] strArrSplit = str2.split("__");
                        l.c("danmuvodindex", strArrSplit[0]);
                        str2 = strArrSplit[1];
                    }
                    String strE = (!str.contains("原画") && str.contains("无限")) ? e(str2, str3, str4, str5, str6) : d(str2, str3, str4, str5, str6);
                    c cVar = new c();
                    cVar.u(strE);
                    cVar.h();
                    cVar.e(e(true));
                    return cVar.toString();
                }
            }
