            package com.github.catvod.spider.merge.FM.p002b;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.b.n, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class RunnableC0201n implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ u b;

                public /* synthetic */ RunnableC0201n(u uVar, int i) {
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
                            this.b.o();
                            break;
                    }
                }
            }
