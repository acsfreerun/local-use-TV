            package com.github.catvod.spider;

            import android.content.Context;
            import android.content.DialogInterface;
            import android.widget.EditText;
            
            /* JADX INFO: loaded from: classes.dex */
/* 8 */     public final class ScanBtn implements DialogInterface.OnClickListener {
                private final EditText[] ets;

/* 9 */         public ScanBtn(EditText[] editTextArr) {
/* 11 */            this.ets = editTextArr;
                }

                @Override // android.content.DialogInterface.OnClickListener
/* 14 */        public void onClick(DialogInterface dialogInterface, int i) {
                    Context context;
                    try {
/* 16 */                context = this.ets[0].getContext();
                    } catch (Throwable th) {
                        context = null;
                    }
/* 17 */            if (context != null) {
                        ParseScan.open(context, this.ets);
                    }
                }
            }
