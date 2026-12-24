            package com.github.catvod.parser;

            import android.util.Base64;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.merge.J.q;
            import com.github.catvod.spider.merge.p027b.v;
            import com.github.catvod.spider.merge.p036k.b;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.LinkedHashMap;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class JsonBasic {
                public static HashMap<String, String> getReqHeader(String str) {
                    HashMap<String, String> mapB = v.b("url", str);
                    if (str.contains("cat_ext")) {
                        try {
                            int iIndexOf = str.indexOf("cat_ext=");
                            int iIndexOf2 = str.indexOf("&", iIndexOf);
                            String str2 = new String(Base64.decode(str.substring(iIndexOf + 8, iIndexOf2), 10));
                            String str3 = str.substring(0, iIndexOf) + str.substring(iIndexOf2 + 1);
                            JSONObject jSONObject = new JSONObject(str2);
                            if (jSONObject.has("header")) {
                                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
                                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    mapB.put(next, jSONObjectOptJSONObject.optString(next, ""));
                                }
                            }
                            mapB.put("url", str3);
                        } catch (Throwable unused) {
                        }
                    }
                    return mapB;
                }

                public static JSONObject parse(LinkedHashMap<String, String> linkedHashMap, String str) {
                    try {
                        SpiderDebug.log("Load Json Parse Basic...");
                        if (linkedHashMap.size() > 0) {
                            for (String str2 : linkedHashMap.keySet()) {
                                HashMap<String, String> reqHeader = getReqHeader(linkedHashMap.get(str2));
                                try {
                                    String str3 = reqHeader.get("url");
                                    reqHeader.remove("url");
                                    SpiderDebug.log(str3 + str);
                                    JSONObject jSONObjectE = q.e(str, b.l(str3 + str, reqHeader));
                                    if (jSONObjectE != null) {
                                        jSONObjectE.put("jxFrom", str2);
                                        SpiderDebug.log(jSONObjectE.toString());
                                        return jSONObjectE;
                                    }
                                } catch (Throwable th) {
                                    SpiderDebug.log(th);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        SpiderDebug.log(th2);
                    }
                    return new JSONObject();
                }
            }
