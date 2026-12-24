            package com.github.catvod.spider.merge.p038m;

            import android.content.DialogInterface;
            import android.widget.EditText;
            import com.github.catvod.spider.Init;
            import java.util.Map;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class o implements DialogInterface.OnClickListener {
                public final /* synthetic */ int a;
                public final /* synthetic */ G b;
                public final /* synthetic */ Object c;
                public final /* synthetic */ Object d;

                public /* synthetic */ o(G g, Object obj, Object obj2, int i) {
                    this.a = i;
                    this.b = g;
                    this.c = obj;
                    this.d = obj2;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    switch (this.a) {
                        case 0:
                            G.p(this.b, (Map) this.c, (String) this.d);
                            break;
                        default:
                            final G g = this.b;
                            final EditText editText = (EditText) this.c;
                            final EditText editText2 = (EditText) this.d;
                            g.getClass();
                            Init.execute(new Runnable() { // from class: com.github.catvod.spider.merge.m.u
                                @Override // java.lang.Runnable
                                public final void run() {
                                    G.c(g, editText, editText2);
                                }
                            });
                            break;
                    }
                }
            }
