            package com.github.catvod.spider.merge.p038m;

            import android.os.Environment;
            import com.github.catvod.spider.Init;
            import com.github.catvod.spider.merge.A.b;
            import java.io.File;
            import java.io.FileInputStream;
            import java.io.FileOutputStream;
            import java.io.IOException;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class k {
                public static String a(File file) {
                    String str = "";
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            byte[] bArr = new byte[fileInputStream.available()];
                            fileInputStream.read(bArr);
                            fileInputStream.close();
                            str = new String(bArr, "UTF-8");
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    } catch (Exception unused) {
                    }
                    return str;
                }

                public static File b() {
                    File file = new File(Environment.getExternalStorageDirectory(), "TVBox");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    return file;
                }

                public static File b(String str) {
                    if (!str.startsWith(".")) {
                        str = b.a(".", str);
                    }
                    return new File(b(), str);
                }

                public static File c(File file) {
                    try {
                        if (!file.canWrite()) {
                            file.setWritable(true);
                        }
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                        c("chmod 777 " + file);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return file;
                }

                public static void c(File file, String str) {
                    byte[] bytes = str.getBytes();
                    try {
                        c(file);
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        fileOutputStream.write(bytes);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (Exception e) {
                    }
                }

                public static void c(String str) {
                    try {
                        int iWaitFor = Runtime.getRuntime().exec(str).waitFor();
                        if (iWaitFor == 0) {
                            return;
                        }
                        throw new RuntimeException("Shell command failed with exit code " + iWaitFor);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                public static File d() {
                    File file = new File(Init.context().getFilesDir(), "Pizazz");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    return file;
                }

                public static File d(String str) {
                    if (!str.startsWith(".")) {
                        str = b.a(".", str);
                    }
                    return new File(d(), str);
                }
            }
