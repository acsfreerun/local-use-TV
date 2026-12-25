            package com.github.catvod.spider.merge.A;

            import com.github.catvod.spider.QuarkPan;
            import java.io.PrintStream;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class aa implements Runnable {
                public static final /* synthetic */ aa a = new aa();

                private /* synthetic */ aa() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String strJ;
                    com.github.catvod.spider.merge.p027b.w wVarE = com.github.catvod.spider.merge.p027b.w.e();
                    if (wVarE == null || (strJ = wVarE.j()) == null || strJ.isEmpty()) {
                        return;
                    }
                    try {
                        QuarkPan.checkquarkcookie();
                        QuarkPan.checktime();
                    } catch (Throwable th) {
                        PrintStream printStream = System.out;
                        StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("捕获到异常: ");
                        sbA.append(th.getMessage());
                        printStream.println(sbA.toString());
                    }
                }
            }
