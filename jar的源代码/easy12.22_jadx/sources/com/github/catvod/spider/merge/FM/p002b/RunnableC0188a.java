            package com.github.catvod.spider.merge.FM.p002b;

            import com.github.catvod.debug.MainActivity;
            import com.github.catvod.spider.Market;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.b.a, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class RunnableC0188a implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ Object b;

                public /* synthetic */ RunnableC0188a(Object obj, int i) {
                    this.a = i;
                    this.b = obj;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            u.b((u) this.b);
                            break;
                        case 1:
                            ((C) this.b).i();
                            break;
                        case 2:
                            ((Q) this.b).K();
                            break;
                        case 3:
                            ((MainActivity) this.b).j();
                            break;
                        default:
                            Market.c((Market) this.b);
                            break;
                    }
                }
            }
