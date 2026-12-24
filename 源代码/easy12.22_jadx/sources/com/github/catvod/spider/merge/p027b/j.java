            package com.github.catvod.spider.merge.p027b;

            import android.graphics.Bitmap;
            import android.graphics.BitmapFactory;
            import android.net.Uri;
            import android.os.Build;
            import android.text.TextUtils;
            import android.util.Log;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.Config;
            import com.github.catvod.spider.merge.p028c.c;
            import com.github.catvod.spider.merge.p028c.e;
            import com.github.catvod.spider.merge.p036k.d;
            import com.github.catvod.spider.merge.p038m.I;
            import com.github.catvod.spider.merge.p038m.k;
            import com.github.catvod.spider.merge.p038m.l;
            import com.github.catvod.spider.merge.y.f;
            import java.io.File;
            import java.io.UnsupportedEncodingException;
            import java.net.URLEncoder;
            import java.text.SimpleDateFormat;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.Collection;
            import java.util.Collections;
            import java.util.Date;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.List;
            import java.util.Map;
            import java.util.Random;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class j {
                private static Map<String, String> bdclndMap;
                private static String cookie;
                private static Bitmap d;
                private static String devUid;
                private static String deviceId;
                private static String e;
                private static String pdevUid;
                private static Map<String, List<Long>> shareFsIdMap;
                private static Map<String, String> ukMap;
                CacheEntry cacheEntry;
                private String a = "";
                private String b = "";
                private String randsk = "";
                private String uk = "";
                private String shareIdLong = "";
                private String randomFsId = "";
                private String to = "";
                private String fileId = "";
                private HashMap c = new HashMap();

                class CacheEntry {
                    public String key;
                    public String value;

                    CacheEntry(String str, String str2) {
                        this.key = str;
                        this.value = str2;
                    }
                }

                private static class a {
                    static volatile j a = new j();
                }

                class b implements Runnable {
                    b() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Thread.sleep(3000L);
                        } catch (InterruptedException unused) {
                        }
                        try {
                            j.this.deleteFileAsync();
                        } catch (Exception e) {
                            Log.e("DeleteFile", e.getMessage());
                        }
                    }
                }

                private String a(String str) {
                    boolean z = false;
                    String key = "";
                    String str2 = key;
                    String str3 = str2;
                    Map<String, List<Long>> map = shareFsIdMap;
                    if (map != null) {
                        loop0: for (Map.Entry<String, List<Long>> entry : map.entrySet()) {
                            List<Long> value = entry.getValue();
                            if (value != null) {
                                Iterator<Long> it = value.iterator();
                                while (it.hasNext()) {
                                    if (it.next().toString().equals(str)) {
                                        key = entry.getKey();
                                        str2 = bdclndMap.get(key);
                                        str3 = ukMap.get(key);
                                        z = true;
                                        break loop0;
                                    }
                                }
                            }
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("https://pan.baidu.com/share/transfer?shareid=");
                    if (!z) {
                        key = (String) this.c.get("shareid");
                    }
                    sb.append(key);
                    sb.append("&from=");
                    sb.append(!z ? (String) this.c.get("uk") : str3);
                    sb.append("&sekey=");
                    sb.append(!z ? (String) this.c.get("sekey") : str2);
                    sb.append("&ondup=newcopy&async=1&channel=chunlei&web=1&app_id=250528");
                    String string = sb.toString();
                    HashMap map2 = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str);
                    map2.put("fsidlist", arrayList.toString());
                    map2.put("path", "/");
                    JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.g(string, map2, g()).a());
                    if (jSONObject.optInt("errno") != 0) {
                        return "";
                    }
                    String strOptString = jSONObject.optJSONObject("extra").optJSONArray("list").optJSONObject(0).optString("to");
                    return TextUtils.isEmpty(strOptString) ? "" : strOptString;
                }

                public static String a(String str, String str2) {
                    if (str != null && !str.trim().isEmpty()) {
                        String strTrim = str.replace(';', ' ').replace('\r', ' ').replace('\n', ' ').trim();
                        if (!strTrim.isEmpty()) {
                            return strTrim;
                        }
                    }
                    return str2;
                }

                public static String b() {
                    return "android_" + a(Build.VERSION.RELEASE, "12") + "_" + a(Build.MODEL, "24031PN0DC") + "_bd-netdisk_1523a";
                }

                /* JADX INFO: renamed from: b, reason: collision with other method in class */
                private void m13b() {
                    try {
                        Log.d("DeleteFile", "=== deleteFile() start ===");
                        String str = this.fileId;
                        if (TextUtils.isEmpty(str)) {
                            return;
                        }
                        String str2 = "https://pan.baidu.com/api/filemanager?async=1&onnest=fail&opera=delete&bdstoken=" + m14h();
                        HashMap map = new HashMap();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(str);
                        map.put("filelist", new JSONArray((Collection) arrayList).toString());
                        new JSONObject(com.github.catvod.spider.merge.p036k.b.g(str2, map, h()).a());
                        Log.d("DeleteFile", "=== deleteFile() end ===");
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }

                public static String c() {
                    return com.github.catvod.spider.merge.A.a.g("netdisk;13.40.3;", a(Build.MODEL, "24031PN0DC"), ";android-android;", a(Build.VERSION.RELEASE, "12"), ";JSbridge4.4.0;jointBridge;1.1.0;");
                }

                private void c(String str, String str2, String str3, String str4, List<com.github.catvod.spider.merge.p030e.a> list) {
                    try {
                        String str5 = "https://pan.baidu.com/share/list?is_from_web=true&sekey=" + str + "&uk=" + str2 + "&shareid=" + str3 + "&order=name&desc=1&showempty=0&view_mode=1&web=1&page=1&num=100&dir=" + URLEncoder.encode(str4) + "&channel=chunlei&web=1&app_id=250528&bdstoken=" + m14h();
                        Map<String, String> mapG = g();
                        ((HashMap) mapG).put("Cookie", "BDCLND=" + str);
                        String strL = com.github.catvod.spider.merge.p036k.b.l(str5, mapG);
                        parseAndStoreShareInfo(strL, str);
                        com.github.catvod.spider.merge.p030e.b bVarE = com.github.catvod.spider.merge.p030e.b.e(strL);
                        if (bVarE.a() == 0) {
                            List<com.github.catvod.spider.merge.p030e.a> listB = bVarE.b();
                            ArrayList arrayList = new ArrayList();
                            for (com.github.catvod.spider.merge.p030e.a aVar : listB) {
                                if (aVar.m23f()) {
                                    SpiderDebug.log(aVar.toString());
                                    list.add(aVar);
                                } else if (aVar.b() == 1) {
                                    arrayList.add(aVar);
                                }
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                c(str, str2, str3, ((com.github.catvod.spider.merge.p030e.a) it.next()).c(), list);
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }

                public static String d() {
                    return com.github.catvod.spider.merge.A.a.g("netdisk;P2SP;13.40.3;", a(Build.MODEL, "24031PN0DC"), ";android-android;", a(Build.VERSION.RELEASE, "12"), ";JSbridge4.4.0;jointBridge;1.1.0;");
                }

                public static String extractLastPart(String str) {
                    if (str == null) {
                        return null;
                    }
                    String[] strArrSplit = str.split("/");
                    int length = strArrSplit.length;
                    if (3 >= 3) {
                        return strArrSplit[strArrSplit.length - 1];
                    }
                    return null;
                }

                public static j f() {
                    return a.a;
                }

                private Map<String, String> g() {
                    HashMap mapC = h.c("User-Agent", c(), "Accept", "application/json, text/plain, */*");
                    mapC.put("Cookie", j());
                    mapC.put("Content-Type", "application/x-www-form-urlencoded");
                    mapC.put("Referer", "https://pan.baidu.com/");
                    mapC.put("Origin", "https://pan.baidu.com");
                    return mapC;
                }

                private String getVideoUrl(String str) {
                    String strEncode;
                    JSONObject jSONObjectOptJSONObject;
                    String key = null;
                    String str2 = null;
                    String str3 = null;
                    boolean z = false;
                    Map<String, List<Long>> map = shareFsIdMap;
                    if (map == null) {
                        return "";
                    }
                    loop0: for (Map.Entry<String, List<Long>> entry : map.entrySet()) {
                        List<Long> value = entry.getValue();
                        if (value != null) {
                            Iterator<Long> it = value.iterator();
                            while (it.hasNext()) {
                                if (it.next().toString().equals(str)) {
                                    key = entry.getKey();
                                    str2 = bdclndMap.get(key);
                                    str3 = ukMap.get(key);
                                    z = true;
                                    break loop0;
                                }
                            }
                        }
                    }
                    if (!z) {
                        return "";
                    }
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    Matcher matcher = Pattern.compile("BDUSS=([^;]+)").matcher(j());
                    matcher.find();
                    String strGroup = matcher.group(1);
                    String strL = l();
                    String strI = com.github.catvod.spider.merge.A.a.i(com.github.catvod.spider.merge.A.a.i(strGroup) + strL + "ebrcUYiuxaZv2XGu7KIYKxUrqfnOfpDF" + strValueOf + "73CED981D0F186D12BC18CAE1684FFD5|VSRCQTF6W13.40.3ae5821440fab5e1a61a025f014bd8972");
                    try {
                        strEncode = URLEncoder.encode("73CED981D0F186D12BC18CAE1684FFD5|VSRCQTF6W", "UTF-8");
                    } catch (UnsupportedEncodingException unused) {
                        strEncode = "73CED981D0F186D12BC18CAE1684FFD5|VSRCQTF6W";
                    }
                    String str4 = "https://pan.baidu.com/share/list?shareid=" + key + "&uk=" + str3 + "&fid=" + str + "&sekey=" + str2 + "&origin=dlna&devuid=" + strEncode + "&clienttype=1&channel=" + b() + "&version=13.40.3&time=" + strValueOf + "&rand=" + strI;
                    Map<String, String> mapH = h();
                    JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(str4, mapH));
                    SpiderDebug.log(jSONObject.toString());
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("list");
                    return (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) ? "" : com.github.catvod.spider.merge.p036k.b.b(jSONObjectOptJSONObject.optString("dlink"), mapH);
                }

                private Map<String, String> h() {
                    HashMap map = new HashMap();
                    map.put("Referer", "https://pan.baidu.com/");
                    map.put("Origin", "https://pan.baidu.com");
                    map.put("Cookie", j());
                    map.put("User-Agent", c());
                    return map;
                }

                private Map<String, String> i() {
                    HashMap map = new HashMap();
                    map.put("Cookie", j());
                    map.put("User-Agent", c());
                    return map;
                }

                private String m(String str) {
                    if (str != null) {
                        try {
                            if (!str.isEmpty()) {
                                ArrayList arrayList = new ArrayList(Arrays.asList(str.split("/+")));
                                boolean z = !arrayList.isEmpty() && ((String) arrayList.get(0)).isEmpty();
                                if (arrayList.isEmpty()) {
                                    return "";
                                }
                                int size = arrayList.size() - 1;
                                if (size >= 0) {
                                    arrayList.remove(size);
                                }
                                if (z && arrayList.size() == 1 && ((String) arrayList.get(0)).isEmpty()) {
                                    return "/";
                                }
                                StringBuilder sb = new StringBuilder();
                                Iterator it = arrayList.iterator();
                                if (it.hasNext()) {
                                    while (true) {
                                        sb.append((CharSequence) it.next());
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        sb.append((CharSequence) "/");
                                    }
                                }
                                String string = sb.toString();
                                return (z && string.isEmpty()) ? "/" : string;
                            }
                        } catch (Exception unused) {
                        }
                    }
                    return str;
                }

                public static boolean o() {
                    try {
                        HashMap map = new HashMap();
                        map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        map.put("Referer", "https://pan.baidu.com/");
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://passport.baidu.com/v2/api/getqrcode?lp=pc&qrloginfrom=pc", map));
                        SpiderDebug.log(jSONObject.toString());
                        String str = "https://" + jSONObject.optString("imgurl") + "&logPage=traceId%3Apc_loginv5_1742970205%2ClogPage%3Aloginv5";
                        SpiderDebug.log(str);
                        e = jSONObject.optString("sign");
                        byte[] bArrBytes = com.github.catvod.spider.merge.p036k.b.c(str).body().bytes();
                        d = BitmapFactory.decodeByteArray(bArrBytes, 0, bArrBytes.length);
                        return !TextUtils.isEmpty(e);
                    } catch (Exception unused) {
                        return false;
                    }
                }

                private static void parseAndStoreShareInfo(String str, String str2) {
                    JSONObject jSONObject = new JSONObject(str);
                    String strOptString = jSONObject.optString("share_id");
                    String strOptString2 = jSONObject.optString("uk");
                    if (bdclndMap == null) {
                        bdclndMap = new HashMap();
                    }
                    if (ukMap == null) {
                        ukMap = new HashMap();
                    }
                    Map<String, String> map = bdclndMap;
                    String str3 = map.get(strOptString);
                    if (str3 == null || !str3.equals(str2)) {
                        map.put(strOptString, str2);
                    }
                    Map<String, String> map2 = ukMap;
                    String str4 = map2.get(strOptString);
                    if (str4 == null || !str4.equals(strOptString2)) {
                        map2.put(strOptString, strOptString2);
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("list");
                    if (jSONArrayOptJSONArray != null) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject != null) {
                                storeShareFsId(strOptString, Long.valueOf(jSONObjectOptJSONObject.optLong("fs_id")));
                            }
                        }
                    }
                }

                public static void processShare(j jVar) {
                    String[] strArrSplit = "https://pan.baidu.com/s/1Ybxg5zKk6pGaE3FNdnKLkw?pwd=jaw1|https://pan.baidu.com/s/1jg9963MVmT5V7gAjF1_T-Q?pwd=8hvu|https://pan.baidu.com/s/1f5RuZOnxpmSpVxYvmZqxfA?pwd=94du".split("\\|");
                    String str = strArrSplit[new Random().nextInt(strArrSplit.length)];
                    com.github.catvod.spider.merge.p036k.b.l(str, jVar.g());
                    String[] strArrSplit2 = str.replace("https://pan.baidu.com/s/", "").split("\\?pwd=");
                    jVar.verifyShare(strArrSplit2[0], strArrSplit2[1]);
                    cookie = jVar.j();
                    String str2 = jVar.shareIdLong;
                    if (str2.isEmpty()) {
                        return;
                    }
                    String str3 = jVar.uk;
                    if (str3.isEmpty()) {
                        return;
                    }
                    String str4 = jVar.randsk;
                    if (str4.isEmpty()) {
                        return;
                    }
                    String str5 = jVar.randomFsId;
                    if (str5.isEmpty()) {
                        return;
                    }
                    String strTransferFile = jVar.transferFile(str2, str3, str4, str5);
                    if (strTransferFile.isEmpty() || !jVar.getUrl(strTransferFile)) {
                        return;
                    }
                    k.c(k.d("bdtime"), new SimpleDateFormat("yyyyMMdd").format(new Date()));
                    String str6 = jVar.to;
                    if (TextUtils.isEmpty(str6)) {
                        return;
                    }
                    try {
                        Thread.sleep(3000L);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                    String str7 = "https://pan.baidu.com/api/filemanager?opera=delete" + jVar.getCommonParams();
                    HashMap map = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str6);
                    map.put("filelist", new JSONArray((Collection) arrayList).toString());
                    map.put("async", "1");
                    map.put("ondup", "fail");
                    map.put("bdstoken", jVar.m14h());
                    SpiderDebug.log("删除文件结果: " + com.github.catvod.spider.merge.p036k.b.g(str7, map, jVar.i()).a());
                }

                private String r(String str) {
                    try {
                        return new JSONObject(k.a(a.a.m15i())).optString(str);
                    } catch (Exception unused) {
                        return "";
                    }
                }

                private static void storeShareFsId(String str, Long l) {
                    if (shareFsIdMap == null) {
                        shareFsIdMap = new HashMap();
                    }
                    Map<String, List<Long>> map = shareFsIdMap;
                    List<Long> arrayList = map.get(str);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        map.put(str, arrayList);
                    }
                    if (arrayList.contains(l)) {
                        return;
                    }
                    arrayList.add(l);
                }

                public static boolean t() {
                    try {
                        String str = "https://passport.baidu.com/channel/unicast?channel_id=" + e;
                        HashMap map = new HashMap();
                        map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        map.put("Referer", "https://pan.baidu.com/");
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(str, map));
                        if (jSONObject.optInt("errno") == 0) {
                            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("channel_v"));
                            if (jSONObject2.optInt("status") == 0) {
                                String str2 = "https://passport.baidu.com/v3/login/main/qrbdusslogin?v=" + System.currentTimeMillis() + "&bduss=" + jSONObject2.optString("v");
                                HashMap map2 = new HashMap();
                                d dVarJ = com.github.catvod.spider.merge.p036k.b.j(com.github.catvod.spider.merge.p036k.b.e(), str2, new HashMap(), map, map2);
                                JSONObject jSONObjectOptJSONObject = new JSONObject(dVarJ.a().replace("'", "\"")).optJSONObject("data").optJSONObject("user");
                                String str3 = "";
                                String str4 = "";
                                for (String str5 : dVarJ.c().get("set-cookie")) {
                                    str3 = TextUtils.isEmpty(str3) ? str5.split(";")[0] : str3 + ";" + str5.split(";")[0];
                                    if (str5.contains("BDUSS=")) {
                                        str4 = str5.split(";")[0];
                                    }
                                }
                                map.put("Cookie", str3);
                                for (String str6 : com.github.catvod.spider.merge.p036k.b.j(com.github.catvod.spider.merge.p036k.b.e(), com.github.catvod.spider.merge.p036k.b.b(com.github.catvod.spider.merge.p036k.b.b("https://pan.baidu.com/disk/main?from=homeFlow", map), map), new HashMap(), map, map2).c().get("set-cookie")) {
                                    if (str6.contains("STOKEN=")) {
                                        str4 = str4 + ";" + str6.split(";")[0];
                                        break;
                                    }
                                }
                                jSONObjectOptJSONObject.put("cookie", str4);
                                k.c(a.a.m15i(), jSONObjectOptJSONObject.toString());
                                return true;
                            }
                        }
                        return false;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return false;
                    }
                }

                public final void d(String str, List<com.github.catvod.spider.merge.p030e.a> list) {
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("https://pan.baidu.com/api/list?dir=");
                    sbA.append(URLEncoder.encode(str));
                    Iterator<com.github.catvod.spider.merge.p030e.a> it = com.github.catvod.spider.merge.p030e.b.e(com.github.catvod.spider.merge.p036k.b.l(sbA.toString(), g())).b().iterator();
                    while (it.hasNext()) {
                        list.add(it.next());
                    }
                }

                public void deleteFileAsync() {
                    m13b();
                }

                public final void e(String str, String str2, List<com.github.catvod.spider.merge.p030e.a> list) {
                    try {
                        this.c = new HashMap();
                        String strP = p(str, str2);
                        if (TextUtils.isEmpty(strP)) {
                            return;
                        }
                        this.c.put("sekey", strP);
                        String str3 = "https://pan.baidu.com/share/list?web=5&app_id=250528&desc=1&showempty=0&page=1&num=20&order=name&shorturl=" + str + "&root=1&view_mode=1&channel=chunlei&web=1&bdstoken=" + m14h();
                        Map<String, String> mapG = g();
                        ((HashMap) mapG).put("Cookie", "BDCLND=" + strP);
                        com.github.catvod.spider.merge.p030e.b bVarE = com.github.catvod.spider.merge.p030e.b.e(com.github.catvod.spider.merge.p036k.b.l(str3, mapG));
                        if (bVarE.a() != 0) {
                            SpiderDebug.log("");
                            return;
                        }
                        this.c.put("shareid", bVarE.c());
                        this.c.put("uk", bVarE.d());
                        for (com.github.catvod.spider.merge.p030e.a aVar : bVarE.b()) {
                            if (aVar.m23f()) {
                                list.add(aVar);
                            }
                            if (aVar.b() == 1) {
                                c(strP, (String) this.c.get("uk"), (String) this.c.get("shareid"), "/sharelink" + ((String) this.c.get("shareid")) + "-" + aVar.a() + "/" + aVar.dd(), list);
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }

                public String getCommonParams() {
                    if (deviceId == null) {
                        deviceId = com.github.catvod.spider.merge.A.a.adNum(18);
                    }
                    String strAdHexLower = com.github.catvod.spider.merge.A.a.adHexLower(40);
                    String str = devUid;
                    if (str == null) {
                        String strAdHexUpper = com.github.catvod.spider.merge.A.a.adHexUpper(32);
                        pdevUid = strAdHexUpper;
                        str = strAdHexUpper + "|" + com.github.catvod.spider.merge.A.a.ad(9).toUpperCase();
                        devUid = str;
                    }
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("");
                    sbA.append(System.currentTimeMillis() / 1000);
                    return "&timestamp=" + sbA.toString() + "&channel=" + b() + "&version=13.40.3&cuid=" + str + "&apn_id=1_-1&rand=" + strAdHexLower + "&devuid=" + str + "&pdevuid=" + pdevUid + "&network_type=WIFI&clienttype=1";
                }

                public boolean getUrl(String str) {
                    JSONObject jSONObjectOptJSONObject;
                    String strAdHexLower = com.github.catvod.spider.merge.A.a.adHexLower(40);
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("");
                    sbA.append(System.currentTimeMillis() / 1000);
                    String string = sbA.toString();
                    Uri.Builder builderBuildUpon = Uri.parse("https://d.pcs.baidu.com/rest/2.0/pcs/file").buildUpon();
                    builderBuildUpon.appendQueryParameter("app_id", "250528");
                    builderBuildUpon.appendQueryParameter("ant", "1");
                    builderBuildUpon.appendQueryParameter("check_blue", "1");
                    builderBuildUpon.appendQueryParameter("dtype", "1");
                    builderBuildUpon.appendQueryParameter("eck", "1");
                    builderBuildUpon.appendQueryParameter("ehps", "1");
                    builderBuildUpon.appendQueryParameter("es", "1");
                    builderBuildUpon.appendQueryParameter("esl", "1");
                    builderBuildUpon.appendQueryParameter("stack_type", "1");
                    builderBuildUpon.appendQueryParameter("err_ver", "1.0");
                    builderBuildUpon.appendQueryParameter("ver", "4.0");
                    builderBuildUpon.appendQueryParameter("use", "0");
                    builderBuildUpon.appendQueryParameter("vip", getUser());
                    builderBuildUpon.appendQueryParameter("method", "locatedownload");
                    builderBuildUpon.appendQueryParameter("path", str);
                    builderBuildUpon.appendQueryParameter("version", "2.2.111.205");
                    builderBuildUpon.appendQueryParameter("clienttype", "17");
                    builderBuildUpon.appendQueryParameter("time", string);
                    builderBuildUpon.appendQueryParameter("rand", strAdHexLower);
                    String str2 = devUid;
                    builderBuildUpon.appendQueryParameter("devuid", str2);
                    builderBuildUpon.appendQueryParameter("cuid", str2);
                    builderBuildUpon.appendQueryParameter("channel", "0");
                    builderBuildUpon.appendQueryParameter("version_app", "13.40.3");
                    builderBuildUpon.appendQueryParameter("apn_id", "1_-1");
                    builderBuildUpon.appendQueryParameter("freeisp", "0");
                    builderBuildUpon.appendQueryParameter("queryfree", "0");
                    builderBuildUpon.appendQueryParameter("network_type", "WIFI");
                    builderBuildUpon.appendQueryParameter("deviceid", deviceId);
                    String string2 = builderBuildUpon.build().toString();
                    HashMap map = new HashMap();
                    map.put("User-Agent", d());
                    map.put("Cookie", cookie);
                    String strA = com.github.catvod.spider.merge.p036k.b.g(string2, new HashMap(), map).a();
                    if (strA.contains("error_msg") || !strA.contains("{") || !strA.contains("}")) {
                        return false;
                    }
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(strA).optJSONArray("urls");
                        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                            return false;
                        }
                        String strOptString = jSONObjectOptJSONObject.optString("url", "");
                        if (strOptString.isEmpty()) {
                            return false;
                        }
                        int iNextInt = new Random().nextInt(307201) + 102400;
                        HashMap map2 = new HashMap();
                        map2.put("User-Agent", d());
                        map2.put("Connection", "Keep-Alive");
                        map2.put("Cookie", cookie);
                        map2.put("Range", "bytes=0-" + iNextInt);
                        com.github.catvod.spider.merge.p036k.b.l(strOptString, map2);
                        return true;
                    } catch (Throwable th) {
                        return false;
                    }
                }

                public String getUser() {
                    try {
                        return String.valueOf(new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://pan.baidu.com/rest/2.0/xpan/nas?method=uinfo", h())).getInt("vip_type"));
                    } catch (Throwable th) {
                        return "0";
                    }
                }

                /* JADX INFO: renamed from: h, reason: collision with other method in class */
                public final String m14h() {
                    if (TextUtils.isEmpty(this.a)) {
                        String strOptString = "";
                        try {
                            JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://pan.baidu.com/api/gettemplatevariable?clienttype=0&app_id=250528&web=1&fields=[%22bdstoken%22,%22token%22,%22uk%22,%22isdocuser%22,%22servertime%22]", g()));
                            if (jSONObject.optInt("errno") == 0) {
                                strOptString = jSONObject.optJSONObject("result").optString("bdstoken");
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        this.a = strOptString;
                    }
                    return this.a;
                }

                /* JADX INFO: renamed from: i, reason: collision with other method in class */
                public final File m15i() {
                    return k.b("/baidu.txt");
                }

                public final String j() {
                    return r("cookie");
                }

                public final String k() {
                    com.github.catvod.spider.merge.p030e.b bVarE;
                    if (TextUtils.isEmpty(this.b)) {
                        String strC = "";
                        try {
                            bVarE = com.github.catvod.spider.merge.p030e.b.e(com.github.catvod.spider.merge.p036k.b.l("https://pan.baidu.com/api/search?clienttype=0&app_id=250528&web=1&order=name&desc=1&num=100&page=1&recursion=1&key=TV", g()));
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            bVarE = null;
                        }
                        if (bVarE != null) {
                            for (com.github.catvod.spider.merge.p030e.a aVar : bVarE.b()) {
                                if (aVar.b() == 1 && "/TV".equals(aVar.c())) {
                                    strC = aVar.c();
                                    break;
                                }
                            }
                        }
                        this.b = strC;
                    }
                    if (TextUtils.isEmpty(this.b)) {
                        try {
                            String str = "https://pan.baidu.com/api/create?a=commit&bdstoken=" + m14h();
                            HashMap map = new HashMap();
                            map.put("path", "/TV");
                            map.put("isdir", "1");
                            map.put("block_list", "[]");
                            JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.g(str, map, g()).a());
                            this.b = jSONObject.optInt("errno") == 0 ? jSONObject.optString("path") : "/";
                        } catch (Exception e3) {
                            e3.printStackTrace();
                            this.b = "/";
                        }
                    }
                    return this.b;
                }

                public final String l() {
                    return r("userId");
                }

                public final String l(String str) {
                    try {
                        if (!str.startsWith("/")) {
                            CacheEntry cacheEntry = this.cacheEntry;
                            if (cacheEntry != null && cacheEntry.key.equals(str)) {
                                String str2 = cacheEntry.value;
                                if (!TextUtils.isEmpty(str2)) {
                                    return str2;
                                }
                            }
                            str = a(str);
                            if (f.c(str)) {
                                return "";
                            }
                            this.fileId = str;
                        }
                        String str3 = "https://pan.baidu.com/api/mediainfo?type=M3U8_FLV_264_480&path=" + URLEncoder.encode(str) + "&clienttype=80&origin=dlna";
                        Map<String, String> mapH = h();
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(str3, mapH));
                        SpiderDebug.log(jSONObject.toString());
                        String strB = com.github.catvod.spider.merge.p036k.b.b(jSONObject.optJSONObject("info").optString("dlink"), mapH);
                        if (!str.startsWith("/") && !TextUtils.isEmpty(strB)) {
                            this.cacheEntry = new CacheEntry(str, strB);
                        }
                        new Thread(new b()).start();
                        return strB;
                    } catch (Exception unused) {
                        return "";
                    }
                }

                public final String ll(String str) {
                    try {
                        if (!str.startsWith("/")) {
                            return getVideoUrl(str);
                        }
                        String str2 = "https://pan.baidu.com/api/mediainfo?type=M3U8_FLV_264_480&path=" + URLEncoder.encode(str) + "&clienttype=80&origin=dlna";
                        Map<String, String> mapH = h();
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(str2, mapH));
                        SpiderDebug.log(jSONObject.toString());
                        return com.github.catvod.spider.merge.p036k.b.b(jSONObject.optJSONObject("info").optString("dlink"), mapH);
                    } catch (Exception unused) {
                        return "";
                    }
                }

                public final Bitmap n() {
                    return d;
                }

                public final String p(String str, String str2) {
                    try {
                        String str3 = "https://pan.baidu.com/share/verify?t=" + System.currentTimeMillis() + "&surl=" + str + "&channel=chunlei&web=1&app_id=250528&bdstoken=" + m14h();
                        HashMap map = new HashMap();
                        map.put("pwd", str2);
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.g(str3, map, g()).a());
                        if (jSONObject.optInt("errno") == 0) {
                            return jSONObject.optString("randsk");
                        }
                        jSONObject.optInt("err_msg");
                        SpiderDebug.log("");
                        return "";
                    } catch (Exception unused) {
                    }
                }

                public final String q() {
                    return r("username");
                }

                public String q(String[] strArr, String str) {
                    String str2;
                    if (TextUtils.isEmpty(f().j())) {
                        I.i("还未登录百度账号,请前往【配置中心】登录");
                        return c.l("还未登录百度账号,请前往【配置中心】登录");
                    }
                    String str3 = strArr[0];
                    if (str3.contains("__")) {
                        String[] strArrSplit = str3.split("__");
                        l.c("danmuvodindex", strArrSplit[0]);
                        str2 = strArrSplit[1];
                    } else {
                        str2 = str3;
                    }
                    if (!str.contains("原画") && str.contains("无限")) {
                        String strB = com.github.catvod.spider.merge.F.a.b("baidu", "", str2, "");
                        c cVar = new c();
                        cVar.u(strB);
                        cVar.h();
                        cVar.e(h());
                        return cVar.toString();
                    }
                    String strA = com.github.catvod.spider.merge.F.a.a("baidu", "", str2, "");
                    c cVar2 = new c();
                    cVar2.u(strA);
                    cVar2.h();
                    cVar2.e(h());
                    return cVar2.toString();
                }

                public final e s(String str, String str2) {
                    ArrayList<com.github.catvod.spider.merge.p030e.a> arrayList = new ArrayList();
                    e(str, str2, arrayList);
                    Collections.sort(arrayList);
                    List<String> baiduOptions = Config.getBaiduOptions();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (com.github.catvod.spider.merge.p030e.a aVar : arrayList) {
                        arrayList2.add(aVar.d() + "$" + aVar.d() + "__" + aVar.a());
                    }
                    if (arrayList2.isEmpty()) {
                        return new e();
                    }
                    for (int i = 0; i < baiduOptions.size(); i++) {
                        arrayList3.add(TextUtils.join("#", arrayList2));
                    }
                    e eVar = new e();
                    eVar.j(str);
                    eVar.h(str);
                    eVar.l("https://img.51shazhu.com/autoupload/g1b6f/20260806/V6JN/1200X800/baidu.jpg/webp");
                    eVar.k(extractLastPart(m(((com.github.catvod.spider.merge.p030e.a) arrayList.get(0)).c())));
                    eVar.n(TextUtils.join("$$$", arrayList3));
                    eVar.m(TextUtils.join("$$$", baiduOptions));
                    return eVar;
                }

                public String transferFile(String str, String str2, String str3, String str4) {
                    JSONObject jSONObjectOptJSONObject;
                    JSONArray jSONArrayOptJSONArray;
                    JSONObject jSONObjectOptJSONObject2;
                    try {
                        String str5 = "https://pan.baidu.com/share/transfer?from=" + str2 + "&shareid=" + str + "&sekey=" + str3 + getCommonParams();
                        HashMap map = new HashMap();
                        map.put("path", "/");
                        map.put("async", "1");
                        map.put("ondup", "fail");
                        map.put("force", "0");
                        map.put("fsidlist", "[\"" + str4 + "\"]");
                        map.put("bdstoken", m14h());
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.g(str5, map, i()).a());
                        int iOptInt = jSONObject.optInt("errno");
                        if (iOptInt != 0 || (jSONObjectOptJSONObject = jSONObject.optJSONObject("extra")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list")) == null || jSONArrayOptJSONArray.length() <= 0 || (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                            SpiderDebug.log("转存失败, errno=" + iOptInt + ", err_msg=" + jSONObject.optString("err_msg"));
                            return "";
                        }
                        String strOptString = jSONObjectOptJSONObject2.optString("to");
                        this.to = strOptString;
                        SpiderDebug.log("转存成功: " + strOptString);
                        return strOptString;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return "";
                    }
                }

                public void verifyShare(String str, String str2) {
                    JSONObject jSONObjectOptJSONObject;
                    int length;
                    JSONObject jSONObjectOptJSONObject2;
                    try {
                        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://pan.baidu.com/api/shorturlinfo?type=0&root=1&shorturl=" + str + getCommonParams() + "&bdstoken=" + m14h(), i()));
                        String strValueOf = String.valueOf(jSONObject.optLong("shareid"));
                        String strValueOf2 = String.valueOf(jSONObject.optLong("uk"));
                        String str3 = "https://pan.baidu.com/share/verify?shareid=" + strValueOf + "&uk=" + strValueOf2 + getCommonParams();
                        HashMap map = new HashMap();
                        map.put("pwd", str2);
                        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.g(str3, map, i()).a());
                        if (jSONObject2.optInt("errno") != 0) {
                            SpiderDebug.log("verify失败");
                            return;
                        }
                        String strOptString = jSONObject2.optString("randsk");
                        JSONObject jSONObject3 = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://pan.baidu.com/api/shorturlinfo?type=0&root=1&shareid=" + strValueOf + "&uk=" + strValueOf2 + "&spd=" + strOptString + getCommonParams(), i()));
                        if (jSONObject3.optInt("errno") != 0) {
                            SpiderDebug.log("shorturlinfo获取失败");
                            return;
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("list");
                        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                            SpiderDebug.log("根目录为空");
                            return;
                        }
                        String strOptString2 = jSONObjectOptJSONObject.optString("fs_id");
                        jSONObjectOptJSONObject.optString("server_filename");
                        JSONObject jSONObject4 = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://pan.baidu.com/share/list?shareid=" + strValueOf + "&uk=" + strValueOf2 + "&fid=" + strOptString2 + "&needsublist=1&page=1&sekey=" + strOptString + getCommonParams(), i()));
                        if (jSONObject4.optInt("errno") != 0) {
                            SpiderDebug.log("list子目录失败");
                            return;
                        }
                        JSONArray jSONArrayOptJSONArray2 = jSONObject4.optJSONArray("list");
                        if (jSONArrayOptJSONArray2 == null || (length = jSONArrayOptJSONArray2.length()) <= 0 || (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(new Random().nextInt(length))) == null) {
                            this.randomFsId = strOptString2;
                        } else {
                            this.randomFsId = jSONObjectOptJSONObject2.optString("fs_id");
                        }
                        this.randsk = strOptString;
                        this.shareIdLong = strValueOf;
                        this.uk = strValueOf2;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
