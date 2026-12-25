            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.p027b.h;
            import com.github.catvod.spider.merge.p027b.k;
            import com.github.catvod.spider.merge.p027b.v;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class ShortHaokan extends Spider {
                public static HashMap a() {
                    HashMap mapC = h.c("User-Agent", "Mozilla/5.0 (Linux; Android 11; M2012K10C Build/RP1A.200720.011; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/87.0.4280.141 Mobile Safari/537.36 haokan/7.80.0.18 (Baidu; P1 11)/imoaiX_03_11_C01K2102M/1043677m/5ACDB023CFB9D64743B08E51953F7C76%7CVSAJ32AVA/1/7.80.0.18/780001/1/immersiveMode/modeV4PlusWhite/isFirstInstall/bbqMode/bbqModeV2/blackStyle/isPlaylet Talos/1.8.7", "Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                    mapC.put("Cookie", "BAIDUCUID=giHCu0azv80G8SfQ0avU8gaaH8jfiv86ju2MugiR2i8-k3a35avAa1_mA");
                    mapC.put("Talos-Module-Version", "1.0.71.1");
                    mapC.put("Talos-Module-Name", "shortDrama");
                    return mapC;
                }

                public static String b(JSONArray jSONArray, String str) throws JSONException {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        if (str.equals(jSONObject.getString("key"))) {
                            return jSONObject.getString("url");
                        }
                    }
                    return "";
                }

                public static String extractVideoUrl(JSONArray jSONArray) throws JSONException {
                    if (jSONArray == null || jSONArray.length() == 0) {
                        return "";
                    }
                    String strB = b(jSONArray, "1080p");
                    if (!strB.isEmpty()) {
                        return strB;
                    }
                    String strB2 = b(jSONArray, "sc");
                    return !strB2.isEmpty() ? strB2 : jSONArray.getJSONObject(0).getString("url");
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException {
                    HashMap map2 = new HashMap();
                    if (map != null && map.size() > 0) {
                        map2.putAll(map);
                    }
                    if (map.get("cateId") != null) {
                        str = map.get("cateId");
                    }
                    HashMap mapC = h.c("tag_id", str, "rn", "9");
                    mapC.put("pn", str2);
                    String strA = com.github.catvod.spider.merge.p036k.b.g("https://sv.baidu.com/haokan/ui-feed/playletTagsFeed?osbranch=a0", mapC, a()).a();
                    int i = Integer.parseInt(str2);
                    int iCeil = (int) Math.ceil(((double) Integer.MAX_VALUE) / ((double) 9));
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayB = com.github.catvod.spider.merge.A.a.b(strA, "data", "list");
                    for (int i2 = 0; i2 < jSONArrayB.length(); i2++) {
                        JSONObject jSONObject = jSONArrayB.getJSONObject(i2);
                        k.b(jSONObject.getString("playlet_id"), jSONObject.getString("playlet_title"), jSONObject.getString("playlet_poster"), jSONObject.getString("episodes_num_text"), arrayList);
                    }
                    cVar.z(arrayList);
                    cVar.r(i, iCeil, 9, Integer.MAX_VALUE);
                    return cVar.toString();
                }

                public String detailContent(List<String> list) throws JSONException {
                    int i = 0;
                    String str = list.get(0);
                    JSONObject jSONObjectM10c = com.github.catvod.spider.merge.A.a.m10c(com.github.catvod.spider.merge.p036k.b.g("https://sv.baidu.com/haokan/ui-video/playlet/rec/detail?osbranch=a0", h.c("vid", new JSONObject(com.github.catvod.spider.merge.p036k.b.g("https://sv.baidu.com/appui/api?osbranch=a0", v.b("video/commonlist", String.format("enable_enter_playlet=0&seek_time=0&hotspot=0&auto_show_hot_point_panel=0&type=playlet&commonlist_id=%S&scene=&vid=&enable_atlas=0&mark_pn=&uk=&ctime=0&from=playlet_new&id=%S&rn=10&pn=1&direction=3", Long.valueOf(System.currentTimeMillis()), str)), a()).a()).getJSONObject("video/commonlist").getJSONObject("data").getJSONArray("results").getJSONObject(0).getJSONObject("content").getString("vid"), "playlet_id", str), a()).a(), "data");
                    com.github.catvod.spider.merge.p028c.e eVarS = com.github.catvod.spider.merge.p028c.e.s(str);
                    eVarS.k(jSONObjectM10c.getString("playlet_title"));
                    eVarS.l(jSONObjectM10c.getString("playlet_poster"));
                    eVarS.h(jSONObjectM10c.getString("description"));
                    eVarS.f("");
                    eVarS.i("");
                    JSONArray jSONArray = jSONObjectM10c.getJSONArray("vid_list");
                    ArrayList arrayList = new ArrayList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    while (i < jSONArray.length()) {
                        StringBuilder sb = new StringBuilder("第");
                        int i2 = i + 1;
                        sb.append(i2);
                        sb.append("集$");
                        sb.append(jSONArray.getString(i));
                        sb.append("|||");
                        sb.append(str);
                        arrayList.add(sb.toString());
                        i = i2;
                    }
                    if (arrayList.size() > 0) {
                        linkedHashMap.put("短剧", TextUtils.join("#", arrayList));
                    }
                    if (linkedHashMap.size() > 0) {
                        com.github.catvod.spider.merge.A.a.p(linkedHashMap, "$$$", eVarS, "$$$");
                    }
                    return com.github.catvod.spider.merge.p028c.c.m(eVarS);
                }

                public String homeContent(boolean z) throws JSONException {
                    String strA = com.github.catvod.spider.merge.p036k.b.g("https://sv.baidu.com/haokan/ui-feed/playletShelfFeed?osbranch=a0", v.b("from", "feed"), a()).a();
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayB = com.github.catvod.spider.merge.A.a.b(strA, "data", "playlet_shelf_filter_panel");
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (int i = 0; i < jSONArrayB.length(); i++) {
                        JSONArray jSONArray = jSONArrayB.getJSONObject(i).getJSONArray("tag_list");
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i2);
                            arrayList2.add(jSONObject.getString("tag_id"));
                            arrayList3.add(jSONObject.getString("name"));
                        }
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        arrayList.add(new com.github.catvod.spider.merge.p028c.a((String) arrayList2.get(i3), (String) arrayList3.get(i3), null));
                    }
                    return com.github.catvod.spider.merge.p028c.c.a("{}", arrayList);
                }

                public void init(Context context, String str) {
                    super.init(context, str);
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    com.github.catvod.spider.merge.p028c.c cVarH = com.github.catvod.spider.merge.p028c.c.h(extractVideoUrl(new JSONObject(com.github.catvod.spider.merge.p036k.b.g("https://sv.baidu.com/appui/api?osbranch=a0", v.b("video/relate", com.github.catvod.spider.merge.A.a.g("method=post&vid=", str2.split("\\|\\|\\|")[0], "&immersive_mode=v4_5&tplname=feed_small_video&tag=playlet_talos&tab=detail&external_from=&is_dp_video=0&immersive_square_type=3&video_set_id=", str2.split("\\|\\|\\|")[1], "&play_screen_type=1&play_volume_type=2&play_external_device_type=1")), a()).a()).getJSONObject("video/relate").getJSONObject("data").getJSONObject("cur_video").getJSONArray("clarityUrl")));
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Linux; Android 11; M2012K10C Build/RP1A.200720.011; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/87.0.4280.141 Mobile Safari/537.36 haokan/7.80.0.18 (Baidu; P1 11)/imoaiX_03_11_C01K2102M/1043677m/5ACDB023CFB9D64743B08E51953F7C76%7CVSAJ32AVA/1/7.80.0.18/780001/1/immersiveMode/modeV4PlusWhite/isFirstInstall/bbqMode/bbqModeV2/blackStyle/isPlaylet Talos/1.8.7");
                    cVarH.m19e((Map) map);
                    return cVarH.toString();
                }

                public String searchContent(String str, String str2) throws JSONException {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayC = com.github.catvod.spider.merge.A.a.c(com.github.catvod.spider.merge.p036k.b.g("https://sv.baidu.com/haokan/ui-interact/playlet/search/sugs?osbranch=a0", v.b("search_word", str), a()).a(), "data");
                    for (int i = 0; i < jSONArrayC.length(); i++) {
                        JSONObject jSONObject = jSONArrayC.getJSONObject(i);
                        k.b(jSONObject.getString("id"), jSONObject.getString("title"), jSONObject.getString("cover_url"), jSONObject.getString("tag"), arrayList);
                    }
                    return com.github.catvod.spider.merge.p028c.c.n(arrayList);
                }

                public String searchContent(String str, boolean z) {
                    return searchContent(str, "1");
                }

                public String searchContent(String str, boolean z, String str2) {
                    return searchContent(str, str2);
                }
            }
