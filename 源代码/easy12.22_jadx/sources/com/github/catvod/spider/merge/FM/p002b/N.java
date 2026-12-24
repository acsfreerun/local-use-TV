            package com.github.catvod.spider.merge.FM.p002b;

            import com.github.catvod.spider.merge.FM.p015o.y;
            import java.util.Map;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class N implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ Object b;
                public final /* synthetic */ Object c;

                public /* synthetic */ N(Object obj, Object obj2, int i) {
                    this.a = i;
                    this.b = obj;
                    this.c = obj2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            Q.d((Q) this.b, (String) this.c);
                            break;
                        default:
                            ((y) this.b).x((Map) this.c);
                            break;
                    }
                }
            }
