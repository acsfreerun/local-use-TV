            package com.github.catvod.parser;

            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.merge.J.q;
            import com.github.catvod.spider.merge.p036k.b;
            import java.util.HashMap;
            import java.util.LinkedHashMap;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class JsonSequence {
                public static JSONObject parse(LinkedHashMap<String, String> linkedHashMap, String str) {
                    try {
                        if (linkedHashMap.size() > 0) {
                            for (String str2 : linkedHashMap.keySet()) {
                                try {
                                    HashMap<String, String> reqHeader = JsonBasic.getReqHeader(linkedHashMap.get(str2));
                                    String str3 = reqHeader.get("url");
                                    reqHeader.remove("url");
                                    SpiderDebug.log(str3 + str);
                                    JSONObject jSONObjectE = q.e(str, b.l(str3 + str, reqHeader));
                                    if (jSONObjectE != null) {
                                        jSONObjectE.put("jxFrom", str2);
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
