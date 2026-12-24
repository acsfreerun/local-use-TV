            package com.github.catvod.spider.merge.FM.p014n;

            import com.github.catvod.spider.merge.FM.p002b.J;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class d implements Runnable {
                public static final /* synthetic */ d b = new d(0);
                public static final /* synthetic */ d c = new d(1);
                public final /* synthetic */ int a;

                public /* synthetic */ d(int i) {
                    this.a = i;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            J.p().k();
                            break;
                        default:
                            new Thread(h.c).start();
                            break;
                    }
                }
            }
