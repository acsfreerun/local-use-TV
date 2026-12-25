            package com.github.catvod.spider.merge.FM.p002b;

            import com.github.catvod.spider.JSDemo;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.b.p, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class RunnableC0203p implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ Object b;

                public /* synthetic */ RunnableC0203p(Object obj, int i) {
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
                            C.e((C) this.b);
                            break;
                        default:
                            JSDemo.a((JSDemo) this.b);
                            break;
                    }
                }
            }
