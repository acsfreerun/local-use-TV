            package com.github.catvod.spider.merge.p027b;

            import com.github.catvod.spider.Config;
            import com.github.catvod.spider.merge.p029d.y;
            import com.github.catvod.spider.merge.p034i.d;
            import com.github.catvod.spider.merge.p038m.k;
            import java.io.File;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.b.p, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class RunnableC0294p implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ Object b;
                public final /* synthetic */ Object c;

                public /* synthetic */ RunnableC0294p(Object obj, Object obj2, int i) {
                    this.a = i;
                    this.b = obj;
                    this.c = obj2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            ((w) this.b).d((String) this.c, true);
                            break;
                        case 1:
                            k.c((File) this.c, ((d) this.b).toString());
                            break;
                        case 2:
                            k.c((File) this.c, ((y) this.b).e());
                            break;
                        default:
                            ((Config) this.b).p((String) this.c);
                            break;
                    }
                }
            }
