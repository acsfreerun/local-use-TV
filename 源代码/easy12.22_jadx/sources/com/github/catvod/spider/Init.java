            package com.github.catvod.spider;

            import android.annotation.SuppressLint;
            import android.app.Activity;
            import android.app.Application;
            import android.content.ComponentName;
            import android.content.Context;
            import android.content.Intent;
            import android.content.pm.PackageManager;
            import android.content.pm.Signature;
            import android.net.ConnectivityManager;
            import android.net.NetworkInfo;
            import android.net.Uri;
            import android.os.Build;
            import android.os.Environment;
            import android.os.Handler;
            import android.os.Looper;
            import android.os.Process;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.merge.A.aa;
            import com.github.catvod.spider.merge.A.ab;
            import com.github.catvod.spider.merge.A.acc;
            import com.github.catvod.spider.merge.A.ad;
            import com.github.catvod.spider.merge.Z.C0281a;
            import com.github.catvod.spider.merge.p038m.C0296a;
            import com.github.catvod.spider.merge.p038m.I;
            import com.github.catvod.spider.merge.p038m.k;
            import com.google.gson.Gson;
            import com.google.gson.JsonElement;
            import com.google.gson.JsonObject;
            import com.google.gson.JsonParser;
            import java.io.ByteArrayInputStream;
            import java.io.File;
            import java.io.FileInputStream;
            import java.io.FileOutputStream;
            import java.io.IOException;
            import java.io.InputStream;
            import java.lang.reflect.Field;
            import java.lang.reflect.InvocationTargetException;
            import java.security.MessageDigest;
            import java.security.NoSuchAlgorithmException;
            import java.security.cert.CertificateFactory;
            import java.security.cert.X509Certificate;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.Map;
            import java.util.concurrent.ExecutorService;
            import java.util.concurrent.Executors;
            import java.util.zip.ZipEntry;
            import java.util.zip.ZipInputStream;
            import okhttp3.Response;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Init {
                public static String v = "26.12.22";
                private Application c;
                private final Handler b = new Handler(Looper.getMainLooper());
                private final ExecutorService a = Executors.newFixedThreadPool(5);

                private static class Loader {
                    static volatile Init a = new Init();

                    private Loader() {
                    }
                }

                class UP implements Runnable {
                    final /* synthetic */ Context val$context;

                    UP(Context context) {
                        this.val$context = context;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        String strL;
                        try {
                            Thread.sleep(2000L);
                            String strA = k.a(k.d("/config.json"));
                            if (strA == null || !"开启".equals(new JsonParser().parse(strA).getAsJsonObject().get("update").getAsString()) || (strL = com.github.catvod.spider.merge.p036k.b.l("https://9877.kstore.space/version.txt", new HashMap())) == null || strL.isEmpty() || strL.equals(Init.v)) {
                                return;
                            }
                            I.i("检测到新版本：" + strL + "\n(当前版本：" + Init.v + ")");
                        } catch (Exception unused) {
                        }
                    }
                }

                public static boolean a(Context context) {
                    try {
                        String packageName = context.getPackageName();
                        if (("," + C0296a.a("CiH7mT8Z5SsWtxVyK0yesTJ7LhJ9/GNlP/hj8RNMTpFQmv7rLktoFkd+dOJadCK6WnE30Llr1P3Rg+X/zW/sG2H8OhMg9xeqBY00aX3/fqmjZo37hlqYML8Dh6Vn3zCAv0rIbM1zH/nBlIUCXnPR0DsZzmNsDmiHYSVjer1g+T5NS2E2FuQIenTd7sfW5C8T75RvPpRewj8NSBaXcHCEyux4yqsq/d6d/fKdWxx/WBDY+0pLnR4zdrKzXensid9NcpBSRPZWEXdp/FB6TX/szXUZ4Kq1GlOMGEVDVhpsRl4YYpyl60gXtbuX1na4iCJ07Xcf4tRrzJbMeNVcRHmDgjwSGoX1JTqgtkzGtOHNgysY3Hg1s07fIYCPO/UMw2G7UyJxnJ0wnZZ4QBuZPMsp928fbqQgFNdt1F5cUej8+SxeWgE5k/iMMnZFHeDhvKyr9qsJgnoPUN6JKN7AiaZKlgF8GvKWhtUC5E3rQ3Hbiy0XjYq4HdpmcMS67E2kkE2YGtrQiYzp7HyVOVR0g1BjcjzNvMDGURgPyUWFGd04G+E8wgZUgk7Gq4UKdY1Vp5Z/wS9wloNx7wVhWwLE6gi/XMvt3sOUVeWVaCoCNUdh3b2c6TJcktFayuhMGxrDRpVWJVnaBmMyt8qWM4/ZHQAgMNzXQOE5OBUcFmiMQzi/70wwaL3VqFRodwnq5Y+zQnhvZzT34AkNKRt5P2kY7jhp5X5kB2W24uYzSO9M2ZeW3NY3heGbk2+vfedlIiDx1HJcCnaMDaMmgswxLi6giuuuYi6WCOxHPLRkAiOgfL+prM1xpSWqFAuAtzBnKSXdYR5tfZCWzyTsdO8GjXbZhTayp0d5hyLD/ddCJ3IJIcCorcB85Eg8st1uNv/1UydaDmxZcMq7j2+nDF26GkvoUxISpqZjsulwZhPZhTvd6FjbKQbnThyFP2CaTHKipbEdAzeOymozmvCxRreaAqEk3Ma+M+vZTjEYVjjAePLHylb0YrUn1bPGt/CRhFjLu7DEYG6+cbWeTpkfHHz0+mQEC44fQpbdt9U5TRV00GIoiKNGEsVP8RTuJNm3HY7jMTiTyqVfzleeRLfoAW6ZbpQEkzqbFzryyGJGA30jsAFoaZFfSuh5TYI9y3X0dDa8UjXcE52sAFO9z5SGZmo+jbrx58eQxgLOnq05JCAmJI6VK8s+7EEgDZOy8qa20BIvMk7bNstqqkut3XxSS5BqO7I/AQAgpx4P/qtNpiBsfZM01B0Aei0pBVQIIIEFsx67R7Qt35oErsTkOJFFDK3oukVYTBF7wxyGzpZTGxDq+JLT0VfNzoQCwiPVkDvCVfYtn86VWSgTFRTXlDgt7kHkR68oxSQC6hJKZUsLJhr7Y0Stx/M/v71dqiQgOStf46g5VOBWHJ/5kzNMZFO3VRhuiT9B0fVOlz0VYJwZDjIEESteyMnnG5+ARpQmYCjj0+KgaX2Tftjw", "1234123412341234", "1234123412341234") + ",").contains("," + packageName + ",")) {
                            return true;
                        }
                        SpiderDebug.log("包名不匹配，当前包名: " + packageName);
                        return false;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return false;
                    }
                }

                public static boolean b(Context context) {
                    try {
                        String packageName = context.getPackageName();
                        PackageManager packageManager = context.getPackageManager();
                        String string = packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString();
                        if (("," + C0296a.a("emnJecdMz87MFx2I1QRel3AWTZJq9oCjI2N1+VXdtg8Sk1QzVU6k6SAbDzSPzr6QlTzxmL7EAgTkQpnE7sQUu8Ql6s6EbRY6mdSCze9UItqN5DWhUFfEqZEBqFKFhxbPMb5y902ledskxLdpm2jDBCQYs+MgqpfWBFfwFdvPgMvaLPNHgEZAvDe6wrqDqEFheOYH7PL0paYjzHwK3ScS5tXLGLByC/i/icFR0zm05PXOhkvS+c4FDi0cEuwSa+rKv8ZAEjnQJRLiwwY8Y0c9MKSlLOVsq/TK8Ps60FVEaEw9tQrQHUd+EqAPZcsKbgkCSM2AShoxb7lKPX5ZeNtUh5NvIrhDULf8Pg1SncPjOVds2hJFcXyFzAiX10rXORuJJm3QksKIbfvm7j6VJ1cGhKHFXvZCkqjD6krf/TNPniw=", "1234123412341234", "1234123412341234") + ",").contains("," + string + ",")) {
                            return true;
                        }
                        SpiderDebug.log("App名称不匹配，当前App名: " + string);
                        return false;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return false;
                    }
                }

                public static boolean c(Context context) {
                    try {
                        Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
                        if (signatureArr == null || signatureArr.length <= 0) {
                            return false;
                        }
                        String name = ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectDN().getName();
                        return name.contains("1613616e64726f696440616e64726f69642e636f6d") || name.contains("CN=np,OU=np,O=np") || name.contains("CN=Android,OU=Android,O=Android") || name.contains("CN=apktool") || name.contains("CN=MT Manager") || name.contains("CN=AndroResGuard");
                    } catch (Exception e) {
                        return false;
                    }
                }

                @SuppressLint({"NewApi"})
                public static void checkPermission() {
                    try {
                        Activity activity = getActivity();
                        if (activity != null && Build.VERSION.SDK_INT >= 23) {
                            if (activity.getApplicationInfo().targetSdkVersion >= 30 && Build.VERSION.SDK_INT >= 30) {
                                if (Environment.isExternalStorageManager()) {
                                    return;
                                }
                                Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
                                intent.setData(Uri.parse("package:" + activity.getPackageName()));
                                intent.addFlags(268435456);
                                activity.startActivity(intent);
                                return;
                            }
                            String[] strArr = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.ACCESS_WIFI_STATE", "android.permission.CHANGE_WIFI_STATE", "android.permission.INTERNET"};
                            ArrayList arrayList = new ArrayList();
                            for (int i = 0; i < strArr.length; i++) {
                                if (activity.checkSelfPermission(strArr[i]) != 0) {
                                    arrayList.add(strArr[i]);
                                }
                            }
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            activity.requestPermissions((String[]) arrayList.toArray(new String[arrayList.size()]), 100);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                public static Application context() {
                    return get().c;
                }

                public static String d(File file) throws NoSuchAlgorithmException {
                    int i;
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i2 = fileInputStream.read(bArr);
                            if (i2 <= 0) {
                                break;
                            }
                            messageDigest.update(bArr, 0, i2);
                        }
                        fileInputStream.close();
                        byte[] bArrDigest = messageDigest.digest();
                        StringBuilder sb = new StringBuilder();
                        for (byte b : bArrDigest) {
                            sb.append(Integer.toString((b & 255) + 256, 16).substring(1));
                        }
                        return sb.toString();
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable unused) {
                        }
                        throw th;
                    }
                }

                public static void execute(Runnable runnable) {
                    get().a.execute(runnable);
                }

                public static Init get() {
                    return Loader.a;
                }

                public static Activity getActivity() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, InvocationTargetException {
                    Class<?> cls = Class.forName("android.app.ActivityThread");
                    Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                    Field declaredField = cls.getDeclaredField("mActivities");
                    declaredField.setAccessible(true);
                    for (Object obj : ((Map) declaredField.get(objInvoke)).values()) {
                        Class<?> cls2 = obj.getClass();
                        Field declaredField2 = cls2.getDeclaredField("paused");
                        declaredField2.setAccessible(true);
                        if (!declaredField2.getBoolean(obj)) {
                            Field declaredField3 = cls2.getDeclaredField("activity");
                            declaredField3.setAccessible(true);
                            return (Activity) declaredField3.get(obj);
                        }
                    }
                    return null;
                }

                public static Activity getConfigActivity() {
                    Class<?> cls = Class.forName("android.app.ActivityThread");
                    Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                    Field declaredField = cls.getDeclaredField("mActivities");
                    declaredField.setAccessible(true);
                    Iterator it = ((Map) declaredField.get(objInvoke)).values().iterator();
                    if (!it.hasNext()) {
                        return null;
                    }
                    Object next = it.next();
                    Field declaredField2 = next.getClass().getDeclaredField("activity");
                    declaredField2.setAccessible(true);
                    return (Activity) declaredField2.get(next);
                }

                public static InputStream i(String str) throws IOException {
                    try {
                        Response responseC = com.github.catvod.spider.merge.p036k.b.c(str);
                        int iCode = responseC.code();
                        if (iCode == 200) {
                            return responseC.body().byteStream();
                        }
                        throw new IOException("Download failed with HTTP code: " + iCode + " | URL: " + responseC);
                    } catch (Exception e) {
                        throw new IOException("Network error while downloading: " + e.getMessage(), e);
                    }
                }

                public static void init(Context context) {
                    EasyTip.show(context);
                    if (c(context)) {
                        SpiderDebug.log("签名DN命中黑名单，疑似二次打包");
                        try {
                            get().c = (Application) context;
                            I.i(C0296a.a("6ODi1b8xyfKfZpaErEEE9w==", "1234123412341234", "1234123412341234"));
                            new Thread(new Runnable() { // from class: com.github.catvod.spider.Init.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        Thread.sleep(5000L);
                                    } catch (InterruptedException e) {
                                        e.printStackTrace();
                                    }
                                    Process.killProcess(Process.myPid());
                                }
                            }).start();
                            return;
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                    try {
                        get().c = (Application) context;
                        saveConfig();
                        startFloatBall();
                        if (context.checkCallingOrSelfPermission("android.permission.INTERNET") != 0) {
                            SpiderDebug.log("缺少INTERNET权限，无法执行网络操作");
                            return;
                        }
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            I.i("网络不可用，请检查连接");
                            return;
                        }
                        SpiderDebug.log("网络连接正常，启动所有网络任务");
                        startGoProxy(context);
                        new Thread(aa.a).start();
                        new Thread(ab.b).start();
                        new Thread(acc.a).start();
                        new Thread(ad.d).start();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        SpiderDebug.log("初始化异常: ");
                        SpiderDebug.log(e2.getMessage());
                    }
                }

                public static void interceptActivityStart() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, InvocationTargetException {
                    Class<?> cls = Class.forName("android.app.ActivityThread");
                    Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                    Field declaredField = cls.getDeclaredField("mActivities");
                    declaredField.setAccessible(true);
                    for (Object obj : ((Map) declaredField.get(objInvoke)).values()) {
                        Field declaredField2 = obj.getClass().getDeclaredField("activity");
                        declaredField2.setAccessible(true);
                        Activity activity = (Activity) declaredField2.get(obj);
                        if (activity != null) {
                            ComponentName componentName = activity.getComponentName();
                            if (componentName.getClassName().contains("Video") || componentName.getClassName().contains("Detail")) {
                                activity.finish();
                            }
                        }
                    }
                }

                public static void post(Runnable runnable) {
                    get().b.post(runnable);
                }

                public static void run(Runnable runnable) {
                    get().b.post(runnable);
                }

                public static void run(Runnable runnable, int i) {
                    get().b.postDelayed(runnable, i);
                }

                private static void saveConfig() throws Exception {
                    File fileD = k.d("/config.json");
                    try {
                        String strA = k.a(fileD);
                        if (!fileD.exists() || fileD.length() <= 0 || strA.isEmpty()) {
                            k.c(fileD, "{\"version\":\"5.0\",\"update\":\"关闭\",\"danmuColor\":\"默认\",\"danmuSearch\":\"开启\",\"aliQuality\":\"阿里原画\",\"quarkQuality\":\"夸克无限\",\"ucQuality\":\"UC无限\",\"baiduQuality\":\"百度无限\",\"123Quality\":\"123无限\",\"proxyMode\":\"Go多线程\",\"pansouUrl\":\"https://so.252035.xyz\",\"panView\":\"文件夹视图\",\"panOrder\":\"百度,夸克,UC,迅雷,光鸭,天翼,123,阿里,移动\",\"homePage\":\"猜你喜欢,热门电影,热播剧集,热门动漫,热播综艺,电影筛选,电视筛选,电影榜单,电视剧榜单\",\"aliThread\":\"64\",\"quarkThread\":\"16\",\"ucThread\":\"自动\",\"baiduThread\":\"16\",\"xunleiThread\":\"10\"}");
                            return;
                        }
                        JsonObject asJsonObject = new JsonParser().parse(strA).getAsJsonObject();
                        JsonObject asJsonObject2 = new JsonParser().parse("{\"version\":\"5.0\",\"update\":\"关闭\",\"danmuColor\":\"默认\",\"danmuSearch\":\"开启\",\"aliQuality\":\"阿里原画\",\"quarkQuality\":\"夸克无限\",\"ucQuality\":\"UC无限\",\"baiduQuality\":\"百度无限\",\"123Quality\":\"123无限\",\"proxyMode\":\"Go多线程\",\"pansouUrl\":\"https://so.252035.xyz\",\"panView\":\"文件夹视图\",\"panOrder\":\"百度,夸克,UC,迅雷,光鸭,天翼,123,阿里,移动\",\"homePage\":\"猜你喜欢,热门电影,热播剧集,热门动漫,热播综艺,电影筛选,电视筛选,电影榜单,电视剧榜单\",\"aliThread\":\"64\",\"quarkThread\":\"16\",\"ucThread\":\"自动\",\"baiduThread\":\"16\",\"xunleiThread\":\"10\"}").getAsJsonObject();
                        String asString = asJsonObject2.get("version").getAsString();
                        for (Map.Entry entry : asJsonObject2.entrySet()) {
                            String str = (String) entry.getKey();
                            if (!asJsonObject.has(str)) {
                                asJsonObject.add(str, (JsonElement) entry.getValue());
                            }
                        }
                        if (!asJsonObject.has("version") || !asJsonObject.get("version").getAsString().equals(asString)) {
                            asJsonObject.addProperty("123Quality", "123无限");
                            asJsonObject.addProperty("version", "5.0");
                        }
                        k.c(fileD, new Gson().toJson(asJsonObject));
                    } catch (Exception unused) {
                        k.c(fileD, "{\"version\":\"5.0\",\"update\":\"关闭\",\"danmuColor\":\"默认\",\"danmuSearch\":\"开启\",\"aliQuality\":\"阿里原画\",\"quarkQuality\":\"夸克无限\",\"ucQuality\":\"UC无限\",\"baiduQuality\":\"百度无限\",\"123Quality\":\"123无限\",\"proxyMode\":\"Go多线程\",\"pansouUrl\":\"https://so.252035.xyz\",\"panView\":\"文件夹视图\",\"panOrder\":\"百度,夸克,UC,迅雷,光鸭,天翼,123,阿里,移动\",\"homePage\":\"猜你喜欢,热门电影,热播剧集,热门动漫,热播综艺,电影筛选,电视筛选,电影榜单,电视剧榜单\",\"aliThread\":\"64\",\"quarkThread\":\"16\",\"ucThread\":\"自动\",\"baiduThread\":\"16\",\"xunleiThread\":\"10\"}");
                    }
                }

                public static void startFloatBall() {
                    try {
                        C0281a.a().b(get().c);
                    } catch (Exception e) {
                        SpiderDebug.log("startFloatBall err: " + e.getMessage());
                    }
                }

                public static void startGoProxy(Context context) {
                    if (context.getApplicationContext().getApplicationInfo().targetSdkVersion < 29) {
                        new Thread(new Runnable() { // from class: com.github.catvod.spider.Init.1
                            private void a(File file) throws InterruptedException {
                                SpiderDebug.log("正在启动代理程序...");
                                try {
                                    Runtime.getRuntime().exec("pkill -f " + file.getName());
                                } catch (Exception e) {
                                }
                                Thread.sleep(200L);
                                String absolutePath = file.getAbsolutePath();
                                if (!file.setExecutable(true, false)) {
                                    SpiderDebug.log("警告: setExecutable 失败");
                                }
                                file.setReadable(true, false);
                                try {
                                    ProcessBuilder processBuilder = new ProcessBuilder(absolutePath, "-port", "5266");
                                    processBuilder.redirectErrorStream(true);
                                    processBuilder.directory(file.getParentFile());
                                    processBuilder.start();
                                    SpiderDebug.log("代理程序已启动");
                                } catch (Exception e2) {
                                    SpiderDebug.log("代理程序启动失败: " + e2.toString());
                                }
                            }

                            private void unzip(File file, File file2) throws IOException {
                                byte[] bArr = new byte[4096];
                                ZipInputStream zipInputStream = null;
                                FileOutputStream fileOutputStream = null;
                                try {
                                    ZipInputStream zipInputStream2 = new ZipInputStream(new FileInputStream(file));
                                    File parentFile = file2.getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                    }
                                    while (true) {
                                        ZipEntry nextEntry = zipInputStream2.getNextEntry();
                                        if (nextEntry == null) {
                                            zipInputStream2.close();
                                            return;
                                        }
                                        File file3 = new File(file2.getParent(), nextEntry.getName());
                                        if (nextEntry.isDirectory()) {
                                            file3.mkdirs();
                                        } else {
                                            File parentFile2 = file3.getParentFile();
                                            if (parentFile2 != null) {
                                                parentFile2.mkdirs();
                                            }
                                            FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                                            while (true) {
                                                int i = zipInputStream2.read(bArr);
                                                if (i == -1) {
                                                    break;
                                                } else {
                                                    fileOutputStream2.write(bArr, 0, i);
                                                }
                                            }
                                            fileOutputStream2.close();
                                            fileOutputStream = null;
                                        }
                                        zipInputStream2.closeEntry();
                                    }
                                } catch (Throwable th) {
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                    }
                                    if (0 == 0) {
                                        throw th;
                                    }
                                    try {
                                        zipInputStream.close();
                                        throw th;
                                    } catch (Throwable th3) {
                                        th.addSuppressed(th3);
                                        throw th;
                                    }
                                }
                            }

                            @Override // java.lang.Runnable
                            public void run() throws InterruptedException, NoSuchAlgorithmException {
                                String str;
                                String[] strArr = new String[0];
                                if (Build.VERSION.SDK_INT >= 21) {
                                    strArr = Build.SUPPORTED_ABIS;
                                }
                                String string = Arrays.toString(strArr);
                                if (string.contains("x86_64")) {
                                    str = "pvideo-x86_64";
                                } else if (string.contains("x86")) {
                                    str = "pvideo-x86";
                                } else {
                                    str = string.contains("arm64") ? "pvideo-arm64-v8a" : "pvideo-armeabi-v7a";
                                }
                                String str2 = str;
                                File file = new File(k.d().getAbsolutePath() + "/" + str2);
                                File file2 = new File(file.getParent() + "/" + str2 + ".zip");
                                SpiderDebug.log("开始检查本地文件...");
                                SpiderDebug.log("使用硬编码JSON配置获取下载链接和MD5...");
                                try {
                                    JSONObject jSONObject = new JSONObject("{\"pvideo-x86_64\":\"https://oss-v1.wangmeipo.cn/236/pvideo-x86_64_1107.zip\",\"pvideo-x86\":\"https://oss-v1.wangmeipo.cn/236/pvideo-x86_1107.zip\",\"pvideo-armeabi-v7a\":\"https://oss-v1.wangmeipo.cn/236/pvideo-armeabi-v7a_1107.zip\",\"pvideo-arm64-v8a\":\"https://oss-v1.wangmeipo.cn/236/pvideo-arm64-v8a_1107.zip\",\"pvideo-x86_64.md5\":\"4a03253a8838a307bd61fa83f2801e6e\",\"pvideo-x86.md5\":\"adf1d5426e2e71e623326babdaa24159\",\"pvideo-armeabi-v7a.md5\":\"6afed3f3267a9f17a2b126b55864b914\",\"pvideo-arm64-v8a.md5\":\"69f1e628ce79b128299fb5a84c53ae05\"}");
                                    String string2 = jSONObject.getString(str2);
                                    SpiderDebug.log("从JSON获取到的下载链接: " + string2);
                                    String string3 = jSONObject.getString(str2 + ".md5");
                                    SpiderDebug.log("从JSON获取到的MD5: " + string3);
                                    if (file.exists()) {
                                        SpiderDebug.log("计算本地文件MD5...");
                                        String strD = Init.d(file);
                                        SpiderDebug.log("本地文件MD5: " + strD);
                                        SpiderDebug.log("期望MD5(从JSON获取): " + string3);
                                        if (string3.equals(strD)) {
                                            SpiderDebug.log("本地文件MD5校验通过，直接执行");
                                            a(file);
                                            return;
                                        }
                                    }
                                    SpiderDebug.log("本地文件MD5不匹配或文件不存在，开始下载压缩包...");
                                    if (file.exists()) {
                                        file.delete();
                                        SpiderDebug.log("已删除旧文件");
                                    }
                                    if (file2.exists()) {
                                        file2.delete();
                                        SpiderDebug.log("已删除旧的压缩包");
                                    }
                                    try {
                                        Init.write(file2, Init.i(string2));
                                        SpiderDebug.log("压缩包下载完成，开始解压...");
                                        unzip(file2, file);
                                        SpiderDebug.log("解压完成，删除压缩包...");
                                        file2.delete();
                                        SpiderDebug.log("开始校验解压后的文件MD5...");
                                        String strD2 = Init.d(file);
                                        SpiderDebug.log("解压后文件MD5: " + strD2);
                                        if (string3.equals(strD2)) {
                                            SpiderDebug.log("文件校验成功，开始执行");
                                            a(file);
                                        } else {
                                            SpiderDebug.log("文件校验失败！解压后的文件MD5与JSON中的MD5不匹配");
                                            file.delete();
                                            file2.delete();
                                        }
                                    } catch (Exception e) {
                                        SpiderDebug.log("下载、解压或校验失败: " + e.getMessage());
                                        e.printStackTrace();
                                        if (file2.exists()) {
                                            file2.delete();
                                        }
                                        if (file.exists()) {
                                            file.delete();
                                            SpiderDebug.log("已清理失败的文件");
                                        }
                                    }
                                } catch (JSONException e2) {
                                    SpiderDebug.log("JSON解析错误，无法获取MD5或下载链接");
                                    e2.printStackTrace();
                                } catch (Exception e3) {
                                    SpiderDebug.log("JSON解析失败");
                                    e3.printStackTrace();
                                }
                            }
                        }).start();
                    } else if (Build.VERSION.SDK_INT < 29) {
                        new Thread(new Runnable() { // from class: com.github.catvod.spider.Init.1
                            private void a(File file) throws InterruptedException {
                                SpiderDebug.log("正在启动代理程序...");
                                try {
                                    Runtime.getRuntime().exec("pkill -f " + file.getName());
                                } catch (Exception e) {
                                }
                                Thread.sleep(200L);
                                String absolutePath = file.getAbsolutePath();
                                if (!file.setExecutable(true, false)) {
                                    SpiderDebug.log("警告: setExecutable 失败");
                                }
                                file.setReadable(true, false);
                                try {
                                    ProcessBuilder processBuilder = new ProcessBuilder(absolutePath, "-port", "5266");
                                    processBuilder.redirectErrorStream(true);
                                    processBuilder.directory(file.getParentFile());
                                    processBuilder.start();
                                    SpiderDebug.log("代理程序已启动");
                                } catch (Exception e2) {
                                    SpiderDebug.log("代理程序启动失败: " + e2.toString());
                                }
                            }

                            private void unzip(File file, File file2) throws IOException {
                                byte[] bArr = new byte[4096];
                                ZipInputStream zipInputStream = null;
                                FileOutputStream fileOutputStream = null;
                                try {
                                    ZipInputStream zipInputStream2 = new ZipInputStream(new FileInputStream(file));
                                    File parentFile = file2.getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                    }
                                    while (true) {
                                        ZipEntry nextEntry = zipInputStream2.getNextEntry();
                                        if (nextEntry == null) {
                                            zipInputStream2.close();
                                            return;
                                        }
                                        File file3 = new File(file2.getParent(), nextEntry.getName());
                                        if (nextEntry.isDirectory()) {
                                            file3.mkdirs();
                                        } else {
                                            File parentFile2 = file3.getParentFile();
                                            if (parentFile2 != null) {
                                                parentFile2.mkdirs();
                                            }
                                            FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                                            while (true) {
                                                int i = zipInputStream2.read(bArr);
                                                if (i == -1) {
                                                    break;
                                                } else {
                                                    fileOutputStream2.write(bArr, 0, i);
                                                }
                                            }
                                            fileOutputStream2.close();
                                            fileOutputStream = null;
                                        }
                                        zipInputStream2.closeEntry();
                                    }
                                } catch (Throwable th) {
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                    }
                                    if (0 == 0) {
                                        throw th;
                                    }
                                    try {
                                        zipInputStream.close();
                                        throw th;
                                    } catch (Throwable th3) {
                                        th.addSuppressed(th3);
                                        throw th;
                                    }
                                }
                            }

                            @Override // java.lang.Runnable
                            public void run() throws InterruptedException, NoSuchAlgorithmException {
                                String str;
                                String[] strArr = new String[0];
                                if (Build.VERSION.SDK_INT >= 21) {
                                    strArr = Build.SUPPORTED_ABIS;
                                }
                                String string = Arrays.toString(strArr);
                                if (string.contains("x86_64")) {
                                    str = "pvideo-x86_64";
                                } else if (string.contains("x86")) {
                                    str = "pvideo-x86";
                                } else {
                                    str = string.contains("arm64") ? "pvideo-arm64-v8a" : "pvideo-armeabi-v7a";
                                }
                                String str2 = str;
                                File file = new File(k.d().getAbsolutePath() + "/" + str2);
                                File file2 = new File(file.getParent() + "/" + str2 + ".zip");
                                SpiderDebug.log("开始检查本地文件...");
                                SpiderDebug.log("使用硬编码JSON配置获取下载链接和MD5...");
                                try {
                                    JSONObject jSONObject = new JSONObject("{\"pvideo-x86_64\":\"https://oss-v1.wangmeipo.cn/236/pvideo-x86_64_1107.zip\",\"pvideo-x86\":\"https://oss-v1.wangmeipo.cn/236/pvideo-x86_1107.zip\",\"pvideo-armeabi-v7a\":\"https://oss-v1.wangmeipo.cn/236/pvideo-armeabi-v7a_1107.zip\",\"pvideo-arm64-v8a\":\"https://oss-v1.wangmeipo.cn/236/pvideo-arm64-v8a_1107.zip\",\"pvideo-x86_64.md5\":\"4a03253a8838a307bd61fa83f2801e6e\",\"pvideo-x86.md5\":\"adf1d5426e2e71e623326babdaa24159\",\"pvideo-armeabi-v7a.md5\":\"6afed3f3267a9f17a2b126b55864b914\",\"pvideo-arm64-v8a.md5\":\"69f1e628ce79b128299fb5a84c53ae05\"}");
                                    String string2 = jSONObject.getString(str2);
                                    SpiderDebug.log("从JSON获取到的下载链接: " + string2);
                                    String string3 = jSONObject.getString(str2 + ".md5");
                                    SpiderDebug.log("从JSON获取到的MD5: " + string3);
                                    if (file.exists()) {
                                        SpiderDebug.log("计算本地文件MD5...");
                                        String strD = Init.d(file);
                                        SpiderDebug.log("本地文件MD5: " + strD);
                                        SpiderDebug.log("期望MD5(从JSON获取): " + string3);
                                        if (string3.equals(strD)) {
                                            SpiderDebug.log("本地文件MD5校验通过，直接执行");
                                            a(file);
                                            return;
                                        }
                                    }
                                    SpiderDebug.log("本地文件MD5不匹配或文件不存在，开始下载压缩包...");
                                    if (file.exists()) {
                                        file.delete();
                                        SpiderDebug.log("已删除旧文件");
                                    }
                                    if (file2.exists()) {
                                        file2.delete();
                                        SpiderDebug.log("已删除旧的压缩包");
                                    }
                                    try {
                                        Init.write(file2, Init.i(string2));
                                        SpiderDebug.log("压缩包下载完成，开始解压...");
                                        unzip(file2, file);
                                        SpiderDebug.log("解压完成，删除压缩包...");
                                        file2.delete();
                                        SpiderDebug.log("开始校验解压后的文件MD5...");
                                        String strD2 = Init.d(file);
                                        SpiderDebug.log("解压后文件MD5: " + strD2);
                                        if (string3.equals(strD2)) {
                                            SpiderDebug.log("文件校验成功，开始执行");
                                            a(file);
                                        } else {
                                            SpiderDebug.log("文件校验失败！解压后的文件MD5与JSON中的MD5不匹配");
                                            file.delete();
                                            file2.delete();
                                        }
                                    } catch (Exception e) {
                                        SpiderDebug.log("下载、解压或校验失败: " + e.getMessage());
                                        e.printStackTrace();
                                        if (file2.exists()) {
                                            file2.delete();
                                        }
                                        if (file.exists()) {
                                            file.delete();
                                            SpiderDebug.log("已清理失败的文件");
                                        }
                                    }
                                } catch (JSONException e2) {
                                    SpiderDebug.log("JSON解析错误，无法获取MD5或下载链接");
                                    e2.printStackTrace();
                                } catch (Exception e3) {
                                    SpiderDebug.log("JSON解析失败");
                                    e3.printStackTrace();
                                }
                            }
                        }).start();
                    } else {
                        new Thread(new Runnable() { // from class: com.github.catvod.spider.Init.2
                            private void a(File file) throws InterruptedException {
                                SpiderDebug.log("正在启动代理程序...");
                                try {
                                    Runtime.getRuntime().exec("pkill -f " + file.getName());
                                } catch (Exception e) {
                                }
                                Thread.sleep(200L);
                                String absolutePath = file.getAbsolutePath();
                                if (!file.setReadable(true, false)) {
                                    SpiderDebug.log("警告: setReadable 失败");
                                }
                                if (!file.setExecutable(true, false)) {
                                    SpiderDebug.log("警告: setExecutable 失败");
                                }
                                String str = null;
                                if (new File("/apex/com.android.runtime/bin/linker64").canExecute()) {
                                    str = "/apex/com.android.runtime/bin/linker64";
                                } else if (new File("/system/bin/linker64").canExecute()) {
                                    str = "/system/bin/linker64";
                                } else if (new File("/system/bin/bootstrap/linker64").canExecute()) {
                                    str = "/system/bin/bootstrap/linker64";
                                } else if (new File("/apex/com.android.runtime/bin/linker").canExecute()) {
                                    str = "/apex/com.android.runtime/bin/linker";
                                } else if (new File("/system/bin/linker").canExecute()) {
                                    str = "/system/bin/linker";
                                } else if (new File("/system/bin/bootstrap/linker").canExecute()) {
                                    str = "/system/bin/bootstrap/linker";
                                }
                                try {
                                    if (str != null) {
                                        ProcessBuilder processBuilder = new ProcessBuilder(str, absolutePath, "-port", "5266");
                                        processBuilder.redirectErrorStream(true);
                                        processBuilder.directory(file.getParentFile());
                                        processBuilder.start();
                                    } else {
                                        ProcessBuilder processBuilder2 = new ProcessBuilder(absolutePath, "-port", "5266");
                                        processBuilder2.redirectErrorStream(true);
                                        processBuilder2.directory(file.getParentFile());
                                        processBuilder2.start();
                                    }
                                    SpiderDebug.log("代理程序已启动");
                                } catch (Exception e2) {
                                    SpiderDebug.log("代理程序启动失败: " + e2.toString());
                                }
                            }

                            private void unzip(File file, File file2) throws IOException {
                                byte[] bArr = new byte[4096];
                                ZipInputStream zipInputStream = null;
                                FileOutputStream fileOutputStream = null;
                                try {
                                    ZipInputStream zipInputStream2 = new ZipInputStream(new FileInputStream(file));
                                    File parentFile = file2.getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                    }
                                    while (true) {
                                        ZipEntry nextEntry = zipInputStream2.getNextEntry();
                                        if (nextEntry == null) {
                                            zipInputStream2.close();
                                            return;
                                        }
                                        File file3 = new File(file2.getParent(), nextEntry.getName());
                                        if (nextEntry.isDirectory()) {
                                            file3.mkdirs();
                                        } else {
                                            File parentFile2 = file3.getParentFile();
                                            if (parentFile2 != null) {
                                                parentFile2.mkdirs();
                                            }
                                            FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                                            while (true) {
                                                int i = zipInputStream2.read(bArr);
                                                if (i == -1) {
                                                    break;
                                                } else {
                                                    fileOutputStream2.write(bArr, 0, i);
                                                }
                                            }
                                            fileOutputStream2.close();
                                            fileOutputStream = null;
                                        }
                                        zipInputStream2.closeEntry();
                                    }
                                } catch (Throwable th) {
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                    }
                                    if (0 == 0) {
                                        throw th;
                                    }
                                    try {
                                        zipInputStream.close();
                                        throw th;
                                    } catch (Throwable th3) {
                                        th.addSuppressed(th3);
                                        throw th;
                                    }
                                }
                            }

                            @Override // java.lang.Runnable
                            public void run() throws InterruptedException, NoSuchAlgorithmException {
                                String str;
                                String[] strArr = new String[0];
                                if (Build.VERSION.SDK_INT >= 21) {
                                    strArr = Build.SUPPORTED_ABIS;
                                }
                                String string = Arrays.toString(strArr);
                                if (string.contains("x86_64")) {
                                    str = "pvideo-x86_64";
                                } else if (string.contains("x86")) {
                                    str = "pvideo-x86";
                                } else {
                                    str = string.contains("arm64") ? "pvideo-arm64-v8a" : "pvideo-armeabi-v7a";
                                }
                                String str2 = str;
                                File file = new File(k.d().getAbsolutePath() + "/" + str2);
                                File file2 = new File(file.getParent() + "/" + str2 + ".zip");
                                SpiderDebug.log("开始检查本地文件...");
                                SpiderDebug.log("使用硬编码JSON配置获取下载链接和MD5...");
                                try {
                                    JSONObject jSONObject = new JSONObject("{\"pvideo-x86_64\":\"https://oss-v1.wangmeipo.cn/236/pvideo-x86_64_1107.zip\",\"pvideo-x86\":\"https://oss-v1.wangmeipo.cn/236/pvideo-x86_1107.zip\",\"pvideo-armeabi-v7a\":\"https://oss-v1.wangmeipo.cn/236/pvideo-armeabi-v7a_1107.zip\",\"pvideo-arm64-v8a\":\"https://oss-v1.wangmeipo.cn/236/pvideo-arm64-v8a_1107.zip\",\"pvideo-x86_64.md5\":\"4a03253a8838a307bd61fa83f2801e6e\",\"pvideo-x86.md5\":\"adf1d5426e2e71e623326babdaa24159\",\"pvideo-armeabi-v7a.md5\":\"6afed3f3267a9f17a2b126b55864b914\",\"pvideo-arm64-v8a.md5\":\"69f1e628ce79b128299fb5a84c53ae05\"}");
                                    String string2 = jSONObject.getString(str2);
                                    SpiderDebug.log("从JSON获取到的下载链接: " + string2);
                                    String string3 = jSONObject.getString(str2 + ".md5");
                                    SpiderDebug.log("从JSON获取到的MD5: " + string3);
                                    if (file.exists()) {
                                        SpiderDebug.log("计算本地文件MD5...");
                                        String strD = Init.d(file);
                                        SpiderDebug.log("本地文件MD5: " + strD);
                                        SpiderDebug.log("期望MD5(从JSON获取): " + string3);
                                        if (string3.equals(strD)) {
                                            SpiderDebug.log("本地文件MD5校验通过，直接执行");
                                            a(file);
                                            return;
                                        }
                                    }
                                    SpiderDebug.log("本地文件MD5不匹配或文件不存在，开始下载压缩包...");
                                    if (file.exists()) {
                                        file.delete();
                                        SpiderDebug.log("已删除旧文件");
                                    }
                                    if (file2.exists()) {
                                        file2.delete();
                                        SpiderDebug.log("已删除旧的压缩包");
                                    }
                                    try {
                                        Init.write(file2, Init.i(string2));
                                        SpiderDebug.log("压缩包下载完成，开始解压...");
                                        unzip(file2, file);
                                        SpiderDebug.log("解压完成，删除压缩包...");
                                        file2.delete();
                                        SpiderDebug.log("开始校验解压后的文件MD5...");
                                        String strD2 = Init.d(file);
                                        SpiderDebug.log("解压后文件MD5: " + strD2);
                                        if (string3.equals(strD2)) {
                                            SpiderDebug.log("文件校验成功，开始执行");
                                            a(file);
                                        } else {
                                            SpiderDebug.log("文件校验失败！解压后的文件MD5与JSON中的MD5不匹配");
                                            file.delete();
                                            file2.delete();
                                        }
                                    } catch (Exception e) {
                                        SpiderDebug.log("下载、解压或校验失败: " + e.getMessage());
                                        e.printStackTrace();
                                        if (file2.exists()) {
                                            file2.delete();
                                        }
                                        if (file.exists()) {
                                            file.delete();
                                            SpiderDebug.log("已清理失败的文件");
                                        }
                                    }
                                } catch (JSONException e2) {
                                    SpiderDebug.log("JSON解析错误，无法获取MD5或下载链接");
                                    e2.printStackTrace();
                                } catch (Exception e3) {
                                    SpiderDebug.log("JSON解析失败");
                                    e3.printStackTrace();
                                }
                            }
                        }).start();
                    }
                }

                public static void write(File file, InputStream inputStream) {
                    File parentFile = file.getParentFile();
                    if (parentFile != null && !parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    FileOutputStream fileOutputStream = null;
                    try {
                        fileOutputStream = new FileOutputStream(file);
                        byte[] bArr = new byte[65536];
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (i == -1) {
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, i);
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused) {
                            }
                        }
                        try {
                            inputStream.close();
                        } catch (Exception unused2) {
                        }
                    } catch (Throwable th) {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused3) {
                            }
                        }
                        try {
                            inputStream.close();
                            throw th;
                        } catch (Exception unused4) {
                            throw th;
                        }
                    }
                }
            }
