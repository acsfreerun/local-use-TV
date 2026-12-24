            package com.github.catvod.spider.merge.p027b;

            import android.widget.Toast;
            import com.github.catvod.spider.Init;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.b.g, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class RunnableC0293g implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ Object b;

                public /* synthetic */ RunnableC0293g(Object obj, int i) {
                    this.a = i;
                    this.b = obj;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            i.a((i) this.b);
                            break;
                        default:
                            Toast.makeText(Init.context(), (String) this.b, 1).show();
                            break;
                    }
                }
            }
