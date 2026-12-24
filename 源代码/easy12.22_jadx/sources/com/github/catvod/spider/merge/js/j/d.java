            package com.github.catvod.spider.merge.js.j;

            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.Demo;
            import com.google.gson.Gson;
            import java.util.concurrent.Callable;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class d implements Callable {
                public final /* synthetic */ Demo a;

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Gson gson = Demo.e;
                    ((Spider) this.a).net.sleep(250L);
                    return Demo.a();
                }
            }
