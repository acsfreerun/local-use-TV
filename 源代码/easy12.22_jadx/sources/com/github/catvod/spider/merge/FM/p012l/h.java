            package com.github.catvod.spider.merge.FM.p012l;

            import android.os.Handler;
            import android.os.Looper;
            import com.github.catvod.debug.MainActivity;
            import com.github.catvod.spider.Config;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class h implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ Object b;

                public /* synthetic */ h(Object obj, int i) {
                    this.a = i;
                    this.b = obj;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            ((MainActivity) this.b).h();
                            break;
                        default:
                            Config config = (Config) this.b;
                            config.getClass();
                            new Handler(Looper.getMainLooper()).post(new g(config, 2));
                            break;
                    }
                }
            }
