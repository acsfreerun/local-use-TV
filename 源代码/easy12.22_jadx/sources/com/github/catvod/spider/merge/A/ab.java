            package com.github.catvod.spider.merge.A;

            import com.github.catvod.spider.UCPan;
            import com.github.catvod.spider.merge.p027b.B;
            import java.io.PrintStream;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class ab implements Runnable {
                public static final /* synthetic */ ab b = new ab();

                @Override // java.lang.Runnable
                public final void run() {
                    String strM12j;
                    B bC = B.c();
                    if (bC == null || (strM12j = bC.m12j()) == null || strM12j.isEmpty()) {
                        return;
                    }
                    try {
                        UCPan.checkuccookie();
                        UCPan.checktime();
                    } catch (Throwable th) {
                        PrintStream printStream = System.out;
                        StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("捕获到异常: ");
                        sbA.append(th.getMessage());
                        printStream.println(sbA.toString());
                    }
                }
            }
