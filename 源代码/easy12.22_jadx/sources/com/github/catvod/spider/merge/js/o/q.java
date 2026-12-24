            package com.github.catvod.spider.merge.js.o;

            import java.util.WeakHashMap;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class q extends ThreadLocal {
                public final /* synthetic */ byte a;

                @Override // java.lang.ThreadLocal
                public final Object initialValue() {
                    switch (this.a) {
                        case 0:
                            return new char[2];
                        default:
                            return new WeakHashMap();
                    }
                }
            }
