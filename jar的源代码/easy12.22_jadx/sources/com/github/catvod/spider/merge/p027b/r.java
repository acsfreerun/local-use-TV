            package com.github.catvod.spider.merge.p027b;

            import android.widget.EditText;
            import com.github.catvod.spider.merge.p031f.g;
            import com.github.catvod.spider.merge.p038m.G;
            import com.github.catvod.spider.merge.p038m.k;
            import java.io.File;
            import java.util.Map;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class r implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ Object b;
                public final /* synthetic */ Object c;

                public /* synthetic */ r(Object obj, Object obj2, int i) {
                    this.a = i;
                    this.c = obj;
                    this.b = obj2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (this.a) {
                        case 0:
                            ((w) this.c).d((String) this.b, true);
                            break;
                        case 1:
                            B b = (B) this.c;
                            String str = (String) this.b;
                            int i = B.e;
                            b.b(str, true);
                            break;
                        case 2:
                            k.c((File) this.b, ((g) this.c).toString());
                            break;
                        case 3:
                            G.k((G) this.c, (Map) this.b);
                            break;
                        default:
                            G.f((G) this.c, (EditText) this.b);
                            break;
                    }
                }
            }
