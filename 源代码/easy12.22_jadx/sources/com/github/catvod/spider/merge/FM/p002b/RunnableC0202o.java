            package com.github.catvod.spider.merge.FM.p002b;

            import com.github.catvod.spider.Init;
            import com.github.catvod.spider.merge.FM.p004d.d;
            import com.github.catvod.spider.merge.FM.p013m.c;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.b.o, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class RunnableC0202o implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ u b;

                public /* synthetic */ RunnableC0202o(u uVar, int i) {
                    this.a = i;
                    this.b = uVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            u.b(this.b);
                            break;
                        default:
                            u uVar = this.b;
                            uVar.getClass();
                            String strN = c.n("https://passport.aliyundrive.com/newlogin/qrcode/generate.do?appName=aliyun_drive&fromSite=52&appName=aliyun_drive&appEntrance=web&isMobile=false&lang=zh_CN&returnUrl=&bizParams=&_bx-v=2.2.3", null);
                            Init.run(new RunnableC0197j(uVar, strN, d.g(strN).b().c(), 0));
                            break;
                    }
                }
            }
