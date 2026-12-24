            package com.github.catvod.spider.merge.FM.p012l;

            import com.github.catvod.debug.MainActivity;
            import com.github.catvod.spider.Bili;
            import com.github.catvod.spider.Config;
            import com.github.catvod.spider.Market;
            import com.github.catvod.spider.merge.FM.p015o.j;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class g implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ Object b;

                public /* synthetic */ g(Object obj, int i) {
                    this.a = i;
                    this.b = obj;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            ((MainActivity) this.b).l();
                            break;
                        case 1:
                            Bili.b((Bili) this.b);
                            break;
                        case 2:
                            Config.a((Config) this.b);
                            break;
                        case 3:
                            Market.b((Market) this.b);
                            break;
                        default:
                            j.a((String) this.b);
                            break;
                    }
                }
            }
