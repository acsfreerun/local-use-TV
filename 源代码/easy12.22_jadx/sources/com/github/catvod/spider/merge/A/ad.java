            package com.github.catvod.spider.merge.A;

            import com.github.catvod.spider.XunleiPan;
            import com.github.catvod.spider.merge.p027b.X;
            import java.io.PrintStream;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class ad implements Runnable {
                public static final /* synthetic */ ad d = new ad();

                @Override // java.lang.Runnable
                public final void run() {
                    String strL;
                    try {
                        X xM = X.m();
                        if (xM == null || (strL = xM.l()) == null || strL.isEmpty()) {
                            System.out.println("X.m() 或 l() 返回空值，跳过 checktime");
                        } else {
                            xM.P();
                            XunleiPan.checktime();
                        }
                    } catch (Throwable th) {
                        PrintStream printStream = System.out;
                        StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("捕获到异常: ");
                        sbA.append(th.getMessage());
                        printStream.println(sbA.toString());
                    }
                }
            }
