            package com.github.catvod.spider.merge.FM.p015o;

            import android.os.SystemClock;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.Init;
            import com.github.catvod.spider.merge.FM.p002b.RunnableC0194g;
            import com.github.catvod.spider.merge.FM.p002b.r;
            import com.github.catvod.spider.merge.FM.p002b.s;
            import com.github.catvod.spider.merge.FM.p013m.c;
            import java.io.PipedInputStream;
            import java.io.PipedOutputStream;
            import java.util.HashMap;
            import java.util.Locale;
            import java.util.Map;
            import java.util.concurrent.BlockingQueue;
            import java.util.concurrent.ExecutorService;
            import java.util.concurrent.Executors;
            import java.util.concurrent.LinkedBlockingQueue;
            import java.util.concurrent.TimeUnit;
            import java.util.concurrent.locks.ReentrantLock;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import okhttp3.Response;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class h {
                private final Map<String, String> b;
                private final ExecutorService c;
                private final String d;
                private final int f;
                private final int g;
                private final int h;
                private boolean m;
                private long i = -1;
                private long j = -1;
                private long k = -1;
                private long l = -1;
                private final ReentrantLock e = new ReentrantLock();
                private final BlockingQueue<g> a = new LinkedBlockingQueue();

                public h(String str, Map<String, String> map, int i, int i2) {
                    this.d = str;
                    this.b = map;
                    this.g = i;
                    this.c = Executors.newFixedThreadPool(i);
                    this.h = i2;
                    this.f = (int) Math.ceil(73400320 / i2);
                }

                public static void a(h hVar, PipedOutputStream pipedOutputStream) {
                    hVar.getClass();
                    while (true) {
                        try {
                            try {
                                try {
                                    byte[] bArrE = hVar.e();
                                    if (bArrE == null || bArrE.length == 0) {
                                        break;
                                        break;
                                    }
                                    pipedOutputStream.write(bArrE);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    hVar.m = false;
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                                return;
                            }
                        } catch (Throwable th) {
                            try {
                                hVar.m = false;
                                pipedOutputStream.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                            throw th;
                        }
                    }
                    hVar.m = false;
                    pipedOutputStream.close();
                }

                /* JADX WARN: Code duplicated, block: B:10:0x0022  */
                /* JADX WARN: Code duplicated, block: B:13:0x002a  */
                /* JADX WARN: Code duplicated, block: B:18:0x0040 A[LOOP:1: B:18:0x0040->B:22:0x0059, LOOP_START] */
                /* JADX WARN: Code duplicated, block: B:28:0x0078 A[Catch: Exception -> 0x0102, TryCatch #0 {Exception -> 0x0102, blocks: (B:25:0x0061, B:26:0x0070, B:28:0x0078, B:30:0x008e, B:32:0x00bd, B:31:0x00b1, B:33:0x00c4, B:37:0x00d8, B:39:0x00de, B:40:0x00eb, B:41:0x0101), top: B:45:0x0061 }] */
                /* JADX WARN: Code duplicated, block: B:30:0x008e A[Catch: Exception -> 0x0102, TryCatch #0 {Exception -> 0x0102, blocks: (B:25:0x0061, B:26:0x0070, B:28:0x0078, B:30:0x008e, B:32:0x00bd, B:31:0x00b1, B:33:0x00c4, B:37:0x00d8, B:39:0x00de, B:40:0x00eb, B:41:0x0101), top: B:45:0x0061 }] */
                /* JADX WARN: Code duplicated, block: B:31:0x00b1 A[Catch: Exception -> 0x0102, TryCatch #0 {Exception -> 0x0102, blocks: (B:25:0x0061, B:26:0x0070, B:28:0x0078, B:30:0x008e, B:32:0x00bd, B:31:0x00b1, B:33:0x00c4, B:37:0x00d8, B:39:0x00de, B:40:0x00eb, B:41:0x0101), top: B:45:0x0061 }] */
                /* JADX WARN: Code duplicated, block: B:45:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:49:0x010d A[SYNTHETIC] */
                public static void b(h hVar, int i) {
                    String key;
                    String value;
                    long j;
                    while (hVar.m && !Thread.interrupted()) {
                        g gVar = null;
                        hVar.e.lock();
                        long j2 = hVar.l;
                        long j3 = ((long) i) + j2;
                        hVar.l = j3;
                        long j4 = hVar.j;
                        if (j2 <= j4) {
                            j = j3 - 1;
                            if (j <= j4) {
                                j4 = j;
                            }
                            gVar = new g(j2, j4);
                            hVar.a.add(gVar);
                        }
                        g gVar2 = gVar;
                        hVar.e.unlock();
                        if (gVar2 == null) {
                            return;
                        }
                        while (hVar.m && gVar2.a - hVar.k >= ((long) hVar.h) * ((long) hVar.f)) {
                            SystemClock.sleep(1000L);
                        }
                        while (hVar.m) {
                            try {
                                HashMap map = new HashMap();
                                for (Map.Entry<String, String> entry : hVar.b.entrySet()) {
                                    if (entry.getKey().equalsIgnoreCase("Range")) {
                                        key = "Range";
                                        value = String.format(Locale.getDefault(), "bytes=%d-%d", Long.valueOf(gVar2.a), Long.valueOf(gVar2.b));
                                    } else {
                                        key = entry.getKey();
                                        value = entry.getValue();
                                    }
                                    map.put(key, value);
                                }
                                Response responseE = c.e(hVar.d(), map);
                                int iCode = responseE.code();
                                if (iCode >= 200 || iCode >= 300) {
                                    throw new Exception("response code: " + iCode);
                                }
                                if (responseE.body() == null) {
                                    break;
                                }
                                gVar2.d(responseE.body().bytes());
                                break;
                                while (hVar.m) {
                                    g gVar3 = null;
                                    hVar.e.lock();
                                    long j5 = hVar.l;
                                    long j6 = ((long) i) + j5;
                                    hVar.l = j6;
                                    long j7 = hVar.j;
                                    if (j5 <= j7) {
                                        j = j6 - 1;
                                        if (j <= j7) {
                                            j7 = j;
                                        }
                                        gVar3 = new g(j5, j7);
                                        hVar.a.add(gVar3);
                                    }
                                    g gVar4 = gVar3;
                                    hVar.e.unlock();
                                    if (gVar4 == null) {
                                        return;
                                    }
                                    while (hVar.m) {
                                        SystemClock.sleep(1000L);
                                    }
                                    while (hVar.m) {
                                        HashMap map2 = new HashMap();
                                        while (r7.hasNext()) {
                                            if (entry.getKey().equalsIgnoreCase("Range")) {
                                                key = "Range";
                                                value = String.format(Locale.getDefault(), "bytes=%d-%d", Long.valueOf(gVar4.a), Long.valueOf(gVar4.b));
                                            } else {
                                                key = entry.getKey();
                                                value = entry.getValue();
                                            }
                                            map2.put(key, value);
                                        }
                                        Response responseE2 = c.e(hVar.d(), map2);
                                        int iCode2 = responseE2.code();
                                        if (iCode2 >= 200) {
                                        }
                                        throw new Exception("response code: " + iCode2);
                                    }
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                                SystemClock.sleep(1000L);
                            }
                            return;
                        }
                    }
                }

                private String d() {
                    return this.d.contains("/proxy?") ? c.n(this.d, null) : this.d;
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [java.util.concurrent.BlockingQueue<com.github.catvod.spider.merge.FM.o.g>, java.util.concurrent.LinkedBlockingQueue] */
                private byte[] e() throws Exception {
                    if (this.k > this.j) {
                        this.m = false;
                        return null;
                    }
                    g gVar = (g) this.a.poll(10L, TimeUnit.SECONDS);
                    if (gVar == null) {
                        this.m = false;
                        throw new Exception("read timeout");
                    }
                    while (this.m) {
                        byte[] bArrC = gVar.c();
                        if (bArrC != null) {
                            this.k += (long) bArrC.length;
                            return bArrC;
                        }
                        SystemClock.sleep(100L);
                    }
                    return null;
                }

                public final void c() {
                    this.m = false;
                    this.c.shutdownNow();
                }

                public final Object[] f() throws Exception {
                    int i;
                    if (!this.b.containsKey("Range")) {
                        this.b.put("Range", "bytes=0-");
                    }
                    Matcher matcher = Pattern.compile("bytes=(\\d+)-(\\d+)?").matcher(this.b.get("Range"));
                    if (!matcher.find()) {
                        throw new Exception("invalid Range: " + this.b.get("Range"));
                    }
                    this.i = Long.parseLong(matcher.group(1));
                    if (matcher.group(2) != null) {
                        this.j = Long.parseLong(matcher.group(2));
                    }
                    long j = this.i;
                    this.l = j;
                    this.k = j;
                    Response responseE = c.e(d(), this.b);
                    if (responseE.body() != null) {
                        responseE.body().close();
                    }
                    int iCode = responseE.code();
                    if (iCode < 200 || iCode >= 300) {
                        throw new Exception("response code: " + iCode);
                    }
                    SpiderDebug.log("video-start: : responseCode" + iCode);
                    SpiderDebug.log("video-start: headers: " + responseE.headers());
                    String str = responseE.headers().get("Content-Length");
                    if (str == null) {
                        throw new Exception("missing response header: Content-Length");
                    }
                    Long.parseLong(str);
                    if (this.j <= 0) {
                        String str2 = responseE.headers().get("Content-Range");
                        if (str2 == null) {
                            throw new Exception("missing response header: Content-Range");
                        }
                        Matcher matcherA = s.a(new byte[]{96, 61, 58, -15, 11, -120, 110, 66}, new byte[]{78, 23, 21, -39, 87, -20, 69, 107}, str2);
                        if (!matcherA.find()) {
                            throw new Exception(r.b(new byte[]{-106, -21, -34, -21, 2, 10, -15, -50, -97, -58, -57, -28, 26, 6, -5, -102, -46, -41, -55, -28, 9, 6, -11, -44, -33}, new byte[]{-1, -123, -88, -118, 110, 99, -107, -18}, new StringBuilder(), str2));
                        }
                        this.j = Long.parseLong(matcherA.group(1)) - 1;
                    }
                    final int i2 = this.h;
                    int i3 = this.g;
                    long j2 = this.i;
                    if (j2 == 0 || this.j - j2 <= 1048576) {
                        i3 = 3;
                        i = 66560;
                    } else {
                        i = i2;
                    }
                    long j3 = (((this.j - j2) + 1) / ((long) i3)) + 1;
                    if (i > j3) {
                        i2 = (int) j3;
                    }
                    this.m = true;
                    for (int i4 = 0; i4 < i3; i4++) {
                        this.c.execute(new Runnable() { // from class: com.github.catvod.spider.merge.FM.o.f
                            @Override // java.lang.Runnable
                            public final void run() {
                                h.b(this.a, i2);
                            }
                        });
                    }
                    PipedInputStream pipedInputStream = new PipedInputStream();
                    Init.execute(new RunnableC0194g(this, new PipedOutputStream(pipedInputStream), 1));
                    return new Object[]{206, "application/oct-stream", pipedInputStream, this.b};
                }
            }
