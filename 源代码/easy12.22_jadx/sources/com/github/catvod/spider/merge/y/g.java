            package com.github.catvod.spider.merge.y;

            import java.util.function.Supplier;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class g implements Supplier {
                public final /* synthetic */ String a;
                public final /* synthetic */ Object[] b;

                public /* synthetic */ g(String str, Object[] objArr) {
                    this.a = str;
                    this.b = objArr;
                }

                @Override // java.util.function.Supplier
                public final Object get() {
                    return String.format(this.a, this.b);
                }
            }
