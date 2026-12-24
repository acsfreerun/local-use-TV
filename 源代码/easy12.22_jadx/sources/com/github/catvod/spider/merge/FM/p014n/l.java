            package com.github.catvod.spider.merge.FM.p014n;

            import com.github.catvod.spider.PanWebShare;
            import java.util.concurrent.CountDownLatch;
            import java.util.concurrent.atomic.AtomicReference;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class l implements Runnable {
                public final /* synthetic */ PanWebShare a;
                public final /* synthetic */ String b;
                public final /* synthetic */ AtomicReference c;
                public final /* synthetic */ CountDownLatch d;

                public /* synthetic */ l(PanWebShare panWebShare, String str, AtomicReference atomicReference, CountDownLatch countDownLatch) {
                    this.a = panWebShare;
                    this.b = str;
                    this.c = atomicReference;
                    this.d = countDownLatch;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    PanWebShare.e(this.a, this.b, this.c, this.d);
                }
            }
