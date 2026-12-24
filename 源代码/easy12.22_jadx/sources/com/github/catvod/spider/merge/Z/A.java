            package com.github.catvod.spider.merge.Z;

            import android.widget.Toast;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class A implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ Object b;

                public /* synthetic */ A(Object obj, int i) {
                    this.a = i;
                    this.b = obj;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a != 0) {
                        Toast.makeText(((C0285e) this.b).a, "详情加载失败", 0).show();
                    } else {
                        C0283c.c((C0283c) this.b);
                    }
                }
            }
