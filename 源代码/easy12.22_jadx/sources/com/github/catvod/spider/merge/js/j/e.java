            package com.github.catvod.spider.merge.js.j;

            import android.app.Activity;
            import android.app.AlertDialog;
            import android.content.DialogInterface;
            import com.github.catvod.spider.Demo;
            import com.google.gson.Gson;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class e implements Runnable {
                public final /* synthetic */ Demo a;

                @Override // java.lang.Runnable
                public final void run() {
                    Gson gson = Demo.e;
                    Activity activity = this.a.getActivity();
                    if (activity == null) {
                        return;
                    }
                    new AlertDialog.Builder(activity).setTitle("Java Dialog").setMessage("使用目前 Activity 顯示的自訂對話框").setPositiveButton("確定", (DialogInterface.OnClickListener) null).show();
                }
            }
