            package com.github.catvod.spider.merge.FM.p002b;

            import android.widget.EditText;
            import com.github.catvod.spider.merge.FM.p004d.d;
            import com.github.catvod.spider.merge.FM.p015o.y;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.b.j, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class RunnableC0197j implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ String b;
                public final /* synthetic */ Object c;
                public final /* synthetic */ Object d;

                public /* synthetic */ RunnableC0197j(Object obj, String str, Object obj2, int i) {
                    this.a = i;
                    this.c = obj;
                    this.b = str;
                    this.d = obj2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            u.j((u) this.c, this.b, (d) this.d);
                            break;
                        default:
                            y.l((y) this.c, this.b, (EditText) this.d);
                            break;
                    }
                }
            }
