            package com.github.catvod.spider.merge.q;

            import java.io.BufferedReader;
            import java.io.File;
            import java.io.FileInputStream;
            import java.io.InputStream;
            import java.io.InputStreamReader;
            import java.io.PrintStream;
            import java.util.Properties;
            
            /* JADX INFO: loaded from: classes.dex */
            final class b {
                private static boolean a;
                static /* synthetic */ Class b;

                private static abstract class a {
                    private a() {
                    }

                    abstract ClassLoader a();
                }

                static {
                    try {
                        a = System.getProperty("xml.stream.debug") != null;
                    } catch (Exception unused) {
                    }
                }

                static /* synthetic */ Class a() {
                    return b.class;
                }

                private static void b(String str) {
                    if (a) {
                        PrintStream printStream = System.err;
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("STREAM: ");
                        stringBuffer.append(str);
                        printStream.println(stringBuffer.toString());
                    }
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0046  */
                /* JADX WARN: Code duplicated, block: B:17:0x004c A[PHI: r2
  0x004c: PHI (r2v2 java.lang.Class<com.github.catvod.spider.merge.q.b>) = (r2v0 java.lang.Class<com.github.catvod.spider.merge.q.b>), (r2v3 java.lang.Class<com.github.catvod.spider.merge.q.b>) binds: [B:15:0x0044, B:12:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
                static Object c() {
                    Class<b> cls;
                    ClassLoader classLoader;
                    Class<b> cls2 = b.class;
                    try {
                        StringBuffer stringBuffer = new StringBuffer();
                        Class<b> cls3 = b;
                        if (cls3 == null) {
                            a();
                            b = cls2;
                            cls3 = cls2;
                        }
                        stringBuffer.append(cls3.getName());
                        stringBuffer.append("$ClassLoaderFinderConcrete");
                        classLoader = ((a) Class.forName(stringBuffer.toString()).newInstance()).a();
                    } catch (ClassNotFoundException unused) {
                        cls = b;
                        if (cls == null) {
                            a();
                            b = cls2;
                        } else {
                            cls2 = cls;
                        }
                        classLoader = cls2.getClassLoader();
                    } catch (Exception e) {
                        throw new com.github.catvod.spider.merge.q.a(e.toString(), e);
                    } catch (LinkageError unused2) {
                        cls = b;
                        if (cls == null) {
                            a();
                            b = cls2;
                        } else {
                            cls2 = cls;
                        }
                        classLoader = cls2.getClassLoader();
                    }
                    try {
                        String property = System.getProperty("javax.xml.stream.XMLInputFactory");
                        if (property != null) {
                            StringBuffer stringBuffer2 = new StringBuffer();
                            stringBuffer2.append("found system property");
                            stringBuffer2.append(property);
                            b(stringBuffer2.toString());
                            return d(property, classLoader);
                        }
                    } catch (SecurityException unused3) {
                    }
                    try {
                        String property2 = System.getProperty("java.home");
                        StringBuffer stringBuffer3 = new StringBuffer();
                        stringBuffer3.append(property2);
                        String str = File.separator;
                        stringBuffer3.append(str);
                        stringBuffer3.append("lib");
                        stringBuffer3.append(str);
                        stringBuffer3.append("jaxp.properties");
                        File file = new File(stringBuffer3.toString());
                        if (file.exists()) {
                            Properties properties = new Properties();
                            properties.load(new FileInputStream(file));
                            String property3 = properties.getProperty("javax.xml.stream.XMLInputFactory");
                            if (property3 != null && property3.length() > 0) {
                                StringBuffer stringBuffer4 = new StringBuffer();
                                stringBuffer4.append("found java.home property ");
                                stringBuffer4.append(property3);
                                b(stringBuffer4.toString());
                                return d(property3, classLoader);
                            }
                        }
                    } catch (Exception e2) {
                        if (a) {
                            e2.printStackTrace();
                        }
                    }
                    try {
                        InputStream systemResourceAsStream = classLoader == null ? ClassLoader.getSystemResourceAsStream("META-INF/services/javax.xml.stream.XMLInputFactory") : classLoader.getResourceAsStream("META-INF/services/javax.xml.stream.XMLInputFactory");
                        if (systemResourceAsStream != null) {
                            StringBuffer stringBuffer5 = new StringBuffer();
                            stringBuffer5.append("found ");
                            stringBuffer5.append("META-INF/services/javax.xml.stream.XMLInputFactory");
                            b(stringBuffer5.toString());
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(systemResourceAsStream, "UTF-8"));
                            String line = bufferedReader.readLine();
                            bufferedReader.close();
                            if (line != null && !"".equals(line)) {
                                StringBuffer stringBuffer6 = new StringBuffer();
                                stringBuffer6.append("loaded from services: ");
                                stringBuffer6.append(line);
                                b(stringBuffer6.toString());
                                return d(line, classLoader);
                            }
                        }
                    } catch (Exception e3) {
                        if (a) {
                            e3.printStackTrace();
                        }
                    }
                    b("loaded from fallback value: com.bea.xml.stream.MXParserFactory");
                    return d("com.bea.xml.stream.MXParserFactory", classLoader);
                }

                private static Object d(String str, ClassLoader classLoader) {
                    try {
                        return (classLoader == null ? Class.forName(str) : classLoader.loadClass(str)).newInstance();
                    } catch (ClassNotFoundException e) {
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("Provider ");
                        stringBuffer.append(str);
                        stringBuffer.append(" not found");
                        throw new com.github.catvod.spider.merge.q.a(stringBuffer.toString(), e);
                    } catch (Exception e2) {
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append("Provider ");
                        stringBuffer2.append(str);
                        stringBuffer2.append(" could not be instantiated: ");
                        stringBuffer2.append(e2);
                        throw new com.github.catvod.spider.merge.q.a(stringBuffer2.toString(), e2);
                    }
                }
            }
