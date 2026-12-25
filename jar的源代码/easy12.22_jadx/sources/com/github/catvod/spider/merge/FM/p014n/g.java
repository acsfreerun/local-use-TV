            package com.github.catvod.spider.merge.FM.p014n;

            import com.github.catvod.spider.Bili;
            import com.github.catvod.spider.merge.FM.p002b.Q;
            import com.github.catvod.spider.merge.FM.p002b.u;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class g implements Runnable {
                public static final /* synthetic */ g b = new g(0);
                public static final /* synthetic */ g c = new g(1);
                public static final /* synthetic */ g d = new g(2);
                public final /* synthetic */ int a;

                public /* synthetic */ g(int i) {
                    this.a = i;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            Q.q().m();
                            break;
                        case 1:
                            try {
                                Bili.get().getQRCode();
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        default:
                            try {
                                u.p().K();
                            } catch (Exception e2) {
                                e2.printStackTrace();
                                return;
                            }
                            break;
                    }
                }
            }
