            package com.github.catvod.spider.merge.p036k;

            import java.io.IOException;
            import java.io.InputStream;
            import java.io.PushbackInputStream;
            import java.util.zip.Inflater;
            import java.util.zip.InflaterInputStream;
            import okhttp3.Headers;
            import okhttp3.Interceptor;
            import okhttp3.MediaType;
            import okhttp3.Request;
            import okhttp3.Response;
            import okhttp3.ResponseBody;
            import okio.BufferedSource;
            import okio.Okio;
            import org.brotli.dec.BrotliInputStream;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class e implements Interceptor {

                final class a extends ResponseBody {
                    final /* synthetic */ Response a;
                    final /* synthetic */ InputStream b;

                    a(Response response, InputStream inputStream) {
                        this.a = response;
                        this.b = inputStream;
                    }

                    public final void close() throws IOException {
                        InputStream inputStream = this.b;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    }

                    public final long contentLength() {
                        return -1L;
                    }

                    public final MediaType contentType() {
                        return this.a.body().contentType();
                    }

                    public final BufferedSource source() {
                        return Okio.buffer(Okio.source(this.b));
                    }
                }

                private static InputStream a(InputStream inputStream) throws IOException {
                    PushbackInputStream pushbackInputStream = new PushbackInputStream(inputStream, 2);
                    int i = pushbackInputStream.read();
                    int i2 = pushbackInputStream.read();
                    if (i2 >= 0) {
                        pushbackInputStream.unread(i2);
                    }
                    if (i >= 0) {
                        pushbackInputStream.unread(i);
                    }
                    return new InflaterInputStream(pushbackInputStream, new Inflater(i >= 0 && i2 >= 0 && (i & 15) == 8 && (i >> 4) <= 7 && ((i << 8) + i2) % 31 == 0 ? false : true));
                }

                public final Response intercept(Interceptor.Chain chain) throws IOException {
                    InputStream inputStreamA;
                    Request request = chain.request();
                    if (request.url().host().equals("gitcode.net")) {
                        request = request.newBuilder().header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36").build();
                    }
                    Response responseProceed = chain.proceed(request);
                    String strHeader = responseProceed.header("Content-Encoding");
                    if (strHeader == null) {
                        return responseProceed;
                    }
                    String strTrim = strHeader.trim();
                    ResponseBody responseBodyBody = responseProceed.body();
                    if (responseBodyBody == null || "identity".equalsIgnoreCase(strTrim) || "gzip".equalsIgnoreCase(strTrim)) {
                        return responseProceed;
                    }
                    InputStream inputStreamByteStream = responseBodyBody.byteStream();
                    if ("br".equalsIgnoreCase(strTrim)) {
                        inputStreamA = new BrotliInputStream(inputStreamByteStream);
                    } else {
                        if (!"deflate".equalsIgnoreCase(strTrim)) {
                            return responseProceed;
                        }
                        inputStreamA = a(inputStreamByteStream);
                    }
                    Response.Builder builderNewBuilder = responseProceed.newBuilder();
                    Headers.Builder builderNewBuilder2 = responseProceed.headers().newBuilder();
                    builderNewBuilder2.removeAll("Content-Encoding");
                    builderNewBuilder2.removeAll("Content-Length");
                    return builderNewBuilder.headers(builderNewBuilder2.build()).body(new a(responseProceed, inputStreamA)).build();
                }
            }
