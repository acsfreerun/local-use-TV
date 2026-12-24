            package com.github.catvod.spider.merge.A;

            import android.content.DialogInterface;
            import com.github.catvod.spider.merge.p038m.G;
            
            /* JADX INFO: loaded from: classes.dex */
            public class c implements DialogInterface.OnClickListener {
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                    if (i == 0) {
                        G.danmuColor(null);
                    } else if (i == 1) {
                        G.danmuSearch(null);
                    }
                }
            }
