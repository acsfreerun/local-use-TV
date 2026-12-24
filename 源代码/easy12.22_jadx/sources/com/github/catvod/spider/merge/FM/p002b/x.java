            package com.github.catvod.spider.merge.FM.p002b;

            import android.graphics.Bitmap;
            import android.graphics.BitmapFactory;
            import android.text.TextUtils;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.Proxy;
            import com.github.catvod.spider.merge.FM.C.h;
            import com.github.catvod.spider.merge.FM.p001a.a;
            import com.github.catvod.spider.merge.FM.p003c.e;
            import com.github.catvod.spider.merge.FM.p003c.g;
            import com.github.catvod.spider.merge.FM.p006f.b;
            import com.github.catvod.spider.merge.FM.p013m.c;
            import com.github.catvod.spider.merge.FM.p015o.j;
            import com.github.catvod.spider.merge.FM.p015o.l;
            import com.github.catvod.spider.merge.FM.p015o.z;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.Collection;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class x {
                private static Bitmap c;
                private static String d;
                private static String e = "/tvtmp";
                private String a;
                private Map<String, Map<String, String>> b = new HashMap();

                private e<String> a(String str, boolean z) {
                    e<String> eVar = new e<>();
                    eVar.d(0);
                    try {
                        b(true);
                        String str2 = "https://pan.baidu.com/share/transfer?shareid=" + m(this.a, a.b(new byte[]{-89, -82, -67, -26, 124, 119, 28}, new byte[]{-44, -58, -36, -108, 25, 30, 120, 7})) + "&from=" + m(this.a, "uk") + "&sekey=" + m(this.a, "sekey") + "&ondup=newcopy&async=1&channel=chunlei&web=1&app_id=250528";
                        HashMap map = new HashMap();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(str);
                        map.put("fsidlist", arrayList.toString());
                        map.put("path", e);
                        JSONObject jSONObject = new JSONObject(c.h(str2, map, f()).a());
                        if (jSONObject.optInt("errno") == 0) {
                            String strOptString = jSONObject.optJSONObject("extra").optJSONArray("list").optJSONObject(0).optString("to");
                            if (TextUtils.isEmpty(strOptString) && z) {
                                return a(str, false);
                            }
                            eVar.e(strOptString);
                        } else if (jSONObject.optInt("errno") == 2) {
                            eVar.f(jSONObject.optString("show_msg"));
                            if (jSONObject.optString("show_msg").equals("文件已存在")) {
                                eVar.f("不支持看自己的分享");
                            }
                            eVar.d(2);
                        } else {
                            eVar.d(jSONObject.optInt("errno"));
                            eVar.f(jSONObject.optString("show_msg"));
                        }
                    } catch (Exception e2) {
                        eVar.d(500);
                        eVar.f(e2.getMessage());
                        SpiderDebug.log("copy err" + e2.getMessage());
                    }
                    return eVar;
                }

                private boolean b(boolean z) {
                    try {
                        n();
                        b bVarE = b.e(c.n("https://pan.baidu.com/api/list?clienttype=0&app_id=250528&web=1&dp-logid=&order=time&desc=1&dir=" + e + "&num=100&page=1", f()));
                        ArrayList arrayList = new ArrayList();
                        if (bVarE.a() == 0) {
                            Iterator<com.github.catvod.spider.merge.FM.p006f.a> it = bVarE.b().iterator();
                            while (it.hasNext()) {
                                arrayList.add(it.next().c());
                            }
                        }
                        if (!arrayList.isEmpty() && arrayList.size() >= 3) {
                            HashMap map = new HashMap();
                            map.put("filelist", new JSONArray((Collection) arrayList).toString());
                            if (!TextUtils.isEmpty(new JSONObject(c.h("https://pan.baidu.com/api/filemanager?async=2&onnest=fail&opera=delete&bdstoken=", map, f()).a()).optString("taskid")) || !z) {
                                return true;
                            }
                            try {
                                return b(false);
                            } catch (Exception e2) {
                                e = e2;
                                v.c(new byte[]{80, 63, -89, 83, -56, 97, -94, -60, 70, 40, -15, 22}, new byte[]{52, 90, -53, 54, -68, 4, -126, -95}, new StringBuilder(), e);
                                return false;
                            }
                        }
                        return true;
                    } catch (Exception e3) {
                        e = e3;
                    }
                }

                private void c(String str, String str2, String str3, String str4, List<com.github.catvod.spider.merge.FM.p006f.a> list, String str5) {
                    try {
                        String str6 = "https://pan.baidu.com/share/list?is_from_web=true&sekey=" + str + "&uk=" + str2 + "&shareid=" + str3 + "&order=other&desc=1&showempty=0&view_mode=1&web=1&page=1&num=100&dir=" + URLEncoder.encode(str4) + "&t=0.6675001943649936&channel=chunlei&web=1&app_id=250528&bdstoken=";
                        Map<String, String> mapF = f();
                        ((HashMap) mapF).put(a.b(new byte[]{-76, 53, 96, 66, 109, 25}, new byte[]{-9, 90, 15, 41, 4, 124, 17, 75}), "BDCLND=" + str);
                        b bVarE = b.e(c.n(str6, mapF));
                        if (bVarE.a() == 0) {
                            List<com.github.catvod.spider.merge.FM.p006f.a> listB = bVarE.b();
                            ArrayList arrayList = new ArrayList();
                            for (int size = listB.size() - 1; size >= 0; size--) {
                                com.github.catvod.spider.merge.FM.p006f.a aVar = listB.get(size);
                                if (aVar.g()) {
                                    aVar.j(str5);
                                    list.add(aVar);
                                } else if (aVar.b() == 1) {
                                    arrayList.add(aVar);
                                }
                            }
                            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                                c(str, str2, str3, listB.get(size2).c(), list, "");
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }

                public static x e() {
                    return w.a;
                }

                private Map<String, String> f() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Accept", "application/json;charset=UTF-8");
                    if (!TextUtils.isEmpty(g())) {
                        map.put("Cookie", g());
                    }
                    map.put("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
                    map.put("Referer", "https://pan.baidu.com");
                    return map;
                }

                private String i(String str) {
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

                public static boolean k() {
                    try {
                        HashMap map = new HashMap();
                        map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        map.put("Referer", "https://pan.baidu.com/");
                        JSONObject jSONObject = new JSONObject(c.n("https://passport.baidu.com/v2/api/getqrcode?lp=pc&qrloginfrom=pc", map));
                        SpiderDebug.log(jSONObject.toString());
                        String str = "https://" + jSONObject.optString("imgurl") + "&logPage=traceId%3Apc_loginv5_1742970205%2ClogPage%3Aloginv5";
                        d = jSONObject.optString("sign");
                        byte[] bArrBytes = c.d(str).body().bytes();
                        c = BitmapFactory.decodeByteArray(bArrBytes, 0, bArrBytes.length);
                        return !TextUtils.isEmpty(d);
                    } catch (Exception unused) {
                        return false;
                    }
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.String>>] */
                private String m(String str, String str2) {
                    try {
                        return (String) ((Map) this.b.get(str)).get(str2);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return "";
                    }
                }

                private com.github.catvod.spider.merge.FM.p006f.a n() {
                    try {
                        b bVarE = b.e(c.n("https://pan.baidu.com/api/list?clienttype=0&app_id=250528&web=1&dp-logid=&order=time&desc=1&dir=%2F&num=100&page=1", f()));
                        if (bVarE.a() == 0) {
                            for (com.github.catvod.spider.merge.FM.p006f.a aVar : bVarE.b()) {
                                if (aVar.c().equals(e)) {
                                    return aVar;
                                }
                            }
                        }
                        String str = "https://pan.baidu.com/api/create?a=commit&bdstoken=" + new JSONObject(c.n("https://pan.baidu.com/api/gettemplatevariable?clienttype=0&app_id=250528&web=1&fields=[\"bdstoken\",\"token\",\"uk\",\"isdocuser\",\"servertime\"]", f())).optJSONObject("result").optString("bdstoken") + "&clienttype=0&app_id=250528&web=1&dp-logid=";
                        HashMap map = new HashMap();
                        map.put("path", e);
                        map.put("isdir", "1");
                        map.put("block_list", "[]");
                        JSONObject jSONObject = new JSONObject(c.h(str, map, f()).a());
                        com.github.catvod.spider.merge.FM.p006f.a aVar2 = new com.github.catvod.spider.merge.FM.p006f.a();
                        aVar2.h(jSONObject.optLong("fs_id"));
                        aVar2.i(e);
                        return aVar2;
                    } catch (Exception e2) {
                        SpiderDebug.log(e2);
                        return null;
                    }
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                private void r(String str, String str2, String str3) {
                    try {
                        Map<String, String> map = this.b.get(str);
                        if (map == null) {
                            map = new HashMap<>();
                        }
                        map.put(str2, str3);
                        this.b.put(str, map);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }

                public static boolean s() {
                    try {
                        String str = "https://passport.baidu.com/channel/unicast?channel_id=" + d;
                        HashMap map = new HashMap();
                        map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        map.put("Referer", "https://pan.baidu.com/");
                        JSONObject jSONObject = new JSONObject(c.n(str, map));
                        SpiderDebug.log(jSONObject.toString());
                        if (jSONObject.optInt("errno") == 0) {
                            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("channel_v"));
                            SpiderDebug.log(jSONObject2.toString());
                            if (jSONObject2.optInt("status") == 0) {
                                String str2 = "https://passport.baidu.com/v3/login/main/qrbdusslogin?v=" + System.currentTimeMillis() + "&bduss=" + jSONObject2.optString("v");
                                new HashMap();
                                String str3 = "";
                                String str4 = "";
                                for (String str5 : c.b(str2, map).c().get("set-cookie")) {
                                    str4 = TextUtils.isEmpty(str4) ? str5.split(";")[0] : str4 + ";" + str5.split(";")[0];
                                    if (str5.contains("BDUSS=")) {
                                        str3 = str5.split(";")[0];
                                    }
                                }
                                SpiderDebug.log("tempCookies: " + str4);
                                map.put("Cookie", str4);
                                for (String str6 : c.l(c.f(), c.c(c.c("https://pan.baidu.com/disk/main?from=homeFlow", map), map), new HashMap(), map).c().get("set-cookie")) {
                                    if (str6.contains("STOKEN=")) {
                                        str3 = str3 + ";" + str6.split(";")[0];
                                        break;
                                    }
                                }
                                z.s(".baidu", str3);
                                return true;
                            }
                        }
                        return false;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return false;
                    }
                }

                public final void d(String str, String str2, List<com.github.catvod.spider.merge.FM.p006f.a> list) {
                    try {
                        String strL = l(str, str2);
                        if (TextUtils.isEmpty(strL)) {
                            return;
                        }
                        char c2 = 5;
                        char c3 = 0;
                        int i = 8;
                        char c4 = 6;
                        int i2 = 7;
                        r(str, "sekey", strL);
                        Map<String, String> mapF = f();
                        ((HashMap) mapF).put("Cookie", "BDCLND=" + strL);
                        b bVarE = b.e(c.n("https://pan.baidu.com/share/list?web=5&app_id=250528&desc=1&showempty=0&page=1&num=20&order=time&shorturl=" + str + "&root=1&view_mode=1&channel=chunlei&web=1&bdstoken=", mapF));
                        if (bVarE.a() != 0) {
                            j.b("");
                            return;
                        }
                        r(str, "shareid", bVarE.c());
                        r(str, "uk", bVarE.d());
                        List<com.github.catvod.spider.merge.FM.p006f.a> listB = bVarE.b();
                        int size = listB.size() - 1;
                        while (size >= 0) {
                            com.github.catvod.spider.merge.FM.p006f.a aVar = listB.get(size);
                            if (aVar.g()) {
                                list.add(aVar);
                            }
                            if (aVar.b() == 1) {
                                byte[] bArr = new byte[2];
                                bArr[c3] = 98;
                                bArr[1] = 112;
                                byte[] bArr2 = new byte[i];
                                bArr2[c3] = 23;
                                bArr2[1] = 27;
                                bArr2[2] = -52;
                                bArr2[3] = 46;
                                bArr2[4] = 15;
                                bArr2[c2] = -24;
                                bArr2[c4] = -92;
                                bArr2[i2] = -73;
                                String strM = m(str, a.b(bArr, bArr2));
                                byte[] bArr3 = new byte[i2];
                                bArr3[c3] = -128;
                                bArr3[1] = -24;
                                bArr3[2] = -65;
                                bArr3[3] = 3;
                                bArr3[4] = 59;
                                bArr3[c2] = -100;
                                bArr3[c4] = -96;
                                byte[] bArr4 = new byte[i];
                                bArr4[c3] = -13;
                                bArr4[1] = -128;
                                bArr4[2] = -34;
                                bArr4[3] = 113;
                                bArr4[4] = 94;
                                bArr4[c2] = -11;
                                bArr4[c4] = -60;
                                bArr4[7] = -67;
                                String strM2 = m(str, a.b(bArr3, bArr4));
                                StringBuilder sb = new StringBuilder();
                                byte[] bArr5 = new byte[10];
                                bArr5[c3] = -85;
                                bArr5[1] = -79;
                                bArr5[2] = 57;
                                bArr5[3] = -70;
                                bArr5[4] = 45;
                                bArr5[c2] = -89;
                                bArr5[c4] = 113;
                                bArr5[7] = -99;
                                bArr5[8] = -22;
                                bArr5[9] = -87;
                                byte[] bArr6 = new byte[8];
                                bArr6[c3] = -124;
                                bArr6[1] = -62;
                                bArr6[2] = 81;
                                bArr6[3] = -37;
                                bArr6[4] = 95;
                                bArr6[5] = -62;
                                bArr6[6] = 29;
                                bArr6[7] = -12;
                                sb.append(a.b(bArr5, bArr6));
                                sb.append(strM2);
                                byte[] bArr7 = new byte[1];
                                bArr7[c3] = -73;
                                byte[] bArr8 = new byte[8];
                                bArr8[c3] = -102;
                                bArr8[1] = 85;
                                bArr8[2] = -106;
                                bArr8[3] = 71;
                                bArr8[4] = -86;
                                bArr8[5] = -6;
                                bArr8[6] = 6;
                                bArr8[7] = -31;
                                sb.append(a.b(bArr7, bArr8));
                                sb.append(aVar.a());
                                sb.append("/");
                                sb.append(aVar.e());
                                c(strL, strM, strM2, sb.toString(), list, aVar.e());
                            }
                            size--;
                            i2 = 7;
                            i = 8;
                            c2 = 5;
                            c3 = 0;
                            c4 = 6;
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }

                public final String g() {
                    return z.o("baidu.txt");
                }

                public final e<String> h(String str) {
                    e<String> eVar = new e<>();
                    try {
                        eVar = a(str, true);
                        if (eVar.a() == 0 && !h.c(eVar.b())) {
                            String strB = eVar.b();
                            SpiderDebug.log("getDownLoadUrl copy res: " + strB);
                            String str2 = "https://pan.baidu.com/api/mediainfo?type=M3U8_FLV_264_480&path=" + URLEncoder.encode(strB) + "&clienttype=80&origin=dlna";
                            HashMap map = new HashMap();
                            map.put("User-Agent", "netdisk;1.4.2;22021211RC;android-android;12;JSbridge4.4.0;jointBridge;1.1.0;");
                            map.put("Cookie", g());
                            JSONObject jSONObject = new JSONObject(c.n(str2, map));
                            String strOptString = jSONObject.optJSONObject("info").optString("dlink");
                            SpiderDebug.log("getDownLoadUrl dlink res: " + strOptString);
                            if (TextUtils.isEmpty(strOptString)) {
                                eVar.d(jSONObject.optInt("errno"));
                                eVar.e("dlink 为空");
                            }
                            eVar.e(c.c(strOptString, map));
                            return eVar;
                        }
                        return eVar;
                    } catch (Exception e2) {
                        eVar.d(500);
                        eVar.e(e2.getMessage());
                    }
                }

                public final Bitmap j() {
                    return c;
                }

                public final String l(String str, String str2) {
                    try {
                        String str3 = "https://pan.baidu.com/share/verify?t=" + System.currentTimeMillis() + "&surl=" + str + "&channel=chunlei&web=1&app_id=250528&bdstoken=";
                        HashMap map = new HashMap();
                        map.put("pwd", str2);
                        JSONObject jSONObject = new JSONObject(c.h(str3, map, f()).a());
                        if (jSONObject.optInt("errno") == 0) {
                            return jSONObject.optString("randsk");
                        }
                        jSONObject.optInt("err_msg");
                        j.b("");
                        return "";
                    } catch (Exception unused) {
                    }
                }

                public final com.github.catvod.spider.merge.FM.p003c.j o(String str, String str2, String str3) {
                    com.github.catvod.spider.merge.FM.p003c.j jVar = new com.github.catvod.spider.merge.FM.p003c.j();
                    try {
                        ArrayList arrayList = new ArrayList();
                        d(str, str2, arrayList);
                        char c2 = 3;
                        List listAsList = Arrays.asList("百度原画");
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (true) {
                            String string = "";
                            if (!it.hasNext()) {
                                break;
                            }
                            com.github.catvod.spider.merge.FM.p006f.a aVar = (com.github.catvod.spider.merge.FM.p006f.a) it.next();
                            if (!TextUtils.isEmpty(aVar.d())) {
                                StringBuilder sb = new StringBuilder();
                                byte[] bArr = new byte[8];
                                bArr[0] = 41;
                                bArr[1] = -64;
                                bArr[2] = -84;
                                bArr[c2] = -82;
                                bArr[4] = 48;
                                bArr[5] = 123;
                                bArr[6] = 0;
                                bArr[7] = -106;
                                sb.append(a.b(new byte[]{114}, bArr));
                                sb.append(aVar.d().trim());
                                byte[] bArr2 = new byte[8];
                                bArr2[0] = 46;
                                bArr2[1] = -34;
                                bArr2[2] = -16;
                                bArr2[c2] = 31;
                                bArr2[4] = -83;
                                bArr2[5] = -49;
                                bArr2[6] = 59;
                                bArr2[7] = 45;
                                sb.append(a.b(new byte[]{115}, bArr2));
                                string = sb.toString();
                            }
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(string);
                            sb2.append(aVar.e());
                            sb2.append(aVar.f());
                            byte[] bArr3 = new byte[8];
                            bArr3[0] = -88;
                            bArr3[1] = -102;
                            bArr3[2] = 15;
                            bArr3[c2] = -71;
                            bArr3[4] = -105;
                            bArr3[5] = 99;
                            bArr3[6] = 119;
                            bArr3[7] = 80;
                            sb2.append(a.b(new byte[]{-116}, bArr3));
                            sb2.append(str);
                            byte[] bArr4 = new byte[8];
                            bArr4[0] = -47;
                            bArr4[1] = -99;
                            bArr4[2] = 116;
                            bArr4[c2] = -50;
                            bArr4[4] = -1;
                            bArr4[5] = -51;
                            bArr4[6] = -94;
                            bArr4[7] = 75;
                            sb2.append(a.b(new byte[]{-6}, bArr4));
                            sb2.append(aVar.a());
                            String string2 = sb2.toString();
                            if (!TextUtils.isEmpty(str3) && !str3.contains("http")) {
                                string2 = string2 + "+" + str3 + "+" + aVar.e();
                            }
                            arrayList2.add(string2);
                            c2 = 3;
                        }
                        byte b = 16;
                        if (arrayList2.isEmpty()) {
                            arrayList2.add("分享链接解析失败$0");
                        }
                        int i = 0;
                        while (i < listAsList.size()) {
                            arrayList3.add(TextUtils.join(a.b(new byte[]{b}, new byte[]{51, 50, -91, 112, 82, -38, -23, -28}), arrayList2));
                            i++;
                            b = 16;
                        }
                        jVar.g(str);
                        jVar.e(str);
                        jVar.i("");
                        jVar.h(i(((com.github.catvod.spider.merge.FM.p006f.a) arrayList.get(0)).c()));
                        jVar.k(TextUtils.join("$$$", arrayList3));
                        jVar.j(TextUtils.join("$$$", listAsList));
                    } catch (Exception unused) {
                    }
                    return jVar;
                }

                public final boolean p() {
                    return !TextUtils.isEmpty(z.o("baidu.txt"));
                }

                public final String q(String[] strArr) {
                    try {
                        if (!p()) {
                            j.b("还未登录百度账号,请前往【配置中心】登录");
                            return g.n("还未登录百度账号,请前往【配置中心】登录");
                        }
                        this.a = strArr[0];
                        e<String> eVarH = h(strArr[1]);
                        if (eVarH.a() != 0) {
                            return g.n(eVarH.c());
                        }
                        String strB = eVarH.b();
                        SpiderDebug.log("downloadUrl: " + strB);
                        Map<String, String> mapF = f();
                        ((HashMap) mapF).put("User-Agent", "netdisk;1.4.2;22021211RC;android-android;12;JSbridge4.4.0;jointBridge;1.1.0;");
                        if (l.b(1).booleanValue()) {
                            String strC = l.c(strB, 10, 500);
                            if (strArr.length <= 3) {
                                g gVarE = g.e();
                                gVarE.x(strC);
                                gVarE.j();
                                gVarE.f(mapF);
                                return gVarE.o();
                            }
                            String str = Proxy.getUrl() + "?do=danmu&vodName=" + strArr[2] + "&vodIndex=" + strArr[3] + "&vodUrl=";
                            g gVarE2 = g.e();
                            gVarE2.x(strC);
                            gVarE2.a(str);
                            gVarE2.j();
                            gVarE2.f(mapF);
                            return gVarE2.o();
                        }
                        if (TextUtils.isEmpty(l.f())) {
                            return "";
                        }
                        if (strArr.length <= 2) {
                            g gVarE3 = g.e();
                            gVarE3.x(l.d(strB));
                            gVarE3.j();
                            gVarE3.f(mapF);
                            return gVarE3.o();
                        }
                        String str2 = Proxy.getUrl() + "?do=danmu&vodName=" + strArr[1] + "&vodIndex=" + strArr[2] + "&vodUrl=";
                        g gVarE4 = g.e();
                        gVarE4.x(l.d(strB));
                        gVarE4.a(str2);
                        gVarE4.j();
                        gVarE4.f(mapF);
                        return gVarE4.o();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return "";
                    }
                }
            }
