            package com.github.catvod.spider.merge.p027b;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class q implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ Object b;
                public final /* synthetic */ String c;

                public /* synthetic */ q(Object obj, String str, int i) {
                    this.a = i;
                    this.b = obj;
                    this.c = str;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            ((w) this.b).d(this.c, true);
                            break;
                        case 1:
                            ((w) this.b).d(this.c, true);
                            break;
                        default:
                            B b = (B) this.b;
                            String str = this.c;
                            int i = B.e;
                            b.b(str, true);
                            break;
                    }
                }
            }
