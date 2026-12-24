            package com.github.catvod.spider.merge.p027b;

            import com.github.catvod.debug.MainActivity;
            import com.github.catvod.spider.merge.p038m.C0301f;
            import com.github.catvod.spider.merge.p038m.G;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class d implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ Object b;

                public /* synthetic */ d(Object obj, int i) {
                    this.a = i;
                    this.b = obj;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            i.a((i) this.b);
                            break;
                        case 1:
                            ((MainActivity) this.b).p();
                            break;
                        case 2:
                            C0301f.a((C0301f) this.b);
                            break;
                        default:
                            G.i((G) this.b);
                            break;
                    }
                }
            }
