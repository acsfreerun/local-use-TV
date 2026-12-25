            package com.github.catvod.spider.merge.FM.p015o;

            import android.text.TextUtils;
            import android.widget.Toast;
            import com.github.catvod.spider.Init;
            import com.github.catvod.spider.merge.FM.p012l.g;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class j {
                private Toast a;

                public static void a(String str) {
                    j jVar = i.a;
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    Toast toast = jVar.a;
                    if (toast != null) {
                        toast.cancel();
                    }
                    Toast toastMakeText = Toast.makeText(Init.context(), str, 1);
                    jVar.a = toastMakeText;
                    toastMakeText.show();
                }

                public static void b(String str) {
                    Init.run(new g(str, 4));
                }
            }
