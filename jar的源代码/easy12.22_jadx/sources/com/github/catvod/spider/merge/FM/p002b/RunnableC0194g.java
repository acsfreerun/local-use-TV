            package com.github.catvod.spider.merge.FM.p002b;

            import android.widget.EditText;
            import com.github.catvod.spider.merge.FM.p004d.d;
            import com.github.catvod.spider.merge.FM.p015o.h;
            import com.github.catvod.spider.merge.FM.p015o.y;
            import java.io.PipedOutputStream;
            import java.util.Map;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.b.g, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class RunnableC0194g implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ Object b;
                public final /* synthetic */ Object c;

                public /* synthetic */ RunnableC0194g(Object obj, Object obj2, int i) {
                    this.a = i;
                    this.b = obj;
                    this.c = obj2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            u.i((u) this.b, (d) this.c);
                            break;
                        case 1:
                            h.a((h) this.b, (PipedOutputStream) this.c);
                            break;
                        case 2:
                            ((y) this.b).u((Map) this.c);
                            break;
                        default:
                            y.k((y) this.b, (EditText) this.c);
                            break;
                    }
                }
            }
