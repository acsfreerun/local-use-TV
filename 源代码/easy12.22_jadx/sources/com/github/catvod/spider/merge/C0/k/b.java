            package com.github.catvod.spider.merge.C0.k;

            import java.io.IOException;
            import okhttp3.Call;
            import okhttp3.Response;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class b extends c<String> {
                @Override // com.github.catvod.spider.merge.C0.k.c
                public void onError(Call call, Exception exc) {
                    b();
                    onFailure(call, exc);
                }

                @Override // com.github.catvod.spider.merge.C0.k.c
                public String onParseResponse(Call call, Response response) {
                    try {
                        return response.body().string();
                    } catch (IOException e) {
                        return "";
                    }
                }
            }
