            package com.github.catvod.spider.merge.A;

            import java.io.PrintStream;
            import java.text.SimpleDateFormat;
            import java.util.Date;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class ac implements Runnable {
                public static final /* synthetic */ ac a = new ac();

                private /* synthetic */ ac() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        String strA = com.github.catvod.spider.merge.p038m.k.a(com.github.catvod.spider.merge.p038m.k.d("bdtime"));
                        if (!strA.trim().isEmpty()) {
                            if (Integer.parseInt(strA) >= Integer.parseInt(new SimpleDateFormat("yyyyMMdd").format(new Date()))) {
                                return;
                            }
                        }
                        com.github.catvod.spider.merge.p027b.j.processShare(com.github.catvod.spider.merge.p027b.j.f());
                    } catch (Throwable th) {
                        PrintStream printStream = System.out;
                        StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("processShare异常: ");
                        sbA.append(th.getMessage());
                        printStream.println(sbA.toString());
                    }
                }
            }
