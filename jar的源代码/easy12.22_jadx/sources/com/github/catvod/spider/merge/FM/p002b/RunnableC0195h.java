            package com.github.catvod.spider.merge.FM.p002b;

            import com.github.catvod.spider.Bili;
            import com.github.catvod.spider.Config;
            import com.github.catvod.spider.merge.FM.p007g.b;
            import org.json.JSONObject;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.b.h, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class RunnableC0195h implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ Object b;
                public final /* synthetic */ Object c;

                public /* synthetic */ RunnableC0195h(Object obj, Object obj2, int i) {
                    this.a = i;
                    this.b = obj;
                    this.c = obj2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            u.a((u) this.b, (String) this.c);
                            break;
                        case 1:
                            J.a((J) this.b, (JSONObject) this.c);
                            break;
                        case 2:
                            Bili.d((Bili) this.b, (b) this.c);
                            break;
                        default:
                            Config.b((Config) this.b, (JSONObject) this.c);
                            break;
                    }
                }
            }
