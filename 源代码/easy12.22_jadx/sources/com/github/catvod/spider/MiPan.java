            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import android.util.Log;
            import com.github.catvod.spider.merge.p038m.k;
            import com.github.catvod.spider.merge.p038m.l;
            import com.google.gson.Gson;
            import com.google.gson.JsonArray;
            import com.google.gson.JsonElement;
            import com.google.gson.JsonObject;
            import com.google.gson.JsonParser;
            import java.util.Collections;
            import java.util.HashMap;
            import java.util.List;
            import java.util.Map;
            
            /* JADX INFO: loaded from: classes.dex */
            public class MiPan extends Pan {
                private static HashMap<String, JsonElement> cacheMap = new HashMap<>();
                private static String token;

                public static String E(String str, String str2) {
                    String str3;
                    if (!str2.equals("1")) {
                        return new JsonObject().toString();
                    }
                    clearCache();
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("kw", str);
                    String string = jsonObject.toString();
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Content-Type", "application/json");
                    map.put("x-mipan-token", token);
                    String strA = com.github.catvod.spider.merge.p036k.b.f("https://www.mipan.so/api/search", string, map).a();
                    JsonObject jsonObject2 = new JsonObject();
                    JsonArray jsonArray = new JsonArray();
                    JsonObject asJsonObject = JsonParser.parseString(strA).getAsJsonObject();
                    if (asJsonObject.get("code").getAsInt() != 0) {
                        return jsonObject2.toString();
                    }
                    JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("data").getAsJsonObject("merged_by_type");
                    for (Map.Entry entry : asJsonObject2.entrySet()) {
                        String str4 = (String) entry.getKey();
                        JsonElement jsonElement = (JsonElement) entry.getValue();
                        String str5 = str4 + "_json";
                        synchronized (cacheMap) {
                            cacheMap.put(str5, jsonElement);
                        }
                    }
                    for (Map.Entry entry2 : asJsonObject2.entrySet()) {
                        String str6 = (String) entry2.getKey();
                        int size = ((JsonElement) entry2.getValue()).getAsJsonArray().size();
                        if (!str6.equals("115") && !str6.equals("other") && !str6.equals("others") && !str6.equals("pikpak")) {
                            JsonObject jsonObject3 = new JsonObject();
                            jsonObject3.addProperty("vod_id", str6);
                            String str7 = "";
                            if (str6.equals("aliyun")) {
                                str3 = "阿里";
                                str7 = "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/8Yr6/1200X800/aliyun.jpg/webp";
                            } else if (str6.equals("quark")) {
                                str3 = "夸克";
                                str7 = "https://img.51shazhu.com/autoupload/g1b6f/20260807/bsds/1200X800/quark.jpg/webp";
                            } else if (str6.equals("uc")) {
                                str3 = "UC";
                                str7 = "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/kbEn/1200X800/uc.jpg/webp";
                            } else if (str6.equals("baidu")) {
                                str3 = "百度";
                                str7 = "https://img.51shazhu.com/autoupload/g1b6f/20260806/V6JN/1200X800/baidu.jpg/webp";
                            } else if (str6.equals("xunlei")) {
                                str3 = "迅雷";
                                str7 = "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260623/4oPO/1200X800/xunlei.jpg/webp";
                            } else if (str6.equals("guangya")) {
                                str3 = "光鸭";
                                str7 = "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260625/kqrL/1200X800/guangya.jpg/webp";
                            } else if (str6.equals("tianyi")) {
                                str3 = "天翼";
                                str7 = "https://img.51shazhu.com/autoupload/g1b6f/20260807/kltE/1200X800/189.jpg/webp";
                            } else if (str6.equals("123")) {
                                str3 = "123";
                                str7 = "https://img.51shazhu.com/autoupload/g1b6f/20260806/bp2h/1200X800/123.jpg/webp";
                            } else if (str6.equals("mobile")) {
                                str3 = "移动";
                                str7 = "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/D9nT/1200X800/139.jpg/webp";
                            } else {
                                str3 = str6;
                            }
                            jsonObject3.addProperty("vod_name", str3 + " (" + size + "个)");
                            jsonObject3.addProperty("vod_pic", str7);
                            jsonObject3.addProperty("vod_tag", "folder");
                            JsonObject jsonObject4 = new JsonObject();
                            jsonObject4.addProperty("type", "list");
                            jsonObject3.add("style", jsonObject4);
                            jsonArray.add(jsonObject3);
                        }
                    }
                    jsonObject2.add("list", jsonArray);
                    return jsonObject2.toString();
                }

                public static String F(String str, String str2) {
                    JsonObject asJsonObject;
                    if (!str2.equals("1")) {
                        return new JsonObject().toString();
                    }
                    clearCache();
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("kw", str);
                    String string = jsonObject.toString();
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map.put("Content-Type", "application/json");
                    map.put("x-mipan-token", token);
                    String strA = com.github.catvod.spider.merge.p036k.b.f("https://www.mipan.so/api/search", string, map).a();
                    if (strA == null || strA.isEmpty()) {
                        return "{}";
                    }
                    JsonObject jsonObject2 = new JsonObject();
                    JsonArray jsonArray = new JsonArray();
                    try {
                        JsonObject asJsonObject2 = JsonParser.parseString(strA).getAsJsonObject();
                        if (asJsonObject2.get("code").getAsInt() == 0 && (asJsonObject = asJsonObject2.getAsJsonObject("data").getAsJsonObject("merged_by_type")) != null) {
                            for (Map.Entry entry : asJsonObject.entrySet()) {
                                String str3 = (String) entry.getKey();
                                JsonElement jsonElement = (JsonElement) entry.getValue();
                                if (jsonElement != null && !str3.equals("115") && !str3.equals("other") && !str3.equals("others") && !str3.equals("pikpak") && jsonElement.isJsonArray()) {
                                    JsonArray asJsonArray = jsonElement.getAsJsonArray();
                                    int size = asJsonArray.size();
                                    int i = 0;
                                    while (i < size) {
                                        JsonElement jsonElement2 = asJsonArray.get(i);
                                        if (jsonElement2 == null) {
                                            i++;
                                        } else {
                                            JsonObject asJsonObject3 = jsonElement2.getAsJsonObject();
                                            JsonObject jsonObject3 = new JsonObject();
                                            jsonObject3.addProperty("vod_id", asJsonObject3.get("url").getAsString());
                                            jsonObject3.addProperty("vod_name", asJsonObject3.get("note").getAsString());
                                            jsonObject3.addProperty("vod_remarks", asJsonObject3.get("datetime").getAsString());
                                            jsonObject3.addProperty("vod_pic", getCloudIcon(str3));
                                            jsonArray.add(jsonObject3);
                                            i++;
                                        }
                                    }
                                }
                            }
                            jsonObject2.add("list", jsonArray);
                            return jsonObject2.toString();
                        }
                        return jsonObject2.toString();
                    } catch (Exception e) {
                        return new JsonObject().toString();
                    }
                }

                private static void clearCache() {
                    synchronized (cacheMap) {
                        cacheMap.clear();
                    }
                }

                private static String getCloudIcon(String str) {
                    if (str.equals("aliyun")) {
                        return "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/8Yr6/1200X800/aliyun.jpg/webp";
                    }
                    if (str.equals("quark")) {
                        return "https://img.51shazhu.com/autoupload/g1b6f/20260807/bsds/1200X800/quark.jpg/webp";
                    }
                    if (str.equals("uc")) {
                        return "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/kbEn/1200X800/uc.jpg/webp";
                    }
                    if (str.equals("baidu")) {
                        return "https://img.51shazhu.com/autoupload/g1b6f/20260806/V6JN/1200X800/baidu.jpg/webp";
                    }
                    if (str.equals("xunlei")) {
                        return "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260623/4oPO/1200X800/xunlei.jpg/webp";
                    }
                    if (str.equals("guangya")) {
                        return "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260625/kqrL/1200X800/guangya.jpg/webp";
                    }
                    if (str.equals("tianyi")) {
                        return "https://img.51shazhu.com/autoupload/g1b6f/20260807/kltE/1200X800/189.jpg/webp";
                    }
                    if (str.equals("123")) {
                        return "https://img.51shazhu.com/autoupload/g1b6f/20260806/bp2h/1200X800/123.jpg/webp";
                    }
                    return str.equals("mobile") ? "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/D9nT/1200X800/139.jpg/webp" : "";
                }

                private static void getToken() {
                    try {
                        HashMap map = new HashMap();
                        map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        String asString = JsonParser.parseString(com.github.catvod.spider.merge.p036k.b.l("https://www.mipan.so/api/token", map)).getAsJsonObject().get("token").getAsString();
                        token = asString;
                        Log.d("MiPan", "token = " + asString);
                    } catch (Exception e) {
                        Log.e("MiPan", "getToken error", e);
                    }
                }

                public String categoryContent(String str, String str2, boolean z, HashMap map) {
                    JsonElement jsonElement;
                    String str3;
                    Log.d("MiPan", "categoryContent - path: " + str + ", page: " + str2);
                    if (!TextUtils.isEmpty(str2) && Integer.parseInt(str2) > 1) {
                        return "{\"list\":[]}";
                    }
                    String str4 = str + "_json";
                    synchronized (cacheMap) {
                        jsonElement = cacheMap.get(str4);
                    }
                    if (jsonElement == null) {
                        Log.e("MiPan", "No cache found for: " + str);
                        return "{\"list\":[]}";
                    }
                    JsonObject jsonObject = new JsonObject();
                    JsonArray jsonArray = new JsonArray();
                    JsonArray asJsonArray = jsonElement.getAsJsonArray();
                    int size = asJsonArray.size();
                    for (int i = 0; i < size; i++) {
                        JsonElement jsonElement2 = asJsonArray.get(i);
                        JsonObject jsonObject2 = new JsonObject();
                        jsonObject2.add("vod_id", jsonElement2.getAsJsonObject().get("url"));
                        jsonObject2.add("vod_name", jsonElement2.getAsJsonObject().get("note"));
                        jsonObject2.addProperty("vod_remarks", "");
                        if (str.equals("aliyun")) {
                            str3 = "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/8Yr6/1200X800/aliyun.jpg/webp";
                        } else if (str.equals("quark")) {
                            str3 = "https://img.51shazhu.com/autoupload/g1b6f/20260807/bsds/1200X800/quark.jpg/webp";
                        } else if (str.equals("uc")) {
                            str3 = "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/kbEn/1200X800/uc.jpg/webp";
                        } else if (str.equals("baidu")) {
                            str3 = "https://img.51shazhu.com/autoupload/g1b6f/20260806/V6JN/1200X800/baidu.jpg/webp";
                        } else if (str.equals("xunlei")) {
                            str3 = "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260623/4oPO/1200X800/xunlei.jpg/webp";
                        } else if (str.equals("guangya")) {
                            str3 = "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260625/kqrL/1200X800/guangya.jpg/webp";
                        } else if (str.equals("tianyi")) {
                            str3 = "https://img.51shazhu.com/autoupload/g1b6f/20260807/kltE/1200X800/189.jpg/webp";
                        } else if (str.equals("123")) {
                            str3 = "https://img.51shazhu.com/autoupload/g1b6f/20260806/bp2h/1200X800/123.jpg/webp";
                        } else {
                            str3 = str.equals("mobile") ? "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/D9nT/1200X800/139.jpg/webp" : "";
                        }
                        jsonObject2.addProperty("vod_pic", str3);
                        jsonArray.add(jsonObject2);
                    }
                    jsonObject.add("list", jsonArray);
                    Log.d("MiPan", "Returning list with " + jsonArray.size() + " items");
                    return jsonObject.toString();
                }

                @Override // com.github.catvod.spider.Pan
                public String detailContent(List<String> list) {
                    return super.detailContent(Collections.singletonList(list.get(0)));
                }

                @Override // com.github.catvod.spider.Pan
                public void init(Context context, String str) {
                    try {
                        super.init(context, str);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    getToken();
                }

                public String searchContent(String str, boolean z) {
                    l.a("searchvodname", str);
                    String asString = "";
                    try {
                        JsonElement jsonElement = ((JsonObject) new Gson().fromJson(k.a(k.d("/config.json")), JsonObject.class)).get("panView");
                        if (jsonElement != null) {
                            asString = jsonElement.getAsString();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return "文件列表视图".equals(asString) ? F(str, "1") : E(str, "1");
                }

                public String searchContent(String str, boolean z, String str2) {
                    String asString = "";
                    try {
                        JsonElement jsonElement = ((JsonObject) new Gson().fromJson(k.a(k.d("/config.json")), JsonObject.class)).get("panView");
                        if (jsonElement != null) {
                            asString = jsonElement.getAsString();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return "文件列表视图".equals(asString) ? F(str, str2) : E(str, str2);
                }
            }
