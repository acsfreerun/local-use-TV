            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.spider.merge.p038m.l;
            import java.util.HashMap;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class QuPanSo extends Pan {
                public static String E(String str, String str2) {
                    HashMap map = new HashMap();
                    map.put("content-type", "application/json");
                    map.put("Origin", "https://b.funletu.com");
                    map.put("Referer", "https://b.funletu.com/search");
                    JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://b.funletu.com/search", "{\"keyword\":\"" + str + "\",\"categoryid\":0,\"filetypeid\":1,\"courseid\":1,\"page\":" + str2 + ",\"pageSize\":15,\"sortBy\":\"sort\",\"order\":\"desc\",\"offset\":0}", map).a());
                    return jSONObject.getInt("code") == 200 ? parseItemsToJson(jSONObject.getJSONObject("data").getJSONArray("list")) : "{\"list\":[]}";
                }

                private static String parseItemsToJson(JSONArray jSONArray) throws JSONException {
                    StringBuilder sb = new StringBuilder();
                    sb.append("{\"list\":[");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        String string = jSONObject.getString("url");
                        String strReplace = jSONObject.getString("title").replace("<em>", "").replace("</em>", "");
                        String str = string.contains("pan.quark.cn") ? "https://img.51shazhu.com/autoupload/g1b6f/20260807/bsds/1200X800/quark.jpg/webp" : "";
                        if (string.contains("drive.uc.cn")) {
                            str = "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/kbEn/1200X800/uc.jpg/webp";
                        }
                        if (string.contains("pan.baidu.com")) {
                            str = "https://img.51shazhu.com/autoupload/g1b6f/20260806/V6JN/1200X800/baidu.jpg/webp";
                        }
                        if (string.contains("aliyundrive.com")) {
                            str = "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/8Yr6/1200X800/aliyun.jpg/webp";
                        }
                        if (string.contains("alipan.com")) {
                            str = "https://img.51shazhu.com/autoupload/gE6Y0Af2tjXBCNig6CtNDI12_FRYNb81z6UPhMWD8iI/20260503/8Yr6/1200X800/aliyun.jpg/webp";
                        }
                        if (i > 0) {
                            sb.append(",");
                        }
                        sb.append("{\"vod_id\":\"");
                        sb.append(string);
                        sb.append("\",\"vod_name\":\"");
                        sb.append(strReplace);
                        sb.append("\",\"vod_pic\":\"");
                        sb.append(str);
                        sb.append("\"");
                        String strOptString = jSONObject.optString("updatetime");
                        if (!TextUtils.isEmpty(strOptString)) {
                            sb.append(",\"vod_remarks\":\"");
                            sb.append(strOptString);
                            sb.append("\"");
                        }
                        sb.append("}");
                    }
                    sb.append("]}");
                    return sb.toString();
                }

                @Override // com.github.catvod.spider.Pan
                public void init(Context context, String str) {
                    try {
                        super.init(context, str);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                public String searchContent(String str, boolean z) {
                    l.a("searchvodname", str);
                    return E(str, "1");
                }

                public String searchContent(String str, boolean z, String str2) {
                    return E(str, str2);
                }
            }
