            package com.github.catvod.spider.merge.FM.p014n;

            import com.github.catvod.spider.Init;
            import com.github.catvod.spider.merge.FM.p002b.C;
            import com.github.catvod.spider.merge.FM.p002b.J;
            import com.github.catvod.spider.merge.FM.p015o.z;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class h implements Runnable {
                public static final /* synthetic */ h b = new h(0);
                public static final /* synthetic */ h c = new h(1);
                public static final /* synthetic */ h d = new h(2);
                public final /* synthetic */ int a;

                public /* synthetic */ h(int i) {
                    this.a = i;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            z.m11b("UserInfo");
                            break;
                        case 1:
                            try {
                                C.j().o();
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        default:
                            try {
                                J jP = J.p();
                                jP.getClass();
                                Init.checkPermission();
                                jP.j();
                            } catch (Exception e2) {
                                e2.printStackTrace();
                                return;
                            }
                            break;
                    }
                }
            }
