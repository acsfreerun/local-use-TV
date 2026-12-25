            package com.github.catvod.spider.merge.p038m;

            import android.os.SystemClock;
            import com.github.catvod.spider.Init;
            import com.github.catvod.spider.merge.p027b.d;
            import com.github.catvod.spider.merge.p027b.w;
            import com.github.catvod.spider.merge.p036k.b;
            import com.github.catvod.spider.merge.p038m.C0301f;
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
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.m.f, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0301f {
                private final Map<String, String> b;
                private final ExecutorService c;
                private final String d;
                private final int f;
                private final int g;
                private int h;
                private boolean m;
                private boolean n;
                private long i = -1;
                private long j = -1;
                private long k = -1;
                private long l = -1;
                private final ReentrantLock e = new ReentrantLock();
                private final BlockingQueue<a> a = new LinkedBlockingQueue();

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.m.f$a */
                private static class a {
                    private final long a;
                    private final long b;
                    private byte[] c;

                    public a(long j, long j2) {
                        this.a = j;
                        this.b = j2;
                    }

                    public final byte[] c() {
                        return this.c;
                    }

                    public final void d(byte[] bArr) {
                        this.c = bArr;
                    }
                }

                public C0301f(String str, Map<String, String> map, int i, int i2) {
                    this.d = str;
                    this.b = map;
                    this.g = i;
                    this.c = Executors.newFixedThreadPool(i);
                    this.h = i2;
                    this.f = (int) Math.ceil(73400320 / i2);
                }

                /* JADX WARN: Code duplicated, block: B:10:0x0022  */
                /* JADX WARN: Code duplicated, block: B:13:0x002a  */
                /* JADX WARN: Code duplicated, block: B:18:0x003f A[LOOP:1: B:18:0x003f->B:22:0x0058, LOOP_START] */
                /* JADX WARN: Code duplicated, block: B:28:0x0075 A[Catch: Exception -> 0x00fb, TryCatch #0 {Exception -> 0x00fb, blocks: (B:25:0x0060, B:26:0x006f, B:28:0x0075, B:30:0x0087, B:31:0x00ad, B:32:0x00bd, B:36:0x00d1, B:38:0x00d7, B:39:0x00e4, B:40:0x00fa), top: B:44:0x0060 }] */
                /* JADX WARN: Code duplicated, block: B:44:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:48:0x0104 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:60:0x00ad A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:61:0x0087 A[SYNTHETIC] */
                public static void a(C0301f c0301f) {
                    long j;
                    while (c0301f.m && !Thread.interrupted()) {
                        a aVar = null;
                        c0301f.e.lock();
                        long j2 = c0301f.l;
                        long j3 = ((long) c0301f.h) + j2;
                        c0301f.l = j3;
                        long j4 = c0301f.j;
                        if (j2 <= j4) {
                            j = j3 - 1;
                            if (j <= j4) {
                                j4 = j;
                            }
                            aVar = new a(j2, j4);
                            c0301f.a.add(aVar);
                        }
                        c0301f.e.unlock();
                        if (aVar == null) {
                            return;
                        }
                        while (c0301f.m && aVar.a - c0301f.k >= ((long) c0301f.h) * ((long) c0301f.f)) {
                            SystemClock.sleep(1000L);
                        }
                        while (c0301f.m) {
                            try {
                                HashMap map = new HashMap();
                                for (Map.Entry<String, String> entry : c0301f.b.entrySet()) {
                                    if (entry.getKey().equalsIgnoreCase("Range")) {
                                        map.put("Range", String.format(Locale.getDefault(), "bytes=%d-%d", Long.valueOf(aVar.a), Long.valueOf(aVar.b)));
                                    } else {
                                        map.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                Response responseD = b.d(c0301f.c(), map);
                                int iCode = responseD.code();
                                if (iCode >= 200 || iCode >= 300) {
                                    throw new Exception("response code: " + iCode);
                                }
                                if (responseD.body() == null) {
                                    break;
                                }
                                aVar.d(responseD.body().bytes());
                                break;
                                while (c0301f.m) {
                                    a aVar2 = null;
                                    c0301f.e.lock();
                                    long j5 = c0301f.l;
                                    long j6 = ((long) c0301f.h) + j5;
                                    c0301f.l = j6;
                                    long j7 = c0301f.j;
                                    if (j5 <= j7) {
                                        j = j6 - 1;
                                        if (j <= j7) {
                                            j7 = j;
                                        }
                                        aVar2 = new a(j5, j7);
                                        c0301f.a.add(aVar2);
                                    }
                                    c0301f.e.unlock();
                                    if (aVar2 == null) {
                                        return;
                                    }
                                    while (c0301f.m) {
                                        SystemClock.sleep(1000L);
                                    }
                                    while (c0301f.m) {
                                        HashMap map2 = new HashMap();
                                        while (r6.hasNext()) {
                                            if (entry.getKey().equalsIgnoreCase("Range")) {
                                                map2.put("Range", String.format(Locale.getDefault(), "bytes=%d-%d", Long.valueOf(aVar2.a), Long.valueOf(aVar2.b)));
                                            } else {
                                                map2.put(entry.getKey(), entry.getValue());
                                            }
                                        }
                                        Response responseD2 = b.d(c0301f.c(), map2);
                                        int iCode2 = responseD2.code();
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

                public static void b(C0301f c0301f, PipedOutputStream pipedOutputStream) {
                    byte[] bArrF;
                    c0301f.getClass();
                    while (true) {
                        try {
                            try {
                                try {
                                    if (w.u) {
                                        bArrF = c0301f.f();
                                    } else {
                                        bArrF = w.v ? c0301f.g() : c0301f.d();
                                    }
                                    if (bArrF == null || bArrF.length == 0) {
                                        break;
                                        break;
                                    }
                                    pipedOutputStream.write(bArrF);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    c0301f.m = false;
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                                return;
                            }
                        } catch (Throwable th) {
                            try {
                                c0301f.m = false;
                                pipedOutputStream.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                            throw th;
                        }
                    }
                    c0301f.m = false;
                    pipedOutputStream.close();
                }

                private String c() {
                    return this.d.contains("/proxy?") ? b.l(this.d, null) : this.d;
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [java.util.concurrent.BlockingQueue<com.github.catvod.spider.merge.m.f$a>, java.util.concurrent.LinkedBlockingQueue] */
                private byte[] d() throws Exception {
                    if (this.k > this.j) {
                        this.m = false;
                        return null;
                    }
                    a aVar = (a) this.a.poll(10L, TimeUnit.SECONDS);
                    if (aVar == null) {
                        this.m = false;
                        throw new Exception("read timeout");
                    }
                    while (this.m) {
                        byte[] bArrC = aVar.c();
                        if (bArrC != null) {
                            this.k += (long) bArrC.length;
                            return bArrC;
                        }
                        SystemClock.sleep(100L);
                    }
                    return null;
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [java.util.concurrent.BlockingQueue<com.github.catvod.spider.merge.m.f$a>, java.util.concurrent.LinkedBlockingQueue] */
                private byte[] f() throws Exception {
                    if (this.k > this.j) {
                        this.m = false;
                        return null;
                    }
                    a aVar = (a) this.a.poll(10L, TimeUnit.SECONDS);
                    if (aVar == null) {
                        this.m = false;
                        throw new Exception("read timeout");
                    }
                    while (this.m) {
                        byte[] bArrC = aVar.c();
                        if (bArrC != null) {
                            if (!this.n) {
                                this.n = true;
                                if (bArrC.length <= 8) {
                                    bArrC = null;
                                } else {
                                    int length = bArrC.length - 8;
                                    byte[] bArr = new byte[length];
                                    System.arraycopy(bArrC, 8, bArr, 0, length);
                                    bArrC = bArr;
                                }
                            }
                            this.k += (long) bArrC.length;
                            return bArrC;
                        }
                        SystemClock.sleep(100L);
                    }
                    return null;
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [java.util.concurrent.BlockingQueue<com.github.catvod.spider.merge.m.f$a>, java.util.concurrent.LinkedBlockingQueue] */
                private byte[] g() throws Exception {
                    if (this.k > this.j) {
                        this.m = false;
                        return null;
                    }
                    a aVar = (a) this.a.poll(10L, TimeUnit.SECONDS);
                    if (aVar == null) {
                        this.m = false;
                        throw new Exception("read timeout");
                    }
                    while (this.m) {
                        byte[] bArrC = aVar.c();
                        if (bArrC != null) {
                            if (!this.n) {
                                this.n = true;
                                if (bArrC.length <= 3) {
                                    bArrC = null;
                                } else {
                                    int length = bArrC.length - 3;
                                    byte[] bArr = new byte[length];
                                    System.arraycopy(bArrC, 3, bArr, 0, length);
                                    bArrC = bArr;
                                }
                            }
                            this.k += (long) bArrC.length;
                            return bArrC;
                        }
                        SystemClock.sleep(100L);
                    }
                    return null;
                }

                public final Object[] e() throws Exception {
                    int i;
                    if (this.b.containsKey("Range")) {
                        i = 206;
                    } else {
                        this.b.put("Range", "bytes=0-");
                        i = 200;
                    }
                    Matcher matcher = Pattern.compile("bytes=(\\d+)-(\\d+)?").matcher(this.b.get("Range"));
                    if (!matcher.find()) {
                        StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("invalid Range: ");
                        sbA.append(this.b.get("Range"));
                        throw new Exception(sbA.toString());
                    }
                    final int i2 = 1;
                    this.i = Long.parseLong(matcher.group(1));
                    if (matcher.group(2) != null) {
                        this.j = Long.parseLong(matcher.group(2));
                    }
                    long j = this.i;
                    this.l = j;
                    this.k = j;
                    Response responseD = b.d(c(), this.b);
                    if (responseD.body() != null) {
                        responseD.body().close();
                    }
                    int iCode = responseD.code();
                    if (iCode < 200 || iCode >= 300) {
                        throw new Exception("response code: " + iCode);
                    }
                    String str = responseD.headers().get("Content-Length");
                    if (str == null) {
                        throw new Exception("missing response header: Content-Length");
                    }
                    Long.parseLong(str);
                    if (this.j <= 0) {
                        String str2 = responseD.headers().get("Content-Range");
                        if (str2 == null) {
                            throw new Exception("missing response header: Content-Range");
                        }
                        Matcher matcher2 = Pattern.compile(".*/(\\d+)").matcher(str2);
                        if (!matcher2.find()) {
                            throw new Exception(com.github.catvod.spider.merge.A.b.a("invalid `Content-Range`: ", str2));
                        }
                        this.j = Long.parseLong(matcher2.group(1)) - 1;
                    }
                    long j2 = (((this.j - this.i) + 1) / ((long) this.g)) + 1;
                    if (this.h > j2) {
                        this.h = (int) j2;
                    }
                    this.m = true;
                    for (int i3 = 0; i3 < this.g; i3++) {
                        this.c.execute(new d(this, 2));
                    }
                    PipedInputStream pipedInputStream = new PipedInputStream();
                    final PipedOutputStream pipedOutputStream = new PipedOutputStream(pipedInputStream);
                    Init.execute(new Runnable() { // from class: com.github.catvod.spider.merge.b.o
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i2) {
                                case 0:
                                    ((w) this).d((String) pipedOutputStream, true);
                                    break;
                                default:
                                    C0301f.b((C0301f) this, (PipedOutputStream) pipedOutputStream);
                                    break;
                            }
                        }
                    });
                    return new Object[]{Integer.valueOf(i), "application/oct-stream", pipedInputStream, this.b};
                }
            }
