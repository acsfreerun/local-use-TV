            package com.github.catvod.spider.merge.p038m;

            import android.os.Handler;
            import android.os.Looper;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.Init;
            import com.google.gson.JsonObject;
            import com.google.gson.JsonParser;
            import java.io.File;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class H {
                private static File a;
                private static File b;
                private static JSONObject c;

                public static void backupsConfig() {
                    String str;
                    File fileD = k.d("/config.json");
                    if (fileD.exists()) {
                        str = fileD.delete() ? "Config file deleted successfully" : "Failed to delete config file";
                    } else {
                        str = "Config file does not exist";
                    }
                    SpiderDebug.log(str);
                    new Handler(Looper.getMainLooper()).post(new HH$1(Init.context()));
                }

                public static void cleanDanmu() {
                    l.a("danmakucache", "");
                    l.a("danmucache", "");
                    I.i("弹幕缓存已清理");
                }

                public static void toggleUpdateCheck() {
                    String str;
                    File fileD = k.d("/config.json");
                    JsonObject jsonObject = new JsonObject();
                    if (fileD.exists()) {
                        jsonObject = new JsonParser().parse(k.a(fileD)).getAsJsonObject();
                    }
                    if ("true".equals(jsonObject.has("update") ? jsonObject.get("update").getAsString() : "true")) {
                        str = "检查更新已关闭";
                        jsonObject.addProperty("update", "false");
                    } else {
                        str = "检查更新已开启";
                        jsonObject.addProperty("update", "true");
                    }
                    k.c(fileD, jsonObject.toString());
                    I.i(str);
                    SpiderDebug.log("配置已更新: " + jsonObject.toString());
                }
            }
