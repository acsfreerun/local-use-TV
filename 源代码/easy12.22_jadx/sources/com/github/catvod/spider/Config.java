            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.merge.A.m;
            import com.github.catvod.spider.merge.A.t;
            import com.github.catvod.spider.merge.p027b.RunnableC0294p;
            import com.github.catvod.spider.merge.p038m.G;
            import com.github.catvod.spider.merge.p038m.H;
            import com.github.catvod.spider.merge.p038m.I;
            import com.github.catvod.spider.merge.p038m.k;
            import com.google.gson.Gson;
            import com.google.gson.JsonObject;
            import com.google.gson.JsonParser;
            import java.io.File;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Config extends Spider {
                public static long lastResetClickTime;

                /* JADX INFO: renamed from: com.github.catvod.spider.Config$1, reason: invalid class name */
                public class AnonymousClass1 {
                    private String name;
                    private String nickname;
                    private Map user;
                    private String userAccount;
                    private String userName;
                    private String username;

                    public String getAliNickname() {
                        Map map = this.user;
                        return (map == null || map.get("nick_name") == null) ? "" : (String) map.get("nick_name");
                    }

                    public String getNickname() {
                        return this.nickname;
                    }

                    public String getuserAccount() {
                        return this.userAccount;
                    }

                    public String getuserName() {
                        return this.username;
                    }

                    public String getuserName$1() {
                        return this.userName;
                    }

                    public String name() {
                        return this.name;
                    }
                }

                private String a(String str) {
                    try {
                        return ((AnonymousClass1) new Gson().fromJson(str, AnonymousClass1.class)).getNickname();
                    } catch (Exception e) {
                        return "";
                    }
                }

                private String b(String str) {
                    try {
                        return ((AnonymousClass1) new Gson().fromJson(str, AnonymousClass1.class)).getuserName();
                    } catch (Exception e) {
                        return "";
                    }
                }

                private String c(String str) {
                    try {
                        return ((AnonymousClass1) new Gson().fromJson(str, AnonymousClass1.class)).getuserAccount();
                    } catch (Exception e) {
                        return "";
                    }
                }

                private void clearFileWithDoubleCheck(String str, String str2) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - lastResetClickTime >= 500) {
                        lastResetClickTime = jCurrentTimeMillis;
                        return;
                    }
                    lastResetClickTime = 0L;
                    File fileB = k.b(str);
                    k.c(fileB, "");
                    String name = fileB.getName();
                    if (str2 != null) {
                        k.c(k.b(str2), "");
                    }
                    I.i(name);
                }

                private String d(String str) {
                    try {
                        return ((AnonymousClass1) new Gson().fromJson(str, AnonymousClass1.class)).getAliNickname();
                    } catch (Exception e) {
                        return "";
                    }
                }

                public static void disableUpdateCheck() {
                    try {
                        File fileD = k.d("/config.json");
                        JsonObject jsonObject = new JsonObject();
                        if (fileD.exists()) {
                            String strA = k.a(fileD);
                            if (!strA.isEmpty()) {
                                jsonObject = new JsonParser().parse(strA).getAsJsonObject();
                            }
                        }
                        if ("关闭".equals(jsonObject.has("update") ? jsonObject.get("update").getAsString() : "开启")) {
                            I.i("已是关闭状态");
                            return;
                        }
                        jsonObject.addProperty("update", "关闭");
                        k.c(fileD, jsonObject.toString());
                        I.i("检查更新已关闭");
                        SpiderDebug.log("配置已更新: " + jsonObject.toString());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                public static void enableUpdateCheck() {
                    try {
                        File fileD = k.d("/config.json");
                        JsonObject jsonObject = new JsonObject();
                        if (fileD.exists()) {
                            String strA = k.a(fileD);
                            if (!strA.isEmpty()) {
                                jsonObject = new JsonParser().parse(strA).getAsJsonObject();
                            }
                        }
                        if ("开启".equals(jsonObject.has("update") ? jsonObject.get("update").getAsString() : "开启")) {
                            I.i("已是开启状态");
                            return;
                        }
                        jsonObject.addProperty("update", "开启");
                        k.c(fileD, jsonObject.toString());
                        I.i("检查更新已开启");
                        SpiderDebug.log("配置已更新: " + jsonObject.toString());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                /* JADX WARN: Code duplicated, block: B:12:0x0048 A[Catch: Exception -> 0x004e, TRY_LEAVE, TryCatch #0 {Exception -> 0x004e, blocks: (B:3:0x0005, B:5:0x001a, B:7:0x0034, B:9:0x003a, B:11:0x0042, B:12:0x0048), top: B:17:0x0005 }] */
                public static List<String> get123Options() {
                    ArrayList arrayList = new ArrayList();
                    try {
                        Gson gson = new Gson();
                        String strA = k.a(k.d("/config.json"));
                        if (strA.length() > 0) {
                            String asString = ((JsonObject) gson.fromJson(strA, JsonObject.class)).get("123Quality").getAsString();
                            if (!"123原画".equals(asString) && "123无限".equals(asString)) {
                                arrayList.add("123无限");
                            } else {
                                arrayList.add("123原画");
                            }
                        } else {
                            arrayList.add("123原画");
                        }
                    } catch (Exception e) {
                        arrayList.add("123原画");
                    }
                    return arrayList;
                }

                public static List<String> getAliOptions() {
                    ArrayList arrayList = new ArrayList();
                    try {
                        Gson gson = new Gson();
                        String strA = k.a(k.d("/config.json"));
                        if (strA.length() > 0) {
                            String asString = ((JsonObject) gson.fromJson(strA, JsonObject.class)).get("aliQuality").getAsString();
                            if ("阿里原画".equals(asString)) {
                                arrayList.add("阿里原画");
                            } else if ("阿里普画".equals(asString)) {
                                arrayList.add("阿里普画");
                            } else if ("阿里原画|阿里普画".equals(asString)) {
                                arrayList.add("阿里原画");
                                arrayList.add("阿里普画");
                            } else if ("阿里普画|阿里原画".equals(asString)) {
                                arrayList.add("阿里普画");
                                arrayList.add("阿里原画");
                            } else {
                                arrayList.add("阿里原画");
                            }
                        } else {
                            arrayList.add("阿里原画");
                        }
                    } catch (Exception e) {
                        arrayList.add("阿里原画");
                    }
                    return arrayList;
                }

                /* JADX WARN: Code duplicated, block: B:12:0x0048 A[Catch: Exception -> 0x004e, TRY_LEAVE, TryCatch #0 {Exception -> 0x004e, blocks: (B:3:0x0005, B:5:0x001a, B:7:0x0034, B:9:0x003a, B:11:0x0042, B:12:0x0048), top: B:17:0x0005 }] */
                public static List<String> getBaiduOptions() {
                    ArrayList arrayList = new ArrayList();
                    try {
                        Gson gson = new Gson();
                        String strA = k.a(k.d("/config.json"));
                        if (strA.length() > 0) {
                            String asString = ((JsonObject) gson.fromJson(strA, JsonObject.class)).get("baiduQuality").getAsString();
                            if (!"百度原画".equals(asString) && "百度无限".equals(asString)) {
                                arrayList.add("百度无限");
                            } else {
                                arrayList.add("百度原画");
                            }
                        } else {
                            arrayList.add("百度原画");
                        }
                    } catch (Exception e) {
                        arrayList.add("百度原画");
                    }
                    return arrayList;
                }

                public static List<String> getGuangyaOptions() {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("光鸭原画");
                    return arrayList;
                }

                public static List<String> getMobileOptions() {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("移动普画");
                    return arrayList;
                }

                public static List<String> getMyBaiduOptions() {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("百度原画");
                    return arrayList;
                }

                public static List<String> getMyQuarkOptions() {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("夸克原画");
                    return arrayList;
                }

                public static List<String> getMyUCOptions() {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("UC原画");
                    return arrayList;
                }

                public static List<String> getQuarkOptions() {
                    ArrayList arrayList = new ArrayList();
                    try {
                        Gson gson = new Gson();
                        String strA = k.a(k.d("/config.json"));
                        if (strA.length() > 0) {
                            String asString = ((JsonObject) gson.fromJson(strA, JsonObject.class)).get("quarkQuality").getAsString();
                            if ("夸克原画".equals(asString)) {
                                arrayList.add("夸克原画");
                            } else if ("夸克普画".equals(asString)) {
                                arrayList.add("夸克普画");
                            } else if ("夸克无限".equals(asString)) {
                                arrayList.add("夸克无限");
                            } else if ("夸克原画|夸克普画".equals(asString)) {
                                arrayList.add("夸克原画");
                                arrayList.add("夸克普画");
                            } else if ("夸克普画|夸克原画".equals(asString)) {
                                arrayList.add("夸克普画");
                                arrayList.add("夸克原画");
                            } else {
                                arrayList.add("夸克原画");
                            }
                        } else {
                            arrayList.add("夸克原画");
                        }
                    } catch (Exception e) {
                        arrayList.add("夸克原画");
                    }
                    return arrayList;
                }

                public static List<String> getTianyiOptions() {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("天翼原画");
                    return arrayList;
                }

                public static List<String> getUCOptions() {
                    ArrayList arrayList = new ArrayList();
                    try {
                        Gson gson = new Gson();
                        String strA = k.a(k.d("/config.json"));
                        if (strA.length() > 0) {
                            String asString = ((JsonObject) gson.fromJson(strA, JsonObject.class)).get("ucQuality").getAsString();
                            if ("UC原画".equals(asString)) {
                                arrayList.add("UC原画");
                            } else if ("UC普画".equals(asString)) {
                                arrayList.add("UC普画");
                            } else if ("UC无限".equals(asString)) {
                                arrayList.add("UC无限");
                            } else if ("UC原画|UC普画".equals(asString)) {
                                arrayList.add("UC原画");
                                arrayList.add("UC普画");
                            } else if ("UC普画|UC原画".equals(asString)) {
                                arrayList.add("UC普画");
                                arrayList.add("UC原画");
                            } else {
                                arrayList.add("UC原画");
                            }
                        } else {
                            arrayList.add("UC原画");
                        }
                    } catch (Exception e) {
                        arrayList.add("UC原画");
                    }
                    return arrayList;
                }

                public static List<String> getXunleiOptions() {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("迅雷原画");
                    return arrayList;
                }

                public static boolean is5266GoProxyActive() {
                    String strL = com.github.catvod.spider.merge.p036k.b.l("http://127.0.0.1:5266/api/ping", new HashMap());
                    return strL != null && strL.equals("ok");
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void p(String str) {
                    String str2;
                    if (ParseCfg.handle(str)) {
                        return;
                    }
                    HashMap map = new HashMap();
                    if ("100".equals(str)) {
                        map.put("site", "ali");
                        str2 = "请使用阿里云盘扫描二维码";
                    } else if ("300".equals(str)) {
                        map.put("site", "quark");
                        str2 = "请使用夸克浏览器扫描二维码";
                    } else if ("500".equals(str)) {
                        map.put("site", "uc");
                        str2 = "请使用UC浏览器扫描二维码";
                    } else if ("700".equals(str)) {
                        map.put("site", "bili");
                        str2 = "请使用哔哩哔哩扫描二维码";
                    } else if ("b300".equals(str)) {
                        map.put("site", "baidu");
                        str2 = "请使用百度网盘扫描二维码";
                    } else if ("x300".equals(str)) {
                        map.put("site", "xunlei");
                        str2 = "请使用迅雷扫描二维码";
                    } else if ("g300".equals(str)) {
                        map.put("site", "guangya");
                        str2 = "请使用光鸭云盘扫描二维码";
                    } else if ("c500".equals(str)) {
                        map.put("site", "cloud189");
                        str2 = "请输入天翼云盘账号密码";
                    } else if ("p300".equals(str)) {
                        map.put("site", "cloud123");
                        str2 = "请输入123云盘账号密码";
                    } else if ("quarktip".equals(str)) {
                        map.put("site", "quarktip");
                        str2 = "夸克网盘帮助";
                    } else {
                        if (!"uctip".equals(str)) {
                            if ("189tip".equals(str)) {
                                map.put("site", "189tip");
                                str2 = "天翼账号无法登录？";
                            } else {
                                if (!"homePage".equals(str) && !"danmuSetting".equals(str) && !"panOrder".equals(str) && !"pansou".equals(str) && !"panView".equals(str) && !"proxyMode".equals(str) && !"backup".equals(str) && !"aliThread".equals(str) && !"quarkThread".equals(str) && !"ucThread".equals(str) && !"baiduThread".equals(str) && !"xunleiThread".equals(str) && !"guangyaThread".equals(str) && !"aliQuality".equals(str) && !"quarkQuality".equals(str) && !"ucQuality".equals(str) && !"baiduQuality".equals(str) && !"123Quality".equals(str) && !"update".equals(str) && !"newaliyun".equals(str) && !"newquark".equals(str) && !"newuc".equals(str) && !"newbaidu".equals(str) && !"newxunlei".equals(str) && !"newguangya".equals(str) && !"new189".equals(str) && !"new123".equals(str) && !"newbili".equals(str)) {
                                    if ("200".equals(str)) {
                                        clearFileWithDoubleCheck("/aliyun.txt", "");
                                        return;
                                    }
                                    if ("400".equals(str)) {
                                        clearFileWithDoubleCheck("/quark_cookie.txt", "");
                                        return;
                                    }
                                    if ("400token".equals(str)) {
                                        clearFileWithDoubleCheck("/quark_token.txt", "");
                                        return;
                                    }
                                    if ("c400".equals(str)) {
                                        clearFileWithDoubleCheck("/cloud189.txt", "");
                                        return;
                                    }
                                    if ("p400".equals(str)) {
                                        clearFileWithDoubleCheck("/cloud123.txt", "");
                                        return;
                                    }
                                    if ("b400".equals(str)) {
                                        clearFileWithDoubleCheck("/baidu.txt", "");
                                        return;
                                    }
                                    if ("x400".equals(str)) {
                                        clearFileWithDoubleCheck("/xunlei.txt", "free_thunder");
                                        return;
                                    }
                                    if ("g400".equals(str)) {
                                        clearFileWithDoubleCheck("/guangya.txt", "free_guangya");
                                        return;
                                    }
                                    if ("600".equals(str)) {
                                        clearFileWithDoubleCheck("/uc_cookie.txt", "");
                                        return;
                                    }
                                    if ("600token".equals(str)) {
                                        clearFileWithDoubleCheck("/uc_token.txt", "");
                                        return;
                                    }
                                    if ("800".equals(str)) {
                                        clearFileWithDoubleCheck("/bili_cookie.txt", "");
                                        return;
                                    }
                                    if ("quarktoken".equals(str)) {
                                        t.t().D();
                                        return;
                                    }
                                    if ("uctoken".equals(str)) {
                                        m.t().D();
                                        return;
                                    }
                                    if ("cleandanmu".equals(str)) {
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        if (jCurrentTimeMillis - lastResetClickTime >= 500) {
                                            lastResetClickTime = jCurrentTimeMillis;
                                            return;
                                        } else {
                                            lastResetClickTime = 0L;
                                            H.cleanDanmu();
                                            return;
                                        }
                                    }
                                    if ("recovery".equals(str)) {
                                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                                        if (jCurrentTimeMillis2 - lastResetClickTime < 500) {
                                            lastResetClickTime = 0L;
                                            H.backupsConfig();
                                            return;
                                        } else {
                                            lastResetClickTime = jCurrentTimeMillis2;
                                            I.i("⚠️ 为防止误操作，请双击确认重置");
                                            return;
                                        }
                                    }
                                    return;
                                }
                                map.put("site", str);
                                map.put("flag", "");
                            }
                            G.q().z(map);
                        }
                        map.put("site", "uctip");
                        str2 = "UC网盘帮助";
                    }
                    map.put("flag", str2);
                    G.q().z(map);
                }

                public String action(String str) {
                    Init.execute(new RunnableC0294p(this, str, 3));
                    return "";
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    com.github.catvod.spider.merge.p028c.e eVar;
                    String str3;
                    String str4;
                    try {
                        ArrayList arrayList = new ArrayList();
                        if ("alipan".equals(str)) {
                            String strD = d(k.a(k.b("/aliyun.txt")));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("newaliyun", "阿里个人中心", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/8Yr6/1200X800/aliyun.jpg/webp", TextUtils.isEmpty(strD) ? "未登录" : strD, "newaliyun"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("100", "设置阿里Token", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/8Yr6/1200X800/aliyun.jpg/webp", "点击设置", "100"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("200", "清除阿里Token", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/8Yr6/1200X800/aliyun.jpg/webp", "双击清除", "200"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("aliQuality", "阿里云盘画质", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/8Yr6/1200X800/aliyun.jpg/webp", new JsonParser().parse(k.a(k.d("/config.json"))).getAsJsonObject().get("aliQuality").getAsString(), "aliQuality"));
                            eVar = new com.github.catvod.spider.merge.p028c.e("aliThread", "阿里云盘线程", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/8Yr6/1200X800/aliyun.jpg/webp", "当前线程:" + new JsonParser().parse(k.a(k.d("/config.json"))).getAsJsonObject().get("aliThread").getAsString(), "aliThread");
                        } else if ("quark".equals(str)) {
                            String strA = a(k.a(k.b("/quark_cookie.txt")));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("newquark", "夸克个人中心", "https://img.51shazhu.com/autoupload/g1b6f/20260807/bsds/1200X800/quark.jpg/webp", TextUtils.isEmpty(strA) ? "未登录" : strA, "newquark"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("300", "设置夸克Cookie", "https://img.51shazhu.com/autoupload/g1b6f/20260807/bsds/1200X800/quark.jpg/webp", "点击设置", "300"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("quarktoken", "设置夸克 TV Token", "https://img.51shazhu.com/autoupload/g1b6f/20260807/bsds/1200X800/quark.jpg/webp", "点击设置", "quarktoken"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("400", "清除夸克Cookie", "https://img.51shazhu.com/autoupload/g1b6f/20260807/bsds/1200X800/quark.jpg/webp", "双击清除", "400"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("400token", "清除夸克TV Token", "https://img.51shazhu.com/autoupload/g1b6f/20260807/bsds/1200X800/quark.jpg/webp", "双击清除", "400token"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("quarkQuality", "夸克网盘画质", "https://img.51shazhu.com/autoupload/g1b6f/20260807/bsds/1200X800/quark.jpg/webp", new JsonParser().parse(k.a(k.d("/config.json"))).getAsJsonObject().get("quarkQuality").getAsString(), "quarkQuality"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("quarkThread", "夸克网盘线程", "https://img.51shazhu.com/autoupload/g1b6f/20260807/bsds/1200X800/quark.jpg/webp", "当前线程:" + new JsonParser().parse(k.a(k.d("/config.json"))).getAsJsonObject().get("quarkThread").getAsString(), "quarkThread"));
                            eVar = new com.github.catvod.spider.merge.p028c.e("quarktip", "夸克网盘帮助", "https://img.51shazhu.com/autoupload/g1b6f/20260807/bsds/1200X800/quark.jpg/webp", "点击查看", "quarktip");
                        } else if ("uc".equals(str)) {
                            String strA2 = a(k.a(k.b("/uc_cookie.txt")));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("newuc", "UC个人中心", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/kbEn/1200X800/uc.jpg/webp", TextUtils.isEmpty(strA2) ? "未登录" : strA2, "newuc"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("500", "设置UC Cookie", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/kbEn/1200X800/uc.jpg/webp", "点击设置", "500"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("uctoken", "设置UC TV Token", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/kbEn/1200X800/uc.jpg/webp", "点击设置", "uctoken"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("600", "清除UC Cookie", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/kbEn/1200X800/uc.jpg/webp", "双击清除", "600"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("600token", "清除UC TV Token", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/kbEn/1200X800/uc.jpg/webp", "双击清除", "600token"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("ucQuality", "UC网盘画质", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/kbEn/1200X800/uc.jpg/webp", new JsonParser().parse(k.a(k.d("/config.json"))).getAsJsonObject().get("ucQuality").getAsString(), "ucQuality"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("ucThread", "UC网盘线程", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/kbEn/1200X800/uc.jpg/webp", "当前线程:" + new JsonParser().parse(k.a(k.d("/config.json"))).getAsJsonObject().get("ucThread").getAsString(), "ucThread"));
                            eVar = new com.github.catvod.spider.merge.p028c.e("uctip", "UC网盘帮助", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/kbEn/1200X800/uc.jpg/webp", "点击查看", "uctip");
                        } else if ("cloud189".equals(str)) {
                            String strC = c(k.a(k.b("/cloud189.txt")));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("new189", "天翼个人中心", "https://img.51shazhu.com/autoupload/g1b6f/20260807/kltE/1200X800/189.jpg/webp", TextUtils.isEmpty(strC) ? "未登录" : strC, "new189"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("c500", "设置天翼账号密码", "https://img.51shazhu.com/autoupload/g1b6f/20260807/kltE/1200X800/189.jpg/webp", "点击设置", "c500"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("c400", "清除天翼Token", "https://img.51shazhu.com/autoupload/g1b6f/20260807/kltE/1200X800/189.jpg/webp", "双击清除", "c400"));
                            eVar = new com.github.catvod.spider.merge.p028c.e("189tip", "天翼云盘帮助", "https://img.51shazhu.com/autoupload/g1b6f/20260807/kltE/1200X800/189.jpg/webp", "点击查看", "189tip");
                        } else if ("cloud123".equals(str)) {
                            String strA3 = a(k.a(k.b("/cloud123.txt")));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("new123", "123个人中心", "https://img.51shazhu.com/autoupload/g1b6f/20260806/bp2h/1200X800/123.jpg/webp", TextUtils.isEmpty(strA3) ? "未登录" : strA3, "new123"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("p300", "设置123账号密码", "https://img.51shazhu.com/autoupload/g1b6f/20260806/bp2h/1200X800/123.jpg/webp", "点击设置", "p300"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("p400", "清除123 Token", "https://img.51shazhu.com/autoupload/g1b6f/20260806/bp2h/1200X800/123.jpg/webp", "双击清除", "p400"));
                            eVar = new com.github.catvod.spider.merge.p028c.e("123Quality", "123云盘画质", "https://img.51shazhu.com/autoupload/g1b6f/20260806/bp2h/1200X800/123.jpg/webp", new JsonParser().parse(k.a(k.d("/config.json"))).getAsJsonObject().get("123Quality").getAsString(), "123Quality");
                        } else if ("baidu".equals(str)) {
                            String strB = b(k.a(k.b("/baidu.txt")));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("newbaidu", "百度个人中心", "https://img.51shazhu.com/autoupload/g1b6f/20260806/V6JN/1200X800/baidu.jpg/webp", TextUtils.isEmpty(strB) ? "未登录" : strB, "newbaidu"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("b300", "设置百度Cookie", "https://img.51shazhu.com/autoupload/g1b6f/20260806/V6JN/1200X800/baidu.jpg/webp", "点击设置", "b300"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("b400", "清除百度Cookie", "https://img.51shazhu.com/autoupload/g1b6f/20260806/V6JN/1200X800/baidu.jpg/webp", "双击清除", "b400"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("baiduQuality", "百度网盘画质", "https://img.51shazhu.com/autoupload/g1b6f/20260806/V6JN/1200X800/baidu.jpg/webp", new JsonParser().parse(k.a(k.d("/config.json"))).getAsJsonObject().get("baiduQuality").getAsString(), "baiduQuality"));
                            eVar = new com.github.catvod.spider.merge.p028c.e("baiduThread", "百度网盘线程", "https://img.51shazhu.com/autoupload/g1b6f/20260806/V6JN/1200X800/baidu.jpg/webp", "当前线程:" + new JsonParser().parse(k.a(k.d("/config.json"))).getAsJsonObject().get("baiduThread").getAsString(), "baiduThread");
                        } else if ("xunlei".equals(str)) {
                            String strB2 = b(k.a(k.b("/xunlei.txt")));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("newxunlei", "迅雷个人中心", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260623/4oPO/1200X800/xunlei.jpg/webp", TextUtils.isEmpty(strB2) ? "未登录" : strB2, "newxunlei"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("x300", "设置迅雷Token", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260623/4oPO/1200X800/xunlei.jpg/webp", "点击设置", "x300"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("x400", "清除迅雷Token", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260623/4oPO/1200X800/xunlei.jpg/webp", "双击清除", "x400"));
                            eVar = new com.github.catvod.spider.merge.p028c.e("xunleiThread", "迅雷云盘线程", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260623/4oPO/1200X800/xunlei.jpg/webp", "当前线程:" + new JsonParser().parse(k.a(k.d("/config.json"))).getAsJsonObject().get("xunleiThread").getAsString(), "xunleiThread");
                        } else if ("guangya".equals(str)) {
                            String strB3 = b(k.a(k.b("/guangya.txt")));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("newguangya", "光鸭个人中心", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260625/kqrL/1200X800/guangya.jpg/webp", TextUtils.isEmpty(strB3) ? "未登录" : strB3, "newguangya"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("g300", "设置光鸭Token", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260625/kqrL/1200X800/guangya.jpg/webp", "点击设置", "g300"));
                            eVar = new com.github.catvod.spider.merge.p028c.e("g400", "清除光鸭Token", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260625/kqrL/1200X800/guangya.jpg/webp", "双击清除", "g400");
                        } else if ("bili".equals(str)) {
                            String strA4 = a(k.a(k.b("/bili_cookie.txt")));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("newbili", "哔哩个人中心", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/3lGI/1200X800/bili.jpg/webp", TextUtils.isEmpty(strA4) ? "未登录" : strA4, "newbili"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("700", "设置哔哩Cookie", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/3lGI/1200X800/bili.jpg/webp", "点击设置", "700"));
                            eVar = new com.github.catvod.spider.merge.p028c.e("800", "清除哔哩Cookie", "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/3lGI/1200X800/bili.jpg/webp", "双击清除", "800");
                        } else {
                            if (!"other".equals(str)) {
                                if ("recovery".equals(str)) {
                                    eVar = new com.github.catvod.spider.merge.p028c.e("recovery", "重置配置中心", "https://img.51shazhu.com/autoupload/g1b6f/20260818/hh9g/1200X800/recovery.jpg/webp", "双击重置", "recovery");
                                }
                                com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                                cVar.i(1, 1, 1, 1);
                                cVar.w(arrayList);
                                return cVar.toString();
                            }
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e(ParseCfg.FLAG, "解析配置", "https://pic2.ziyuan.wang/user/Easy/2026/12/73259_ad205dcc7cd78.png", "点击设置", ParseCfg.FLAG));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("homePage", "主页管理", "https://img.51shazhu.com/autoupload/g1b6f/20260816/3Bad/1200X800/homepage.jpg/webp", "点击设置", "homePage"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("danmuSetting", "弹幕管理", "https://img.51shazhu.com/autoupload/g1b6f/20260816/afQD/1600X1068/danmucolor.jpg/webp", "点击设置", "danmuSetting"));
                            if ("Go多线程".equals(new JsonParser().parse(k.a(k.d("/config.json"))).getAsJsonObject().get("proxyMode").getAsString())) {
                                str3 = "当前模式:GO多线程";
                                str4 = "https://img.51shazhu.com/autoupload/g1b6f/20260816/knNx/1200X800/go.jpg/webp";
                            } else {
                                str3 = "当前模式:Java多线程";
                                str4 = "https://img.51shazhu.com/autoupload/g1b6f/20260816/dsOE/1200X800/java.jpg/webp";
                            }
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("proxyMode", "多线程代理模式", str4, str3, "proxyMode"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("pansou", "盘搜域名", "https://img.51shazhu.com/autoupload/g1b6f/20260816/R9k2/1200X800/pansou.jpg/webp", new JsonParser().parse(k.a(k.d("/config.json"))).getAsJsonObject().get("pansouUrl").getAsString(), "pansou"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("panOrder", "云盘排序", "https://img.51shazhu.com/autoupload/g1b6f/20260816/sW0O/1200X800/panorder.jpg/webp", "点击设置", "panOrder"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("panView", "云盘搜索视图", "https://img.51shazhu.com/autoupload/g1b6f/20260816/wVEI/1200X800/panview.jpg/webp", new JsonParser().parse(k.a(k.d("/config.json"))).getAsJsonObject().get("panView").getAsString(), "panView"));
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e("backup", "数据备份", "https://img.51shazhu.com/autoupload/g1b6f/20260816/Kt6M/1200X800/backup.jpg/webp", "点击设置", "backup"));
                            eVar = new com.github.catvod.spider.merge.p028c.e("cleandanmu", "清理弹幕缓存", "https://img.51shazhu.com/autoupload/g1b6f/20260816/2X66/1200X800/danmuclean.jpg/webp", "双击清理", "cleandanmu");
                        }
                        arrayList.add(eVar);
                        com.github.catvod.spider.merge.p028c.c cVar2 = new com.github.catvod.spider.merge.p028c.c();
                        cVar2.i(1, 1, 1, 1);
                        cVar2.w(arrayList);
                        return cVar2.toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                public String detailContent(List<String> list) {
                    try {
                        Init.interceptActivityStart();
                        p(list.get(0));
                        return "";
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                public String homeContent(boolean z) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        JSONObject jSONObject = new JSONObject("{\"综合配置\":\"other\",\"夸克网盘配置\":\"quark\",\"UC网盘配置\":\"uc\",\"百度网盘配置\":\"baidu\",\"迅雷云盘配置\":\"xunlei\",\"光鸭云盘配置\":\"guangya\",\"天翼云盘配置\":\"cloud189\",\"123云盘配置\":\"cloud123\",\"阿里云盘配置\":\"alipan\",\"哔哩配置\":\"bili\",\"重置配置\":\"recovery\"}");
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            arrayList.add(new com.github.catvod.spider.merge.p028c.a(jSONObject.optString(next), next, null));
                        }
                        return com.github.catvod.spider.merge.p028c.c.p(arrayList, new ArrayList());
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                public void init(Context context, String str) {
                    try {
                        super.init(context, str);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    Init.checkPermission();
                }
            }
