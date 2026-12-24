            package com.github.catvod.spider.merge.p027b;

            import com.github.catvod.spider.merge.p038m.G;
            import java.util.Map;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class A implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ Object b;
                public final /* synthetic */ Object c;

                public /* synthetic */ A(Object obj, Object obj2, int i) {
                    this.a = i;
                    this.b = obj;
                    this.c = obj2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            ((B) this.b).b((String) this.c, true);
                            break;
                        default:
                            ((G) this.b).z((Map) this.c);
                            break;
                    }
                }
            }
