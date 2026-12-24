            package com.github.catvod.spider.merge.p038m;

            import java.util.Map;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class s implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ G b;
                public final /* synthetic */ Map c;

                public /* synthetic */ s(G g, Map map, int i) {
                    this.a = i;
                    this.b = g;
                    this.c = map;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            this.b.w(this.c);
                            break;
                        case 1:
                            this.b.z(this.c);
                            break;
                        default:
                            this.b.A(this.c);
                            break;
                    }
                }
            }
