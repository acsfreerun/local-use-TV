            package com.github.catvod.spider.merge.FM.p002b;

            import android.widget.EditText;
            import com.github.catvod.spider.merge.FM.p015o.y;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class A implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ Object b;
                public final /* synthetic */ Object c;
                public final /* synthetic */ Object d;

                public /* synthetic */ A(Object obj, Object obj2, Object obj3, int i) {
                    this.a = i;
                    this.b = obj;
                    this.c = obj2;
                    this.d = obj3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            C.d((C) this.b, (String) this.c, (String) this.d);
                            break;
                        default:
                            y.i((y) this.b, (EditText) this.c, (EditText) this.d);
                            break;
                    }
                }
            }
