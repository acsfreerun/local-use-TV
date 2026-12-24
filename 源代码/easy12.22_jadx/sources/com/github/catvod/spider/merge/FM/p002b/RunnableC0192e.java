            package com.github.catvod.spider.merge.FM.p002b;

            import com.github.catvod.spider.merge.FM.p004d.d;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.b.e, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class RunnableC0192e implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ Object b;
                public final /* synthetic */ Object c;

                public /* synthetic */ RunnableC0192e(Object obj, Object obj2, int i) {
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
                            C.a((C) this.b, (String[]) this.c);
                            break;
                        default:
                            ((J) this.b).C((String) this.c);
                            break;
                    }
                }
            }
