            package com.github.catvod.spider.merge.FM.p015o;

            import java.util.Map;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class v implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ y b;
                public final /* synthetic */ Map c;

                public /* synthetic */ v(y yVar, Map map, int i) {
                    this.a = i;
                    this.b = yVar;
                    this.c = map;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            this.b.y(this.c);
                            break;
                        case 1:
                            this.b.x(this.c);
                            break;
                        default:
                            this.b.x(this.c);
                            break;
                    }
                }
            }
