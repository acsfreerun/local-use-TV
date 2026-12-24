            package com.github.catvod.spider.merge.FM.p015o;

            import android.util.TypedValue;
            import com.github.catvod.spider.Init;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class m {
                public static int a(int i) {
                    return (int) TypedValue.applyDimension(1, i, Init.context().getResources().getDisplayMetrics());
                }

                public static JSONObject b(String str) {
                    try {
                        return new JSONObject(str);
                    } catch (Throwable unused) {
                        return new JSONObject();
                    }
                }
            }
