            package com.github.catvod.spider.merge.js.m;

            import android.content.Context;
            import android.content.Intent;
            import android.net.Uri;
            import android.text.TextUtils;
            import androidx.core.content.FileProvider;
            import com.github.catvod.Runtime;
            import com.github.catvod.spider.merge.js.o.i;
            import com.github.catvod.spider.merge.js.o.k;
            import com.github.catvod.spider.merge.js.o.w;
            import com.github.catvod.spider.merge.js.o.x;
            import com.github.catvod.spider.merge.js.p.a0;
            import com.github.catvod.spider.merge.js.p.d0;
            import com.github.catvod.spider.merge.js.p.g0;
            import com.github.catvod.spider.merge.js.p.i0;
            import com.github.catvod.spider.merge.js.p.m0;
            import com.github.catvod.spider.merge.js.p.n0;
            import com.github.catvod.spider.merge.js.p.r0;
            import com.github.catvod.spider.merge.js.p.t0;
            import com.github.catvod.spider.merge.js.q.p;
            import com.github.catvod.spider.merge.js.q.u;
            import com.github.catvod.spider.merge.js.q.v;
            import java.io.File;
            import java.io.FileOutputStream;
            import java.io.IOException;
            import java.io.InputStream;
            import java.io.StringReader;
            import java.net.URLConnection;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.Enumeration;
            import java.util.HashSet;
            import java.util.Iterator;
            import java.util.Spliterators;
            import java.util.function.Consumer;
            import java.util.stream.Stream;
            import java.util.stream.StreamSupport;
            import java.util.zip.ZipEntry;
            import java.util.zip.ZipFile;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class g {
                public static void a(String str, boolean z) {
                    if (!z) {
                        throw new h(str);
                    }
                }

                public static void b(boolean z) {
                    if (!z) {
                        throw new h("Must be true");
                    }
                }

                public static void c(String str) {
                    if (str == null || str.length() == 0) {
                        throw new h("String must not be empty");
                    }
                }

                public static void d(String str, String str2) {
                    if (str.length() == 0) {
                        throw new h(str2);
                    }
                }

                public static void e(Object obj) {
                    if (obj == null) {
                        throw new h("Object must not be null");
                    }
                }

                public static void f(File file) {
                    Context context = Runtime.context();
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.addFlags(268435456);
                    intent.addFlags(1);
                    Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".provider", file);
                    String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(file.getName());
                    if (TextUtils.isEmpty(strGuessContentTypeFromName)) {
                        strGuessContentTypeFromName = "*/*";
                    }
                    intent.setDataAndType(uriForFile, strGuessContentTypeFromName);
                    context.startActivity(intent);
                }

                public static i g(String str) {
                    com.github.catvod.spider.merge.js.p.c cVar = new com.github.catvod.spider.merge.js.p.c();
                    StringReader stringReader = new StringReader(str);
                    d0 d0Var = new d0(cVar);
                    i iVar = new i();
                    cVar.d = iVar;
                    iVar.k = d0Var;
                    cVar.a = d0Var;
                    cVar.g = d0Var.b;
                    com.github.catvod.spider.merge.js.p.a aVar = new com.github.catvod.spider.merge.js.p.a(stringReader);
                    cVar.b = aVar;
                    aVar.j = null;
                    cVar.k = null;
                    cVar.c = new t0(cVar);
                    ArrayList arrayList = cVar.e;
                    arrayList.clear();
                    arrayList.ensureCapacity(32);
                    cVar.l = false;
                    g0 g0Var = d0Var.c;
                    if (g0Var == null) {
                        g0Var = new g0(g0.d, null);
                        d0Var.c = g0Var;
                    }
                    cVar.h = g0Var;
                    n0 n0Var = new n0(2, cVar);
                    cVar.i = n0Var;
                    cVar.f = n0Var;
                    cVar.m = a0.a;
                    cVar.n = null;
                    cVar.o = false;
                    cVar.p = null;
                    cVar.q = null;
                    cVar.r = new ArrayList();
                    cVar.s = new ArrayList();
                    cVar.t = null;
                    cVar.u = new ArrayList();
                    cVar.v = new m0(3, cVar);
                    cVar.w = true;
                    cVar.x = false;
                    while (!cVar.l) {
                        if (cVar.f.a != 7) {
                            t0 t0Var = cVar.c;
                            i0 i0Var = t0Var.k;
                            while (!t0Var.f) {
                                t0Var.d.c(t0Var, t0Var.a);
                            }
                            boolean zD = i0Var.d.d();
                            r0 r0Var = i0Var;
                            if (!zD) {
                                t0Var.f = false;
                                r0Var = t0Var.e;
                            }
                            cVar.f = r0Var;
                            cVar.H(r0Var);
                            r0Var.f();
                        } else if (arrayList.isEmpty()) {
                            cVar.l = true;
                        } else {
                            cVar.E();
                        }
                    }
                    if (cVar.b != null) {
                        com.github.catvod.spider.merge.js.n.a aVar2 = cVar.k;
                        if (aVar2 != null) {
                            int[] iArr = aVar2.a;
                            int length = iArr.length;
                            int i = aVar2.b;
                            if (length != i) {
                                aVar2.a = i == 0 ? com.github.catvod.spider.merge.js.n.a.c : Arrays.copyOf(iArr, i);
                            }
                        }
                        cVar.b.close();
                        cVar.b = null;
                        cVar.k = null;
                        cVar.c = null;
                        arrayList.clear();
                        arrayList.trimToSize();
                    }
                    return cVar.d;
                }

                public static com.github.catvod.spider.merge.js.q.e h(String str, Iterable iterable) {
                    c(str);
                    p pVarJ = v.j(str);
                    final com.github.catvod.spider.merge.js.q.e eVar = new com.github.catvod.spider.merge.js.q.e();
                    HashSet hashSet = new HashSet();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        com.github.catvod.spider.merge.js.o.p pVar = (com.github.catvod.spider.merge.js.o.p) it.next();
                        e(pVar);
                        pVarJ.e();
                        byte b = 1;
                        i(pVar, com.github.catvod.spider.merge.js.o.p.class).filter(new com.github.catvod.spider.merge.js.q.f(pVarJ, pVar, b)).filter(new k(hashSet, b)).forEach(new Consumer() { // from class: com.github.catvod.spider.merge.js.q.w
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) {
                                eVar.add((com.github.catvod.spider.merge.js.o.p) obj);
                            }
                        });
                    }
                    return eVar;
                }

                public static Stream i(w wVar, Class cls) {
                    return StreamSupport.stream(Spliterators.spliteratorUnknownSize(new x(wVar, cls), 273), false);
                }

                public static void j(u uVar, w wVar) {
                    w wVarO = wVar.o();
                    char c = 0;
                    int i = 0;
                    while (true) {
                        if (c == 0) {
                            com.github.catvod.spider.merge.js.o.p pVar = wVar.a;
                            w wVarO2 = wVar.o();
                            int iB = pVar != null ? wVar.B() : 0;
                            uVar.a(wVar, i);
                            if (pVar != null && wVar.a != pVar) {
                                wVar = iB < pVar.e.size() ? pVar.e(iB) : null;
                                w wVar2 = i == 0 ? wVarO : wVarO2;
                                if (wVar == null || wVar == wVar2) {
                                    if (i == 0) {
                                        return;
                                    }
                                    if (wVarO2 == null || wVarO2.a != pVar) {
                                        i--;
                                        c = 2;
                                        wVar = pVar;
                                    } else {
                                        wVar = wVarO2;
                                    }
                                }
                            }
                            c = 1;
                        } else {
                            if (c != 1 || wVar.f() <= 0) {
                                uVar.b(wVar, i);
                                w wVarO3 = wVar.o();
                                if (i == 0) {
                                    if (wVarO3 == null || wVarO3 == wVarO) {
                                        return;
                                    }
                                } else if (wVarO3 == null) {
                                    wVar = wVar.a;
                                    i--;
                                    c = 2;
                                }
                                wVar = wVarO3;
                            } else {
                                wVar = wVar.e(0);
                                i++;
                            }
                            c = 0;
                        }
                    }
                }

                /* JADX WARN: Code duplicated, block: B:68:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                public static void k(File file, File file2) throws IOException {
                    String str = file2.getCanonicalPath() + File.separator;
                    ZipFile zipFile = new ZipFile(file.getAbsolutePath());
                    try {
                        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                        while (enumerationEntries.hasMoreElements()) {
                            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                            File file3 = new File(file2, zipEntryNextElement.getName());
                            if (!file3.getCanonicalPath().startsWith(str)) {
                                throw new IOException("解壓路徑超出目錄：" + zipEntryNextElement.getName());
                            }
                            File parentFile = zipEntryNextElement.isDirectory() ? file3 : file3.getParentFile();
                            if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
                                throw new IOException("無法建立目錄：" + parentFile);
                            }
                            if (!zipEntryNextElement.isDirectory()) {
                                InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                                    try {
                                        byte[] bArr = new byte[8192];
                                        while (true) {
                                            int i = inputStream.read(bArr);
                                            if (i == -1) {
                                                break;
                                            } else {
                                                fileOutputStream.write(bArr, 0, i);
                                            }
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Throwable th) {
                                                    th.addSuppressed(th);
                                                }
                                            }
                                            throw th;
                                        }
                                        fileOutputStream.close();
                                        inputStream.close();
                                    } catch (Throwable th2) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Throwable th3) {
                                            th2.addSuppressed(th3);
                                        }
                                        throw th2;
                                    }
                                } catch (Throwable th4) {
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    throw th4;
                                }
                            }
                        }
                        zipFile.close();
                    } catch (Throwable th5) {
                        try {
                            zipFile.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                }
            }
