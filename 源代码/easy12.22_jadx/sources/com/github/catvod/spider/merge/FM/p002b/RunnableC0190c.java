            package com.github.catvod.spider.merge.FM.p002b;

            import com.github.catvod.debug.MainActivity;
            import com.github.catvod.spider.Init;
            import com.github.catvod.spider.Market;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.b.c, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class RunnableC0190c implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ Object b;

                public /* synthetic */ RunnableC0190c(Object obj, int i) {
                    this.a = i;
                    this.b = obj;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            u.k((u) this.b);
                            break;
                        case 1:
                            ((J) this.b).o();
                            break;
                        case 2:
                            ((MainActivity) this.b).k();
                            break;
                        default:
                            Market market = (Market) this.b;
                            market.getClass();
                            Init.run(new RunnableC0188a(market, 4));
                            break;
                    }
                }
            }
