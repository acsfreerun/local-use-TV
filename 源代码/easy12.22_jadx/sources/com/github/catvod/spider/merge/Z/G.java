            package com.github.catvod.spider.merge.Z;

            import android.widget.Toast;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class G implements Runnable {
                public final int a;
                public final C0285e b;

                public /* synthetic */ G(C0285e c0285e, int i) {
                    this.a = i;
                    this.b = c0285e;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i = this.a;
                    C0285e c0285e = this.b;
                    if (i != 0) {
                        Toast.makeText(c0285e.a, "弹幕加载失败", 0).show();
                    } else {
                        C0285e.f(c0285e);
                    }
                }
            }
