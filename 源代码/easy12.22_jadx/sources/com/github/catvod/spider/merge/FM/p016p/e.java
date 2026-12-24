            package com.github.catvod.spider.merge.FM.p016p;

            import com.github.catvod.crawler.SpiderDebug;
            import java.io.IOException;
            import java.util.Map;
            import okhttp3.Call;
            import okhttp3.Response;
            
            /* JADX INFO: loaded from: classes.dex */
            final class e extends c<String> {
                final /* synthetic */ Map b;

                e(Map map) {
                    this.b = map;
                }

                @Override // com.github.catvod.spider.merge.FM.p016p.c
                public final void a(Exception exc) {
                    d();
                    SpiderDebug.log(exc);
                }

                @Override // com.github.catvod.spider.merge.FM.p016p.c
                public final /* bridge */ /* synthetic */ void b(String str) {
                }

                @Override // com.github.catvod.spider.merge.FM.p016p.c
                public final String onParseResponse(Call call, Response response) {
                    try {
                        Map map = this.b;
                        if (map != null) {
                            map.clear();
                            this.b.putAll(response.headers().toMultimap());
                        }
                        return response.body().string();
                    } catch (IOException unused) {
                        return "";
                    }
                }
            }
