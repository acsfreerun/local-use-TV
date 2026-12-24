            package com.github.catvod.spider.merge.FM.p002b;

            import com.github.catvod.debug.MainActivity;
            import com.github.catvod.spider.JSDemo;
            import com.github.catvod.spider.merge.FM.p015o.y;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.b.q, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class RunnableC0204q implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ Object b;

                public /* synthetic */ RunnableC0204q(Object obj, int i) {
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
                            ((MainActivity) this.b).i();
                            break;
                        case 2:
                            JSDemo.b((JSDemo) this.b);
                            break;
                        default:
                            y.e((y) this.b);
                            break;
                    }
                }
            }
