            package com.github.catvod.spider.merge.FM.p014n;

            import com.github.catvod.spider.Init;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class e implements Runnable {
                public static final /* synthetic */ e b = new e(0);
                public static final /* synthetic */ e c = new e(1);
                public final /* synthetic */ int a;

                public /* synthetic */ e(int i) {
                    this.a = i;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            Init.run(f.c);
                            break;
                        default:
                            new Thread(h.d).start();
                            break;
                    }
                }
            }
