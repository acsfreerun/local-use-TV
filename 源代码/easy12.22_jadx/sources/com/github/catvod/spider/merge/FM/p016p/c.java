            package com.github.catvod.spider.merge.FM.p016p;

            import okhttp3.Call;
            import okhttp3.Response;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class c<T> {
                private T a = null;

                protected abstract void a(Exception exc);

                protected abstract void b(T t);

                protected final void c(Call call, Response response) {
                    T tOnParseResponse = onParseResponse(call, response);
                    this.a = tOnParseResponse;
                    b(tOnParseResponse);
                }

                protected final void d() {
                    this.a = "";
                }

                public T getResult() {
                    return this.a;
                }

                protected void onError(Call call, Exception exc) {
                    a(exc);
                }

                protected abstract T onParseResponse(Call call, Response response);
            }
