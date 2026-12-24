            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import android.util.Base64;
            import android.util.Log;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p028c.f;
            import com.github.catvod.spider.merge.p028c.g;
            import com.github.catvod.spider.merge.p038m.C0296a;
            import com.google.gson.Gson;
            import com.google.gson.JsonObject;
            import java.net.HttpURLConnection;
            import java.net.URL;
            import java.net.URLEncoder;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import okhttp3.MediaType;
            import okhttp3.OkHttpClient;
            import okhttp3.Request;
            import okhttp3.RequestBody;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class AppGet extends Spider {
                private String a;
                private String b;
                private String c;
                private String d;
                private String e;
                private String f;
                private String g;

                private String a(String str, String str2) {
                    try {
                        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
                        Map<String, String> mapB = b();
                        HashMap map = (HashMap) mapB;
                        map.put("Content-Type", "application/x-www-form-urlencoded");
                        map.put("app-user-device-id", this.d);
                        map.put("app-version-code", this.e);
                        if (!TextUtils.isEmpty(this.g)) {
                            map.put("app-user-token", this.g);
                        }
                        map.put("app-api-verify-time", strValueOf);
                        map.put("app-ui-mode", "light");
                        return C0296a.a(new JSONObject(com.github.catvod.spider.merge.p036k.b.f(this.a + "/api.php" + str, str2, mapB).a()).getString("data"), this.b, this.c);
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                private Map<String, String> b() {
                    HashMap map = new HashMap();
                    map.put("User-Agent", TextUtils.isEmpty(this.f) ? "okhttp/3.14.9" : this.f);
                    return map;
                }

                private String c(String str) {
                    try {
                        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
                        String strEncodeToString = Base64.encodeToString(C0296a.l(strValueOf, this.b, this.c), 2);
                        String str2 = this.a + "/api.php/getappapi.index/vodParse";
                        OkHttpClient okHttpClientA = com.github.catvod.spider.merge.p036k.b.a();
                        Request.Builder builderAddHeader = new Request.Builder().url(str2).method("POST", RequestBody.create(MediaType.parse("application/x-www-form-urlencoded"), str)).addHeader("User-Agent", this.f).addHeader("Connection", "Keep-Alive").addHeader("Content-Type", "application/x-www-form-urlencoded").addHeader("app-version-code", this.e);
                        if (!TextUtils.isEmpty(this.g)) {
                            builderAddHeader.addHeader("app-user-token", this.g);
                        }
                        return new JSONObject((String) ((Map) new Gson().fromJson(C0296a.a(new JSONObject(okHttpClientA.newCall(builderAddHeader.addHeader("app-ui-mode", "light").addHeader("app-user-device-id", this.d).addHeader("app-api-verify-time", strValueOf).addHeader("app-api-verify-sign", strEncodeToString).build()).execute().body().string()).getString("data"), this.b, this.c), Map.class)).get("json")).getString("url");
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                private g createFilterItem(String str, JSONArray jSONArray) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String strOptString = jSONArray.optString(i);
                        f fVar = new f();
                        fVar.c(strOptString);
                        fVar.d(strOptString);
                        arrayList.add(fVar);
                    }
                    g gVar = new g();
                    if ("sort".equals(str)) {
                        str = "by";
                    }
                    gVar.a(str);
                    if ("class".equals(str)) {
                        gVar.b("类型");
                    } else if ("lang".equals(str)) {
                        gVar.b("语言");
                    } else if ("area".equals(str)) {
                        gVar.b("地区");
                    } else if ("year".equals(str)) {
                        gVar.b("年份");
                    }
                    if ("sort".equals(str)) {
                        gVar.b("排序");
                    }
                    gVar.a(arrayList);
                    return gVar;
                }

                private boolean isUrlValid(String str) {
                    try {
                        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                        httpURLConnection.setInstanceFollowRedirects(true);
                        httpURLConnection.setRequestMethod("HEAD");
                        httpURLConnection.setConnectTimeout(10000);
                        httpURLConnection.setReadTimeout(10000);
                        int responseCode = httpURLConnection.getResponseCode();
                        return responseCode == 200 || responseCode == 302 || responseCode == 301;
                    } catch (Exception e) {
                        Log.e("AppGet", "URL validation failed: ", e);
                        return false;
                    }
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    List<com.github.catvod.spider.merge.p028c.e> arrayList = new ArrayList<>();
                    try {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("type_id", str);
                        if (map != null) {
                            if (map.containsKey("class")) {
                                String str3 = map.get("class");
                                if (!str3.isEmpty()) {
                                    jsonObject.addProperty("class", str3);
                                }
                            }
                            if (map.containsKey("lang")) {
                                String str4 = map.get("lang");
                                if (!str4.isEmpty()) {
                                    jsonObject.addProperty("lang", str4);
                                }
                            }
                            if (map.containsKey("area")) {
                                String str5 = map.get("area");
                                if (!str5.isEmpty()) {
                                    jsonObject.addProperty("area", str5);
                                }
                            }
                            if (map.containsKey("year")) {
                                String str6 = map.get("year");
                                if (!str6.isEmpty()) {
                                    jsonObject.addProperty("year", str6);
                                }
                            }
                            if (map.containsKey("by")) {
                                String str7 = map.get("by");
                                if (!str7.isEmpty()) {
                                    jsonObject.addProperty("sort", str7);
                                }
                            }
                        }
                        jsonObject.addProperty("page", str2);
                        arrayList = parseVodList(new JSONObject(a("/getappapi.index/typeFilterVodList?page=" + jsonObject.get("page").getAsString(), jsonObject.toString())).optJSONArray("recommend_list"));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                public String detailContent(List<String> list) {
                    com.github.catvod.spider.merge.p028c.e eVar;
                    com.github.catvod.spider.merge.p028c.e eVar2;
                    String str;
                    String str2 = "player_info";
                    String str3 = "$$$";
                    com.github.catvod.spider.merge.p028c.e eVar3 = new com.github.catvod.spider.merge.p028c.e();
                    try {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("vod_id", list.get(0));
                        JSONObject jSONObject = new JSONObject(a("/getappapi.index/vodDetail", jsonObject.toString()));
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("vod");
                        eVar3.j(list.get(0));
                        eVar3.k(jSONObjectOptJSONObject.optString("vod_name"));
                        eVar3.l(jSONObjectOptJSONObject.optString("vod_pic"));
                        eVar3.o(jSONObjectOptJSONObject.optString("vod_remarks"));
                        eVar3.h(jSONObjectOptJSONObject.optString("vod_content"));
                        eVar3.f(jSONObjectOptJSONObject.optString("vod_actor"));
                        eVar3.i(jSONObjectOptJSONObject.optString("vod_director"));
                        eVar3.e(jSONObjectOptJSONObject.optString("vod_class"));
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("vod_play_list");
                        jSONArrayOptJSONArray.length();
                        int i = 0;
                        while (i < jSONArrayOptJSONArray.length()) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                            String strOptString = jSONObjectOptJSONObject2.optJSONObject(str2).optString("show");
                            String strOptString2 = jSONObjectOptJSONObject2.optJSONObject(str2).optString("parse");
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("urls");
                            ArrayList arrayList3 = new ArrayList();
                            int i2 = 0;
                            while (i2 < jSONArrayOptJSONArray2.length()) {
                                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i2);
                                String str4 = str2;
                                String strOptString3 = jSONObjectOptJSONObject3.optString("url");
                                JSONArray jSONArray = jSONArrayOptJSONArray;
                                String strOptString4 = jSONObjectOptJSONObject3.optString("parse_api_url");
                                JSONArray jSONArray2 = jSONArrayOptJSONArray2;
                                String strOptString5 = jSONObjectOptJSONObject3.optString("token");
                                eVar2 = eVar3;
                                try {
                                    String strOptString6 = jSONObjectOptJSONObject3.optString("name");
                                    String str5 = str3;
                                    int i3 = i;
                                    ArrayList arrayList4 = arrayList;
                                    if (strOptString4.matches("^https?://.*")) {
                                        str = strOptString6 + "$" + strOptString4 + "|" + jSONObjectOptJSONObject.optString("vod_name") + "|" + jSONObjectOptJSONObject3.optString("nid");
                                    } else {
                                        str = strOptString6 + "$parse_api=" + strOptString2 + "&url=" + Base64.encodeToString(C0296a.l(strOptString3, this.b, this.c), 2) + "&token=" + strOptString5 + "|" + jSONObjectOptJSONObject.optString("vod_name") + "|" + jSONObjectOptJSONObject3.optString("nid");
                                    }
                                    arrayList3.add(str);
                                    i2++;
                                    jSONArrayOptJSONArray = jSONArray;
                                    str2 = str4;
                                    jSONArrayOptJSONArray2 = jSONArray2;
                                    eVar3 = eVar2;
                                    str3 = str5;
                                    i = i3;
                                    arrayList = arrayList4;
                                } catch (Exception e) {
                                    e = e;
                                    eVar = eVar2;
                                    e.printStackTrace();
                                    String strM = com.github.catvod.spider.merge.p028c.c.m(eVar);
                                    com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(strM);
                                    return strM;
                                }
                            }
                            ArrayList arrayList5 = arrayList;
                            arrayList2.add(strOptString);
                            arrayList5.add(TextUtils.join("#", arrayList3));
                            i++;
                            jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                            arrayList = arrayList5;
                            str2 = str2;
                            eVar3 = eVar3;
                            str3 = str3;
                        }
                        ArrayList arrayList6 = arrayList;
                        eVar2 = eVar3;
                        String str6 = str3;
                        eVar = eVar2;
                        try {
                            eVar.m(TextUtils.join(str6, arrayList2));
                            eVar.n(TextUtils.join(str6, arrayList6));
                        } catch (Exception e2) {
                            e = e2;
                            e.printStackTrace();
                        }
                    } catch (Exception e3) {
                        e = e3;
                        eVar = eVar3;
                    }
                    String strM2 = com.github.catvod.spider.merge.p028c.c.m(eVar);
                    com.github.catvod.spider.merge.p026a.a.parseJsonAndSave(strM2);
                    return strM2;
                }

                public String edu(String str) {
                    Matcher matcher = Pattern.compile("(url=)(.*?)(?=&token)(&token)").matcher(str);
                    StringBuffer stringBuffer = new StringBuffer();
                    while (matcher.find()) {
                        try {
                            matcher.appendReplacement(stringBuffer, matcher.group(1) + URLEncoder.encode(matcher.group(2), "UTF-8") + matcher.group(3));
                        } catch (Exception e) {
                            e.printStackTrace();
                            return str;
                        }
                    }
                    matcher.appendTail(stringBuffer);
                    return stringBuffer.toString();
                }

                public String eduAesDecode(String str) {
                    Matcher matcher = Pattern.compile("(&url=)(.*?)(?=&token)(&token)").matcher(str);
                    StringBuffer stringBuffer = new StringBuffer();
                    while (matcher.find()) {
                        try {
                            matcher.appendReplacement(stringBuffer, matcher.group(1) + C0296a.a(matcher.group(2), this.b, this.c) + matcher.group(3));
                        } catch (Exception e) {
                            e.printStackTrace();
                            return str;
                        }
                    }
                    matcher.appendTail(stringBuffer);
                    return stringBuffer.toString();
                }

                public String homeContent(boolean z) {
                    JSONArray jSONArrayOptJSONArray;
                    ArrayList arrayList = new ArrayList();
                    List<com.github.catvod.spider.merge.p028c.e> arrayList2 = new ArrayList<>();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    try {
                        JSONObject jSONObject = new JSONObject(a("/getappapi.index/initV119", new JsonObject().toString()));
                        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("recommend_list");
                        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("type_list");
                        for (int i = 0; i < jSONArrayOptJSONArray3.length(); i++) {
                            JSONObject jSONObject2 = jSONArrayOptJSONArray3.getJSONObject(i);
                            String string = jSONObject2.getString("type_id");
                            String string2 = jSONObject2.getString("type_name");
                            if (!string2.contains("正版QQ群") && !"伦理".equals(string2) && !"福利".equals(string2) && !"小影院".equals(string2)) {
                                arrayList.add(new com.github.catvod.spider.merge.p028c.a(string, string2));
                                JSONArray jSONArrayOptJSONArray4 = jSONObject2.optJSONArray("filter_type_list");
                                if (jSONArrayOptJSONArray4 != null) {
                                    ArrayList arrayList3 = new ArrayList();
                                    for (int i2 = 0; i2 < jSONArrayOptJSONArray4.length(); i2++) {
                                        JSONObject jSONObject3 = jSONArrayOptJSONArray4.getJSONObject(i2);
                                        String strOptString = jSONObject3.optString("name");
                                        if (("class".equals(strOptString) || "area".equals(strOptString) || "lang".equals(strOptString) || "year".equals(strOptString) || "sort".equals(strOptString)) && (jSONArrayOptJSONArray = jSONObject3.optJSONArray("list")) != null) {
                                            arrayList3.add(createFilterItem(strOptString, jSONArrayOptJSONArray));
                                        }
                                    }
                                    linkedHashMap.put(string, arrayList3);
                                }
                            }
                        }
                        arrayList2 = parseVodList(jSONArrayOptJSONArray2);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return com.github.catvod.spider.merge.p028c.c.q(arrayList, arrayList2, linkedHashMap);
                }

                public void init(Context context, String str) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        String strOptString = jSONObject.optString("url", "");
                        if (TextUtils.isEmpty(strOptString)) {
                            strOptString = com.github.catvod.spider.merge.p036k.b.l(jSONObject.optString("site"), new HashMap());
                            if (TextUtils.isEmpty(strOptString)) {
                                Log.e("AppGet", "Both url and site are invalid!");
                            } else {
                                for (String str2 : strOptString.split("\n")) {
                                    String strTrim = str2.trim();
                                    if (!TextUtils.isEmpty(strTrim) && isUrlValid(strTrim)) {
                                        Log.i("AppGet", "Using valid URL: " + strTrim);
                                        strOptString = strTrim;
                                        break;
                                    }
                                }
                            }
                        }
                        this.a = strOptString;
                        this.b = jSONObject.optString("dataKey");
                        this.c = jSONObject.optString("dataIv");
                        this.d = jSONObject.optString("deviceId");
                        this.e = jSONObject.optString("version");
                        this.f = jSONObject.optString("ua");
                        this.g = jSONObject.optString("token");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                public List<com.github.catvod.spider.merge.p028c.e> parseVodList(JSONArray jSONArray) {
                    ArrayList arrayList = new ArrayList();
                    int i = 0;
                    while (true) {
                        try {
                            jSONArray.getClass();
                            if (i >= jSONArray.length()) {
                                break;
                            }
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            arrayList.add(new com.github.catvod.spider.merge.p028c.e(jSONObject.optString("vod_id"), jSONObject.optString("vod_name"), jSONObject.optString("vod_pic"), jSONObject.optString("vod_remarks")));
                            i++;
                        } catch (Exception unused) {
                        }
                    }
                    return arrayList;
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    try {
                        String[] strArrSplit = str2.split("\\|");
                        if (strArrSplit.length == 4) {
                            strArrSplit = (strArrSplit[0] + "|" + strArrSplit[2] + "|" + strArrSplit[3]).split("\\|");
                        }
                        String strEduAesDecode = strArrSplit[0];
                        String str3 = Proxy.getUrl() + "?do=danmu&vodName=" + strArrSplit[1] + "&vodIndex=" + strArrSplit[2];
                        Map<String, String> mapB = b();
                        ((HashMap) mapB).put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        if (strEduAesDecode.matches("^https?://.*") && (strEduAesDecode.contains("?url=") || strEduAesDecode.contains("?key="))) {
                            String strL = com.github.catvod.spider.merge.p036k.b.l(strEduAesDecode, b());
                            if (strL.startsWith("{")) {
                                strEduAesDecode = new JSONObject(strL).optString("url");
                            } else {
                                Matcher matcher = Pattern.compile("\"url\"\\s*:\\s*\"([^\"]+)\"").matcher(strL);
                                if (matcher.find()) {
                                    strEduAesDecode = matcher.group(1);
                                }
                            }
                            Map<String, String> mapB2 = b();
                            com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                            cVar.u(strEduAesDecode);
                            if (strEduAesDecode.contains("url=")) {
                                cVar.j();
                            }
                            cVar.a(str3);
                            cVar.e(mapB2);
                            return cVar.toString();
                        }
                        if (strEduAesDecode.matches(".*(m3u8|mp4|mkv).*")) {
                            com.github.catvod.spider.merge.p028c.c cVar2 = new com.github.catvod.spider.merge.p028c.c();
                            cVar2.u(strEduAesDecode);
                            cVar2.a(str3);
                            cVar2.e(mapB);
                            return cVar2.toString();
                        }
                        if (strEduAesDecode.contains("?url=") || strEduAesDecode.contains("?key=") || strEduAesDecode.contains("html")) {
                            strEduAesDecode = eduAesDecode(strEduAesDecode);
                            Matcher matcher2 = Pattern.compile("(parse_api=)(.*?)(?=&token)(&token)").matcher(strEduAesDecode);
                            if (matcher2.find()) {
                                String strOptString = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(matcher2.group(2), null)).optJSONObject("data").optString("url");
                                if (!strOptString.isEmpty()) {
                                    com.github.catvod.spider.merge.p028c.c cVar3 = new com.github.catvod.spider.merge.p028c.c();
                                    cVar3.u(strOptString);
                                    cVar3.a(str3);
                                    cVar3.e(mapB);
                                    return cVar3.toString();
                                }
                                String strB = com.github.catvod.spider.merge.p036k.b.b(strOptString, b());
                                com.github.catvod.spider.merge.p028c.c cVar4 = new com.github.catvod.spider.merge.p028c.c();
                                cVar4.u(strB);
                                cVar4.a(str3);
                                cVar4.e(mapB);
                                return cVar4.toString();
                            }
                        }
                        String strC = c(edu(strEduAesDecode));
                        if (!strC.isEmpty()) {
                            com.github.catvod.spider.merge.p028c.c cVar5 = new com.github.catvod.spider.merge.p028c.c();
                            cVar5.u(strC);
                            cVar5.a(str3);
                            cVar5.e(mapB);
                            return cVar5.toString();
                        }
                        String strB2 = com.github.catvod.spider.merge.p036k.b.b(strC, b());
                        com.github.catvod.spider.merge.p028c.c cVar6 = new com.github.catvod.spider.merge.p028c.c();
                        cVar6.u(strB2);
                        cVar6.a(str3);
                        cVar6.e(mapB);
                        return cVar6.toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                public String searchContent(String str, boolean z) {
                    List<com.github.catvod.spider.merge.p028c.e> arrayList = new ArrayList<>();
                    try {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("type_id", 0);
                        jsonObject.addProperty("keywords", str);
                        jsonObject.addProperty("page", 1);
                        arrayList = parseVodList(new JSONObject(a("/getappapi.index/searchList", jsonObject.toString())).optJSONArray("search_list"));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }
            }
