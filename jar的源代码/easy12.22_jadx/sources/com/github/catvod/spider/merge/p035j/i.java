            package com.github.catvod.spider.merge.p035j;

            import android.app.AlertDialog;
            import android.view.View;
            import com.github.catvod.debug.MainActivity;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class i implements View.OnClickListener {
                public static final /* synthetic */ i a = new i();

                private /* synthetic */ i() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i = MainActivity.c;
                    ((AlertDialog) view.getTag()).dismiss();
                }
            }
