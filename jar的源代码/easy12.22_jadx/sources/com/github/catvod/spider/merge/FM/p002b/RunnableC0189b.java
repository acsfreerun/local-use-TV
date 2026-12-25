            package com.github.catvod.spider.merge.FM.p002b;

            import com.github.catvod.debug.MainActivity;
            import com.github.catvod.spider.merge.FM.p004d.b;
            import com.github.catvod.spider.merge.FM.p015o.a;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.b.b, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class RunnableC0189b implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ Object b;

                public /* synthetic */ RunnableC0189b(Object obj, int i) {
                    this.a = i;
                    this.b = obj;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            u.b((u) this.b);
                            break;
                        case 1:
                            ((J) this.b).L();
                            break;
                        case 2:
                            ((Q) this.b).x();
                            break;
                        case 3:
                            b bVar = (b) this.b;
                            bVar.getClass();
                            a.m(t.a.q(), bVar.toString());
                            break;
                        default:
                            MainActivity.c((MainActivity) this.b);
                            break;
                    }
                }
            }
