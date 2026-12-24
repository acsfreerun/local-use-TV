            package com.github.catvod.spider.merge.js.n;

            import com.github.catvod.spider.merge.js.o.e0;
            import com.github.catvod.spider.merge.js.o.w;
            import com.github.catvod.spider.merge.js.o.x;
            import java.lang.ref.SoftReference;
            import java.util.ArrayDeque;
            import java.util.WeakHashMap;
            import java.util.function.Supplier;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class c implements Supplier {
                public final /* synthetic */ byte a;

                public /* synthetic */ c(byte b) {
                    this.a = b;
                }

                @Override // java.util.function.Supplier
                public final Object get() {
                    switch (this.a) {
                        case 0:
                            return new SoftReference(new ArrayDeque());
                        case 1:
                            return new StringBuilder(1024);
                        case 2:
                            return new char[2];
                        case 3:
                            return new String[512];
                        case 4:
                            return new char[2048];
                        case 5:
                            return new com.github.catvod.spider.merge.js.q.e();
                        case 6:
                            return new WeakHashMap();
                        default:
                            return new x(new e0(""), w.class);
                    }
                }
            }
