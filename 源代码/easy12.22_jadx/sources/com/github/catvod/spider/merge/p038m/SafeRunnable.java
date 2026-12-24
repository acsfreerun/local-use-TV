            package com.github.catvod.spider.merge.p038m;

            import android.widget.TextView;
            import java.lang.ref.WeakReference;
            
            /* JADX INFO: loaded from: classes.dex */
            public class SafeRunnable implements Runnable {
                private final Runnable originalRunnable;
                private final WeakReference<G> weakG;
                private final WeakReference<TextView> weakTv;

                public SafeRunnable(G g, TextView textView, Runnable runnable) {
                    this.weakG = new WeakReference<>(g);
                    this.weakTv = new WeakReference<>(textView);
                    this.originalRunnable = runnable;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (this.weakG.get() == null || this.weakTv.get() == null) {
                        return;
                    }
                    this.originalRunnable.run();
                }
            }
