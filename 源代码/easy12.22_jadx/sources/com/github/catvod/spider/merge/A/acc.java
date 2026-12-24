            package com.github.catvod.spider.merge.A;

            import java.io.PrintStream;
            import java.text.ParseException;
            import java.text.SimpleDateFormat;
            import java.util.Date;
            import java.util.Random;
            import java.util.TimeZone;
            
            /* JADX INFO: loaded from: classes.dex */
            public class acc implements Runnable {
                public static final /* synthetic */ acc a = new acc();

                private /* synthetic */ acc() {
                }

                private void a() {
                    try {
                        com.github.catvod.spider.merge.p038m.k.b("bdtime", new SimpleDateFormat("yyyyMMdd").format(new Date()));
                    } catch (Throwable unused) {
                    }
                }

                private long getDaysBetween(String str, String str2) {
                    try {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
                        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
                        return (simpleDateFormat.parse(str2).getTime() - simpleDateFormat.parse(str).getTime()) / 86400000;
                    } catch (ParseException e) {
                        return 0L;
                    }
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        String strJ = com.github.catvod.spider.merge.p027b.j.f().j();
                        if (strJ == null || strJ.isEmpty()) {
                            return;
                        }
                        String strA = com.github.catvod.spider.merge.p038m.k.a(com.github.catvod.spider.merge.p038m.k.d("bdtime"));
                        if (!strA.trim().isEmpty()) {
                            int daysBetween = (int) getDaysBetween(strA, new SimpleDateFormat("yyyyMMdd").format(new Date()));
                            if (daysBetween >= 3 && daysBetween >= new Random().nextInt(5) + 3) {
                            }
                            return;
                        }
                        com.github.catvod.spider.merge.p027b.j.processShare(com.github.catvod.spider.merge.p027b.j.f());
                        a();
                    } catch (Throwable th) {
                        PrintStream printStream = System.out;
                        StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("processShare异常: ");
                        sbA.append(th.getMessage());
                        printStream.println(sbA.toString());
                    }
                }
            }
