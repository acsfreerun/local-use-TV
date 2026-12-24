            package com.github.catvod.spider.merge.FM.p014n;

            import com.github.catvod.spider.merge.FM.p002b.x;
            import com.github.catvod.spider.merge.FM.p015o.z;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class f implements Runnable {
                public static final /* synthetic */ f b = new f(0);
                public static final /* synthetic */ f c = new f(1);
                public final /* synthetic */ int a;

                public /* synthetic */ f(int i) {
                    this.a = i;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            x.e().getClass();
                            z.m11b(".baidu");
                            break;
                        default:
                            new Thread(g.d).start();
                            break;
                    }
                }
            }
