            package com.github.catvod.spider.merge.J;

            import android.util.Base64;
            import com.github.catvod.spider.merge.p032g.a3;
            import java.nio.charset.StandardCharsets;
            import java.text.SimpleDateFormat;
            import java.util.Date;
            import java.util.HashMap;
            import java.util.Locale;
            import java.util.UUID;
            import javax.crypto.Cipher;
            import javax.crypto.spec.IvParameterSpec;
            import javax.crypto.spec.SecretKeySpec;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class b {
                public static volatile String a;

                public static synchronized void Z() {
                    a = null;
                }

                public static JSONObject b1(String str, JSONObject jSONObject, boolean z) throws Exception {
                    String str2;
                    String strA = a3.a(jSONObject);
                    String strConcat = "https://freevideo.zqqds.cn".concat(str);
                    synchronized (b.class) {
                        if (a == null) {
                            a = l();
                        }
                        str2 = a;
                    }
                    HashMap mapC = com.github.catvod.spider.merge.p027b.h.c("User-Agent", "okhttp/4.10.0", "Content-Type", "application/json; charset=utf-8");
                    mapC.put("alg", "HG45LKBS");
                    mapC.put("datas", str2);
                    mapC.put("x-request-id", UUID.randomUUID().toString());
                    String strA2 = com.github.catvod.spider.merge.p036k.b.f(strConcat, strA, mapC).a();
                    JSONObject jSONObject2 = new JSONObject(strA2);
                    if (jSONObject2.has("code") && jSONObject2.optInt("code") != 0 && !jSONObject2.has("data") && !jSONObject2.has("datas")) {
                        int iOptInt = jSONObject2.optInt("code");
                        if (iOptInt == 8 && !z) {
                            Z();
                            return b1(str, jSONObject, true);
                        }
                        StringBuilder sbB = com.github.catvod.spider.merge.A.b.b("hema api code=", iOptInt, " msg=");
                        sbB.append(jSONObject2.optString("msg"));
                        throw new Exception(sbB.toString());
                    }
                    JSONObject jSONObject3 = new JSONObject(strA2);
                    String strOptString = jSONObject3.optString("data");
                    if (strOptString.isEmpty()) {
                        strOptString = jSONObject3.optString("datas");
                    }
                    if (strOptString.isEmpty()) {
                        return jSONObject3;
                    }
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    cipher.init(2, new SecretKeySpec(a3.a, "AES"), new IvParameterSpec(a3.b));
                    return new JSONObject(new String(cipher.doFinal(Base64.decode(strOptString, 0)), StandardCharsets.UTF_8));
                }

                public static String l() throws JSONException {
                    JSONObject jSONObjectE = com.github.catvod.spider.merge.A.b.e("version", "3.6.0", "pname", "com.dz.hmjc");
                    jSONObjectE.put("channelCode", "HMJC1000001");
                    jSONObjectE.put("utdidTmp", "A" + new SimpleDateFormat("yyyyMMddHHmmss", Locale.US).format(new Date()) + "TVBX");
                    jSONObjectE.put("token", "");
                    jSONObjectE.put("utdid", "7d2e96f3ed64e228ef1b337de386cdce");
                    jSONObjectE.put("os", "android");
                    jSONObjectE.put("osv", 30);
                    jSONObjectE.put("brand", "Redmi");
                    jSONObjectE.put("model", "M2012K10C");
                    jSONObjectE.put("manu", "Xiaomi");
                    jSONObjectE.put("userId", "");
                    jSONObjectE.put("launch", "shortcut");
                    jSONObjectE.put("mchid", "HMJC1000001");
                    jSONObjectE.put("nchid", "HMJC1000004");
                    String string = UUID.randomUUID().toString();
                    jSONObjectE.put("session1", string);
                    jSONObjectE.put("session2", string);
                    jSONObjectE.put("startScene", "shortcut");
                    jSONObjectE.put("recSwitch", true);
                    jSONObjectE.put("installTime", System.currentTimeMillis());
                    jSONObjectE.put("p", 36);
                    return a3.a(jSONObjectE);
                }
            }
