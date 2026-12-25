            package com.github.catvod.spider.merge.p035j;

            import com.github.catvod.debug.MainActivity;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class j implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ MainActivity b;

                public /* synthetic */ j(MainActivity mainActivity, int i) {
                    this.a = i;
                    this.b = mainActivity;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            this.b.o();
                            break;
                        default:
                            this.b.k();
                            break;
                    }
                }
            }
